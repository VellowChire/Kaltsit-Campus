package com.taobao.android.dinamicx;

import android.view.View;
import com.taobao.android.dinamicx.DXViewDiffCachePools;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXViewDiffCacheManager {
    private Map<Class, DXViewDiffCachePools.Pool<View>> classViewMap = new ConcurrentHashMap(30);
    private final int defaultMaxPoolSize = 20;

    public void recyclerView(DXRuntimeContext dXRuntimeContext, View view) {
    }

    public void putView(int i, Class cls, View view) {
        try {
            DXViewDiffCachePools.Pool<View> synchronizedPool = this.classViewMap.get(cls);
            if (synchronizedPool == null) {
                int i2 = 200;
                if (i > 200) {
                    i = i2;
                    synchronizedPool = new DXViewDiffCachePools.SynchronizedPool<>(i);
                    this.classViewMap.put(cls, synchronizedPool);
                } else {
                    i2 = 20;
                    if (i < 20) {
                        i = i2;
                    }
                    synchronizedPool = new DXViewDiffCachePools.SynchronizedPool<>(i);
                    this.classViewMap.put(cls, synchronizedPool);
                }
            }
            synchronizedPool.release(view);
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("shandian", cls + " 发生异常 " + view.hashCode());
            }
            DXExceptionUtil.printStack(e);
        }
    }

    public View getView(DXRuntimeContext dXRuntimeContext, Class cls) {
        View viewAcquire = null;
        if (dXRuntimeContext != null && dXRuntimeContext.getEngineContext() != null && dXRuntimeContext.getWidgetNode() != null && dXRuntimeContext.getEngineContext().isSupportViewReuse()) {
            DXViewDiffCachePools.Pool<View> pool = this.classViewMap.get(cls);
            if (pool == null) {
                if (dXRuntimeContext.getWidgetNode().supportReuse() && dXRuntimeContext.getWidgetNode().reusePoolMaxSize() > 0) {
                    DXRunnableManager.runOnViewThread(new ProduceViewTask(dXRuntimeContext, cls));
                }
                return null;
            }
            viewAcquire = pool.acquire();
            if ((viewAcquire == null || pool.size() == 0) && dXRuntimeContext.getWidgetNode().supportReuse() && dXRuntimeContext.getWidgetNode().reusePoolMaxSize() > 0) {
                DXRunnableManager.runOnViewThread(new ProduceViewTask(dXRuntimeContext, cls));
            }
        }
        return viewAcquire;
    }

    public class ProduceViewTask implements Runnable {
        Class className;
        WeakReference<DXRuntimeContext> runtimeContextWR;

        public ProduceViewTask(DXRuntimeContext dXRuntimeContext, Class cls) {
            this.runtimeContextWR = new WeakReference<>(dXRuntimeContext);
            this.className = cls;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.runtimeContextWR.get() != null && this.runtimeContextWR.get().getContext() != null && this.runtimeContextWR.get().getWidgetNode() != null) {
                    int iReusePoolMaxSize = this.runtimeContextWR.get().getWidgetNode().reusePoolMaxSize();
                    int iMin = Math.min(10, iReusePoolMaxSize);
                    for (int i = 0; i < iMin; i++) {
                        if (this.runtimeContextWR.get() != null && this.runtimeContextWR.get().getContext() != null && this.runtimeContextWR.get().getWidgetNode() != null) {
                            DXViewDiffCacheManager.this.putView(iReusePoolMaxSize, this.className, this.runtimeContextWR.get().getWidgetNode()._createViewOnlyForCache(this.runtimeContextWR.get().getContext()));
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
            }
        }
    }

    private View clearViewProperty(DXWidgetNode dXWidgetNode, View view) {
        if (view != null && view.getContext() != null) {
            try {
                return dXWidgetNode._createViewOnlyForCache(view.getContext());
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        return null;
    }
}
