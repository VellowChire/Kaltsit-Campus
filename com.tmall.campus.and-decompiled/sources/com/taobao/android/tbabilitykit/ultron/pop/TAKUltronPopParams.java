package com.taobao.android.tbabilitykit.ultron.pop;

import com.alibaba.android.ultron.vfw.instance.UltronInstanceConfig;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.utils.JsonUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TAKUltronPopParams.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TAKUltronPopParams extends AKPopParams {

    @Nullable
    private JSONObject data;

    @NotNull
    private UltronInstanceConfig ultronConfig;

    public TAKUltronPopParams(@Nullable JSONObject jSONObject) {
        String str;
        super(jSONObject);
        UltronInstanceConfig ultronInstanceConfig = new UltronInstanceConfig();
        this.ultronConfig = ultronInstanceConfig;
        String str2 = this.bizId;
        if (str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
            str = this.bizId;
        } else {
            str = "stdUltronPop";
        }
        ultronInstanceConfig.moduleName(str);
        JSONObject jSONObject2 = JsonUtil.getJSONObject(jSONObject, "content", null);
        if (jSONObject2 != null) {
            JSONObject jSONObject3 = JsonUtil.getJSONObject(jSONObject2, "data", null);
            this.data = jSONObject3;
            if (jSONObject3 == null) {
                this.data = new JSONObject(0);
            }
            String string = JsonUtil.getString(jSONObject2, "namespace", null);
            this.namespace = string == null ? this.namespace : string;
            JSONObject jSONObject4 = JsonUtil.getJSONObject(jSONObject2, "containerConfig", null);
            if (jSONObject4 != null) {
                this.ultronConfig.setEnableTextSizeStrategy(JsonUtil.getBoolean(jSONObject4, "enableTextSizeStrategy", false));
                this.ultronConfig.setContainerRefreshType(JsonUtil.getBoolean(jSONObject4, "isRefreshDownloaded", false) ? 2 : 1);
            }
        }
    }

    @NotNull
    public final UltronInstanceConfig getUltronConfig() {
        return this.ultronConfig;
    }

    public final void setUltronConfig(@NotNull UltronInstanceConfig ultronInstanceConfig) {
        Intrinsics.checkNotNullParameter(ultronInstanceConfig, "<set-?>");
        this.ultronConfig = ultronInstanceConfig;
    }

    @Nullable
    public final JSONObject getData() {
        return this.data;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        this.data = jSONObject;
    }
}
