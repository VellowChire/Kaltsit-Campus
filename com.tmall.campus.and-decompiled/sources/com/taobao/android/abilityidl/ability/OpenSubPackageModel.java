package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Open.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenSubPackageModel {

    @JvmField
    @Nullable
    public String subPackageID;

    public OpenSubPackageModel() {
    }

    public OpenSubPackageModel(@Nullable Map<String, ? extends Object> map) {
        this();
        this.subPackageID = MegaUtils.getStringValueOrDefault(map, "subPackageID", null);
    }
}
