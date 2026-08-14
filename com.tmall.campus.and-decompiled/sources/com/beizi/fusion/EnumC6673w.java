package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.w */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6673w {
    INIT_DONE(1, "init success"),
    ALREADY_INIT(2, "already_init"),
    ERROR_CONFIG_PARSE_FAIL(1003, "config parse fail"),
    ERROR_CONFIG_RESPONSE_ERROR(1004, "config response error"),
    ERROR_CONFIG_APP_ID(1005, "config app id error"),
    ERROR_INIT_WITH_DIFFERENT_APP_ID(1006, "init with different app id"),
    ERROR_CONFIG_REQUEST_TIMEOUT(1007, "request timeout"),
    ERROR_UNEXPECTED(1009, "error unexpected"),
    ERROR_SDK_SUPPORT_CLASS_MISSED(9001, "sdk support class missed, please check all necessary aar has implemented...");


    /* JADX INFO: renamed from: a */
    private final int f26904a;

    /* JADX INFO: renamed from: b */
    private final String f26905b;

    EnumC6673w(int i, String str) {
        this.f26905b = str;
        this.f26904a = i;
    }

    /* JADX INFO: renamed from: b */
    public int m25125b() {
        return this.f26904a;
    }

    /* JADX INFO: renamed from: c */
    public String m25126c() {
        return this.f26905b;
    }
}
