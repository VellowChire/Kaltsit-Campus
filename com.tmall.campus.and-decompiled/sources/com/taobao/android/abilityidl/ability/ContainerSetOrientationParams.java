package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.mobile.auth.gatewayauth.Constant;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerSetOrientationParams {

    @JvmField
    @Nullable
    public String orientation;

    public ContainerSetOrientationParams() {
    }

    public ContainerSetOrientationParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.orientation = ContainerScreenOrientation.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, null));
    }
}
