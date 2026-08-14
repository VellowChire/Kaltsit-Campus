package com.taobao.themis.kernel.monitor;

import android.os.SystemClock;
import com.taobao.themis.kernel.basic.TMSLogger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InstancePerformanceMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class InstancePerformanceMonitor implements IPerformanceMonitor {

    @NotNull
    public final Map<String, Long> mStageMap = new ConcurrentHashMap();

    @NotNull
    public final Map<String, Object> mPropertyMap = new ConcurrentHashMap();

    @Override // com.taobao.themis.kernel.monitor.IPerformanceMonitor
    public void onStage(@NotNull String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.mStageMap.put(stage, Long.valueOf(jUptimeMillis));
        TMSLogger.m78606i("InstancePerformanceMonitor", "onStage: " + stage + ", ts: " + jUptimeMillis);
    }

    @Override // com.taobao.themis.kernel.monitor.IPerformanceMonitor
    public void onProperty(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.mPropertyMap.put(key, value);
        TMSLogger.m78606i("InstancePerformanceMonitor", "onProperty: " + key + ", value: " + value);
    }

    @Override // com.taobao.themis.kernel.monitor.IPerformanceMonitor
    public void iterateStage(@NotNull Function2<? super String, ? super Long, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        for (Map.Entry<String, Long> entry : this.mStageMap.entrySet()) {
            callback.mo86887invoke(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.taobao.themis.kernel.monitor.IPerformanceMonitor
    public void iterateProperty(@NotNull Function2<? super String, Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        for (Map.Entry<String, Object> entry : this.mPropertyMap.entrySet()) {
            callback.mo86887invoke(entry.getKey(), entry.getValue());
        }
    }
}
