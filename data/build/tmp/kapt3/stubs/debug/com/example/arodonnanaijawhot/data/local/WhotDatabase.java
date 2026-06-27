package com.example.arodonnanaijawhot.data.local;

/**
 * Room database for local caching of user data, wallets, and transaction history.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\f"}, d2 = {"Lcom/example/arodonnanaijawhot/data/local/WhotDatabase;", "Landroidx/room/RoomDatabase;", "()V", "gameSessionDao", "Lcom/example/arodonnanaijawhot/data/local/GameSessionDao;", "transactionDao", "Lcom/example/arodonnanaijawhot/data/local/TransactionDao;", "userDao", "Lcom/example/arodonnanaijawhot/data/local/UserDao;", "walletDao", "Lcom/example/arodonnanaijawhot/data/local/WalletDao;", "Companion", "data_debug"})
@androidx.room.Database(entities = {com.example.arodonnanaijawhot.data.model.UserEntity.class, com.example.arodonnanaijawhot.data.model.WalletEntity.class, com.example.arodonnanaijawhot.data.model.TransactionEntity.class, com.example.arodonnanaijawhot.data.model.GameSessionEntity.class}, version = 1)
public abstract class WhotDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATABASE_NAME = "whot_database";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.arodonnanaijawhot.data.local.WhotDatabase.Companion Companion = null;
    
    public WhotDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.arodonnanaijawhot.data.local.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.arodonnanaijawhot.data.local.WalletDao walletDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.arodonnanaijawhot.data.local.TransactionDao transactionDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.arodonnanaijawhot.data.local.GameSessionDao gameSessionDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/example/arodonnanaijawhot/data/local/WhotDatabase$Companion;", "", "()V", "DATABASE_NAME", "", "data_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}