package com.byazt.p759wz;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7119w;
import com.byazt.p278bf.C7172g;
import com.byazt.p285bo.AbstractC7257a;
import com.byazt.p285bo.AbstractC7258dt;
import com.byazt.p285bo.AbstractC7260t;
import com.byazt.p285bo.AbstractC7261vf;
import com.byazt.p347ei.InterfaceC7633a;
import com.byazt.p399gv.C8075y;
import com.byazt.p480kh.AbstractC8614vf;
import com.byazt.p480kh.C8611dt;
import com.byazt.p480kh.C8612i;
import com.byazt.p480kh.C8613t;
import com.byazt.p505ln.C8820mg;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p623rd.InterfaceC9730t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.p817zn.C11144vf;
import com.byazt.rzt.C9870t;
import com.byazt.yej.InterfaceC10902a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wz.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 120})
public class C10631mj extends AbstractC10629dt {

    /* JADX INFO: renamed from: dt */
    public WeakReference<Context> f48365dt;

    /* JADX INFO: renamed from: fo */
    public volatile C8613t f48366fo;

    /* JADX INFO: renamed from: i */
    public String f48369i;

    /* JADX INFO: renamed from: mj */
    public String f48372mj;

    /* JADX INFO: renamed from: w */
    public final C7088k f48375w;

    /* JADX INFO: renamed from: z */
    public volatile boolean f48377z;

    /* JADX INFO: renamed from: g */
    public int f48367g = 0;

    /* JADX INFO: renamed from: l */
    public boolean f48371l = false;

    /* JADX INFO: renamed from: ju */
    public boolean f48370ju = false;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f48368h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public final AbstractC7257a f48374vf = new AbstractC7257a() { // from class: com.byazt.wz.mj.7
        @Override // com.byazt.p347ei.DownloadStatusChangeListener
        public void onIdle() {
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadStart() {
            C6969vf.m26636t(C10631mj.this.m51777p(), 1);
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadActive(long j, long j2, String str) {
            if (C10631mj.this.f48368h.get()) {
                C10631mj.this.f48368h.set(false);
                C6969vf.m26636t(C10631mj.this.m51777p(), 2);
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadPaused(long j, long j2, String str) {
            C6969vf.m26635t(C10631mj.this.m51777p());
            C10631mj.this.f48368h.set(true);
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadFailed(long j, long j2, String str) {
            C6969vf.m26632dt(C10631mj.this.m51777p(), 1);
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onInstalled(long j, long j2, String str) {
            C6969vf.m26634i(C10631mj.this.m51777p(), 1);
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadFinished(long j, long j2, String str) {
            C6969vf.m26633i(C10631mj.this.m51777p());
        }
    };

    /* JADX INFO: renamed from: a */
    public C11144vf.a f48364a = new C11144vf.a() { // from class: com.byazt.wz.mj.8
        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppBackground() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppExit() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppStart() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppForeground() {
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            C6969vf.m26629a(C10631mj.this.m51777p());
            C9420y.m44864qa().m44932t().m54658a(C10631mj.this.f48364a);
        }
    };

    /* JADX INFO: renamed from: t */
    public final InterfaceC7633a f48373t = new InterfaceC7633a() { // from class: com.byazt.wz.mj.9
        @Override // com.byazt.p347ei.InterfaceC7633a
        /* JADX INFO: renamed from: vf */
        public void mo33069vf() {
            C6969vf.m26630a(C10631mj.this.m51777p(), 1);
            C9420y.m44864qa().m44932t().m54668vf(C10631mj.this.f48364a);
        }

        @Override // com.byazt.p347ei.InterfaceC7633a
        /* JADX INFO: renamed from: a */
        public void mo33068a() {
            C6969vf.m26630a(C10631mj.this.m51777p(), 2);
        }
    };

    /* JADX INFO: renamed from: y */
    public Function<SparseArray<Object>, Object> f48376y = C9420y.m44864qa().m44927po();

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41815vf(int i, InterfaceC9730t.vf vfVar) {
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41817vf(C7088k c7088k, boolean z) {
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41819vf(InterfaceC8942vf interfaceC8942vf) {
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41820vf(InterfaceC8942vf interfaceC8942vf, boolean z) {
    }

    public C10631mj(Context context, String str, C7088k c7088k, String str2) {
        this.f48365dt = new WeakReference<>(context);
        this.f48375w = c7088k;
        this.f48372mj = str2;
        this.f48369i = str;
        mo41813vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        try {
            WeakReference<Context> weakReference = this.f48365dt;
            if (weakReference == null) {
                return C9390c.getContext();
            }
            Context context = weakReference.get();
            return context == null ? C9390c.getContext() : context;
        } catch (Throwable unused) {
            return C9390c.getContext();
        }
    }

    /* JADX INFO: renamed from: y */
    public C8613t m51793y() {
        if (this.f48366fo == null) {
            synchronized (this) {
                try {
                    if (this.f48366fo == null) {
                        this.f48366fo = new C8613t(getContext(), this.f48375w);
                    }
                } finally {
                }
            }
        }
        return this.f48366fo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public AbstractC8614vf m51767g() {
        if (mo41808dt()) {
            return new C8612i();
        }
        return new C8611dt();
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41813vf() {
        C9870t.m47431vf(this.f48369i, this.f48372mj, this.f48375w, (JSONObject) null, m51741c());
        C9870t.m47426vf(this.f48375w, m51741c(), C11136po.m54580ww(this.f48375w));
        C9870t.m47429vf(this.f48372mj, m51741c());
        m51792z();
    }

    /* JADX INFO: renamed from: fo */
    private synchronized void m51766fo() {
        try {
            if (this.f48376y == null) {
                return;
            }
            if (C9414td.f41929dt >= 6400 && !C9414td.m44762y()) {
                C9870t.m47427vf((AbstractC7260t) null, m51741c());
            }
            if (m51773l()) {
                this.f48376y.apply(C9289dt.m43885vf().m43888vf(18).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
            } else {
                this.f48376y.apply(C9289dt.m43885vf().m43888vf(4).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    private synchronized void m51792z() {
        if (this.f48376y == null) {
            return;
        }
        if (!m51773l()) {
            this.f48376y.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("downloadStatusChangeListener", this.f48374vf).m54614vf("marketStatusChangeListener", this.f48373t)).m43887a());
            return;
        }
        C11139r c11139r = new C11139r();
        c11139r.m54614vf("hashCode", Integer.valueOf(m51741c()));
        Object objApply = this.f48376y.apply(C9289dt.m43885vf().m43888vf(19).m43890vf(Boolean.class).m43889vf(0, c11139r).m43887a());
        if (objApply != null && ((Boolean) objApply).booleanValue()) {
            this.f48376y.apply(C9289dt.m43885vf().m43888vf(14).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m51773l() {
        C7088k c7088k = this.f48375w;
        if (c7088k != null) {
            return C7063c.m27640vf(c7088k);
        }
        return false;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: a */
    public void mo41805a() {
        m51792z();
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: t */
    public void mo41811t() {
        m51766fo();
        WeakReference<Context> weakReference = this.f48365dt;
        if (weakReference != null) {
            weakReference.clear();
            this.f48365dt = null;
        }
        this.f48366fo = null;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public boolean mo41808dt() {
        Function<SparseArray<Object>, Object> function = this.f48376y;
        return function != null && C9870t.m47423vf(function, m51741c()) == 2;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41821vf(JSONObject jSONObject, boolean z) {
        if (this.f48375w != null) {
            C6969vf.m26640vf(this.f48375w.m28347pw(), mo41808dt() ? 1 : 2);
        }
        m51793y().m39926vf(m51767g());
        if (m51763cz()) {
            if (mo41808dt() || !m51772ju()) {
                m51783vf((C7071dt) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ju */
    public boolean m51772ju() {
        int i = this.f48367g;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            C10182i.m49719a(new AbstractRunnableC10183mj("tt_download_check") { // from class: com.byazt.wz.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C7071dt c7071dtMo44450vf = C9390c.m44358vf().mo44450vf(C10631mj.this.f48375w, C10631mj.this.f48369i);
                    if (c7071dtMo44450vf == null || !c7071dtMo44450vf.m27772mj()) {
                        C10635y.m51851vf(C9390c.getContext(), C10631mj.this.f48375w, "web_2");
                        return;
                    }
                    C7119w c7119wM51847vf = C10635y.m51847vf(c7071dtMo44450vf.m27778y());
                    C7119w c7119wMo28259jq = C10631mj.this.f48375w.mo28259jq();
                    if (c7119wMo28259jq == null) {
                        C10631mj.this.f48375w.m28460vf(c7119wM51847vf);
                    } else {
                        c7119wMo28259jq.m28930fo(c7119wM51847vf.m28933h());
                        c7119wMo28259jq.m28925a(c7119wM51847vf.m28934i());
                        c7119wMo28259jq.m28928dt(c7119wM51847vf.m28938mj());
                        c7119wMo28259jq.m28926a(c7119wM51847vf.m28937l());
                        c7119wMo28259jq.m28935i(c7119wM51847vf.m28949y());
                        c7119wMo28259jq.m28932g(c7119wM51847vf.m28936ju());
                        c7119wMo28259jq.m28941t(c7119wM51847vf.m28947w());
                        c7119wMo28259jq.m28948w(c7119wM51847vf.m28931g());
                        c7119wMo28259jq.m28939mj(c7119wM51847vf.m28929fo());
                        c7119wMo28259jq.m28950y(c7119wM51847vf.m28951z());
                        c7119wM51847vf = c7119wMo28259jq;
                    }
                    if (C10631mj.this.m51769h()) {
                        return;
                    }
                    C10631mj.this.m51787vf(c7119wM51847vf.m28947w(), c7119wM51847vf.m28933h(), c7119wM51847vf.m28936ju());
                    C10631mj.this.m51783vf(c7071dtMo44450vf);
                }
            });
            return true;
        }
        if (m51769h()) {
            return true;
        }
        C10635y.m51851vf(C9390c.getContext(), this.f48375w, "web_1");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51787vf(String str, String str2, String str3) {
        if (this.f48376y == null) {
            return;
        }
        this.f48376y.apply(C9289dt.m43885vf().m43888vf(24).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("appIcon", str).m54614vf("appName", str2).m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("packageName", str3)).m43887a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51783vf(C7071dt c7071dt) {
        m51762cp();
        if (m51761a(c7071dt)) {
            return;
        }
        m51780tn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m51769h() {
        return m51778qa() || m51774lg();
    }

    /* JADX INFO: renamed from: lg */
    private boolean m51774lg() {
        String strM28936ju;
        C7088k c7088k = this.f48375w;
        C7119w c7119wMo28259jq = c7088k != null ? c7088k.mo28259jq() : null;
        if (c7119wMo28259jq == null) {
            strM28936ju = "";
        } else {
            strM28936ju = c7119wMo28259jq.m28936ju();
        }
        Intent intentM54469a = TextUtils.isEmpty(strM28936ju) ? null : C11136po.m54469a(getContext(), strM28936ju);
        if (intentM54469a != null && C11136po.m54478a(strM28936ju)) {
            try {
                getContext().startActivity(intentM54469a);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: qa */
    private boolean m51778qa() {
        C7088k c7088k = this.f48375w;
        if (c7088k == null || c7088k.mo28227h() == null) {
            return false;
        }
        String strM27665a = this.f48375w.mo28227h().m27665a();
        if (TextUtils.isEmpty(strM27665a)) {
            return false;
        }
        C7065cz.m27664vf((String) null);
        Uri uri = Uri.parse(strM27665a);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (!C11136po.m54571vf(intent)) {
            return false;
        }
        if (!(getContext() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            getContext().startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m51761a(C7071dt c7071dt) {
        C8613t c8613tM51793y = m51793y();
        if (!c8613tM51793y.m39920dt(false) || mo41810mj() || m51771jq()) {
            return false;
        }
        if (m51742vf(getContext(), this.f48375w, this.f48372mj)) {
            return true;
        }
        c8613tM51793y.m39925vf(c7071dt, this.f48372mj, this.f48369i, new InterfaceC10902a() { // from class: com.byazt.wz.mj.2
            @Override // com.byazt.yej.InterfaceC10902a
            /* JADX INFO: renamed from: vf */
            public void mo35801vf() {
                C10631mj.this.m51780tn();
                C10631mj.this.mo41806a(true);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: cz */
    private boolean m51763cz() {
        if (this.f48376y == null || C7063c.m27635qa(this.f48375w) == 1) {
            return true;
        }
        if (C9390c.m44357a().m52373rx()) {
            return m51789vf("正在下载，可在通知栏暂停或取消", true);
        }
        C7088k c7088k = this.f48375w;
        if (C7063c.m27625fo(c7088k)) {
            return true;
        }
        C10635y.m51836a(c7088k, "dmb");
        return m51789vf("应用正在下载...", false);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m51789vf(final String str, final boolean z) {
        if (!m51771jq()) {
            return true;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.wz.mj.3
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    C8820mg.m41050a(C10631mj.this.getContext(), str, 0, 17, 0, 0);
                } else {
                    C8820mg.m41054vf(C10631mj.this.getContext(), str, 0);
                }
            }
        });
        return false;
    }

    /* JADX INFO: renamed from: jq */
    private boolean m51771jq() {
        if (this.f48376y == null) {
            return false;
        }
        Object objApply = this.f48376y.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("downloadUrl", this.f48369i).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        return objApply != null && ((Boolean) objApply).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public void m51780tn() {
        final Map<String, Object> mapM51776ot = m51776ot();
        if (!mo41808dt()) {
            m51782vf(16, mapM51776ot);
        } else {
            C9870t.m47434vf(mapM51776ot, new AbstractC7261vf() { // from class: com.byazt.wz.mj.4
                @Override // com.byazt.p756ww.IDownloadButtonClickListener
                public void handleComplianceDialog(boolean z) {
                }

                @Override // com.byazt.p756ww.IDownloadButtonClickListener
                public void handleMarketFailedComplianceDialog() {
                    if (mapM51776ot == null) {
                        return;
                    }
                    C9870t.m47425vf(0, C10631mj.this.m51741c());
                    C10631mj.this.m51793y().m39926vf(C10631mj.this.m51767g());
                    mapM51776ot.remove("downloadButtonClickListener");
                    if (C10631mj.this.m51772ju()) {
                        return;
                    }
                    C10631mj.this.m51783vf((C7071dt) null);
                }
            });
            m51788vf(mapM51776ot);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51788vf(final Map<String, Object> map) {
        C7172g.m29380vf(new Runnable() { // from class: com.byazt.wz.mj.5
            @Override // java.lang.Runnable
            public void run() {
                C10631mj.this.m51782vf(17, (Map<String, Object>) map);
            }
        }, this.f48375w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51782vf(final int i, final Map<String, Object> map) {
        try {
            if (this.f48376y == null) {
                return;
            }
            if (m51773l()) {
                this.f48376y.apply(C9289dt.m43885vf().m43888vf(13).m43890vf(Void.class).m43889vf(0, map).m43887a());
                this.f48377z = false;
            } else {
                map.put("itemClickListener", new AbstractC7258dt() { // from class: com.byazt.wz.mj.6
                    @Override // com.byazt.p285bo.AbstractC7258dt
                    public void onItemClick() {
                        C9870t.m47421a(1, C10631mj.this.m51741c());
                        map.remove("itemClickListener");
                        C10631mj.this.f48376y.apply(C9289dt.m43885vf().m43888vf(i).m43890vf(Void.class).m43889vf(0, map).m43887a());
                    }
                });
                this.f48376y.apply(C9289dt.m43885vf().m43888vf(i).m43890vf(Void.class).m43889vf(0, map).m43887a());
                this.f48377z = false;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ot */
    private Map<String, Object> m51776ot() {
        long jLongValue = Double.valueOf(this.f48375w.mo28171dt()).longValue();
        if (m51773l()) {
            return new C11139r().m54614vf("userAgent", null).m54614vf("isDisableDialog", Boolean.TRUE).m54614vf("downloadStatusChangeListener", null).m54614vf("action_type_button", 2).m54614vf("id", Long.valueOf(jLongValue)).m54614vf("activity", getContext()).m54614vf("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(this.f48375w))).m54614vf("hashCode", Integer.valueOf(m51741c()));
        }
        return new C11139r().m54614vf("downloadUrl", this.f48369i).m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("id", Long.valueOf(jLongValue)).m54614vf("activity", getContext()).m54614vf("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(this.f48375w))).m54614vf("action_type_button", 2);
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: a */
    public void mo41806a(boolean z) {
        if (z) {
            this.f48377z = true;
            if (mo41808dt()) {
                C9870t.m47437vf(true, C9870t.m47424vf(this.f48375w, this.f48371l), m51741c());
            }
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: t */
    public void mo41812t(boolean z) {
        this.f48371l = z;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public void mo41807dt(boolean z) {
        this.f48370ju = z;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: mj */
    public boolean mo41810mj() {
        return this.f48370ju;
    }

    /* JADX INFO: renamed from: cp */
    private void m51762cp() {
        if (mo41808dt() && !this.f48377z) {
            C9870t.m47437vf(false, (AbstractC7260t) null, m51741c());
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: i */
    public void mo41809i() {
        C6969vf.m26631dt(m51777p());
        Function<SparseArray<Object>, Object> function = this.f48376y;
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("force", Boolean.TRUE).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41814vf(int i) {
        this.f48367g = i;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: w */
    public Map<String, Object> mo41823w() {
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public String m51777p() {
        C7088k c7088k = this.f48375w;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6969vf.m26634i(m51777p(), 2);
    }
}
