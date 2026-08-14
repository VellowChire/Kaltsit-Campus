package com.byazt.ohi;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ohi.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 906, 80})
public class C9298w {

    /* JADX INFO: renamed from: a */
    public String f41247a;

    /* JADX INFO: renamed from: t */
    public JSONObject f41248t;

    /* JADX INFO: renamed from: vf */
    public final int f41249vf;

    public C9298w(int i) {
        this.f41249vf = i;
    }

    public C9298w(int i, Throwable th) {
        this.f41249vf = i;
        if (th != null) {
            this.f41247a = th.getMessage();
        }
    }

    public C9298w(int i, String str) {
        this.f41249vf = i;
        this.f41247a = str;
    }

    public C9298w(int i, JSONObject jSONObject) {
        this.f41249vf = i;
        this.f41248t = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43933vf() {
        return this.f41249vf == 0;
    }
}
