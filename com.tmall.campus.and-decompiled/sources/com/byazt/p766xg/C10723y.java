package com.byazt.p766xg;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9816n;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xg.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10723y {

    /* JADX INFO: renamed from: a */
    public static volatile String f49125a;

    /* JADX INFO: renamed from: vf */
    public static volatile String f49126vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10751t m52693vf(String str, InterfaceC9827vf interfaceC9827vf) {
        return ((InterfaceC9816n) C9619dt.getService("storage_service")).getGlobalStorage(interfaceC9827vf, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52698vf(String str, String str2, InterfaceC9827vf interfaceC9827vf) {
        try {
            m52693vf(m52694vf(), interfaceC9827vf).put(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m52691a(String str, String str2, InterfaceC9827vf interfaceC9827vf) {
        try {
            return m52693vf(m52694vf(), interfaceC9827vf).getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52699vf(String str, String str2, InterfaceC9827vf interfaceC9827vf, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("p_version", i);
            m52698vf(str, jSONObject.toString(), interfaceC9827vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52696vf(String str, long j, InterfaceC9827vf interfaceC9827vf) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strM52691a = m52691a(str, "", interfaceC9827vf);
            if (TextUtils.isEmpty(strM52691a)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM52691a);
            if (System.currentTimeMillis() - jSONObject.getLong("time") <= j) {
                return jSONObject.getString("value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m52690a(String str, long j, InterfaceC9827vf interfaceC9827vf) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strM52691a = m52691a(str, "", interfaceC9827vf);
            if (TextUtils.isEmpty(strM52691a)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM52691a);
            if (System.currentTimeMillis() - jSONObject.getLong("time") <= j) {
                return jSONObject.getString("value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52694vf() {
        return "sp_exec_getad_config";
    }

    /* JADX INFO: renamed from: vf */
    public static String m52695vf(InterfaceC9827vf interfaceC9827vf) {
        if (f49126vf == null) {
            f49126vf = m52691a("dev13", (String) null, interfaceC9827vf);
        }
        return f49126vf;
    }

    /* JADX INFO: renamed from: a */
    public static String m52689a(InterfaceC9827vf interfaceC9827vf) {
        if (f49125a == null) {
            f49125a = m52691a("dev15", (String) null, interfaceC9827vf);
        }
        return f49125a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52697vf(String str, InterfaceC9827vf interfaceC9827vf, int i) {
        if (str == null || str.equals(f49126vf)) {
            return;
        }
        f49126vf = str;
        m52699vf("dev13", str, interfaceC9827vf, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m52692a(String str, InterfaceC9827vf interfaceC9827vf, int i) {
        if (str == null || str.equals(f49125a)) {
            return;
        }
        f49125a = str;
        m52699vf("dev15", str, interfaceC9827vf, i);
    }
}
