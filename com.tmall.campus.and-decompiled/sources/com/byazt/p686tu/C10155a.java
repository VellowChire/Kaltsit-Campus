package com.byazt.p686tu;

import android.text.TextUtils;
import com.byazt.p349el.AbstractC7647vf;
import com.byazt.p349el.C7645a;
import com.byazt.p349el.C7646t;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tu.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1140, 63})
public class C10155a extends AbstractC7647vf {

    /* JADX INFO: renamed from: a */
    public double f45900a;

    /* JADX INFO: renamed from: t */
    public String f45903t;

    /* JADX INFO: renamed from: dt */
    public final String f45901dt = "xgc_prop_volume";

    /* JADX INFO: renamed from: i */
    public volatile int f45902i = -2;

    /* JADX INFO: renamed from: vf */
    public C10156vf f45904vf = new C10156vf(C9390c.getContext());

    /* JADX INFO: renamed from: i */
    public int m49502i() {
        return this.f45902i;
    }

    /* JADX INFO: renamed from: vf */
    public void m49504vf(double d) {
        this.f45900a = d;
    }

    /* JADX INFO: renamed from: vf */
    public void m49505vf(String str) {
        this.f45903t = str;
    }

    /* JADX INFO: renamed from: w */
    public int m49506w() {
        return (int) C7646t.m33134vf().m33152w();
    }

    /* JADX INFO: renamed from: mj */
    public int m49503mj() {
        int iM49506w = m49506w();
        int iM49509a = this.f45904vf.m49509a() - this.f45904vf.m49512vf();
        if (iM49509a != 0) {
            return Math.round((iM49506w * 100.0f) / iM49509a);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m49501a(double d) {
        int iM49509a = this.f45904vf.m49509a();
        int iM49512vf = this.f45904vf.m49512vf();
        int i = (int) d;
        if (d < iM49509a) {
            iM49509a = d <= ((double) iM49512vf) ? iM49512vf : i;
        }
        this.f45902i = iM49509a;
        this.f45904vf.m49513vf(iM49509a);
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: dt */
    public JSONObject mo33031dt() {
        return C9390c.m44357a().m52398uh();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[PHI: r7
  0x0019: PHI (r7v2 double) = (r7v0 double), (r7v1 double) binds: [B:8:0x0017, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo33036vf(int i) {
        double dM49500vf;
        JSONObject jSONObjectMo33031dt = mo33031dt();
        if (jSONObjectMo33031dt == null) {
            return false;
        }
        if (i != 1) {
            if (i == 2) {
                dM49500vf = m49500vf(jSONObjectMo33031dt);
            }
            return false;
        }
        dM49500vf = jSONObjectMo33031dt.optDouble("value", 0.0d);
        double d = -1.0d;
        if (dM49500vf <= -1.0d) {
            dM49500vf = d;
        } else {
            d = 1.0d;
            if (dM49500vf >= 1.0d) {
            }
        }
        return false;
        if (dM49500vf != 0.0d && dM49500vf != -2.0d) {
            m49501a(((double) m49506w()) + (((double) (this.f45904vf.m49509a() - this.f45904vf.m49512vf())) * dM49500vf));
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private double m49500vf(JSONObject jSONObject) {
        double d;
        int i;
        double d2;
        int i2;
        if (jSONObject == null) {
            return -2.0d;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("applist");
        double dOptDouble = jSONObject.optDouble("content_factor", 0.0d);
        double dOptDouble2 = jSONObject.optDouble("duration_factor", 0.0d);
        double dOptDouble3 = jSONObject.optDouble("night_factor", 0.0d);
        double dOptDouble4 = jSONObject.optDouble("week_factor", 0.0d);
        double dOptDouble5 = jSONObject.optDouble("headset_factor", 0.0d);
        double dOptDouble6 = jSONObject.optDouble("factor", 0.0d);
        if (jSONArrayOptJSONArray == null || TextUtils.isEmpty(this.f45903t) || !jSONArrayOptJSONArray.toString().contains(this.f45903t)) {
            d = dOptDouble6;
            i = -1;
        } else {
            d = dOptDouble6;
            i = 1;
        }
        int i3 = this.f45900a >= 10.0d ? 1 : -1;
        int i4 = C7645a.m33123a() ? 1 : -1;
        int i5 = C7645a.m33125vf() ? 1 : -1;
        if (this.f45904vf.m49510dt()) {
            i2 = 1;
            d2 = dOptDouble5;
        } else {
            d2 = dOptDouble5;
            i2 = -1;
        }
        return AbstractC7647vf.m33156vf(((((double) i) * dOptDouble) + (((double) i3) * dOptDouble2) + (((double) i4) * dOptDouble3) + (dOptDouble4 * ((double) i5)) + (((double) i2) * d2)) * d, jSONObject);
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: a */
    public void mo33029a(int i) {
        float fM33152w = C7646t.m33134vf().m33152w();
        if (fM33152w != -2.0f) {
            int iM49509a = this.f45904vf.m49509a();
            int iM49512vf = this.f45904vf.m49512vf();
            int i2 = (int) fM33152w;
            if (fM33152w < iM49509a) {
                iM49509a = fM33152w <= ((float) iM49512vf) ? iM49512vf : i2;
            }
            this.f45902i = iM49509a;
            this.f45904vf.m49513vf(iM49509a);
        }
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: a */
    public boolean mo33030a() {
        return C7646t.m33134vf().m33142dt();
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: t */
    public boolean mo33033t() {
        int iM49503mj = m49503mj();
        return iM49503mj >= 94 || iM49503mj <= 6;
    }
}
