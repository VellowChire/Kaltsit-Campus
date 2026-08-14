package com.byazt.aze;

import android.text.TextUtils;
import com.byazt.bhj.C7236a;
import com.byazt.bhj.C7238vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p581pe.C9454y;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aze.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public final class C7145z {
    /* JADX INFO: renamed from: vf */
    public static void m29224vf(C7238vf c7238vf, C7236a c7236a, EnumC9451t enumC9451t) {
        if (c7238vf == null || c7238vf.m29905vf() == null || enumC9451t == null) {
            return;
        }
        JSONObject jSONObjectM29905vf = c7238vf.m29905vf();
        long jOptLong = jSONObjectM29905vf.optLong("crash_time");
        int iM29222a = m29222a(m29223vf(oO00OOOo.OooO0OO));
        String strM33121vf = C9454y.m45124t().m33121vf();
        if (jOptLong <= 0 || iM29222a <= 0 || TextUtils.isEmpty(strM33121vf) || "0".equals(strM33121vf) || TextUtils.isEmpty(enumC9451t.m45116vf())) {
            return;
        }
        try {
            String str = "android_" + iM29222a + "_" + strM33121vf + "_" + jOptLong + "_" + enumC9451t;
            if (c7236a != null) {
                JSONObject jSONObjectM29883vf = c7236a.m29883vf();
                if (jSONObjectM29883vf != null) {
                    jSONObjectM29883vf.put("unique_key", str);
                    return;
                }
                return;
            }
            jSONObjectM29905vf.put("unique_key", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m29223vf(String str) {
        Map<String, Object> mapM33119vf;
        if (C9454y.m45125vf() == null || (mapM33119vf = C9454y.m45125vf().m33119vf()) == null) {
            return null;
        }
        Object obj = mapM33119vf.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int m29222a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            C7132fo.m29143a(e);
            return 0;
        }
    }
}
