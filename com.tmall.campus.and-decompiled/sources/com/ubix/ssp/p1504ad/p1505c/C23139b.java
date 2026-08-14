package com.ubix.ssp.p1504ad.p1505c;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.p1504ad.AbstractC23136a;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23404a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23411a;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.c.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23139b extends AbstractC23136a implements InterfaceC23411a {

    /* JADX INFO: renamed from: x */
    private static volatile int f71657x = -1;

    /* JADX INFO: renamed from: y */
    private static volatile String f71658y = "";

    /* JADX INFO: renamed from: A */
    private boolean f71659A;

    /* JADX INFO: renamed from: B */
    private boolean f71660B;

    /* JADX INFO: renamed from: C */
    private InterfaceC23404a f71661C;

    /* JADX INFO: renamed from: D */
    private boolean f71662D;

    /* JADX INFO: renamed from: E */
    private RelativeLayout f71663E;

    /* JADX INFO: renamed from: F */
    public ScheduledExecutorService f71664F;

    /* JADX INFO: renamed from: G */
    private Context f71665G;

    /* JADX INFO: renamed from: H */
    private C23157a f71666H;

    /* JADX INFO: renamed from: I */
    private AdSize f71667I;

    /* JADX INFO: renamed from: J */
    private C23168l f71668J;

    /* JADX INFO: renamed from: z */
    private int f71669z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.c.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f71670a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f71671b;

        public a(Context context, String str) {
            this.f71670a = context;
            this.f71671b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23330u.m80231b(this.f71670a, "ubix_sp_capacity", "b_cur", C23139b.f71657x);
                C23330u.m80232b(this.f71670a, "ubix_sp_capacity", "b_cur_time", this.f71671b);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.c.b$b */
    public class b implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f71673a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC23137b f71674b;

        public b(Bundle bundle, AbstractC23137b abstractC23137b) {
            this.f71673a = bundle;
            this.f71674b = abstractC23137b;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            Bundle bundleM78684a = C23139b.this.m78684a(str);
            bundleM78684a.putAll(this.f71673a);
            if (C23139b.this.f71666H == null || C23139b.this.f71666H.f71760a == null || C23139b.this.f71666H.f71760a.ubixCreative == null) {
                AdError adErrorM80317e = C23353a.m80317e(12, "参数异常");
                C23139b c23139b = C23139b.this;
                c23139b.m78837n(c23139b.f71669z);
                C23139b.this.m78847a(0, adErrorM80317e);
                return;
            }
            if (C23139b.this.f71668J.m79058b()) {
                bundleM78684a.putString("AD_SOURCE", C23139b.this.f71666H.f71760a.ubixCreative.ubixSource);
            }
            this.f71674b.mo78813a(bundleM78684a);
            C23241a.a aVar = C23139b.this.f71666H.f71760a.ubixCreative;
            if (C23312c.m79989a(aVar)) {
                this.f71674b.mo78809a(aVar.ubixAppName, aVar.ubixDownAppVersion, aVar.ubixAppPublisher, aVar.ubixPackageName, aVar.ubixAppLcpNumber, aVar.ubixAppSuitableAge, aVar.ubixAppSize);
            }
            C23139b.this.m78855m(0);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23139b c23139b = C23139b.this;
            c23139b.m78837n(c23139b.f71669z);
            C23139b.this.m78847a(0, adError);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.c.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private int f71676a;

        public c(int i) {
            this.f71676a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23139b.this.f71662D) {
                return;
            }
            C23329t.m80216b("run into RequestRunnable, refreshTime is " + this.f71676a);
            C23139b c23139b = C23139b.this;
            c23139b.mo78749l(c23139b.f71669z);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.c.b$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private int f71678a;

        public d(int i) {
            this.f71678a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23139b.this.m78837n(this.f71678a);
        }
    }

    public C23139b(Context context, String str) {
        this(context, str, new AdSize(0, 0));
    }

    public C23139b(Context context, String str, AdSize adSize) {
        super(context, str);
        this.f71659A = true;
        this.f71660B = false;
        this.f71665G = context;
        this.f71667I = adSize == null ? new AdSize(0, 0) : adSize;
        if (f71657x == -1) {
            f71657x = C23330u.m80225a(context, "ubix_sp_capacity", "b_cur", 0);
        }
        if (TextUtils.isEmpty(f71658y)) {
            f71658y = C23330u.m80229a(context, "ubix_sp_capacity", "b_cur_time", Calendar.getInstance().get(1) + "/" + Calendar.getInstance().get(2) + "/" + Calendar.getInstance().get(5));
        }
        this.f71663E = new RelativeLayout(context);
        m78840y();
    }

    /* JADX INFO: renamed from: C */
    private void m78828C() {
        InterfaceC23404a interfaceC23404a = this.f71661C;
        if (interfaceC23404a != null) {
            interfaceC23404a.onAdLoadSucceed();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m78829D() {
        C23241a c23241a;
        String str;
        Bundle bundle = new Bundle();
        bundle.putInt("AD_WIDTH", this.f71667I.getWidth());
        bundle.putInt("AD_HEIGHT", this.f71667I.getHeight());
        bundle.putInt("VIDEO_RENDER_TYPE", this.f71668J.m79036K());
        C23157a c23157a = this.f71666H;
        if (c23157a != null && (c23241a = c23157a.f71760a) != null && c23241a.ubixCreative != null) {
            bundle.putInt("AUTO_PLAY", this.f71668J.m79059c());
            bundle.putInt("TEMPLATE_ID", this.f71666H.f71760a.ubixCreative.ubixTemplateId);
            bundle.putBoolean("IS_DOWNLOAD", C23312c.m79989a(this.f71666H.f71760a.ubixCreative));
            bundle.putString("TITLE", TextUtils.isEmpty(this.f71666H.f71760a.ubixCreative.ubixDescription) ? TextUtils.isEmpty(this.f71666H.f71760a.ubixCreative.ubixTitle) ? "" : this.f71666H.f71760a.ubixCreative.ubixTitle : this.f71666H.f71760a.ubixCreative.ubixDescription);
            C23241a.a.j jVar = this.f71666H.f71760a.ubixCreative.ubixVideo;
            if (jVar != null && (str = jVar.ubixUrl) != null) {
                bundle.putString("VIDEO_URL", str);
            }
        }
        AbstractC23137b abstractC23137bM78792a = AbstractC23137b.m78792a(this.f71665G, bundle, 4, true);
        abstractC23137bM78792a.setInnerListener(this);
        abstractC23137bM78792a.setShowCloseBtnDelay(0);
        this.f71663E.removeAllViews();
        this.f71663E.addView(abstractC23137bM78792a, -2, -2);
        AbstractC23206e.m79414b().mo79400a(m78731c(this.f71666H.f71760a) ? this.f71666H.f71760a.ubixCreative.ubixVideo.ubixCoverImage : this.f71666H.f71760a.ubixCreative.ubixImage[0].ubixUrl, new b(bundle, abstractC23137bM78792a));
    }

    /* JADX INFO: renamed from: e */
    private void m78836e(AdError adError) {
        InterfaceC23404a interfaceC23404a = this.f71661C;
        if (interfaceC23404a != null) {
            interfaceC23404a.onAdLoadFailed(adError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public synchronized void m78837n(int i) {
        C23329t.m80216b("run into rotateAd, refreshTime is " + i);
        ScheduledExecutorService scheduledExecutorService = this.f71664F;
        if (scheduledExecutorService != null && !scheduledExecutorService.isTerminated()) {
            if (((ScheduledThreadPoolExecutor) this.f71664F).getQueue().size() > 0) {
                C23329t.m80216b("queue only need 1 thread,returned.");
                return;
            }
            if (i <= 0) {
                C23329t.m80216b("run into rotateAd, need to stop  is " + i);
                return;
            }
            if (this.f71662D) {
                return;
            }
            if (this.f71663E.getParent() == null) {
                C23329t.m80216b("banner lost parent, terminal.");
                m78844E();
                return;
            } else if (this.f71663E.isShown()) {
                m78840y();
                this.f71664F.schedule(new c(i), i, TimeUnit.SECONDS);
                return;
            } else {
                m78840y();
                this.f71664F.schedule(new d(i), i, TimeUnit.SECONDS);
                return;
            }
        }
        C23329t.m80216b("may be terminated");
    }

    /* JADX INFO: renamed from: o */
    private void m78838o(int i) {
        if (i <= 0) {
            i = -1;
        }
        if (i > 0 && i < 30) {
            i = 30;
        }
        if (i >= 120) {
            i = 120;
        }
        this.f71669z = i;
    }

    /* JADX INFO: renamed from: y */
    private void m78840y() {
        ScheduledExecutorService scheduledExecutorService = this.f71664F;
        if (scheduledExecutorService == null || scheduledExecutorService.isTerminated()) {
            this.f71664F = Executors.newScheduledThreadPool(1);
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m78841z() {
        C23168l c23168l;
        return this.f71666H != null && (c23168l = this.f71668J) != null && c23168l.m79037L() && System.currentTimeMillis() / 1000 > this.f71666H.f71768i;
    }

    /* JADX INFO: renamed from: A */
    public boolean m78842A() {
        return this.f71660B && !m78841z();
    }

    /* JADX INFO: renamed from: B */
    public void m78843B() {
        mo78749l(-1);
    }

    /* JADX INFO: renamed from: E */
    public void m78844E() {
        try {
            C23329t.m80216b("stopRequest " + this.f71662D);
            this.f71662D = true;
            this.f71664F.shutdownNow();
            this.f71664F = null;
            RelativeLayout relativeLayout = this.f71663E;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78845a(int i, View view) {
        C23241a c23241a;
        C23241a.a aVar;
        String str;
        if (!m78842A()) {
            m78837n(this.f71669z);
            AdError adErrorM80313b = C23353a.m80313b(4, "文件已经过期");
            InterfaceC23404a interfaceC23404a = this.f71661C;
            if (interfaceC23404a != null) {
                interfaceC23404a.onAdExposeFailed(adErrorM80313b);
                return;
            }
            return;
        }
        m78735d(this.f71666H);
        m78727c(this.f71666H);
        m78837n(this.f71669z);
        InterfaceC23404a interfaceC23404a2 = this.f71661C;
        if (interfaceC23404a2 != null) {
            interfaceC23404a2.onAdExposed();
        }
        C23157a c23157a = this.f71666H;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null || (str = aVar.ubixIcon) == null) {
            return;
        }
        m78741e(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78846a(int i, View view, HashMap<String, String> map) {
        if (map == null) {
            try {
                map = ((AbstractC23137b) this.f71663E.getChildAt(0)).getClickMap();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        mo78726b(this.f71666H, map);
    }

    /* JADX INFO: renamed from: a */
    public void m78847a(int i, AdError adError) {
        this.f71660B = false;
        m78836e(adError);
    }

    /* JADX INFO: renamed from: a */
    public void m78848a(long j) {
        C23241a c23241a;
        C23157a c23157a = this.f71666H;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78705a(c23241a, j);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78697a(Message message) {
        int i = message.what;
        if (i != 5) {
            if (i != 6) {
                return;
            }
            m78837n(this.f71669z);
            m78836e((AdError) message.obj);
            return;
        }
        C23157a c23157a = (C23157a) ((List) message.obj).get(0);
        this.f71666H = c23157a;
        C23168l c23168lM78715b = m78715b(c23157a.f71760a);
        this.f71668J = c23168lM78715b;
        if (this.f71666H.f71760a.ubixCreative.ubixAutoRefreshSw) {
            m78838o(c23168lM78715b.m79064d());
        } else {
            this.f71669z = -1;
        }
        m78829D();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        super.mo78703a(c23157a, map);
    }

    /* JADX INFO: renamed from: a */
    public void m78849a(InterfaceC23404a interfaceC23404a) {
        this.f71661C = interfaceC23404a;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public boolean mo78712a(Context context) {
        String str = Calendar.getInstance().get(1) + "/" + Calendar.getInstance().get(2) + "/" + Calendar.getInstance().get(5);
        if (!str.equals(f71658y)) {
            f71657x = 0;
            f71658y = str;
        }
        boolean z = f71657x + 1 > C23158b.f71802u;
        if (!z) {
            f71657x++;
        }
        try {
            if (C23312c.f72766e == null) {
                C23312c.f72766e = Executors.newScheduledThreadPool(1);
            }
            C23312c.f72766e.execute(new a(context, str));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return z;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: b */
    public void mo78850b(int i) {
        C23315f.m80071a(this.f71665G, this.f71551e.get(i).f71760a.ubixCreative.ubixIntroduceLink, 0, this.f71550d, null);
    }

    /* JADX INFO: renamed from: b */
    public void m78851b(HashMap<String, String> map) {
        C23241a c23241a;
        C23157a c23157a = this.f71666H;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78706a(c23241a, map);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        super.mo78726b(c23157a, map);
        if (m78742f()) {
            return true;
        }
        map.put("__CLICK_AREA__", "1");
        int iM78683a = m78683a(c23157a, 4, map, c23157a.f71773n, false);
        if (iM78683a == 2) {
            m78690a(this.f71663E.getContext(), c23157a);
        } else if (iM78683a == 22) {
            m78718b(this.f71663E.getContext(), c23157a, this.f71668J.m79083i());
        } else if (iM78683a == 23) {
            m78691a(this.f71663E.getContext(), c23157a, this.f71668J.m79083i());
        }
        InterfaceC23404a interfaceC23404a = this.f71661C;
        if (interfaceC23404a == null) {
            return true;
        }
        interfaceC23404a.onAdClicked();
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: e */
    public void mo78852e(int i) {
        InterfaceC23404a interfaceC23404a = this.f71661C;
        if (interfaceC23404a != null) {
            interfaceC23404a.onAdClosed();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: f */
    public void mo78853f(int i) {
        C23315f.m80071a(this.f71665G, this.f71551e.get(i).f71760a.ubixCreative.ubixPermissionLink, 0, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: g */
    public boolean mo78744g(C23157a c23157a) {
        C23241a.a.b bVar;
        C23241a.a aVar = c23157a.f71760a.ubixCreative;
        int i = aVar.ubixTemplateId;
        if (i == 4003) {
            C23241a.a.b[] bVarArr = aVar.ubixImage;
            return (bVarArr == null || bVarArr.length <= 0 || (bVar = bVarArr[0]) == null || TextUtils.isEmpty(bVar.ubixUrl)) ? false : true;
        }
        if (i != 4004) {
            return false;
        }
        C23241a.a.j jVar = aVar.ubixVideo;
        return (jVar == null || TextUtils.isEmpty(jVar.ubixUrl)) ? false : true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: i */
    public void mo78854i(int i) {
        C23315f.m80071a(this.f71665G, this.f71551e.get(i).f71760a.ubixCreative.ubixPrivacyLink, 0, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: l */
    public void mo78749l(int i) {
        m78838o(i);
        super.mo78749l(4);
    }

    /* JADX INFO: renamed from: m */
    public void m78855m(int i) {
        this.f71660B = true;
        m78828C();
    }

    /* JADX INFO: renamed from: v */
    public View m78856v() {
        return this.f71663E;
    }

    /* JADX INFO: renamed from: w */
    public ParamsReview m78857w() {
        return super.m78688a(this.f71666H.f71760a);
    }

    /* JADX INFO: renamed from: x */
    public long m78858x() {
        return super.m78738e(this.f71666H);
    }
}
