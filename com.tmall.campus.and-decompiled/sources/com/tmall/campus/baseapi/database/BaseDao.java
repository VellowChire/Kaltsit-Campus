package com.tmall.campus.baseapi.database;

import androidx.room.Insert;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseDao.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/baseapi/database/BaseDao;", "T", "", "", "data", "", "insert", "(Ljava/util/List;)Ljava/util/List;", "<init>", "()V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseDao<T> {
    @Insert(onConflict = 1)
    @NotNull
    public abstract List<Long> insert(@NotNull List<? extends T> data);
}
