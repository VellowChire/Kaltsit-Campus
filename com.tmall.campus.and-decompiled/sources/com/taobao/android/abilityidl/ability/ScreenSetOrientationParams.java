package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.mobile.auth.gatewayauth.Constant;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScreenSetOrientationParams {

    @JvmField
    @Nullable
    public String orientation;

    public ScreenSetOrientationParams() {
    }

    public ScreenSetOrientationParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.orientation = ScreenOrientation.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, null));
    }
}
