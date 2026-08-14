package com.byazt.p325di;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.di.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_SIZE_CODE, 71})
public class C7512dt {

    /* JADX INFO: renamed from: a */
    public String f31846a;

    /* JADX INFO: renamed from: dt */
    public int f31847dt;

    /* JADX INFO: renamed from: i */
    public JSONObject f31848i;

    /* JADX INFO: renamed from: t */
    public boolean f31849t;

    /* JADX INFO: renamed from: vf */
    public String f31850vf;

    /* JADX INFO: renamed from: w */
    public int f31851w;

    public C7512dt(String str, String str2, boolean z, int i, JSONObject jSONObject, int i2) {
        this.f31850vf = str;
        this.f31846a = str2;
        this.f31849t = z;
        this.f31847dt = i;
        this.f31848i = jSONObject;
        this.f31851w = i2;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m32130vf() {
        if (this.f31848i == null) {
            this.f31848i = new JSONObject();
        }
        return this.f31848i;
    }

    /* JADX INFO: renamed from: a */
    public String m32126a() {
        return this.f31850vf;
    }

    /* JADX INFO: renamed from: t */
    public String m32129t() {
        return this.f31846a;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m32127dt() {
        return this.f31849t;
    }

    /* JADX INFO: renamed from: i */
    public int m32128i() {
        return this.f31847dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m32131vf(int i) {
        this.f31847dt = i;
    }
}
