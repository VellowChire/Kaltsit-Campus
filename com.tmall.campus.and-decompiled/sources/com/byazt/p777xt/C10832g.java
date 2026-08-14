package com.byazt.p777xt;

import com.byazt.p395gq.C8045a;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xt.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10832g {
    /* JADX INFO: renamed from: vf */
    public static void m52940vf(String str, JSONObject jSONObject) {
        JSONObject jSONObjectM35998dh = C8045a.m35998dh(str);
        if (jSONObjectM35998dh == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectM35998dh.optJSONObject(AtomString.ATOM_values);
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        m52941vf(jSONObjectOptJSONObject, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m52937vf(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectM35998dh = C8045a.m35998dh(str);
        if (jSONObjectM35998dh == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return m52939vf(jSONObject2, jSONObjectM35998dh.optJSONObject("themeValues"), jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private static void m52941vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m52939vf(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52935vf(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM35998dh = C8045a.m35998dh(str);
        if (jSONObjectM35998dh == null || (jSONObjectOptJSONObject = jSONObjectM35998dh.optJSONObject(AtomString.ATOM_values)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    /* JADX INFO: renamed from: vf */
    public static String m52936vf(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM35998dh = C8045a.m35998dh(str);
        if (jSONObjectM35998dh == null || (jSONObjectOptJSONObject = jSONObjectM35998dh.optJSONObject(AtomString.ATOM_values)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m52938vf(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject(AtomString.ATOM_values);
    }

    /* JADX INFO: renamed from: a */
    public static String m52934a(String str, String str2) {
        if (C8046dt.m36050vf()) {
            if (str.indexOf(46) < 0) {
                str = str + PictureMimeType.PNG;
            }
            return str2 + "static/images/" + str;
        }
        return C10836vf.m52955vf(str);
    }
}
