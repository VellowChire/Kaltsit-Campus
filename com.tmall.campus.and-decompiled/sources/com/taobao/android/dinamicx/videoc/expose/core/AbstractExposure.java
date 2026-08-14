package com.taobao.android.dinamicx.videoc.expose.core;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractExposure<ExposeKey, ExposeData> implements IExposure<ExposeKey, ExposeData> {
    public static final int DEFAULT_CACHE_SIZE = 8;
    public static final long DEFAULT_EXPOSE_DELAY = 0;
    protected String mCurBatchExposeMessengerKey;
    protected LruCache<ExposeKey, ExposureTask<ExposeData>> mExposeCache;
    protected Handler mExposeHandler;
    protected final Map<ExposeKey, ExposureTask<ExposeData>> mLatestExposeTasks = new HashMap();
    protected final Map<ExposeKey, ExposeData> mWaitingExposeData = new LinkedHashMap();
    protected Map<ExposeKey, ExposureTask<ExposeData>> mBatchExposePendingTasks = new HashMap();
    protected final Set<ExposeKey> mBatchExposedSet = new HashSet();
    protected final Set<ExposeKey> mBatchExposedSuccessSet = new LinkedHashSet();

    public int cacheSize() {
        return 8;
    }

    public long exposeDelay() {
        return 0L;
    }

    public void onAfterCancelDataExpose(ExposeKey exposekey, @Nullable ExposeData exposedata, String str) {
    }

    public abstract void onBatchDataExpose(List<Pair<ExposeKey, ExposeData>> list, String str);

    public boolean onBeforeDataExpose(ExposeKey exposekey, ExposeData exposedata, String str) {
        return false;
    }

    public abstract void onDataExpose(ExposeKey exposekey, ExposeData exposedata, String str);

    public void onDestroy() {
    }

    public void onPrepare() {
    }

    public abstract boolean onValidateExposeData(ExposeKey exposekey, ExposeData exposedata, String str, Map<ExposeKey, ExposeData> map);

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void expose(@NonNull ExposeKey exposekey, ExposeData exposedata, String str) {
        exposeInternal(exposekey, exposedata, str, false, exposeDelay());
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void exposeAtOnce(@NonNull ExposeKey exposekey, @Nullable ExposeData exposedata, String str) {
        exposeInternal(exposekey, exposedata, str, false, 0L);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void cancelExpose(ExposeKey exposekey, String str) {
        cancelExpose(exposekey, str, true);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void cancelExpose(@Nullable ExposeKey exposekey, String str, boolean z) {
        ExposeData exposedataRemoveCache = removeCache(exposekey, str);
        removeTaskCallback(exposekey, this.mLatestExposeTasks.remove(exposekey));
        if (z) {
            onAfterCancelDataExpose(exposekey, exposedataRemoveCache, str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public ExposeData removeCache(@Nullable ExposeKey exposekey, String str) {
        ExposureTask<ExposeData> exposureTaskRemove;
        if (!isPrepared() || (exposureTaskRemove = this.mExposeCache.remove(exposekey)) == null) {
            return null;
        }
        removeTaskCallback(exposekey, exposureTaskRemove);
        return exposureTaskRemove.exposeData;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void storeExposeData(@NonNull ExposeKey exposekey, @Nullable ExposeData exposedata) {
        this.mWaitingExposeData.put(exposekey, exposedata);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void removeExposeData(@NonNull ExposeKey exposekey, String str) {
        this.mWaitingExposeData.remove(exposekey);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public Map<ExposeKey, ExposeData> removeAllExposeData() {
        HashMap map = new HashMap(this.mWaitingExposeData);
        this.mWaitingExposeData.clear();
        return map;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public Map<ExposeKey, ExposeData> snapshotExposeData() {
        return new HashMap(this.mWaitingExposeData);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void triggerExpose(@NonNull String str) {
        for (Map.Entry<ExposeKey, ExposeData> entry : this.mWaitingExposeData.entrySet()) {
            expose(entry.getKey(), entry.getValue(), str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void triggerExposeAtOnce(@NonNull String str) {
        if (isPrepared()) {
            for (Map.Entry<ExposeKey, ExposeData> entry : this.mWaitingExposeData.entrySet()) {
                onCreateExposeTask(entry.getKey(), entry.getValue(), false, str).run();
            }
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void batchTriggerExpose(@NonNull String str) {
        batchTriggerExposeByExposeKeys(str, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void batchTriggerExposeByExposeKeys(@NonNull String str, @Nullable List<ExposeKey> list) {
        if (isBatchExposing()) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXExposure", "isBatchExposing skip");
                return;
            }
            return;
        }
        this.mCurBatchExposeMessengerKey = str;
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXExposure", "start batchTriggerExpose");
        }
        if (list != null && !list.isEmpty()) {
            for (ExposeKey exposekey : list) {
                ExposeData exposedata = this.mWaitingExposeData.get(exposekey);
                if (exposedata != null) {
                    exposeInternal(exposekey, exposedata, str, true, exposeDelay());
                }
            }
        } else {
            for (Map.Entry<ExposeKey, ExposeData> entry : this.mWaitingExposeData.entrySet()) {
                exposeInternal(entry.getKey(), entry.getValue(), str, true, exposeDelay());
            }
        }
        if (this.mBatchExposePendingTasks.isEmpty()) {
            this.mCurBatchExposeMessengerKey = null;
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXExposure", "end batchTriggerExpose pendingTasks.isEmpty");
            }
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void exposeCache() {
        if (!isPrepared() || this.mExposeCache.size() == 0) {
            return;
        }
        try {
            for (Map.Entry<ExposeKey, ExposureTask<ExposeData>> entry : this.mExposeCache.snapshot().entrySet()) {
                exposeAtOnce(entry.getKey(), entry.getValue().exposeData, entry.getValue().messengerKey);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void clearCache() {
        if (!isPrepared() || this.mExposeCache.size() == 0) {
            return;
        }
        for (Map.Entry<ExposeKey, ExposureTask<ExposeData>> entry : this.mExposeCache.snapshot().entrySet()) {
            cancelExpose(entry.getKey(), entry.getValue().messengerKey);
        }
        this.mExposeCache.evictAll();
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void prepare() {
        if (isPrepared()) {
            return;
        }
        this.mExposeHandler = createHandler();
        this.mExposeCache = createCache();
        onPrepare();
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposure
    public void destroy() {
        if (isPrepared()) {
            this.mExposeHandler = null;
            onDestroy();
        }
    }

    public Looper onCreateHandler() {
        return Looper.getMainLooper();
    }

    public Handler createHandler() {
        return new Handler(onCreateHandler());
    }

    public LruCache<ExposeKey, ExposureTask<ExposeData>> createCache() {
        return new LruCache<>(cacheSize());
    }

    private void exposeInternal(ExposeKey exposekey, ExposeData exposedata, String str, boolean z, long j) {
        if (isPrepared()) {
            removeTaskCallback(exposekey, this.mLatestExposeTasks.remove(exposekey));
            postExposeTask(exposekey, exposedata, str, z, j);
        }
    }

    private void postExposeTask(ExposeKey exposekey, ExposeData exposedata, String str, boolean z, long j) {
        Runnable runnableOnCreateExposeTask = onCreateExposeTask(exposekey, exposedata, z, str);
        ExposureTask<ExposeData> exposureTask = new ExposureTask<>(exposedata, str, z, runnableOnCreateExposeTask);
        this.mLatestExposeTasks.put(exposekey, exposureTask);
        this.mExposeHandler.postDelayed(runnableOnCreateExposeTask, j);
        if (z) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXExposure", "batch postExposeTask at key: " + exposekey);
            }
            this.mBatchExposePendingTasks.put(exposekey, exposureTask);
        }
    }

    private void removeTaskCallback(ExposeKey exposekey, @Nullable ExposureTask<ExposeData> exposureTask) {
        if (exposureTask == null) {
            return;
        }
        this.mExposeHandler.removeCallbacks(exposureTask.task);
        if (exposureTask.isBatchTask && isBatchExposing() && exposekey != null) {
            this.mBatchExposedSet.add(exposekey);
            onBatchDataExposeIfFinished();
        }
    }

    private boolean isPrepared() {
        return this.mExposeHandler != null;
    }

    public Runnable onCreateExposeTask(final ExposeKey exposekey, final ExposeData exposedata, final boolean z, final String str) {
        return new Runnable() { // from class: com.taobao.android.dinamicx.videoc.expose.core.AbstractExposure.1
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXExposure", "batch beforeDataExpose exposed at key: " + exposekey);
                    }
                    AbstractExposure.this.mBatchExposedSet.add((ExposeKey) exposekey);
                    AbstractExposure.this.onProcessExpose(this, exposekey, exposedata, true, str);
                    AbstractExposure.this.onBatchDataExposeIfFinished();
                    return;
                }
                AbstractExposure.this.onProcessExpose(this, exposekey, exposedata, false, str);
            }
        };
    }

    public void onProcessExpose(Runnable runnable, ExposeKey exposekey, ExposeData exposedata, boolean z, String str) {
        this.mLatestExposeTasks.remove(exposekey);
        if (onBeforeDataExpose(exposekey, exposedata, str)) {
            return;
        }
        if (!onValidateExposeData(exposekey, exposedata, str, copyCacheData())) {
            this.mExposeCache.put(exposekey, new ExposureTask<>(exposedata, str, z, runnable));
        } else {
            onDataExpose(exposekey, exposedata, z, str);
            removeCache(exposekey, str);
        }
    }

    public void onDataExpose(ExposeKey exposekey, ExposeData exposedata, boolean z, String str) {
        if (z) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXExposure", "batch onDataExpose success at key: " + exposekey);
            }
            this.mBatchExposedSuccessSet.add(exposekey);
            return;
        }
        onDataExpose(exposekey, exposedata, str);
    }

    public void onBatchDataExposeIfFinished() {
        if (isBatchExposeFinished()) {
            ArrayList arrayList = new ArrayList();
            for (ExposeKey exposekey : this.mBatchExposedSuccessSet) {
                ExposureTask<ExposeData> exposureTask = this.mBatchExposePendingTasks.get(exposekey);
                if (exposureTask != null) {
                    arrayList.add(new Pair<>(exposekey, exposureTask.exposeData));
                }
            }
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXExposure", "finished onBatchDataExpose batchSize: " + arrayList.size());
            }
            onBatchDataExpose(arrayList, this.mCurBatchExposeMessengerKey);
            this.mBatchExposePendingTasks.clear();
            this.mBatchExposedSet.clear();
            this.mBatchExposedSuccessSet.clear();
            this.mCurBatchExposeMessengerKey = null;
        }
    }

    public boolean isBatchExposeFinished() {
        return this.mBatchExposedSet.equals(this.mBatchExposePendingTasks.keySet()) && !this.mBatchExposePendingTasks.isEmpty();
    }

    public boolean isBatchExposing() {
        return this.mCurBatchExposeMessengerKey != null;
    }

    private Map<ExposeKey, ExposeData> copyCacheData() {
        HashMap map = new HashMap();
        for (Map.Entry<ExposeKey, ExposureTask<ExposeData>> entry : this.mExposeCache.snapshot().entrySet()) {
            map.put(entry.getKey(), entry.getValue().exposeData);
        }
        return map;
    }

    public static class ExposureTask<ExposeData> {
        ExposeData exposeData;
        boolean isBatchTask;
        String messengerKey;
        Runnable task;

        public ExposureTask(ExposeData exposedata, String str, boolean z, Runnable runnable) {
            this.exposeData = exposedata;
            this.messengerKey = str;
            this.isBatchTask = z;
            this.task = runnable;
        }
    }
}
