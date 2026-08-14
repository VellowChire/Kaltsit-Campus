package com.byazt.p427hz;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 16})
public class C8195vf {

    /* JADX INFO: renamed from: a */
    public String f35785a;

    /* JADX INFO: renamed from: vf */
    public String f35790vf;

    /* JADX INFO: renamed from: y */
    public int f35792y;

    /* JADX INFO: renamed from: t */
    public long f35789t = -2147483648L;

    /* JADX INFO: renamed from: dt */
    public int f35786dt = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i */
    public long f35787i = -2147483648L;

    /* JADX INFO: renamed from: w */
    public double f35791w = -2.147483648E9d;

    /* JADX INFO: renamed from: mj */
    public double f35788mj = -2.147483648E9d;

    /* JADX INFO: renamed from: vf */
    public JSONObject m37225vf() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.f35785a)) {
                jSONObject.putOpt("audio_url", this.f35785a);
            }
            if (!TextUtils.isEmpty(this.f35790vf)) {
                jSONObject.putOpt("file_hash", this.f35790vf);
            }
            long j = this.f35789t;
            if (j > 0) {
                jSONObject.put("size", j);
            }
            int i = this.f35786dt;
            if (i >= 0) {
                jSONObject.put("reward_audio_cached_type", i);
            }
            long j2 = this.f35787i;
            if (j2 >= 0) {
                jSONObject.put("audio_preload_size", j2);
            }
            double d = this.f35791w;
            if (d > 0.0d) {
                jSONObject.put("audio_duration", d);
            }
            double d2 = this.f35788mj;
            if (d2 > 0.0d) {
                jSONObject.put("start", d2);
            }
            int i2 = this.f35792y;
            if (i2 > 0) {
                jSONObject.put("repeat_count", i2);
            }
            return jSONObject;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m37216a() {
        return this.f35790vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m37229vf(String str) {
        this.f35790vf = str;
    }

    /* JADX INFO: renamed from: t */
    public long m37224t() {
        return this.f35789t;
    }

    /* JADX INFO: renamed from: vf */
    public void m37228vf(long j) {
        this.f35789t = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m37227vf(int i) {
        this.f35786dt = i;
    }

    /* JADX INFO: renamed from: dt */
    public double m37221dt() {
        return this.f35788mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m37226vf(double d) {
        this.f35788mj = d;
    }

    /* JADX INFO: renamed from: a */
    public void m37219a(long j) {
        this.f35787i = j;
    }

    /* JADX INFO: renamed from: i */
    public String m37222i() {
        return this.f35785a;
    }

    /* JADX INFO: renamed from: a */
    public void m37220a(String str) {
        this.f35785a = str;
    }

    /* JADX INFO: renamed from: w */
    public double m37230w() {
        return this.f35791w;
    }

    /* JADX INFO: renamed from: a */
    public void m37217a(double d) {
        this.f35791w = d;
    }

    /* JADX INFO: renamed from: a */
    public void m37218a(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f35792y = i;
    }

    /* JADX INFO: renamed from: mj */
    public int m37223mj() {
        return this.f35792y;
    }
}
