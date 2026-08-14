package com.byazt.p759wz;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7172g;
import com.byazt.p285bo.AbstractC7258dt;
import com.byazt.p285bo.AbstractC7260t;
import com.byazt.p285bo.AbstractC7261vf;
import com.byazt.p468js.C8573vf;
import com.byazt.p480kh.C8613t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9412s;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9870t;
import com.byazt.yej.InterfaceC10902a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wz.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 73})
public class C10630i extends AbstractC10633vf {
    public C10630i(Context context, C7088k c7088k, String str) {
        super(context, c7088k, str, "");
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: tn */
    public void mo51759tn() {
        C9870t.m47430vf(this.f48397dt, this.f48414t, (JSONObject) null, m51741c());
        C9870t.m47426vf(this.f48414t, m51741c(), false);
        C9870t.m47429vf(this.f48397dt, m51741c());
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: ju */
    public synchronized void mo51758ju() {
        try {
            if (this.f48393a == null) {
                return;
            }
            if (this.f48404jq != null && C9414td.f41929dt >= 6400 && !C9414td.m44762y()) {
                C9870t.m47427vf((AbstractC7260t) null, m51741c());
            }
            AtomicBoolean atomicBoolean = this.f48409mj;
            if (atomicBoolean != null && atomicBoolean.get()) {
                this.f48409mj.set(false);
                if (this.f48404jq != null) {
                    this.f48404jq.apply(C9289dt.m43885vf().m43888vf(4).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
                }
            }
            m51813fo();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: jq */
    public synchronized void mo51757jq() {
        if (this.f48393a == null) {
            return;
        }
        this.f48409mj.set(true);
        if (this.f48404jq != null) {
            this.f48404jq.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("downloadStatusChangeListener", this.f48411p).m54614vf("marketStatusChangeListener", this.f48412pw)).m43887a());
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41821vf(JSONObject jSONObject, boolean z) {
        m51756w(jSONObject, z);
    }

    /* JADX INFO: renamed from: w */
    private void m51756w(JSONObject jSONObject, final boolean z) {
        m51745ot();
        if (getContext() == null || this.f48393a == null || !m51819lg()) {
            return;
        }
        String str = this.f48397dt;
        C9870t.m47432vf(str, str, jSONObject, m51741c());
        final C11139r<String, Object> c11139rM54614vf = new C11139r().m54614vf("downloadUrl", this.f48393a.m28034a()).m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("activity", getContext()).m54614vf("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(this.f48414t))).m54614vf("action_type_button", 2);
        C7088k c7088k = this.f48414t;
        if (c7088k != null && !TextUtils.isEmpty(c7088k.mo28171dt())) {
            c11139rM54614vf.m54614vf("id", Long.valueOf(Double.valueOf(this.f48414t.mo28171dt()).longValue()));
        }
        if (mo41808dt()) {
            AbstractC7261vf abstractC7261vf = new AbstractC7261vf() { // from class: com.byazt.wz.i.1
                @Override // com.byazt.p756ww.IDownloadButtonClickListener
                public void handleComplianceDialog(boolean z2) {
                }

                @Override // com.byazt.p756ww.IDownloadButtonClickListener
                public void handleMarketFailedComplianceDialog() {
                    if (c11139rM54614vf == null) {
                        return;
                    }
                    C9870t.m47425vf(0, C10630i.this.m51741c());
                    C10630i.this.m51827y().m39926vf(C10630i.this.m51821qa());
                    c11139rM54614vf.remove("downloadButtonClickListener");
                    if (C10630i.this.m51754vf((C7071dt) null, (AbstractC7261vf) null, c11139rM54614vf, z)) {
                        return;
                    }
                    C10630i.this.m51744a(c11139rM54614vf);
                }
            };
            C9870t.m47434vf(c11139rM54614vf, abstractC7261vf);
            if (m51754vf((C7071dt) null, abstractC7261vf, c11139rM54614vf, z)) {
                return;
            }
            m51752vf(c11139rM54614vf, abstractC7261vf);
            return;
        }
        m51753vf(c11139rM54614vf, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51752vf(final Map<String, Object> map, final AbstractC7261vf abstractC7261vf) {
        mo41806a(true);
        C7172g.m29380vf(new Runnable() { // from class: com.byazt.wz.i.2
            @Override // java.lang.Runnable
            public void run() {
                C10630i.this.m51747vf(abstractC7261vf, (Map<String, Object>) map);
            }
        }, this.f48414t);
        this.f48415tn = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51747vf(AbstractC7261vf abstractC7261vf, Map<String, Object> map) {
        try {
            if (abstractC7261vf == null) {
                m51824vf(map);
                this.f48415tn = false;
            } else {
                m51743a(abstractC7261vf, map);
                this.f48415tn = false;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51743a(AbstractC7261vf abstractC7261vf, Map<String, Object> map) {
        if (this.f48404jq == null) {
            return;
        }
        final C11139r<String, Object> c11139rM54615vf = new C11139r().m54614vf("itemClickListener", null).m54614vf("downloadButtonClickListener", abstractC7261vf).m54614vf("hashCode", Integer.valueOf(m51741c())).m54615vf(map);
        c11139rM54615vf.put("itemClickListener", new AbstractC7258dt() { // from class: com.byazt.wz.i.3
            @Override // com.byazt.p285bo.AbstractC7258dt
            public void onItemClick() {
                if (!C10630i.this.f48405ju && !C10630i.this.f48414t.mo28500x_()) {
                    Context context = C10630i.this.getContext();
                    String strMo28513y = C10630i.this.f48414t.mo28513y();
                    C10630i c10630i = C10630i.this;
                    C9412s.m44724vf(context, strMo28513y, c10630i.f48414t, c10630i.f48397dt, c10630i.mo41810mj());
                    return;
                }
                C9870t.m47421a(1, C10630i.this.m51741c());
                c11139rM54615vf.remove("itemClickListener");
                C10630i.this.f48404jq.apply(C9289dt.m43885vf().m43888vf(17).m43890vf(Void.class).m43889vf(0, c11139rM54615vf).m43887a());
            }
        });
        this.f48404jq.apply(C9289dt.m43885vf().m43888vf(17).m43890vf(Void.class).m43889vf(0, c11139rM54615vf).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    private void m51753vf(final Map<String, Object> map, final boolean z) {
        int i = this.f48396cz;
        if (i == 1) {
            C10635y.m51851vf(C9390c.getContext(), this.f48414t, "jsb_1");
        } else if (i == 2) {
            C10182i.m49719a(new AbstractRunnableC10183mj("tt_download_check") { // from class: com.byazt.wz.i.4
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9408p<C8573vf> interfaceC9408pM44358vf = C9390c.m44358vf();
                    C10630i c10630i = C10630i.this;
                    C7071dt c7071dtMo44450vf = interfaceC9408pM44358vf.mo44450vf(c10630i.f48414t, c10630i.f48393a.m28034a());
                    if (c7071dtMo44450vf != null && c7071dtMo44450vf.m27772mj()) {
                        C10630i.this.m51746vf(c7071dtMo44450vf, (Map<String, Object>) map, z);
                    } else {
                        C10635y.m51851vf(C9390c.getContext(), C10630i.this.f48414t, "jsb_2");
                    }
                }
            });
        } else {
            m51746vf((C7071dt) null, map, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51744a(final Map<String, Object> map) {
        int i = this.f48396cz;
        if (i == 1) {
            return;
        }
        if (i == 2) {
            C10182i.m49719a(new AbstractRunnableC10183mj("tt_market_download_check") { // from class: com.byazt.wz.i.5
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9408p<C8573vf> interfaceC9408pM44358vf = C9390c.m44358vf();
                    C10630i c10630i = C10630i.this;
                    C7071dt c7071dtMo44450vf = interfaceC9408pM44358vf.mo44450vf(c10630i.f48414t, c10630i.f48393a.m28034a());
                    if (c7071dtMo44450vf == null || !c7071dtMo44450vf.m27772mj()) {
                        return;
                    }
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wz.i.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            C10630i.this.m51747vf((AbstractC7261vf) null, (Map<String, Object>) map);
                        }
                    });
                }
            });
        } else {
            m51747vf((AbstractC7261vf) null, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51746vf(final C7071dt c7071dt, final Map<String, Object> map, final boolean z) {
        m51747vf(new AbstractC7261vf() { // from class: com.byazt.wz.i.6
            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
            }

            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z2) {
                if (z2 && C10630i.this.m51754vf(c7071dt, (AbstractC7261vf) null, (Map<String, Object>) map, z)) {
                    return;
                }
                C10630i.this.m51747vf((AbstractC7261vf) null, (Map<String, Object>) map);
            }
        }, map);
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public boolean mo41808dt() {
        Function<SparseArray<Object>, Object> function = this.f48404jq;
        return function != null && C9870t.m47423vf(function, m51741c()) == 2;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: i */
    public void mo41809i() {
        C7088k c7088k = this.f48414t;
        if (c7088k != null) {
            C6969vf.m26631dt(c7088k.m28347pw());
        }
        if (this.f48393a == null) {
            return;
        }
        this.f48409mj.set(false);
        Function<SparseArray<Object>, Object> function = this.f48404jq;
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("force", Boolean.TRUE).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        }
        mo51757jq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m51754vf(C7071dt c7071dt, final AbstractC7261vf abstractC7261vf, final Map<String, Object> map, boolean z) {
        C8613t c8613tM51827y = m51827y();
        if (!c8613tM51827y.m39920dt(z) || mo41810mj()) {
            return false;
        }
        if (m51742vf(getContext(), this.f48414t, this.f48397dt)) {
            return true;
        }
        c8613tM51827y.m39925vf(c7071dt, this.f48397dt, this.f48393a.m28034a(), new InterfaceC10902a() { // from class: com.byazt.wz.i.7
            @Override // com.byazt.yej.InterfaceC10902a
            /* JADX INFO: renamed from: vf */
            public void mo35801vf() {
                if (C10630i.this.mo41808dt()) {
                    C10630i.this.m51752vf((Map<String, Object>) map, abstractC7261vf);
                } else {
                    C10630i.this.m51747vf(abstractC7261vf, (Map<String, Object>) map);
                }
            }
        });
        return true;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: a */
    public void mo41806a(boolean z) {
        if (z) {
            this.f48415tn = true;
            if (mo41808dt()) {
                try {
                    C9870t.m47437vf(true, C9870t.m47424vf(this.f48414t, this.f48394c), m51741c());
                } catch (Throwable th) {
                    C8826qa.m41128t("xgcdl", "throwable", th);
                }
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public void mo41807dt(boolean z) {
        this.f48410ot = z;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: mj */
    public boolean mo41810mj() {
        return this.f48410ot;
    }

    /* JADX INFO: renamed from: ot */
    private void m51745ot() {
        if (mo41808dt() && !this.f48415tn) {
            C9870t.m47437vf(false, (AbstractC7260t) null, m51741c());
        }
    }
}
