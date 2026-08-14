package com.byazt.pny;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pny.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 71})
public class C9503dt {
    /* JADX INFO: renamed from: vf */
    public static boolean m45455vf(String str) {
        int iM52360qq;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String str2 = C10726dt.m52709vf(C10735vf.m52726dt(), "fsswiper_freq").get(str, "");
            if (TextUtils.isEmpty(str2) || (iM52360qq = C9390c.m44357a().m52360qq()) <= 0) {
                return false;
            }
            if (new JSONObject(str2).optInt(m45454vf(), 0) >= iM52360qq) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m45452a(String str) {
        m45453t(str);
    }

    /* JADX INFO: renamed from: t */
    private static void m45453t(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(C10735vf.m52726dt(), "fsswiper_freq");
        try {
            String str2 = interfaceC10751tM52709vf.get(str, "");
            if (TextUtils.isEmpty(str2)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str2);
            }
            String strM45454vf = m45454vf();
            int iOptInt = jSONObject.optInt(strM45454vf, 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(strM45454vf, iOptInt + 1);
            interfaceC10751tM52709vf.put(str, jSONObject2.toString());
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    /* JADX INFO: renamed from: vf */
    private static String m45454vf() {
        try {
            return new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        } catch (Exception unused) {
            return null;
        }
    }
}
