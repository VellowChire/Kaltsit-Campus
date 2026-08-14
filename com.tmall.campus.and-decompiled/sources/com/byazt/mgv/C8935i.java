package com.byazt.mgv;

import android.text.TextUtils;
import com.byazt.bhf.C7223a;
import com.byazt.p271az.C7101oi;
import com.byazt.p364fe.C7762a;
import com.byazt.p490kt.C8696t;
import com.byazt.p490kt.C8697vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10257i;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.xft.C10710vf;

/* JADX INFO: renamed from: com.byazt.mgv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 250, 73})
public class C8935i {

    /* JADX INFO: renamed from: a */
    public volatile boolean f39621a;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f39622dt;

    /* JADX INFO: renamed from: fo */
    public C7223a f39623fo;

    /* JADX INFO: renamed from: g */
    public AbstractC11218vf f39624g;

    /* JADX INFO: renamed from: i */
    public C10257i f39625i;

    /* JADX INFO: renamed from: mj */
    public C10258mj f39626mj;

    /* JADX INFO: renamed from: t */
    public volatile boolean f39627t;

    /* JADX INFO: renamed from: vf */
    public volatile boolean f39628vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8933a<C10261w, C10258mj> f39629w;

    /* JADX INFO: renamed from: y */
    public C10261w f39630y;

    public C8935i(C10257i c10257i, InterfaceC8933a<C10261w, C10258mj> interfaceC8933a, AbstractC11218vf abstractC11218vf, C7223a c7223a) {
        if (c10257i == null || interfaceC8933a == null) {
            return;
        }
        this.f39625i = c10257i;
        this.f39629w = interfaceC8933a;
        this.f39624g = abstractC11218vf;
        this.f39623fo = c7223a;
    }

    /* JADX INFO: renamed from: vf */
    public void m41770vf(final int i) {
        if (this.f39625i == null || this.f39629w == null) {
            return;
        }
        C10710vf.m52546vf("Splash_FullLink", "loadAd Type ".concat(String.valueOf(i)));
        if (i == 0) {
            new C8696t().m40309vf(this.f39625i, this.f39629w);
            return;
        }
        if (i == 1) {
            new C8697vf(this.f39624g).m40318vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.1
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    C8935i.this.f39629w.mo29804a(c10261w);
                    if (!AbstractC11218vf.m55074vf(i) || C8935i.this.f39624g == null || C8935i.this.f39625i == null) {
                        return;
                    }
                    C8935i.this.f39624g.m55075a(C8935i.this.f39625i.m50184dt(), C8935i.this.f39625i.m50185i());
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    if (c10258mj != null && C8935i.this.f39625i != null) {
                        C8935i.this.f39625i.mo50212vf(c10258mj.m50190dt());
                        C8935i.this.f39625i.mo50197vf(c10258mj.mo50195t());
                    }
                    if (C8935i.this.f39623fo == null || !C8935i.this.f39623fo.m29588a()) {
                        new C8696t().m40309vf(C8935i.this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.1.1
                            @Override // com.byazt.mgv.InterfaceC8933a
                            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                            public void mo29804a(C10261w c10261w) {
                                if (C8935i.this.f39622dt) {
                                    if (C8935i.this.f39624g == null || C8935i.this.f39625i == null) {
                                        return;
                                    }
                                    C8935i.this.f39624g.m55078vf(c10261w, C8935i.this.f39625i.m50184dt(), true, 1);
                                    return;
                                }
                                C8935i.this.f39629w.mo29804a(c10261w);
                            }

                            @Override // com.byazt.mgv.InterfaceC8933a
                            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo29806vf(C10258mj c10258mj2) {
                                C8935i.this.f39629w.mo29806vf(c10258mj2);
                                if (!AbstractC11218vf.m55074vf(i) || C8935i.this.f39624g == null || C8935i.this.f39625i == null) {
                                    return;
                                }
                                C8935i.this.f39624g.m55075a(C8935i.this.f39625i.m50184dt(), C8935i.this.f39625i.m50185i());
                            }
                        });
                    } else {
                        C8935i.this.f39629w.mo29806vf(c10258mj);
                    }
                }
            });
            return;
        }
        if (i == 2) {
            new C8696t().m40309vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.2
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    C8935i.this.f39630y = c10261w;
                    if (C8935i.this.f39626mj != null && c10261w != null) {
                        c10261w.mo50212vf(C8935i.this.f39626mj.m50190dt());
                        c10261w.mo50197vf(C8935i.this.f39626mj.mo50195t());
                    }
                    C10710vf.m52546vf("Splash_FullLink", "实时物料加载成功 isCache " + c10261w.m50219i());
                    C8935i.this.f39629w.mo29804a(c10261w);
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    C10710vf.m52546vf("Splash_FullLink", "实时物料加载失败 ");
                    C8935i.this.f39629w.mo29806vf(c10258mj);
                }
            });
            new C8697vf(this.f39624g).m40318vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.3
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    C10710vf.m52546vf("Splash_FullLink", "缓存物料加载成功 isCache " + c10261w.m50219i());
                    C8935i.this.f39629w.mo29804a(c10261w);
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    C8935i.this.f39626mj = c10258mj;
                    C10710vf.m52546vf("Splash_FullLink", "缓存物料加载失败  ");
                    if (C8935i.this.f39630y != null && c10258mj != null) {
                        C8935i.this.f39630y.mo50212vf(c10258mj.m50190dt());
                        C8935i.this.f39630y.mo50197vf(c10258mj.mo50195t());
                    }
                    C8935i.this.f39629w.mo29806vf(c10258mj);
                }
            });
        } else if (i == 3) {
            new C8696t().m40309vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.4
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    C8935i.this.f39630y = c10261w;
                    if (C8935i.this.f39627t || C8935i.this.f39622dt) {
                        if (C8935i.this.f39624g == null || C8935i.this.f39625i == null) {
                            return;
                        }
                        C8935i.this.f39624g.m55078vf(c10261w, C8935i.this.f39625i.m50184dt(), true, 3);
                        return;
                    }
                    if (C8935i.this.f39626mj != null && c10261w != null) {
                        c10261w.mo50212vf(C8935i.this.f39626mj.m50190dt());
                        c10261w.mo50197vf(C8935i.this.f39626mj.mo50195t());
                    }
                    C8935i.this.f39627t = true;
                    C8935i.this.f39629w.mo29804a(c10261w);
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    C8935i.this.f39628vf = true;
                    if (C8935i.this.f39621a) {
                        C8935i.this.f39629w.mo29806vf(c10258mj);
                    }
                    if (!AbstractC11218vf.m55074vf(i) || C8935i.this.f39624g == null || C8935i.this.f39625i == null) {
                        return;
                    }
                    C8935i.this.f39624g.m55075a(C8935i.this.f39625i.m50184dt(), C8935i.this.f39625i.m50185i());
                }
            });
            new C8697vf(this.f39624g).m40318vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.5
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    if (C8935i.this.f39627t) {
                        return;
                    }
                    C8935i.this.f39627t = true;
                    C8935i.this.f39629w.mo29804a(c10261w);
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    C8935i.this.f39626mj = c10258mj;
                    if (C8935i.this.f39630y != null && c10258mj != null) {
                        C8935i.this.f39630y.mo50212vf(c10258mj.m50190dt());
                        C8935i.this.f39630y.mo50197vf(c10258mj.mo50195t());
                    }
                    C8935i.this.f39621a = true;
                    if (C8935i.this.f39628vf) {
                        C8935i.this.f39629w.mo29806vf(c10258mj);
                    }
                }
            });
        } else {
            if (i != 4) {
                return;
            }
            new C8697vf(this.f39624g).m40318vf(this.f39625i, new InterfaceC8933a<C10261w, C10258mj>() { // from class: com.byazt.mgv.i.6
                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29804a(C10261w c10261w) {
                    C8935i.this.f39629w.mo29804a(c10261w);
                }

                @Override // com.byazt.mgv.InterfaceC8933a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29806vf(C10258mj c10258mj) {
                    C8935i.this.f39629w.mo29806vf(c10258mj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41769vf() {
        this.f39622dt = true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41767vf(C7762a c7762a, C7101oi c7101oi) {
        return (c7762a == null || c7101oi == null || TextUtils.isEmpty(c7762a.mo28821ot()) || c7101oi.f29434i > 0) ? false : true;
    }
}
