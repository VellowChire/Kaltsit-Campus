package com.taobao.android.sopatch.model;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatch {
    private final String libName;
    private final String md5;
    private final String patchFilePath;
    private final transient int patchVersion;

    public SoPatch(String str, String str2, String str3, int i) {
        this.libName = str;
        this.patchFilePath = str2;
        this.md5 = str3;
        this.patchVersion = i;
    }

    public String libName() {
        return this.libName;
    }

    public String patchFilePath() {
        return this.patchFilePath;
    }

    public String md5() {
        return this.md5;
    }

    public int patchVersion() {
        return this.patchVersion;
    }

    public String toString() {
        return this.patchFilePath + "(" + this.patchVersion + ")";
    }
}
