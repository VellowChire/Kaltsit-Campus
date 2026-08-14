package com.taobao.android.sopatch.model;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchSoText {
    private final String md5;
    private final String name;
    private final int patchVersion;
    private final long size;

    public SoPatchSoText(String str, int i, String str2, long j) {
        this.name = str;
        this.md5 = str2;
        this.size = j;
        this.patchVersion = i;
    }

    public String name() {
        return this.name;
    }

    public String md5() {
        return this.md5;
    }

    public long size() {
        return this.size;
    }

    public int patchVersion() {
        return this.patchVersion;
    }
}
