package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsCommonParams {

    @JvmField
    @Nullable
    public String tag;

    public AccsCommonParams() {
    }

    public AccsCommonParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.tag = MegaUtils.getStringValueOrDefault(map, "tag", null);
    }
}
