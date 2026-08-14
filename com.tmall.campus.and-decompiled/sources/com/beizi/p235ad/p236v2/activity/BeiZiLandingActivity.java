package com.beizi.p235ad.p236v2.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6108c8;
import com.beizi.fusion.AbstractC6177em;
import com.beizi.fusion.AbstractC6193f9;
import com.beizi.fusion.AbstractC6271i3;
import com.beizi.fusion.AbstractC6349kq;
import com.beizi.fusion.AbstractC6449nq;
import com.beizi.fusion.AbstractC6555rl;
import com.beizi.fusion.AbstractC6578sg;
import com.beizi.fusion.AbstractC6586so;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.AbstractC6828zp;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6076b4;
import com.beizi.fusion.C6118ci;
import com.beizi.fusion.C6248h8;
import com.beizi.fusion.C6524qh;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.InterfaceC6380m1;
import com.beizi.p235ad.internal.activity.BeiZiDownloadDialogActivity;
import com.beizi.p235ad.lance.ApkBean;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiLandingActivity extends Activity {

    /* JADX INFO: renamed from: A */
    private String f22218A;

    /* JADX INFO: renamed from: B */
    private String f22219B;

    /* JADX INFO: renamed from: C */
    private String f22220C;

    /* JADX INFO: renamed from: D */
    private String f22221D;

    /* JADX INFO: renamed from: E */
    private String f22222E;

    /* JADX INFO: renamed from: F */
    private String f22223F;

    /* JADX INFO: renamed from: G */
    private String f22224G;

    /* JADX INFO: renamed from: H */
    private String f22225H;

    /* JADX INFO: renamed from: I */
    private String f22226I;

    /* JADX INFO: renamed from: J */
    private String f22227J;

    /* JADX INFO: renamed from: K */
    private String f22228K;

    /* JADX INFO: renamed from: L */
    private boolean f22229L;

    /* JADX INFO: renamed from: M */
    private int f22230M;

    /* JADX INFO: renamed from: N */
    private boolean f22231N;

    /* JADX INFO: renamed from: O */
    private int f22232O;

    /* JADX INFO: renamed from: P */
    private String f22233P;

    /* JADX INFO: renamed from: Q */
    private String f22234Q;

    /* JADX INFO: renamed from: R */
    private String f22235R;

    /* JADX INFO: renamed from: S */
    private String f22236S;

    /* JADX INFO: renamed from: T */
    private String f22237T;

    /* JADX INFO: renamed from: U */
    private String f22238U;

    /* JADX INFO: renamed from: V */
    private String f22239V;

    /* JADX INFO: renamed from: W */
    private boolean f22240W;

    /* JADX INFO: renamed from: a */
    private WebView f22241a;

    /* JADX INFO: renamed from: b */
    private ProgressBar f22242b;

    /* JADX INFO: renamed from: c */
    private boolean f22243c;

    /* JADX INFO: renamed from: d */
    private boolean f22244d;

    /* JADX INFO: renamed from: e */
    private String f22245e;

    /* JADX INFO: renamed from: f */
    private String f22246f;

    /* JADX INFO: renamed from: g */
    private boolean f22247g;

    /* JADX INFO: renamed from: h */
    private boolean f22248h;

    /* JADX INFO: renamed from: i */
    private AbstractC6776y1.b.C25948b f22249i;

    /* JADX INFO: renamed from: j */
    private boolean f22250j;

    /* JADX INFO: renamed from: l */
    private C6524qh f22252l;

    /* JADX INFO: renamed from: m */
    private View f22253m;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f22254n;

    /* JADX INFO: renamed from: o */
    private ImageView f22255o;

    /* JADX INFO: renamed from: p */
    private boolean f22256p;

    /* JADX INFO: renamed from: x */
    private long f22264x;

    /* JADX INFO: renamed from: y */
    private int f22265y;

    /* JADX INFO: renamed from: z */
    private String f22266z;

    /* JADX INFO: renamed from: k */
    private boolean f22251k = true;

    /* JADX INFO: renamed from: q */
    private int f22257q = -1;

    /* JADX INFO: renamed from: r */
    private int f22258r = -1;

    /* JADX INFO: renamed from: s */
    private int f22259s = -1;

    /* JADX INFO: renamed from: t */
    private int f22260t = -1;

    /* JADX INFO: renamed from: u */
    private int f22261u = -1;

    /* JADX INFO: renamed from: v */
    private int f22262v = -1;

    /* JADX INFO: renamed from: w */
    private int f22263w = 0;

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5895a implements View.OnClickListener {
        public ViewOnClickListenerC5895a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiLandingActivity.this.m18957a();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5896b implements View.OnClickListener {
        public ViewOnClickListenerC5896b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5897c implements View.OnClickListener {
        public ViewOnClickListenerC5897c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiLandingActivity.this.m18985j();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5898d implements C6549rf.f {
        public C5898d() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            if (bitmap != null) {
                if (BeiZiLandingActivity.this.f22255o != null) {
                    BeiZiLandingActivity.this.f22255o.setImageBitmap(bitmap);
                }
                if (BeiZiLandingActivity.this.f22257q == 1 && BeiZiLandingActivity.this.f22258r == 1) {
                    BeiZiLandingActivity.this.m18985j();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5899e implements View.OnTouchListener {
        public ViewOnTouchListenerC5899e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiLandingActivity.this.f22248h = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5901g extends AbstractC6828zp {
        public C5901g(Activity activity) {
            super(activity);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (callback != null) {
                try {
                    callback.invoke(str, false, false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (BeiZiLandingActivity.this.f22242b == null) {
                return;
            }
            if (i < 100 && BeiZiLandingActivity.this.f22242b.getVisibility() == 8) {
                BeiZiLandingActivity.this.f22242b.setVisibility(0);
            }
            BeiZiLandingActivity.this.f22242b.setProgress(i);
            if (i == 100) {
                BeiZiLandingActivity.this.f22242b.setVisibility(8);
            }
        }

        @Override // com.beizi.fusion.AbstractC6828zp, android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            if (view instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getFocusedChild() instanceof VideoView) {
                    VideoView videoView = (VideoView) frameLayout.getFocusedChild();
                    frameLayout.removeView(videoView);
                    BeiZiLandingActivity.this.setContentView(videoView);
                    videoView.start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5902h implements InterfaceC6380m1 {
        public C5902h() {
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: a */
        public void mo18988a() {
            if (BeiZiLandingActivity.this.f22249i != null) {
                List listM25871f = BeiZiLandingActivity.this.f22249i.m25871f();
                BeiZiLandingActivity.this.f22249i.m25876h(null);
                AbstractC6177em.m21088a(listM25871f);
                List listM25867d = BeiZiLandingActivity.this.f22249i.m25867d();
                BeiZiLandingActivity.this.f22249i.m25872f(null);
                AbstractC6177em.m21088a(listM25867d);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: b */
        public void mo18989b() {
            if (BeiZiLandingActivity.this.f22249i != null) {
                List listM25865c = BeiZiLandingActivity.this.f22249i.m25865c();
                BeiZiLandingActivity.this.f22249i.m25870e(null);
                AbstractC6177em.m21088a(listM25865c);
            }
            BeiZiLandingActivity.this.m18964b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m18985j() {
        try {
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                AbstractC6776y1.b.C25948b c25948b = this.f22249i;
                if (c25948b != null) {
                    List listM25865c = c25948b.m25865c();
                    this.f22249i.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                if (this.f22231N) {
                    m18964b();
                }
                int i = this.f22263w + 1;
                this.f22263w = i;
                int i2 = this.f22257q;
                if (i2 > 1 || this.f22259s > 0) {
                    if (this.f22259s == 1) {
                        if (i2 == 1) {
                            if (i < this.f22260t + 1) {
                                return;
                            }
                            m18986k();
                            return;
                        } else {
                            if (i < this.f22260t) {
                                return;
                            }
                            m18986k();
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                int i3 = this.f22263w + 1;
                this.f22263w = i3;
                int i4 = this.f22257q;
                if (i4 <= 1 && this.f22259s <= 0) {
                    m18986k();
                } else if (this.f22259s == 1) {
                    if (i4 == 1) {
                        if (i3 >= this.f22260t + 1) {
                            m18986k();
                        }
                    } else if (i3 >= this.f22260t) {
                        m18986k();
                    }
                }
                throw th2;
            }
        }
        if (!this.f22231N && !this.f22256p) {
            int i5 = this.f22263w + 1;
            this.f22263w = i5;
            int i6 = this.f22257q;
            if (i6 <= 1 && this.f22259s <= 0) {
                m18986k();
                return;
            }
            if (this.f22259s == 1) {
                if (i6 == 1) {
                    if (i5 >= this.f22260t + 1) {
                        m18986k();
                        return;
                    }
                    return;
                } else {
                    if (i5 >= this.f22260t) {
                        m18986k();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (TextUtils.isEmpty(this.f22245e)) {
            if (this.f22231N) {
                m18964b();
            }
            int i7 = this.f22263w + 1;
            this.f22263w = i7;
            int i8 = this.f22257q;
            if (i8 <= 1 && this.f22259s <= 0) {
                m18986k();
                return;
            }
            if (this.f22259s == 1) {
                if (i8 == 1) {
                    if (i7 >= this.f22260t + 1) {
                        m18986k();
                        return;
                    }
                    return;
                } else {
                    if (i7 >= this.f22260t) {
                        m18986k();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.f22250j = true;
        this.f22247g = true;
        Uri uri = Uri.parse(this.f22245e);
        if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.LAUNCHER");
            String queryParameter = uri.getQueryParameter("flags");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    if (queryParameter.startsWith("0x") || queryParameter.startsWith("0X")) {
                        intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                    } else {
                        intent.setFlags(Integer.parseInt(queryParameter));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
            String queryParameter2 = uri.getQueryParameter("rect");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit.length == 4) {
                        Rect rect = new Rect();
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        intent.setSourceBounds(rect);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            startActivity(intent);
        } else if (this.f22245e.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri);
            intent2.addFlags(268435456);
            startActivity(intent2);
        } else if (this.f22245e.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
            Intent uri2 = Intent.parseUri(this.f22245e, 1);
            uri2.addFlags(268435456);
            startActivity(uri2);
        } else {
            Intent intent3 = new Intent("android.intent.action.VIEW", uri);
            intent3.addFlags(805339136);
            startActivity(intent3);
        }
        AbstractC6776y1.b.C25948b c25948b2 = this.f22249i;
        if (c25948b2 != null) {
            List listM25871f = c25948b2.m25871f();
            this.f22249i.m25876h(null);
            AbstractC6177em.m21088a(listM25871f);
            List listM25867d = this.f22249i.m25867d();
            this.f22249i.m25872f(null);
            AbstractC6177em.m21088a(listM25867d);
        }
        int i9 = this.f22263w + 1;
        this.f22263w = i9;
        int i10 = this.f22257q;
        if (i10 > 1 || this.f22259s > 0) {
            if (this.f22259s == 1) {
                if (i10 == 1) {
                    if (i9 < this.f22260t + 1) {
                        return;
                    }
                    m18986k();
                    return;
                } else {
                    if (i9 < this.f22260t) {
                        return;
                    }
                    m18986k();
                    return;
                }
            }
            return;
        }
        m18986k();
    }

    /* JADX INFO: renamed from: k */
    private void m18986k() {
        try {
            RelativeLayout relativeLayout = this.f22254n;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                this.f22254n.setOnClickListener(null);
            }
            View view = this.f22253m;
            if (view != null) {
                view.setVisibility(8);
                this.f22253m.setOnClickListener(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m18987l() {
        AbstractC6776y1.b.C25948b c25948b;
        AbstractC6776y1.b.C25948b c25948b2;
        try {
            if (this.f22232O == 0) {
                return;
            }
            if (!TextUtils.isEmpty(this.f22233P) && !TextUtils.isEmpty(this.f22234Q)) {
                if (!AbstractC6349kq.m22622a(this, this.f22233P, this.f22234Q, this.f22235R) || (c25948b2 = this.f22249i) == null) {
                    return;
                }
                List listM25875h = c25948b2.m25875h();
                this.f22249i.m25882k(null);
                AbstractC6177em.m21088a(listM25875h);
                return;
            }
            if (TextUtils.isEmpty(this.f22236S) || !AbstractC6349kq.m22621a(this, this.f22236S) || (c25948b = this.f22249i) == null) {
                return;
            }
            List listM25875h2 = c25948b.m25875h();
            this.f22249i.m25882k(null);
            AbstractC6177em.m21088a(listM25875h2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            RelativeLayout relativeLayout = this.f22254n;
            if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                WebView webView = this.f22241a;
                if (webView == null || !webView.canGoBack()) {
                    m18957a();
                } else {
                    this.f22241a.goBack();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setContentView(C5985R.layout.activtiy_beizi_landingpage);
            m18975e();
            m18978f();
            this.f22231N = true;
            if (!m18974d()) {
                m18985j();
                this.f22231N = false;
            }
            m18980g();
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (TextUtils.isEmpty(this.f22237T)) {
                return;
            }
            C6248h8.m21784a().m21788b(this.f22249i, this.f22237T);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        List listM25881k;
        super.onResume();
        try {
            if (!this.f22251k) {
                this.f22250j = false;
                AbstractC6776y1.b.C25948b c25948b = this.f22249i;
                if (c25948b != null && (listM25881k = c25948b.m25881k()) != null && listM25881k.size() > 0) {
                    List listM25879j = this.f22249i.m25879j();
                    this.f22249i.m25887p(null);
                    AbstractC6177em.m21088a(listM25879j);
                }
            }
            if (this.f22261u == 1 && System.currentTimeMillis() - this.f22264x < this.f22262v) {
                m18985j();
            }
            this.f22264x = 0L;
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f22251k = false;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            this.f22264x = System.currentTimeMillis();
            if (this.f22250j) {
                AbstractC6776y1.b.C25948b c25948b = this.f22249i;
                if (c25948b != null) {
                    List listM25881k = c25948b.m25881k();
                    this.f22249i.m25888q(null);
                    AbstractC6177em.m21088a(listM25881k);
                }
                m18986k();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m18973d(String str) {
        if (this.f22256p) {
            if (this.f22247g && !this.f22248h) {
                return;
            } else {
                this.f22247g = true;
            }
        }
        Uri uri = AbstractC6586so.m24531b(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        this.f22250j = true;
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            startActivity(intent);
            AbstractC6776y1.b.C25948b c25948b = this.f22249i;
            if (c25948b != null) {
                List listM25871f = c25948b.m25871f();
                this.f22249i.m25876h(null);
                AbstractC6177em.m21088a(listM25871f);
                List listM25867d = this.f22249i.m25867d();
                this.f22249i.m25872f(null);
                AbstractC6177em.m21088a(listM25867d);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private void m18975e() {
        try {
            Bundle bundleExtra = getIntent().getBundleExtra("data");
            if (bundleExtra != null) {
                if (bundleExtra.containsKey("requestUUID")) {
                    this.f22237T = bundleExtra.getString("requestUUID");
                }
                if (bundleExtra.containsKey("isRedirectionCanJump")) {
                    this.f22243c = bundleExtra.getBoolean("isRedirectionCanJump", false);
                }
                if (bundleExtra.containsKey("isDownload")) {
                    this.f22244d = bundleExtra.getBoolean("isDownload", false);
                }
                if (bundleExtra.containsKey("deeplinkUrl")) {
                    this.f22245e = bundleExtra.getString("deeplinkUrl");
                }
                if (bundleExtra.containsKey("landingPageUrl")) {
                    this.f22246f = bundleExtra.getString("landingPageUrl");
                }
                if (bundleExtra.containsKey("lpOptimizeModule")) {
                    this.f22252l = (C6524qh) bundleExtra.getSerializable("lpOptimizeModule");
                }
                if (bundleExtra.containsKey("apkName")) {
                    this.f22266z = bundleExtra.getString("apkName");
                }
                if (bundleExtra.containsKey("appDeveloper")) {
                    this.f22223F = bundleExtra.getString("appDeveloper");
                }
                if (bundleExtra.containsKey("appVersion")) {
                    this.f22222E = bundleExtra.getString("appVersion");
                }
                if (bundleExtra.containsKey("appPrivacyUrl")) {
                    this.f22226I = bundleExtra.getString("appPrivacyUrl");
                }
                if (bundleExtra.containsKey("appintro")) {
                    this.f22228K = bundleExtra.getString("appintro");
                }
                if (bundleExtra.containsKey("appPermissionsUrl")) {
                    this.f22225H = bundleExtra.getString("appPermissionsUrl");
                }
                if (bundleExtra.containsKey("appPermissionsDesc")) {
                    this.f22224G = bundleExtra.getString("appPermissionsDesc");
                }
                if (bundleExtra.containsKey("interactType")) {
                    this.f22265y = bundleExtra.getInt("interactType");
                }
                if (bundleExtra.containsKey("appDownloadURL")) {
                    this.f22221D = bundleExtra.getString("appDownloadURL");
                }
                if (bundleExtra.containsKey("packageName")) {
                    this.f22218A = bundleExtra.getString("packageName");
                }
                if (bundleExtra.containsKey("appDesc")) {
                    this.f22220C = bundleExtra.getString("appDesc");
                }
                if (bundleExtra.containsKey("appIconURL")) {
                    this.f22227J = bundleExtra.getString("appIconURL");
                }
                if (bundleExtra.containsKey("isCloseConfirmDialog")) {
                    this.f22229L = bundleExtra.getBoolean("isCloseConfirmDialog");
                }
                if (bundleExtra.containsKey("isMiniProgram")) {
                    int i = bundleExtra.getInt("isMiniProgram");
                    this.f22232O = i;
                    if (i == 1) {
                        if (bundleExtra.containsKey("miniProgramId")) {
                            this.f22233P = bundleExtra.getString("miniProgramId");
                        }
                        if (bundleExtra.containsKey("miniProgramPath")) {
                            this.f22234Q = bundleExtra.getString("miniProgramPath");
                        }
                        if (bundleExtra.containsKey("miniProgramExt")) {
                            this.f22235R = bundleExtra.getString("miniProgramExt");
                        }
                        if (bundleExtra.containsKey("wechat_canvas")) {
                            this.f22236S = bundleExtra.getString("wechat_canvas");
                        }
                    }
                }
                if (!TextUtils.isEmpty(this.f22237T)) {
                    this.f22249i = C6248h8.m21784a().m21787b(this.f22237T);
                }
                if (this.f22249i == null && bundleExtra.containsKey("followTrackExt")) {
                    this.f22249i = (AbstractC6776y1.b.C25948b) bundleExtra.getSerializable("followTrackExt");
                }
                if (bundleExtra.containsKey("tokenInfo")) {
                    this.f22238U = bundleExtra.getString("tokenInfo");
                }
                if (bundleExtra.containsKey("oppoReqId")) {
                    this.f22239V = bundleExtra.getString("oppoReqId");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m18978f() {
        try {
            this.f22241a = (WebView) findViewById(C5985R.id.lp_web_view);
            ((ImageView) findViewById(C5985R.id.lp_close_iv)).setOnClickListener(new ViewOnClickListenerC5895a());
            this.f22242b = (ProgressBar) findViewById(C5985R.id.lp_progress_bar);
            this.f22253m = findViewById(C5985R.id.lp_mask_view);
            this.f22254n = (RelativeLayout) findViewById(C5985R.id.lp_dialog_container_rl);
            this.f22255o = (ImageView) findViewById(C5985R.id.lp_dialog_iv);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m18980g() {
        if (this.f22241a == null || TextUtils.isEmpty(this.f22246f)) {
            return;
        }
        WebView webView = this.f22241a;
        if (webView != null) {
            webView.setOnTouchListener(new ViewOnTouchListenerC5899e());
        }
        AbstractC6449nq.m23449c(this.f22241a);
        this.f22241a.loadUrl(this.f22246f, AbstractC6193f9.m21180a());
        this.f22241a.setWebViewClient(new C5900f());
        this.f22241a.setWebChromeClient(new C5901g(this));
    }

    /* JADX INFO: renamed from: h */
    private boolean m18982h() {
        int i = this.f22265y;
        return i == 2 ? !TextUtils.isEmpty(this.f22221D) && this.f22221D.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.f22221D);
    }

    /* JADX INFO: renamed from: i */
    private boolean m18984i() {
        if (TextUtils.isEmpty(this.f22266z) || TextUtils.isEmpty(this.f22223F) || TextUtils.isEmpty(this.f22222E) || TextUtils.isEmpty(this.f22226I) || TextUtils.isEmpty(this.f22228K)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f22225H) && TextUtils.isEmpty(this.f22224G)) {
            return false;
        }
        int i = this.f22265y;
        return i == 2 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m18967b(String str) {
        try {
            List listM20091e = C6076b4.m20076j().m20091e();
            if (listM20091e != null && listM20091e.size() > 0) {
                Iterator it = listM20091e.iterator();
                while (it.hasNext()) {
                    if (str.contains((String) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m18969c() {
        if (this.f22252l == null || TextUtils.isEmpty(this.f22245e) || this.f22240W) {
            return;
        }
        this.f22240W = true;
        String strM24011i = this.f22252l.m24011i();
        if (TextUtils.isEmpty(strM24011i)) {
            return;
        }
        boolean zM24188a = AbstractC6555rl.m24188a(this.f22252l.m24003e());
        this.f22256p = zM24188a;
        if (zM24188a) {
            int iM24009h = this.f22252l.m24009h();
            View view = this.f22253m;
            if (view != null && iM24009h == 1) {
                view.setVisibility(0);
                this.f22253m.setOnClickListener(new ViewOnClickListenerC5896b());
            }
            this.f22257q = this.f22252l.m23999c();
            this.f22258r = this.f22252l.m24001d();
            this.f22259s = this.f22252l.m24005f();
            this.f22260t = this.f22252l.m24007g();
            this.f22261u = this.f22252l.m23994a();
            this.f22262v = this.f22252l.m23997b();
            if (!TextUtils.isEmpty(strM24011i)) {
                RelativeLayout relativeLayout = this.f22254n;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                this.f22254n.setOnClickListener(new ViewOnClickListenerC5897c());
                C6549rf.m24132a(this).m24138a(strM24011i, new C5898d());
                return;
            }
            RelativeLayout relativeLayout2 = this.f22254n;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18957a() {
        try {
            WebView webView = this.f22241a;
            if (webView != null) {
                webView.destroy();
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m18963a(String str) {
        return !m18971c(str) || this.f22243c;
    }

    /* JADX INFO: renamed from: a */
    private void m18960a(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18964b() {
        try {
            if (m18984i() && m18982h()) {
                int i = this.f22265y;
                if (i == 2) {
                    if (AbstractC6108c8.m20425a(this, this.f22218A)) {
                        AbstractC6108c8.m20429b(this, this.f22218A);
                        AbstractC6776y1.b.C25948b c25948b = this.f22249i;
                        if (c25948b != null) {
                            List listM25877i = c25948b.m25877i();
                            this.f22249i.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i);
                            return;
                        }
                        return;
                    }
                    m18958a(this, 1);
                    return;
                }
                if (i == 5) {
                    if (!TextUtils.isEmpty(this.f22219B) && AbstractC6108c8.m20425a(this, this.f22219B)) {
                        AbstractC6108c8.m20429b(this, this.f22219B);
                        return;
                    }
                    if (AbstractC6578sg.m24490a(this, this.f22221D)) {
                        if (!this.f22229L && this.f22230M != 0) {
                            m18958a(this, 2);
                            return;
                        }
                        m18960a(this.f22221D, this);
                        AbstractC6776y1.b.C25948b c25948b2 = this.f22249i;
                        if (c25948b2 != null) {
                            List listM25877i2 = c25948b2.m25877i();
                            this.f22249i.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i2);
                            return;
                        }
                        return;
                    }
                    m18987l();
                    return;
                }
                return;
            }
            m18987l();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18958a(Context context, int i) {
        try {
            File fileM20433f = AbstractC6108c8.m20433f(context);
            String absolutePath = "";
            if (fileM20433f != null) {
                absolutePath = fileM20433f.getAbsolutePath();
            }
            String str = absolutePath;
            ApkBean apkBean = new ApkBean(this.f22221D, this.f22218A + ".apk", this.f22218A, str, this.f22266z, this.f22220C, context.getPackageName() + ".bz.fileprovider", this.f22249i, this.f22222E, this.f22223F, this.f22224G, this.f22225H, this.f22226I, this.f22227J, this.f22228K);
            apkBean.setSendLocalBroadcast(true);
            Bundle bundle = new Bundle();
            bundle.putSerializable("apkBean", apkBean);
            bundle.putInt("type", i);
            bundle.putBoolean("isCanJump", this.f22243c);
            bundle.putBoolean("isDownload", m18984i());
            if (i == 2) {
                AbstractC6776y1.b.C25948b c25948b = this.f22249i;
                if (c25948b != null) {
                    bundle.putStringArrayList("openList", (ArrayList) c25948b.m25877i());
                }
                bundle.putString("landingPageUrl", this.f22246f);
            }
            if (!TextUtils.isEmpty(this.f22245e)) {
                bundle.putString("deeplinkUrl", this.f22245e);
            }
            Serializable serializable = this.f22252l;
            if (serializable != null) {
                bundle.putSerializable("lpOptimizeModule", serializable);
            }
            bundle.putBoolean("isForbidOpenLandingPage", true);
            Intent intent = new Intent(context, (Class<?>) BeiZiDownloadDialogActivity.class);
            intent.putExtra("data", bundle);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5900f extends WebViewClient {
        public C5900f() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            BeiZiLandingActivity.this.m18969c();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url == null) {
                    return false;
                }
                String string = url.toString();
                if (!string.startsWith("http")) {
                    if (BeiZiLandingActivity.this.m18963a(string) && !BeiZiLandingActivity.this.m18967b(string)) {
                        BeiZiLandingActivity.this.m18973d(string);
                    }
                    return true;
                }
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders == null || requestHeaders.size() == 0) {
                    requestHeaders = new HashMap<>();
                }
                requestHeaders.put("X-Requested-With", "");
                webView.loadUrl(string, requestHeaders);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http")) {
                return false;
            }
            if (!BeiZiLandingActivity.this.m18963a(str) || BeiZiLandingActivity.this.m18967b(str)) {
                return true;
            }
            BeiZiLandingActivity.this.m18973d(str);
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m18974d() {
        try {
            if (TextUtils.isEmpty(this.f22238U) || TextUtils.isEmpty(this.f22239V) || !C6076b4.m20076j().m20099p()) {
                return false;
            }
            String strM21993a = AbstractC6271i3.m21993a(this.f22238U);
            if (TextUtils.isEmpty(strM21993a)) {
                return false;
            }
            new C6118ci().m20454a(this.f22245e, strM21993a, this.f22239V, new C5902h());
            int i = this.f22263w + 1;
            this.f22263w = i;
            int i2 = this.f22257q;
            if (i2 <= 1 && this.f22259s <= 0) {
                m18986k();
            } else if (this.f22259s == 1) {
                if (i2 == 1) {
                    if (i >= this.f22260t + 1) {
                        m18986k();
                    }
                } else if (i >= this.f22260t) {
                    m18986k();
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m18971c(String str) {
        List listM20095i = C6076b4.m20076j().m20095i();
        if (listM20095i == null || listM20095i.size() <= 0) {
            return false;
        }
        Iterator it = listM20095i.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
