package com.byazt.p490kt;

import com.byazt.ezd.C7726a;
import com.byazt.mgv.InterfaceC8936t;
import com.byazt.p271az.C7088k;
import com.byazt.p307co.InterfaceC7409vf;
import com.byazt.p399gv.C8076z;
import com.byazt.p575oy.C9390c;
import com.byazt.p593ps.C9519a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10254a;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10262y;
import com.byazt.p772xn.InterfaceC10778c;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11123h;
import com.byazt.p817zn.C11138qa;
import com.byazt.xft.C10710vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kt.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, 63})
public class C8694a implements InterfaceC7409vf {

    /* JADX INFO: renamed from: vf */
    public C10258mj f38526vf = new C10258mj();

    @Override // com.byazt.p307co.InterfaceC7409vf
    /* JADX INFO: renamed from: vf */
    public void mo31192vf(C10254a c10254a, InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        m40299a(c10254a, interfaceC8936t);
    }

    /* JADX INFO: renamed from: a */
    private void m40299a(final C10254a c10254a, final InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        if (c10254a == null || interfaceC8936t == null) {
            return;
        }
        this.f38526vf.m50189a(c10254a.m50152ju());
        this.f38526vf.mo50213vf(c10254a.mo50210a());
        if (C9390c.m44357a().m52426y(c10254a.m50158y()) == 4) {
            C10262y c10262y = new C10262y(c10254a.mo50210a(), c10254a.m50152ju());
            c10262y.m50246vf(false);
            c10262y.mo50212vf(c10254a.mo50211vf());
            c10262y.mo50197vf(c10254a.mo50195t());
            interfaceC8936t.mo29807a(c10262y);
            return;
        }
        C9519a c9519aM50148dt = c10254a.m50148dt();
        if (c9519aM50148dt == null) {
            this.f38526vf.m50188a(2);
            this.f38526vf.m50199vf("image request fail");
            this.f38526vf.m50200vf(false);
            interfaceC8936t.mo29810vf(this.f38526vf);
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", "加载图片素材 " + c10254a.mo50210a().mo28151cp());
        C11138qa.m54613vf(c9519aM50148dt, c10254a.m50151i(), c10254a.m50157w(), new C11138qa.vf() { // from class: com.byazt.kt.a.1
            @Override // com.byazt.p817zn.C11138qa.vf
            /* JADX INFO: renamed from: vf */
            public void mo40304vf(C7726a c7726a, InterfaceC10800qa interfaceC10800qa) {
                C10262y c10262y2 = new C10262y(c7726a, c10254a.mo50210a(), c10254a.m50152ju());
                c10262y2.m50246vf(false);
                c10262y2.mo50212vf(c10254a.mo50211vf());
                c10262y2.m50233i(c10254a.mo50195t());
                if (interfaceC10800qa != null) {
                    c10262y2.m50245vf(interfaceC10800qa.getHeaders());
                    c10262y2.m50226a(interfaceC10800qa.isLocal());
                    c10262y2.m50225a(C11123h.m54355vf(interfaceC10800qa.getHeaders()));
                    if (interfaceC10800qa.getHttpTime() != null) {
                        c10262y2.m50224a(interfaceC10800qa.getHttpTime().getFirstFrameTime());
                        c10262y2.m50240t(interfaceC10800qa.getHttpTime().getStartRequestTime());
                        c10262y2.m50228dt(interfaceC10800qa.getHttpTime().getEndRequestTime());
                    }
                }
                interfaceC8936t.mo29807a(c10262y2);
            }

            @Override // com.byazt.p817zn.C11138qa.vf
            /* JADX INFO: renamed from: vf */
            public void mo40303vf() {
                C8694a.this.f38526vf.m50188a(2);
                C8694a.this.f38526vf.m50199vf("load image fail");
                C8694a.this.f38526vf.m50200vf(false);
                interfaceC8936t.mo29810vf(C8694a.this.f38526vf);
            }
        }, C8076z.m36213i(), 4, new InterfaceC10778c() { // from class: com.byazt.kt.a.2
            @Override // com.byazt.p772xn.InterfaceC10778c
            public void onStep(int i, Object obj) {
                if (i == 3 && C8694a.this.m40302vf(c10254a)) {
                    C10262y c10262y2 = new C10262y(c10254a.mo50210a(), c10254a.m50152ju());
                    c10262y2.m50246vf(false);
                    c10262y2.mo50212vf(c10254a.mo50211vf());
                    c10262y2.mo50197vf(c10254a.mo50195t());
                    c10262y2.m50229dt(true);
                    c10262y2.m50226a(false);
                    interfaceC8936t.mo29808t(c10262y2);
                }
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m40302vf(C10254a c10254a) {
        C7088k c7088kMo50210a;
        if (c10254a == null || (c7088kMo50210a = c10254a.mo50210a()) == null) {
            return false;
        }
        int iM28272kd = c7088kMo50210a.m28272kd();
        return iM28272kd == 3 || iM28272kd == 4;
    }
}
