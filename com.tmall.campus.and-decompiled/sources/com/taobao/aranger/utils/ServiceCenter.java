package com.taobao.aranger.utils;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ServiceCenter {
    public static volatile ServiceCenter sInstance;
    public final ConcurrentHashMap<String, Object> mServiceMap = new ConcurrentHashMap<>();

    public static ServiceCenter getInstance() {
        if (sInstance == null) {
            synchronized (ServiceCenter.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ServiceCenter();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public Object getService(String str) {
        return this.mServiceMap.get(str);
    }

    public void putService(String str, Object obj) {
        this.mServiceMap.putIfAbsent(str, obj);
    }

    public void deleteService(List<String> list) {
        if (list == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.mServiceMap.remove(it.next());
        }
    }
}
