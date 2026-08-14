package com.byazt.p271az;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.az.gq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST})
public class C7079gq {

    /* JADX INFO: renamed from: a */
    public String f29089a;

    /* JADX INFO: renamed from: dt */
    public String f29090dt;

    /* JADX INFO: renamed from: i */
    public String f29091i;

    /* JADX INFO: renamed from: t */
    public String f29092t;

    /* JADX INFO: renamed from: vf */
    public String f29093vf;

    /* JADX INFO: renamed from: w */
    public String f29094w;

    public C7079gq(String str, String str2, String str3, String str4) {
        this.f29093vf = str3;
        this.f29089a = str2;
        this.f29090dt = str;
        this.f29092t = str4;
    }

    /* JADX INFO: renamed from: vf */
    public void m27989vf(String str, String str2, String str3, String str4) {
        this.f29093vf = str3;
        this.f29089a = str2;
        this.f29090dt = str;
        this.f29092t = str4;
    }

    /* JADX INFO: renamed from: vf */
    public String m27987vf() {
        return this.f29089a;
    }

    /* JADX INFO: renamed from: a */
    public String m27984a() {
        return this.f29093vf;
    }

    public String toString() {
        JSONObject jSONObjectM27986t = m27986t();
        return jSONObjectM27986t.length() > 0 ? jSONObjectM27986t.toString() : "";
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m27986t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Common.tkStr, this.f29093vf).put("vd", this.f29090dt).put("cr", this.f29092t).put(NotificationCompat.CATEGORY_ERROR, this.f29089a);
            if (!TextUtils.isEmpty(this.f29092t) && this.f29092t.equals("2")) {
                if (!TextUtils.isEmpty(this.f29091i)) {
                    jSONObject.put("i6", this.f29091i);
                }
                if (!TextUtils.isEmpty(this.f29094w)) {
                    jSONObject.put("prov", this.f29094w);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m27988vf(String str) {
        this.f29091i = str;
    }

    /* JADX INFO: renamed from: a */
    public void m27985a(String str) {
        this.f29094w = str;
    }
}
