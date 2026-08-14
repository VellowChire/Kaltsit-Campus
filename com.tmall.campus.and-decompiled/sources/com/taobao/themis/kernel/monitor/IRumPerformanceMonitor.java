package com.taobao.themis.kernel.monitor;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IRumPerformanceMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IRumPerformanceMonitor extends IExtension {
    void addPoint(@NotNull String str);

    void addPoint(@NotNull String str, long j);

    void addPoint(@NotNull String str, @NotNull String str2);

    /* JADX INFO: compiled from: IRumPerformanceMonitor.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IRumPerformanceMonitor iRumPerformanceMonitor, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iRumPerformanceMonitor, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iRumPerformanceMonitor, instance);
        }

        public static void onUnRegister(@NotNull IRumPerformanceMonitor iRumPerformanceMonitor) {
            Intrinsics.checkNotNullParameter(iRumPerformanceMonitor, "this");
            IExtension.DefaultImpls.onUnRegister(iRumPerformanceMonitor);
        }
    }
}
