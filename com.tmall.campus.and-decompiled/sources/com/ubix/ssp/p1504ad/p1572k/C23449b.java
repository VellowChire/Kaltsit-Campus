package com.ubix.ssp.p1504ad.p1572k;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.p1504ad.AbstractC23136a;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23418h;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ubix.ssp.ad.k.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23449b extends AbstractC23136a implements InterfaceC23418h {

    /* JADX INFO: renamed from: A */
    protected C23157a f73661A;

    /* JADX INFO: renamed from: B */
    protected long f73662B;

    /* JADX INFO: renamed from: C */
    protected long f73663C;

    /* JADX INFO: renamed from: D */
    private AbstractC23137b f73664D;

    /* JADX INFO: renamed from: E */
    protected boolean f73665E;

    /* JADX INFO: renamed from: F */
    protected boolean f73666F;

    /* JADX INFO: renamed from: G */
    private boolean f73667G;

    /* JADX INFO: renamed from: H */
    private boolean f73668H;

    /* JADX INFO: renamed from: I */
    protected C23168l f73669I;

    /* JADX INFO: renamed from: J */
    private boolean f73670J;

    /* JADX INFO: renamed from: K */
    boolean f73671K;

    /* JADX INFO: renamed from: L */
    private long f73672L;

    /* JADX INFO: renamed from: M */
    private long f73673M;

    /* JADX INFO: renamed from: N */
    private boolean f73674N;

    /* JADX INFO: renamed from: O */
    private AtomicBoolean f73675O;

    /* JADX INFO: renamed from: x */
    private InterfaceC23410g f73676x;

    /* JADX INFO: renamed from: y */
    private Context f73677y;

    /* JADX INFO: renamed from: z */
    private SoftReference<Activity> f73678z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$a */
    public class a implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f73679a;

        public a(boolean z) {
            this.f73679a = z;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (this.f73679a) {
                C23449b.this.mo80873n(0);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            if (this.f73679a) {
                C23449b.this.mo80864a(0, adError);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$b */
    public class b implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f73681a;

        public b(boolean z) {
            this.f73681a = z;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (this.f73681a) {
                C23449b.this.m80925G();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23329t.m80212a("onFailure " + adError.getErrorMessage());
            if (this.f73681a) {
                C23449b.this.m80943f(adError);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$c */
    public class c implements AbstractViewOnClickListenerC23267f.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f73683a;

        public c(Bundle bundle) {
            this.f73683a = bundle;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            try {
                if (C23449b.this.f73664D != null && (C23158b.f71806y != 1 || !C23449b.this.f73664D.m78821i())) {
                    C23449b.this.f73664D.m78807a((ImageView) null);
                }
                C23449b.this.f73668H = true;
                C23449b.this.m78747k();
                if (C23449b.this.f73676x != null) {
                    C23449b.this.f73676x.onAdClosed();
                    C23449b.this.f73676x = null;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            try {
                if (C23449b.this.f73664D != null) {
                    if (C23158b.f71806y != 1 || !C23449b.this.f73664D.m78821i()) {
                        C23449b.this.f73664D.m78807a((ImageView) null);
                    }
                    int i = this.f73683a.getInt("TITLE_TEMP");
                    if (i == 2 || i == 4 || i == 6 || i == 8) {
                        C23449b c23449b = C23449b.this;
                        c23449b.mo78726b(c23449b.f73661A, c23449b.f73664D.getClickMap());
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$d */
    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C23321l.m80121a(((Activity) C23449b.this.f73678z.get()).getApplicationContext()).m80123a(this);
            StringBuilder sb = new StringBuilder();
            sb.append("landing page rewarded ? ");
            boolean booleanExtra = intent.getBooleanExtra("error", false);
            sb.append(booleanExtra);
            C23329t.m80222e(sb.toString());
            if (C23449b.this.f73669I.m79123y() == 0 || booleanExtra || C23449b.this.f73667G) {
                return;
            }
            C23449b.this.f73667G = true;
            C23449b c23449b = C23449b.this;
            if (!c23449b.f73671K || c23449b.f73676x == null) {
                return;
            }
            C23449b.this.m80926H();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$e */
    public class e implements C23313d.c {
        public e() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: a */
        public void mo78760a(long j) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: b */
        public void mo78761b(long j) {
            C23329t.m80222e("onReturned " + j);
            if ((C23449b.this.f73669I.m79123y() == 2 || C23449b.this.f73669I.m79123y() == 4) && !C23449b.this.f73667G) {
                C23449b.this.f73667G = true;
                C23449b c23449b = C23449b.this;
                if (!c23449b.f73671K || c23449b.f73676x == null) {
                    return;
                }
                C23449b.this.m80926H();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$f */
    public class f implements AbstractC23136a.t {
        public f() {
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.t
        /* JADX INFO: renamed from: a */
        public void mo78789a(int i) {
            if (i == 3) {
                C23449b.this.m80927I();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$g */
    public class g implements AbstractC23136a.t {
        public g() {
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.t
        /* JADX INFO: renamed from: a */
        public void mo78789a(int i) {
            C23449b.this.m80927I();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.b$h */
    public class h implements AbstractViewOnClickListenerC23267f.a {
        public h() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
            C23449b c23449b;
            C23157a c23157a;
            C23241a c23241a;
            if (C23449b.this.f73678z == null || C23449b.this.f73678z.get() == null || (c23157a = (c23449b = C23449b.this).f73661A) == null || (c23241a = c23157a.f71760a) == null || c23241a.ubixCreative == null) {
                return;
            }
            Context context = (Context) c23449b.f73678z.get();
            C23449b c23449b2 = C23449b.this;
            String str = c23449b2.f73661A.f71760a.ubixCreative.ubixPrivacyLink;
            String str2 = ((AbstractC23136a) c23449b2).f71550d;
            C23449b c23449b3 = C23449b.this;
            C23315f.m80072a(context, str, 0, str2, c23449b3.f73661A.f71760a, c23449b3.f73668H);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            C23449b.this.m78747k();
            if (C23449b.this.f73676x != null) {
                C23449b.this.f73676x.onAdClosed();
                C23449b.this.f73676x = null;
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            if (C23449b.this.f73664D != null) {
                C23449b c23449b = C23449b.this;
                c23449b.mo78726b(c23449b.f73661A, c23449b.f73664D.getClickMap());
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
            C23449b c23449b;
            C23157a c23157a;
            C23241a c23241a;
            if (C23449b.this.f73678z == null || C23449b.this.f73678z.get() == null || (c23157a = (c23449b = C23449b.this).f73661A) == null || (c23241a = c23157a.f71760a) == null || c23241a.ubixCreative == null) {
                return;
            }
            Context context = (Context) c23449b.f73678z.get();
            C23449b c23449b2 = C23449b.this;
            String str = c23449b2.f73661A.f71760a.ubixCreative.ubixIntroduceLink;
            String str2 = ((AbstractC23136a) c23449b2).f71550d;
            C23449b c23449b3 = C23449b.this;
            C23315f.m80072a(context, str, 0, str2, c23449b3.f73661A.f71760a, c23449b3.f73668H);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
            C23449b c23449b;
            C23157a c23157a;
            C23241a c23241a;
            if (C23449b.this.f73678z == null || C23449b.this.f73678z.get() == null || (c23157a = (c23449b = C23449b.this).f73661A) == null || (c23241a = c23157a.f71760a) == null || c23241a.ubixCreative == null) {
                return;
            }
            Context context = (Context) c23449b.f73678z.get();
            C23449b c23449b2 = C23449b.this;
            String str = c23449b2.f73661A.f71760a.ubixCreative.ubixPermissionLink;
            String str2 = ((AbstractC23136a) c23449b2).f71550d;
            C23449b c23449b3 = C23449b.this;
            C23315f.m80072a(context, str, 0, str2, c23449b3.f73661A.f71760a, c23449b3.f73668H);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }
    }

    public C23449b(Context context, String str) {
        super(context, str);
        this.f73665E = false;
        this.f73666F = false;
        this.f73667G = false;
        this.f73668H = false;
        this.f73670J = false;
        this.f73671K = false;
        this.f73672L = -1L;
        this.f73673M = -1L;
        this.f73674N = false;
        this.f73675O = new AtomicBoolean(false);
        this.f73677y = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m80925G() {
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onVideoCached();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m80926H() {
        if (this.f73675O.get()) {
            return;
        }
        this.f73675O.set(true);
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onVideoRewarded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m80927I() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("MainFrameHasError");
        C23321l.m80121a(this.f73678z.get().getApplicationContext()).m80124a(new d(), intentFilter);
    }

    /* JADX INFO: renamed from: J */
    private void m80928J() {
        SoftReference<Activity> softReference = this.f73678z;
        if (softReference == null || softReference.get() == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f73661A.f71760a.ubixCreative.ubixTargetUrl) || this.f73669I.m79046U()) {
            if (this.f73678z.get() == null || this.f73678z.get().isFinishing()) {
                return;
            }
            C23312c.m79997b(this.f73678z.get(), m80953m(0), new h());
            return;
        }
        try {
            if (!this.f73674N) {
                Activity activity = this.f73678z.get();
                C23241a c23241a = this.f73661A.f71760a;
                C23315f.m80072a(activity, c23241a.ubixCreative.ubixTargetUrl, 9, this.f71550d, c23241a, this.f73668H || this.f73667G);
                this.f73674N = true;
                return;
            }
            m78747k();
            InterfaceC23410g interfaceC23410g = this.f73676x;
            if (interfaceC23410g != null) {
                interfaceC23410g.onAdClosed();
                this.f73676x = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            m78747k();
            InterfaceC23410g interfaceC23410g2 = this.f73676x;
            if (interfaceC23410g2 != null) {
                interfaceC23410g2.onAdClosed();
                this.f73676x = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80932a(String str, boolean z) {
        AbstractC23206e.m79414b().mo79400a(str, new a(z));
    }

    /* JADX INFO: renamed from: b */
    private void m80935b(String str, boolean z) {
        AbstractC23206e.m79415c().mo79421a(str, new b(z));
    }

    /* JADX INFO: renamed from: c */
    private void m80938c(int i, int i2) {
        try {
            if (i == 22) {
                m78719b(this.f73664D.getContext(), this.f73661A, this.f73669I.m79083i(), new f());
                return;
            }
            if (i == 23) {
                m78692a(this.f73664D.getContext(), this.f73661A, this.f73669I.m79083i(), new g());
                return;
            }
            switch (i) {
                case 1:
                    if (this.f73669I.m79123y() != 0 && !this.f73667G) {
                        this.f73667G = true;
                        if (this.f73671K && this.f73676x != null) {
                            m80926H();
                        }
                    }
                    if (i2 == 1) {
                        m78747k();
                        InterfaceC23410g interfaceC23410g = this.f73676x;
                        if (interfaceC23410g != null) {
                            interfaceC23410g.onAdClosed();
                            this.f73676x = null;
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    m78690a(this.f73664D.getContext(), this.f73661A);
                    break;
                case 3:
                    if (i2 == 1) {
                        this.f73670J = true;
                    }
                    if (this.f73669I.m79123y() == 2 || this.f73669I.m79123y() == 4) {
                        m80927I();
                        return;
                    }
                    return;
                case 4:
                case 6:
                    if (this.f73669I.m79123y() != 2 && this.f73669I.m79123y() != 4) {
                        return;
                    }
                    if (this.f73667G) {
                        return;
                    }
                    this.f73667G = true;
                    if (!this.f73671K || this.f73676x == null) {
                        return;
                    }
                    m80926H();
                    return;
                case 5:
                    break;
                default:
                    return;
            }
            if (this.f73669I.m79123y() == 2 || this.f73669I.m79123y() == 4) {
                m78694a(this.f73664D.getContext(), "", true, (C23313d.e) null, (C23313d.d) null, (C23313d.c) new e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m80940d(C23157a c23157a, HashMap<String, String> map) {
        if (this.f71562p) {
            return;
        }
        if ((this.f73669I.m79123y() == 1 || this.f73669I.m79123y() == 3) && !this.f73667G) {
            this.f73667G = true;
            if (this.f73671K && this.f73676x != null) {
                try {
                    m80926H();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        m80938c(m78682a(c23157a, 9, map, this.f73669I.m79115u(), c23157a.f71773n, false), this.f73668H ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m80943f(AdError adError) {
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onError(adError);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m80944g(AdError adError) {
        super.mo78723b(adError);
        super.m78708a(adError);
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onError(adError);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m80948i(C23157a c23157a) {
        this.f73669I = m78715b(c23157a.f71760a);
        m80950j(c23157a);
    }

    /* JADX INFO: renamed from: j */
    private void m80950j(C23157a c23157a) {
        int i;
        String str;
        String str2;
        super.mo78754q();
        if (m80955z()) {
            C23241a.a aVar = c23157a.f71760a.ubixCreative;
            int i2 = aVar.ubixTemplateId;
            if (i2 == 9004 || i2 == 9003) {
                str2 = aVar.ubixImage[0].ubixUrl;
            } else if (i2 == 9002 || i2 == 9001) {
                str2 = aVar.ubixVideo.ubixCoverImage;
            } else {
                i = 9;
                str = "广告模板Id异常,或资源与模板不匹配";
            }
            m80932a(str2, true);
            return;
        }
        i = 6;
        str = "创建ViewClass失败，请勿重试";
        mo80864a(0, C23353a.m80317e(i, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cc  */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bundle m80953m(int i) {
        C23241a c23241a;
        C23241a.a aVar;
        boolean z;
        String strValueOf;
        boolean zM79989a;
        int i2;
        int i3;
        long jMin;
        int i4;
        int i5;
        int i6;
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", i);
        C23157a c23157a = this.f73661A;
        if (c23157a != null && (c23241a = c23157a.f71760a) != null && (aVar = c23241a.ubixCreative) != null) {
            if (i == 1) {
                int iM79121x = this.f73669I.m79121x();
                int iM79123y = this.f73669I.m79123y();
                if (iM79123y != 0) {
                    if (iM79123y == 1) {
                        long j = this.f73672L;
                        if (j != -1) {
                            long j2 = this.f73662B;
                            this.f73673M = Math.min(j2, Math.max((((long) iM79121x) * j2) / 100, j));
                            long jMin2 = Math.min(this.f73662B, this.f73672L) - this.f73663C;
                            if (jMin2 <= 0) {
                                bundle.putInt("TITLE_TEMP", 2);
                                bundle.putString("TITLE", "");
                                z = true;
                            } else {
                                bundle.putInt("TITLE_TEMP", 1);
                                i2 = (((int) jMin2) / 1000) + 1;
                                bundle.putString("TITLE", String.valueOf(i2));
                                z = true;
                            }
                        }
                    } else if (iM79123y == 2) {
                        long j3 = this.f73672L;
                        if (j3 != -1) {
                            long j4 = this.f73662B;
                            this.f73673M = Math.min(j4, Math.max((((long) iM79121x) * j4) / 100, j3));
                            long jMin3 = Math.min(this.f73662B, this.f73672L) - this.f73663C;
                            if (jMin3 <= 0) {
                                bundle.putInt("TITLE_TEMP", 4);
                                bundle.putString("TITLE", "");
                                z = true;
                            } else {
                                bundle.putInt("TITLE_TEMP", 3);
                                i3 = (int) jMin3;
                            }
                        }
                        i2 = (i3 / 1000) + 1;
                        bundle.putString("TITLE", String.valueOf(i2));
                        z = true;
                    } else if (iM79123y != 3) {
                        if (iM79123y == 4) {
                            long j5 = this.f73672L;
                            if (j5 != -1) {
                                long j6 = this.f73662B;
                                long jMin4 = Math.min(j6, Math.max((((long) iM79121x) * j6) / 100, j5));
                                this.f73673M = jMin4;
                                jMin = Math.min(this.f73662B, jMin4) - this.f73663C;
                                if (Math.min(this.f73662B, this.f73672L) - this.f73663C <= 0) {
                                    i6 = 8;
                                    bundle.putInt("TITLE_TEMP", i6);
                                    bundle.putString("TITLE", String.valueOf((((int) jMin) / 1000) + 1));
                                    z = true;
                                } else {
                                    i4 = 1;
                                    i5 = 7;
                                    bundle.putInt("TITLE_TEMP", i5);
                                    bundle.putString("TITLE", String.valueOf((((int) jMin) / 1000) + i4));
                                    bundle.putString("TITLE2", String.valueOf((((int) (Math.min(this.f73662B, this.f73672L) - this.f73663C)) / 1000) + i4));
                                }
                            }
                        }
                        z = true;
                    } else {
                        long j7 = this.f73672L;
                        if (j7 != -1) {
                            long j8 = this.f73662B;
                            long jMin5 = Math.min(j8, Math.max((((long) iM79121x) * j8) / 100, j7));
                            this.f73673M = jMin5;
                            jMin = Math.min(this.f73662B, jMin5) - this.f73663C;
                            if (Math.min(this.f73662B, this.f73672L) - this.f73663C <= 0) {
                                i6 = 6;
                                bundle.putInt("TITLE_TEMP", i6);
                                bundle.putString("TITLE", String.valueOf((((int) jMin) / 1000) + 1));
                                z = true;
                            } else {
                                i4 = 1;
                                i5 = 5;
                                bundle.putInt("TITLE_TEMP", i5);
                                bundle.putString("TITLE", String.valueOf((((int) jMin) / 1000) + i4));
                                bundle.putString("TITLE2", String.valueOf((((int) (Math.min(this.f73662B, this.f73672L) - this.f73663C)) / 1000) + i4));
                                z = true;
                            }
                        }
                    }
                    if (i == 0) {
                        bundle.putBoolean("HAS_INDICATE", z);
                    }
                    bundle.putString("SUB_TITLE", aVar.ubixDescription);
                    bundle.putString("ICON_URL", aVar.ubixIcon);
                    bundle.putString("BUTTON_TEXT", aVar.ubixButtonText);
                    zM79989a = C23312c.m79989a(aVar);
                    bundle.putBoolean("IS_DOWNLOAD", zM79989a);
                    if (zM79989a) {
                        bundle.putString("DOWNLOAD_APP_NAME", aVar.ubixAppName);
                        bundle.putString("DOWNLOAD_APP_VERSION", aVar.ubixDownAppVersion);
                        bundle.putString("DOWNLOAD_APP_PUBLISHER", aVar.ubixAppPublisher);
                        bundle.putLong("DOWNLOAD_APP_SIZE", aVar.ubixAppSize);
                        bundle.putString("DOWNLOAD_APP_LCP_NUMBER", aVar.ubixAppLcpNumber);
                        bundle.putString("DOWNLOAD_APP_SUITABLE_AGE", aVar.ubixAppSuitableAge);
                    }
                } else {
                    long j9 = this.f73672L;
                    if (j9 != -1) {
                        long j10 = this.f73662B;
                        long jMin6 = Math.min(j10, Math.max((((long) iM79121x) * j10) / 100, j9));
                        this.f73673M = jMin6;
                        long jMin7 = Math.min(this.f73662B, jMin6) - this.f73663C;
                        bundle.putInt("TITLE_TEMP", 0);
                        z = true;
                        strValueOf = String.valueOf((((int) jMin7) / 1000) + 1);
                    }
                }
                long j11 = (this.f73662B * ((long) iM79121x)) / 100;
                this.f73673M = j11;
                i3 = (int) (j11 - this.f73663C);
                i2 = (i3 / 1000) + 1;
                bundle.putString("TITLE", String.valueOf(i2));
                z = true;
                if (i == 0) {
                }
                bundle.putString("SUB_TITLE", aVar.ubixDescription);
                bundle.putString("ICON_URL", aVar.ubixIcon);
                bundle.putString("BUTTON_TEXT", aVar.ubixButtonText);
                zM79989a = C23312c.m79989a(aVar);
                bundle.putBoolean("IS_DOWNLOAD", zM79989a);
                if (zM79989a) {
                }
            } else {
                z = true;
                strValueOf = aVar.ubixTitle;
            }
            bundle.putString("TITLE", strValueOf);
            if (i == 0) {
            }
            bundle.putString("SUB_TITLE", aVar.ubixDescription);
            bundle.putString("ICON_URL", aVar.ubixIcon);
            bundle.putString("BUTTON_TEXT", aVar.ubixButtonText);
            zM79989a = C23312c.m79989a(aVar);
            bundle.putBoolean("IS_DOWNLOAD", zM79989a);
            if (zM79989a) {
            }
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[PHI: r4
  0x0064: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String), (r4v9 java.lang.String) binds: [B:42:0x0082, B:36:0x0072, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[PHI: r4
  0x0074: PHI (r4v8 java.lang.String) = (r4v6 java.lang.String), (r4v9 java.lang.String) binds: [B:36:0x0072, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {all -> 0x0067, blocks: (B:3:0x0001, B:6:0x000b, B:8:0x000f, B:10:0x0013, B:13:0x0019, B:15:0x0024, B:46:0x008b, B:48:0x0097, B:50:0x00a3, B:52:0x00ae, B:54:0x00c3, B:25:0x0058, B:45:0x0089, B:38:0x0076, B:33:0x0069, B:39:0x0079, B:44:0x0086), top: B:59:0x0001 }] */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m80955z() {
        Bundle bundle;
        C23157a c23157a;
        C23241a c23241a;
        C23241a.a aVar;
        AbstractC23137b abstractC23137bM78792a;
        try {
            bundle = new Bundle();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.f73677y != null && (c23157a = this.f73661A) != null && (c23241a = c23157a.f71760a) != null && (aVar = c23241a.ubixCreative) != null) {
            bundle.putBoolean("IS_DOWNLOAD", C23312c.m79989a(aVar));
            bundle.putInt("COUNTDOWN_STATUS", this.f73669I.m79077g());
            int iM79119w = this.f73669I.m79119w();
            int iM79121x = this.f73669I.m79121x();
            String strM79117v = this.f73669I.m79117v();
            int iM79123y = this.f73669I.m79123y();
            if (iM79123y == 0) {
                if (TextUtils.isEmpty(strM79117v)) {
                    strM79117v = "获取奖励";
                }
                if (iM79119w == -999) {
                    this.f73672L = -1L;
                }
                bundle.putInt("REWARD_PLAY_PERCENT", iM79121x);
                bundle.putInt("REWARD_TYPE", iM79123y);
                bundle.putLong("REWARD_DURATION", this.f73672L);
                bundle.putString("REWARD_DESCRIPTION", strM79117v);
                bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
                bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
                abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73677y, bundle, 9, false);
                this.f73664D = abstractC23137bM78792a;
                if (abstractC23137bM78792a != null) {
                }
            } else if (iM79123y == 1) {
                if (TextUtils.isEmpty(strM79117v)) {
                    strM79117v = "点击广告获取奖励";
                }
                if (iM79119w != -999) {
                    this.f73672L = 5000L;
                } else {
                    this.f73672L = ((long) iM79119w) * 1000;
                }
                bundle.putInt("REWARD_PLAY_PERCENT", iM79121x);
                bundle.putInt("REWARD_TYPE", iM79123y);
                bundle.putLong("REWARD_DURATION", this.f73672L);
                bundle.putString("REWARD_DESCRIPTION", strM79117v);
                bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
                bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
                abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73677y, bundle, 9, false);
                this.f73664D = abstractC23137bM78792a;
                if (abstractC23137bM78792a != null) {
                    abstractC23137bM78792a.setInnerListener(this);
                    return true;
                }
            } else {
                if (iM79123y != 2) {
                    if (iM79123y != 3) {
                        if (iM79123y != 4) {
                            bundle.putInt("REWARD_PLAY_PERCENT", iM79121x);
                            bundle.putInt("REWARD_TYPE", iM79123y);
                            bundle.putLong("REWARD_DURATION", this.f73672L);
                            bundle.putString("REWARD_DESCRIPTION", strM79117v);
                            bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
                            bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
                            abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73677y, bundle, 9, false);
                            this.f73664D = abstractC23137bM78792a;
                            if (abstractC23137bM78792a != null) {
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strM79117v)) {
                    }
                    if (iM79119w != -999) {
                    }
                    bundle.putInt("REWARD_PLAY_PERCENT", iM79121x);
                    bundle.putInt("REWARD_TYPE", iM79123y);
                    bundle.putLong("REWARD_DURATION", this.f73672L);
                    bundle.putString("REWARD_DESCRIPTION", strM79117v);
                    bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
                    bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
                    abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73677y, bundle, 9, false);
                    this.f73664D = abstractC23137bM78792a;
                    if (abstractC23137bM78792a != null) {
                    }
                }
                if (TextUtils.isEmpty(strM79117v)) {
                    strM79117v = "点击广告并跳转获取奖励";
                }
                if (iM79119w == -999) {
                }
                bundle.putInt("REWARD_PLAY_PERCENT", iM79121x);
                bundle.putInt("REWARD_TYPE", iM79123y);
                bundle.putLong("REWARD_DURATION", this.f73672L);
                bundle.putString("REWARD_DESCRIPTION", strM79117v);
                bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
                bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
                abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73677y, bundle, 9, false);
                this.f73664D = abstractC23137bM78792a;
                if (abstractC23137bM78792a != null) {
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public boolean m80956A() {
        C23168l c23168l;
        return this.f73661A != null && (c23168l = this.f73669I) != null && c23168l.m79037L() && System.currentTimeMillis() / 1000 > this.f73661A.f71768i;
    }

    /* JADX INFO: renamed from: B */
    public boolean m80957B() {
        return this.f73666F;
    }

    /* JADX INFO: renamed from: C */
    public boolean m80958C() {
        return this.f73665E;
    }

    /* JADX INFO: renamed from: D */
    public boolean m80959D() {
        return (!m80958C() || m80957B() || m80956A()) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m80960E() {
        int i = this.f73661A.f71760a.ubixCreative.ubixTemplateId;
        return i == 9001 || i == 9002;
    }

    /* JADX INFO: renamed from: F */
    public void mo80863F() {
        super.mo78749l(9);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23418h
    /* JADX INFO: renamed from: a */
    public void mo80551a() {
        if (this.f73671K) {
            return;
        }
        this.f73671K = true;
        if (!this.f73667G || this.f73676x == null) {
            return;
        }
        m80926H();
    }

    /* JADX INFO: renamed from: a */
    public void mo78860a(int i) {
        m78701a(this.f73661A, this.f73669I);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: a */
    public void mo78861a(int i, int i2) {
        C23329t.m80212a("onVideoPlayError :" + i2);
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onError(C23353a.m80313b(3, "缓冲超时"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo78862a(int i, long j, long j2) {
        if (j2 > 0) {
            long j3 = this.f71555i == 1 ? 5000L : 0L;
            this.f73662B = j2;
            this.f73663C = j;
            m78699a(this.f73661A, i, j, j2, j3);
            C23168l c23168l = this.f73669I;
            if (c23168l == null || c23168l.m79123y() != 0 || !this.f73671K || this.f73667G || this.f73676x == null) {
                return;
            }
            this.f73667G = true;
            try {
                m80926H();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo78863a(int i, Bundle bundle) {
        super.m78696a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void mo78845a(int i, View view) {
        C23241a c23241a;
        C23241a.a aVar;
        String str;
        super.m78757t();
        m78735d(this.f73661A);
        m78727c(this.f73661A);
        try {
            InterfaceC23410g interfaceC23410g = this.f73676x;
            if (interfaceC23410g != null) {
                interfaceC23410g.onAdExposed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C23157a c23157a = this.f73661A;
        if (c23157a != null && (c23241a = c23157a.f71760a) != null && (aVar = c23241a.ubixCreative) != null && (str = aVar.ubixIcon) != null) {
            m78741e(str);
        }
        m78720b(this.f73664D, this.f73669I);
    }

    /* JADX INFO: renamed from: a */
    public void mo78846a(int i, View view, HashMap<String, String> map) {
        if (this.f71562p) {
            return;
        }
        if (map == null) {
            map = this.f73664D.getClickMap();
            map.put("__CLICK_TRIGGER__", "");
        }
        m78700a(this.f73661A, this.f73664D, this.f73669I, map);
    }

    /* JADX INFO: renamed from: a */
    public void mo80864a(int i, AdError adError) {
        super.mo78729c(adError);
        this.f73665E = false;
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onError(adError);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo80865a(long j) {
        C23241a c23241a;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78705a(c23241a, j);
    }

    /* JADX INFO: renamed from: a */
    public void m80961a(Activity activity) {
        AdError adErrorM80313b;
        C23241a c23241a;
        C23241a.a aVar;
        int i;
        if (activity == null) {
            m80963e(C23353a.m80313b(4, "Activity/Context为空"));
            return;
        }
        this.f73678z = new SoftReference<>(activity);
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null || aVar.ubixVideo == null || this.f73664D == null) {
            activity.finish();
            adErrorM80313b = C23353a.m80313b(9, "内容加载失败");
        } else if (m80957B()) {
            activity.finish();
            adErrorM80313b = C23353a.m80317e(3, "广告重复展示");
        } else if (!m80958C()) {
            activity.finish();
            adErrorM80313b = C23353a.m80318f(5, "内容加载失败");
        } else {
            if (!m80956A()) {
                Bundle bundleM80953m = m80953m(0);
                if (m80960E()) {
                    bundleM80953m.putStringArray("IMAGE_URL", new String[]{this.f73661A.f71760a.ubixCreative.ubixVideo.ubixCoverImage});
                    bundleM80953m.putString("VIDEO_URL", this.f73661A.f71760a.ubixCreative.ubixVideo.ubixUrl);
                    bundleM80953m.putBoolean("AUTO_MUTE", this.f73669I.m79047V());
                } else {
                    bundleM80953m.putStringArray("IMAGE_URL", new String[]{this.f73661A.f71760a.ubixCreative.ubixImage[0].ubixUrl});
                }
                bundleM80953m.putBoolean("IS_VIDEO", m80960E());
                bundleM80953m.putInt("TEMPLATE_ID", 99001);
                if (this.f73669I.m79058b()) {
                    bundleM80953m.putString("AD_SOURCE", this.f73661A.f71760a.ubixCreative.ubixSource);
                }
                C23241a.a.f fVar = this.f73661A.f71760a.ubixCreative.ubixRenderModel;
                if (fVar != null && (i = fVar.ubixRenderMode) != 0) {
                    bundleM80953m.putInt("RENDER_MODE", i);
                    bundleM80953m.putFloat("SCALE_IGNORE_PERCENT", (this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixIngorePercent * 1.0f) / 100.0f);
                    bundleM80953m.putInt("SCALE_HORIZONTAL_MARGIN", this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixHorizontalMargin);
                    bundleM80953m.putInt("SCALE_VERTICAL_MARGIN", this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixVerticalMargin);
                }
                this.f73664D.mo78813a(bundleM80953m);
                this.f73664D.setShowCloseBtnDelay(this.f73669I.m79031F());
                if (C23312c.m79989a(aVar)) {
                    this.f73664D.mo78809a(aVar.ubixAppName, aVar.ubixDownAppVersion, aVar.ubixAppPublisher, aVar.ubixPackageName, aVar.ubixAppLcpNumber, aVar.ubixAppSuitableAge, aVar.ubixAppSize);
                }
                this.f73666F = true;
                return;
            }
            activity.finish();
            adErrorM80313b = C23353a.m80313b(4, "文件已经过期");
        }
        m80963e(adErrorM80313b);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78697a(Message message) {
        int i = message.what;
        if (i != 5) {
            if (i != 6) {
                if (i != 10) {
                    if (i != 11) {
                        return;
                    }
                }
            }
            m80944g((AdError) message.obj);
            return;
        }
        C23157a c23157a = (C23157a) ((List) message.obj).get(0);
        this.f73661A = c23157a;
        c23157a.f71764e = 9;
        m80948i(c23157a);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        super.mo78703a(c23157a, map);
    }

    /* JADX INFO: renamed from: a */
    public void m80962a(InterfaceC23410g interfaceC23410g) {
        this.f73676x = interfaceC23410g;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78711a(HashMap<String, String> map) {
        this.f71569w = map;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23418h
    /* JADX INFO: renamed from: b */
    public void mo80552b() {
        if (this.f73669I.m79123y() == 4 || this.f73669I.m79123y() == 3) {
            this.f73667G = true;
        }
        if (!this.f73667G || this.f73676x == null) {
            return;
        }
        m80926H();
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: b */
    public void mo78850b(int i) {
        C23157a c23157a;
        C23241a c23241a;
        C23241a.a aVar;
        Context context = this.f73677y;
        if (context == null || (c23157a = this.f73661A) == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return;
        }
        C23315f.m80071a(context, aVar.ubixIntroduceLink, 0, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: b */
    public void mo78864b(int i, int i2) {
        if (i2 == 0 && this.f73670J && this.f73678z.get() != null) {
            this.f73678z.get().finish();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo80869b(HashMap<String, String> map) {
        C23241a c23241a;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78706a(c23241a, map);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        if (this.f71555i != 9) {
            super.mo78726b(c23157a, map);
        }
        if (this.f71555i == 9) {
            super.mo78726b(this.f73661A, map);
            AbstractC23137b abstractC23137b = this.f73664D;
            if (abstractC23137b != null && C23158b.f71806y == 1 && abstractC23137b.m78821i()) {
                this.f73664D.mo78808a(this.f73669I.m79098n(), this.f73669I.m79095m());
            }
            C23157a c23157a2 = this.f73661A;
            if (c23157a2.f71772m) {
                map.put("__AUCTION_PRICE__", c23157a2.f71771l);
            }
            m78707a(this.f73661A.f71760a, map, 201);
            map.put("__MULTI_CLICK_KEY__", "TURE");
            try {
                InterfaceC23410g interfaceC23410g = this.f73676x;
                if (interfaceC23410g != null) {
                    interfaceC23410g.onVideoClicked();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            m80940d(this.f73661A, map);
        }
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: c */
    public void mo78865c(int i) {
        InterfaceC23410g interfaceC23410g;
        this.f73668H = true;
        m78748l();
        C23157a c23157a = this.f73661A;
        C23241a c23241a = c23157a.f71760a;
        long j = this.f73663C;
        long j2 = this.f73662B;
        m78722b(c23241a, m78689a(c23157a, j, j2, j2));
        m80928J();
        if (!m80960E() || (interfaceC23410g = this.f73676x) == null) {
            return;
        }
        interfaceC23410g.onVideoPlayCompleted();
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23418h
    /* JADX INFO: renamed from: c */
    public boolean mo80553c() {
        return this.f73667G;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: d */
    public void mo78734d() {
        super.mo78734d();
        try {
            ViewGroup viewGroup = (ViewGroup) this.f73664D.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f73664D);
            }
            this.f73664D.mo78818f();
            this.f73664D = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo78852e(int i) {
        InterfaceC23410g interfaceC23410g;
        SoftReference<Activity> softReference;
        if (!this.f73669I.m79043R() && ((!this.f73667G || !this.f73671K) && !this.f73668H && (softReference = this.f73678z) != null && softReference.get() != null && !this.f73678z.get().isFinishing())) {
            Bundle bundleM80953m = m80953m(1);
            C23312c.m79997b(this.f73678z.get(), bundleM80953m, new c(bundleM80953m));
            return;
        }
        if (this.f73669I.m79043R()) {
            interfaceC23410g = this.f73676x;
            if (interfaceC23410g == null) {
                return;
            }
        } else {
            if (this.f73667G) {
                InterfaceC23410g interfaceC23410g2 = this.f73676x;
                if (interfaceC23410g2 != null) {
                    interfaceC23410g2.onAdClosed();
                    this.f73676x = null;
                    return;
                }
                return;
            }
            if (!this.f71562p) {
                m80928J();
                return;
            } else {
                interfaceC23410g = this.f73676x;
                if (interfaceC23410g == null) {
                    return;
                }
            }
        }
        interfaceC23410g.onAdClosed();
        this.f73676x = null;
    }

    /* JADX INFO: renamed from: e */
    public void m80963e(AdError adError) {
        super.m78736d(adError);
        InterfaceC23410g interfaceC23410g = this.f73676x;
        if (interfaceC23410g != null) {
            interfaceC23410g.onError(adError);
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo78853f(int i) {
        C23157a c23157a;
        C23241a c23241a;
        C23241a.a aVar;
        Context context = this.f73677y;
        if (context == null || (c23157a = this.f73661A) == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return;
        }
        C23315f.m80071a(context, aVar.ubixPermissionLink, 0, this.f71550d, null);
    }

    /* JADX INFO: renamed from: f */
    public void mo80871f(String str) {
        if (TextUtils.isEmpty(str)) {
            mo78723b(C23353a.m80320h(10, "竞价广告体为空或解析异常，请检查传入的参数是否正确"));
        } else {
            m78737d(str);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: g */
    public void mo78866g(int i) {
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: g */
    public boolean mo78744g(C23157a c23157a) {
        C23241a.a.b bVar;
        C23241a.a aVar = c23157a.f71760a.ubixCreative;
        int i = aVar.ubixTemplateId;
        if (i == 9001 || i == 9002) {
            C23241a.a.j jVar = aVar.ubixVideo;
            return (jVar == null || TextUtils.isEmpty(jVar.ubixCoverImage) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixVideo.ubixUrl) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixIcon) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixTitle)) ? false : true;
        }
        if (i != 9003 && i != 9004) {
            return false;
        }
        C23241a.a.b[] bVarArr = aVar.ubixImage;
        return (bVarArr == null || bVarArr.length <= 0 || (bVar = bVarArr[0]) == null || TextUtils.isEmpty(bVar.ubixUrl) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixIcon) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixTitle)) ? false : true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: h */
    public void mo78867h(int i) {
        InterfaceC23410g interfaceC23410g;
        if (!m80960E() || (interfaceC23410g = this.f73676x) == null) {
            return;
        }
        interfaceC23410g.onVideoPlayStarted();
    }

    /* JADX INFO: renamed from: i */
    public void mo78854i(int i) {
        C23157a c23157a;
        C23241a c23241a;
        C23241a.a aVar;
        Context context = this.f73677y;
        if (context == null || (c23157a = this.f73661A) == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return;
        }
        C23315f.m80071a(context, aVar.ubixPrivacyLink, 0, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: j */
    public void mo78868j(int i) {
    }

    /* JADX INFO: renamed from: k */
    public boolean m80964k(C23157a c23157a) {
        m80935b(c23157a.f71760a.ubixCreative.ubixVideo.ubixUrl, true);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void mo80873n(int i) {
        this.f73665E = true;
        super.mo78755r();
        super.m78753p();
        try {
            InterfaceC23410g interfaceC23410g = this.f73676x;
            if (interfaceC23410g != null) {
                interfaceC23410g.onAdLoadSucceed();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (m80960E()) {
            m80964k(this.f73661A);
        } else {
            m80925G();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: s */
    public void mo78756s() {
        super.mo78756s();
    }

    /* JADX INFO: renamed from: u */
    public String mo80875u() {
        return m78746k(9);
    }

    /* JADX INFO: renamed from: v */
    public ParamsReview mo80876v() {
        return super.m78688a(this.f73661A.f71760a);
    }

    /* JADX INFO: renamed from: w */
    public long mo80877w() {
        return super.m78738e(this.f73661A);
    }

    /* JADX INFO: renamed from: x */
    public String mo80878x() {
        return this.f71557k;
    }

    /* JADX INFO: renamed from: y */
    public View m80965y() {
        return this.f73664D;
    }
}
