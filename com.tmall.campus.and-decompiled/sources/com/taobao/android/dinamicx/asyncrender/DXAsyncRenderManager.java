package com.taobao.android.dinamicx.asyncrender;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXBaseClass;
import com.taobao.android.dinamicx.DXButterRenderWorkTask;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXPipelineCacheManager;
import com.taobao.android.dinamicx.DXPreRenderWorkTask;
import com.taobao.android.dinamicx.DXPrefetchTask;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimplePrefetchTask;
import com.taobao.android.dinamicx.DXTemplateManager;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchPreRenderWorkTask;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchPrefetchWorkTask;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchRenderWorkTask;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXPriorityRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXAsyncRenderManager extends DXBaseClass {
    public static final int MSG_ASYNC_RENDER = 3;
    public static final int MSG_BATCH_RENDER = 9;
    public static final int MSG_CACHE_MONITOR = 8;
    public static final int MSG_CANCEL_PREFETCH_SIMPLE = 11;
    public static final int MSG_CANCEL_PREFETCH_TASK = 7;
    public static final int MSG_CLEAR_COMPLETED_SIMPLE_TASKS = 13;
    public static final int MSG_CLEAR_EXECUTOR_TASKS = 4;
    public static final int MSG_CLEAR_SIMPLE_TASKS = 12;
    public static final int MSG_CLEAR_TASKS = 5;
    public static final int MSG_PREFETCH = 2;
    public static final int MSG_PREFETCH_SIMPLE = 10;
    public static final int MSG_PRE_RENDER = 1;
    public static final int MSG_REMOVE_COMPLETED_TASK = 14;
    public static final int MSG_REMOVE_COMPLETED_TASK_VALUE = 15;
    public static final int MSG_RESTORE_EXECUTOR_TASKS = 6;
    private static final int NO_PREFETCH = -1;
    private static final String TAG = "DXAsyncRenderManager";
    private int addPrefetchTaskCount;
    private int cacheHits;
    private int callRenderTemplateCount;
    private int cancelPrefetchTaskCount;
    private AsyncScheduledHandler handler;
    private boolean hasCleared;
    private HashMap<String, DXPrefetchTask> prefetchTasks;
    private HashMap<String, DXSimplePrefetchTask> prefetchTasksForSimple;

    public DXAsyncRenderManager(@NonNull DXEngineContext dXEngineContext) {
        super(dXEngineContext);
        this.addPrefetchTaskCount = -1;
        try {
            this.handler = new AsyncScheduledHandler(this, DXRunnableManager.getAsyncRenderScheduledThread().getLooper());
        } catch (Throwable th) {
            this.handler = new AsyncScheduledHandler(this, Looper.getMainLooper());
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_ASYNC_RENDER, DXMonitorConstant.DX_ASYNC_RENDER_INIT_CRASH, DXError.V3_ASYNC_RENDER_INIT_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    public void schedulePrefetchTemplate(Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = runnable;
        this.handler.sendMessage(messageObtain);
    }

    public void prefetchTemplate(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXTemplateManager dXTemplateManager, DXPipelineCacheManager dXPipelineCacheManager, DXControlEventCenter dXControlEventCenter) {
        if (this.prefetchTasks == null) {
            this.prefetchTasks = new HashMap<>(100);
        }
        if (this.prefetchTasks.containsKey(dXRuntimeContext.getCacheIdentify())) {
            return;
        }
        if (this.addPrefetchTaskCount == -1) {
            this.addPrefetchTaskCount = 0;
        }
        DXPrefetchTask dXPrefetchTask = new DXPrefetchTask(dXRuntimeContext, dXRenderOptions, dXTemplateManager, dXPipelineCacheManager, this.engineContext, dXControlEventCenter);
        DXRunnableManager.runForPrefetch(new DXPriorityRunnable(2, dXPrefetchTask));
        this.prefetchTasks.put(dXRuntimeContext.getCacheIdentify(), dXPrefetchTask);
        this.addPrefetchTaskCount++;
    }

    public void schedulePreRenderTemplate(Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = runnable;
        this.handler.sendMessage(messageObtain);
    }

    public void preRenderTemplate(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXTemplateManager dXTemplateManager, DXPipelineCacheManager dXPipelineCacheManager, DXControlEventCenter dXControlEventCenter) {
        DXRunnableManager.runForPreRender(new DXPriorityRunnable(0, new DXPreRenderWorkTask(dXRuntimeContext, dXRenderOptions, dXTemplateManager, dXPipelineCacheManager, this.engineContext, dXControlEventCenter)));
    }

    public void preRenderTemplateWithButter(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        DXRunnableManager.runForPreRender(new DXPriorityRunnable(0, new DXButterRenderWorkTask(dXRuntimeContext, dXRenderOptions)));
    }

    public void scheduleBatchRenderTemplate(Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 9;
        messageObtain.obj = runnable;
        this.handler.sendMessage(messageObtain);
    }

    public void batchRenderTemplate(@NonNull List<DXRuntimeContext> list, @NonNull DXRenderOptions dXRenderOptions, @NonNull DXTemplateManager dXTemplateManager, @NonNull DXPipelineCacheManager dXPipelineCacheManager, @NonNull DXControlEventCenter dXControlEventCenter, @Nullable DXBatchAsyncRenderCallback dXBatchAsyncRenderCallback, boolean z) {
        DXBatchRenderWorkTask dXBatchPreRenderWorkTask;
        if (dXRenderOptions.getRenderType() == 1) {
            dXBatchPreRenderWorkTask = new DXBatchPrefetchWorkTask(dXTemplateManager, dXPipelineCacheManager, dXControlEventCenter, dXRenderOptions, list, dXBatchAsyncRenderCallback, z);
        } else {
            dXBatchPreRenderWorkTask = dXRenderOptions.getRenderType() == 2 ? new DXBatchPreRenderWorkTask(dXTemplateManager, dXPipelineCacheManager, dXControlEventCenter, dXRenderOptions, list, dXBatchAsyncRenderCallback, z) : null;
        }
        if (dXBatchPreRenderWorkTask != null) {
            dXBatchPreRenderWorkTask.runTasks();
        }
    }

    public void schedulePrefetchTemplateForSimple(@NonNull Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 10;
        messageObtain.obj = runnable;
        this.handler.sendMessage(messageObtain);
    }

    public void prefetchTemplateForSimple(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXPipelineCacheManager dXPipelineCacheManager, View view, DXAsyncRenderCallback<DXRuntimeContext> dXAsyncRenderCallback) {
        if (this.prefetchTasksForSimple == null) {
            this.prefetchTasksForSimple = new HashMap<>();
        }
        String simplePrefetchTaskKey = getSimplePrefetchTaskKey(dXRuntimeContext);
        if (this.prefetchTasksForSimple.containsKey(simplePrefetchTaskKey)) {
            return;
        }
        DXSimplePrefetchTask dXSimplePrefetchTask = new DXSimplePrefetchTask(dXRuntimeContext, dXRenderOptions, this.engineContext, dXPipelineCacheManager, view, dXAsyncRenderCallback);
        DXRunnableManager.runForSimplePrefetch(new DXPriorityRunnable(2, dXSimplePrefetchTask));
        this.prefetchTasksForSimple.put(simplePrefetchTaskKey, dXSimplePrefetchTask);
    }

    public void beforeRenderTemplate(DXRuntimeContext dXRuntimeContext) {
        scheduleCancelPrefetchTask(dXRuntimeContext);
    }

    public void beforeSimpleRenderTemplate(DXRuntimeContext dXRuntimeContext) {
        scheduleCancelPrefetchTaskForSimple(dXRuntimeContext);
    }

    private void scheduleCancelPrefetchTask(DXRuntimeContext dXRuntimeContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.obj = dXRuntimeContext;
        this.handler.sendMessage(messageObtain);
    }

    private void scheduleCancelPrefetchTaskForSimple(DXRuntimeContext dXRuntimeContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = dXRuntimeContext;
        this.handler.sendMessage(messageObtain);
    }

    public void cancelPrefetchTask(DXRuntimeContext dXRuntimeContext) {
        DXPrefetchTask dXPrefetchTask;
        this.callRenderTemplateCount++;
        HashMap<String, DXPrefetchTask> map = this.prefetchTasks;
        if (map == null || (dXPrefetchTask = map.get(dXRuntimeContext.getCacheIdentify())) == null) {
            return;
        }
        if (!dXPrefetchTask.isDone) {
            dXPrefetchTask.options.setCanceled(true);
            dXPrefetchTask.isDone = true;
            this.cancelPrefetchTaskCount++;
        } else {
            if (dXPrefetchTask.options.isCanceled()) {
                return;
            }
            this.cacheHits++;
        }
    }

    public void cancelSimplePrefetchTask(DXRuntimeContext dXRuntimeContext) {
        DXSimplePrefetchTask dXSimplePrefetchTaskRemove;
        HashMap<String, DXSimplePrefetchTask> map = this.prefetchTasksForSimple;
        if (map == null || (dXSimplePrefetchTaskRemove = map.remove(getSimplePrefetchTaskKey(dXRuntimeContext))) == null) {
            return;
        }
        dXSimplePrefetchTaskRemove.cancel();
    }

    public void clearCompletedSimplePrefetchTask() {
        if (this.prefetchTasksForSimple != null) {
            HashSet hashSet = new HashSet();
            for (Map.Entry<String, DXSimplePrefetchTask> entry : this.prefetchTasksForSimple.entrySet()) {
                if (entry.getValue().isDone) {
                    hashSet.add(entry.getKey());
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.prefetchTasksForSimple.remove((String) it.next());
            }
        }
    }

    public void removeCompletedPrefetchTask(DXRuntimeContext dXRuntimeContext) {
        String cacheIdentify;
        DXPrefetchTask dXPrefetchTask;
        if (this.prefetchTasks == null || dXRuntimeContext == null || (dXPrefetchTask = this.prefetchTasks.get((cacheIdentify = dXRuntimeContext.getCacheIdentify()))) == null || !dXPrefetchTask.isDone) {
            return;
        }
        this.prefetchTasks.remove(cacheIdentify);
    }

    public void removeCompletedPrefetchTaskValue(DXRuntimeContext dXRuntimeContext) {
        String cacheIdentify;
        DXPrefetchTask dXPrefetchTask;
        if (this.prefetchTasks == null || dXRuntimeContext == null || (dXPrefetchTask = this.prefetchTasks.get((cacheIdentify = dXRuntimeContext.getCacheIdentify()))) == null || !dXPrefetchTask.isDone) {
            return;
        }
        this.prefetchTasks.put(cacheIdentify, null);
    }

    private void scheduleClearExecutorTasks() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        this.handler.sendMessage(messageObtain);
    }

    private void scheduleClearTasks() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        this.handler.sendMessage(messageObtain);
    }

    private void scheduleClearSimpleTasks() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        this.handler.sendMessage(messageObtain);
    }

    private void scheduleRestoreExecutorTasks() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        this.handler.sendMessage(messageObtain);
    }

    public void scheduleClearCompletedSimpleTasks() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 13;
        this.handler.sendMessage(messageObtain);
    }

    public void scheduleRemoveCompletedTask(DXRuntimeContext dXRuntimeContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 14;
        messageObtain.obj = dXRuntimeContext;
        this.handler.sendMessage(messageObtain);
    }

    public void scheduleRemoveCompletedTaskValue(DXRuntimeContext dXRuntimeContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 15;
        messageObtain.obj = dXRuntimeContext;
        this.handler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExecutorTasks() {
        this.hasCleared = true;
        DXRunnableManager.clearAsyncRenderTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTasks() {
        HashMap<String, DXPrefetchTask> map = this.prefetchTasks;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSimpleTasks() {
        HashMap<String, DXSimplePrefetchTask> map = this.prefetchTasksForSimple;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreExecutorTasks() {
        if (this.hasCleared) {
            HashMap<String, DXPrefetchTask> map = this.prefetchTasks;
            if (map != null) {
                for (DXPrefetchTask dXPrefetchTask : map.values()) {
                    if (!dXPrefetchTask.isDone) {
                        DXRunnableManager.runForPrefetch(new DXPriorityRunnable(2, dXPrefetchTask));
                    }
                }
            }
            HashMap<String, DXSimplePrefetchTask> map2 = this.prefetchTasksForSimple;
            if (map2 != null) {
                for (DXSimplePrefetchTask dXSimplePrefetchTask : map2.values()) {
                    if (!dXSimplePrefetchTask.isDone) {
                        DXRunnableManager.runForSimplePrefetch(new DXPriorityRunnable(2, dXSimplePrefetchTask));
                    }
                }
            }
            this.hasCleared = false;
        }
    }

    public void onDestroy() {
        if (this.addPrefetchTaskCount == -1) {
            return;
        }
        scheduleClearExecutorTasks();
    }

    private void schedulePrefetchCacheMonitor() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        this.handler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prefetchMonitor() {
        int i = this.addPrefetchTaskCount;
        if (i == 0) {
            return;
        }
        if (i > 0) {
            float f = (i - this.cancelPrefetchTaskCount) / i;
            HashMap map = new HashMap();
            map.put("totalNum", String.valueOf(this.addPrefetchTaskCount));
            map.put("cancelNum", String.valueOf(this.cancelPrefetchTaskCount));
            map.put("fillRate", String.valueOf(f));
            DXAppMonitor.trackerAsyncRender(0, this.bizType, "PreRender", "PreRender_FillRate", map);
            DXLog.m78478i(TAG, "任务填充率=" + f + "预加载任务创建=" + this.addPrefetchTaskCount + "任务取消=" + this.cancelPrefetchTaskCount);
        }
        int i2 = this.callRenderTemplateCount;
        if (i2 > 0) {
            float f2 = this.cacheHits / i2;
            HashMap map2 = new HashMap();
            map2.put("totalNum", String.valueOf(this.callRenderTemplateCount));
            map2.put("hitNum", String.valueOf(this.cacheHits));
            map2.put("hitRate", String.valueOf(f2));
            DXAppMonitor.trackerAsyncRender(0, this.bizType, "PreRender", "PreRender_HitRate", map2);
            DXLog.m78478i(TAG, "缓存命中率=" + f2 + "模板渲染调用次数=" + this.callRenderTemplateCount + "缓存命中的调用次数=" + this.cacheHits);
        }
        if (getConfig().getPipelineCacheMaxCount() > 0) {
            float pipelineCacheMaxCount = this.addPrefetchTaskCount / getConfig().getPipelineCacheMaxCount();
            HashMap map3 = new HashMap();
            map3.put("maxNum", String.valueOf(getConfig().getPipelineCacheMaxCount()));
            HashMap<String, DXPrefetchTask> map4 = this.prefetchTasks;
            map3.put("taskNum", String.valueOf(map4 != null ? map4.size() : 0));
            map3.put("hitRate", String.valueOf(pipelineCacheMaxCount));
            DXAppMonitor.trackerAsyncRender(0, this.bizType, "PreRender", "PreRender_OccupationRate", map3);
            DXLog.m78478i(TAG, "缓存利用率=" + pipelineCacheMaxCount + "缓存最大个数限制=" + getConfig().getPipelineCacheMaxCount() + "预加载的创建任务=" + this.addPrefetchTaskCount);
        }
        this.addPrefetchTaskCount = 0;
        this.cancelPrefetchTaskCount = 0;
        this.callRenderTemplateCount = 0;
        this.cacheHits = 0;
    }

    public void reset() {
        if (this.addPrefetchTaskCount == -1) {
            return;
        }
        schedulePrefetchCacheMonitor();
        scheduleClearExecutorTasks();
        scheduleClearTasks();
        scheduleClearSimpleTasks();
    }

    public void onResume() {
        if (this.addPrefetchTaskCount == -1) {
            return;
        }
        scheduleRestoreExecutorTasks();
    }

    public void onStop() {
        if (this.addPrefetchTaskCount == -1) {
            return;
        }
        schedulePrefetchCacheMonitor();
        scheduleClearExecutorTasks();
    }

    public void cancelAllTasks() {
        if (this.addPrefetchTaskCount == -1) {
            return;
        }
        scheduleClearExecutorTasks();
    }

    public static class AsyncScheduledHandler extends Handler {
        private WeakReference<DXAsyncRenderManager> managerWeakReference;

        public AsyncScheduledHandler(DXAsyncRenderManager dXAsyncRenderManager, Looper looper) {
            super(looper);
            this.managerWeakReference = new WeakReference<>(dXAsyncRenderManager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message == null) {
                return;
            }
            DXAsyncRenderManager dXAsyncRenderManager = this.managerWeakReference.get();
            if (dXAsyncRenderManager == null) {
                removeCallbacksAndMessages(null);
                return;
            }
            try {
                switch (message.what) {
                    case 1:
                        ((Runnable) message.obj).run();
                        break;
                    case 2:
                        ((Runnable) message.obj).run();
                        break;
                    case 4:
                        dXAsyncRenderManager.clearExecutorTasks();
                        break;
                    case 5:
                        dXAsyncRenderManager.clearTasks();
                        break;
                    case 6:
                        dXAsyncRenderManager.restoreExecutorTasks();
                        break;
                    case 7:
                        dXAsyncRenderManager.cancelPrefetchTask((DXRuntimeContext) message.obj);
                        break;
                    case 8:
                        dXAsyncRenderManager.prefetchMonitor();
                        break;
                    case 9:
                        ((Runnable) message.obj).run();
                        break;
                    case 10:
                        ((Runnable) message.obj).run();
                        break;
                    case 11:
                        dXAsyncRenderManager.cancelSimplePrefetchTask((DXRuntimeContext) message.obj);
                        break;
                    case 12:
                        dXAsyncRenderManager.clearSimpleTasks();
                        break;
                    case 13:
                        dXAsyncRenderManager.clearCompletedSimplePrefetchTask();
                        break;
                    case 14:
                        dXAsyncRenderManager.removeCompletedPrefetchTask((DXRuntimeContext) message.obj);
                        break;
                    case 15:
                        dXAsyncRenderManager.removeCompletedPrefetchTaskValue((DXRuntimeContext) message.obj);
                        break;
                }
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
            }
        }
    }

    private String getSimplePrefetchTaskKey(@NonNull DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext.getWidgetNode() instanceof DXTemplateWidgetNode) {
            return dXRuntimeContext.getCacheIdentifyWithSubData();
        }
        return dXRuntimeContext.getCacheIdentify();
    }
}
