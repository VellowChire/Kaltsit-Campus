package com.kwad.sdk.core.response.model;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.model.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15142b {
    private boolean aXL;
    private boolean anr = true;
    private int mHeight;
    private String mUrl;
    private int mWidth;

    public C15142b(String str, int i, int i2, boolean z, boolean z2) {
        this.mUrl = str;
        this.mWidth = i;
        this.mHeight = i2;
        this.aXL = z2;
    }

    public final String getUrl() {
        return this.mUrl;
    }

    public final int getHeight() {
        return this.mHeight;
    }

    public final int getWidth() {
        return this.mWidth;
    }
}
