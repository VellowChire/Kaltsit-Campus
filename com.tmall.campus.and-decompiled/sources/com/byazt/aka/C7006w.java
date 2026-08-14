package com.byazt.aka;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aka.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 80})
public class C7006w {

    /* JADX INFO: renamed from: a */
    public static long f28471a = 0;

    /* JADX INFO: renamed from: dt */
    public static long f28472dt = 0;

    /* JADX INFO: renamed from: g */
    public static boolean f28473g = false;

    /* JADX INFO: renamed from: i */
    public static long f28474i;

    /* JADX INFO: renamed from: mj */
    public static long f28475mj;

    /* JADX INFO: renamed from: t */
    public static long f28476t;

    /* JADX INFO: renamed from: vf */
    public static long f28477vf;

    /* JADX INFO: renamed from: w */
    public static long f28478w;

    /* JADX INFO: renamed from: y */
    public static long f28479y;

    /* JADX INFO: renamed from: vf */
    public static void m26944vf() {
        f28473g = true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26945vf(JSONObject jSONObject, String str) {
        if (f28473g || jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, SystemClock.elapsedRealtime() - f28475mj);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26946vf(JSONObject jSONObject, String str, long j) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, SystemClock.elapsedRealtime() - j);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }
}
