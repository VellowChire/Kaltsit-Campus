package com.tmall.campus.baseschool.p1485db.dao;

import androidx.room.Dao;
import androidx.room.Query;
import com.tmall.campus.baseapi.database.BaseDao;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusDao.kt */
/* JADX INFO: loaded from: classes7.dex */
@Dao
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\nH'¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/baseschool/db/dao/CampusDao;", "Lcom/tmall/campus/baseapi/database/BaseDao;", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "()V", "getAllValidCampus", "", "getCampusSize", "", "queryCampusById", "campusId", "", "queryCampusByName", "name", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class CampusDao extends BaseDao<CampusEntity> {
    @Query("SELECT * FROM campus_area_info WHERE status ='valid'")
    @Nullable
    public abstract List<CampusEntity> getAllValidCampus();

    @Query("SELECT COUNT(*) FROM campus_area_info")
    public abstract int getCampusSize();

    @Query("SELECT * FROM campus_area_info WHERE ID = :campusId AND status ='valid'")
    @Nullable
    public abstract CampusEntity queryCampusById(@NotNull String campusId);

    @Query("SELECT * FROM campus_area_info WHERE campusName LIKE :name AND status ='valid'")
    @Nullable
    public abstract List<CampusEntity> queryCampusByName(@NotNull String name);
}
