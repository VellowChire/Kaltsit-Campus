package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppMonitor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMonitorAlarmFailParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> args;

    @JvmField
    @Nullable
    public String errorCode;

    @JvmField
    @Nullable
    public String errorMessage;

    @JvmField
    @NotNull
    public String module;

    @JvmField
    @NotNull
    public String monitorPoint;

    public AppMonitorAlarmFailParams() {
        this.module = "";
        this.monitorPoint = "";
    }

    public AppMonitorAlarmFailParams(@Nullable Map<String, ? extends Object> map) {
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
        this.errorCode = MegaUtils.getStringValueOrDefault(map, "errorCode", null);
        this.errorMessage = MegaUtils.getStringValueOrDefault(map, ErrorMessageInfo.KEY, null);
        this.args = MegaUtils.getMapValueOrDefault(map, "args");
    }
}
