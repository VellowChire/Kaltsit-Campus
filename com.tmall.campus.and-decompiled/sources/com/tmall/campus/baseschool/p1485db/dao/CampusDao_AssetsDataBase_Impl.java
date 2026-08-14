package com.tmall.campus.baseschool.p1485db.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p006db.SupportSQLiteStatement;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class CampusDao_AssetsDataBase_Impl extends CampusDao {
    public final RoomDatabase __db;
    public final EntityDeletionOrUpdateAdapter<CampusEntity> __deletionAdapterOfCampusEntity;
    public final EntityInsertionAdapter<CampusEntity> __insertionAdapterOfCampusEntity;
    public final EntityDeletionOrUpdateAdapter<CampusEntity> __updateAdapterOfCampusEntity;

    public CampusDao_AssetsDataBase_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfCampusEntity = new EntityInsertionAdapter<CampusEntity>(__db) { // from class: com.tmall.campus.baseschool.db.dao.CampusDao_AssetsDataBase_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `campus_area_info` (`ID`,`schoolId`,`provinceName`,`cityName`,`districtName`,`provinceCode`,`cityCode`,`districtCode`,`detailedAddress`,`campusName`,`campusType`,`longitude`,`latitude`,`appEnv`,`status`,`features`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, CampusEntity value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getId());
                }
                if (value.getSchoolId() == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.getSchoolId());
                }
                if (value.getProvinceName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getProvinceName());
                }
                if (value.getCityName() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getCityName());
                }
                if (value.getDistrictName() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getDistrictName());
                }
                if (value.getProvinceCode() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getProvinceCode());
                }
                if (value.getCityCode() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getCityCode());
                }
                if (value.getDistrictCode() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getDistrictCode());
                }
                if (value.getDetailedAddress() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getDetailedAddress());
                }
                if (value.getCampusName() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getCampusName());
                }
                if (value.getCampusType() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getCampusType());
                }
                if (value.getLongitude() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getLongitude());
                }
                if (value.getLatitude() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getLatitude());
                }
                if (value.getAppEnv() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getAppEnv());
                }
                if (value.getStatus() == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.getStatus());
                }
                if (value.getFeatures() == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.getFeatures());
                }
            }
        };
        this.__deletionAdapterOfCampusEntity = new EntityDeletionOrUpdateAdapter<CampusEntity>(__db) { // from class: com.tmall.campus.baseschool.db.dao.CampusDao_AssetsDataBase_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `campus_area_info` WHERE `ID` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, CampusEntity value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getId());
                }
            }
        };
        this.__updateAdapterOfCampusEntity = new EntityDeletionOrUpdateAdapter<CampusEntity>(__db) { // from class: com.tmall.campus.baseschool.db.dao.CampusDao_AssetsDataBase_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `campus_area_info` SET `ID` = ?,`schoolId` = ?,`provinceName` = ?,`cityName` = ?,`districtName` = ?,`provinceCode` = ?,`cityCode` = ?,`districtCode` = ?,`detailedAddress` = ?,`campusName` = ?,`campusType` = ?,`longitude` = ?,`latitude` = ?,`appEnv` = ?,`status` = ?,`features` = ? WHERE `ID` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, CampusEntity value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getId());
                }
                if (value.getSchoolId() == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.getSchoolId());
                }
                if (value.getProvinceName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getProvinceName());
                }
                if (value.getCityName() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getCityName());
                }
                if (value.getDistrictName() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getDistrictName());
                }
                if (value.getProvinceCode() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getProvinceCode());
                }
                if (value.getCityCode() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getCityCode());
                }
                if (value.getDistrictCode() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getDistrictCode());
                }
                if (value.getDetailedAddress() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getDetailedAddress());
                }
                if (value.getCampusName() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getCampusName());
                }
                if (value.getCampusType() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getCampusType());
                }
                if (value.getLongitude() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getLongitude());
                }
                if (value.getLatitude() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getLatitude());
                }
                if (value.getAppEnv() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getAppEnv());
                }
                if (value.getStatus() == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.getStatus());
                }
                if (value.getFeatures() == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.getFeatures());
                }
                if (value.getId() == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.getId());
                }
            }
        };
    }

    @Override // com.tmall.campus.baseapi.database.BaseDao
    public List<Long> insert(final List<? extends CampusEntity> arg0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.__insertionAdapterOfCampusEntity.insertAndReturnIdsList(arg0);
            this.__db.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.tmall.campus.baseschool.p1485db.dao.CampusDao
    public List<CampusEntity> queryCampusByName(final String name) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        String string;
        int i;
        String string2;
        int i2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM campus_area_info WHERE campusName LIKE ? AND status ='valid'", 1);
        if (name == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, name);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ID");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schoolId");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceName");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityName");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtName");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceCode");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityCode");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtCode");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "detailedAddress");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusName");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusType");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "longitude");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "latitude");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "appEnv");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ProtocolConst.KEY_FEATURES);
                int i3 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string3 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                    String string4 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                    String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                    String string6 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                    String string7 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                    String string8 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                    String string9 = cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7);
                    String string10 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                    String string11 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                    String string12 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                    String string13 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                    String string14 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                        i = i3;
                        string = null;
                    } else {
                        string = cursorQuery.getString(columnIndexOrThrow13);
                        i = i3;
                    }
                    String string15 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                    int i4 = columnIndexOrThrow15;
                    int i5 = columnIndexOrThrow;
                    String string16 = cursorQuery.isNull(i4) ? null : cursorQuery.getString(i4);
                    int i6 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i6)) {
                        i2 = i6;
                        string2 = null;
                    } else {
                        string2 = cursorQuery.getString(i6);
                        i2 = i6;
                    }
                    arrayList.add(new CampusEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string, string15, string16, string2));
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow15 = i4;
                    columnIndexOrThrow16 = i2;
                    i3 = i;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.tmall.campus.baseschool.p1485db.dao.CampusDao
    public List<CampusEntity> getAllValidCampus() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        String string;
        int i;
        String string2;
        int i2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM campus_area_info WHERE status ='valid'", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ID");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schoolId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceName");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityName");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtName");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceCode");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityCode");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtCode");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "detailedAddress");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "longitude");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "latitude");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "appEnv");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ProtocolConst.KEY_FEATURES);
            int i3 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                String string3 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                String string4 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                String string5 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                String string6 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                String string7 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                String string8 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                String string9 = cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7);
                String string10 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                String string11 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                String string12 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                String string13 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                String string14 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                if (cursorQuery.isNull(columnIndexOrThrow13)) {
                    i = i3;
                    string = null;
                } else {
                    string = cursorQuery.getString(columnIndexOrThrow13);
                    i = i3;
                }
                String string15 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow;
                String string16 = cursorQuery.isNull(i4) ? null : cursorQuery.getString(i4);
                int i6 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i6)) {
                    i2 = i6;
                    string2 = null;
                } else {
                    string2 = cursorQuery.getString(i6);
                    i2 = i6;
                }
                arrayList.add(new CampusEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string, string15, string16, string2));
                columnIndexOrThrow = i5;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow16 = i2;
                i3 = i;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.tmall.campus.baseschool.p1485db.dao.CampusDao
    public int getCampusSize() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM campus_area_info", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.tmall.campus.baseschool.p1485db.dao.CampusDao
    public CampusEntity queryCampusById(final String campusId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        CampusEntity campusEntity;
        String string;
        int i;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM campus_area_info WHERE ID = ? AND status ='valid'", 1);
        if (campusId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, campusId);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "ID");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schoolId");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceName");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityName");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtName");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "provinceCode");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cityCode");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "districtCode");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "detailedAddress");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusName");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "campusType");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "longitude");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "latitude");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "appEnv");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ProtocolConst.KEY_FEATURES);
            if (cursorQuery.moveToFirst()) {
                String string2 = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                String string3 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                String string4 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                String string5 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                String string6 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                String string7 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                String string8 = cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7);
                String string9 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                String string10 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                String string11 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                String string12 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                String string13 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                String string14 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                if (cursorQuery.isNull(columnIndexOrThrow14)) {
                    i = columnIndexOrThrow15;
                    string = null;
                } else {
                    string = cursorQuery.getString(columnIndexOrThrow14);
                    i = columnIndexOrThrow15;
                }
                campusEntity = new CampusEntity(string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string, cursorQuery.isNull(i) ? null : cursorQuery.getString(i), cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
            } else {
                campusEntity = null;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return campusEntity;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
