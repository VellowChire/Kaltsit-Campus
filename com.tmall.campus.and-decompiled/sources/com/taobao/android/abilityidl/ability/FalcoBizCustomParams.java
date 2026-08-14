package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Falco.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FalcoBizCustomParams {

    @JvmField
    @NotNull
    public String bizid;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> extInfo;

    public FalcoBizCustomParams() {
        this.bizid = "";
    }

    public FalcoBizCustomParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "bizid", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizid 参数必传！");
        }
        this.bizid = stringValueOrDefault;
        this.extInfo = MegaUtils.getMapValueOrDefault(map, C3770a.f5523y);
    }
}
