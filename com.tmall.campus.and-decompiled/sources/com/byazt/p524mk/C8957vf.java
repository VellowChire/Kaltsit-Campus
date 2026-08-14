package com.byazt.p524mk;

import com.byazt.kow.C8665a;
import com.byazt.p399gv.C8069ju;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 746, 16})
public class C8957vf {

    /* JADX INFO: renamed from: vf */
    public final int f39795vf;

    /* JADX INFO: renamed from: dt */
    public int m41949dt() {
        return 2;
    }

    public C8957vf(int i) {
        this.f39795vf = i;
    }

    public C8957vf(int i, boolean z) {
        this.f39795vf = i;
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.mk.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C8957vf.this.m41947w();
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m41947w() {
        C8075y.m36204vf(new AbstractRunnableC10183mj("csj-plugin-check") { // from class: com.byazt.mk.vf.2
            @Override // java.lang.Runnable
            public void run() {
                if (C8957vf.this.m41948a() == 5) {
                    C8665a.m40103vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public int m41953vf(int i) {
        int i2 = this.f39795vf >> i;
        int i3 = i2 & 7;
        if (i3 == 0) {
            return m41949dt();
        }
        return ((i2 & 8) >> 3) == 1 ? -i3 : i3;
    }

    /* JADX INFO: renamed from: vf */
    public int m41952vf() {
        return m41953vf(0);
    }

    /* JADX INFO: renamed from: a */
    public int m41948a() {
        return m41953vf(4);
    }

    /* JADX INFO: renamed from: t */
    public int m41951t() {
        return m41953vf(8);
    }

    /* JADX INFO: renamed from: vf */
    public int m41954vf(String str) {
        if ("com.byted.live.lite".equals(str)) {
            if (C9390c.m44357a().m52365rb()) {
                return m41948a();
            }
            return 4;
        }
        if ("com.byted.csj.ext".equals(str)) {
            return m41951t();
        }
        if ("com.byted.pangle".equals(str)) {
            return m41952vf();
        }
        return m41949dt();
    }

    /* JADX INFO: renamed from: i */
    public void m41950i() {
        JSONObject jSONObjectM52290ib = C9390c.m44357a().m52290ib();
        if (jSONObjectM52290ib == null) {
            return;
        }
        try {
            m41945vf(jSONObjectM52290ib, "com.byted.live.lite", 4, true);
            m41945vf(jSONObjectM52290ib, "com.byted.csj.ext", 8, true);
            m41945vf(jSONObjectM52290ib, "com.byted.mixed", 0, true);
            m41945vf(jSONObjectM52290ib, "com.byted.pangle", 0, false);
        } catch (Throwable th) {
            C8826qa.m41123a("onReceiveServerStatus", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41945vf(JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("state", 2);
        int iOptInt2 = jSONObjectOptJSONObject.optInt("plugin_v", 0);
        if (iOptInt == 5) {
            int iM36161a = C8069ju.m36161a(str);
            int iM36168t = C8069ju.m36168t(str);
            int iM36166i = C8069ju.m36166i(str);
            String strOptString = jSONObjectOptJSONObject.optString("api_rule", "=");
            String strOptString2 = jSONObjectOptJSONObject.optString("plugin_rule", "=");
            if (m41946vf(iM36161a, jSONObjectOptJSONObject.optInt("api_v", 0), strOptString)) {
                if ((z || iM36168t > iM36166i) && m41946vf(iM36168t, iOptInt2, strOptString2)) {
                    C8069ju.m36171vf(str, 0);
                }
                List<Integer> listM36164dt = C8069ju.m36164dt(str);
                if (listM36164dt != null) {
                    for (Integer num : listM36164dt) {
                        if (num.intValue() != iM36168t && m41946vf(num.intValue(), iOptInt2, strOptString2)) {
                            C8069ju.m36171vf(str, num.intValue());
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (iOptInt == -1 && m41953vf(i) == 5 && C8069ju.m36168t(str) > C8069ju.m36166i(str)) {
            C8069ju.m36171vf(str, iOptInt2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41946vf(int i, int i2, String str) {
        str.hashCode();
        switch (str) {
            case "<":
                return i < i2;
            case "=":
            case "==":
                return i == i2;
            case ">":
                return i > i2;
            case "<=":
                return i <= i2;
            case ">=":
                return i >= i2;
            default:
                return false;
        }
    }

    public String toString() {
        return String.valueOf(this.f39795vf);
    }
}
