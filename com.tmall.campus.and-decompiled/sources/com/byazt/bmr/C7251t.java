package com.byazt.bmr;

import android.content.Context;
import android.os.Vibrator;
import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7099n;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bmr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 503, 15})
public class C7251t {
    /* JADX INFO: renamed from: vf */
    public static boolean m29985vf(Context context) {
        return m29979dt(context) && m29980i(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m29978a(Context context) {
        Vibrator vibratorM29981t = m29981t(context);
        if (vibratorM29981t != null) {
            vibratorM29981t.cancel();
        }
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m29979dt(Context context) {
        return context.getPackageManager().checkPermission("android.permission.VIBRATE", context.getPackageName()) == 0;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m29980i(Context context) {
        Vibrator vibratorM29981t = m29981t(context);
        return vibratorM29981t != null && vibratorM29981t.hasVibrator();
    }

    /* JADX INFO: renamed from: t */
    public static Vibrator m29981t(Context context) {
        try {
            return (Vibrator) context.getSystemService("vibrator");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29982vf(Context context, C7099n c7099n) {
        new C7252vf(context, c7099n).m29991a();
    }

    /* JADX INFO: renamed from: vf */
    public static void m29984vf(JSONObject jSONObject, Context context, C7088k c7088k) {
        if (jSONObject == null || context == null) {
            return;
        }
        m29983vf(jSONObject.optString("id"), jSONObject.optJSONArray("pattern"), context, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29983vf(String str, JSONArray jSONArray, Context context, C7088k c7088k) {
        C7099n c7099nM28116a;
        if (jSONArray != null && jSONArray.length() > 0) {
            c7099nM28116a = new C7099n(str, jSONArray);
        } else {
            c7099nM28116a = (TextUtils.isEmpty(str) || c7088k == null) ? null : c7088k.m28116a(str);
        }
        if (c7099nM28116a != null) {
            m29982vf(context, c7099nM28116a);
        }
    }
}
