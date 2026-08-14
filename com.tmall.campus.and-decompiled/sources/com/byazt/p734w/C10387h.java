package com.byazt.p734w;

import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.w.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, 417})
public class C10387h {

    /* JADX INFO: renamed from: a */
    public int f47159a;

    /* JADX INFO: renamed from: vf */
    public final JSONObject f47160vf;

    private C10387h(JSONObject jSONObject) {
        this.f47160vf = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m50682vf(int i) {
        this.f47159a = m50667a(i);
    }

    /* JADX INFO: renamed from: vf */
    public int m50681vf() {
        return this.f47159a;
    }

    /* JADX INFO: renamed from: qa */
    private int m50668qa() {
        return this.f47160vf.optInt("url_balance", 2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m50670a() {
        return m50668qa() > 0;
    }

    /* JADX INFO: renamed from: t */
    public boolean m50680t() {
        return m50668qa() == 1;
    }

    /* JADX INFO: renamed from: dt */
    public int m50671dt() {
        return this.f47160vf.optInt("buffer_count", 512);
    }

    /* JADX INFO: renamed from: i */
    public int m50675i() {
        return this.f47160vf.optInt("buffer_size", 8192);
    }

    /* JADX INFO: renamed from: w */
    public boolean m50683w() {
        return this.f47160vf.optInt("segment_mode", 1) == 0;
    }

    /* JADX INFO: renamed from: mj */
    public long m50679mj() {
        long jOptInt = ((long) this.f47160vf.optInt("segment_min_kb", 512)) * 1024;
        if (jOptInt < 65536) {
            return 65536L;
        }
        return jOptInt;
    }

    /* JADX INFO: renamed from: y */
    public long m50684y() {
        long jOptInt = ((long) this.f47160vf.optInt("segment_min_init_mb", 10)) * 1048576;
        if (jOptInt < 5242880) {
            return 5242880L;
        }
        return jOptInt;
    }

    /* JADX INFO: renamed from: g */
    public long m50673g() {
        long jOptInt = ((long) this.f47160vf.optInt("segment_max_kb", 0)) * 1048576;
        if (jOptInt < m50679mj()) {
            return -1L;
        }
        return jOptInt;
    }

    /* JADX INFO: renamed from: fo */
    public long m50672fo() {
        long jOptInt = this.f47160vf.optInt(Constants.SP_KEY_CONNECT_TIMEOUT, -1);
        if (jOptInt >= 2000) {
            return jOptInt;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: z */
    public long m50685z() {
        long jOptInt = this.f47160vf.optInt("read_timeout", -1);
        if (jOptInt >= 4000) {
            return jOptInt;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: l */
    public int m50677l() {
        return this.f47160vf.optInt("ip_strategy", 0);
    }

    /* JADX INFO: renamed from: a */
    private int m50667a(int i) {
        int iOptInt = this.f47160vf.optInt("thread_count", 4);
        if (iOptInt > 16) {
            iOptInt = 16;
        }
        if (iOptInt > 0) {
            return m50668qa() == 1 ? Math.min(iOptInt, i) : iOptInt;
        }
        if (m50668qa() > 0) {
            return i;
        }
        return 1;
    }

    /* JADX INFO: renamed from: ju */
    public float m50676ju() {
        return (float) this.f47160vf.optDouble("main_ratio", 0.0d);
    }

    /* JADX INFO: renamed from: h */
    public int m50674h() {
        return this.f47160vf.optInt("ratio_segment", 0);
    }

    /* JADX INFO: renamed from: lg */
    public float m50678lg() {
        return Math.min(Math.max(0.0f, (float) this.f47160vf.optDouble("poor_speed_ratio", 0.0d)), 1.0f);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static C10387h m50669vf(@NonNull JSONObject jSONObject) {
        return new C10387h(jSONObject);
    }
}
