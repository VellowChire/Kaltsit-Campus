package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppMonitor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMonitorAlarmCountParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> args;

    @JvmField
    @NotNull
    public String module;

    @JvmField
    @NotNull
    public String monitorPoint;

    @JvmField
    public double value;

    public AppMonitorAlarmCountParams() {
        this.module = "";
        this.monitorPoint = "";
        this.value = 1.0d;
    }

    public AppMonitorAlarmCountParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "module", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("module 参数必传！");
        }
        this.module = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "monitorPoint", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("monitorPoint 参数必传！");
        }
        this.monitorPoint = stringValueOrDefault2;
        Double doubleValueOrDefault = MegaUtils.getDoubleValueOrDefault(map, "value", Double.valueOf(1.0d));
        this.value = doubleValueOrDefault != null ? doubleValueOrDefault.doubleValue() : 1.0d;
        this.args = MegaUtils.getMapValueOrDefault(map, "args");
    }
}
