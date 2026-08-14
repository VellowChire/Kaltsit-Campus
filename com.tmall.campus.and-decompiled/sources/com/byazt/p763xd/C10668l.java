package com.byazt.p763xd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10668l {

    /* JADX INFO: renamed from: a */
    public int f48625a;

    /* JADX INFO: renamed from: dt */
    public int f48626dt;

    /* JADX INFO: renamed from: g */
    public int f48627g;

    /* JADX INFO: renamed from: i */
    public int f48628i;

    /* JADX INFO: renamed from: mj */
    public int f48629mj;

    /* JADX INFO: renamed from: t */
    public int f48630t;

    /* JADX INFO: renamed from: vf */
    public int f48631vf;

    /* JADX INFO: renamed from: w */
    public int f48632w;

    /* JADX INFO: renamed from: y */
    public int f48633y;

    /* JADX INFO: renamed from: vf */
    private boolean m52120vf(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: renamed from: vf */
    public static C10668l m52119vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C10668l c10668l = new C10668l();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c10668l.f48631vf = jSONObject.optInt("banner");
            c10668l.f48625a = jSONObject.optInt(MediationConstant.RIT_TYPE_SPLASH);
            c10668l.f48630t = jSONObject.optInt("rewarded");
            c10668l.f48626dt = jSONObject.optInt("feed");
            c10668l.f48628i = jSONObject.optInt(MediationConstant.RIT_TYPE_DRAW);
            c10668l.f48632w = jSONObject.optInt("full_screen");
            c10668l.f48629mj = jSONObject.optInt("slide_move_max_num", 5);
            c10668l.f48633y = jSONObject.optInt("motion_max_num", 300);
            c10668l.f48627g = jSONObject.optInt("sensor_interval", 3);
        } catch (Throwable unused) {
        }
        return c10668l;
    }

    /* JADX INFO: renamed from: dt */
    private int m52118dt(int i) {
        switch (i) {
            case 1:
                return this.f48631vf;
            case 2:
            case 6:
            default:
                return 0;
            case 3:
            case 4:
                return this.f48625a;
            case 5:
                return this.f48626dt;
            case 7:
                return this.f48630t;
            case 8:
            case 10:
                return this.f48632w;
            case 9:
                return this.f48628i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52126vf(int i) {
        return m52120vf(m52118dt(i), 2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m52122a(int i) {
        return m52120vf(m52118dt(i), 1);
    }

    /* JADX INFO: renamed from: t */
    public boolean m52124t(int i) {
        return m52120vf(m52118dt(i), 4);
    }

    /* JADX INFO: renamed from: vf */
    public int m52125vf() {
        return this.f48629mj;
    }

    /* JADX INFO: renamed from: a */
    public int m52121a() {
        return this.f48633y;
    }

    /* JADX INFO: renamed from: t */
    public int m52123t() {
        int i = this.f48627g;
        if (i < 0 || i > 3) {
            return 3;
        }
        return i;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("banner", this.f48631vf);
            jSONObject.put(MediationConstant.RIT_TYPE_SPLASH, this.f48625a);
            jSONObject.put("rewarded", this.f48630t);
            jSONObject.put("feed", this.f48626dt);
            jSONObject.put(MediationConstant.RIT_TYPE_DRAW, this.f48628i);
            jSONObject.put("full_screen", this.f48632w);
            jSONObject.put("slide_move_max_num", this.f48629mj);
            jSONObject.put("motion_max_num", this.f48633y);
            jSONObject.put("sensor_interval", this.f48627g);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return super.toString();
        }
    }
}
