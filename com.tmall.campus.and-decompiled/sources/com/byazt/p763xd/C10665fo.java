package com.byazt.p763xd;

import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, 88})
public class C10665fo {
    /* JADX INFO: renamed from: vf */
    public static int m52109vf() {
        JSONObject jSONObjectM52245dq = C9390c.m44357a().m52245dq();
        if (jSONObjectM52245dq == null) {
            return 0;
        }
        return jSONObjectM52245dq.optInt("live_max_count", 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m52103a() {
        JSONObject jSONObjectM52245dq = C9390c.m44357a().m52245dq();
        if (jSONObjectM52245dq != null && C9414td.f41929dt >= 7200) {
            return jSONObjectM52245dq.optInt("live_init_max_count", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m52108t() {
        return m52109vf() > 0;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m52105dt() {
        return m52103a() > 0;
    }

    /* JADX INFO: renamed from: i */
    public static int m52106i() {
        JSONObject jSONObjectM52245dq = C9390c.m44357a().m52245dq();
        if (jSONObjectM52245dq == null) {
            return 0;
        }
        return jSONObjectM52245dq.optInt("pangle_max_count", 0);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m52111w() {
        return m52106i() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52110vf(String str) {
        if (TextUtils.equals(str, "com.byted.pangle")) {
            return m52111w();
        }
        if (TextUtils.equals(str, "com.byted.live.lite")) {
            return m52108t();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m52104a(String str) {
        if (TextUtils.equals(str, "com.byted.pangle")) {
            return m52106i();
        }
        if (TextUtils.equals(str, "com.byted.live.lite")) {
            return m52109vf();
        }
        return 0;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m52107mj() {
        return C9390c.m44357a().m52292ie() == 1;
    }
}
