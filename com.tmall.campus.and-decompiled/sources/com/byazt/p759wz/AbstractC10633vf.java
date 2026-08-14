package com.byazt.p759wz;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.ogx.C9285a;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p285bo.AbstractC7257a;
import com.byazt.p334dt.C7555a;
import com.byazt.p347ei.InterfaceC7633a;
import com.byazt.p352eo.BinderC7665w;
import com.byazt.p353ep.C7669a;
import com.byazt.p399gv.C8075y;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p456jc.C8500vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8575y;
import com.byazt.p480kh.AbstractC8614vf;
import com.byazt.p480kh.C8610a;
import com.byazt.p480kh.C8611dt;
import com.byazt.p480kh.C8612i;
import com.byazt.p480kh.C8613t;
import com.byazt.p500lg.AbstractC8789vf;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p521mh.C8940dt;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9412s;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.InterfaceC9392cz;
import com.byazt.p575oy.InterfaceC9398h;
import com.byazt.p587pl.C9488fo;
import com.byazt.p623rd.InterfaceC9730t;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.p806zc.C11052i;
import com.byazt.p806zc.C11053t;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.p817zn.C11144vf;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.zui.InterfaceC11210t;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wz.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 16})
public abstract class AbstractC10633vf extends AbstractC10629dt implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public C7083i f48393a;

    /* JADX INFO: renamed from: c */
    public boolean f48394c;

    /* JADX INFO: renamed from: cp */
    public String f48395cp;

    /* JADX INFO: renamed from: dt */
    public String f48397dt;

    /* JADX INFO: renamed from: g */
    public C8940dt f48400g;

    /* JADX INFO: renamed from: h */
    public InterfaceC9398h f48402h;

    /* JADX INFO: renamed from: jq */
    public Function<SparseArray<Object>, Object> f48404jq;

    /* JADX INFO: renamed from: ot */
    public boolean f48410ot;

    /* JADX INFO: renamed from: qa */
    public volatile Runnable f48413qa;

    /* JADX INFO: renamed from: t */
    public C7088k f48414t;

    /* JADX INFO: renamed from: tn */
    public volatile boolean f48415tn;

    /* JADX INFO: renamed from: vf */
    public WeakReference<Context> f48416vf;

    /* JADX INFO: renamed from: y */
    public HashSet<Integer> f48418y;

    /* JADX INFO: renamed from: yz */
    public volatile C8613t f48419yz;

    /* JADX INFO: renamed from: z */
    public final String f48420z;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f48403i = new AtomicInteger(1);

    /* JADX INFO: renamed from: w */
    public boolean f48417w = false;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f48409mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fo */
    public final HandlerC8813gn f48399fo = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: l */
    public boolean f48406l = false;

    /* JADX INFO: renamed from: ju */
    public volatile boolean f48405ju = false;

    /* JADX INFO: renamed from: lg */
    public vf f48407lg = new vf();

    /* JADX INFO: renamed from: cz */
    public int f48396cz = 0;

    /* JADX INFO: renamed from: mg */
    public List<InterfaceC9392cz> f48408mg = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: gn */
    public AtomicBoolean f48401gn = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public final AbstractC7257a f48411p = new AbstractC7257a() { // from class: com.byazt.wz.vf.1
        @Override // com.byazt.p347ei.DownloadStatusChangeListener
        public void onIdle() {
            AbstractC10633vf.this.f48403i.set(1);
            if (C7669a.m33293vf()) {
                AbstractC10633vf.this.m51823vf("onIdle", 0L, 0L, (String) null, (String) null);
                return;
            }
            C8940dt c8940dt = AbstractC10633vf.this.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29633vf();
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadStart() {
            C6969vf.m26636t(AbstractC10633vf.this.m51801p(), 1);
            AbstractC10633vf.this.f48403i.set(2);
            if (C7669a.m33293vf()) {
                AbstractC10633vf.this.m51823vf("onIdle", 0L, 0L, (String) null, (String) null);
                return;
            }
            C8940dt c8940dt = AbstractC10633vf.this.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29633vf();
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadActive(long j, long j2, String str) {
            if (AbstractC10633vf.this.f48401gn.get()) {
                AbstractC10633vf.this.f48401gn.set(false);
                C6969vf.m26636t(AbstractC10633vf.this.m51801p(), 2);
            }
            AbstractC10633vf.this.f48403i.set(3);
            if (C7669a.m33293vf()) {
                AbstractC10633vf abstractC10633vf = AbstractC10633vf.this;
                abstractC10633vf.m51823vf("onDownloadActive", j, j2, str, abstractC10633vf.f48393a.m28041t());
                return;
            }
            AbstractC10633vf abstractC10633vf2 = AbstractC10633vf.this;
            C8940dt c8940dt = abstractC10633vf2.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29634vf(j, j2, str, abstractC10633vf2.f48393a.m28041t());
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadPaused(long j, long j2, String str) {
            C6969vf.m26635t(AbstractC10633vf.this.m51801p());
            AbstractC10633vf.this.f48401gn.set(true);
            AbstractC10633vf.this.f48403i.set(4);
            if (C7669a.m33293vf()) {
                AbstractC10633vf abstractC10633vf = AbstractC10633vf.this;
                abstractC10633vf.m51823vf("onDownloadPaused", j, j2, str, abstractC10633vf.f48393a.m28041t());
                return;
            }
            AbstractC10633vf abstractC10633vf2 = AbstractC10633vf.this;
            C8940dt c8940dt = abstractC10633vf2.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29631a(j, j2, str, abstractC10633vf2.f48393a.m28041t());
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadFailed(long j, long j2, String str) {
            C6969vf.m26632dt(AbstractC10633vf.this.m51801p(), 1);
            AbstractC10633vf.this.f48403i.set(5);
            if (C7669a.m33293vf()) {
                AbstractC10633vf abstractC10633vf = AbstractC10633vf.this;
                abstractC10633vf.m51823vf("onDownloadFailed", j, j2, str, abstractC10633vf.f48393a.m28041t());
                return;
            }
            AbstractC10633vf abstractC10633vf2 = AbstractC10633vf.this;
            C8940dt c8940dt = abstractC10633vf2.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29632t(j, j2, str, abstractC10633vf2.f48393a.m28041t());
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onInstalled(long j, long j2, String str) {
            C6969vf.m26634i(AbstractC10633vf.this.m51801p(), 1);
            AbstractC10633vf.this.f48403i.set(7);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String str2 = str;
            if (C7669a.m33293vf()) {
                AbstractC10633vf abstractC10633vf = AbstractC10633vf.this;
                abstractC10633vf.m51823vf("onInstalled", j, j2, str2, abstractC10633vf.f48393a.m28041t());
                return;
            }
            AbstractC10633vf abstractC10633vf2 = AbstractC10633vf.this;
            C8940dt c8940dt = abstractC10633vf2.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29636vf(str2, abstractC10633vf2.f48393a.m28041t());
            }
        }

        @Override // com.byazt.p285bo.AbstractC7257a
        public void onDownloadFinished(long j, long j2, String str) {
            C6969vf.m26633i(AbstractC10633vf.this.m51801p());
            AbstractC10633vf.this.f48403i.set(6);
            if (C7669a.m33293vf()) {
                AbstractC10633vf abstractC10633vf = AbstractC10633vf.this;
                abstractC10633vf.m51823vf("onDownloadFinished", j, j2, str, abstractC10633vf.f48393a.m28041t());
                return;
            }
            AbstractC10633vf abstractC10633vf2 = AbstractC10633vf.this;
            C8940dt c8940dt = abstractC10633vf2.f48400g;
            if (c8940dt != null) {
                c8940dt.mo29635vf(j, str, abstractC10633vf2.f48393a.m28041t());
            }
        }
    };

    /* JADX INFO: renamed from: e */
    public C11144vf.a f48398e = new C11144vf.a() { // from class: com.byazt.wz.vf.5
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
            C6969vf.m26629a(AbstractC10633vf.this.m51801p());
            C9420y.m44864qa().m44932t().m54658a(AbstractC10633vf.this.f48398e);
        }
    };

    /* JADX INFO: renamed from: pw */
    public final InterfaceC7633a f48412pw = new InterfaceC7633a() { // from class: com.byazt.wz.vf.6
        @Override // com.byazt.p347ei.InterfaceC7633a
        /* JADX INFO: renamed from: vf */
        public void mo33069vf() {
            C6969vf.m26630a(AbstractC10633vf.this.m51801p(), 1);
            C9420y.m44864qa().m44932t().m54668vf(AbstractC10633vf.this.f48398e);
        }

        @Override // com.byazt.p347ei.InterfaceC7633a
        /* JADX INFO: renamed from: a */
        public void mo33068a() {
            C6969vf.m26630a(AbstractC10633vf.this.m51801p(), 2);
        }
    };

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public abstract boolean mo41808dt();

    /* JADX INFO: renamed from: jq */
    public abstract void mo51757jq();

    /* JADX INFO: renamed from: ju */
    public abstract void mo51758ju();

    /* JADX INFO: renamed from: tn */
    public abstract void mo51759tn();

    public AbstractC10633vf(Context context, C7088k c7088k, String str, String str2) {
        this.f48395cp = str2;
        this.f48416vf = new WeakReference<>(context);
        this.f48414t = c7088k;
        this.f48393a = c7088k.mo28284lg();
        str = TextUtils.isEmpty(str) ? C11136po.m54473a(c7088k) : str;
        this.f48397dt = TextUtils.isEmpty(str) ? C7555a.AD_TAG_FEED : str;
        this.f48420z = c7088k.hashCode() + c7088k.mo28151cp();
        this.f48404jq = C9420y.m44864qa().m44927po();
        if (this.f48393a == null && TextUtils.isEmpty(this.f48395cp)) {
            return;
        }
        if (this.f48393a == null) {
            C7083i c7083i = new C7083i();
            this.f48393a = c7083i;
            c7083i.m28036a(this.f48395cp);
        }
        if (C9390c.getContext() == null) {
            C9390c.m44360vf(context);
        }
        this.f48400g = new C8940dt();
        mo41813vf();
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41813vf() {
        mo51759tn();
        mo51757jq();
    }

    public Context getContext() {
        try {
            WeakReference<Context> weakReference = this.f48416vf;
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
    public C8613t m51827y() {
        if (this.f48419yz == null) {
            synchronized (this) {
                try {
                    if (this.f48419yz == null) {
                        this.f48419yz = new C8613t(getContext(), this.f48414t);
                    }
                } finally {
                }
            }
        }
        return this.f48419yz;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41819vf(InterfaceC8942vf interfaceC8942vf) {
        mo41820vf(interfaceC8942vf, true);
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41820vf(InterfaceC8942vf interfaceC8942vf, boolean z) {
        if (interfaceC8942vf == null) {
            return;
        }
        C8940dt c8940dt = this.f48400g;
        if (c8940dt != null) {
            c8940dt.m41804vf(interfaceC8942vf);
        }
        if (z) {
            m51809a(interfaceC8942vf);
        }
        mo51757jq();
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41815vf(int i, InterfaceC9730t.vf vfVar) {
        if (this.f48418y == null) {
            this.f48418y = new HashSet<>();
        }
        this.f48418y.add(Integer.valueOf(i));
        if (this.f48404jq != null) {
            this.f48404jq.apply(C9289dt.m43885vf().m43888vf(9).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf(ApiConstants.ApiField.HID, Integer.valueOf(i)).m54614vf("id", Integer.valueOf(i)).m54614vf("onEventLogHandler", vfVar).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        }
    }

    /* JADX INFO: renamed from: com.byazt.wz.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 708, 303})
    public class vf extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: a */
        public long f48443a;

        /* JADX INFO: renamed from: dt */
        public String f48444dt;

        /* JADX INFO: renamed from: i */
        public String f48445i;

        /* JADX INFO: renamed from: t */
        public long f48446t;

        /* JADX INFO: renamed from: vf */
        public String f48447vf;

        public vf() {
            super("DownloadCallbackRunnable");
        }

        public vf(String str, long j, long j2, String str2, String str3) {
            super("DownloadCallbackRunnable");
            this.f48447vf = str;
            this.f48443a = j;
            this.f48446t = j2;
            this.f48444dt = str2;
            this.f48445i = str3;
        }

        /* JADX INFO: renamed from: vf */
        public void m51832vf(String str) {
            this.f48447vf = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m51831vf(long j) {
            this.f48443a = j;
        }

        /* JADX INFO: renamed from: a */
        public void m51828a(long j) {
            this.f48446t = j;
        }

        /* JADX INFO: renamed from: a */
        public void m51829a(String str) {
            this.f48444dt = str;
        }

        /* JADX INFO: renamed from: t */
        public void m51830t(String str) {
            this.f48445i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC10633vf.this.m51814g().mo44644vf(AbstractC10633vf.this.f48420z, this.f48447vf, this.f48443a, this.f48446t, this.f48444dt, this.f48445i);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC9398h m51814g() {
        if (this.f48402h == null) {
            this.f48402h = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(3));
        }
        return this.f48402h;
    }

    /* JADX INFO: renamed from: fo */
    public void m51813fo() {
        if (this.f48416vf == null) {
            return;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && C9420y.m44864qa().m44955vf(activity)) {
            m51804vf(activity);
        } else {
            m51800ot();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51804vf(Activity activity) {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null && this.f48413qa == null) {
            this.f48413qa = new Runnable() { // from class: com.byazt.wz.vf.7
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC10633vf.this.m51800ot();
                    AbstractC10633vf.this.f48413qa = null;
                }
            };
            c11144vfM44932t.m54671vf(activity, this.f48413qa);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ot */
    public void m51800ot() {
        if (C7669a.m33293vf()) {
            C10182i.m49724t().execute(new Runnable() { // from class: com.byazt.wz.vf.8
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(C8500vf.m38931vf(C9390c.getContext()).m38934vf(3));
                    try {
                        synchronized (AbstractC10633vf.this.f48408mg) {
                            if (interfaceC9398hM44647vf != null) {
                                try {
                                    if (AbstractC10633vf.this.f48408mg.size() > 0) {
                                        Iterator it = AbstractC10633vf.this.f48408mg.iterator();
                                        while (it.hasNext()) {
                                            interfaceC9398hM44647vf.mo44633a(AbstractC10633vf.this.f48420z, (InterfaceC9392cz) it.next());
                                        }
                                        AbstractC10633vf.this.f48408mg.clear();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51809a(final InterfaceC8942vf interfaceC8942vf) {
        if (!C7669a.m33293vf() || interfaceC8942vf == null) {
            return;
        }
        C10182i.m49724t().execute(new Runnable() { // from class: com.byazt.wz.vf.9
            @Override // java.lang.Runnable
            public void run() {
                C8500vf c8500vfM38931vf = C8500vf.m38931vf(C9390c.getContext());
                BinderC7665w binderC7665w = new BinderC7665w(interfaceC8942vf);
                InterfaceC9398h interfaceC9398hM44647vf = InterfaceC9398h.vf.m44647vf(c8500vfM38931vf.m38934vf(3));
                if (interfaceC9398hM44647vf != null) {
                    try {
                        interfaceC9398hM44647vf.mo44637vf(AbstractC10633vf.this.f48420z, binderC7665w);
                        synchronized (AbstractC10633vf.this.f48408mg) {
                            AbstractC10633vf.this.f48408mg.add(binderC7665w);
                        }
                    } catch (RemoteException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m51810a(JSONObject jSONObject, boolean z) {
        C7083i c7083i = this.f48393a;
        if (c7083i == null || c7083i.m28034a() == null) {
            return;
        }
        mo51822t(jSONObject, z);
    }

    /* JADX INFO: renamed from: z */
    public boolean mo51794z() {
        if (this.f48414t.mo28227h() != null) {
            String strM27665a = this.f48414t.mo28227h().m27665a();
            if (!TextUtils.isEmpty(strM27665a)) {
                C7065cz.m27664vf((String) null);
                Uri uri = Uri.parse(strM27665a);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                C11136po.m54539t(intent);
                HashMap map = new HashMap();
                map.put("source", "AbsDMLibManager");
                map.put(NativeModel.JSON_KEY_SCHEME, C11136po.m54556vf(strM27665a));
                C8567dt.m39501vf(this.f48414t, this.f48397dt, map, this.f48405ju);
                if (C11136po.m54571vf(intent)) {
                    try {
                        C11136po.m54575vf(this.f48405ju, this.f48414t, this.f48397dt, mo41810mj());
                        C8805a.startActivity(getContext(), intent, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
                        C8567dt.m39498vf(this.f48414t, this.f48397dt, (Throwable) null, this.f48405ju, true);
                        C8575y.m39660vf().m39662vf(this.f48414t, this.f48397dt, this.f48405ju, mo41810mj(), null);
                        return true;
                    } catch (Throwable th) {
                        if (!TextUtils.isEmpty(this.f48414t.mo28513y())) {
                            C8567dt.m39517y(this.f48414t, this.f48397dt, "open_fallback_url", null);
                            C9412s.m44724vf(getContext(), this.f48414t.mo28513y(), this.f48414t, this.f48397dt, mo41810mj());
                        }
                        C8567dt.m39498vf(this.f48414t, this.f48397dt, th, this.f48405ju, false);
                        return false;
                    }
                }
                C8567dt.m39498vf(this.f48414t, this.f48397dt, (Throwable) null, this.f48405ju, false);
            } else {
                m51818l();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void m51818l() {
        JSONObject jSONObject = new JSONObject();
        C7088k c7088k = this.f48414t;
        if (c7088k != null) {
            String strMo28151cp = c7088k.mo28151cp();
            String strMo28171dt = this.f48414t.mo28171dt();
            try {
                jSONObject.putOpt("reqId", strMo28151cp);
                jSONObject.putOpt(InnoMain.INNO_KEY_CID, strMo28171dt);
            } catch (JSONException unused) {
            }
        }
        C10944h.m53426vf().m53489vf("deeplink_url_null", jSONObject, (Throwable) null);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo51822t(JSONObject jSONObject, boolean z) {
        if (this.f48403i.get() == 1) {
            if (C8816jq.m41020t(getContext()) == 0) {
                try {
                    C8820mg.m41054vf(getContext(), "\"无网络，请稍后再试\"", 0);
                } catch (Exception unused) {
                }
            } else {
                if (C11136po.m54579ww()) {
                    C11136po.m54575vf(this.f48405ju, this.f48414t, this.f48397dt, mo41810mj());
                }
                m51812dt(jSONObject, z);
            }
            return true;
        }
        if (C11136po.m54579ww()) {
            C11136po.m54575vf(this.f48405ju, this.f48414t, this.f48397dt, mo41810mj());
        }
        mo41821vf(jSONObject, z);
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m51817i(boolean z) {
        if (z) {
            C8567dt.m39452a(this.f48414t, this.f48397dt, "quickapp_success");
        } else {
            C8567dt.m39452a(this.f48414t, this.f48397dt, "quickapp_fail");
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: a */
    public void mo41805a() {
        if (C9390c.getContext() == null) {
            C9390c.m44360vf(getContext());
        }
        mo51757jq();
    }

    /* JADX INFO: renamed from: vf */
    public void m51824vf(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.f48404jq;
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(16).m43890vf(Void.class).m43889vf(0, map).m43887a());
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: t */
    public void mo41811t() {
        C8940dt c8940dt = this.f48400g;
        if (c8940dt != null) {
            c8940dt.m41803a();
        }
        mo51758ju();
        HashSet<Integer> hashSet = this.f48418y;
        if (hashSet != null && hashSet.size() > 0) {
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(this.f48418y);
            this.f48418y.clear();
            final Iterator it = hashSet2.iterator();
            C8075y.m36204vf(new AbstractRunnableC10183mj("remove_log_hanlder") { // from class: com.byazt.wz.vf.10
                @Override // java.lang.Runnable
                public void run() {
                    while (it.hasNext()) {
                        Integer num = (Integer) it.next();
                        num.intValue();
                        Function<SparseArray<Object>, Object> function = AbstractC10633vf.this.f48404jq;
                        if (function != null) {
                            function.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf(ApiConstants.ApiField.HID, num).m54614vf("hashCode", Integer.valueOf(AbstractC10633vf.this.m51741c()))).m43887a());
                        }
                        it.remove();
                    }
                }
            });
        }
        WeakReference<Context> weakReference = this.f48416vf;
        if (weakReference != null) {
            weakReference.clear();
            this.f48416vf = null;
        }
        this.f48419yz = null;
    }

    @Override // com.byazt.p759wz.AbstractC10629dt, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41816vf(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        this.f48416vf = new WeakReference<>(activity);
        if (z) {
            return;
        }
        mo51757jq();
    }

    /* JADX INFO: renamed from: h */
    public int m51815h() {
        return this.f48403i.get();
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: t */
    public void mo41812t(boolean z) {
        this.f48394c = z;
    }

    /* JADX INFO: renamed from: w */
    public void mo51826w(boolean z) {
        this.f48405ju = z;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 9) {
            return;
        }
        if (C9420y.m44864qa() != null && !C9420y.m44864qa().m44954vf()) {
            m51817i(false);
            Object obj = message.obj;
            m51810a(C11136po.m54482cp(this.f48414t), obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false);
            return;
        }
        m51817i(true);
    }

    /* JADX INFO: renamed from: dt */
    public void m51812dt(JSONObject jSONObject, boolean z) {
        m51807w(jSONObject, z);
    }

    /* JADX INFO: renamed from: w */
    private void m51807w(JSONObject jSONObject, boolean z) {
        mo41821vf(jSONObject, z);
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41814vf(int i) {
        this.f48396cz = i;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: w */
    public Map<String, Object> mo41823w() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: vf */
    public void m51823vf(String str, long j, long j2, String str2, String str3) {
        vf vfVar = this.f48407lg;
        if (vfVar == null) {
            this.f48407lg = new vf(str, j, j2, str2, str3);
        } else {
            vfVar.m51832vf(str);
            this.f48407lg.m51831vf(j);
            this.f48407lg.m51828a(j2);
            this.f48407lg.m51829a(str2);
            this.f48407lg.m51830t(str3);
        }
        C10182i.m49724t().execute(this.f48407lg);
    }

    /* JADX INFO: renamed from: lg */
    public boolean m51819lg() {
        if (this.f48404jq == null || C7063c.m27635qa(this.f48414t) == 1) {
            return true;
        }
        if (C9390c.m44357a().m52373rx()) {
            String str = "已下载%d%%，可在通知栏暂停或取消";
            try {
                str = String.format("已下载%d%%，可在通知栏暂停或取消", Integer.valueOf(this.f48411p.getCurrentPercent()));
            } catch (Exception unused) {
            }
            return m51806vf(str, true);
        }
        C7088k c7088k = this.f48414t;
        if (C7063c.m27625fo(c7088k)) {
            return true;
        }
        C10635y.m51836a(c7088k, "adm");
        return m51806vf("应用正在下载...", false);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m51806vf(final String str, final boolean z) {
        Object objApply = this.f48404jq.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf("downloadUrl", this.f48393a.m28034a()).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        if (objApply == null || !((Boolean) objApply).booleanValue()) {
            return true;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.wz.vf.11
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    C8820mg.m41050a(AbstractC10633vf.this.getContext(), str, 0, 17, 0, 0);
                } else {
                    C8820mg.m41054vf(AbstractC10633vf.this.getContext(), str, 0);
                }
            }
        });
        return false;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41817vf(final C7088k c7088k, final boolean z) {
        if (getContext() == null) {
            return;
        }
        this.f48414t = c7088k;
        m51797cp();
        if (C11053t.m53965vf((InterfaceC10279g) this.f48414t, false) && !C9488fo.m45368i(this.f48414t) && !C9488fo.m45366dt(this.f48414t)) {
            C7088k c7088k2 = this.f48414t;
            new C11053t(c7088k2, c7088k2.mo28407tn(), getContext(), new HashMap()).m53967vf(this.f48397dt).m53966vf(new C11053t.vf() { // from class: com.byazt.wz.vf.12
                @Override // com.byazt.p806zc.C11053t.vf
                /* JADX INFO: renamed from: vf */
                public void mo35722vf() {
                    AbstractC10633vf.this.m51799mj(C11136po.m54482cp(c7088k), z);
                }
            });
        } else {
            m51799mj(C11136po.m54482cp(c7088k), z);
        }
    }

    /* JADX INFO: renamed from: cp */
    private void m51797cp() {
        if (this.f48406l) {
            return;
        }
        this.f48406l = true;
        mo41815vf(4, new InterfaceC9730t.vf() { // from class: com.byazt.wz.vf.2
            @Override // com.byazt.p623rd.InterfaceC9730t.vf
            /* JADX INFO: renamed from: vf */
            public boolean mo32606vf(int i, String str, String str2, String str3, Object obj) {
                if (i == 4 && !TextUtils.isEmpty(str3)) {
                    str3.hashCode();
                    if (!str3.equals("market_click_open") && !str3.equals("applink_click")) {
                        return true;
                    }
                    C9389a.m44356vf().put("save_jump_success_time", System.currentTimeMillis());
                    C9389a.m44356vf().put("save_jump_success_ad_tag", str2);
                    C9389a.m44356vf().put("save_dpl_success_materialmeta", str);
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m51799mj(final JSONObject jSONObject, final boolean z) {
        HashMap map = new HashMap();
        map.put("material_meta", this.f48414t);
        int iM43866vf = C9285a.m43852vf().m43866vf(this.f48414t, new InterfaceC11210t() { // from class: com.byazt.wz.vf.3
            @Override // com.byazt.zui.InterfaceC11210t
            /* JADX INFO: renamed from: vf */
            public void mo35731vf(int i) {
                AbstractC10633vf.this.m51808y(jSONObject, z);
            }
        }, this.f48397dt, map);
        if (iM43866vf == 1 || iM43866vf == 2) {
            return;
        }
        m51808y(jSONObject, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m51808y(final JSONObject jSONObject, final boolean z) {
        int iM43861t;
        C9285a c9285aM43852vf = C9285a.m43852vf();
        HashMap map = new HashMap(1);
        map.put("event_tag", this.f48397dt);
        map.put("material_meta", this.f48414t);
        if (this.f48414t.m28424ve() != -1001) {
            iM43861t = this.f48414t.m28424ve();
        } else {
            iM43861t = C9285a.m43852vf().m43861t();
            this.f48414t.m28167dh(iM43861t);
        }
        map.put("saas_status_while_click", Integer.valueOf(iM43861t));
        if ((c9285aM43852vf.m43864vf(getContext(), (InterfaceC10279g) this.f48414t, (Map<String, Object>) map) & 255) == 0) {
            C9389a.m44356vf().put("save_jump_success_time", System.currentTimeMillis());
            C9389a.m44356vf().put("save_jump_success_ad_tag", this.f48397dt);
            C9389a.m44356vf().put("save_dpl_success_materialmeta", this.f48414t.m28288ll().toString());
            return;
        }
        m51827y().m39927vf(m51821qa(), this.f48414t);
        boolean zM53944vf = C11052i.m53944vf();
        if (zM53944vf) {
            C11052i.m53943vf(false);
        }
        if (!zM53944vf) {
            if (new C11052i(this.f48414t, getContext(), false).m53950vf(this.f48397dt).m53949vf(C11136po.m54487dt(this.f48397dt)).m53948a(this.f48405ju).m53952vf(new C11052i.vf() { // from class: com.byazt.wz.vf.4
                @Override // com.byazt.p806zc.C11052i.vf
                /* JADX INFO: renamed from: vf */
                public void mo35816vf() {
                    C9389a.m44356vf().put("save_jump_success_time", System.currentTimeMillis());
                    C9389a.m44356vf().put("save_jump_success_ad_tag", AbstractC10633vf.this.f48397dt);
                    C9389a.m44356vf().put("save_dpl_success_materialmeta", AbstractC10633vf.this.f48414t.m28288ll().toString());
                }

                @Override // com.byazt.p806zc.C11052i.vf
                /* JADX INFO: renamed from: vf */
                public void mo35817vf(AbstractC8789vf abstractC8789vf) {
                    AbstractC10633vf.this.m51816i(jSONObject, z);
                }
            })) {
                return;
            }
            m51816i(jSONObject, z);
            return;
        }
        m51816i(jSONObject, z);
    }

    /* JADX INFO: renamed from: i */
    public void m51816i(JSONObject jSONObject, boolean z) {
        if (mo51794z()) {
            return;
        }
        if (!this.f48405ju && this.f48414t.mo28284lg() == null && this.f48414t.mo28513y() != null && !this.f48414t.mo28113B_()) {
            C9412s.m44724vf(getContext(), this.f48414t.mo28513y(), this.f48414t, this.f48397dt, mo41810mj());
        } else {
            if (m51820mj(z) || this.f48414t.mo28113B_()) {
                return;
            }
            m51810a(jSONObject, z);
        }
    }

    /* JADX INFO: renamed from: qa */
    public AbstractC8614vf m51821qa() {
        if (mo41808dt()) {
            return new C8612i();
        }
        if (this.f48405ju) {
            return new C8611dt();
        }
        return new C8610a();
    }

    /* JADX INFO: renamed from: cz */
    public boolean mo51811cz() {
        C7088k c7088k = this.f48414t;
        return (c7088k == null || this.f48393a == null || C7063c.m27641w(c7088k) != 3 || this.f48393a.m28044vf() == null) ? false : true;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m51820mj(boolean z) {
        if (this.f48393a == null || !mo51811cz()) {
            return false;
        }
        boolean zM51825vf = m51825vf(getContext(), this.f48393a.m28044vf(), this.f48414t, this.f48397dt, this.f48405ju);
        if (zM51825vf) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 9;
            messageObtain.obj = Boolean.valueOf(z);
            this.f48399fo.sendMessageDelayed(messageObtain, C3774b.f5560a);
            C9389a.m44356vf().put("save_jump_success_time", System.currentTimeMillis());
            C9389a.m44356vf().put("save_jump_success_ad_tag", this.f48397dt);
            C9389a.m44356vf().put("save_dpl_success_materialmeta", this.f48414t.m28288ll().toString());
        } else {
            m51817i(false);
        }
        return zM51825vf;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51825vf(Context context, String str, C7088k c7088k, String str2, boolean z) {
        if (context == null) {
            return false;
        }
        try {
            C11136po.m54575vf(z, c7088k, str2, mo41810mj());
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public String m51801p() {
        C7088k c7088k = this.f48414t;
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28347pw();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6969vf.m26634i(m51801p(), 2);
    }
}
