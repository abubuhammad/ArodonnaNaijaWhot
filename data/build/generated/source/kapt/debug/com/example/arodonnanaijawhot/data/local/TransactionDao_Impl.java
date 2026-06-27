package com.example.arodonnanaijawhot.data.local;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.arodonnanaijawhot.data.model.TransactionEntity;
import java.lang.Class;
import java.lang.Long;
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
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<TransactionEntity> __insertAdapterOfTransactionEntity;

  private final EntityDeleteOrUpdateAdapter<TransactionEntity> __deleteAdapterOfTransactionEntity;

  private final EntityDeleteOrUpdateAdapter<TransactionEntity> __updateAdapterOfTransactionEntity;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfTransactionEntity = new EntityInsertAdapter<TransactionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `transactions` (`id`,`userId`,`type`,`amount`,`currency`,`status`,`transactionHash`,`metadata`,`createdAt`,`completedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getUserId());
        }
        if (entity.getType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getType());
        }
        statement.bindDouble(4, entity.getAmount());
        if (entity.getCurrency() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getCurrency());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getStatus());
        }
        if (entity.getTransactionHash() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getTransactionHash());
        }
        if (entity.getMetadata() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getMetadata());
        }
        statement.bindLong(9, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getCompletedAt());
        }
      }
    };
    this.__deleteAdapterOfTransactionEntity = new EntityDeleteOrUpdateAdapter<TransactionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `transactions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTransactionEntity = new EntityDeleteOrUpdateAdapter<TransactionEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transactions` SET `id` = ?,`userId` = ?,`type` = ?,`amount` = ?,`currency` = ?,`status` = ?,`transactionHash` = ?,`metadata` = ?,`createdAt` = ?,`completedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getUserId());
        }
        if (entity.getType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getType());
        }
        statement.bindDouble(4, entity.getAmount());
        if (entity.getCurrency() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getCurrency());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getStatus());
        }
        if (entity.getTransactionHash() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getTransactionHash());
        }
        if (entity.getMetadata() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getMetadata());
        }
        statement.bindLong(9, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getCompletedAt());
        }
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insertTransaction(final TransactionEntity transaction,
      final Continuation<? super Unit> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfTransactionEntity.insert(_connection, transaction);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object deleteTransaction(final TransactionEntity transaction,
      final Continuation<? super Unit> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfTransactionEntity.handle(_connection, transaction);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateTransaction(final TransactionEntity transaction,
      final Continuation<? super Unit> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfTransactionEntity.handle(_connection, transaction);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getTransactionsByUserId(final String userId,
      final Continuation<? super List<TransactionEntity>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? ORDER BY createdAt DESC";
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
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTransactionHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionHash");
        final int _columnIndexOfMetadata = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "metadata");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final int _columnIndexOfCompletedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completedAt");
        final List<TransactionEntity> _result = new ArrayList<TransactionEntity>();
        while (_stmt.step()) {
          final TransactionEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final String _tmpTransactionHash;
          if (_stmt.isNull(_columnIndexOfTransactionHash)) {
            _tmpTransactionHash = null;
          } else {
            _tmpTransactionHash = _stmt.getText(_columnIndexOfTransactionHash);
          }
          final String _tmpMetadata;
          if (_stmt.isNull(_columnIndexOfMetadata)) {
            _tmpMetadata = null;
          } else {
            _tmpMetadata = _stmt.getText(_columnIndexOfMetadata);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          final Long _tmpCompletedAt;
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null;
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt);
          }
          _item = new TransactionEntity(_tmpId,_tmpUserId,_tmpType,_tmpAmount,_tmpCurrency,_tmpStatus,_tmpTransactionHash,_tmpMetadata,_tmpCreatedAt,_tmpCompletedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<TransactionEntity>> getTransactionsByUserIdFlow(final String userId,
      final int limit) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? ORDER BY createdAt DESC LIMIT ?";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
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
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTransactionHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionHash");
        final int _columnIndexOfMetadata = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "metadata");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final int _columnIndexOfCompletedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completedAt");
        final List<TransactionEntity> _result = new ArrayList<TransactionEntity>();
        while (_stmt.step()) {
          final TransactionEntity _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final String _tmpTransactionHash;
          if (_stmt.isNull(_columnIndexOfTransactionHash)) {
            _tmpTransactionHash = null;
          } else {
            _tmpTransactionHash = _stmt.getText(_columnIndexOfTransactionHash);
          }
          final String _tmpMetadata;
          if (_stmt.isNull(_columnIndexOfMetadata)) {
            _tmpMetadata = null;
          } else {
            _tmpMetadata = _stmt.getText(_columnIndexOfMetadata);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          final Long _tmpCompletedAt;
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null;
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt);
          }
          _item = new TransactionEntity(_tmpId,_tmpUserId,_tmpType,_tmpAmount,_tmpCurrency,_tmpStatus,_tmpTransactionHash,_tmpMetadata,_tmpCreatedAt,_tmpCompletedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getTransactionById(final long transactionId,
      final Continuation<? super TransactionEntity> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE id = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, transactionId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTransactionHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionHash");
        final int _columnIndexOfMetadata = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "metadata");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final int _columnIndexOfCompletedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "completedAt");
        final TransactionEntity _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final String _tmpTransactionHash;
          if (_stmt.isNull(_columnIndexOfTransactionHash)) {
            _tmpTransactionHash = null;
          } else {
            _tmpTransactionHash = _stmt.getText(_columnIndexOfTransactionHash);
          }
          final String _tmpMetadata;
          if (_stmt.isNull(_columnIndexOfMetadata)) {
            _tmpMetadata = null;
          } else {
            _tmpMetadata = _stmt.getText(_columnIndexOfMetadata);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          final Long _tmpCompletedAt;
          if (_stmt.isNull(_columnIndexOfCompletedAt)) {
            _tmpCompletedAt = null;
          } else {
            _tmpCompletedAt = _stmt.getLong(_columnIndexOfCompletedAt);
          }
          _result = new TransactionEntity(_tmpId,_tmpUserId,_tmpType,_tmpAmount,_tmpCurrency,_tmpStatus,_tmpTransactionHash,_tmpMetadata,_tmpCreatedAt,_tmpCompletedAt);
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
