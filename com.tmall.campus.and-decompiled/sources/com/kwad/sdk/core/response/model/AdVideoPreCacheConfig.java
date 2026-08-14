package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class AdVideoPreCacheConfig extends C15131a implements Serializable {
    public static final int DEFAULT_PRE_CACHE_SIZE = 800;
    private static final long serialVersionUID = -3793189825357939577L;
    public int adVideoPreCacheSize;
    public boolean continueLoadingAll;

    public AdVideoPreCacheConfig(int i, boolean z) {
        this.adVideoPreCacheSize = i;
        this.continueLoadingAll = z;
    }

    public AdVideoPreCacheConfig() {
        this.adVideoPreCacheSize = 800;
    }

    public int getAdVideoPreCacheSize() {
        return this.adVideoPreCacheSize;
    }

    public void setAdVideoPreCacheSize(int i) {
        this.adVideoPreCacheSize = i;
    }

    public boolean isContinueLoadingAll() {
        return this.continueLoadingAll;
    }

    public void setContinueLoadingAll(boolean z) {
        this.continueLoadingAll = z;
    }
}
