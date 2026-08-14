package com.byazt.p564oj;

import android.os.Message;
import com.byazt.p443ip.C8391vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8825pw;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 63})
public class C9307a extends AbstractC9309vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public C8825pw f41260a;

    /* JADX INFO: renamed from: vf */
    public final HandlerC8813gn f41261vf = new HandlerC8813gn(C8811fo.m41000vf().getLooper(), this);

    /* JADX INFO: renamed from: vf */
    public void m43982vf(JSONObject jSONObject, int i) {
        int iM43988vf = m43988vf(i);
        if (m43986a(i)) {
            m43981vf(jSONObject, C8391vf.m38418vf().m38419a(), iM43988vf);
        } else if (m43987t(i)) {
            m43981vf(jSONObject, C8391vf.m38418vf().m38423t(), iM43988vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m43981vf(JSONObject jSONObject, long j, long j2) {
        if (System.currentTimeMillis() - j > j2) {
            this.f41260a = m43980vf();
            this.f41261vf.removeCallbacksAndMessages(null);
            this.f41261vf.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C8825pw m43980vf() {
        C8825pw c8825pw = new C8825pw(C9390c.getContext(), 1, C9420y.m44864qa().m44888dt());
        boolean zM41115vf = c8825pw.m41115vf(0);
        C8826qa.m41121a("csj_sen", "reg res:".concat(String.valueOf(zM41115vf)));
        if (zM41115vf) {
            return c8825pw;
        }
        m43990vf(0, System.currentTimeMillis(), 0L);
        c8825pw.m41101a(0);
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            C8825pw c8825pw = this.f41260a;
            if (c8825pw != null) {
                c8825pw.m41101a(0);
            }
            m43990vf(3, 0L, System.currentTimeMillis());
            return;
        }
        C8825pw c8825pw2 = this.f41260a;
        if (c8825pw2 == null) {
            return;
        }
        c8825pw2.m41110vf(new C8825pw.t() { // from class: com.byazt.oj.a.1
            @Override // com.byazt.p505ln.C8825pw.t
            /* JADX INFO: renamed from: vf */
            public void mo41118vf() {
                C9307a.this.m43990vf(1, System.currentTimeMillis(), 0L);
                if (C9307a.this.f41261vf != null) {
                    C9307a.this.f41261vf.removeCallbacksAndMessages(null);
                }
                if (C9307a.this.f41260a != null) {
                    C9307a.this.f41260a.m41101a(0);
                }
            }
        });
        this.f41261vf.sendEmptyMessageDelayed(2, m43989vf(C9390c.m44357a().m52378st()));
    }
}
