package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: Downloader.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DownloaderParams {

    @JvmField
    @Nullable
    public Map<String, ? extends Object> body;

    @JvmField
    @Nullable
    public Map<String, ? extends Object> headers;

    @JvmField
    @Nullable
    public String md5;

    @JvmField
    @NotNull
    public String method;

    @JvmField
    public int minUpdateInterval;

    @JvmField
    @Nullable
    public String name;

    @JvmField
    @NotNull
    public String networkType;

    @JvmField
    @NotNull
    public String path;

    @JvmField
    @Nullable
    public Long size;

    @JvmField
    @NotNull
    public String url;

    public DownloaderParams() {
        this.path = "";
        this.url = "";
        this.minUpdateInterval = 1000;
        this.method = "GET";
        this.networkType = "ANY";
    }

    public DownloaderParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, FileProvider.ATTR_PATH, null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("path 参数必传！");
        }
        this.path = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "url", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("url 参数必传！");
        }
        this.url = stringValueOrDefault2;
        this.name = MegaUtils.getStringValueOrDefault(map, "name", null);
        Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "minUpdateInterval", 1000);
        this.minUpdateInterval = intValueOrDefault != null ? intValueOrDefault.intValue() : 1000;
        String strCast2Enum = DownloaderRequestType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "method", "GET"));
        this.method = strCast2Enum != null ? strCast2Enum : "GET";
        this.size = MegaUtils.getLongValueOrDefault(map, "size", null);
        this.md5 = MegaUtils.getStringValueOrDefault(map, "md5", null);
        String strCast2Enum2 = DownloaderNetworkType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "networkType", "ANY"));
        this.networkType = strCast2Enum2 != null ? strCast2Enum2 : "ANY";
        this.headers = MegaUtils.getMapValueOrDefault(map, "headers");
        this.body = MegaUtils.getMapValueOrDefault(map, AgooConstants.MESSAGE_BODY);
    }
}
