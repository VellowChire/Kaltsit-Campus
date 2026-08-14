package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TradeHybridUnexpectedReachParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extParams;

    public TradeHybridUnexpectedReachParams() {
    }

    public TradeHybridUnexpectedReachParams(@Nullable Map<String, ? extends Object> map) {
        this();
        this.extParams = MegaUtils.getMapValueOrDefault(map, "extParams");
    }
}
