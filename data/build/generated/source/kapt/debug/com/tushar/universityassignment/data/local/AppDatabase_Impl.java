package com.tushar.universityassignment.data.local;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UniversityDao _universityDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "1b7d9c95e279b2aa7ed3d82d295ecc95", "bc309546dc9ef94ee87e09cbf587b7ed") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `universities` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `country` TEXT NOT NULL, `alphaTwoCode` TEXT NOT NULL, `stateProvince` TEXT, `domains` TEXT NOT NULL, `webPages` TEXT NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1b7d9c95e279b2aa7ed3d82d295ecc95')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `universities`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsUniversities = new HashMap<String, TableInfo.Column>(7);
        _columnsUniversities.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("country", new TableInfo.Column("country", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("alphaTwoCode", new TableInfo.Column("alphaTwoCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("stateProvince", new TableInfo.Column("stateProvince", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("domains", new TableInfo.Column("domains", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUniversities.put("webPages", new TableInfo.Column("webPages", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysUniversities = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesUniversities = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUniversities = new TableInfo("universities", _columnsUniversities, _foreignKeysUniversities, _indicesUniversities);
        final TableInfo _existingUniversities = TableInfo.read(connection, "universities");
        if (!_infoUniversities.equals(_existingUniversities)) {
          return new RoomOpenDelegate.ValidationResult(false, "universities(com.tushar.universityassignment.data.local.UniversityEntity).\n"
                  + " Expected:\n" + _infoUniversities + "\n"
                  + " Found:\n" + _existingUniversities);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "universities");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "universities");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UniversityDao.class, UniversityDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UniversityDao universityDao() {
    if (_universityDao != null) {
      return _universityDao;
    } else {
      synchronized(this) {
        if(_universityDao == null) {
          _universityDao = new UniversityDao_Impl(this);
        }
        return _universityDao;
      }
    }
  }
}
