package com.taobao.themis.kernel;

import androidx.annotation.Nullable;
import com.taobao.themis.kernel.basic.TMSLogger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class DataStore {
    public final Map<Class<?>, Object> mDataStore = new ConcurrentHashMap();
    public final String TAG = "DataStore";
    public final Map<String, Object> mValueStoreMap = new ConcurrentHashMap();

    public String getStringValue(String str) {
        Object obj = this.mValueStoreMap.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (String) obj;
        } catch (Throwable th) {
            TMSLogger.m78604e("DataStore", "getStringValue error!", th);
            return null;
        }
    }

    public void putStringValue(String str, String str2) {
        if (str2 == null) {
            this.mValueStoreMap.remove(str);
        } else {
            this.mValueStoreMap.put(str, str2);
        }
    }

    public void clear() {
        this.mDataStore.clear();
        this.mValueStoreMap.clear();
    }

    @Nullable
    public <T> T getData(Class<T> cls) {
        return (T) this.mDataStore.get(cls);
    }

    public <T> void setData(Class<T> cls, @Nullable T t) {
        if (t != null) {
            this.mDataStore.put(cls, t);
        }
    }
}
