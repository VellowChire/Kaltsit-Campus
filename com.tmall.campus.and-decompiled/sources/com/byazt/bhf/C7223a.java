package com.byazt.bhf;

import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p417hp.C8147w;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8816jq;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bhf.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 63})
public class C7223a {

    /* JADX INFO: renamed from: dt */
    public int f30140dt;

    /* JADX INFO: renamed from: i */
    public C8147w.vf f30141i;

    /* JADX INFO: renamed from: w */
    public C7125y.dt f30144w;

    /* JADX INFO: renamed from: vf */
    public int f30143vf = 0;

    /* JADX INFO: renamed from: a */
    public long f30139a = 0;

    /* JADX INFO: renamed from: t */
    public int f30142t = -1;

    /* JADX INFO: renamed from: vf */
    public int m29589vf(C7762a c7762a, int i) {
        int iM41020t;
        double d;
        this.f30140dt = i;
        int iM52426y = C9390c.m44357a().m52426y(i);
        if (iM52426y > 0 && iM52426y <= 3) {
            C7125y.t tVarM29027vf = C7125y.m29027vf();
            int iM29082g = tVarM29027vf == null ? 0 : tVarM29027vf.m29082g();
            C7125y.dt dtVarM29095z = tVarM29027vf == null ? null : tVarM29027vf.m29095z();
            this.f30144w = dtVarM29095z;
            if (dtVarM29095z != null && iM29082g == 5) {
                if (dtVarM29095z.m29047a() > 0) {
                    try {
                        d = Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", c7762a.m34116s()));
                    } catch (Exception unused) {
                        d = 0.0d;
                    }
                    if (d > 0.0d && d < this.f30144w.m29047a()) {
                        this.f30143vf = 1;
                        return 1;
                    }
                }
                if (this.f30144w.m29051t() > 0 && ((iM41020t = C8816jq.m41020t(C9390c.getContext())) == 2 ? (this.f30144w.m29051t() & 1) != 0 : !(iM41020t == 3 ? (this.f30144w.m29051t() & 2) == 0 : iM41020t == 4 ? (this.f30144w.m29051t() & 16) == 0 : iM41020t == 5 ? (this.f30144w.m29051t() & 4) == 0 : iM41020t != 6 || (this.f30144w.m29051t() & 8) == 0))) {
                    this.f30143vf = 2;
                    return 1;
                }
                this.f30141i = C8147w.m36811vf(String.valueOf(i), this.f30144w);
                if (this.f30144w.m29048dt() > 0) {
                    this.f30143vf = 3;
                    int iM36813vf = this.f30141i.m36813vf(this.f30144w.m29048dt(), this.f30144w);
                    if (iM36813vf > 0) {
                        this.f30139a = System.currentTimeMillis() - (((long) iM36813vf) * 60000);
                        return 1;
                    }
                    if (iM36813vf == 0) {
                        return 1;
                    }
                }
                this.f30143vf = 4;
                m29587vf(this.f30141i.m36813vf(this.f30144w.m29049i(), this.f30144w));
                return 2;
            }
        }
        return iM52426y;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29590vf() {
        return this.f30143vf == 4;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29588a() {
        C7125y.dt dtVar;
        if (this.f30139a <= 0 || this.f30143vf != 3) {
            return false;
        }
        C8147w.vf vfVar = this.f30141i;
        m29587vf((vfVar == null || (dtVar = this.f30144w) == null) ? -1 : vfVar.m36813vf(dtVar.m29049i(), this.f30144w));
        this.f30142t = 2;
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m29587vf(int i) {
        if (i > 0) {
            this.f30139a = System.currentTimeMillis() - (((long) i) * 60000);
        } else if (i == 0) {
            this.f30139a = 0L;
        } else {
            this.f30139a = System.currentTimeMillis();
        }
    }
}
