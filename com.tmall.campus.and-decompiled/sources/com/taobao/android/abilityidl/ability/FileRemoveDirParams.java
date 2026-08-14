package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: File.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class FileRemoveDirParams {

    @JvmField
    @NotNull
    public String path;

    @JvmField
    public boolean recursive;

    public FileRemoveDirParams() {
        this.path = "";
    }

    public FileRemoveDirParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, FileProvider.ATTR_PATH, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("path 参数必传！");
        }
        this.path = stringValueOrDefault;
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "recursive", Boolean.FALSE);
        this.recursive = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : false;
    }
}
