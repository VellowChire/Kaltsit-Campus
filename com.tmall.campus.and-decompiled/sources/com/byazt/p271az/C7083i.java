package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 73})
public class C7083i {

    /* JADX INFO: renamed from: a */
    public String f29133a;

    /* JADX INFO: renamed from: dt */
    public int f29134dt;

    /* JADX INFO: renamed from: i */
    public int f29135i;

    /* JADX INFO: renamed from: mj */
    public String f29136mj;

    /* JADX INFO: renamed from: t */
    public String f29137t;

    /* JADX INFO: renamed from: vf */
    public String f29138vf;

    /* JADX INFO: renamed from: w */
    public int f29139w;

    /* JADX INFO: renamed from: vf */
    public String m28044vf() {
        return this.f29136mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m28046vf(String str) {
        this.f29136mj = str;
    }

    /* JADX INFO: renamed from: a */
    public String m28034a() {
        return this.f29138vf;
    }

    /* JADX INFO: renamed from: a */
    public void m28036a(String str) {
        this.f29138vf = str;
    }

    /* JADX INFO: renamed from: t */
    public String m28041t() {
        return this.f29133a;
    }

    /* JADX INFO: renamed from: t */
    public void m28043t(String str) {
        this.f29133a = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m28037dt() {
        return this.f29137t;
    }

    /* JADX INFO: renamed from: dt */
    public void m28038dt(String str) {
        this.f29137t = str;
    }

    /* JADX INFO: renamed from: i */
    public int m28039i() {
        return this.f29134dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m28045vf(int i) {
        this.f29134dt = i;
    }

    /* JADX INFO: renamed from: w */
    public int m28047w() {
        return this.f29135i;
    }

    /* JADX INFO: renamed from: a */
    public void m28035a(int i) {
        this.f29135i = i;
    }

    /* JADX INFO: renamed from: mj */
    public int m28040mj() {
        return this.f29139w;
    }

    /* JADX INFO: renamed from: t */
    public void m28042t(int i) {
        this.f29139w = i;
    }

    /* JADX INFO: renamed from: y */
    public JSONObject m28048y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", m28041t());
            jSONObject.put("app_size", m28040mj());
            jSONObject.put("comment_num", m28047w());
            jSONObject.put("download_url", m28034a());
            jSONObject.put("package_name", m28037dt());
            jSONObject.put("score", m28039i());
        } catch (Exception e) {
            C8826qa.m41126t(e.toString());
        }
        return jSONObject;
    }
}
