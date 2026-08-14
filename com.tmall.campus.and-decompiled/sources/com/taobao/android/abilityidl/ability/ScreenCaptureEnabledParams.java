package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScreenCaptureEnabledParams {

    @JvmField
    @Nullable
    public Boolean enabled;

    public ScreenCaptureEnabledParams() {
    }

    public ScreenCaptureEnabledParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.enabled = MegaUtils.getBooleanValueOrDefault(map, "enabled", null);
    }
}
