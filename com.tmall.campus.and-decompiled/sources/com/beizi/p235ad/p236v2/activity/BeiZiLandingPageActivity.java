package com.beizi.p235ad.p236v2.activity;

import android.app.Activity;
import android.content.ComponentName;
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
import com.beizi.fusion.AbstractC6177em;
import com.beizi.fusion.AbstractC6193f9;
import com.beizi.fusion.AbstractC6449nq;
import com.beizi.fusion.AbstractC6555rl;
import com.beizi.fusion.AbstractC6586so;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.AbstractC6828zp;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6076b4;
import com.beizi.fusion.C6524qh;
import com.beizi.fusion.C6549rf;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiLandingPageActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private WebView f22275a;

    /* JADX INFO: renamed from: b */
    private ProgressBar f22276b;

    /* JADX INFO: renamed from: c */
    private boolean f22277c;

    /* JADX INFO: renamed from: d */
    private boolean f22278d;

    /* JADX INFO: renamed from: e */
    private String f22279e;

    /* JADX INFO: renamed from: f */
    private String f22280f;

    /* JADX INFO: renamed from: g */
    private boolean f22281g;

    /* JADX INFO: renamed from: h */
    private boolean f22282h;

    /* JADX INFO: renamed from: i */
    private AbstractC6776y1.b.C25948b f22283i;

    /* JADX INFO: renamed from: j */
    private boolean f22284j;

    /* JADX INFO: renamed from: l */
    private C6524qh f22286l;

    /* JADX INFO: renamed from: m */
    private View f22287m;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f22288n;

    /* JADX INFO: renamed from: o */
    private ImageView f22289o;

    /* JADX INFO: renamed from: p */
    private boolean f22290p;

    /* JADX INFO: renamed from: x */
    private long f22298x;

    /* JADX INFO: renamed from: y */
    private boolean f22299y;

    /* JADX INFO: renamed from: k */
    private boolean f22285k = true;

    /* JADX INFO: renamed from: q */
    private int f22291q = -1;

    /* JADX INFO: renamed from: r */
    private int f22292r = -1;

    /* JADX INFO: renamed from: s */
    private int f22293s = -1;

    /* JADX INFO: renamed from: t */
    private int f22294t = -1;

    /* JADX INFO: renamed from: u */
    private int f22295u = -1;

    /* JADX INFO: renamed from: v */
    private int f22296v = -1;

    /* JADX INFO: renamed from: w */
    private int f22297w = 0;

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5903a implements View.OnClickListener {
        public ViewOnClickListenerC5903a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiLandingPageActivity.this.m18990a();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5904b implements View.OnTouchListener {
        public ViewOnTouchListenerC5904b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiLandingPageActivity.this.f22282h = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5905c implements View.OnClickListener {
        public ViewOnClickListenerC5905c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5906d implements View.OnClickListener {
        public ViewOnClickListenerC5906d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BeiZiLandingPageActivity.this.m19009f();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5907e implements C6549rf.f {
        public C5907e() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            if (bitmap != null) {
                if (BeiZiLandingPageActivity.this.f22289o != null) {
                    BeiZiLandingPageActivity.this.f22289o.setImageBitmap(bitmap);
                }
                if (BeiZiLandingPageActivity.this.f22291q == 1 && BeiZiLandingPageActivity.this.f22292r == 1) {
                    BeiZiLandingPageActivity.this.m19009f();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5909g extends AbstractC6828zp {
        public C5909g(Activity activity) {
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
            if (BeiZiLandingPageActivity.this.f22276b == null) {
                return;
            }
            if (i < 100 && BeiZiLandingPageActivity.this.f22276b.getVisibility() == 8) {
                BeiZiLandingPageActivity.this.f22276b.setVisibility(0);
            }
            BeiZiLandingPageActivity.this.f22276b.setProgress(i);
            if (i == 100) {
                BeiZiLandingPageActivity.this.f22276b.setVisibility(8);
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
                    BeiZiLandingPageActivity.this.setContentView(videoView);
                    videoView.start();
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            RelativeLayout relativeLayout = this.f22288n;
            if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                WebView webView = this.f22275a;
                if (webView == null || !webView.canGoBack()) {
                    m18990a();
                } else {
                    this.f22275a.goBack();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5985R.layout.activtiy_beizi_landingpage);
        m18999c();
        m19004d();
    }

    @Override // android.app.Activity
    public void onResume() {
        List listM25881k;
        super.onResume();
        try {
            if (!this.f22285k) {
                this.f22284j = false;
                AbstractC6776y1.b.C25948b c25948b = this.f22283i;
                if (c25948b != null && (listM25881k = c25948b.m25881k()) != null && listM25881k.size() > 0) {
                    List listM25879j = this.f22283i.m25879j();
                    this.f22283i.m25887p(null);
                    AbstractC6177em.m21088a(listM25879j);
                }
            }
            if (this.f22295u == 1 && System.currentTimeMillis() - this.f22298x < this.f22296v) {
                m19009f();
            }
            this.f22298x = 0L;
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f22285k = false;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            this.f22298x = System.currentTimeMillis();
            if (this.f22284j) {
                AbstractC6776y1.b.C25948b c25948b = this.f22283i;
                if (c25948b != null) {
                    List listM25881k = c25948b.m25881k();
                    this.f22283i.m25888q(null);
                    AbstractC6177em.m21088a(listM25881k);
                }
                m19010g();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19004d() {
        try {
            this.f22275a = (WebView) findViewById(C5985R.id.lp_web_view);
            ((ImageView) findViewById(C5985R.id.lp_close_iv)).setOnClickListener(new ViewOnClickListenerC5903a());
            this.f22276b = (ProgressBar) findViewById(C5985R.id.lp_progress_bar);
            this.f22287m = findViewById(C5985R.id.lp_mask_view);
            this.f22288n = (RelativeLayout) findViewById(C5985R.id.lp_dialog_container_rl);
            this.f22289o = (ImageView) findViewById(C5985R.id.lp_dialog_iv);
            m19007e();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19007e() {
        if (this.f22275a == null || TextUtils.isEmpty(this.f22280f)) {
            return;
        }
        AbstractC6449nq.m23449c(this.f22275a);
        this.f22275a.loadUrl(this.f22280f, AbstractC6193f9.m21180a());
        this.f22275a.setWebViewClient(new C5908f());
        this.f22275a.setWebChromeClient(new C5909g(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m19009f() {
        try {
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                AbstractC6776y1.b.C25948b c25948b = this.f22283i;
                if (c25948b != null) {
                    List listM25865c = c25948b.m25865c();
                    this.f22283i.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                int i = this.f22297w + 1;
                this.f22297w = i;
                int i2 = this.f22291q;
                if (i2 > 1 || this.f22293s > 0) {
                    if (this.f22293s == 1) {
                        if (i2 == 1) {
                            if (i < this.f22294t + 1) {
                                return;
                            }
                            m19010g();
                            return;
                        } else {
                            if (i < this.f22294t) {
                                return;
                            }
                            m19010g();
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                int i3 = this.f22297w + 1;
                this.f22297w = i3;
                int i4 = this.f22291q;
                if (i4 <= 1 && this.f22293s <= 0) {
                    m19010g();
                } else if (this.f22293s == 1) {
                    if (i4 == 1) {
                        if (i3 >= this.f22294t + 1) {
                            m19010g();
                        }
                    } else if (i3 >= this.f22294t) {
                        m19010g();
                    }
                }
                throw th2;
            }
        }
        if (!this.f22290p) {
            int i5 = this.f22297w + 1;
            this.f22297w = i5;
            int i6 = this.f22291q;
            if (i6 <= 1 && this.f22293s <= 0) {
                m19010g();
                return;
            }
            if (this.f22293s == 1) {
                if (i6 == 1) {
                    if (i5 >= this.f22294t + 1) {
                        m19010g();
                        return;
                    }
                    return;
                } else {
                    if (i5 >= this.f22294t) {
                        m19010g();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (TextUtils.isEmpty(this.f22279e)) {
            int i7 = this.f22297w + 1;
            this.f22297w = i7;
            int i8 = this.f22291q;
            if (i8 <= 1 && this.f22293s <= 0) {
                m19010g();
                return;
            }
            if (this.f22293s == 1) {
                if (i8 == 1) {
                    if (i7 >= this.f22294t + 1) {
                        m19010g();
                        return;
                    }
                    return;
                } else {
                    if (i7 >= this.f22294t) {
                        m19010g();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.f22284j = true;
        this.f22281g = true;
        Uri uri = Uri.parse(this.f22279e);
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
        } else if (this.f22279e.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri);
            intent2.addFlags(268435456);
            startActivity(intent2);
        } else if (this.f22279e.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
            Intent uri2 = Intent.parseUri(this.f22279e, 1);
            uri2.addFlags(268435456);
            startActivity(uri2);
        } else {
            Intent intent3 = new Intent("android.intent.action.VIEW", uri);
            intent3.addFlags(805339136);
            startActivity(intent3);
        }
        AbstractC6776y1.b.C25948b c25948b2 = this.f22283i;
        if (c25948b2 != null) {
            List listM25871f = c25948b2.m25871f();
            this.f22283i.m25876h(null);
            AbstractC6177em.m21088a(listM25871f);
            List listM25867d = this.f22283i.m25867d();
            this.f22283i.m25872f(null);
            AbstractC6177em.m21088a(listM25867d);
        }
        int i9 = this.f22297w + 1;
        this.f22297w = i9;
        int i10 = this.f22291q;
        if (i10 > 1 || this.f22293s > 0) {
            if (this.f22293s == 1) {
                if (i10 == 1) {
                    if (i9 < this.f22294t + 1) {
                        return;
                    }
                    m19010g();
                    return;
                } else {
                    if (i9 < this.f22294t) {
                        return;
                    }
                    m19010g();
                    return;
                }
            }
            return;
        }
        m19010g();
    }

    /* JADX INFO: renamed from: g */
    private void m19010g() {
        try {
            RelativeLayout relativeLayout = this.f22288n;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                this.f22288n.setOnClickListener(null);
            }
            View view = this.f22287m;
            if (view != null) {
                view.setVisibility(8);
                this.f22287m.setOnClickListener(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18996b() {
        if (this.f22286l == null || TextUtils.isEmpty(this.f22279e) || this.f22299y) {
            return;
        }
        this.f22299y = true;
        String strM24011i = this.f22286l.m24011i();
        if (TextUtils.isEmpty(strM24011i)) {
            return;
        }
        boolean zM24188a = AbstractC6555rl.m24188a(this.f22286l.m24003e());
        this.f22290p = zM24188a;
        if (zM24188a) {
            WebView webView = this.f22275a;
            if (webView != null) {
                webView.setOnTouchListener(new ViewOnTouchListenerC5904b());
            }
            int iM24009h = this.f22286l.m24009h();
            View view = this.f22287m;
            if (view != null && iM24009h == 1) {
                view.setVisibility(0);
                this.f22287m.setOnClickListener(new ViewOnClickListenerC5905c());
            }
            this.f22291q = this.f22286l.m23999c();
            this.f22292r = this.f22286l.m24001d();
            this.f22293s = this.f22286l.m24005f();
            this.f22294t = this.f22286l.m24007g();
            this.f22295u = this.f22286l.m23994a();
            this.f22296v = this.f22286l.m23997b();
            if (!TextUtils.isEmpty(strM24011i)) {
                RelativeLayout relativeLayout = this.f22288n;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                this.f22288n.setOnClickListener(new ViewOnClickListenerC5906d());
                C6549rf.m24132a(this).m24138a(strM24011i, new C5907e());
            } else {
                RelativeLayout relativeLayout2 = this.f22288n;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
            }
            if (this.f22291q == 1) {
                int i = this.f22292r;
                if (i == 0 || i == 2) {
                    m19009f();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m18999c() {
        try {
            Bundle bundleExtra = getIntent().getBundleExtra("data");
            if (bundleExtra == null) {
                return;
            }
            if (bundleExtra.containsKey("isRedirectionCanJump")) {
                this.f22277c = bundleExtra.getBoolean("isRedirectionCanJump", false);
            }
            if (bundleExtra.containsKey("isDownload")) {
                this.f22278d = bundleExtra.getBoolean("isDownload", false);
            }
            if (bundleExtra.containsKey("landingPageUrl")) {
                this.f22280f = bundleExtra.getString("landingPageUrl");
            }
            if (bundleExtra.containsKey("deeplinkUrl")) {
                this.f22279e = bundleExtra.getString("deeplinkUrl");
            }
            if (bundleExtra.containsKey("followTrackExt")) {
                this.f22283i = (AbstractC6776y1.b.C25948b) bundleExtra.getSerializable("followTrackExt");
            }
            if (bundleExtra.containsKey("lpOptimizeModule")) {
                this.f22286l = (C6524qh) bundleExtra.getSerializable("lpOptimizeModule");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18990a() {
        try {
            WebView webView = this.f22275a;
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
    public boolean m18994a(String str) {
        return !m19002c(str) || this.f22277c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19005d(String str) {
        if (this.f22290p) {
            if (this.f22281g && !this.f22282h) {
                return;
            } else {
                this.f22281g = true;
            }
        }
        Uri uri = AbstractC6586so.m24531b(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        this.f22284j = true;
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            startActivity(intent);
            AbstractC6776y1.b.C25948b c25948b = this.f22283i;
            if (c25948b != null) {
                List listM25871f = c25948b.m25871f();
                this.f22283i.m25876h(null);
                AbstractC6177em.m21088a(listM25871f);
                List listM25867d = this.f22283i.m25867d();
                this.f22283i.m25872f(null);
                AbstractC6177em.m21088a(listM25867d);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.v2.activity.BeiZiLandingPageActivity$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5908f extends WebViewClient {
        public C5908f() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            BeiZiLandingPageActivity.this.m18996b();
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
                    if (BeiZiLandingPageActivity.this.m18994a(string) && !BeiZiLandingPageActivity.this.m18998b(string)) {
                        BeiZiLandingPageActivity.this.m19005d(string);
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
            if (!BeiZiLandingPageActivity.this.m18994a(str) || BeiZiLandingPageActivity.this.m18998b(str)) {
                return true;
            }
            BeiZiLandingPageActivity.this.m19005d(str);
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m19002c(String str) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m18998b(String str) {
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
}
