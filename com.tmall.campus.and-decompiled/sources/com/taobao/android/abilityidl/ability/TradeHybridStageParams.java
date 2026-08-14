package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradeHybrid.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TradeHybridStageParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extParams;

    @JvmField
    @NotNull
    public String sceneName;

    @JvmField
    @NotNull
    public String stage;

    public TradeHybridStageParams() {
        this.stage = "";
        this.sceneName = "";
    }

    public TradeHybridStageParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String strCast2Enum = TradeHybridStage.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, TLogEventConst.PARAM_UPLOAD_STAGE, null));
        if (strCast2Enum == null) {
            throw new RuntimeException("stage 参数必传！");
        }
        this.stage = strCast2Enum;
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "sceneName", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("sceneName 参数必传！");
        }
        this.sceneName = stringValueOrDefault;
        this.extParams = MegaUtils.getMapValueOrDefault(map, "extParams");
    }
}
