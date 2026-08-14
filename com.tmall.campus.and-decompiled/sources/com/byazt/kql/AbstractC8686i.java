package com.byazt.kql;

import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.byazt.bvr.C7288dt;
import com.byazt.hel.C8120w;
import com.byazt.hey.AbstractC8121vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7117vc;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7125y;
import com.byazt.p271az.C7127yq;
import com.byazt.p309cr.C7415t;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8070l;
import com.byazt.p417hp.AbstractC8142a;
import com.byazt.p417hp.C8144i;
import com.byazt.p427hz.C8196w;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p539nd.C9122a;
import com.byazt.p539nd.InterfaceC9124i;
import com.byazt.p539nd.InterfaceC9125mj;
import com.byazt.p539nd.InterfaceC9126t;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9405mj;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p595pw.C9531t;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p699ui.C10219vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p814zk.C11079i;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.wuj.C10554vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kql.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 576, 73})
public abstract class AbstractC8686i<T> extends AbstractC8142a<T> {
    /* JADX INFO: renamed from: a */
    public abstract void mo40265a(C7762a c7762a, List<C7088k> list, T t);

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36754vf(int i, C7762a c7762a, C7088k c7088k) {
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo40269vf(T t);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo40270vf();

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo40271vf(C7118vf c7118vf);

    public AbstractC8686i(C9122a c9122a) {
        super(c9122a);
    }

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public boolean mo36758vf(final C7762a c7762a, List<C7088k> list) {
        C7088k c7088k = list.get(0);
        if (!C8144i.m36770vf(c7762a, c7088k, mo40270vf())) {
            return false;
        }
        new C8573vf.vf().m39622i(c7088k.mo28171dt()).m39625vf(mo40270vf() ? "rewarded_video" : "fullscreen_interstitial_ad").m39621dt(c7088k.mo28488w_()).m39620a("get_preload_ad").m39627vf(new InterfaceC10342vf() { // from class: com.byazt.kql.i.1
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                if (c7762a.mo28822p() != null) {
                    int iM36517vf = C8120w.m36517vf(c7762a.mo28822p());
                    if (iM36517vf == 1) {
                        jSONObject2.put("req_type", 1);
                    } else if (iM36517vf == 3) {
                        jSONObject2.put("req_type", 3);
                    } else {
                        jSONObject2.put("req_type", -1);
                    }
                }
                jSONObject2.put("preload_ad_type", 2);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
        return true;
    }

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36755vf(int i, final List<C7088k> list, final C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, Bundle bundle, final InterfaceC9125mj interfaceC9125mj) {
        final boolean z = bundle.getBoolean("is_cache", false);
        final boolean z2 = bundle.getBoolean("is_playAgain", false);
        final long j = bundle.getLong(C4556f.f11233a);
        final boolean z3 = bundle.getBoolean("is_second_page_ad", false);
        final C7088k c7088k = list.get(0);
        mo32395vf(c7762a, list, (AbstractC8142a.vf) new AbstractC8142a.vf<T>() { // from class: com.byazt.kql.i.2
            @Override // com.byazt.p417hp.AbstractC8142a.vf
            /* JADX INFO: renamed from: vf */
            public void mo36759vf(final T t) {
                for (C7088k c7088k2 : list) {
                    c7088k2.m28192fa().m27611a();
                    c7088k2.m28205fo(z);
                }
                AbstractC8686i.this.mo40265a(c7762a, list, t);
                InterfaceC9126t interfaceC9126t = new InterfaceC9126t() { // from class: com.byazt.kql.i.2.1

                    /* JADX INFO: renamed from: t */
                    public final AtomicBoolean f38481t = new AtomicBoolean(false);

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
                    @Override // com.byazt.p539nd.InterfaceC9126t
                    /* JADX INFO: renamed from: vf */
                    public void mo36762vf() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (!z2 && !z3) {
                            AbstractC8686i.this.mo32396vf(c7762a, (List<C7088k>) list, t);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_play_again", z2);
                            jSONObject.put("is_second_page_ad", z3);
                            jSONObject.put("is_cache", z);
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            jSONObject.put("cache_type", c7088k.m28532z(z));
                            jSONObject.put("is_adm", !TextUtils.isEmpty(c7762a.mo28821ot()));
                            jSONObject.put("src_req_id", c7088k.m28358qm());
                            jSONObject.put("is_map", c7088k.m28320nx());
                            jSONObject.put("load_duration", System.currentTimeMillis() - j);
                            jSONObject.put("reward_full_scene_type", C7288dt.m30330vf(c7088k));
                        } catch (JSONException unused) {
                        }
                        C10944h.m53426vf().m53475vf(c7088k, "stats_reward_full_ad_loaded", jSONObject);
                        AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                        InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                        if (interfaceC9124i2 != 0) {
                            interfaceC9124i2.mo36810vf(t, z, c7088k);
                        }
                        AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                        AbstractC8686i.this.mo40268vf(c7762a, c7088k, this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.byazt.p539nd.InterfaceC9126t
                    /* JADX INFO: renamed from: a */
                    public void mo36760a() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (j != 0) {
                            C8567dt.m39451a(c7088k, C11136po.m54471a(AbstractC8686i.this.mo40270vf() ? 7 : 8), j);
                        }
                        AbstractC8686i.this.mo40269vf(t);
                        InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                        if (interfaceC9124i2 != 0) {
                            interfaceC9124i2.mo36809vf(t);
                        }
                    }

                    @Override // com.byazt.p539nd.InterfaceC9126t
                    /* JADX INFO: renamed from: t */
                    public void mo36761t() {
                        if (this.f38481t.compareAndSet(false, true)) {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AbstractC8686i.this.m36757vf(z, c7762a, (List<C7088k>) list);
                        }
                    }
                };
                InterfaceC9125mj interfaceC9125mj2 = interfaceC9125mj;
                if (interfaceC9125mj2 != null) {
                    interfaceC9125mj2.mo42883vf(interfaceC9126t);
                }
            }
        });
    }

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36756vf(C7762a c7762a, int i, String str, C7058a c7058a) {
        if (c7762a != null) {
            m40262vf(c7762a.mo28810dt(), i, str, c7058a);
        }
    }

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36753vf(int i, C7118vf c7118vf, C7058a c7058a, C7101oi c7101oi, C7762a c7762a, InterfaceC9124i interfaceC9124i, InterfaceC9125mj interfaceC9125mj) {
        if (c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty()) {
            if (interfaceC9125mj != null) {
                interfaceC9125mj.mo42882vf(-3);
                return;
            }
            return;
        }
        Bundle bundle = c7101oi == null ? null : c7101oi.f29441qa;
        boolean z = bundle != null && bundle.getBoolean("is_preload", false);
        boolean z2 = bundle != null && bundle.getBoolean("is_playAgain", false);
        long j = bundle != null ? bundle.getLong(C4556f.f11233a, 0L) : 0L;
        boolean z3 = bundle != null && bundle.getBoolean("is_second_page_ad", false);
        c7118vf.m28914a().size();
        C7088k c7088k = c7118vf.m28914a().get(0);
        if (m40264vf(c7762a.mo28810dt(), c7088k)) {
            return;
        }
        if (!c7088k.m28231hb()) {
            if (interfaceC9125mj != null) {
                interfaceC9125mj.mo42882vf(-4);
                return;
            }
            return;
        }
        if (mo40271vf(c7118vf)) {
            if (interfaceC9125mj != null) {
                interfaceC9125mj.mo42882vf(-3);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (c7118vf.m28914a().size() > 1) {
            if (C7125y.m29028vf(i).m29092vf("mix_ad", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7088k).m29046vf())) {
                C9416vf.m44831vf(c7118vf.m28914a());
                arrayList.add(c7088k);
            } else {
                arrayList.addAll(c7118vf.m28914a());
            }
        } else {
            arrayList.addAll(c7118vf.m28914a());
        }
        Iterator<C7088k> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m28380sh(z ? 103 : 102);
        }
        if (z) {
            C9122a c9122a = this.f35375vf;
            if (c9122a != null) {
                c9122a.m42852a().mo46222vf(c7762a, c7088k);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("src_req_id", c7088k.m28358qm());
                jSONObject.put("is_map", c7088k.m28320nx());
                jSONObject.put("reward_full_scene_type", C7288dt.m30330vf(c7088k));
            } catch (Exception unused) {
            }
            C10944h.m53426vf().m53475vf(c7088k, "stats_reward_full_preload", jSONObject);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(C4556f.f11233a, j);
        bundle2.putBoolean("is_playAgain", z2);
        bundle2.putBoolean("is_cache", false);
        bundle2.putBoolean("is_second_page_ad", z3);
        mo36755vf(i, arrayList, c7762a, interfaceC9124i, bundle2, interfaceC9125mj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40262vf(String str, int i, String str2, C7058a c7058a) {
        c7058a.m27567vf(i);
        c7058a.m27555a(str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            jSONObject.put("rit", str);
        } catch (Exception unused) {
        }
        c7058a.m27572vf(jSONObject);
        C7058a.m27551vf(c7058a);
    }

    /* JADX INFO: renamed from: vf */
    public void m40266vf(C7088k c7088k, C7762a c7762a) {
        c7762a.mo28810dt();
        try {
            C7109r c7109rM28385su = c7088k.m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                C9531t c9531t = new C9531t(true);
                c9531t.m45679vf(c7762a.mo28810dt());
                c9531t.m45678vf(8);
                c9531t.m45677t(c7088k.mo28171dt());
                c9531t.m45676dt(c7088k.mo28488w_());
                c9531t.m45675a(C11136po.m54533qa(c7088k));
                C8661a.m40082vf(c7109rM28385su).mo35634to(c9531t);
            }
        } catch (Throwable unused) {
        }
        if (C7084if.m28052fo(c7088k) && C7084if.m28068w(c7088k) != null) {
            C9488fo.m45374vf(C7084if.m28068w(c7088k).m28016g(), C7084if.m28068w(c7088k).m28014fo(), (InterfaceC9492t) null);
        }
        if (mo40270vf()) {
            for (C7117vc c7117vc : C7116u.m28871c(c7088k)) {
                C9488fo.m45374vf(c7117vc.m28908dt(), c7117vc.m28909i(), (InterfaceC9492t) null);
            }
            for (C7117vc c7117vc2 : C7127yq.m29110i(c7088k)) {
                C9488fo.m45374vf(c7117vc2.m28908dt(), c7117vc2.m28909i(), (InterfaceC9492t) null);
            }
        }
        if (TextUtils.isEmpty(C7086jr.m28094z(c7088k))) {
            return;
        }
        C9488fo.m45374vf(C7086jr.m28094z(c7088k), C7086jr.m28086l(c7088k), (InterfaceC9492t) null);
    }

    /* JADX INFO: renamed from: a */
    private void m40258a(C7762a c7762a, final C7088k c7088k, final InterfaceC9126t interfaceC9126t) {
        if (C7104ox.m28719lg(c7088k) == null) {
            return;
        }
        C8196w c8196wM28724vf = C7104ox.m28724vf(1, c7088k);
        c8196wM28724vf.putExtra("material_meta", c7088k);
        c8196wM28724vf.putExtra("ad_slot", c7762a);
        C7415t.m31222vf(c8196wM28724vf, new AbstractC8121vf() { // from class: com.byazt.kql.i.3
            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
                C8826qa.m41136vf("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadSuccess");
                InterfaceC9126t interfaceC9126t2 = interfaceC9126t;
                if (interfaceC9126t2 != null) {
                    interfaceC9126t2.mo36760a();
                }
            }

            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
                C8826qa.m41136vf("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadFail");
                if (!C7104ox.m28717ju(c7088k)) {
                    C8826qa.m41136vf("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadFail and block onCached");
                    return;
                }
                InterfaceC9126t interfaceC9126t2 = interfaceC9126t;
                if (interfaceC9126t2 != null) {
                    interfaceC9126t2.mo36760a();
                }
            }
        });
    }

    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public void mo32396vf(C7762a c7762a, List<C7088k> list, T t) {
        C7088k c7088k = list.get(0);
        C9122a c9122a = this.f35375vf;
        if (c9122a != null) {
            c9122a.m42852a().mo46223vf(c7762a, c7088k, t, c7088k.m28542zq());
        }
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo40268vf(C7762a c7762a, C7088k c7088k, InterfaceC9126t interfaceC9126t) {
        m40266vf(c7088k, c7762a);
        if (C10554vf.m51549vf(c7088k)) {
            C10554vf.m51543a(c7088k);
            interfaceC9126t.mo36760a();
            return;
        }
        if (!C7116u.m28892t(c7088k, true)) {
            interfaceC9126t.mo36760a();
            return;
        }
        if (C11134ot.m54451t(c7088k)) {
            if (C7115tn.m28861vf(c7088k) && C8070l.m36175vf(c7088k)) {
                m40258a(c7762a, c7088k, interfaceC9126t);
                return;
            } else {
                interfaceC9126t.mo36760a();
                return;
            }
        }
        if (C7088k.m28108t(c7088k) || C8070l.m36175vf(c7088k)) {
            m40258a(c7762a, c7088k, interfaceC9126t);
        } else {
            interfaceC9126t.mo36760a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m40264vf(String str, C7088k c7088k) {
        if (!C9390c.m44357a().m52216a(str) || c7088k == null) {
            return false;
        }
        int i = mo40270vf() ? 7 : 8;
        C7088k c7088kM49882a = C10219vf.m49880vf().m49882a(mo40270vf(), str);
        if (c7088kM49882a == null) {
            return false;
        }
        if (c7088kM49882a.m28234hz() + c7088kM49882a.m28131au() < System.currentTimeMillis()) {
            C11079i.m54043vf(i).m54053vf(str);
            return true;
        }
        if (!TextUtils.equals(c7088kM49882a.m28327or(), c7088k.m28327or())) {
            if (C9416vf.m44824vf(c7088k, mo40270vf() ? 7 : 8) != 200) {
                return true;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(c7088k.m28158d());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.get(next);
                c7088kM49882a.mo28351q_().put(next, jSONObject.get(next));
            }
            c7088kM49882a.m28180e(c7088kM49882a.mo28351q_().toString());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return false;
    }

    @Override // com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo40267vf(final C7762a c7762a) {
        if (C9390c.m44357a().m52216a(c7762a.mo28810dt())) {
            C7101oi c7101oi = new C7101oi();
            c7101oi.f29444vf = 2;
            if (C9390c.m44357a().m52271g(c7762a.mo28810dt()) || c7762a.mo28830y() > 0.0f) {
                c7101oi.f29439mj = 2;
            }
            C9390c.m44358vf().mo44446a(c7762a, c7101oi, mo40270vf() ? 7 : 8, new InterfaceC9408p.a() { // from class: com.byazt.kql.i.4
                @Override // com.byazt.p575oy.InterfaceC9408p.a
                /* JADX INFO: renamed from: vf */
                public void mo38803vf(int i, String str, C7058a c7058a) {
                    c7058a.m27567vf(i);
                    c7058a.m27555a(str);
                    C7058a.m27551vf(c7058a);
                }

                @Override // com.byazt.p575oy.InterfaceC9408p.a
                /* JADX INFO: renamed from: vf */
                public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                    if (c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty()) {
                        AbstractC8686i.this.m40262vf(c7762a.mo28810dt(), -3, C9405mj.m44681vf(-3), c7058a);
                        return;
                    }
                    C7088k c7088k = c7118vf.m28914a().get(0);
                    if (AbstractC8686i.this.m40264vf(c7762a.mo28810dt(), c7088k)) {
                        return;
                    }
                    if (!c7088k.m28231hb() || AbstractC8686i.this.mo40271vf(c7118vf)) {
                        AbstractC8686i.this.m40262vf(c7762a.mo28810dt(), -4, C9405mj.m44681vf(-4), c7058a);
                        return;
                    }
                    if (c7118vf.m28914a().size() > 1) {
                        if (C7125y.m29028vf(AbstractC8686i.this.mo40270vf() ? 7 : 8).m29092vf("mix_ad", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7088k).m29046vf())) {
                            C9416vf.m44831vf(c7118vf.m28914a());
                        }
                    }
                    if (AbstractC8686i.this.f35375vf != null) {
                        AbstractC8686i.this.f35375vf.m42852a().mo46222vf(c7762a, c7088k);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("src_req_id", c7088k.m28358qm());
                        jSONObject.put("is_map", c7088k.m28320nx());
                    } catch (Exception unused) {
                    }
                    C10944h.m53426vf().m53475vf(c7088k, "stats_reward_full_preload", jSONObject);
                }
            });
        }
    }
}
