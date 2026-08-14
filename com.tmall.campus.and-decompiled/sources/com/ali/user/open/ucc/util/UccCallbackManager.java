package com.ali.user.open.ucc.util;

import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.ucc.UccCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class UccCallbackManager {
    private static Map<String, List<LoginCallback>> trustLoginCallbacks = new ConcurrentHashMap();
    private static Map<String, List<UccCallback>> uccCallbacks = new ConcurrentHashMap();

    public static synchronized void registerTrustLoginUccCallback(String str, LoginCallback loginCallback) {
        if (loginCallback != null) {
            try {
                List<LoginCallback> arrayList = trustLoginCallbacks.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(loginCallback);
                trustLoginCallbacks.put(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized List<LoginCallback> getTrustLoginCallbackWithSite(String str) {
        return trustLoginCallbacks.get(str);
    }

    public static synchronized void unregisterTrustLoginCallback(String str) {
        trustLoginCallbacks.remove(str);
    }

    public static synchronized void registerUccCallback(String str, UccCallback uccCallback) {
        if (uccCallback != null) {
            try {
                List<UccCallback> arrayList = uccCallbacks.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(uccCallback);
                uccCallbacks.put(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized List<UccCallback> getUccCallbackWithSite(String str) {
        return uccCallbacks.get(str);
    }

    public static synchronized void unregisterUccCallback(String str) {
        uccCallbacks.remove(str);
    }
}
