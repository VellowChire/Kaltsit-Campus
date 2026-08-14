package com.byazt.p490kt;

import com.byazt.mgv.C8935i;
import com.byazt.mgv.InterfaceC8933a;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10257i;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p794yq.C10944h;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.p826zx.C11216i;
import com.byazt.xft.C10710vf;
import com.byazt.zmq.C11105vf;
import com.byazt.zmq.InterfaceC11106w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kt.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, 16})
public class C8697vf {

    /* JADX INFO: renamed from: a */
    public String f38543a;

    /* JADX INFO: renamed from: i */
    public boolean f38545i;

    /* JADX INFO: renamed from: mj */
    public C11216i f38546mj;

    /* JADX INFO: renamed from: t */
    public C7762a f38547t;

    /* JADX INFO: renamed from: vf */
    public AbstractC11218vf f38548vf;

    /* JADX INFO: renamed from: dt */
    public C10258mj f38544dt = new C10258mj();

    /* JADX INFO: renamed from: w */
    public C11105vf f38549w = new C11105vf(4);

    public C8697vf(AbstractC11218vf abstractC11218vf) {
        this.f38548vf = abstractC11218vf;
        abstractC11218vf.mo55053a();
        this.f38545i = C9390c.m44357a().m52404vc();
    }

    /* JADX INFO: renamed from: vf */
    public void m40318vf(C10257i c10257i, InterfaceC8933a<C10261w, C10258mj> interfaceC8933a) {
        if (c10257i == null || interfaceC8933a == null) {
            return;
        }
        this.f38544dt.m50189a(true);
        this.f38547t = c10257i.m50184dt();
        this.f38543a = c10257i.m50187w();
        this.f38546mj = c10257i.m50186mj();
        if (C8935i.m41767vf(this.f38547t, c10257i.m50185i())) {
            this.f38544dt.m50188a(1);
            this.f38544dt.m50199vf("no cache");
            interfaceC8933a.mo29806vf(this.f38544dt);
            return;
        }
        m40317vf(this.f38543a, interfaceC8933a);
    }

    /* JADX INFO: renamed from: vf */
    private void m40317vf(final String str, final InterfaceC8933a<C10261w, C10258mj> interfaceC8933a) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f38548vf.mo55057vf(this.f38544dt, str, new AbstractC11218vf.vf() { // from class: com.byazt.kt.vf.1
            @Override // com.byazt.p826zx.AbstractC11218vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo40320vf(final C10261w c10261w) {
                C10710vf.m52546vf("lqmt", "缓存读取总耗时： " + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (interfaceC8933a == null) {
                    return;
                }
                if (c10261w == null || c10261w.mo50210a() == null) {
                    if (c10261w == null) {
                        C8697vf.this.f38544dt.m50188a(1);
                        C8697vf.this.f38544dt.m50199vf("no ad model cache");
                        interfaceC8933a.mo29806vf(C8697vf.this.f38544dt);
                        return;
                    } else if (c10261w.mo50210a() == null) {
                        C8697vf.this.f38544dt.m50188a(1);
                        C8697vf.this.f38544dt.m50199vf("no splash material");
                        interfaceC8933a.mo29806vf(C8697vf.this.f38544dt);
                        return;
                    }
                }
                C7088k c7088kMo50210a = c10261w.mo50210a();
                C8697vf.this.f38549w.m54168vf(jCurrentTimeMillis);
                C8697vf.this.f38549w.m54166a(System.currentTimeMillis());
                ArrayList arrayList = new ArrayList();
                arrayList.add(c7088kMo50210a);
                C8697vf.this.f38549w.m54169vf(arrayList, new InterfaceC11106w() { // from class: com.byazt.kt.vf.1.1
                    @Override // com.byazt.zmq.InterfaceC11106w
                    /* JADX INFO: renamed from: vf */
                    public void mo40323vf(List<C7088k> list) {
                        if (C8697vf.this.f38545i) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C8697vf.this.m40316vf(c10261w, (InterfaceC8933a<C10261w, C10258mj>) interfaceC8933a);
                        } else {
                            interfaceC8933a.mo29804a(c10261w);
                        }
                    }

                    @Override // com.byazt.zmq.InterfaceC11106w
                    /* JADX INFO: renamed from: a */
                    public void mo40321a(List<C7088k> list) {
                        if (list == null || list.isEmpty()) {
                            C8697vf.this.f38544dt.m50188a(22);
                            C8697vf.this.f38544dt.m50199vf("check server cache unavailable");
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            interfaceC8933a.mo29806vf(C8697vf.this.f38544dt);
                            return;
                        }
                        interfaceC8933a.mo29804a(c10261w);
                    }

                    @Override // com.byazt.zmq.InterfaceC11106w
                    /* JADX INFO: renamed from: t */
                    public void mo40322t(List<C7088k> list) {
                        Iterator<C7088k> it = list.iterator();
                        while (it.hasNext()) {
                            C8697vf.this.f38548vf.mo55058vf(str, it.next());
                        }
                    }
                });
            }

            @Override // com.byazt.p826zx.AbstractC11218vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo40319vf() {
                C10710vf.m52546vf("lqmt", "缓存读取失败");
                InterfaceC8933a interfaceC8933a2 = interfaceC8933a;
                if (interfaceC8933a2 == null) {
                    return;
                }
                interfaceC8933a2.mo29806vf(C8697vf.this.f38544dt);
            }
        }, this.f38546mj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40316vf(final C10261w c10261w, final InterfaceC8933a<C10261w, C10258mj> interfaceC8933a) {
        if (interfaceC8933a == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C7088k c7088kMo50210a = c10261w.mo50210a();
        C9390c.m44358vf().mo44461vf(c7088kMo50210a.mo28171dt(), c7088kMo50210a.mo28488w_(), new InterfaceC9408p.vf() { // from class: com.byazt.kt.vf.2
            @Override // com.byazt.p575oy.InterfaceC9408p.vf
            /* JADX INFO: renamed from: vf */
            public void mo40324vf(boolean z, long j, long j2) {
                C10944h.m53431vf(C8697vf.this.f38547t, j, j2, System.currentTimeMillis() - jCurrentTimeMillis, 4, 1, z ? 1 : 0);
                if (!z) {
                    C8697vf.this.f38544dt.m50188a(22);
                    C8697vf.this.f38544dt.m50199vf("check server cache unavailable");
                    C8697vf.this.f38544dt.mo50197vf(j);
                    interfaceC8933a.mo29806vf(C8697vf.this.f38544dt);
                    return;
                }
                interfaceC8933a.mo29804a(c10261w);
            }
        });
    }
}
