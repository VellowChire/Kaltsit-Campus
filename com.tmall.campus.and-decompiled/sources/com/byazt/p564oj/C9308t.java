package com.byazt.p564oj;

import com.byazt.p399gv.C8075y;
import com.byazt.p443ip.C8391vf;
import com.byazt.p505ln.C8825pw;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oj.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 15})
public class C9308t extends AbstractC9309vf {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C8825pw m43983vf() {
        C8825pw c8825pw = new C8825pw(C9390c.getContext(), 1, C9420y.m44864qa().m44888dt());
        boolean zM41115vf = c8825pw.m41115vf(0);
        m43990vf(zM41115vf ? 1 : 0, System.currentTimeMillis(), 0L);
        try {
            c8825pw.m41101a(0);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43985vf(JSONObject jSONObject, int i) {
        if (System.currentTimeMillis() - C8391vf.m38418vf().m38419a() > m43988vf(i)) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("reg_sensor") { // from class: com.byazt.oj.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C9308t.this.m43983vf();
                }
            });
        }
    }
}
