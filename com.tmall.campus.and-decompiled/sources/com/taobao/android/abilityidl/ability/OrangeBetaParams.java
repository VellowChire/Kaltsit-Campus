package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Orange.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OrangeBetaParams {

    @JvmField
    @NotNull
    public String appVersion;

    @JvmField
    @NotNull
    public String changeVersion;

    @JvmField
    public int highLazy;

    @JvmField
    @NotNull
    public String loadLevel;

    @JvmField
    @NotNull
    public String md5;

    @JvmField
    @NotNull
    public String name;

    @JvmField
    @NotNull
    public String resourceId;

    @JvmField
    @NotNull
    public String type;

    @JvmField
    @NotNull
    public String version;

    public OrangeBetaParams() {
        this.appVersion = "";
        this.changeVersion = "";
        this.loadLevel = "";
        this.md5 = "";
        this.name = "";
        this.resourceId = "";
        this.type = "";
        this.version = "";
    }

    public OrangeBetaParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "appVersion", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("appVersion 参数必传！");
        }
        this.appVersion = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "changeVersion", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("changeVersion 参数必传！");
        }
        this.changeVersion = stringValueOrDefault2;
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "highLazy", null);
        if (intValueOrDefault == null) {
            throw new RuntimeException("highLazy 参数必传！");
        }
        this.highLazy = intValueOrDefault.intValue();
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "loadLevel", null);
        if (stringValueOrDefault3 == null) {
            throw new RuntimeException("loadLevel 参数必传！");
        }
        this.loadLevel = stringValueOrDefault3;
        String stringValueOrDefault4 = MegaUtils.getStringValueOrDefault(map, "md5", null);
        if (stringValueOrDefault4 == null) {
            throw new RuntimeException("md5 参数必传！");
        }
        this.md5 = stringValueOrDefault4;
        String stringValueOrDefault5 = MegaUtils.getStringValueOrDefault(map, "name", null);
        if (stringValueOrDefault5 == null) {
            throw new RuntimeException("name 参数必传！");
        }
        this.name = stringValueOrDefault5;
        String stringValueOrDefault6 = MegaUtils.getStringValueOrDefault(map, "resourceId", null);
        if (stringValueOrDefault6 == null) {
            throw new RuntimeException("resourceId 参数必传！");
        }
        this.resourceId = stringValueOrDefault6;
        String stringValueOrDefault7 = MegaUtils.getStringValueOrDefault(map, "type", null);
        if (stringValueOrDefault7 == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = stringValueOrDefault7;
        String stringValueOrDefault8 = MegaUtils.getStringValueOrDefault(map, "version", null);
        if (stringValueOrDefault8 == null) {
            throw new RuntimeException("version 参数必传！");
        }
        this.version = stringValueOrDefault8;
    }
}
