package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Executor.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorAPI {

    @JvmField
    @NotNull
    public String ability;

    @JvmField
    @NotNull
    public String api;

    @JvmField
    @Nullable
    public String endFlag;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> params;

    public ExecutorAPI() {
        this.ability = "";
        this.api = "";
    }

    public ExecutorAPI(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, MUSMonitor.MODULE_DIM_ABILITY, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("ability 参数必传！");
        }
        this.ability = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "api", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("api 参数必传！");
        }
        this.api = stringValueOrDefault2;
        this.params = MegaUtils.getMapValueOrDefault(map, "params");
        this.endFlag = MegaUtils.getStringValueOrDefault(map, "endFlag", null);
    }
}
