package com.anythink.core.common.inner.p136ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.C4463a;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.C4536b;
import com.anythink.core.common.inner.mixad.C4706a;
import com.anythink.core.common.inner.mixad.p130c.C4717b;
import com.anythink.core.common.inner.mixad.p130c.p131a.C4716a;
import com.anythink.core.common.inner.p124b.C4690a;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.inner.p127e.AbstractC4704d;
import com.anythink.core.common.inner.p127e.C4702b;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p136ui.p141d.C4786a;
import com.anythink.core.common.p114a.C4535o;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4635bg;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4841e;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g;
import com.anythink.core.common.p191u.C5155c;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.accs.net.JobHeartBeatMgt;

/* JADX INFO: loaded from: classes2.dex */
public class BaseATActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static final String f14059a = "BaseATActivity";

    /* JADX INFO: renamed from: b */
    boolean f14060b;

    /* JADX INFO: renamed from: c */
    AbstractC4635bg f14061c;

    /* JADX INFO: renamed from: j */
    AbstractC4704d f14068j;

    /* JADX INFO: renamed from: l */
    private BaseScreenATView f14070l;

    /* JADX INFO: renamed from: m */
    private C4682x f14071m;

    /* JADX INFO: renamed from: n */
    private AbstractC4681w f14072n;

    /* JADX INFO: renamed from: o */
    private String f14073o;

    /* JADX INFO: renamed from: p */
    private C4702b.b f14074p;

    /* JADX INFO: renamed from: q */
    private String f14075q;

    /* JADX INFO: renamed from: r */
    private int f14076r;

    /* JADX INFO: renamed from: s */
    private int f14077s;

    /* JADX INFO: renamed from: t */
    private boolean f14078t;

    /* JADX INFO: renamed from: u */
    private boolean f14079u;

    /* JADX INFO: renamed from: v */
    private boolean f14080v;

    /* JADX INFO: renamed from: w */
    private boolean f14081w;

    /* JADX INFO: renamed from: x */
    private boolean f14082x;

    /* JADX INFO: renamed from: d */
    long f14062d = 0;

    /* JADX INFO: renamed from: e */
    long f14063e = 0;

    /* JADX INFO: renamed from: f */
    float f14064f = 0.0f;

    /* JADX INFO: renamed from: g */
    boolean f14065g = false;

    /* JADX INFO: renamed from: h */
    boolean f14066h = false;

    /* JADX INFO: renamed from: i */
    C4536b.a f14067i = new C4536b.a() { // from class: com.anythink.core.common.inner.ui.BaseATActivity.1
        @Override // com.anythink.core.common.C4536b.a
        /* JADX INFO: renamed from: a */
        public final void mo7934a(Object obj) {
            if (!(obj instanceof AbstractC4635bg) || BaseATActivity.this.f14072n == null) {
                return;
            }
            AbstractC4635bg abstractC4635bg = (AbstractC4635bg) obj;
            if (abstractC4635bg.m9236b().m10525t().equals(BaseATActivity.this.f14072n.m10525t())) {
                BaseATActivity baseATActivity = BaseATActivity.this;
                if (baseATActivity.f14060b) {
                    return;
                }
                baseATActivity.f14061c = abstractC4635bg;
            }
        }
    };

    /* JADX INFO: renamed from: k */
    boolean f14069k = false;

    /* JADX INFO: renamed from: a */
    public static void m11036a(Activity activity, C4472c c4472c) {
        Intent intent = new Intent();
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (activity == null || activity.isFinishing()) {
            Log.i("anythink_BaseATActivity", "Activity is null");
        } else {
            contextM8317g = activity;
        }
        boolean zM11037a = m11037a(c4472c.f10441a, c4472c.f10448h);
        if (c4472c.f10445e == 2) {
            if (zM11037a || c4472c.f10450j) {
                intent.setClass(contextM8317g, ATLandscapeTranslucentActivity.class);
            } else {
                intent.setClass(contextM8317g, ATLandscapeActivity.class);
            }
        } else if (zM11037a || c4472c.f10450j) {
            intent.setClass(contextM8317g, ATPortraitTranslucentActivity.class);
        } else {
            intent.setClass(contextM8317g, ATPortraitActivity.class);
        }
        intent.putExtra(C4463a.a.f10389d, c4472c.f10444d);
        C4786a.m11209a().m11211a(c4472c.f10444d, c4472c);
        if (!(contextM8317g instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            contextM8317g.startActivity(intent);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            activity.overridePendingTransition(0, 0);
        } catch (Throwable th) {
            C4702b.b bVarM10891a = C4702b.m10890a().m10891a(c4472c.f10444d);
            if (bVarM10891a != null) {
                bVarM10891a.mo10898a(C4691b.m10863a(C4691b.f13847b, th.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11035a() {
        Intent intent = getIntent();
        try {
            if (intent != null) {
                this.f14073o = intent.getStringExtra(C4463a.a.f10389d);
                C4472c c4472cM11210a = C4786a.m11209a().m11210a(this.f14073o);
                if (c4472cM11210a != null) {
                    this.f14075q = c4472cM11210a.f10442b;
                    this.f14076r = c4472cM11210a.f10441a;
                    this.f14072n = c4472cM11210a.f10443c;
                    this.f14071m = c4472cM11210a.f10448h;
                }
                this.f14081w = m11037a(this.f14076r, this.f14071m);
                return;
            }
            Log.e("anythink", f14059a + " Intent is null.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11037a(int i, C4682x c4682x) {
        AbstractC4683y abstractC4683y;
        if (c4682x == null || (abstractC4683y = c4682x.f13661t) == null || i != 3) {
            return false;
        }
        return TextUtils.equals("2", abstractC4683y.m10809u());
    }

    /* JADX INFO: renamed from: a */
    private BaseScreenATView m11033a(C4716a c4716a, BaseAd baseAd) {
        int i = this.f14076r;
        if ((i == 1 || i == 3) && baseAd != null) {
            boolean z = this.f14081w;
            if (c4716a != null) {
                Object objMo10993a = new C4717b(new C4716a.a().m10979a(c4716a).m10975a(this).m10982a(z).m10981a(this.f14075q).m10974a(this.f14077s).m10983a()).mo10993a();
                if (objMo10993a instanceof BaseScreenATView) {
                    this.f14082x = objMo10993a instanceof InterfaceC4841e;
                    return (BaseScreenATView) objMo10993a;
                }
            }
        }
        return null;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C4569s.m8182b().m8317g() == null) {
            C4569s.m8182b().m8254a(getApplicationContext());
        }
        mo11045a(bundle);
        m11044d();
        try {
            InterfaceC4837a.a aVarM10922b = C4706a.m10917a().m10922b(this.f14073o);
            if (aVarM10922b != null) {
                aVarM10922b.mo11512a(this);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11039b() {
        InterfaceC4837a.a aVarM10922b = C4706a.m10917a().m10922b(this.f14073o);
        if (aVarM10922b != null) {
            aVarM10922b.mo11512a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo11045a(Bundle bundle) {
        BaseAd baseAdMo10997a;
        BaseScreenATView baseScreenATView;
        if (this instanceof ATLandscapeActivity) {
            this.f14077s = 2;
        } else {
            this.f14077s = 1;
        }
        Intent intent = getIntent();
        try {
            if (intent != null) {
                this.f14073o = intent.getStringExtra(C4463a.a.f10389d);
                C4472c c4472cM11210a = C4786a.m11209a().m11210a(this.f14073o);
                if (c4472cM11210a != null) {
                    this.f14075q = c4472cM11210a.f10442b;
                    this.f14076r = c4472cM11210a.f10441a;
                    this.f14072n = c4472cM11210a.f10443c;
                    this.f14071m = c4472cM11210a.f10448h;
                }
                this.f14081w = m11037a(this.f14076r, this.f14071m);
            } else {
                Log.e("anythink", f14059a + " Intent is null.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f14074p = C4702b.m10890a().m10891a(this.f14073o);
        C4682x c4682x = this.f14071m;
        if (c4682x == null || c4682x.f13661t == null) {
            StringBuilder sb = new StringBuilder();
            String str = f14059a;
            sb.append(str);
            sb.append("Start Screen Ad Error.");
            Log.e("anythink", sb.toString());
            try {
                C4702b.b bVar = this.f14074p;
                if (bVar != null) {
                    bVar.mo10898a(C4691b.m10863a(C4691b.f13856k, str + "Start FullScreen Ad Error."));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            m11041c();
            return;
        }
        if (this.f14072n == null) {
            StringBuilder sb2 = new StringBuilder();
            String str2 = f14059a;
            sb2.append(str2);
            sb2.append(" onCreate: OfferAd = null");
            Log.e("anythink", sb2.toString());
            try {
                C4702b.b bVar2 = this.f14074p;
                if (bVar2 != null) {
                    bVar2.mo10898a(C4691b.m10863a(C4691b.f13856k, str2 + " onCreate: OfferAd = null"));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            m11041c();
            return;
        }
        C4536b.m7930a().m7932a("1", this.f14067i);
        C4716a c4716aM10918a = C4706a.m10917a().m10918a(this.f14073o);
        if (c4716aM10918a == null || c4716aM10918a.m10959a() == null) {
            baseAdMo10997a = null;
        } else {
            ATNativeAdInfo aTNativeAdInfoM10959a = c4716aM10918a.m10959a();
            if (aTNativeAdInfoM10959a instanceof InterfaceC4843g) {
                baseAdMo10997a = ((InterfaceC4843g) aTNativeAdInfoM10959a).mo10997a();
                this.f14069k = true;
            }
        }
        int i = this.f14076r;
        if ((i == 1 || i == 3) && baseAdMo10997a != null) {
            boolean z = this.f14081w;
            if (c4716aM10918a != null) {
                Object objMo10993a = new C4717b(new C4716a.a().m10979a(c4716aM10918a).m10975a(this).m10982a(z).m10981a(this.f14075q).m10974a(this.f14077s).m10983a()).mo10993a();
                if (objMo10993a instanceof BaseScreenATView) {
                    this.f14082x = objMo10993a instanceof InterfaceC4841e;
                    baseScreenATView = (BaseScreenATView) objMo10993a;
                } else {
                    baseScreenATView = null;
                }
            }
        }
        this.f14070l = baseScreenATView;
        if (baseScreenATView == null) {
            C4702b.b bVar3 = this.f14074p;
            if (bVar3 != null) {
                bVar3.mo10898a(C4691b.m10863a(C4691b.f13856k, "mScreenAdView is null."));
                return;
            }
            return;
        }
        if (this.f14082x || this.f14081w) {
            setContentView(baseScreenATView);
        } else {
            ViewGroup customAdContainer = baseAdMo10997a != null ? baseAdMo10997a.getCustomAdContainer() : null;
            if (customAdContainer != null) {
                customAdContainer.addView(this.f14070l);
                C5180ak.m14359a((View) customAdContainer);
                setContentView(customAdContainer);
                this.f14070l.handleFullScreenClick(customAdContainer);
            } else {
                setContentView(this.f14070l);
            }
        }
        C47322 c47322 = new C47322();
        this.f14068j = c47322;
        this.f14070l.setListener(c47322);
        if (bundle != null) {
            this.f14078t = bundle.getBoolean(C4463a.a.f10391f);
            this.f14079u = bundle.getBoolean(C4463a.a.f10392g);
            this.f14080v = bundle.getBoolean(C4463a.a.f10395j);
            this.f14062d = bundle.getLong(C4463a.a.f10397l);
            this.f14063e = bundle.getLong(C4463a.a.f10398m);
            this.f14064f = bundle.getFloat(C4463a.a.f10399n);
            this.f14065g = bundle.getBoolean(C4463a.a.f10393h, false);
            this.f14066h = bundle.getBoolean(C4463a.a.f10400o, false);
        }
        this.f14070l.setIsShowEndCard(this.f14078t);
        this.f14070l.setHasReward(this.f14080v);
        if (bundle != null) {
            this.f14070l.setVideoMute(this.f14079u);
            this.f14070l.setShowBannerTime(this.f14062d);
            this.f14070l.setHideBannerTime(this.f14063e);
        }
        try {
            this.f14070l.init();
        } catch (Throwable th3) {
            th3.printStackTrace();
            try {
                C4702b.b bVar4 = this.f14074p;
                if (bVar4 != null) {
                    bVar4.mo10898a(C4691b.m10863a(C4691b.f13856k, C5202p.m14647a(th3.getStackTrace())));
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            m11041c();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11040b(Bundle bundle) {
        if (bundle != null) {
            this.f14078t = bundle.getBoolean(C4463a.a.f10391f);
            this.f14079u = bundle.getBoolean(C4463a.a.f10392g);
            this.f14080v = bundle.getBoolean(C4463a.a.f10395j);
            this.f14062d = bundle.getLong(C4463a.a.f10397l);
            this.f14063e = bundle.getLong(C4463a.a.f10398m);
            this.f14064f = bundle.getFloat(C4463a.a.f10399n);
            this.f14065g = bundle.getBoolean(C4463a.a.f10393h, false);
            this.f14066h = bundle.getBoolean(C4463a.a.f10400o, false);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseATActivity$2 */
    public class C47322 extends AbstractC4704d {
        @Override // com.anythink.core.common.inner.p127e.AbstractC4704d
        /* JADX INFO: renamed from: f */
        public final void mo10907f() {
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4704d
        /* JADX INFO: renamed from: g */
        public final void mo10908g() {
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4704d
        /* JADX INFO: renamed from: h */
        public final void mo10909h() {
        }

        public C47322() {
        }

        @Override // com.anythink.core.common.inner.p127e.AbstractC4704d
        /* JADX INFO: renamed from: i */
        public final String mo10910i() {
            return "";
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: a */
        public final void mo10899a(C4705e c4705e) {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10899a(c4705e);
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: a */
        public final void mo10898a(C4690a c4690a) {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10898a(c4690a);
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: a */
        public final void mo10896a() {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10896a();
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: b */
        public final void mo10901b() {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10901b();
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: c */
        public final void mo10903c() {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10903c();
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: d */
        public final void mo10904d() {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.m10897a(m10905e());
                BaseATActivity.this.f14074p.mo10904d();
            }
            BaseATActivity.this.m11041c();
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: b */
        public final void mo10902b(C4705e c4705e) {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10902b(c4705e);
            }
        }

        @Override // com.anythink.core.common.inner.p127e.C4702b.b
        /* JADX INFO: renamed from: a */
        public final void mo10900a(boolean z) {
            if (BaseATActivity.this.f14074p != null) {
                BaseATActivity.this.f14074p.mo10900a(z);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11042c(Bundle bundle) {
        C47322 c47322 = new C47322();
        this.f14068j = c47322;
        this.f14070l.setListener(c47322);
        if (bundle != null) {
            this.f14078t = bundle.getBoolean(C4463a.a.f10391f);
            this.f14079u = bundle.getBoolean(C4463a.a.f10392g);
            this.f14080v = bundle.getBoolean(C4463a.a.f10395j);
            this.f14062d = bundle.getLong(C4463a.a.f10397l);
            this.f14063e = bundle.getLong(C4463a.a.f10398m);
            this.f14064f = bundle.getFloat(C4463a.a.f10399n);
            this.f14065g = bundle.getBoolean(C4463a.a.f10393h, false);
            this.f14066h = bundle.getBoolean(C4463a.a.f10400o, false);
        }
        this.f14070l.setIsShowEndCard(this.f14078t);
        this.f14070l.setHasReward(this.f14080v);
        if (bundle != null) {
            this.f14070l.setVideoMute(this.f14079u);
            this.f14070l.setShowBannerTime(this.f14062d);
            this.f14070l.setHideBannerTime(this.f14063e);
        }
        try {
            this.f14070l.init();
        } catch (Throwable th) {
            th.printStackTrace();
            try {
                C4702b.b bVar = this.f14074p;
                if (bVar != null) {
                    bVar.mo10898a(C4691b.m10863a(C4691b.f13856k, C5202p.m14647a(th.getStackTrace())));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            m11041c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m11041c() {
        try {
            finish();
            overridePendingTransition(0, 0);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        BaseScreenATView baseScreenATView = this.f14070l;
        if (baseScreenATView != null) {
            if (baseScreenATView.isShowEndCard()) {
                bundle.putBoolean(C4463a.a.f10391f, true);
            }
            bundle.putBoolean(C4463a.a.f10392g, this.f14070l.isVideoMute());
            bundle.putBoolean(C4463a.a.f10395j, this.f14070l.hasReward());
            bundle.putLong(C4463a.a.f10397l, this.f14070l.getShowBannerTime());
            bundle.putLong(C4463a.a.f10398m, this.f14070l.getHideBannerTime());
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                super.onResume();
            } catch (Throwable unused) {
                m11041c();
            }
        } else {
            super.onResume();
        }
        m11044d();
        this.f14060b = true;
        if (this.f14061c != null) {
            this.f14061c = null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            m11044d();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f14060b = false;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f14061c = null;
        this.f14068j = null;
        C4536b.m7930a().m7933b("1", this.f14067i);
        BaseScreenATView baseScreenATView = this.f14070l;
        if (baseScreenATView != null) {
            baseScreenATView.removeAllViews();
            this.f14070l.destroy();
            this.f14070l = null;
        }
        AbstractC4681w abstractC4681w = this.f14072n;
        if (abstractC4681w != null && abstractC4681w.m10532w() && !this.f14072n.mo10451E()) {
            C4535o.m7915a().m7928b();
        }
        if (this.f14071m != null) {
            C5155c.m14022a().m14023a(this.f14071m.f13647f + this.f14071m.f13646e);
        }
        if (!TextUtils.isEmpty(this.f14073o)) {
            C4702b.m10890a().m10893b(this.f14073o);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setTheme(C5202p.m14641a(this, "myoffer_half_screen_fit_by_o", "style"));
        } else {
            super.setTheme(i);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        BaseScreenATView baseScreenATView = this.f14070l;
        if (baseScreenATView != null) {
            baseScreenATView.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: renamed from: a */
    private BaseScreenATView m11034a(C4716a c4716a, boolean z) {
        if (c4716a == null) {
            return null;
        }
        Object objMo10993a = new C4717b(new C4716a.a().m10979a(c4716a).m10975a(this).m10982a(z).m10981a(this.f14075q).m10974a(this.f14077s).m10983a()).mo10993a();
        if (!(objMo10993a instanceof BaseScreenATView)) {
            return null;
        }
        this.f14082x = objMo10993a instanceof InterfaceC4841e;
        return (BaseScreenATView) objMo10993a;
    }

    /* JADX INFO: renamed from: d */
    private void m11044d() {
        try {
            if (this.f14069k) {
                if (!ATSDKGlobalSetting.isHideNavAndStatusBar) {
                    return;
                }
            } else {
                AbstractC4681w abstractC4681w = this.f14072n;
                if (abstractC4681w == null || abstractC4681w.m10490g() == null || this.f14072n.m10490g().m10703ad() != 1) {
                    return;
                }
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.systemUiVisibility = JobHeartBeatMgt.HB_JOB_ID;
            window.setAttributes(attributes);
            window.addFlags(1024);
        } catch (Throwable unused) {
        }
    }
}
