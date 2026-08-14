package com.beizi.fusion;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.j6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6301j6 {

    /* JADX INFO: renamed from: a */
    private final String f24774a;

    /* JADX INFO: renamed from: b */
    private final String f24775b;

    /* JADX INFO: renamed from: c */
    private final String f24776c;

    public C6301j6(String str, String str2) {
        this.f24774a = str;
        this.f24775b = str2;
        this.f24776c = m22388a(str);
    }

    /* JADX INFO: renamed from: a */
    private String m22388a(String str) {
        return str.contains("biz.beizi.adn") ? "AdScope-ASNP" : str.contains("xyz.adscope.common") ? "AdScope-Foundation" : "";
    }

    /* JADX INFO: renamed from: b */
    public String m22390b() {
        return this.f24774a;
    }

    /* JADX INFO: renamed from: c */
    public String m22391c() {
        return TextUtils.isEmpty(this.f24775b) ? "" : this.f24775b;
    }

    /* JADX INFO: renamed from: a */
    public String m22389a() {
        return this.f24776c;
    }
}
