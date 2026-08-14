package com.byazt.p587pl;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11133n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 120})
public final class C9491mj {

    /* JADX INFO: renamed from: vf */
    public static volatile C9491mj f42458vf;

    /* JADX INFO: renamed from: a */
    public InterfaceSharedPreferencesC9951i f42459a = C11133n.m54445vf("ugeno_template_file");

    private C9491mj() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9491mj m45394vf() {
        if (f42458vf == null) {
            synchronized (C9491mj.class) {
                try {
                    if (f42458vf == null) {
                        f42458vf = new C9491mj();
                    }
                } finally {
                }
            }
        }
        return f42458vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m45397vf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.f42459a.put("ugeno_".concat(String.valueOf(str)), str3);
        this.f42459a.put("ugeno__md5_".concat(String.valueOf(str)), str2);
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m45396vf(String str, String str2) {
        String str3 = this.f42459a.get("ugeno_".concat(String.valueOf(str)), "");
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String str4 = this.f42459a.get("ugeno__md5_".concat(String.valueOf(str)), "");
        if (!TextUtils.isEmpty(str4) && TextUtils.equals(str4, str2)) {
            try {
                return new JSONObject(str3);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45395a(String str, String str2) {
        return m45396vf(str, str2) != null;
    }
}
