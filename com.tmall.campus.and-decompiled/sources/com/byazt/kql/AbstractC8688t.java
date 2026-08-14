package com.byazt.kql;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.byazt.dif.C7517a;
import com.byazt.dif.C7518t;
import com.byazt.etf.C7709t;
import com.byazt.gpz.C8037a;
import com.byazt.gpz.C8041t;
import com.byazt.gsp.C8059t;
import com.byazt.mcc.C8904dt;
import com.byazt.mcc.C8905t;
import com.byazt.nqo.C9198a;
import com.byazt.nrl.C9210a;
import com.byazt.nrl.C9214t;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p445ir.C8398t;
import com.byazt.p445ir.C8400w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p539nd.C9123dt;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9404mg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p699ui.C10219vf;
import com.byazt.p763xd.C10666g;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11136po;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9862a;
import com.byazt.ski.C9945vf;
import com.byazt.zsh.C11190t;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.byazt.kql.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 576, 15})
public abstract class AbstractC8688t {

    /* JADX INFO: renamed from: a */
    public final C9123dt f38489a;

    /* JADX INFO: renamed from: vf */
    public Context f38490vf;

    /* JADX INFO: renamed from: a */
    public abstract int mo40252a();

    public AbstractC8688t(Context context) {
        this.f38490vf = context == null ? C9390c.getContext() : context.getApplicationContext();
        this.f38489a = new C9123dt(mo40252a());
    }

    /* JADX INFO: renamed from: vf */
    public void m40287vf(C7762a c7762a, C8904dt c8904dt, C8685dt c8685dt) {
        m40286vf(c7762a, c8685dt, null, c8904dt, null, null);
        C8905t.m41571vf(c8904dt.m41565vf(), true, c8904dt.m41564t(), 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m40283vf(final C7088k c7088k, final String str) {
        C8075y.m36204vf(new AbstractRunnableC10183mj("rewardFull preloadOnDestroy") { // from class: com.byazt.kql.t.1
            @Override // java.lang.Runnable
            public void run() {
                C7762a c7762aM49885vf = C10219vf.m49880vf().m49885vf(c7088k, str);
                if (c7762aM49885vf == null || TextUtils.isEmpty(c7762aM49885vf.mo28810dt())) {
                    return;
                }
                C7088k c7088kM54049vf = C11079i.m54043vf(AbstractC8688t.this.mo40252a()).m54049vf(c7762aM49885vf.mo28810dt(), false, 0L);
                if (C9390c.m44357a().m52216a(c7762aM49885vf.mo28810dt()) && c7088kM54049vf != null) {
                    if (c7088kM54049vf.m28234hz() + c7088kM54049vf.m28131au() < System.currentTimeMillis()) {
                        C11079i.m54043vf(AbstractC8688t.this.mo40252a()).m54053vf(c7762aM49885vf.mo28810dt());
                    }
                }
                if (c7088kM54049vf == null) {
                    AbstractC8688t.this.m40284vf(c7762aM49885vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m40284vf(C7762a c7762a) {
        if (this.f38489a != null) {
            this.f38489a.m42878vf(c7762a, m40274vf(true, System.currentTimeMillis(), c7762a, null, null));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40285vf(final C7762a c7762a, final C8685dt c8685dt) {
        String str;
        if (c7762a != null) {
            c7762a.mo28810dt();
        }
        final String string = UUID.randomUUID().toString();
        if (c7762a == null || !TextUtils.isEmpty(c7762a.mo28821ot())) {
            str = null;
        } else {
            String string2 = UUID.randomUUID().toString();
            m40278vf(string2, c7762a, mo40252a());
            str = string2;
        }
        m40288vf(str);
        if (!C10666g.m52113vf()) {
            m40289vf(str, null, false, new C11190t(1000, "广告请求开关已关闭,请联系穿山甲管理员"));
            c8685dt.m40255vf(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            return;
        }
        C9198a.m43286vf(c7762a, true, string);
        final String str2 = str;
        AbstractRunnableC10183mj abstractRunnableC10183mj = new AbstractRunnableC10183mj("loadRewardVideoAd") { // from class: com.byazt.kql.t.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC8688t.this.m40286vf(c7762a, c8685dt, null, null, str2, string);
                } catch (Throwable th) {
                    String str3 = " msg = " + th.getMessage();
                    AbstractC8688t.this.m40289vf(str2, null, false, new C11190t(4000, str3));
                    c8685dt.m40255vf(4000, str3);
                    C8826qa.m41128t("RewardFullLoadManager", "reward  component maybe not exist, pls check1", th);
                }
            }
        };
        if (!C9400jq.f41844vf) {
            C8826qa.m41125dt("RewardFullLoadManager", C9404mg.NOT_INIT_TIPS_MSG);
            m40289vf(str, null, false, new C11190t(10000, C9404mg.NOT_INIT_TIPS_MSG));
            c8685dt.m40255vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
        } else {
            C9404mg.execLoadAd(abstractRunnableC10183mj, mo40252a());
            C9945vf.m48007vf().m48015vf(mo40252a(), c7762a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40278vf(String str, final C7762a c7762a, final int i) {
        C9210a c9210a = (C9210a) C9742i.m46974vf(0);
        c9210a.m43440a(str, c7762a.m34116s());
        c9210a.m46972vf(str, new C7709t());
        if (C8400w.m38465vf().m38473vf(i)) {
            c9210a.m46972vf(str, new C8398t());
        }
        c9210a.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.kql.t.3
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                C7762a c7762a2;
                if (!(interfaceC9740a instanceof C8037a) || (c7762a2 = c7762a) == null) {
                    return;
                }
                C8037a c8037a = (C8037a) interfaceC9740a;
                c8037a.f34744vf = c7762a2;
                c8037a.f43823mj = i;
                c8037a.f43825y = c7762a2.mo28810dt();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m40286vf(final C7762a c7762a, final C8685dt c8685dt, C8059t c8059t, final C8904dt c8904dt, final String str, final String str2) {
        final C7101oi c7101oiM40274vf = m40274vf(false, c8685dt != null ? c8685dt.m40254vf() : System.currentTimeMillis(), c7762a, c8059t, c8904dt);
        c7101oiM40274vf.f29443tn = str2;
        if (this.f38489a != null) {
            m40279a(str);
            final AtomicReference atomicReference = new AtomicReference(str);
            this.f38489a.m42879vf(c7762a, c7101oiM40274vf, new InterfaceC9124i() { // from class: com.byazt.kql.t.4
                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36810vf(Object obj, boolean z, C7088k c7088k) {
                    C7762a c7762a2;
                    String strM46968a = (String) atomicReference.get();
                    if (TextUtils.isEmpty(strM46968a) && (c7762a2 = c7762a) != null && !TextUtils.isEmpty(c7762a2.mo28821ot()) && c7088k != null) {
                        strM46968a = AbstractC8688t.this.m40275vf().m46968a(c7088k.mo28151cp());
                        atomicReference.set(strM46968a);
                    }
                    AbstractC8688t.this.m40290vf(strM46968a, true);
                    c7101oiM40274vf.m28631vf(obj, z ? 3 : 2);
                    AbstractC8688t abstractC8688t = AbstractC8688t.this;
                    abstractC8688t.m40289vf(strM46968a, abstractC8688t.m40281vf(obj), true, null);
                    C8904dt c8904dt2 = c8904dt;
                    if (c8904dt2 != null && c8904dt2.m41563i()) {
                        c8904dt.m41561a(c7088k);
                    }
                    C8685dt c8685dt2 = c8685dt;
                    if (c8685dt2 != null) {
                        c8685dt2.m40256vf(obj);
                    }
                    if (c7088k == null || TextUtils.isEmpty(str2)) {
                        return;
                    }
                    c7088k.m28475vf(str2);
                    C9198a.m43283vf(c7088k, C11136po.m54471a(AbstractC8688t.this.mo40252a()));
                }

                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36809vf(Object obj) {
                    String str3 = (String) atomicReference.get();
                    if (C8400w.m38465vf().m38473vf(AbstractC8688t.this.mo40252a()) && !TextUtils.isEmpty(str3)) {
                        C8400w.m38465vf().m38468a(str3, System.currentTimeMillis());
                    }
                    C8685dt c8685dt2 = c8685dt;
                    if (c8685dt2 != null) {
                        c8685dt2.m40253a(obj);
                    }
                }

                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36808vf(int i, String str3) {
                    AbstractC8688t.this.m40290vf(str, false);
                    c7101oiM40274vf.m28631vf((Object) null, 1);
                    AbstractC8688t.this.m40289vf(str, null, false, new C11190t(i, str3));
                    C8685dt c8685dt2 = c8685dt;
                    if (c8685dt2 != null) {
                        c8685dt2.m40255vf(i, str3);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private C7101oi m40274vf(boolean z, long j, C7762a c7762a, C8059t c8059t, C8904dt c8904dt) {
        boolean z2;
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29432g = j;
        if (z) {
            c7101oi.f29444vf = 2;
        }
        c7101oi.f29439mj = 2;
        boolean z3 = false;
        if (c8059t == null || !c8059t.m36142t()) {
            z2 = false;
        } else {
            c7101oi.f29442t = c8059t.m36143vf();
            c7101oi.f29430dt = c8059t.m36141a();
            c7101oi.f29427c = true;
            z2 = true;
        }
        if (c8904dt != null && c8904dt.m41563i()) {
            c7101oi.f29429cz = c8904dt.m41564t();
            c7101oi.f29435jq = c8904dt.m41562dt();
            c7101oi.f29427c = true;
            z3 = true;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", z2);
        bundle.putBoolean("is_second_page_ad", z3);
        bundle.putBoolean("is_preload", z);
        bundle.putLong(C4556f.f11233a, c7101oi.f29432g);
        c7101oi.f29441qa = bundle;
        if (c7762a != null) {
            c7101oi.m28630vf(mo40252a(), c7762a.mo28810dt(), 1, c7762a);
        } else {
            c7101oi.m28630vf(mo40252a(), "", 1, c7762a);
        }
        return c7101oi;
    }

    /* JADX INFO: renamed from: vf */
    public void m40288vf(String str) {
        m40275vf().m43441vf(str, EnumC9862a.STARTED);
    }

    /* JADX INFO: renamed from: a */
    public void m40279a(String str) {
        m40275vf().m43441vf(str, EnumC9862a.REQED);
    }

    /* JADX INFO: renamed from: vf */
    public void m40290vf(String str, final boolean z) {
        m40275vf().m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.kql.t.5
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8037a) {
                    ((C8037a) interfaceC9740a).f34740a = z;
                }
            }
        });
        m40275vf().m43441vf(str, EnumC9862a.RECEIVED);
    }

    /* JADX INFO: renamed from: vf */
    public void m40289vf(final String str, final String str2, final boolean z, final C11190t c11190t) {
        m40275vf().m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.kql.t.6
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8037a) {
                    C8037a c8037a = (C8037a) interfaceC9740a;
                    c8037a.f34743t = z;
                    c8037a.f34741dt = c11190t;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    c8037a.f34742i.add(str2);
                }
            }
        });
        if (!TextUtils.isEmpty(str2)) {
            ((C9214t) C9742i.m46974vf(1)).m46970vf(str2, new AbstractC9741dt.vf() { // from class: com.byazt.kql.t.7
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34763vf = str;
                    }
                }
            });
        }
        m40275vf().m43441vf(str, EnumC9862a.LOADED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C9210a m40275vf() {
        return (C9210a) C9742i.m46974vf(0);
    }

    /* JADX INFO: renamed from: vf */
    public String m40281vf(Object obj) {
        if (obj instanceof C7518t) {
            return ((C7518t) obj).getLifecycleId();
        }
        if (obj instanceof C7517a) {
            return ((C7517a) obj).getLifecycleId();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m40282vf(C7088k c7088k) {
        C9123dt c9123dt = this.f38489a;
        if (c9123dt != null) {
            c9123dt.m42852a().mo46221vf(c7088k);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40277vf(int i, C7088k c7088k) {
        if (i == 7) {
            C8687mj.m40272vf().m40282vf(c7088k);
        } else {
            if (i != 8) {
                return;
            }
            C8684a.m40251vf().m40282vf(c7088k);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7088k m40280vf(String str, int i) {
        C9123dt c9123dt = this.f38489a;
        if (c9123dt != null) {
            return c9123dt.m42852a().mo46219vf(str, i);
        }
        return null;
    }
}
