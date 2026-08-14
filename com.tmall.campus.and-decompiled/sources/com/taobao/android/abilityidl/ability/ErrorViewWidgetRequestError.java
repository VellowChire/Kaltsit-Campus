package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.result.IAbilityResult;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ErrorViewWidget.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ErrorViewWidgetRequestError implements IAbilityResult {

    @JvmField
    @Nullable
    public String api;

    @JvmField
    @Nullable
    public String code;

    @JvmField
    @Nullable
    public String mappingCode;

    @JvmField
    @Nullable
    public String message;

    @JvmField
    @Nullable
    public String reqFalcoId;

    @JvmField
    @Nullable
    public String responseCode;

    @JvmField
    @Nullable
    public String url;

    public ErrorViewWidgetRequestError() {
    }

    public ErrorViewWidgetRequestError(@Nullable Map<String, ? extends Object> map) {
        this();
        this.api = MegaUtils.getStringValueOrDefault(map, "api", null);
        this.url = MegaUtils.getStringValueOrDefault(map, "url", null);
        this.responseCode = MegaUtils.getStringValueOrDefault(map, "responseCode", null);
        this.mappingCode = MegaUtils.getStringValueOrDefault(map, "mappingCode", null);
        this.code = MegaUtils.getStringValueOrDefault(map, "code", null);
        this.message = MegaUtils.getStringValueOrDefault(map, "message", null);
        this.reqFalcoId = MegaUtils.getStringValueOrDefault(map, "reqFalcoId", null);
    }
}
