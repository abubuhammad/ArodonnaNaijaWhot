package com.example.arodonnanaijawhot.data.local;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.arodonnanaijawhot.data.model.WalletEntity;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class WalletDao_Impl implements WalletDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<WalletEntity> __insertAdapterOfWalletEntity;

  private final EntityDeleteOrUpdateAdapter<WalletEntity> __deleteAdapterOfWalletEntity;

  private final EntityDeleteOrUpdateAdapter<WalletEntity> __updateAdapterOfWalletEntity;

  public WalletDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfWalletEntity = new EntityInsertAdapter<WalletEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `wallets` (`userId`,`ngnBalance`,`usdtBalance`,`ethBalance`,`updatedAt`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final WalletEntity entity) {
        if (entity.getUserId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getUserId());
        }
        statement.bindDouble(2, entity.getNgnBalance());
        statement.bindDouble(3, entity.getUsdtBalance());
        statement.bindDouble(4, entity.getEthBalance());
        statement.bindLong(5, entity.getUpdatedAt());
      }
    };
    this.__deleteAdapterOfWalletEntity = new EntityDeleteOrUpdateAdapter<WalletEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `wallets` WHERE `userId` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final WalletEntity entity) {
        if (entity.getUserId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getUserId());
        }
      }
    };
    this.__updateAdapterOfWalletEntity = new EntityDeleteOrUpdateAdapter<WalletEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `wallets` SET `userId` = ?,`ngnBalance` = ?,`usdtBalance` = ?,`ethBalance` = ?,`updatedAt` = ? WHERE `userId` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final WalletEntity entity) {
        if (entity.getUserId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getUserId());
        }
        statement.bindDouble(2, entity.getNgnBalance());
        statement.bindDouble(3, entity.getUsdtBalance());
        statement.bindDouble(4, entity.getEthBalance());
        statement.bindLong(5, entity.getUpdatedAt());
        if (entity.getUserId() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getUserId());
        }
      }
    };
  }

  @Override
  public Object insertWallet(final WalletEntity wallet,
      final Continuation<? super Unit> $completion) {
    if (wallet == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfWalletEntity.insert(_connection, wallet);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object deleteWallet(final WalletEntity wallet,
      final Continuation<? super Unit> $completion) {
    if (wallet == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfWalletEntity.handle(_connection, wallet);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateWallet(final WalletEntity wallet,
      final Continuation<? super Unit> $completion) {
    if (wallet == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfWalletEntity.handle(_connection, wallet);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getWalletByUserId(final String userId,
      final Continuation<? super WalletEntity> $completion) {
    final String _sql = "SELECT * FROM wallets WHERE userId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfNgnBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ngnBalance");
        final int _columnIndexOfUsdtBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "usdtBalance");
        final int _columnIndexOfEthBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ethBalance");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final WalletEntity _result;
        if (_stmt.step()) {
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final double _tmpNgnBalance;
          _tmpNgnBalance = _stmt.getDouble(_columnIndexOfNgnBalance);
          final double _tmpUsdtBalance;
          _tmpUsdtBalance = _stmt.getDouble(_columnIndexOfUsdtBalance);
          final double _tmpEthBalance;
          _tmpEthBalance = _stmt.getDouble(_columnIndexOfEthBalance);
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _result = new WalletEntity(_tmpUserId,_tmpNgnBalance,_tmpUsdtBalance,_tmpEthBalance,_tmpUpdatedAt);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<WalletEntity> getWalletByUserIdFlow(final String userId) {
    final String _sql = "SELECT * FROM wallets WHERE userId = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"wallets"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfNgnBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ngnBalance");
        final int _columnIndexOfUsdtBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "usdtBalance");
        final int _columnIndexOfEthBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ethBalance");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final WalletEntity _result;
        if (_stmt.step()) {
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final double _tmpNgnBalance;
          _tmpNgnBalance = _stmt.getDouble(_columnIndexOfNgnBalance);
          final double _tmpUsdtBalance;
          _tmpUsdtBalance = _stmt.getDouble(_columnIndexOfUsdtBalance);
          final double _tmpEthBalance;
          _tmpEthBalance = _stmt.getDouble(_columnIndexOfEthBalance);
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _result = new WalletEntity(_tmpUserId,_tmpNgnBalance,_tmpUsdtBalance,_tmpEthBalance,_tmpUpdatedAt);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
