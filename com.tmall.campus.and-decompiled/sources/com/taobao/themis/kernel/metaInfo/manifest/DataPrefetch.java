package com.taobao.themis.kernel.metaInfo.manifest;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class DataPrefetch implements Serializable {

    @Nullable
    private String api;

    @Nullable
    private JSONObject data;

    @Nullable
    private JSONObject extHeaders;

    @Nullable
    private String needLogin;

    @Nullable
    private String pageId;

    @Nullable
    private String src;

    @Nullable
    private String type;

    /* JADX INFO: renamed from: v */
    @Nullable
    private String f71329v;

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    public final void setPageId(@Nullable String str) {
        this.pageId = str;
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    public final void setSrc(@Nullable String str) {
        this.src = str;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @Nullable
    public final String getApi() {
        return this.api;
    }

    public final void setApi(@Nullable String str) {
        this.api = str;
    }

    @Nullable
    public final String getNeedLogin() {
        return this.needLogin;
    }

    public final void setNeedLogin(@Nullable String str) {
        this.needLogin = str;
    }

    @Nullable
    public final String getV() {
        return this.f71329v;
    }

    public final void setV(@Nullable String str) {
        this.f71329v = str;
    }

    @Nullable
    public final JSONObject getData() {
        return this.data;
    }

    public final void setData(@Nullable JSONObject jSONObject) {
        this.data = jSONObject;
    }

    @Nullable
    public final JSONObject getExtHeaders() {
        return this.extHeaders;
    }

    public final void setExtHeaders(@Nullable JSONObject jSONObject) {
        this.extHeaders = jSONObject;
    }
}
