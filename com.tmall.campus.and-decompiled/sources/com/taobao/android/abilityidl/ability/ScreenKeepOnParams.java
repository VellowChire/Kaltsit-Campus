package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScreenKeepOnParams {

    /* JADX INFO: renamed from: on */
    @JvmField
    public boolean f71207on;

    public ScreenKeepOnParams() {
    }

    public ScreenKeepOnParams(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, DAttrConstant.VIEW_EVENT_FLAG, null);
        if (booleanValueOrDefault == null) {
            throw new RuntimeException("on 参数必传！");
        }
        this.f71207on = booleanValueOrDefault.booleanValue();
    }
}
