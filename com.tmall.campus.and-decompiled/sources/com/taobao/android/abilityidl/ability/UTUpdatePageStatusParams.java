package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UT.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UTUpdatePageStatusParams {

    @JvmField
    @Nullable
    public Boolean useTopVisiblePage;

    @JvmField
    @Nullable
    public String utStatus;

    public UTUpdatePageStatusParams() {
    }

    public UTUpdatePageStatusParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.useTopVisiblePage = MegaUtils.getBooleanValueOrDefault(map, "useTopVisiblePage", null);
        this.utStatus = UTStatus.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "utStatus", null));
    }
}
