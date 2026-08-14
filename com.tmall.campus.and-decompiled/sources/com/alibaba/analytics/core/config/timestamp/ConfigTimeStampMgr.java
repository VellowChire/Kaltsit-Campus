package com.alibaba.analytics.core.config.timestamp;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigTimeStampMgr {
    public static ConfigTimeStampMgr instance;
    public static Map<String, String> mKvMap = Collections.synchronizedMap(new HashMap());
    public ScheduledFuture future;
    public Runnable storeTask = new Runnable() { // from class: com.alibaba.analytics.core.config.timestamp.ConfigTimeStampMgr.1
        @Override // java.lang.Runnable
        public void run() {
            if (Variables.getInstance().getContext() != null) {
                ArrayList arrayList = new ArrayList(ConfigTimeStampMgr.mKvMap.size());
                for (String str : ConfigTimeStampMgr.mKvMap.keySet()) {
                    arrayList.add(new TimeStampEntity(str, (String) ConfigTimeStampMgr.mKvMap.get(str)));
                }
                Variables.getInstance().getDbMgr().clear(TimeStampEntity.class);
                Variables.getInstance().getDbMgr().insert(arrayList);
                return;
            }
            Logger.m1873w("storeTask.run()", AtomString.ATOM_EXT_context, null);
        }
    };

    public ConfigTimeStampMgr() {
        List<? extends Entity> listFind;
        if (Variables.getInstance().getContext() == null || (listFind = Variables.getInstance().getDbMgr().find(TimeStampEntity.class, null, null, -1)) == null) {
            return;
        }
        for (int i = 0; i < listFind.size(); i++) {
            mKvMap.put(((TimeStampEntity) listFind.get(i)).namespace, ((TimeStampEntity) listFind.get(i)).timestamp);
        }
    }

    public static synchronized ConfigTimeStampMgr getInstance() {
        try {
            if (instance == null) {
                instance = new ConfigTimeStampMgr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void put(String str, String str2) {
        mKvMap.put(str, str2);
        this.future = TaskExecutor.getInstance().schedule(this.future, this.storeTask, 10000L);
    }

    public String get(String str) {
        String str2 = mKvMap.get(str);
        return TextUtils.isEmpty(str2) ? "0" : str2;
    }
}
