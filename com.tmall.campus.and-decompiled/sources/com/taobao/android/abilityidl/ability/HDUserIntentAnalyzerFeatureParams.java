package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HDUserIntentAnalyzer.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class HDUserIntentAnalyzerFeatureParams {

    @JvmField
    @NotNull
    public String bizIdentifier;

    @JvmField
    @NotNull
    public String currentScene;

    @JvmField
    @NotNull
    public String invokeID;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> queryArgs;

    public HDUserIntentAnalyzerFeatureParams() {
        this.invokeID = "";
        this.bizIdentifier = "";
        this.currentScene = "";
    }

    public HDUserIntentAnalyzerFeatureParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "invokeID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("invokeID 参数必传！");
        }
        this.invokeID = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "bizIdentifier", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("bizIdentifier 参数必传！");
        }
        this.bizIdentifier = stringValueOrDefault2;
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "currentScene", null);
        if (stringValueOrDefault3 == null) {
            throw new RuntimeException("currentScene 参数必传！");
        }
        this.currentScene = stringValueOrDefault3;
        this.queryArgs = MegaUtils.getMapValueOrDefault(map, "queryArgs");
    }
}
