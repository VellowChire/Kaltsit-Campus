package com.beizi.fusion;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.y4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6779y4 {

    /* JADX INFO: renamed from: a */
    private List f27782a;

    /* JADX INFO: renamed from: b */
    private String f27783b;

    /* JADX INFO: renamed from: a */
    public List m26108a() {
        return this.f27782a;
    }

    /* JADX INFO: renamed from: b */
    public String m26111b() {
        return this.f27783b;
    }

    public String toString() {
        return "{\"version\":\"" + this.f27783b + "\", \"list\":" + AbstractC6558ro.m24330a(this.f27782a) + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    public void m26110a(List list) {
        this.f27782a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m26109a(String str) {
        this.f27783b = str;
    }
}
