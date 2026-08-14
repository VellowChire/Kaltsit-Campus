package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C7065cz {

    /* JADX INFO: renamed from: vf */
    public static volatile String f28851vf;

    /* JADX INFO: renamed from: a */
    public String f28852a;

    /* JADX INFO: renamed from: dt */
    public int f28853dt;

    /* JADX INFO: renamed from: g */
    public boolean f28854g;

    /* JADX INFO: renamed from: i */
    public JSONObject f28855i;

    /* JADX INFO: renamed from: mj */
    public String f28856mj;

    /* JADX INFO: renamed from: t */
    public String f28857t;

    /* JADX INFO: renamed from: w */
    public int f28858w;

    /* JADX INFO: renamed from: y */
    public String f28859y;

    /* JADX INFO: renamed from: vf */
    public static void m27664vf(String str) {
        f28851vf = str;
    }

    public C7065cz() {
        this.f28856mj = "";
        this.f28859y = "";
    }

    public C7065cz(JSONObject jSONObject) {
        this.f28856mj = "";
        this.f28859y = "";
        if (jSONObject == null) {
            return;
        }
        m27666a(jSONObject.optString(C4582g.a.f12065q));
        m27671t(jSONObject.optString("fallback_url"));
        m27672vf(jSONObject.optInt("fallback_type"));
        this.f28855i = jSONObject.optJSONObject("addon_params");
        this.f28858w = jSONObject.optInt("fallback_landing");
        this.f28856mj = jSONObject.optString("fallback_landing_ugen_url");
        this.f28859y = jSONObject.optString("fallback_landing_ugen_md5");
    }

    /* JADX INFO: renamed from: vf */
    public void m27674vf(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C4582g.a.f12065q, m27665a());
            jSONObject2.put("fallback_url", m27667dt());
            jSONObject2.put("fallback_type", m27668i());
            jSONObject2.put("addon_params", this.f28855i);
            jSONObject2.put("fallback_landing", this.f28858w);
            jSONObject2.put("fallback_landing_ugen_url", this.f28856mj);
            jSONObject2.put("fallback_landing_ugen_md5", this.f28859y);
            jSONObject.put(MeishuOpenDeepLinkActivity.KEY_DEEP_LINK, jSONObject2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27676vf() {
        return this.f28854g;
    }

    /* JADX INFO: renamed from: vf */
    public void m27675vf(boolean z) {
        this.f28854g = z;
    }

    /* JADX INFO: renamed from: a */
    public String m27665a() {
        return m27663dt(f28851vf);
    }

    /* JADX INFO: renamed from: t */
    public int m27670t() {
        return this.f28858w;
    }

    /* JADX INFO: renamed from: dt */
    private String m27663dt(String str) {
        if (this.f28855i != null && !TextUtils.isEmpty(str) && this.f28852a != null) {
            String strOptString = this.f28855i.optString(str);
            if (!TextUtils.isEmpty(strOptString)) {
                return this.f28852a + (this.f28852a.contains("?") ? "&" : "?") + strOptString;
            }
        }
        return this.f28852a;
    }

    /* JADX INFO: renamed from: a */
    public void m27666a(String str) {
        this.f28852a = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m27667dt() {
        return this.f28857t;
    }

    /* JADX INFO: renamed from: t */
    public void m27671t(String str) {
        this.f28857t = str;
    }

    /* JADX INFO: renamed from: i */
    public int m27668i() {
        return this.f28853dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m27672vf(int i) {
        this.f28853dt = i;
    }

    /* JADX INFO: renamed from: w */
    public String m27677w() {
        return this.f28856mj;
    }

    /* JADX INFO: renamed from: mj */
    public String m27669mj() {
        return this.f28859y;
    }

    /* JADX INFO: renamed from: vf */
    public void m27673vf(C7065cz c7065cz) {
        if (c7065cz == null) {
            return;
        }
        if (!TextUtils.isEmpty(c7065cz.m27665a())) {
            m27666a(c7065cz.m27665a());
        }
        if (!TextUtils.isEmpty(c7065cz.m27667dt())) {
            m27671t(c7065cz.m27667dt());
        }
        if (c7065cz.m27668i() != 0) {
            m27672vf(c7065cz.m27668i());
        }
    }
}
