package com.taobao.application.common.impl;

import com.taobao.application.common.IAppPreferences;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class AppPreferencesImpl implements IAppPreferences {
    public static final AppPreferencesImpl instance = new AppPreferencesImpl();
    public final Map<String, Object> map = new ConcurrentHashMap();

    public static AppPreferencesImpl instance() {
        return instance;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public int getInt(String str, int i) {
        Integer num = (Integer) getValue(str);
        return num != null ? num.intValue() : i;
    }

    public void putInt(String str, int i) {
        putValue(str, Integer.valueOf(i));
    }

    @Override // com.taobao.application.common.IAppPreferences
    public long getLong(String str, long j) {
        Long l = (Long) getValue(str);
        return l != null ? l.longValue() : j;
    }

    public void putLong(String str, long j) {
        putValue(str, Long.valueOf(j));
    }

    @Override // com.taobao.application.common.IAppPreferences
    public String getString(String str, String str2) {
        String str3 = (String) getValue(str);
        return str3 != null ? str3 : str2;
    }

    public void putString(String str, String str2) {
        putValue(str, str2);
    }

    public void remove(String str) {
        if (str == null) {
            return;
        }
        this.map.remove(str);
    }

    @Override // com.taobao.application.common.IAppPreferences
    public boolean getBoolean(String str, boolean z) {
        Boolean bool = (Boolean) getValue(str);
        return bool != null ? bool.booleanValue() : z;
    }

    public void putBoolean(String str, boolean z) {
        putValue(str, Boolean.valueOf(z));
    }

    public final <T> T getValue(String str) {
        return (T) this.map.get(str);
    }

    public final void putValue(String str, Object obj) {
        Object objPut;
        if (str != null && obj != null && (objPut = this.map.put(str, obj)) != null && objPut.getClass() != obj.getClass()) {
            throw new IllegalArgumentException(String.format("new value type:%s != old value type:%s", obj.getClass(), objPut.getClass()));
        }
    }
}
