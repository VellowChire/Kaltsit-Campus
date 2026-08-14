package com.taobao.android.weex_framework.module.builtin;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WXStorageHolder {
    private static final WeakHashMap<Object, WXStorageHolder> sMap = new WeakHashMap<>();
    private final Map<String, String> mStorage = new ConcurrentHashMap();

    private static synchronized WXStorageHolder get(Object obj) {
        WXStorageHolder wXStorageHolder;
        WeakHashMap<Object, WXStorageHolder> weakHashMap = sMap;
        wXStorageHolder = weakHashMap.get(obj);
        if (wXStorageHolder == null) {
            wXStorageHolder = new WXStorageHolder();
            weakHashMap.put(obj, wXStorageHolder);
        }
        return wXStorageHolder;
    }

    public static String getItem(Object obj, String str) {
        return get(obj).mStorage.get(str);
    }

    public static void setItem(Object obj, String str, String str2) {
        Map<String, String> map = get(obj).mStorage;
        if (str2 == null) {
            map.remove(str);
        } else {
            map.put(str, str2);
        }
    }

    public static void removeItem(Object obj, String str) {
        get(obj).mStorage.remove(str);
    }
}
