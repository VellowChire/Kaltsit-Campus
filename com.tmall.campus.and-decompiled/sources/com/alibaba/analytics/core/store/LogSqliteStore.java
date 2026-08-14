package com.alibaba.analytics.core.store;

import android.content.Context;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.utils.Logger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LogSqliteStore implements ILogStore {
    public LogSqliteStore(Context context) {
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized boolean insert(List<Log> list) {
        Variables.getInstance().getDbMgr().insert(list);
        return true;
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized int delete(List<Log> list) {
        return Variables.getInstance().getDbMgr().delete(list);
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized List<Log> get(int i) {
        return Variables.getInstance().getDbMgr().find(Log.class, null, "priority DESC , time DESC ", i);
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized int count() {
        return Variables.getInstance().getDbMgr().count(Log.class);
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized int clearOldLogByField(String str, String str2) {
        Logger.m1863d();
        return Variables.getInstance().getDbMgr().delete(Log.class, str + "< ?", new String[]{str2});
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized int clearOldLogByCount(int i) {
        String tablename;
        Logger.m1863d();
        tablename = Variables.getInstance().getDbMgr().getTablename(Log.class);
        return Variables.getInstance().getDbMgr().delete(Log.class, " _id in ( select _id from " + tablename + "  ORDER BY " + RemoteMessageConst.Notification.PRIORITY + " ASC , _id ASC LIMIT " + i + " )", null);
    }

    @Override // com.alibaba.analytics.core.store.ILogStore
    public synchronized void updateLogPriority(List<Log> list) {
        Variables.getInstance().getDbMgr().updateLogPriority(list);
    }
}
