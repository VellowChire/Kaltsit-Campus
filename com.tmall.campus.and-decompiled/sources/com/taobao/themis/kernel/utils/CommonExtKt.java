package com.taobao.themis.kernel.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.alibaba.ability.env.IAbilityContext;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IEnvironmentService;
import com.taobao.themis.kernel.adapter.IMegaAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.monitor.RumPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.utils.TMSCommonUtils;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommonExt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u0007\u001a\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u0014*\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u0017¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001b\u0010(\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m86443d2 = {"Lkotlin/Function0;", "", AtomString.ATOM_EXT_block, "runInMainThread", "(Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Runnable;", "runnable", "(Ljava/lang/Runnable;)V", "postToUiThreadFront", "", "delayTime", "runInMainThreadDelay", "(Lkotlin/jvm/functions/Function0;J)V", "(Ljava/lang/Runnable;J)V", "removeMainThreadCallbacks", "", "checkInMainThread", "()Z", "isDebugMode", "Lcom/alibaba/ability/env/IAbilityContext;", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getTMSPage", "(Lcom/alibaba/ability/env/IAbilityContext;)Lcom/taobao/themis/kernel/page/ITMSPage;", "Lcom/taobao/themis/kernel/TMSInstance;", "getTMSInstance", "(Lcom/alibaba/ability/env/IAbilityContext;)Lcom/taobao/themis/kernel/TMSInstance;", "", "tabIndex", "getPageByTabIndex", "(Lcom/alibaba/ability/env/IAbilityContext;I)Lcom/taobao/themis/kernel/page/ITMSPage;", "Lcom/taobao/themis/kernel/monitor/IRumPerformanceMonitor;", "rumPerformanceMonitor", "(Lcom/taobao/themis/kernel/TMSInstance;)Lcom/taobao/themis/kernel/monitor/IRumPerformanceMonitor;", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "themis_kernel_release"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class CommonExtKt {

    @NotNull
    public static final Handler uiHandler = new Handler(Looper.getMainLooper());

    @NotNull
    public static final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<Handler>() { // from class: com.taobao.themis.kernel.utils.CommonExtKt$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Handler invoke() {
            HandlerThread handlerThread = new HandlerThread("tms_async_thread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            handler.post(new Runnable() { // from class: com.taobao.themis.kernel.utils.CommonExtKt$handler$2$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Process.setThreadPriority(-8);
                    } catch (Throwable th) {
                        TMSLogger.m78604e("asyncThread", "setThreadPriority error", th);
                    }
                }
            });
            return handler;
        }
    });

    public static final void runInMainThread(@NotNull Function0<Unit> block) {
        Executor executor;
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            block.invoke();
            return;
        }
        IExecutorService iExecutorService = (IExecutorService) TMSAdapterManager.get(IExecutorService.class);
        if (iExecutorService == null || (executor = iExecutorService.getExecutor(ExecutorType.UI)) == null) {
            return;
        }
        executor.execute(new CommonExtKt$sam$java_lang_Runnable$0(block));
    }

    public static final void runInMainThread(@NotNull Runnable runnable) {
        Executor executor;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (checkInMainThread()) {
            runnable.run();
            return;
        }
        IExecutorService iExecutorService = (IExecutorService) TMSAdapterManager.get(IExecutorService.class);
        if (iExecutorService == null || (executor = iExecutorService.getExecutor(ExecutorType.UI)) == null) {
            return;
        }
        executor.execute(runnable);
    }

    public static final void postToUiThreadFront(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (checkInMainThread()) {
            runnable.run();
        } else {
            uiHandler.postAtFrontOfQueue(runnable);
        }
    }

    public static final void runInMainThreadDelay(@NotNull Function0<Unit> block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        uiHandler.postDelayed(new CommonExtKt$sam$java_lang_Runnable$0(block), j);
    }

    public static final void runInMainThreadDelay(@NotNull Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.postDelayed(runnable, j);
    }

    public static final void removeMainThreadCallbacks(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        uiHandler.removeCallbacks(runnable);
    }

    public static final boolean checkInMainThread() {
        return Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
    }

    public static final boolean isDebugMode() {
        IEnvironmentService iEnvironmentService = (IEnvironmentService) TMSAdapterManager.get(IEnvironmentService.class);
        return TMSCommonUtils.isApkDebug(iEnvironmentService == null ? null : iEnvironmentService.getApplicationContext()) || LocalSwitchUtils.isDebugMode();
    }

    @Nullable
    public static final ITMSPage getTMSPage(@NotNull IAbilityContext iAbilityContext) {
        Intrinsics.checkNotNullParameter(iAbilityContext, "<this>");
        IMegaAdapter iMegaAdapter = (IMegaAdapter) TMSAdapterManager.get(IMegaAdapter.class);
        if (iMegaAdapter == null) {
            return null;
        }
        return iMegaAdapter.getPageFromAbilityContext(iAbilityContext);
    }

    @Nullable
    public static final TMSInstance getTMSInstance(@NotNull IAbilityContext iAbilityContext) {
        Intrinsics.checkNotNullParameter(iAbilityContext, "<this>");
        ITMSPage tMSPage = getTMSPage(iAbilityContext);
        if (tMSPage == null) {
            return null;
        }
        return tMSPage.getInstance();
    }

    @Nullable
    public static final ITMSPage getPageByTabIndex(@NotNull IAbilityContext iAbilityContext, int i) {
        ITMSPageManager pageManager;
        ITMSPage pageByIndex;
        Intrinsics.checkNotNullParameter(iAbilityContext, "<this>");
        TMSInstance tMSInstance = getTMSInstance(iAbilityContext);
        if (tMSInstance == null || (pageManager = tMSInstance.getPageManager()) == null || (pageByIndex = pageManager.getPageByIndex(0)) == null) {
            return null;
        }
        ITabPageExtension iTabPageExtension = (ITabPageExtension) pageByIndex.getExtension(ITabPageExtension.class);
        if (iTabPageExtension != null) {
            return iTabPageExtension.getTabItemPage(i);
        }
        if (i == 0) {
            return pageByIndex;
        }
        return null;
    }

    @Nullable
    public static final IRumPerformanceMonitor rumPerformanceMonitor(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        return (IRumPerformanceMonitor) tMSInstance.getExtension(RumPerformanceMonitor.class);
    }
}
