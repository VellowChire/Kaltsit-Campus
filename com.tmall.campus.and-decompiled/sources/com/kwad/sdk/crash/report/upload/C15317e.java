package com.kwad.sdk.crash.report.upload;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.upload.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15317e {
    public static C15317e bfU = new C15317e(-11, "Please init.");
    public static C15317e bfV = new C15317e(-12, "error when zip_file");
    public static C15317e bfW = new C15317e(-13, "There is no valid network.");
    public static C15317e bfX = new C15317e(-14, "Token is invalid.");
    public static C15317e bfY = new C15317e(-15, "upload task execute frequence exceed.");
    public static C15317e bfZ = new C15317e(-16, "process request fail.");
    public static C15317e bga = new C15317e(-17, "sever response error http code");
    public static C15317e bgb = new C15317e(-18, "sever response error result code");
    public static C15317e bgc = new C15317e(-19, "server bad response.");
    private final int bgd;
    private final String bge;

    private C15317e(int i, String str) {
        this.bgd = i;
        this.bge = str;
    }

    /* JADX INFO: renamed from: CZ */
    public final String m69819CZ() {
        return this.bge;
    }
}
