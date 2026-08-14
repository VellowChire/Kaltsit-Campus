package com.byazt.p417hp;

import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.dvn.C7576vf;
import com.byazt.etf.C7709t;
import com.byazt.gpz.C8037a;
import com.byazt.gpz.C8041t;
import com.byazt.mcc.C8904dt;
import com.byazt.mcc.C8905t;
import com.byazt.nqo.C9198a;
import com.byazt.nrl.C9210a;
import com.byazt.nrl.C9214t;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p364fe.C7762a;
import com.byazt.p445ir.C8398t;
import com.byazt.p445ir.C8400w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p509ls.C8865vf;
import com.byazt.p539nd.C9123dt;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p565ok.C9311vf;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9404mg;
import com.byazt.p575oy.C9405mj;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p763xd.C10666g;
import com.byazt.p817zn.C11136po;
import com.byazt.qrv.C9661w;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9862a;
import com.byazt.ski.C9945vf;
import com.byazt.tby.C10099vf;
import com.byazt.zsh.C11190t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.byazt.hp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 16})
public abstract class AbstractC8146vf<T, V> {

    /* JADX INFO: renamed from: a */
    public static LruCache<String, Integer> f35429a = new LruCache<>(20);

    /* JADX INFO: renamed from: t */
    public static LruCache<String, Integer> f35430t = new LruCache<>(20);

    /* JADX INFO: renamed from: vf */
    public C9123dt f35431vf = new C9123dt(mo32419vf());

    /* JADX INFO: renamed from: a */
    public abstract String mo32416a(V v);

    /* JADX INFO: renamed from: vf */
    public abstract int mo32419vf();

    /* JADX INFO: renamed from: vf */
    public abstract List<String> mo32420vf(V v);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32421vf(T t, int i, String str);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32422vf(T t, V v);

    /* JADX INFO: renamed from: vf */
    public C7101oi m36798vf(boolean z, boolean z2, long j, int i, C7762a c7762a, C8904dt c8904dt) {
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29432g = j;
        if (z) {
            c7101oi.f29444vf = 2;
        }
        if (z2) {
            c7101oi.f29439mj = 2;
        }
        if (c8904dt != null && c8904dt.m41563i()) {
            c7101oi.f29429cz = c8904dt.m41564t();
            c7101oi.f29435jq = c8904dt.m41562dt();
            c7101oi.f29427c = true;
        }
        if (c7762a != null) {
            c7101oi.m28630vf(i, c7762a.mo28810dt(), c7762a.mo28818l(), c7762a);
        } else {
            c7101oi.m28630vf(i, "", 1, c7762a);
        }
        return c7101oi;
    }

    /* JADX INFO: renamed from: vf */
    public void m36801vf(int i, final C7762a c7762a, final T t) {
        String str;
        final String string = UUID.randomUUID().toString();
        if (c7762a == null || !TextUtils.isEmpty(c7762a.mo28821ot())) {
            str = null;
        } else {
            String string2 = UUID.randomUUID().toString();
            m36795vf(string2, c7762a, i);
            str = string2;
        }
        m36805vf(str);
        if (!C10666g.m52113vf()) {
            m36806vf(str, null, false, new C11190t(1000, "广告请求开关已关闭,请联系穿山甲管理员"));
            mo32421vf(t, 1000, "广告请求开关已关闭,请联系穿山甲管理员");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "loadNativeAd";
        if (i != 1) {
            if (i == 5) {
                str2 = "loadFeedAd";
            } else if (i == 9) {
                str2 = "loadDrawFeedAd";
            } else if (i == 6) {
                str2 = "loadStream";
            }
        }
        final String str3 = str2;
        C9198a.m43286vf(c7762a, true, string);
        final String str4 = str;
        AbstractRunnableC10183mj abstractRunnableC10183mj = new AbstractRunnableC10183mj(str3) { // from class: com.byazt.hp.vf.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC8146vf.this.m36804vf(c7762a, t, jCurrentTimeMillis, (C8904dt) null, str4, string);
                } catch (Throwable th) {
                    AbstractC8146vf.this.m36806vf(str4, null, false, new C11190t(4000, " msg = " + th.getMessage()));
                    AbstractC8146vf.this.mo32421vf(t, 4000, " msg = " + th.getMessage());
                    C8826qa.m41129t("BaseLoadManager", str3 + " Error msg = ", th.getMessage());
                }
            }
        };
        if (!C9400jq.f41844vf) {
            C8826qa.m41125dt("BaseLoadManager", C9404mg.NOT_INIT_TIPS_MSG);
            m36806vf(str, null, false, new C11190t(10000, C9404mg.NOT_INIT_TIPS_MSG));
            mo32421vf(t, 10000, C9404mg.NOT_INIT_TIPS_MSG);
        } else {
            C9404mg.execLoadAd(abstractRunnableC10183mj, i);
            C9945vf.m48007vf().m48016vf(i, c7762a.mo28810dt());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36803vf(C7762a c7762a, C8904dt c8904dt, T t) {
        m36804vf(c7762a, t, System.currentTimeMillis(), c8904dt, (String) null, (String) null);
        C8905t.m41571vf(c8904dt.m41565vf(), true, c8904dt.m41564t(), 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m36804vf(final C7762a c7762a, final T t, long j, final C8904dt c8904dt, final String str, final String str2) {
        m36797a(str);
        final C7101oi c7101oiM36798vf = m36798vf(false, false, j, mo32419vf(), c7762a, c8904dt);
        c7101oiM36798vf.f29443tn = str2;
        c7762a.mo28810dt();
        if (this.f35431vf != null) {
            final AtomicReference atomicReference = new AtomicReference(str);
            this.f35431vf.m42879vf(c7762a, c7101oiM36798vf, new InterfaceC9124i<V>() { // from class: com.byazt.hp.vf.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36810vf(V v, boolean z, C7088k c7088k) {
                    String strM46968a = (String) atomicReference.get();
                    if (TextUtils.isEmpty(strM46968a) && !TextUtils.isEmpty(c7762a.mo28821ot())) {
                        strM46968a = AbstractC8146vf.this.m36788dt().m46968a(AbstractC8146vf.this.mo32416a(v));
                        atomicReference.set(strM46968a);
                    }
                    AbstractC8146vf.this.m36807vf(strM46968a, true);
                    c7101oiM36798vf.m28631vf(v, z ? 3 : 2);
                    c7762a.mo28810dt();
                    AbstractC8146vf abstractC8146vf = AbstractC8146vf.this;
                    abstractC8146vf.m36806vf(strM46968a, abstractC8146vf.mo32420vf(v), true, null);
                    C8904dt c8904dt2 = c8904dt;
                    if (c8904dt2 != null && c8904dt2.m41563i()) {
                        c8904dt.m41561a(c7088k);
                    }
                    AbstractC8146vf.this.mo32422vf(t, v);
                    if (c7088k == null || TextUtils.isEmpty(str2)) {
                        return;
                    }
                    c7088k.m28475vf(str2);
                    C9198a.m43283vf(c7088k, C11136po.m54471a(AbstractC8146vf.this.mo32419vf()));
                }

                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36809vf(V v) {
                    c7762a.mo28810dt();
                    String strM46968a = (String) atomicReference.get();
                    if (TextUtils.isEmpty(strM46968a) && !TextUtils.isEmpty(c7762a.mo28821ot())) {
                        strM46968a = AbstractC8146vf.this.m36788dt().m46968a(AbstractC8146vf.this.mo32416a(v));
                        atomicReference.set(strM46968a);
                    }
                    if (!C8400w.m38465vf().m38473vf(AbstractC8146vf.this.mo32419vf()) || TextUtils.isEmpty(strM46968a)) {
                        return;
                    }
                    C8400w.m38465vf().m38468a(strM46968a, System.currentTimeMillis());
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36808vf(int i, String str3) {
                    AbstractC8146vf.this.m36807vf(str, false);
                    c7101oiM36798vf.m28631vf((Object) null, 1);
                    c7762a.mo28810dt();
                    AbstractC8146vf.this.m36806vf(str, null, false, new C11190t(i, str3));
                    AbstractC8146vf.this.mo32421vf(t, i, str3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36800vf(int i, final C7762a c7762a, final C9661w c9661w) {
        String str;
        String str2;
        final String string = UUID.randomUUID().toString();
        if (c7762a == null || !TextUtils.isEmpty(c7762a.mo28821ot())) {
            str = null;
        } else {
            String string2 = UUID.randomUUID().toString();
            m36795vf(string2, c7762a, i);
            str = string2;
        }
        m36805vf(str);
        if (!C10666g.m52113vf()) {
            m36806vf(str, null, false, new C11190t(1000, "广告请求开关已关闭,请联系穿山甲管理员"));
            c9661w.mo39118vf(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            return;
        }
        if (i == 1) {
            str2 = "loadBannerExpressAd";
        } else if (i == 5) {
            str2 = "loadNativeExpressAd";
        } else if (i != 9) {
            str2 = "loadExpressAd";
        } else {
            str2 = "loadExpressDrawFeedAd";
        }
        final String str3 = str2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C9198a.m43286vf(c7762a, true, string);
        final String str4 = str;
        AbstractRunnableC10183mj abstractRunnableC10183mj = new AbstractRunnableC10183mj(str3) { // from class: com.byazt.hp.vf.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C9404mg.checkExpressAdParamValid(c7762a, false)) {
                        AbstractC8146vf.this.m36793vf(c7762a, c9661w, jCurrentTimeMillis, str4, string);
                    } else {
                        AbstractC8146vf.this.m36806vf(str4, null, false, new C11190t(110, C9405mj.m44681vf(110)));
                        c9661w.mo39118vf(110, C9405mj.m44681vf(110));
                    }
                } catch (Throwable th) {
                    AbstractC8146vf.this.m36806vf(str4, null, false, new C11190t(4000, " msg = " + th.getMessage()));
                    c9661w.mo39118vf(4000, " msg = " + th.getMessage());
                    C8826qa.m41128t("BaseLoadManager", str3 + " error, pls check", th);
                }
            }
        };
        if (!C9400jq.f41844vf) {
            C8826qa.m41125dt("BaseLoadManager", C9404mg.NOT_INIT_TIPS_MSG);
            m36806vf(str, null, false, new C11190t(10000, C9404mg.NOT_INIT_TIPS_MSG));
            c9661w.mo39118vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
        } else {
            C9404mg.execLoadAd(abstractRunnableC10183mj, i);
            C9945vf.m48007vf().m48015vf(i, c7762a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36793vf(final C7762a c7762a, final C9661w c9661w, long j, final String str, final String str2) {
        final C7101oi c7101oiM36798vf = m36798vf(false, true, j, mo32419vf(), c7762a, (C8904dt) null);
        c7101oiM36798vf.f29443tn = str2;
        c7762a.mo28810dt();
        m36797a(str);
        C9123dt c9123dt = this.f35431vf;
        if (c9123dt != null) {
            c9123dt.m42879vf(c7762a, c7101oiM36798vf, new InterfaceC9124i<List<AbstractC9899h>>() { // from class: com.byazt.hp.vf.4
                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo36810vf(List<AbstractC9899h> list, boolean z, C7088k c7088k) {
                    C7762a c7762a2;
                    String strM46968a = str;
                    if (TextUtils.isEmpty(strM46968a) && (c7762a2 = c7762a) != null && !TextUtils.isEmpty(c7762a2.mo28821ot())) {
                        strM46968a = AbstractC8146vf.this.m36788dt().m46968a(AbstractC8146vf.this.m36796a(list));
                    }
                    AbstractC8146vf.this.m36807vf(strM46968a, true);
                    c7101oiM36798vf.m28631vf(list, z ? 3 : 2);
                    c7762a.mo28810dt();
                    AbstractC8146vf abstractC8146vf = AbstractC8146vf.this;
                    abstractC8146vf.m36806vf(strM46968a, abstractC8146vf.m36799vf(list), true, null);
                    C9661w c9661w2 = c9661w;
                    if (c9661w2 != null) {
                        c9661w2.mo39119vf(list);
                    }
                    if (c7088k == null || TextUtils.isEmpty(str2)) {
                        return;
                    }
                    c7088k.m28475vf(str2);
                    C9198a.m43283vf(c7088k, C11136po.m54471a(AbstractC8146vf.this.mo32419vf()));
                }

                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo36809vf(List<AbstractC9899h> list) {
                    c7762a.mo28810dt();
                }

                @Override // com.byazt.p539nd.InterfaceC9124i
                /* JADX INFO: renamed from: vf */
                public void mo36808vf(int i, String str3) {
                    AbstractC8146vf.this.m36807vf(str, false);
                    c7101oiM36798vf.m28631vf((Object) null, 1);
                    c7762a.mo28810dt();
                    AbstractC8146vf.this.m36806vf(str, null, false, new C11190t(i, str3));
                    C9661w c9661w2 = c9661w;
                    if (c9661w2 != null) {
                        c9661w2.mo39118vf(i, str3);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC8146vf m36790vf(int i) {
        if (i == 1) {
            return C8865vf.m41264dt();
        }
        if (i == 9) {
            return C10099vf.m49121dt();
        }
        if (i == 5) {
            return C7576vf.m32415dt();
        }
        if (i != 6) {
            return null;
        }
        return C9311vf.m43991dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m36802vf(C7088k c7088k) {
        C9123dt c9123dt = this.f35431vf;
        if (c9123dt != null) {
            c9123dt.m42852a().mo46221vf(c7088k);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36792vf(int i, C7088k c7088k) {
        AbstractC8146vf abstractC8146vfM36790vf = m36790vf(i);
        if (abstractC8146vfM36790vf != null) {
            abstractC8146vfM36790vf.m36802vf(c7088k);
        }
    }

    /* JADX INFO: renamed from: a */
    public static LruCache<String, Integer> m36787a() {
        return f35429a;
    }

    /* JADX INFO: renamed from: t */
    public static LruCache<String, Integer> m36789t() {
        return f35430t;
    }

    /* JADX INFO: renamed from: vf */
    private void m36795vf(String str, final C7762a c7762a, final int i) {
        C9210a c9210a = (C9210a) C9742i.m46974vf(0);
        c9210a.m43440a(str, c7762a.m34116s());
        c9210a.m46972vf(str, new C7709t());
        if (C8400w.m38465vf().m38473vf(i)) {
            c9210a.m46972vf(str, new C8398t());
        }
        c9210a.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.hp.vf.5
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8037a) {
                    C8037a c8037a = (C8037a) interfaceC9740a;
                    C7762a c7762a2 = c7762a;
                    c8037a.f34744vf = c7762a2;
                    c8037a.f43823mj = i;
                    if (c7762a2 != null) {
                        c8037a.f43825y = c7762a2.mo28810dt();
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m36805vf(String str) {
        m36788dt().m43441vf(str, EnumC9862a.STARTED);
    }

    /* JADX INFO: renamed from: a */
    public void m36797a(String str) {
        m36788dt().m43441vf(str, EnumC9862a.REQED);
    }

    /* JADX INFO: renamed from: vf */
    public void m36807vf(String str, final boolean z) {
        m36788dt().m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.hp.vf.6
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8037a) {
                    ((C8037a) interfaceC9740a).f34740a = z;
                }
            }
        });
        m36788dt().m43441vf(str, EnumC9862a.RECEIVED);
    }

    /* JADX INFO: renamed from: vf */
    public void m36806vf(final String str, final List<String> list, final boolean z, final C11190t c11190t) {
        m36788dt().m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.hp.vf.7
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8037a) {
                    C8037a c8037a = (C8037a) interfaceC9740a;
                    c8037a.f34743t = z;
                    c8037a.f34741dt = c11190t;
                    List list2 = list;
                    if (list2 != null) {
                        c8037a.f34742i.addAll(list2);
                    }
                }
            }
        });
        C9214t c9214t = (C9214t) C9742i.m46974vf(1);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                c9214t.m46970vf(it.next(), new AbstractC9741dt.vf() { // from class: com.byazt.hp.vf.8
                    @Override // com.byazt.rfk.AbstractC9741dt.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                        if (interfaceC9740a instanceof C8041t) {
                            ((C8041t) interfaceC9740a).f34763vf = str;
                        }
                    }
                });
            }
        }
        m36788dt().m43441vf(str, EnumC9862a.LOADED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public C9210a m36788dt() {
        return (C9210a) C9742i.m46974vf(0);
    }

    /* JADX INFO: renamed from: vf */
    public List<String> m36799vf(List<AbstractC9899h> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC9899h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getLifecycleId());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public String m36796a(List<AbstractC9899h> list) {
        Map<String, Object> mediaExtraInfo;
        if (list == null || list.isEmpty() || (mediaExtraInfo = list.get(0).getMediaExtraInfo()) == null || mediaExtraInfo.get("request_id") == null) {
            return null;
        }
        return (String) mediaExtraInfo.get("request_id");
    }
}
