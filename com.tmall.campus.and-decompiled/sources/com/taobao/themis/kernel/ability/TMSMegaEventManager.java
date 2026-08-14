package com.taobao.themis.kernel.ability;

import com.alibaba.fastjson.JSON;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSMegaEventManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSMegaEventManager {

    @NotNull
    public static final TMSMegaEventManager INSTANCE = new TMSMegaEventManager();

    @NotNull
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<EventListener>> eventListeners = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TMSMegaEventManager.kt */
    public interface EventListener {
        void onEvent(@NotNull String str, @Nullable JSON json);
    }

    @JvmStatic
    public static final void registerEventListener(@NotNull String eventName, @NotNull EventListener listener) {
        CopyOnWriteArrayList<EventListener> copyOnWriteArrayListPutIfAbsent;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<String, CopyOnWriteArrayList<EventListener>> concurrentHashMap = eventListeners;
        CopyOnWriteArrayList<EventListener> copyOnWriteArrayList = concurrentHashMap.get(eventName);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap.putIfAbsent(eventName, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.add(listener);
    }

    @JvmStatic
    public static final void unregisterEventAllListener(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        eventListeners.remove(eventName);
    }

    @JvmStatic
    public static final void fireEvent(@NotNull String eventName, @Nullable JSON json) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CopyOnWriteArrayList<EventListener> copyOnWriteArrayList = eventListeners.get(eventName);
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onEvent(eventName, json);
        }
    }

    @JvmStatic
    public static final void destroy() {
        eventListeners.clear();
    }
}
