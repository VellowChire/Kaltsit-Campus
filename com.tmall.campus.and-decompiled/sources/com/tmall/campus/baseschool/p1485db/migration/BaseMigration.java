package com.tmall.campus.baseschool.p1485db.migration;

import android.content.ContentValues;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p006db.SupportSQLiteDatabase;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.baseschool.SchoolLogger;
import com.tmall.campus.baseschool.p1485db.database.AssetsDataBase;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseMigration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/baseschool/db/migration/BaseMigration;", "Landroidx/room/migration/Migration;", "startVersion", "", "(I)V", "cleanTempDBFile", "", "migrate", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "patchInsert", "newDataList", "", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "Companion", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBaseMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMigration.kt\ncom/tmall/campus/baseschool/db/migration/BaseMigration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1855#2,2:77\n*S KotlinDebug\n*F\n+ 1 BaseMigration.kt\ncom/tmall/campus/baseschool/db/migration/BaseMigration\n*L\n44#1:77,2\n*E\n"})
public abstract class BaseMigration extends Migration {
    public BaseMigration(int i) {
        super(i, 7);
    }

    @Override // androidx.room.migration.Migration
    public void migrate(@NotNull SupportSQLiteDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        RoomDatabase roomDatabaseBuild = null;
        try {
            try {
                cleanTempDBFile();
                roomDatabaseBuild = Room.databaseBuilder(AppInfo.getAppContext(), AssetsDataBase.class, "temp_school.db").createFromAsset("tc_school.db").build();
                patchInsert(database, ((AssetsDataBase) roomDatabaseBuild).schoolDao().getAllValidCampus());
            } catch (Exception e) {
                SchoolLogger.INSTANCE.reportCreateError("db migrate failed " + e.getMessage());
                if (roomDatabaseBuild != null) {
                }
            }
        } finally {
            if (roomDatabaseBuild != null) {
                roomDatabaseBuild.close();
            }
            cleanTempDBFile();
        }
    }

    public final void patchInsert(SupportSQLiteDatabase database, List<CampusEntity> newDataList) {
        try {
            database.beginTransaction();
            if (newDataList != null) {
                for (CampusEntity campusEntity : newDataList) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ID", campusEntity.getId());
                    contentValues.put("schoolId", campusEntity.getSchoolId());
                    contentValues.put("provinceName", campusEntity.getProvinceName());
                    contentValues.put("cityName", campusEntity.getCityName());
                    contentValues.put("districtName", campusEntity.getDistrictName());
                    contentValues.put("provinceCode", campusEntity.getProvinceCode());
                    contentValues.put("cityCode", campusEntity.getCityCode());
                    contentValues.put("districtCode", campusEntity.getDistrictCode());
                    contentValues.put("detailedAddress", campusEntity.getDetailedAddress());
                    contentValues.put("campusName", campusEntity.getCampusName());
                    contentValues.put("campusType", campusEntity.getCampusType());
                    contentValues.put("longitude", campusEntity.getLongitude());
                    contentValues.put("latitude", campusEntity.getLatitude());
                    contentValues.put("appEnv", campusEntity.getAppEnv());
                    contentValues.put("status", campusEntity.getStatus());
                    contentValues.put(ProtocolConst.KEY_FEATURES, campusEntity.getFeatures());
                    database.insert("campus_area_info", 5, contentValues);
                }
            }
            database.setTransactionSuccessful();
            database.endTransaction();
        } catch (Throwable th) {
            database.endTransaction();
            throw th;
        }
    }

    public final void cleanTempDBFile() {
        boolean zDeleteDatabase = AppInfo.getAppContext().deleteDatabase("temp_school.db");
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default("temp db file clean result: " + zDeleteDatabase, 0, 2, null);
        }
    }
}
