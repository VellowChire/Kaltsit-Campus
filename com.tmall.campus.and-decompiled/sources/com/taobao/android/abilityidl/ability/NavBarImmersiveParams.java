package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NavBar.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class NavBarImmersiveParams {

    @JvmField
    public boolean immersive;

    public NavBarImmersiveParams() {
    }

    public NavBarImmersiveParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "immersive", null);
        if (booleanValueOrDefault == null) {
            throw new RuntimeException("immersive 参数必传！");
        }
        this.immersive = booleanValueOrDefault.booleanValue();
    }
}
