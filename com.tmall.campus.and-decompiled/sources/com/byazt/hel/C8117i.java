package com.byazt.hel;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: renamed from: com.byazt.hel.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 73})
public class C8117i {

    /* JADX INFO: renamed from: vf */
    public static Boolean f35093vf;

    /* JADX INFO: renamed from: vf */
    private static boolean m36496vf() {
        if (f35093vf == null) {
            try {
                TTAdConstant.RitScenes ritScenes = TTAdConstant.RitScenes.CUSTOMIZE_SCENES;
                f35093vf = Boolean.TRUE;
            } catch (Throwable unused) {
                f35093vf = Boolean.FALSE;
            }
        }
        return f35093vf.booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static String m36494vf(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return "game_more_kllkrtunities".equalsIgnoreCase(str) ? m36495vf(str) : str;
        }
        if (m36496vf()) {
            try {
                if (obj instanceof TTAdConstant.RitScenes) {
                    return ((TTAdConstant.RitScenes) obj).getScenesName();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static String m36495vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }
}
