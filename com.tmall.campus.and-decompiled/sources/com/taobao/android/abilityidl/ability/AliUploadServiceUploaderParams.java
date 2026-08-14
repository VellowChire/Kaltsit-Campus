package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: AliUploadService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AliUploadServiceUploaderParams {

    @JvmField
    @NotNull
    public String bizCode;

    @JvmField
    public int minUpdateInterval;

    @JvmField
    @NotNull
    public String networkType;

    @JvmField
    @NotNull
    public String path;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> xArupMeta;

    public AliUploadServiceUploaderParams() {
        this.path = "";
        this.bizCode = "";
        this.minUpdateInterval = 1000;
        this.networkType = "ANY";
    }

    public AliUploadServiceUploaderParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, FileProvider.ATTR_PATH, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("path 参数必传！");
        }
        this.path = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "bizCode", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("bizCode 参数必传！");
        }
        this.bizCode = stringValueOrDefault2;
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "minUpdateInterval", 1000);
        this.minUpdateInterval = intValueOrDefault != null ? intValueOrDefault.intValue() : 1000;
        String strCast2Enum = AliUploadServiceNetworkType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "networkType", "ANY"));
        this.networkType = strCast2Enum != null ? strCast2Enum : "ANY";
        this.xArupMeta = MegaUtils.getMapValueOrDefault(map, "xArupMeta");
    }
}
