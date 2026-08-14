package com.byazt.p564oj;

import com.byazt.p443ip.C8391vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 16})
public abstract class AbstractC9309vf {
    /* JADX INFO: renamed from: a */
    public boolean m43986a(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m43987t(int i) {
        return i == 2 || i == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m43988vf(int i) {
        int iOptInt;
        JSONObject jSONObjectM52378st = C9390c.m44357a().m52378st();
        if (jSONObjectM52378st == null) {
            iOptInt = -1;
        } else if (m43986a(i)) {
            iOptInt = jSONObjectM52378st.optInt("explicit_interval", 0);
        } else if (m43987t(i)) {
            iOptInt = jSONObjectM52378st.optInt("ambiguous_interval", 0);
        }
        if (iOptInt > 86400000) {
            return 86400000;
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: vf */
    public void m43990vf(int i, long j, long j2) {
        C8391vf c8391vfM38418vf = C8391vf.m38418vf();
        c8391vfM38418vf.m38424vf(i);
        c8391vfM38418vf.m38425vf(j, j2);
    }

    /* JADX INFO: renamed from: vf */
    public int m43989vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("delay", 200);
        }
        return 200;
    }
}
