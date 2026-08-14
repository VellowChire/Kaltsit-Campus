package com.byazt.p349el;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.el.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 950, 16})
public abstract class AbstractC7647vf {
    /* JADX INFO: renamed from: a */
    public abstract void mo33029a(int i);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo33030a();

    /* JADX INFO: renamed from: dt */
    public abstract JSONObject mo33031dt();

    /* JADX INFO: renamed from: t */
    public abstract boolean mo33033t();

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo33036vf(int i);

    /* JADX INFO: renamed from: vf */
    public int m33161vf() {
        JSONObject jSONObjectMo33031dt = mo33031dt();
        if (jSONObjectMo33031dt == null) {
            return 0;
        }
        double dOptDouble = jSONObjectMo33031dt.optDouble("value", 0.0d);
        int iOptInt = jSONObjectMo33031dt.optInt("plan");
        return iOptInt == 1 ? dOptDouble == 0.0d ? 0 : 1 : iOptInt;
    }

    /* JADX INFO: renamed from: t */
    public boolean m33160t(int i) {
        int iM33161vf = m33161vf();
        if (iM33161vf == 0 || mo33030a() || mo33033t() || m33158w(i)) {
            return false;
        }
        return mo33036vf(iM33161vf);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33155dt(int i) {
        return (m33157vf(C9390c.m44357a().m52398uh(), i) ^ true) || (m33157vf(C9390c.m44357a().m52428yb(), i) ^ true);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m33157vf(JSONObject jSONObject, int i) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("valid_type")) == null || jSONArrayOptJSONArray.length() == 0) {
            return true;
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            if (i == jSONArrayOptJSONArray.optInt(i2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    private boolean m33158w(int i) {
        return m33157vf(mo33031dt(), i);
    }

    /* JADX INFO: renamed from: i */
    public void m33159i(int i) {
        int iM33161vf = m33161vf();
        if (iM33161vf == 0 || mo33030a() || mo33033t() || m33158w(i)) {
            return;
        }
        mo33029a(iM33161vf);
    }

    /* JADX INFO: renamed from: vf */
    public static double m33156vf(double d, JSONObject jSONObject) {
        double dOptDouble = jSONObject.optDouble("min_value", -1.0d);
        double dOptDouble2 = jSONObject.optDouble("max_value", 1.0d);
        return d > dOptDouble2 ? dOptDouble2 : d < dOptDouble ? dOptDouble : d;
    }
}
