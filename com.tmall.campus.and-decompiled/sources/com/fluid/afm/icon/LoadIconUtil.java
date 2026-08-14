package com.fluid.afm.icon;

import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.utils.MDLogger;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LoadIconUtil {
    public static final ConcurrentHashMap<DrawableWrapper.Data, WeakReference<DrawableWrapper>> CACHE = new ConcurrentHashMap<>();
    public static final ReferenceQueue<DrawableWrapper> QUEUE = new ReferenceQueue<>();

    public static DrawableWrapper getIcon(String str, int i, int i2) {
        DrawableWrapper.Data data = new DrawableWrapper.Data(str, i, i2, false);
        ConcurrentHashMap<DrawableWrapper.Data, WeakReference<DrawableWrapper>> concurrentHashMap = CACHE;
        WeakReference<DrawableWrapper> weakReference = concurrentHashMap.get(data);
        DrawableWrapper drawableWrapper = weakReference == null ? null : weakReference.get();
        if (drawableWrapper == null) {
            drawableWrapper = new DrawableWrapper(data);
            concurrentHashMap.put(data, new WeakReference<>(drawableWrapper, QUEUE));
        }
        check();
        return drawableWrapper;
    }

    public static DrawableWrapper getIcon(String str, int i, int i2, boolean z) {
        DrawableWrapper.Data data = new DrawableWrapper.Data(str, i, i2, z);
        ConcurrentHashMap<DrawableWrapper.Data, WeakReference<DrawableWrapper>> concurrentHashMap = CACHE;
        WeakReference<DrawableWrapper> weakReference = concurrentHashMap.get(data);
        DrawableWrapper drawableWrapper = weakReference == null ? null : weakReference.get();
        if (drawableWrapper == null) {
            drawableWrapper = new DrawableWrapper(data);
            concurrentHashMap.put(data, new WeakReference<>(drawableWrapper, QUEUE));
        }
        check();
        return drawableWrapper;
    }

    public static void check() {
        MDLogger.m55712d("IconLink", " CACHE check: size:" + CACHE.size());
        while (true) {
            Reference<? extends DrawableWrapper> referencePoll = QUEUE.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll.get() != null) {
                MDLogger.m55712d("IconLink", " CACHE released");
                CACHE.remove(referencePoll.get().mData);
            }
        }
    }
}
