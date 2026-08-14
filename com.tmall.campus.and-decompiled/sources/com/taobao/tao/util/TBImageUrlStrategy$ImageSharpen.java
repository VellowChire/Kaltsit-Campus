package com.taobao.tao.util;

/* JADX INFO: loaded from: classes6.dex */
public enum TBImageUrlStrategy$ImageSharpen {
    s100("s100"),
    s110("s110"),
    s120("s120"),
    s130("s130"),
    s140("s140"),
    s150("s150"),
    non("");

    String mImageSharpen;

    TBImageUrlStrategy$ImageSharpen(String str) {
        this.mImageSharpen = str;
    }

    public String getImageSharpen() {
        return this.mImageSharpen;
    }
}
