package com.byazt.p400gw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1344, 16})
public class C8081vf {

    /* JADX INFO: renamed from: a */
    public C7796vf.vf f34922a;

    /* JADX INFO: renamed from: dt */
    public int f34923dt;

    /* JADX INFO: renamed from: g */
    public C8080a f34924g;

    /* JADX INFO: renamed from: i */
    public C7796vf.vf f34925i;

    /* JADX INFO: renamed from: mj */
    public float f34926mj;

    /* JADX INFO: renamed from: t */
    public int f34927t;

    /* JADX INFO: renamed from: vf */
    public C7796vf.vf f34928vf;

    /* JADX INFO: renamed from: w */
    public float f34929w;

    /* JADX INFO: renamed from: y */
    public int f34930y;

    /* JADX INFO: renamed from: vf */
    public void m36257vf(String str) {
        if (C7796vf.m34327t(str)) {
            this.f34928vf = C7796vf.m34325a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36252a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gradient", null);
            if (strOptString == null || !C7796vf.m34327t(strOptString)) {
                return;
            }
            this.f34922a = C7796vf.m34325a(strOptString);
            this.f34927t = jSONObject.optInt("duration", 2200);
            this.f34923dt = jSONObject.optInt("playCount", -1);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36258vf(String str, Context context) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gradient", null);
            if (strOptString == null || !C7796vf.m34327t(strOptString)) {
                return;
            }
            this.f34925i = C7796vf.m34325a(strOptString);
            this.f34929w = C7798y.m34335vf(context, (float) jSONObject.optDouble("width", 76.0d));
            this.f34926mj = (float) jSONObject.optDouble("opacity", 0.9d);
            this.f34930y = jSONObject.optInt(MUSConstants.STEPS, 24);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36259vf() {
        return (this.f34928vf == null && this.f34922a == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m36253a() {
        return (this.f34928vf == null && this.f34922a == null && this.f34925i == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m36256vf(View view, Drawable drawable, float f, float[] fArr) {
        int[] iArr;
        float[] fArr2;
        float[] fArr3;
        boolean z = m36259vf() && f > 0.0f;
        C7796vf.vf vfVar = this.f34925i;
        boolean z2 = vfVar != null;
        if (!z && !z2) {
            this.f34924g = null;
            view.setBackground(drawable);
            return;
        }
        if (z) {
            C7796vf.vf vfVar2 = this.f34922a;
            if (vfVar2 != null) {
                iArr = vfVar2.f33276a;
                fArr3 = vfVar2.f33277t;
            } else {
                C7796vf.vf vfVar3 = this.f34928vf;
                iArr = vfVar3.f33276a;
                fArr3 = vfVar3.f33277t;
            }
            fArr2 = fArr3;
        } else {
            iArr = null;
            fArr2 = null;
        }
        C8080a c8080a = new C8080a(drawable, iArr, fArr2, f, fArr, this.f34922a != null, this.f34927t, this.f34923dt, z2, this.f34929w, this.f34926mj, this.f34930y, z2 ? vfVar.f33276a : null, z2 ? vfVar.f33277t : null);
        this.f34924g = c8080a;
        view.setBackground(c8080a);
    }

    /* JADX INFO: renamed from: t */
    public void m36255t() {
        C8080a c8080a = this.f34924g;
        if (c8080a == null || !c8080a.m36250t()) {
            return;
        }
        this.f34924g.m36251vf();
    }

    /* JADX INFO: renamed from: dt */
    public void m36254dt() {
        C8080a c8080a = this.f34924g;
        if (c8080a != null) {
            c8080a.m36249a();
        }
    }
}
