package com.smartdigimkt.sdk.basead.p1406ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.anythink.core.basead.C4463a;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1297b3.RunnableC17557x;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1308d0.C17636i;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18072a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1354k2.C18145a;
import com.smartdigimkt.p1359l1.AbstractC18165b;
import com.smartdigimkt.p1359l1.AbstractC18167d;
import com.smartdigimkt.p1359l1.C18166c;
import com.smartdigimkt.p1396r1.C18692p;
import com.smartdigimkt.p1396r1.C18699q;
import com.smartdigimkt.p1417u3.C19022a;
import com.smartdigimkt.p1417u3.RunnableC19028g;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1419v.C19053d;
import com.smartdigimkt.p1419v.RunnableC19047a;
import com.smartdigimkt.p1419v.RunnableC19049b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewBaseScreenATView;
import com.taobao.accs.net.JobHeartBeatMgt;

/* JADX INFO: loaded from: classes6.dex */
public class BaseATActivity extends Activity {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f69010y = 0;

    /* JADX INFO: renamed from: a */
    public BaseScreenATView f69011a;

    /* JADX INFO: renamed from: b */
    public C18016a f69012b;

    /* JADX INFO: renamed from: c */
    public AbstractC18074c f69013c;

    /* JADX INFO: renamed from: d */
    public String f69014d;

    /* JADX INFO: renamed from: e */
    public AbstractC18167d f69015e;

    /* JADX INFO: renamed from: f */
    public String f69016f;

    /* JADX INFO: renamed from: g */
    public int f69017g;

    /* JADX INFO: renamed from: h */
    public int f69018h;

    /* JADX INFO: renamed from: i */
    public boolean f69019i;

    /* JADX INFO: renamed from: j */
    public boolean f69020j;

    /* JADX INFO: renamed from: k */
    public boolean f69021k;

    /* JADX INFO: renamed from: l */
    public boolean f69022l;

    /* JADX INFO: renamed from: m */
    public boolean f69023m;

    /* JADX INFO: renamed from: n */
    public C17636i f69024n;

    /* JADX INFO: renamed from: o */
    public long f69025o = 0;

    /* JADX INFO: renamed from: p */
    public long f69026p = 0;

    /* JADX INFO: renamed from: q */
    public float f69027q = 0.0f;

    /* JADX INFO: renamed from: r */
    public boolean f69028r = false;

    /* JADX INFO: renamed from: s */
    public boolean f69029s = false;

    /* JADX INFO: renamed from: t */
    public final C18692p f69030t = new C18692p(this);

    /* JADX INFO: renamed from: u */
    public C18699q f69031u;

    /* JADX INFO: renamed from: v */
    public long f69032v;

    /* JADX INFO: renamed from: w */
    public long f69033w;

    /* JADX INFO: renamed from: x */
    public long f69034x;

    /* JADX INFO: renamed from: a */
    public static void m77716a(Activity activity, C18072a c18072a) {
        AbstractC18075d abstractC18075d;
        Intent intent = new Intent();
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (activity == null || activity.isFinishing()) {
            Log.i("BaseATActivity", "Activity is null");
        } else {
            contextM78225d = activity;
        }
        int i = c18072a.f66730a;
        C18016a c18016a = c18072a.f66735f;
        boolean zEquals = (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || i != 3) ? false : TextUtils.equals("2", abstractC18075d.f66937w);
        if (c18072a.f66734e == 2) {
            if (zEquals) {
                intent.setClass(contextM78225d, ATLandscapeTranslucentActivity.class);
            } else {
                intent.setClass(contextM78225d, ATLandscapeActivity.class);
            }
        } else if (zEquals) {
            intent.setClass(contextM78225d, ATPortraitTranslucentActivity.class);
        } else {
            intent.setClass(contextM78225d, ATPortraitActivity.class);
        }
        intent.putExtra(C4463a.a.f10389d, c18072a.f66733d);
        C18145a c18145aM77236a = C18145a.m77236a();
        String str = c18072a.f66733d;
        c18145aM77236a.getClass();
        if (!TextUtils.isEmpty(str)) {
            c18145aM77236a.f67432a.put(str, c18072a);
        }
        if (!(contextM78225d instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            contextM78225d.startActivity(intent);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            activity.overridePendingTransition(0, 0);
        } catch (Throwable th) {
            AbstractC18167d abstractC18167d = (AbstractC18167d) AbstractC18165b.f67549a.f67555a.get(c18072a.f66733d);
            if (abstractC18167d != null) {
                abstractC18167d.mo77011a(new C17633f(C4691b.f13847b, th.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77719b() {
        AbstractC18075d abstractC18075d;
        try {
            AbstractC18074c abstractC18074c = this.f69013c;
            if (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null || abstractC18075d.f66821I1 != 1) {
                return;
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.systemUiVisibility = JobHeartBeatMgt.HB_JOB_ID;
            window.setAttributes(attributes);
            window.addFlags(1024);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        BaseScreenATView baseScreenATView = this.f69011a;
        if (baseScreenATView != null) {
            baseScreenATView.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01dc  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        BaseScreenATView wTWebViewBaseScreenATView;
        AbstractC18075d abstractC18075d;
        super.onCreate(bundle);
        if (C19229g.m78213f().m78225d() == null) {
            C19229g.m78213f().m78215a(getApplicationContext());
        }
        if (this instanceof ATLandscapeActivity) {
            this.f69018h = 2;
        } else {
            this.f69018h = 1;
        }
        Intent intent = getIntent();
        BaseScreenATView baseScreenATView = null;
        try {
            if (intent != null) {
                this.f69014d = intent.getStringExtra(C4463a.a.f10389d);
                C18145a c18145aM77236a = C18145a.m77236a();
                String str = this.f69014d;
                c18145aM77236a.getClass();
                C18072a c18072a = !TextUtils.isEmpty(str) ? (C18072a) c18145aM77236a.f67432a.remove(str) : null;
                if (c18072a != null) {
                    this.f69016f = c18072a.f66731b;
                    this.f69017g = c18072a.f66730a;
                    this.f69013c = c18072a.f66732c;
                    this.f69012b = c18072a.f66735f;
                }
                int i = this.f69017g;
                C18016a c18016a = this.f69012b;
                this.f69022l = (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || i != 3) ? false : TextUtils.equals("2", abstractC18075d.f66937w);
            } else {
                Log.e("sdm", "BaseATActivity Intent is null.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f69015e = (AbstractC18167d) AbstractC18165b.f67549a.f67555a.get(this.f69014d);
        m77718a("1", 0L);
        C18016a c18016a2 = this.f69012b;
        if (c18016a2 == null || c18016a2.f66605r == null) {
            Log.e("sdm", "BaseATActivityStart Screen Ad Error.");
            try {
                AbstractC18167d abstractC18167d = this.f69015e;
                if (abstractC18167d != null) {
                    abstractC18167d.mo77011a(new C17633f(C4691b.f13856k, "BaseATActivityStart FullScreen Ad Error."));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            m77717a();
        } else if (this.f69013c == null) {
            Log.e("sdm", "BaseATActivity onCreate: OfferAd = null");
            try {
                AbstractC18167d abstractC18167d2 = this.f69015e;
                if (abstractC18167d2 != null) {
                    abstractC18167d2.mo77011a(new C17633f(C4691b.f13856k, "BaseATActivity onCreate: OfferAd = null"));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            m77717a();
        } else {
            C19053d c19053dM77965a = C19053d.m77965a();
            C18692p c18692p = this.f69030t;
            synchronized (c19053dM77965a) {
                if (!TextUtils.isEmpty("1") && c18692p != null) {
                    C19202e.m78157a().m78165c(new RunnableC19047a(c19053dM77965a, c18692p));
                }
            }
            int i2 = this.f69017g;
            if (i2 != 1) {
                if (i2 != 3) {
                    wTWebViewBaseScreenATView = new FullScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h);
                } else if (this.f69013c.m77080d() != 3) {
                    wTWebViewBaseScreenATView = !this.f69022l ? (this.f69012b.f66605r.f66917p0 == 1 && this.f69018h == 1) ? new LetterHalfScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h) : new HalfScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h) : (this.f69012b.f66605r.f66917p0 == 1 && this.f69018h == 1) ? new LetterFullScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h) : new FullScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h);
                } else if (AbstractC19283s.m78389b(this.f69013c)) {
                    wTWebViewBaseScreenATView = new WTWebViewBaseScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h);
                } else {
                    if (this.f69013c.f66791w.f66948z1 != 1) {
                        AbstractC18167d abstractC18167d3 = this.f69015e;
                        if (abstractC18167d3 != null) {
                            abstractC18167d3.mo77011a(new C17633f(C4691b.f13865t, C4691b.f13843ad));
                        }
                        m77717a();
                        this.f69011a = baseScreenATView;
                        if (baseScreenATView != null) {
                            setContentView(baseScreenATView);
                            C18699q c18699q = new C18699q(this);
                            this.f69031u = c18699q;
                            this.f69011a.setListener(c18699q);
                            if (bundle != null) {
                                this.f69019i = bundle.getBoolean(C4463a.a.f10391f);
                                this.f69020j = bundle.getBoolean(C4463a.a.f10392g);
                                this.f69021k = bundle.getBoolean(C4463a.a.f10395j);
                                this.f69025o = bundle.getLong(C4463a.a.f10397l);
                                this.f69026p = bundle.getLong(C4463a.a.f10398m);
                                this.f69027q = bundle.getFloat(C4463a.a.f10399n);
                                this.f69028r = bundle.getBoolean(C4463a.a.f10393h, false);
                                this.f69029s = bundle.getBoolean(C4463a.a.f10400o, false);
                            }
                            this.f69011a.setIsShowEndCard(this.f69019i);
                            this.f69011a.setHasReward(this.f69021k);
                            if (bundle != null) {
                                this.f69011a.setVideoMute(this.f69020j);
                                this.f69011a.setShowBannerTime(this.f69025o);
                                this.f69011a.setHideBannerTime(this.f69026p);
                                this.f69011a.setCloseButtonScaleFactor(this.f69027q);
                                this.f69011a.setHasPerformClick(this.f69028r);
                                this.f69011a.setShowingEndCardAfterVideoPlay(this.f69029s);
                            }
                            try {
                                this.f69011a.init();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                                try {
                                    AbstractC18167d abstractC18167d4 = this.f69015e;
                                    if (abstractC18167d4 != null) {
                                        abstractC18167d4.mo77011a(new C17633f(C4691b.f13856k, AbstractC19247k.m78327a(th3.getStackTrace())));
                                    }
                                } catch (Throwable th4) {
                                    th4.printStackTrace();
                                }
                                m77717a();
                            }
                        }
                    }
                    if (!this.f69022l) {
                    }
                }
                baseScreenATView = wTWebViewBaseScreenATView;
                this.f69011a = baseScreenATView;
                if (baseScreenATView != null) {
                }
            } else if (this.f69013c.m77080d() == 3) {
                if (AbstractC19283s.m78389b(this.f69013c)) {
                    wTWebViewBaseScreenATView = new WTWebViewBaseScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h);
                    baseScreenATView = wTWebViewBaseScreenATView;
                    this.f69011a = baseScreenATView;
                    if (baseScreenATView != null) {
                    }
                } else {
                    if (this.f69013c.f66791w.f66948z1 != 1) {
                        AbstractC18167d abstractC18167d5 = this.f69015e;
                        if (abstractC18167d5 != null) {
                            abstractC18167d5.mo77011a(new C17633f(C4691b.f13865t, C4691b.f13843ad));
                        }
                        m77717a();
                        this.f69011a = baseScreenATView;
                        if (baseScreenATView != null) {
                        }
                    }
                    wTWebViewBaseScreenATView = new FullScreenATView(this, this.f69012b, this.f69013c, this.f69016f, this.f69017g, this.f69018h);
                    baseScreenATView = wTWebViewBaseScreenATView;
                    this.f69011a = baseScreenATView;
                    if (baseScreenATView != null) {
                    }
                }
            }
        }
        m77719b();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C18166c c18166c;
        this.f69024n = null;
        this.f69031u = null;
        C19053d c19053dM77965a = C19053d.m77965a();
        C18692p c18692p = this.f69030t;
        synchronized (c19053dM77965a) {
            if (!TextUtils.isEmpty("1") && c18692p != null) {
                C19202e.m78157a().m78165c(new RunnableC19049b(c19053dM77965a, c18692p));
            }
        }
        BaseScreenATView baseScreenATView = this.f69011a;
        if (baseScreenATView != null) {
            baseScreenATView.removeAllViews();
            this.f69011a.mo77769v();
            this.f69011a = null;
        }
        AbstractC18074c abstractC18074c = this.f69013c;
        if (abstractC18074c != null && abstractC18074c.m77082g()) {
            this.f69013c.getClass();
            C17534a0 c17534a0M76505a = C17534a0.m76505a();
            if (!c17534a0M76505a.f65101d) {
                C19202e.m78157a().m78163a(new RunnableC17557x(c17534a0M76505a), 0L, 13);
            }
        }
        if (this.f69012b != null) {
            C19022a c19022aM77904a = C19022a.m77904a();
            String str = this.f69012b.f66593f + this.f69012b.f66592e;
            c19022aM77904a.getClass();
            if (!TextUtils.isEmpty(str) && (c18166c = (C18166c) c19022aM77904a.f70171a.remove(str)) != null && c18166c.f67550a.equals(str) && !c18166c.f67551b.f67554c) {
                AbstractC18167d abstractC18167d = c18166c.f67551b;
                abstractC18167d.f67553b = 3;
                abstractC18167d.mo77010a();
            }
        }
        if (!TextUtils.isEmpty(this.f69014d)) {
            AbstractC18165b.f67549a.f67555a.remove(this.f69014d);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        long j = this.f69034x + 1;
        this.f69034x = j;
        if (j <= 5) {
            StringBuilder sb = new StringBuilder("3-");
            C18699q c18699q = this.f69031u;
            sb.append(c18699q != null ? c18699q.f68680d : "0");
            m77718a(sb.toString(), SystemClock.elapsedRealtime() - this.f69032v);
        }
        this.f69023m = false;
        BaseScreenATView baseScreenATView = this.f69011a;
        if (baseScreenATView != null) {
            baseScreenATView.mo77722a(111);
            baseScreenATView.f69101T = false;
            C19221d c19221d = baseScreenATView.f69050n;
            if (c19221d != null) {
                c19221d.m78202b();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                super.onResume();
            } catch (Throwable unused) {
                m77717a();
            }
        } else {
            super.onResume();
        }
        m77719b();
        this.f69032v = SystemClock.elapsedRealtime();
        long j = this.f69033w + 1;
        this.f69033w = j;
        if (j <= 5) {
            StringBuilder sb = new StringBuilder("2-");
            C18699q c18699q = this.f69031u;
            sb.append(c18699q != null ? c18699q.f68680d : "0");
            m77718a(sb.toString(), 0L);
        }
        this.f69023m = true;
        BaseScreenATView baseScreenATView = this.f69011a;
        if (baseScreenATView != null) {
            baseScreenATView.m77771x();
        }
        C17636i c17636i = this.f69024n;
        if (c17636i != null) {
            c17636i.m76609a(this);
            this.f69024n = null;
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        BaseScreenATView baseScreenATView = this.f69011a;
        if (baseScreenATView != null) {
            if (baseScreenATView.isShowEndCard()) {
                bundle.putBoolean(C4463a.a.f10391f, true);
            }
            bundle.putBoolean(C4463a.a.f10392g, this.f69011a.isVideoMute());
            bundle.putBoolean(C4463a.a.f10395j, this.f69011a.hasReward());
            bundle.putLong(C4463a.a.f10397l, this.f69011a.getShowBannerTime());
            bundle.putLong(C4463a.a.f10398m, this.f69011a.getHideBannerTime());
            bundle.putFloat(C4463a.a.f10399n, this.f69011a.getCloseButtonScaleFactor());
            bundle.putBoolean(C4463a.a.f10393h, this.f69011a.getHasPerformClick());
            bundle.putBoolean(C4463a.a.f10400o, this.f69011a.isShowingEndCardAfterVideoPlay());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            m77719b();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setTheme(AbstractC19247k.m78322a(this, "myoffer_half_screen_fit_by_o", "style"));
        } else {
            super.setTheme(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77717a() {
        try {
            finish();
            overridePendingTransition(0, 0);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77718a(String str, long j) {
        C18016a c18016a;
        String str2;
        String str3;
        String str4 = "";
        if (this.f69013c == null || (c18016a = this.f69012b) == null) {
            return;
        }
        try {
            String str5 = c18016a.f66592e;
            String str6 = this.f69012b.f66589b + "";
            if (this.f69012b != null) {
                str2 = this.f69012b.f66597j + "";
            } else {
                str2 = "";
            }
            AbstractC18074c abstractC18074c = this.f69013c;
            int iMo76847e = abstractC18074c != null ? abstractC18074c.mo76847e() : -1;
            AbstractC18074c abstractC18074c2 = this.f69013c;
            if (abstractC18074c2 == null) {
                str3 = "";
            } else {
                str3 = abstractC18074c2.f66765a;
            }
            if (abstractC18074c2 instanceof C18073b) {
                str4 = ((C18073b) abstractC18074c2).f67010o0;
            }
            String str7 = str4;
            boolean zM77995e = AbstractC19080z.m77995e(abstractC18074c2, this.f69012b);
            if (C19229g.m78213f().m78225d() == null) {
                return;
            }
            C19202e.m78157a().m78163a(new RunnableC19028g(str6, str2, c18016a, str5, iMo76847e, str7, str3, zM77995e, str, j), 0L, 13);
        } catch (Throwable unused) {
        }
    }
}
