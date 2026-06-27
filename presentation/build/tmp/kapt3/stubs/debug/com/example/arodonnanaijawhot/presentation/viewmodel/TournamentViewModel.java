package com.example.arodonnanaijawhot.presentation.viewmodel;

/**
 * ViewModel for managing tournament games.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u001c\u001a\u00020\u001dJ:\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u0007J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\'\u001a\u00020\u000bH\u0002J\u0006\u0010(\u001a\u00020\u001dJ\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020$0*J\u0016\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007J\u0006\u0010.\u001a\u00020\u001dJ\u001a\u0010/\u001a\u00020\u001d2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\"0*R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013\u00a8\u00061"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/TournamentViewModel;", "Landroidx/lifecycle/ViewModel;", "manageTournamentUseCase", "Lcom/example/arodonnanaijawhot/domain/usecase/ManageTournamentUseCase;", "(Lcom/example/arodonnanaijawhot/domain/usecase/ManageTournamentUseCase;)V", "_errorMessageFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_loadingFlow", "", "_tournamentFlow", "Lcom/example/arodonnanaijawhot/domain/model/Tournament;", "_tournamentListFlow", "", "_tournamentWinnerFlow", "Lcom/example/arodonnanaijawhot/gameengine/model/Player;", "errorMessageFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getErrorMessageFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "loadingFlow", "getLoadingFlow", "tournamentFlow", "getTournamentFlow", "tournamentListFlow", "getTournamentListFlow", "tournamentWinnerFlow", "getTournamentWinnerFlow", "clearTournament", "", "createTournament", "name", "playerNames", "roundsPerPlayer", "", "entryFee", "", "currency", "determineWinner", "tournament", "fetchTournaments", "getPrizeDistribution", "", "joinTournament", "tournamentId", "playerName", "nextRound", "updateRoundScores", "roundScores", "presentation_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TournamentViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.domain.usecase.ManageTournamentUseCase manageTournamentUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.domain.model.Tournament> _tournamentFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.domain.model.Tournament> tournamentFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.arodonnanaijawhot.domain.model.Tournament>> _tournamentListFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.domain.model.Tournament>> tournamentListFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _loadingFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> loadingFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _errorMessageFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> errorMessageFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.gameengine.model.Player> _tournamentWinnerFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.gameengine.model.Player> tournamentWinnerFlow = null;
    
    @javax.inject.Inject()
    public TournamentViewModel(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.domain.usecase.ManageTournamentUseCase manageTournamentUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.domain.model.Tournament> getTournamentFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.domain.model.Tournament>> getTournamentListFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getLoadingFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getErrorMessageFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.gameengine.model.Player> getTournamentWinnerFlow() {
        return null;
    }
    
    /**
     * Creates a new tournament.
     */
    public final void createTournament(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> playerNames, int roundsPerPlayer, double entryFee, @org.jetbrains.annotations.NotNull()
    java.lang.String currency) {
    }
    
    /**
     * Joins an existing tournament.
     */
    public final void joinTournament(@org.jetbrains.annotations.NotNull()
    java.lang.String tournamentId, @org.jetbrains.annotations.NotNull()
    java.lang.String playerName) {
    }
    
    /**
     * Progresses to the next round.
     */
    public final void nextRound() {
    }
    
    /**
     * Updates round scores after a game ends.
     */
    public final void updateRoundScores(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Integer> roundScores) {
    }
    
    /**
     * Determines the tournament winner.
     */
    private final void determineWinner(com.example.arodonnanaijawhot.domain.model.Tournament tournament) {
    }
    
    /**
     * Gets prize distribution for the tournament.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Double> getPrizeDistribution() {
        return null;
    }
    
    /**
     * Fetches available tournaments (mock implementation).
     */
    public final void fetchTournaments() {
    }
    
    /**
     * Clears current tournament.
     */
    public final void clearTournament() {
    }
}