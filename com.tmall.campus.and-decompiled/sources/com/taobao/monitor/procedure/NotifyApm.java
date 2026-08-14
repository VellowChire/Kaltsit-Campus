package com.taobao.monitor.procedure;

import androidx.annotation.RestrictTo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class NotifyApm {
    public static volatile NotifyApm instance;
    public final Map<Integer, List<OuterEventReceiver>> outerEventReceiverMap = new ConcurrentHashMap();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface OuterEventReceiver {
    }

    public static NotifyApm getInstance() {
        if (instance == null) {
            synchronized (NotifyApm.class) {
                try {
                    if (instance == null) {
                        instance = new NotifyApm();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void addOuterEventReceiver(int i, OuterEventReceiver outerEventReceiver) {
        if (outerEventReceiver != null) {
            List<OuterEventReceiver> copyOnWriteArrayList = this.outerEventReceiverMap.get(Integer.valueOf(i));
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.outerEventReceiverMap.put(Integer.valueOf(i), copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(outerEventReceiver);
        }
    }

    public void removeOuterEventReceiver(int i, OuterEventReceiver outerEventReceiver) {
        List<OuterEventReceiver> list;
        if (outerEventReceiver == null || (list = this.outerEventReceiverMap.get(Integer.valueOf(i))) == null) {
            return;
        }
        list.remove(outerEventReceiver);
    }
}
