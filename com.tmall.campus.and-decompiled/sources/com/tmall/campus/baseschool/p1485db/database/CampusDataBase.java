package com.tmall.campus.baseschool.p1485db.database;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.tmall.campus.baseschool.p1485db.dao.CampusDao;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.baseschool.p1485db.migration.Migration1ToLatest;
import com.tmall.campus.baseschool.p1485db.migration.Migration2ToLatest;
import com.tmall.campus.baseschool.p1485db.migration.Migration3ToLatest;
import com.tmall.campus.baseschool.p1485db.migration.Migration4ToLatest;
import com.tmall.campus.baseschool.p1485db.migration.Migration5ToLatest;
import com.tmall.campus.baseschool.p1485db.migration.Migration6ToLatest;
import com.tmall.campus.utils.AppInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CampusDataBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Database(entities = {CampusEntity.class}, exportSchema = false, version = 7)
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/baseschool/db/database/CampusDataBase;", "Landroidx/room/RoomDatabase;", "()V", "schoolDao", "Lcom/tmall/campus/baseschool/db/dao/CampusDao;", "Companion", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class CampusDataBase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<CampusDataBase> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<CampusDataBase>() { // from class: com.tmall.campus.baseschool.db.database.CampusDataBase$Companion$INSTANCE$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusDataBase invoke() {
            RoomDatabase roomDatabaseBuild = Room.databaseBuilder(AppInfo.getAppContext(), CampusDataBase.class, "tc_school.db").createFromAsset("tc_school.db").enableMultiInstanceInvalidation().addMigrations(new Migration1ToLatest(), new Migration2ToLatest(), new Migration3ToLatest(), new Migration4ToLatest(), new Migration5ToLatest(), new Migration6ToLatest()).build();
            Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
            return (CampusDataBase) roomDatabaseBuild;
        }
    });

    @NotNull
    public abstract CampusDao schoolDao();

    /* JADX INFO: compiled from: CampusDataBase.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/baseschool/db/database/CampusDataBase$Companion;", "", "()V", "CURR_DB_VERSION", "", "DATABASE_NAME", "", "INSTANCE", "Lcom/tmall/campus/baseschool/db/database/CampusDataBase;", "getINSTANCE", "()Lcom/tmall/campus/baseschool/db/database/CampusDataBase;", "INSTANCE$delegate", "Lkotlin/Lazy;", "getDatabase", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final CampusDataBase getINSTANCE() {
            return (CampusDataBase) CampusDataBase.INSTANCE$delegate.getValue();
        }

        @NotNull
        public final CampusDataBase getDatabase() {
            return getINSTANCE();
        }
    }
}
