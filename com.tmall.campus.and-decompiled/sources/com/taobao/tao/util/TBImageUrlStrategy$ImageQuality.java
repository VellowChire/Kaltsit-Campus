package com.taobao.tao.util;

/* JADX INFO: loaded from: classes6.dex */
public enum TBImageUrlStrategy$ImageQuality {
    q90("q90"),
    q75("q75"),
    q60("q60"),
    q50("q50"),
    q30("q30"),
    non("");

    String mImageQuality;

    TBImageUrlStrategy$ImageQuality(String str) {
        this.mImageQuality = str;
    }

    public String getImageQuality() {
        return this.mImageQuality;
    }
}
