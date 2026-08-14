package com.taobao.themis.kernel.monitor;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RumPerformanceMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class RumPerformanceMonitor implements IRumPerformanceMonitor {

    @NotNull
    public final TMSInstance instance;

    @NotNull
    public final ConcurrentHashMap<String, String> stageMap;

    @NotNull
    public final ConcurrentHashMap<String, Long> timeStageMap;

    public RumPerformanceMonitor(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
        this.stageMap = new ConcurrentHashMap<>();
        this.timeStageMap = new ConcurrentHashMap<>();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance tMSInstance) {
        IRumPerformanceMonitor.DefaultImpls.onRegister(this, tMSInstance);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        IRumPerformanceMonitor.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.monitor.IRumPerformanceMonitor
    public void addPoint(@NotNull String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.timeStageMap.put(stage, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.taobao.themis.kernel.monitor.IRumPerformanceMonitor
    public void addPoint(@NotNull String stage, @NotNull String value) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(value, "value");
        this.stageMap.put(stage, value);
    }

    @Override // com.taobao.themis.kernel.monitor.IRumPerformanceMonitor
    public void addPoint(@NotNull String stage, long j) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.timeStageMap.put(stage, Long.valueOf(j));
    }
}
