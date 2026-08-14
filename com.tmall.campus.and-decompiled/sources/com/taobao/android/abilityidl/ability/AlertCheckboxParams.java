package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Alert.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AlertCheckboxParams {

    @JvmField
    @Nullable
    public Boolean isChecked;

    @JvmField
    @Nullable
    public String text;

    public AlertCheckboxParams() {
    }

    public AlertCheckboxParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.isChecked = MegaUtils.getBooleanValueOrDefault(map, "isChecked", null);
        this.text = MegaUtils.getStringValueOrDefault(map, "text", null);
    }
}
