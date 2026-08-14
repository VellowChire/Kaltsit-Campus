package com.alibaba.analytics.core.store;

import com.alibaba.analytics.core.model.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ILogStore {
    int clearOldLogByCount(int i);

    int clearOldLogByField(String str, String str2);

    int count();

    int delete(List<Log> list);

    List<Log> get(int i);

    boolean insert(List<Log> list);

    void updateLogPriority(List<Log> list);
}
