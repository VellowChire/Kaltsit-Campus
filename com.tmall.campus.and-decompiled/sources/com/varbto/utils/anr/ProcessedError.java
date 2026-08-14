package com.varbto.utils.anr;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ProcessedError {

    /* JADX INFO: renamed from: a */
    public final String f75544a;

    /* JADX INFO: renamed from: b */
    public final String f75545b;

    /* JADX INFO: renamed from: c */
    public final Map f75546c;

    public ProcessedError(String str, String str2, Map<String, String> map) {
        this.f75544a = str;
        this.f75545b = str2;
        this.f75546c = map;
    }

    public String getCategory() {
        return this.f75545b;
    }

    public String getErrorId() {
        return this.f75544a;
    }

    public Map<String, String> getMetadata() {
        return this.f75546c;
    }
}
