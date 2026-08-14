package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopCenterTriggerParams {

    @JvmField
    @NotNull
    public String code;

    @JvmField
    @Nullable
    public PopCenterTriggerParamsConfig config;

    @JvmField
    public boolean isOnline;

    @JvmField
    @Nullable
    public String params;

    public PopCenterTriggerParams() {
        this.code = "";
    }

    public PopCenterTriggerParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "code", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("code 参数必传！");
        }
        this.code = stringValueOrDefault;
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "isOnline", null);
        if (booleanValueOrDefault == null) {
            throw new RuntimeException("isOnline 参数必传！");
        }
        this.isOnline = booleanValueOrDefault.booleanValue();
        this.config = (map == null || !map.containsKey(WeexContainerFragment.KEY_CONFIG)) ? null : new PopCenterTriggerParamsConfig(MegaUtils.getMapValueOrDefault(map, WeexContainerFragment.KEY_CONFIG));
        this.params = MegaUtils.getStringValueOrDefault(map, "params", null);
    }
}
