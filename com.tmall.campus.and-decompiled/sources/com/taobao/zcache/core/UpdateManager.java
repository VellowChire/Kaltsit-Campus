package com.taobao.zcache.core;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.PackUpdateFinishedCallback;
import com.taobao.zcache.ZCacheUpdateFinishedCallback;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class UpdateManager {
    public static final HashMap<String, HashSet<PackUpdateFinishedCallback>> _updateListeners = new HashMap<>();
    public static final ConcurrentHashMap<ZCacheUpdateFinishedCallback, Boolean> zcacheUpdateListeners = new ConcurrentHashMap<>();
    public static final AtomicBoolean isFirstUpdateFinished = new AtomicBoolean(false);

    public static void onPackUpdated(@NonNull final String str, String[] strArr) {
        final HashSet hashSet = new HashSet();
        synchronized (_updateListeners) {
            try {
                for (String str2 : strArr) {
                    HashSet<PackUpdateFinishedCallback> hashSet2 = _updateListeners.get(str2);
                    if (hashSet2 != null) {
                        hashSet.addAll(hashSet2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hashSet.size() > 0) {
            Tasks.executeTemp(new Runnable() { // from class: com.taobao.zcache.core.UpdateManager.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((PackUpdateFinishedCallback) it.next()).finish(str, null);
                    }
                }
            });
        }
    }

    public static void onZCacheUpdated(int i) {
        isFirstUpdateFinished.set(true);
        for (Map.Entry<ZCacheUpdateFinishedCallback, Boolean> entry : zcacheUpdateListeners.entrySet()) {
            entry.getKey().updateFinished(i);
            if (entry.getValue().booleanValue()) {
                zcacheUpdateListeners.remove(entry.getKey());
            }
        }
    }
}
