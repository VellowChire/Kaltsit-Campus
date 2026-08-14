package com.taobao.tao.remotebusiness;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class RequestPoolManager {
    public static ConcurrentHashMap<String, RequestPool> poolConcurrentHashMap = new ConcurrentHashMap<>();

    public static RequestPool getPool(String str) {
        RequestPool requestPool = poolConcurrentHashMap.get(str);
        if (requestPool == null) {
            synchronized (RequestPoolManager.class) {
                try {
                    requestPool = poolConcurrentHashMap.get(str);
                    if (requestPool == null) {
                        requestPool = new RequestPool();
                        poolConcurrentHashMap.put(str, requestPool);
                    }
                } finally {
                }
            }
        }
        return requestPool;
    }
}
