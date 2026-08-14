package com.byazt.p271az;

import android.os.Bundle;
import com.byazt.p364fe.C7762a;
import com.byazt.p417hp.C8145t;
import com.byazt.p575oy.C9391cp;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.oi */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1576})
public class C7101oi {

    /* JADX INFO: renamed from: cp */
    public C8145t.vf f29428cp;

    /* JADX INFO: renamed from: cz */
    public int f29429cz;

    /* JADX INFO: renamed from: dt */
    public int f29430dt;

    /* JADX INFO: renamed from: fo */
    public long f29431fo;

    /* JADX INFO: renamed from: i */
    public int f29434i;

    /* JADX INFO: renamed from: jq */
    public String f29435jq;

    /* JADX INFO: renamed from: l */
    public long f29437l;

    /* JADX INFO: renamed from: qa */
    public Bundle f29441qa;

    /* JADX INFO: renamed from: t */
    public String f29442t;

    /* JADX INFO: renamed from: tn */
    public String f29443tn;

    /* JADX INFO: renamed from: z */
    public long f29447z;

    /* JADX INFO: renamed from: ot */
    public String f29440ot = C11136po.m54522mj();

    /* JADX INFO: renamed from: vf */
    public int f29444vf = -1;

    /* JADX INFO: renamed from: a */
    public int f29426a = -1;

    /* JADX INFO: renamed from: w */
    public JSONArray f29445w = null;

    /* JADX INFO: renamed from: mj */
    public int f29439mj = 1;

    /* JADX INFO: renamed from: y */
    public long f29446y = System.currentTimeMillis();

    /* JADX INFO: renamed from: g */
    public long f29432g = System.currentTimeMillis();

    /* JADX INFO: renamed from: ju */
    public JSONObject f29436ju = null;

    /* JADX INFO: renamed from: h */
    public int f29433h = -1;

    /* JADX INFO: renamed from: lg */
    public C9391cp f29438lg = C9391cp.m44363vf("");

    /* JADX INFO: renamed from: c */
    public boolean f29427c = false;

    /* JADX INFO: renamed from: vf */
    public C7101oi m28629vf() {
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29444vf = this.f29444vf;
        c7101oi.f29426a = this.f29426a;
        c7101oi.f29445w = this.f29445w;
        c7101oi.f29439mj = this.f29439mj;
        c7101oi.f29446y = this.f29446y;
        c7101oi.f29431fo = this.f29431fo;
        c7101oi.f29447z = this.f29447z;
        c7101oi.f29437l = this.f29437l;
        c7101oi.f29433h = this.f29433h;
        c7101oi.f29443tn = this.f29443tn;
        return c7101oi;
    }

    /* JADX INFO: renamed from: vf */
    public void m28632vf(String str) {
        this.f29440ot = str;
    }

    /* JADX INFO: renamed from: a */
    public String m28628a() {
        return this.f29440ot;
    }

    /* JADX INFO: renamed from: vf */
    public void m28634vf(String str, boolean z) {
        C9391cp c9391cp;
        if (!z || (c9391cp = this.f29438lg) == null || str == null) {
            return;
        }
        c9391cp.m44365a("cst_".concat(str));
    }

    /* JADX INFO: renamed from: vf */
    public void m28633vf(String str, long j, boolean z) {
        C9391cp c9391cp;
        if (!z || (c9391cp = this.f29438lg) == null || str == null) {
            return;
        }
        c9391cp.m44368vf("cst_".concat(str), j);
    }

    /* JADX INFO: renamed from: vf */
    public void m28630vf(int i, String str, int i2, C7762a c7762a) {
        this.f29428cp = new C8145t.vf(i, str, i2, System.currentTimeMillis(), c7762a);
    }

    /* JADX INFO: renamed from: vf */
    public void m28631vf(Object obj, int i) {
        int size = obj != null ? 1 : 0;
        try {
            if (obj instanceof List) {
                size = ((List) obj).size();
            }
        } catch (Exception unused) {
        }
        C8145t.vf vfVar = this.f29428cp;
        if (vfVar != null) {
            vfVar.m36786vf(size);
            C8145t.m36777vf(this.f29428cp, i);
            this.f29428cp = null;
        }
    }
}
