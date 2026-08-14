package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavigatorCloseParams {

    @JvmField
    public boolean animated;

    public NavigatorCloseParams() {
        this.animated = true;
    }

    public NavigatorCloseParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "animated", Boolean.TRUE);
        this.animated = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : true;
    }
}
