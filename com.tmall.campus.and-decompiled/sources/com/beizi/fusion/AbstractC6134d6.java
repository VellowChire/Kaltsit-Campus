package com.beizi.fusion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.d6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6134d6 extends AbstractC6165ea {

    /* JADX INFO: renamed from: o */
    protected String f23505o;

    /* JADX INFO: renamed from: p */
    protected final b f23506p;

    /* JADX INFO: renamed from: q */
    protected View f23507q;

    /* JADX INFO: renamed from: r */
    protected InterfaceC6547rd f23508r;

    /* JADX INFO: renamed from: s */
    private final c f23509s;

    /* JADX INFO: renamed from: com.beizi.fusion.d6$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private InterfaceC5997aa f23511a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context != null) {
                C6284ih.m22101a(context.getApplicationContext()).m22104a(this);
            }
            InterfaceC5997aa interfaceC5997aa = this.f23511a;
            if (interfaceC5997aa != null) {
                EnumC6424n1 enumC6424n1 = EnumC6424n1.ERROR_ACTIVITY_ISSUE;
                interfaceC5997aa.mo21478a(enumC6424n1.m23155b(), enumC6424n1.m23156c());
            }
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20664a(InterfaceC5997aa interfaceC5997aa) {
            this.f23511a = interfaceC5997aa;
        }
    }

    public AbstractC6134d6(Context context, AbstractC6138da abstractC6138da, EnumC6127d enumC6127d) {
        super(context, abstractC6138da, enumC6127d);
        this.f23506p = mo20650j();
        this.f23509s = new c();
    }

    /* JADX INFO: renamed from: c */
    private void m20637c(Context context) {
        if (context != null) {
            C6284ih.m22101a(context.getApplicationContext()).m22104a(this.f23509s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m20638o() {
        this.f23818d = true;
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC6547rd mo20645b(InterfaceC6603td interfaceC6603td);

    /* JADX INFO: renamed from: b */
    public void m20648b(Map map) {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd == null || interfaceC6547rd.mo19426f() == null) {
            return;
        }
        this.f23508r.mo19426f().mo23497a(map);
    }

    /* JADX INFO: renamed from: i */
    public void m20649i() {
        InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) m21027c();
        if (interfaceC5997aa != null) {
            interfaceC5997aa.onAdLoaded();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract b mo20650j();

    /* JADX INFO: renamed from: k */
    public void mo20651k() {
        this.f23818d = false;
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd != null) {
            interfaceC6547rd.mo19424b();
        }
        View view = this.f23507q;
        if (view == null || !(view instanceof ScopeExpressContainer)) {
            return;
        }
        ((ScopeExpressContainer) view).onViewDestroy();
    }

    /* JADX INFO: renamed from: l */
    public Map m20652l() {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        return interfaceC6547rd != null ? interfaceC6547rd.mo19425e() : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: m */
    public int m20653m() {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd == null || interfaceC6547rd.mo19426f() == null) {
            return 0;
        }
        return this.f23508r.mo19426f().getECPM();
    }

    /* JADX INFO: renamed from: n */
    public boolean m20654n() {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd != null) {
            return interfaceC6547rd.mo19427j();
        }
        return false;
    }

    @Override // com.beizi.fusion.AbstractC6165ea
    /* JADX INFO: renamed from: a */
    public void mo20643a(List list) {
        InterfaceC6603td interfaceC6603td = (InterfaceC6603td) list.get(0);
        if (interfaceC6603td != null) {
            this.f23508r = mo20645b(interfaceC6603td);
            m20649i();
            mo20642a(interfaceC6603td);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20647b(EnumC6424n1 enumC6424n1) {
        InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) m21027c();
        if (interfaceC5997aa != null) {
            interfaceC5997aa.mo21478a(enumC6424n1.m23155b(), enumC6424n1.m23156c());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20646b(Context context) {
        if (!m21026b()) {
            m20634a(context);
            if (AbstractC6818zf.m26317a(context, this.f23817c.m20687g(), this.f23815a, this.f23505o)) {
                return;
            }
            m20637c(context);
            return;
        }
        m20647b(EnumC6424n1.ERROR_UNITE_CONTROL);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d6$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6631ud, InterfaceC6659vd, InterfaceC6687wd, InterfaceC6760xd {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: a */
        public void mo20656a(int i) {
        }

        @Override // com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            AbstractC6134d6.this.m20638o();
            if (mo20663l()) {
                AbstractC6134d6.this.f23507q = view;
            }
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa != null) {
                interfaceC5997aa.mo19478e();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa != null) {
                interfaceC5997aa.mo19477b();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: d */
        public void mo20659d() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa instanceof InterfaceC6660ve) {
                ((InterfaceC6660ve) interfaceC5997aa).mo24993f();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: e */
        public void mo20660e() {
        }

        @Override // com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            AbstractC6134d6.this.m20647b(EnumC6424n1.ERROR_RENDER_FAILED);
        }

        @Override // com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: g */
        public void mo20662g() {
            View view = AbstractC6134d6.this.f23507q;
            if (view != null) {
                ScopeExpressContainer.C6040d.m19748a(view);
            }
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa instanceof InterfaceC6660ve) {
                ((InterfaceC6660ve) interfaceC5997aa).mo24992d();
            }
        }

        /* JADX INFO: renamed from: l */
        public abstract boolean mo20663l();

        @Override // com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            AbstractC6134d6 abstractC6134d6 = AbstractC6134d6.this;
            if (abstractC6134d6.f23815a == EnumC6127d.SPLASH) {
                abstractC6134d6.m21025a(System.currentTimeMillis());
            }
            if (interfaceC5997aa != null) {
                interfaceC5997aa.onAdClicked();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa != null) {
                interfaceC5997aa.onAdClosed();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        public void onAdShown() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa != null) {
                interfaceC5997aa.onAdShown();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: a */
        public void mo20655a() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) AbstractC6134d6.this.m21027c();
            if (interfaceC5997aa instanceof InterfaceC6660ve) {
                ((InterfaceC6660ve) interfaceC5997aa).mo24990a();
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6165ea
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo20641a(InterfaceC5997aa interfaceC5997aa) {
        super.mo20641a((InterfaceC6222ga) interfaceC5997aa);
        this.f23509s.m20664a(interfaceC5997aa);
    }

    /* JADX INFO: renamed from: a */
    public void mo20642a(InterfaceC6603td interfaceC6603td) {
        this.f23508r.mo22723a((InterfaceC6659vd) this.f23506p);
        this.f23508r.mo22722a((InterfaceC6631ud) this.f23506p);
        this.f23508r.mo22724a((InterfaceC6760xd) this.f23506p);
        this.f23508r.mo24127a((InterfaceC6687wd) this.f23506p);
    }

    /* JADX INFO: renamed from: a */
    public void m20644a(Map map) {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd == null || interfaceC6547rd.mo19426f() == null) {
            return;
        }
        this.f23508r.mo19426f().mo23498b(map);
    }

    /* JADX INFO: renamed from: a */
    public View m20639a(boolean z) {
        View view = this.f23507q;
        if (view == null || !z) {
            return view;
        }
        m20635a(view);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m20635a(View view) {
        C5986a c5986a = this.f23819e;
        if (c5986a != null) {
            this.f23505o = c5986a.m19373a(this.f23817c, view);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20634a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.asnp.ad.ACTION_ACTIVITY_RESULT");
        if (context != null) {
            C6284ih.m22101a(context.getApplicationContext()).m22105a(this.f23509s, intentFilter);
        }
    }
}
