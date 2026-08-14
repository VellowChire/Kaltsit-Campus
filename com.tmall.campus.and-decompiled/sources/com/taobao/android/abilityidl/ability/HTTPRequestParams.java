package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HTTPRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class HTTPRequestParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> data;

    @JvmField
    @Nullable
    public String dataType;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> headers;

    @JvmField
    @Nullable
    public String method;

    @JvmField
    public int timeout;

    @JvmField
    @NotNull
    public String url;

    public HTTPRequestParams() {
        this.url = "";
        this.timeout = 30000;
    }

    public HTTPRequestParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault;
        this.headers = MegaUtils.getMapValueOrDefault(map, "headers");
        this.method = HTTPRequestMethod.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "method", null));
        this.data = MegaUtils.getMapValueOrDefault(map, "data");
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "timeout", 30000);
        this.timeout = intValueOrDefault != null ? intValueOrDefault.intValue() : 30000;
        this.dataType = HTTPRequestDataType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "dataType", null));
    }
}
