package com.byazt.p817zn;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import com.byazt.p767xh.C10726dt;
import com.byazt.xjb.C10735vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 15})
public final class C11141t {

    /* JADX INFO: renamed from: a */
    public static JSONObject f51088a = null;

    /* JADX INFO: renamed from: t */
    public static boolean f51089t = false;

    /* JADX INFO: renamed from: vf */
    public static long f51090vf;

    /* JADX INFO: renamed from: vf */
    public static void m54628vf() {
        if (!C9420y.m44864qa().m44974z()) {
            f51090vf |= 1;
        }
        if (!C9420y.m44864qa().m44888dt()) {
            f51090vf |= 2;
        }
        if (C9420y.m44864qa().m44880cz().alist()) {
            return;
        }
        f51090vf |= 4;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54629vf(JSONObject jSONObject) {
        f51088a = jSONObject;
        if (jSONObject.optBoolean("pglam_getwvid_enable", true)) {
            return;
        }
        f51090vf |= 8;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m54626a() {
        JSONObject jSONObject = f51088a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String str = C10726dt.m52705a(C10735vf.m52726dt(), C10674z.m52197i()).get("pglam", "");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                f51088a = jSONObject2;
                return jSONObject2;
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static long m54627t() {
        if (!f51089t) {
            m54628vf();
            f51089t = true;
        }
        if (f51088a == null) {
            JSONObject jSONObjectM54626a = m54626a();
            f51088a = jSONObjectM54626a;
            if (jSONObjectM54626a != null) {
                m54629vf(jSONObjectM54626a);
            }
        }
        return f51090vf;
    }
}
