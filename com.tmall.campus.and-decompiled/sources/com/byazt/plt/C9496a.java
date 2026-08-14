package com.byazt.plt;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.plt.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES, 63})
public class C9496a {
    /* JADX INFO: renamed from: vf */
    public static <T> void m45419vf(String str, T t, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("min_version", 7611);
            jSONObject.put("data", t);
            interfaceSharedPreferencesC9951i.put(m45417vf(str, true), jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m45412vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, int i) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        if (TextUtils.isEmpty(strM45410t)) {
            return i;
        }
        try {
            return Integer.parseInt(strM45410t);
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m45413vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, long j) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        if (TextUtils.isEmpty(strM45410t)) {
            return j;
        }
        try {
            return Long.parseLong(strM45410t);
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static float m45411vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, float f) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        if (TextUtils.isEmpty(strM45410t)) {
            return f;
        }
        try {
            return Float.parseFloat(strM45410t);
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
            return f;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Set<String> m45418vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, Set<String> set) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        if (TextUtils.isEmpty(strM45410t)) {
            return set;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM45410t);
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    hashSet.add(strOptString);
                }
            }
            return hashSet;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return set;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45420vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, boolean z) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        if (TextUtils.isEmpty(strM45410t)) {
            return z;
        }
        try {
            return Boolean.parseBoolean(strM45410t);
        } catch (NumberFormatException e) {
            C8826qa.m41139vf(e);
            return z;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m45416vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i, String str2) {
        String strM45410t = m45410t(str, interfaceSharedPreferencesC9951i);
        return TextUtils.isEmpty(strM45410t) ? str2 : strM45410t;
    }

    /* JADX INFO: renamed from: t */
    private static String m45410t(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        if (!TextUtils.isEmpty(str) && interfaceSharedPreferencesC9951i != null) {
            try {
                if (TextUtils.isEmpty(null)) {
                    return m45415vf(m45417vf(str, true), interfaceSharedPreferencesC9951i);
                }
                return null;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static String m45415vf(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        return m45414vf(interfaceSharedPreferencesC9951i.get(str, (String) null));
    }

    /* JADX INFO: renamed from: vf */
    public static String m45414vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (7611 < jSONObject.optInt("min_version")) {
                return null;
            }
            String strOptString = jSONObject.optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return strOptString;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m45417vf(String str, boolean z) {
        if (z) {
            return str + "_bst";
        }
        return str + "_pl";
    }

    /* JADX INFO: renamed from: a */
    public static void m45409a(String str, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            interfaceSharedPreferencesC9951i.remove(m45417vf(str, true));
        } catch (Exception unused) {
        }
    }
}
