package com.byazt.p818zo;

import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p818zo.InterfaceC11153dt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 63})
public class C11151a<T extends InterfaceC11153dt> {

    /* JADX INFO: renamed from: a */
    public String f51149a;

    /* JADX INFO: renamed from: dt */
    public T f51150dt;

    /* JADX INFO: renamed from: i */
    public boolean f51151i = false;

    /* JADX INFO: renamed from: t */
    public JSONObject f51152t;

    /* JADX INFO: renamed from: vf */
    public C7088k f51153vf;

    public C11151a(C7088k c7088k, String str, JSONObject jSONObject, T t) {
        this.f51153vf = c7088k;
        this.f51149a = str;
        this.f51152t = jSONObject;
        this.f51150dt = t;
    }

    /* JADX INFO: renamed from: vf */
    public C7088k m54728vf() {
        return this.f51153vf;
    }

    /* JADX INFO: renamed from: a */
    public String m54724a() {
        return this.f51149a;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m54727t() {
        if (this.f51152t == null) {
            this.f51152t = new JSONObject();
        }
        return this.f51152t;
    }

    /* JADX INFO: renamed from: dt */
    public T m54725dt() {
        return this.f51150dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m54726i() {
        return this.f51151i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54729vf(boolean z) {
        this.f51151i = z;
    }
}
