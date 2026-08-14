package com.byazt.p800yx;

import android.content.Context;
import com.byazt.eyk.C7723a;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1257, 16})
public class C11023vf {

    /* JADX INFO: renamed from: a */
    public static int f50501a = 10;

    /* JADX INFO: renamed from: dt */
    public static int f50502dt = 10;

    /* JADX INFO: renamed from: i */
    public static InterfaceC9643vf f50503i = null;

    /* JADX INFO: renamed from: t */
    public static int f50504t = 10;

    /* JADX INFO: renamed from: vf */
    public static int f50505vf = 10;

    /* JADX INFO: renamed from: vf */
    public static void m53814vf(Context context) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m53816vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f50505vf = jSONObject.optInt(MediationConstant.RIT_TYPE_SPLASH, 10);
            f50501a = jSONObject.optInt("reward", 10);
            f50504t = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            f50502dt = iOptInt;
            if (f50505vf < 0) {
                f50505vf = 10;
            }
            if (f50501a < 0) {
                f50501a = 10;
            }
            if (f50504t < 0) {
                f50504t = 10;
            }
            if (iOptInt < 0) {
                f50502dt = 10;
            }
            C7723a.m33733vf("MediaConfig", "splash=", Integer.valueOf(f50505vf), ",reward=", Integer.valueOf(f50501a), ",brand=", Integer.valueOf(f50504t), ",other=", Integer.valueOf(f50502dt));
        } catch (Throwable th) {
            C7723a.m33725t("MediaConfig", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53815vf(InterfaceC9643vf interfaceC9643vf) {
        f50503i = interfaceC9643vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53813vf() {
        InterfaceC9643vf interfaceC9643vf = f50503i;
        if (interfaceC9643vf != null) {
            interfaceC9643vf.clearCache();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m53809a() {
        return f50505vf;
    }

    /* JADX INFO: renamed from: t */
    public static int m53812t() {
        return f50501a;
    }

    /* JADX INFO: renamed from: dt */
    public static int m53810dt() {
        return f50504t;
    }

    /* JADX INFO: renamed from: i */
    public static int m53811i() {
        return f50502dt;
    }
}
