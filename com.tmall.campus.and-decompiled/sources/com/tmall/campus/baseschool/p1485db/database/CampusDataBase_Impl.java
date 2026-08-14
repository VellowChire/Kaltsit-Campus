package com.tmall.campus.baseschool.p1485db.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p006db.SupportSQLiteDatabase;
import androidx.sqlite.p006db.SupportSQLiteOpenHelper;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.baseschool.p1485db.dao.CampusDao;
import com.tmall.campus.baseschool.p1485db.dao.CampusDao_CampusDataBase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class CampusDataBase_Impl extends CampusDataBase {
    public volatile CampusDao _campusDao;

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(7) { // from class: com.tmall.campus.baseschool.db.database.CampusDataBase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `campus_area_info` (`ID` TEXT NOT NULL, `schoolId` TEXT, `provinceName` TEXT, `cityName` TEXT, `districtName` TEXT, `provinceCode` TEXT, `cityCode` TEXT, `districtCode` TEXT, `detailedAddress` TEXT, `campusName` TEXT, `campusType` TEXT, `longitude` TEXT, `latitude` TEXT, `appEnv` TEXT, `status` TEXT, `features` TEXT, PRIMARY KEY(`ID`))");
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '2b7f658ce37919354e8e62a544a6d9df')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `campus_area_info`");
                if (((RoomDatabase) CampusDataBase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase _db) {
                if (((RoomDatabase) CampusDataBase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase _db) {
                ((RoomDatabase) CampusDataBase_Impl.this).mDatabase = _db;
                CampusDataBase_Impl.this.internalInitInvalidationTracker(_db);
                if (((RoomDatabase) CampusDataBase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) CampusDataBase_Impl.this).mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(16);
                map.put("ID", new TableInfo.Column("ID", "TEXT", true, 1, null, 1));
                map.put("schoolId", new TableInfo.Column("schoolId", "TEXT", false, 0, null, 1));
                map.put("provinceName", new TableInfo.Column("provinceName", "TEXT", false, 0, null, 1));
                map.put("cityName", new TableInfo.Column("cityName", "TEXT", false, 0, null, 1));
                map.put("districtName", new TableInfo.Column("districtName", "TEXT", false, 0, null, 1));
                map.put("provinceCode", new TableInfo.Column("provinceCode", "TEXT", false, 0, null, 1));
                map.put("cityCode", new TableInfo.Column("cityCode", "TEXT", false, 0, null, 1));
                map.put("districtCode", new TableInfo.Column("districtCode", "TEXT", false, 0, null, 1));
                map.put("detailedAddress", new TableInfo.Column("detailedAddress", "TEXT", false, 0, null, 1));
                map.put("campusName", new TableInfo.Column("campusName", "TEXT", false, 0, null, 1));
                map.put("campusType", new TableInfo.Column("campusType", "TEXT", false, 0, null, 1));
                map.put("longitude", new TableInfo.Column("longitude", "TEXT", false, 0, null, 1));
                map.put("latitude", new TableInfo.Column("latitude", "TEXT", false, 0, null, 1));
                map.put("appEnv", new TableInfo.Column("appEnv", "TEXT", false, 0, null, 1));
                map.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, 1));
                map.put(ProtocolConst.KEY_FEATURES, new TableInfo.Column(ProtocolConst.KEY_FEATURES, "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("campus_area_info", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, "campus_area_info");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "campus_area_info(com.tmall.campus.baseschool.db.entity.CampusEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "2b7f658ce37919354e8e62a544a6d9df", "391818c876453fa985de1e74ff30ce9b")).build());
    }

    @Override // androidx.room.RoomDatabase
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "campus_area_info");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `campus_area_info`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(CampusDao.class, CampusDao_CampusDataBase_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.tmall.campus.baseschool.p1485db.database.CampusDataBase
    public CampusDao schoolDao() {
        CampusDao campusDao;
        if (this._campusDao != null) {
            return this._campusDao;
        }
        synchronized (this) {
            try {
                if (this._campusDao == null) {
                    this._campusDao = new CampusDao_CampusDataBase_Impl(this);
                }
                campusDao = this._campusDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return campusDao;
    }
}
