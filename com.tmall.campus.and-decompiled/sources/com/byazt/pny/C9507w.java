package com.byazt.pny;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pny.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 80})
public class C9507w {

    /* JADX INFO: renamed from: vf */
    public static volatile C9507w f42509vf;

    /* JADX INFO: renamed from: a */
    public boolean f42510a;

    /* JADX INFO: renamed from: dt */
    public int f42511dt;

    /* JADX INFO: renamed from: w */
    public boolean f42514w;

    /* JADX INFO: renamed from: t */
    public final Set<String> f42513t = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i */
    public final Map<String, Long> f42512i = new ConcurrentHashMap();

    private C9507w() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9507w m45465vf() {
        if (f42509vf == null) {
            synchronized (C9507w.class) {
                try {
                    if (f42509vf == null) {
                        f42509vf = new C9507w();
                    }
                } finally {
                }
            }
        }
        return f42509vf;
    }

    /* JADX INFO: renamed from: t */
    private void m45464t() {
        if (this.f42514w) {
            return;
        }
        this.f42514w = true;
        C9390c.m44357a().m52356qa();
    }

    /* JADX INFO: renamed from: vf */
    public void m45468vf(String str, int i, int i2, String str2) {
        String str3;
        if (!m45466a() || TextUtils.isEmpty(str) || i == 0) {
            return;
        }
        String strValueOf = String.valueOf(i);
        if (i2 != 0) {
            str3 = (strValueOf + "_") + String.valueOf(i2);
        } else {
            str3 = strValueOf;
        }
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(str2, "req_exemption_error_code");
        if (this.f42513t.contains(strValueOf) || this.f42513t.contains(str3)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            interfaceC10751tM52709vf.put(str, jCurrentTimeMillis);
            this.f42512i.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45467vf(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                jSONObject = null;
            }
        }
        m45469vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m45469vf(JSONObject jSONObject) {
        this.f42513t.clear();
        if (jSONObject != null) {
            this.f42510a = jSONObject.optBoolean("enable", false);
            int iOptInt = jSONObject.optInt("duration", 0) * 1000;
            this.f42511dt = iOptInt;
            if (iOptInt <= 0) {
                this.f42510a = false;
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("error_codes");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        this.f42513t.add(strOptString);
                    }
                }
            }
            if (this.f42513t.isEmpty()) {
                this.f42510a = false;
                return;
            }
            return;
        }
        this.f42510a = false;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m45470vf(String str, String str2) {
        if (!m45466a() || TextUtils.isEmpty(str)) {
            return false;
        }
        Long lValueOf = this.f42512i.get(str);
        if (lValueOf == null) {
            long j = C10726dt.m52709vf(str2, "req_exemption_error_code").getLong(str, -1L);
            lValueOf = Long.valueOf(j);
            if (j != -1) {
                this.f42512i.put(str, lValueOf);
            } else {
                lValueOf = null;
            }
        }
        if (lValueOf == null) {
            return true;
        }
        if (System.currentTimeMillis() - lValueOf.longValue() <= this.f42511dt) {
            return false;
        }
        this.f42512i.remove(str);
        C10726dt.m52709vf(str2, "req_exemption_error_code").remove(str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45466a() {
        m45464t();
        return this.f42510a;
    }
}
