package com.taobao.tao.util;

/* JADX INFO: loaded from: classes6.dex */
public enum TBImageUrlStrategy$CutType {
    xz("xz"),
    non("");

    String mCutType;

    TBImageUrlStrategy$CutType(String str) {
        this.mCutType = str;
    }

    public String getCutType() {
        return this.mCutType;
    }
}
