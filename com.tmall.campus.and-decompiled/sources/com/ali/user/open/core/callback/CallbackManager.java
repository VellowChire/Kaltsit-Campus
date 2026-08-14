package com.ali.user.open.core.callback;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CallbackManager {
    private static Map<Integer, Object> staticCallbacks = new HashMap();

    public static synchronized void registerCallback(int i, Object obj) {
        if (obj != null) {
            staticCallbacks.put(Integer.valueOf(i), obj);
        }
    }

    public static synchronized Object getCallback(Integer num) {
        return staticCallbacks.get(num);
    }

    public static void unregisterCallback(int i) {
        staticCallbacks.remove(Integer.valueOf(i));
    }
}
