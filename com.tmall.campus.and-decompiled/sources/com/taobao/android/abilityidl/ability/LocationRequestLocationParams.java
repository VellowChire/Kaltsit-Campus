package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class LocationRequestLocationParams {

    @JvmField
    @NotNull
    public String accuracy;

    @JvmField
    @NotNull
    public String bizName;

    @JvmField
    @NotNull
    public String expires;

    @JvmField
    public boolean needAddress;

    public LocationRequestLocationParams() {
        this.bizName = "";
        this.expires = "TWO_HOUR";
        this.accuracy = "LOW_MODE";
        this.needAddress = true;
    }

    public LocationRequestLocationParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, ProtocolConst.KEY_BIZNAME, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizName 参数必传！");
        }
        this.bizName = stringValueOrDefault;
        String strCast2Enum = LocationExpires.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "expires", "TWO_HOUR"));
        this.expires = strCast2Enum != null ? strCast2Enum : "TWO_HOUR";
        String strCast2Enum2 = LocationAccuracy.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "accuracy", "LOW_MODE"));
        this.accuracy = strCast2Enum2 != null ? strCast2Enum2 : "LOW_MODE";
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "needAddress", Boolean.TRUE);
        this.needAddress = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : true;
    }
}
