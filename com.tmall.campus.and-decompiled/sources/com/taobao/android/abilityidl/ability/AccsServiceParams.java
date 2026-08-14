package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Accs.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AccsServiceParams {

    @JvmField
    @NotNull
    public String serviceID;

    @JvmField
    @Nullable
    public String tag;

    public AccsServiceParams() {
        this.serviceID = "";
    }

    public AccsServiceParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "serviceID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("serviceID 参数必传！");
        }
        this.serviceID = stringValueOrDefault;
        this.tag = MegaUtils.getStringValueOrDefault(map, "tag", null);
    }
}
