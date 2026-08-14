package com.bykv.p828vk.component.ttvideo;

/* JADX INFO: loaded from: classes4.dex */
public class PreloaderURLItem {

    /* JADX INFO: renamed from: a */
    private String f51756a;

    /* JADX INFO: renamed from: b */
    private String f51757b;

    /* JADX INFO: renamed from: c */
    private final String f51758c;

    /* JADX INFO: renamed from: d */
    private final long f51759d;

    /* JADX INFO: renamed from: e */
    private String[] f51760e;

    /* JADX INFO: renamed from: f */
    private IPreLoaderItemCallBackListener f51761f;

    public PreloaderURLItem(String str, String str2, long j, String[] strArr) {
        this.f51757b = null;
        this.f51761f = null;
        this.f51756a = str;
        this.f51758c = str2;
        this.f51759d = j;
        this.f51760e = strArr;
    }

    public PreloaderURLItem(String str, String str2, long j, String[] strArr, String str3) {
        this.f51761f = null;
        this.f51756a = str;
        this.f51757b = str3;
        this.f51758c = str2;
        this.f51759d = j;
        this.f51760e = strArr;
    }

    public IPreLoaderItemCallBackListener getCallBackListener() {
        return this.f51761f;
    }

    public String getFilePath() {
        return this.f51757b;
    }

    public String getKey() {
        return this.f51756a;
    }

    public long getPreloadSize() {
        return this.f51759d;
    }

    public String[] getUrls() {
        return this.f51760e;
    }

    public String getVideoId() {
        return this.f51758c;
    }

    public void setCallBackListener(IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        this.f51761f = iPreLoaderItemCallBackListener;
    }

    public void setKey(String str) {
        this.f51756a = str;
    }
}
