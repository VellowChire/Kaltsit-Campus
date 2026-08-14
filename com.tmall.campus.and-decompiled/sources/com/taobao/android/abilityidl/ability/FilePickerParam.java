package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FilePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FilePickerParam {

    @JvmField
    public boolean multiple;

    public FilePickerParam() {
    }

    public FilePickerParam(@Nullable Map<String, ? extends Object> map) {
        this();
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "multiple", Boolean.FALSE);
        this.multiple = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : false;
    }
}
