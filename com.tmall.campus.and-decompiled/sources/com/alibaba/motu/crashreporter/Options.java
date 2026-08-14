package com.alibaba.motu.crashreporter;

import com.alibaba.motu.crashreporter.Options.Option;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Options<T extends Option> {
    public Map<String, T> mData;

    public static class Option {
        public String name;
        public boolean readOnly;
        public Object value;

        public Option(String str, Object obj, boolean z) {
            this.name = str;
            this.value = obj;
            this.readOnly = z;
        }

        public Option(String str, Object obj) {
            this(str, obj, false);
        }
    }

    public Options(boolean z) {
        if (z) {
            this.mData = new ConcurrentHashMap();
        } else {
            this.mData = new HashMap();
        }
    }

    public void add(T t) {
        if (t == null || !StringUtils.isNotBlank(t.name) || t.value == null) {
            return;
        }
        T t2 = this.mData.get(t.name);
        if (t2 == null || !(t2 == null || t2.readOnly)) {
            this.mData.put(t.name, t);
        }
    }

    public Object getValue(String str) {
        T t = this.mData.get(str);
        if (t != null) {
            return t.value;
        }
        return null;
    }

    public String getString(String str, String str2) {
        try {
            Object value = getValue(str);
            if (value instanceof String) {
                return (String) value;
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    public int getInt(String str, int i) {
        Object value;
        try {
            value = getValue(str);
        } catch (Exception unused) {
        }
        if (value instanceof Integer) {
            return ((Integer) value).intValue();
        }
        if (value instanceof String) {
            return Integer.parseInt((String) value);
        }
        return i;
    }

    public boolean getBoolean(String str, boolean z) {
        try {
            Object value = getValue(str);
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Exception unused) {
        }
        return z;
    }
}
