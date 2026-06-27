package com.example.arodonnanaijawhot.data.local;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.arodonnanaijawhot.data.model.GameSessionEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class GameSessionDao_Impl implements GameSessionDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<GameSessionEntity> __insertAdapterOfGameSessionEntity;

  private final EntityDeleteOrUpdateAdapter<GameSessionEntity> __deleteAdapterOfGameSessionEntity;

  private final EntityDeleteOrUpdateAdapter<GameSessionEntity> __updateAdapterOfGameSessionEntity;

  public GameSessionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfGameSessionEntity = new EntityInsertAdapter<GameSessionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `game_sessions` (`id`,`sessionId`,`userId`,`gameMode`,`opponentNames`,`won`,`roundsPlayed`,`totalScore`,`stakeAmount`,`stakeCurrency`,`winnings`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final GameSessionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSessionId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getSessionId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getUserId());
        }
        if (entity.getGameMode() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getGameMode());
        }
        if (entity.getOpponentNames() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getOpponentNames());
        }
        final int _tmp = entity.getWon() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getRoundsPlayed());
        statement.bindLong(8, entity.getTotalScore());
        if (entity.getStakeAmount() == null) {
          statement.bindNull(9);
        } else {
          statement.bindDouble(9, entity.getStakeAmount());
        }
        if (entity.getStakeCurrency() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getStakeCurrency());
        }
        if (entity.getWinnings() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getWinnings());
        }
        statement.bindLong(12, entity.getCreatedAt());
      }
    };
    this.__deleteAdapterOfGameSessionEntity = new EntityDeleteOrUpdateAdapter<GameSessionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `game_sessions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final GameSessionEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfGameSessionEntity = new EntityDeleteOrUpdateAdapter<GameSessionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `game_sessions` SET `id` = ?,`sessionId` = ?,`userId` = ?,`gameMode` = ?,`opponentNames` = ?,`won` = ?,`roundsPlayed` = ?,`totalScore` = ?,`stakeAmount` = ?,`stakeCurrency` = ?,`winnings` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final GameSessionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSessionId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getSessionId());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getUserId());
        }
        if (entity.getGameMode() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getGameMode());
        }
        if (entity.getOpponentNames() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getOpponentNames());
        }
        final int _tmp = entity.getWon() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getRoundsPlayed());
        statement.bindLong(8, entity.getTotalScore());
        if (entity.getStakeAmount() == null) {
          statement.bindNull(9);
        } else {
          statement.bindDouble(9, entity.getStakeAmount());
        }
        if (entity.getStakeCurrency() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getStakeCurrency());
        }
        if (entity.getWinnings() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getWinnings());
        }
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getId());
      }
    };
  }

  @Override
  public Object insertGameSession(final GameSessionEntity session,
      final Continuation<? super Unit> $completion) {
    if (session == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfGameSessionEntity.insert(_connection, session);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object deleteGameSession(final GameSessionEntity session,
      final Continuation<? super Unit> $completion) {
    if (session == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfGameSessionEntity.handle(_connection, session);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateGameSession(final GameSessionEntity session,
      final Continuation<? super Unit> $completion) {
    if (session == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfGameSessionEntity.handle(_connection, session);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getGameSessionsByUserId(final String userId,
      final Continuation<? super List<GameSessionEntity>> $completion) {
    final String _sql = "SELECT * FROM game_sessions WHERE userId = ? ORDER BY createdAt DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfSessionId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sessionId");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfGameMode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "gameMode");
        final int _columnIndexOfOpponentNames = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "opponentNames");
        final int _columnIndexOfWon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "won");
        final int _columnIndexOfRoundsPlayed = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "roundsPlayed");
        final int _columnIndexOfTotalScore = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalScore");
        final int _columnIndexOfStakeAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stakeAmount");
        final int _columnIndexOfStakeCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stakeCurrency");
        final int _columnIndexOfWinnings = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "winnings");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<GameSessionEntity> _result = new ArrayList<GameSessionEntity>();
        while (_stmt.step()) {
          final GameSessionEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpSessionId;
          if (_stmt.isNull(_columnIndexOfSessionId)) {
            _tmpSessionId = null;
          } else {
            _tmpSessionId = _stmt.getText(_columnIndexOfSessionId);
          }
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final String _tmpGameMode;
          if (_stmt.isNull(_columnIndexOfGameMode)) {
            _tmpGameMode = null;
          } else {
            _tmpGameMode = _stmt.getText(_columnIndexOfGameMode);
          }
          final String _tmpOpponentNames;
          if (_stmt.isNull(_columnIndexOfOpponentNames)) {
            _tmpOpponentNames = null;
          } else {
            _tmpOpponentNames = _stmt.getText(_columnIndexOfOpponentNames);
          }
          final boolean _tmpWon;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfWon));
          _tmpWon = _tmp != 0;
          final int _tmpRoundsPlayed;
          _tmpRoundsPlayed = (int) (_stmt.getLong(_columnIndexOfRoundsPlayed));
          final int _tmpTotalScore;
          _tmpTotalScore = (int) (_stmt.getLong(_columnIndexOfTotalScore));
          final Double _tmpStakeAmount;
          if (_stmt.isNull(_columnIndexOfStakeAmount)) {
            _tmpStakeAmount = null;
          } else {
            _tmpStakeAmount = _stmt.getDouble(_columnIndexOfStakeAmount);
          }
          final String _tmpStakeCurrency;
          if (_stmt.isNull(_columnIndexOfStakeCurrency)) {
            _tmpStakeCurrency = null;
          } else {
            _tmpStakeCurrency = _stmt.getText(_columnIndexOfStakeCurrency);
          }
          final Double _tmpWinnings;
          if (_stmt.isNull(_columnIndexOfWinnings)) {
            _tmpWinnings = null;
          } else {
            _tmpWinnings = _stmt.getDouble(_columnIndexOfWinnings);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new GameSessionEntity(_tmpId,_tmpSessionId,_tmpUserId,_tmpGameMode,_tmpOpponentNames,_tmpWon,_tmpRoundsPlayed,_tmpTotalScore,_tmpStakeAmount,_tmpStakeCurrency,_tmpWinnings,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<GameSessionEntity>> getGameSessionsByUserIdFlow(final String userId,
      final int limit) {
    final String _sql = "SELECT * FROM game_sessions WHERE userId = ? ORDER BY createdAt DESC LIMIT ?";
    return FlowUtil.createFlow(__db, false, new String[] {"game_sessions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, limit);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfSessionId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sessionId");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfGameMode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "gameMode");
        final int _columnIndexOfOpponentNames = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "opponentNames");
        final int _columnIndexOfWon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "won");
        final int _columnIndexOfRoundsPlayed = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "roundsPlayed");
        final int _columnIndexOfTotalScore = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalScore");
        final int _columnIndexOfStakeAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stakeAmount");
        final int _columnIndexOfStakeCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stakeCurrency");
        final int _columnIndexOfWinnings = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "winnings");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<GameSessionEntity> _result = new ArrayList<GameSessionEntity>();
        while (_stmt.step()) {
          final GameSessionEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpSessionId;
          if (_stmt.isNull(_columnIndexOfSessionId)) {
            _tmpSessionId = null;
          } else {
            _tmpSessionId = _stmt.getText(_columnIndexOfSessionId);
          }
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final String _tmpGameMode;
          if (_stmt.isNull(_columnIndexOfGameMode)) {
            _tmpGameMode = null;
          } else {
            _tmpGameMode = _stmt.getText(_columnIndexOfGameMode);
          }
          final String _tmpOpponentNames;
          if (_stmt.isNull(_columnIndexOfOpponentNames)) {
            _tmpOpponentNames = null;
          } else {
            _tmpOpponentNames = _stmt.getText(_columnIndexOfOpponentNames);
          }
          final boolean _tmpWon;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfWon));
          _tmpWon = _tmp != 0;
          final int _tmpRoundsPlayed;
          _tmpRoundsPlayed = (int) (_stmt.getLong(_columnIndexOfRoundsPlayed));
          final int _tmpTotalScore;
          _tmpTotalScore = (int) (_stmt.getLong(_columnIndexOfTotalScore));
          final Double _tmpStakeAmount;
          if (_stmt.isNull(_columnIndexOfStakeAmount)) {
            _tmpStakeAmount = null;
          } else {
            _tmpStakeAmount = _stmt.getDouble(_columnIndexOfStakeAmount);
          }
          final String _tmpStakeCurrency;
          if (_stmt.isNull(_columnIndexOfStakeCurrency)) {
            _tmpStakeCurrency = null;
          } else {
            _tmpStakeCurrency = _stmt.getText(_columnIndexOfStakeCurrency);
          }
          final Double _tmpWinnings;
          if (_stmt.isNull(_columnIndexOfWinnings)) {
            _tmpWinnings = null;
          } else {
            _tmpWinnings = _stmt.getDouble(_columnIndexOfWinnings);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new GameSessionEntity(_tmpId,_tmpSessionId,_tmpUserId,_tmpGameMode,_tmpOpponentNames,_tmpWon,_tmpRoundsPlayed,_tmpTotalScore,_tmpStakeAmount,_tmpStakeCurrency,_tmpWinnings,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getWinCountForUser(final String userId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM game_sessions WHERE userId = ? AND won = 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
