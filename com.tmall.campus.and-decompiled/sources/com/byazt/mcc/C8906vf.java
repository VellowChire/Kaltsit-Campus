package com.byazt.mcc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.dif.C7517a;
import com.byazt.dif.C7518t;
import com.byazt.dvn.C7576vf;
import com.byazt.hsd.C8158vf;
import com.byazt.kql.C8684a;
import com.byazt.kql.C8685dt;
import com.byazt.kql.C8687mj;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10404vf;
import com.byazt.p817zn.C11136po;
import com.byazt.qrv.C9655a;
import com.byazt.qrv.C9656dt;
import com.byazt.qrv.C9658mj;
import com.byazt.qrv.C9659t;
import com.byazt.tby.C10099vf;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.mcc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 944, 16})
public class C8906vf {

    /* JADX INFO: renamed from: a */
    public Context f39453a;

    /* JADX INFO: renamed from: vf */
    public C7088k f39457vf;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f39456t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f39454dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f39455i = new AtomicBoolean(false);

    public C8906vf(C7088k c7088k, Context context) {
        this.f39457vf = c7088k;
        this.f39453a = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m41583vf(int i, C7762a c7762a) {
        if (this.f39457vf == null) {
            m41582vf();
            C8905t.m41571vf(null, false, i, 2);
            return;
        }
        if (this.f39453a == null) {
            m41582vf();
            C8905t.m41571vf(this.f39457vf, false, i, 3);
            return;
        }
        if (c7762a == null) {
            m41582vf();
            C8905t.m41571vf(this.f39457vf, false, i, 7);
            return;
        }
        if (this.f39455i.get()) {
            C8905t.m41571vf(this.f39457vf, false, i, 4);
            return;
        }
        this.f39455i.set(true);
        int iM54586z = C11136po.m54586z(this.f39457vf);
        if (iM54586z == 5) {
            m41584vf(i, c7762a, this.f39457vf);
            return;
        }
        if (iM54586z == 7) {
            m41580t(i, c7762a, this.f39457vf);
            return;
        }
        if (iM54586z == 8) {
            m41578dt(i, c7762a, this.f39457vf);
        } else {
            if (iM54586z == 9) {
                m41576a(i, c7762a, this.f39457vf);
                return;
            }
            m41582vf();
            C8905t.m41571vf(this.f39457vf, false, i, 5);
            this.f39455i.set(false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41584vf(final int i, C7762a c7762a, final C7088k c7088k) {
        try {
            final C8904dt c8904dtM41574a = m41574a(c7088k, i);
            m41575a();
            C7576vf.m32415dt().m36803vf(c7762a, c8904dtM41574a, new C9659t(null) { // from class: com.byazt.mcc.vf.1
                @Override // com.byazt.qrv.C9659t
                /* JADX INFO: renamed from: vf */
                public void mo39255vf(List<AbstractC9897fo> list) {
                    list.size();
                    C7088k c7088kM41560a = c8904dtM41574a.m41560a();
                    if (c7088kM41560a != null) {
                        C8906vf.this.m41585vf(c7088kM41560a, i);
                    } else {
                        C8906vf.this.m41582vf();
                        C8905t.m41569a(c7088k, false, i, 5);
                    }
                    C8906vf.this.f39455i.set(false);
                }

                @Override // com.byazt.qrv.C9659t
                /* JADX INFO: renamed from: vf */
                public void mo39254vf(int i2, String str) {
                    C8826qa.m41125dt("SecondPageImpl", "requestNewFeedAd onError code:" + i2 + " message:" + str);
                    C8906vf.this.f39455i.set(false);
                    C8906vf.this.m41582vf();
                    C8905t.m41569a(c7088k, false, i, 2);
                }
            });
        } catch (Throwable th) {
            this.f39455i.set(false);
            C8826qa.m41129t("SecondPageImpl", "requestNewFeedAd error", th.toString());
            m41582vf();
            C8905t.m41571vf(c7088k, false, i, 6);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41576a(final int i, C7762a c7762a, final C7088k c7088k) {
        try {
            final C8904dt c8904dtM41574a = m41574a(c7088k, i);
            m41575a();
            C10099vf.m49121dt().m36803vf(c7762a, c8904dtM41574a, new C9655a(null) { // from class: com.byazt.mcc.vf.2
                @Override // com.byazt.qrv.C9655a
                /* JADX INFO: renamed from: vf */
                public void mo39225vf(List<AbstractC9898g> list) {
                    list.size();
                    C7088k c7088kM41560a = c8904dtM41574a.m41560a();
                    if (c7088kM41560a != null) {
                        C8906vf.this.m41585vf(c7088kM41560a, i);
                    } else {
                        C8906vf.this.m41582vf();
                        C8905t.m41569a(c7088k, false, i, 5);
                    }
                    C8906vf.this.f39455i.set(false);
                }

                @Override // com.byazt.qrv.C9655a
                /* JADX INFO: renamed from: vf */
                public void mo39224vf(int i2, String str) {
                    C8826qa.m41125dt("SecondPageImpl", "requestNewDrawAd onError code:" + i2 + " message:" + str);
                    C8906vf.this.f39455i.set(false);
                    C8906vf.this.m41582vf();
                    C8905t.m41569a(c7088k, false, i, 2);
                }
            });
        } catch (Throwable th) {
            this.f39455i.set(false);
            C8826qa.m41129t("SecondPageImpl", "requestNewDrawAd error", th.toString());
            m41582vf();
            C8905t.m41571vf(c7088k, false, i, 6);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m41580t(final int i, C7762a c7762a, final C7088k c7088k) {
        try {
            C8687mj.m40272vf().m40287vf(c7762a, m41574a(c7088k, i), new C8685dt(new C9658mj(null) { // from class: com.byazt.mcc.vf.3
                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: a */
                public void mo36137a(AbstractC9903lg abstractC9903lg) {
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36138vf() {
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36140vf(final AbstractC9903lg abstractC9903lg) {
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.mcc.vf.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (abstractC9903lg instanceof C7518t) {
                                if (C8906vf.this.f39453a instanceof Activity) {
                                    C7518t c7518t = (C7518t) abstractC9903lg;
                                    c7518t.setSecondAdPage(true);
                                    c7518t.showRewardVideoAd((Activity) C8906vf.this.f39453a);
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    C8905t.m41569a(c7088k, true, i, 0);
                                } else {
                                    C8906vf.this.m41582vf();
                                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                    C8905t.m41569a(c7088k, false, i, 3);
                                }
                            } else {
                                C8906vf.this.m41582vf();
                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                C8905t.m41569a(c7088k, false, i, 1);
                            }
                            C8906vf.this.f39455i.set(false);
                        }
                    });
                }

                @Override // com.byazt.qrv.C9658mj
                /* JADX INFO: renamed from: vf */
                public void mo36139vf(int i2, String str) {
                    C8826qa.m41125dt("SecondPageImpl", "requestNewRewardAd onError code:" + i2 + " message:" + str);
                    C8906vf.this.f39455i.set(false);
                    C8906vf.this.m41582vf();
                    C8905t.m41569a(c7088k, false, i, 2);
                }
            }));
        } catch (Throwable th) {
            this.f39455i.set(false);
            C8826qa.m41129t("SecondPageImpl", "requestNewAd error", th.toString());
            m41582vf();
            C8905t.m41571vf(c7088k, false, i, 6);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m41578dt(final int i, C7762a c7762a, final C7088k c7088k) {
        try {
            C8684a.m40251vf().m40287vf(c7762a, m41574a(c7088k, i), new C8685dt(new C9656dt(null) { // from class: com.byazt.mcc.vf.4
                @Override // com.byazt.qrv.C9656dt
                /* JADX INFO: renamed from: a */
                public void mo39307a(AbstractC9909z abstractC9909z) {
                }

                @Override // com.byazt.qrv.C9656dt
                /* JADX INFO: renamed from: vf */
                public void mo39308vf() {
                }

                @Override // com.byazt.qrv.C9656dt
                /* JADX INFO: renamed from: vf */
                public void mo39310vf(final AbstractC9909z abstractC9909z) {
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.mcc.vf.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (abstractC9909z instanceof C7517a) {
                                if (C8906vf.this.f39453a instanceof Activity) {
                                    C7517a c7517a = (C7517a) abstractC9909z;
                                    c7517a.setSecondAdPage(true);
                                    c7517a.showFullScreenVideoAd((Activity) C8906vf.this.f39453a);
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    C8905t.m41569a(c7088k, true, i, 0);
                                } else {
                                    C8906vf.this.m41582vf();
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    C8905t.m41569a(c7088k, false, i, 3);
                                }
                            } else {
                                C8906vf.this.m41582vf();
                                AnonymousClass4 anonymousClass43 = AnonymousClass4.this;
                                C8905t.m41569a(c7088k, false, i, 1);
                            }
                            C8906vf.this.f39455i.set(false);
                        }
                    });
                }

                @Override // com.byazt.qrv.C9656dt
                /* JADX INFO: renamed from: vf */
                public void mo39309vf(int i2, String str) {
                    C8826qa.m41125dt("SecondPageImpl", "requestNewFullScreenAd onError code:" + i2 + " message:" + str);
                    C8906vf.this.f39455i.set(false);
                    C8906vf.this.m41582vf();
                    C8905t.m41569a(c7088k, false, i, 2);
                }
            }));
        } catch (Throwable th) {
            C8826qa.m41129t("SecondPageImpl", "requestNewAd error", th.toString());
            this.f39455i.set(false);
            m41582vf();
            C8905t.m41571vf(c7088k, false, i, 6);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41582vf() {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.mcc.vf.5
            @Override // java.lang.Runnable
            public void run() {
                C8820mg.m41054vf(C8906vf.this.f39453a, "加载失败了，将跳转至推荐页面", 1);
            }
        });
        C8158vf.m36939vf((View) null, this.f39457vf, this.f39453a);
    }

    /* JADX INFO: renamed from: a */
    public void m41575a() {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.mcc.vf.6
            @Override // java.lang.Runnable
            public void run() {
                C8820mg.m41054vf(C8906vf.this.f39453a, "正在努力加载中", 0);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m41585vf(C7088k c7088k, int i) {
        String strM54471a = C11136po.m54471a(C11136po.m54586z(c7088k));
        String strM28863y = C7115tn.m28863y(c7088k);
        if (TextUtils.isEmpty(strM28863y)) {
            strM28863y = c7088k.mo28513y();
        }
        C10404vf c10404vf = new C10404vf(c7088k, this.f39453a, strM54471a, C11136po.m54487dt(strM54471a), new HashMap(), null, c7088k.m28288ll());
        c10404vf.m50855vf(strM28863y);
        if (c10404vf.mo35721vf(new HashMap())) {
            C8567dt.m39500vf(c7088k, strM54471a, new HashMap(), (Double) null);
            C8905t.m41569a(c7088k, true, i, 0);
        } else {
            m41582vf();
            C8905t.m41569a(c7088k, false, i, 4);
        }
    }

    /* JADX INFO: renamed from: a */
    public C8904dt m41574a(C7088k c7088k, int i) {
        String strM54512ju = C11136po.m54512ju(c7088k);
        C8904dt c8904dt = new C8904dt();
        c8904dt.m41566vf(i);
        c8904dt.m41568vf(strM54512ju);
        c8904dt.m41567vf(c7088k);
        return c8904dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m41586vf(boolean z) {
        this.f39454dt.set(z);
    }

    /* JADX INFO: renamed from: t */
    public boolean m41581t() {
        return this.f39454dt.get();
    }

    /* JADX INFO: renamed from: a */
    public void m41577a(boolean z) {
        this.f39456t.set(z);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m41579dt() {
        return this.f39456t.get();
    }
}
