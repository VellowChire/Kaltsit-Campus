package com.byazt.p271az;

import com.alipay.sdk.p048m.p069k.C3719b;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.m */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY})
public class C7093m {

    /* JADX INFO: renamed from: a */
    public int f29381a;

    /* JADX INFO: renamed from: dt */
    public String f29382dt;

    /* JADX INFO: renamed from: t */
    public String f29383t;

    /* JADX INFO: renamed from: vf */
    public int f29384vf;

    /* JADX INFO: renamed from: vf */
    public static C7093m m28565vf(String str) {
        try {
            return m28566vf(new JSONObject(str));
        } catch (JSONException e) {
            C8826qa.m41121a("LiveSdkConfig", "parse failed:".concat(String.valueOf(e)));
            return new C7093m();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7093m m28566vf(JSONObject jSONObject) {
        C7093m c7093m = new C7093m();
        c7093m.m28575vf(jSONObject.optInt("ad_live_status"));
        c7093m.m28568a(jSONObject.optInt("app_id"));
        c7093m.m28569a(jSONObject.optString(C3719b.f5160z0));
        c7093m.m28573t(jSONObject.optString("secure_key"));
        return c7093m;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_live_status", m28574vf());
            jSONObject.put("app_id", m28567a());
            jSONObject.put(C3719b.f5160z0, m28572t());
            jSONObject.put("secure_key", m28570dt());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public int m28574vf() {
        return this.f29384vf;
    }

    /* JADX INFO: renamed from: a */
    public int m28567a() {
        return this.f29381a;
    }

    /* JADX INFO: renamed from: t */
    public String m28572t() {
        return this.f29383t;
    }

    /* JADX INFO: renamed from: dt */
    public String m28570dt() {
        return this.f29382dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m28575vf(int i) {
        this.f29384vf = i;
    }

    /* JADX INFO: renamed from: a */
    public void m28568a(int i) {
        this.f29381a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m28569a(String str) {
        this.f29383t = str;
    }

    /* JADX INFO: renamed from: t */
    public void m28573t(String str) {
        this.f29382dt = str;
    }

    /* JADX INFO: renamed from: i */
    public boolean m28571i() {
        return this.f29384vf == 1;
    }
}
