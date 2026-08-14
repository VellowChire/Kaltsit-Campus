package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TradeHybridBizLifecycleParams {

    @JvmField
    @NotNull
    public String bizName;

    @JvmField
    @NotNull
    public String code;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extParams;

    @JvmField
    @NotNull
    public String message;

    @JvmField
    @NotNull
    public String type;

    public TradeHybridBizLifecycleParams() {
        this.type = "";
        this.bizName = "";
        this.code = "unknown";
        this.message = "unknown";
    }

    public TradeHybridBizLifecycleParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = TradeHybridBizLifecycleType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = strCast2Enum;
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, ProtocolConst.KEY_BIZNAME, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizName 参数必传！");
        }
        this.bizName = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "code", "unknown");
        this.code = stringValueOrDefault2 == null ? "unknown" : stringValueOrDefault2;
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "message", "unknown");
        this.message = stringValueOrDefault3 != null ? stringValueOrDefault3 : "unknown";
        this.extParams = MegaUtils.getMapValueOrDefault(map, "extParams");
    }
}
