package com.tmall.campus.baseschool.p1485db.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.tmall.campus.baseschool.p1485db.dao.CampusDao;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AssetsDataBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Database(entities = {CampusEntity.class}, exportSchema = false, version = 6)
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/baseschool/db/database/AssetsDataBase;", "Landroidx/room/RoomDatabase;", "()V", "schoolDao", "Lcom/tmall/campus/baseschool/db/dao/CampusDao;", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class AssetsDataBase extends RoomDatabase {
    @NotNull
    public abstract CampusDao schoolDao();
}
