package com.example.arodonnanaijawhot.data.remote

import io.socket.client.IO
import io.socket.client.Socket
import org.json.JSONObject
import timber.log.Timber

/**
 * Socket.IO service for real-time multiplayer game communication.
 *
 * Handles:
 * - Connection to multiplayer game server
 * - Game state synchronization
 * - Player move transmission
 * - Real-time events (card played, player joined, etc.)
 */
class SocketIOService(private val serverUrl: String) {
    private var socket: Socket? = null
    private var listeners = mutableMapOf<String, MutableList<(JSONObject) -> Unit>>()

    /**
     * Connects to the Socket.IO server.
     */
    fun connect() {
        try {
            val options = IO.Options().apply {
                reconnection = true
                reconnectionDelay = 1000
                reconnectionDelayMax = 5000
                reconnectionAttempts = Int.MAX_VALUE
            }

            socket = IO.socket(serverUrl, options)

            socket?.on(Socket.EVENT_CONNECT) {
                Timber.d("Connected to game server")
                emit("player:join", JSONObject())
            }

            socket?.on(Socket.EVENT_DISCONNECT) {
                Timber.d("Disconnected from game server")
            }

            socket?.on(Socket.EVENT_CONNECT_ERROR) { args ->
                Timber.e("Connection error: ${args.firstOrNull()}")
            }

            // Register all listeners
            listeners.forEach { (event, callbacks) ->
                socket?.on(event) { args ->
                    callbacks.forEach { callback ->
                        if (args.isNotEmpty() && args[0] is JSONObject) {
                            callback(args[0] as JSONObject)
                        }
                    }
                }
            }

            socket?.connect()
        } catch (e: Exception) {
            Timber.e(e, "Failed to connect to Socket.IO server")
        }
    }

    /**
     * Disconnects from the server.
     */
    fun disconnect() {
        socket?.disconnect()
        Timber.d("Disconnected from server")
    }

    /**
     * Registers a listener for a specific event.
     */
    fun on(event: String, callback: (JSONObject) -> Unit) {
        if (!listeners.containsKey(event)) {
            listeners[event] = mutableListOf()
        }
        listeners[event]?.add(callback)

        socket?.on(event) { args ->
            if (args.isNotEmpty() && args[0] is JSONObject) {
                callback(args[0] as JSONObject)
            }
        }
    }

    /**
     * Emits an event to the server.
     */
    fun emit(event: String, data: JSONObject) {
        socket?.emit(event, data)
        Timber.d("Emitted event: $event")
    }

    /**
     * Emits a card play event.
     */
    fun emitCardPlay(gameSessionId: String, cardName: String, playerName: String) {
        val data = JSONObject().apply {
            put("gameSessionId", gameSessionId)
            put("cardName", cardName)
            put("playerName", playerName)
            put("timestamp", System.currentTimeMillis())
        }
        emit("game:cardplay", data)
    }

    /**
     * Emits a market draw event.
     */
    fun emitDraw(gameSessionId: String, playerName: String) {
        val data = JSONObject().apply {
            put("gameSessionId", gameSessionId)
            put("playerName", playerName)
            put("timestamp", System.currentTimeMillis())
        }
        emit("game:draw", data)
    }

    /**
     * Emits a game result event.
     */
    fun emitGameResult(gameSessionId: String, winnerId: String, scores: Map<String, Int>) {
        val data = JSONObject().apply {
            put("gameSessionId", gameSessionId)
            put("winnerId", winnerId)
            put("scores", JSONObject(scores))
            put("timestamp", System.currentTimeMillis())
        }
        emit("game:result", data)
    }

    /**
     * Checks if connected to the server.
     */
    fun isConnected(): Boolean = socket?.connected() ?: false

    /**
     * Removes all listeners.
     */
    fun removeAllListeners() {
        listeners.clear()
        socket?.off()
    }
}
