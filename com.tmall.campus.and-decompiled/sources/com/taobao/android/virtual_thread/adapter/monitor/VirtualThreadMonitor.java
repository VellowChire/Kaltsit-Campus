package com.taobao.android.virtual_thread.adapter.monitor;

import androidx.annotation.Keep;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.dinamicx.DXRenderPipeline;
import com.taobao.android.virtual_thread.VirtualExecutors;
import com.taobao.android.virtual_thread.VirtualThread;
import com.taobao.android.virtual_thread.adapter.monitor.MonitorUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VirtualThreadMonitor {
    private static final String MODULE = "virtual_thread2";
    private static final String MODULE_POINT = "statics";
    private static volatile boolean registered = false;

    public static void commit(boolean z, String str, String str2, String str3) {
        if (registered) {
            AppMonitor.Stat.commit(MODULE, MODULE_POINT, DimensionValueSet.create().setValue("fromThread", str).setValue(DXRenderPipeline.THREAD_NAME, str2).setValue(TLogEventConst.PARAM_UPLOAD_STAGE, str3).setValue("isVirtual", String.valueOf(z)), MeasureValueSet.create());
        }
    }

    public static void doRegister() {
        AppMonitor.register(MODULE, MODULE_POINT, MeasureSet.create(), DimensionSet.create().addDimension("fromThread").addDimension(DXRenderPipeline.THREAD_NAME).addDimension(TLogEventConst.PARAM_UPLOAD_STAGE).addDimension("isVirtual"));
        final ExecutorService executorServiceNewSingleVirtualThreadExecutor = VirtualExecutors.newSingleVirtualThreadExecutor(new ThreadFactory() { // from class: com.taobao.android.virtual_thread.adapter.monitor.VirtualThreadMonitor$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return VirtualThreadMonitor.lambda$doRegister$0(runnable);
            }
        });
        MonitorUtils.setListener(new MonitorUtils.MonitorListener() { // from class: com.taobao.android.virtual_thread.adapter.monitor.VirtualThreadMonitor$$ExternalSyntheticLambda2
            @Override // com.taobao.android.virtual_thread.adapter.monitor.MonitorUtils.MonitorListener
            public final void onMonitor(boolean z, String str, String str2) {
                VirtualThreadMonitor.lambda$doRegister$2(executorServiceNewSingleVirtualThreadExecutor, z, str, str2);
            }
        });
        registered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$doRegister$0(Runnable runnable) {
        return new VirtualThread(runnable, "vt-monitor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doRegister$2(ExecutorService executorService, final boolean z, final String str, final String str2) {
        final String name = Thread.currentThread().getName();
        if (str.startsWith("AppMonitor:")) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.taobao.android.virtual_thread.adapter.monitor.VirtualThreadMonitor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VirtualThreadMonitor.commit(z, name, str, str2);
            }
        });
    }
}
