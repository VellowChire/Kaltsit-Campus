package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TradeHybridPreBindParams {

    @JvmField
    @NotNull
    public String bizName;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extParams;

    @JvmField
    @NotNull
    public String uniqueKey;

    public TradeHybridPreBindParams() {
        this.bizName = "";
        this.uniqueKey = "";
    }

    public TradeHybridPreBindParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, ProtocolConst.KEY_BIZNAME, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizName 参数必传！");
        }
        this.bizName = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "uniqueKey", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("uniqueKey 参数必传！");
        }
        this.uniqueKey = stringValueOrDefault2;
        this.extParams = MegaUtils.getMapValueOrDefault(map, "extParams");
    }
}
