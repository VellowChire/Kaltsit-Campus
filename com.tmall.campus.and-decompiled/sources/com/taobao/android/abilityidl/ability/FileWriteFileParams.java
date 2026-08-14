package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FileWriteFileParams {

    @JvmField
    @NotNull
    public String data;

    @JvmField
    @NotNull
    public String encoding;

    @JvmField
    @NotNull
    public String path;

    public FileWriteFileParams() {
        this.path = "";
        this.data = "";
        this.encoding = "UTF8";
    }

    public FileWriteFileParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, FileProvider.ATTR_PATH, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("path 参数必传！");
        }
        this.path = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "data", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("data 参数必传！");
        }
        this.data = stringValueOrDefault2;
        String strCast2Enum = FileEncodingType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "encoding", "UTF8"));
        this.encoding = strCast2Enum != null ? strCast2Enum : "UTF8";
    }
}
