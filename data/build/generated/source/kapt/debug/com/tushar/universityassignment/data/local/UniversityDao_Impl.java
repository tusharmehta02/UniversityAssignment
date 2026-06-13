package com.tushar.universityassignment.data.local;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class UniversityDao_Impl implements UniversityDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<UniversityEntity> __insertAdapterOfUniversityEntity;

  private final Converters __converters = new Converters();

  public UniversityDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfUniversityEntity = new EntityInsertAdapter<UniversityEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `universities` (`id`,`name`,`country`,`alphaTwoCode`,`stateProvince`,`domains`,`webPages`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final UniversityEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getCountry() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getCountry());
        }
        if (entity.getAlphaTwoCode() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getAlphaTwoCode());
        }
        if (entity.getStateProvince() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getStateProvince());
        }
        final String _tmp = __converters.fromStringList(entity.getDomains());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, _tmp);
        }
        final String _tmp_1 = __converters.fromStringList(entity.getWebPages());
        if (_tmp_1 == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, _tmp_1);
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<UniversityEntity> universities,
      final Continuation<? super Unit> $completion) {
    if (universities == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfUniversityEntity.insert(_connection, universities);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object replaceAll(final List<UniversityEntity> universities,
      final Continuation<? super Unit> $completion) {
    return DBUtil.performInTransactionSuspending(__db, (_cont) -> {
      return UniversityDao.DefaultImpls.replaceAll(UniversityDao_Impl.this, universities, _cont);
    }, $completion);
  }

  @Override
  public Object getAll(final Continuation<? super List<UniversityEntity>> $completion) {
    final String _sql = "SELECT * FROM universities";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfCountry = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "country");
        final int _columnIndexOfAlphaTwoCode = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alphaTwoCode");
        final int _columnIndexOfStateProvince = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "stateProvince");
        final int _columnIndexOfDomains = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "domains");
        final int _columnIndexOfWebPages = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "webPages");
        final List<UniversityEntity> _result = new ArrayList<UniversityEntity>();
        while (_stmt.step()) {
          final UniversityEntity _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpCountry;
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null;
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry);
          }
          final String _tmpAlphaTwoCode;
          if (_stmt.isNull(_columnIndexOfAlphaTwoCode)) {
            _tmpAlphaTwoCode = null;
          } else {
            _tmpAlphaTwoCode = _stmt.getText(_columnIndexOfAlphaTwoCode);
          }
          final String _tmpStateProvince;
          if (_stmt.isNull(_columnIndexOfStateProvince)) {
            _tmpStateProvince = null;
          } else {
            _tmpStateProvince = _stmt.getText(_columnIndexOfStateProvince);
          }
          final List<String> _tmpDomains;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfDomains)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfDomains);
          }
          _tmpDomains = __converters.toStringList(_tmp);
          final List<String> _tmpWebPages;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfWebPages)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfWebPages);
          }
          _tmpWebPages = __converters.toStringList(_tmp_1);
          _item = new UniversityEntity(_tmpId,_tmpName,_tmpCountry,_tmpAlphaTwoCode,_tmpStateProvince,_tmpDomains,_tmpWebPages);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM universities";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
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
