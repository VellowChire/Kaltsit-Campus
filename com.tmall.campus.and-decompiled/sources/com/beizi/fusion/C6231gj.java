package com.beizi.fusion;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.widget.BZVideoView;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;

/* JADX INFO: renamed from: com.beizi.fusion.gj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6231gj extends AbstractC6354l3 {

    /* JADX INFO: renamed from: P */
    private ViewGroup f24194P;

    /* JADX INFO: renamed from: Q */
    private View f24195Q;

    /* JADX INFO: renamed from: R */
    private AbstractC6480p1 f24196R;

    /* JADX INFO: renamed from: S */
    private CountDownTimer f24197S;

    /* JADX INFO: renamed from: T */
    private String f24198T;

    /* JADX INFO: renamed from: U */
    private EnumC6486p7 f24199U;

    /* JADX INFO: renamed from: V */
    private int f24200V;

    /* JADX INFO: renamed from: W */
    private int f24201W;

    /* JADX INFO: renamed from: X */
    private WebView f24202X;

    /* JADX INFO: renamed from: Y */
    private InterfaceC6122cm f24203Y;

    /* JADX INFO: renamed from: Z */
    private String f24204Z;

    /* JADX INFO: renamed from: a0 */
    private BZVideoView f24205a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f24206b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f24207c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f24208d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f24209e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f24210f0;

    /* JADX INFO: renamed from: com.beizi.fusion.gj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6231gj.this.m21504S();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {
        public b() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            C6231gj.this.mo19529a(8);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6231gj.this.m21508W();
                C6231gj.this.m21542X();
                if (C6231gj.this.f24922c != null) {
                    C6231gj.this.f24922c.m24289f(C6231gj.this.f24194P, C6231gj.this.f24931l);
                }
                if (C6231gj.this.f24939t) {
                    C6231gj.this.f24940u = true;
                    C6649v3.m24935b().m24939a(C6231gj.this.f24937r);
                }
                if (C6231gj.this.f24196R != null) {
                    C6231gj.this.f24196R.mo20409d();
                }
            } catch (Exception unused) {
                C6231gj.this.mo19529a(11);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e extends WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                if (C6231gj.this.f24194P == null) {
                    C6231gj.this.mo19529a(10);
                    return;
                }
                if (C6231gj.this.f24202X == null) {
                    C6231gj.this.mo19529a(9);
                    return;
                }
                if (!C6231gj.this.f24909E) {
                    C6231gj.this.f24194P.addView(C6231gj.this.f24202X);
                    C6231gj.this.m21500M();
                    C6231gj.this.m21501N();
                    C6231gj.this.m21503P();
                    return;
                }
                if (C6231gj.this.f24910F) {
                    C6231gj.this.m21500M();
                    C6231gj.this.m21501N();
                }
                if (C6231gj.this.f24203Y != null) {
                    C6231gj.this.f24203Y.mo20478e();
                }
            } catch (Exception unused) {
                C6231gj.this.mo19529a(2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            C6231gj.this.mo19529a(2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            C6231gj.this.mo19529a(2);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements BZVideoView.InterfaceC6710i {
        public f() {
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20980a(int i, int i2) {
            C6231gj.this.m21509a(i, i2);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: b */
        public void mo20981b() {
            if (C6231gj.this.f24206b0) {
                return;
            }
            C6231gj.this.f24206b0 = true;
            C6231gj c6231gj = C6231gj.this;
            c6231gj.m22655a(c6231gj.f24205a0, 0);
        }

        @Override // com.beizi.fusion.widget.BZVideoView.InterfaceC6710i
        /* JADX INFO: renamed from: a */
        public void mo20979a() {
            if (C6231gj.this.f24210f0) {
                return;
            }
            C6231gj.this.f24210f0 = true;
            C6231gj c6231gj = C6231gj.this;
            c6231gj.m22655a(c6231gj.f24205a0, 100);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g extends CountDownTimer {
        public g(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (C6231gj.this.f24922c != null) {
                C6231gj.this.f24922c.m24268a(false);
            }
            if (C6231gj.this.f24196R != null) {
                C6231gj.this.f24196R.mo20407b();
            }
            if (C6231gj.this.f24197S != null) {
                C6231gj.this.f24197S.cancel();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (C6231gj.this.f24196R != null) {
                C6231gj.this.f24196R.mo22381a(j);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24226a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f24227b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f24228c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f24229d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f24230e;

        public i(Context context, String str, String str2, String str3, String str4) {
            this.f24226a = context;
            this.f24227b = str;
            this.f24228c = str2;
            this.f24229d = str3;
            this.f24230e = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent(this.f24226a, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", this.f24227b);
                intent.putExtra("privacy_content_key", this.f24228c);
                intent.putExtra("permission_content_key", this.f24229d);
                intent.putExtra("intro_content_key", this.f24230e);
                intent.setFlags(268435456);
                this.f24226a.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24232a;

        public j(int i) {
            this.f24232a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6231gj.this.f24196R.mo20405a(this.f24232a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6231gj.this.m21503P();
        }
    }

    public C6231gj(Context context, ViewGroup viewGroup, View view, String str) {
        super(context, str, EnumC6691wh.NEW_SPLASH);
        this.f24194P = viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m21500M() {
        View viewM21114a;
        FrameLayout frameLayoutM21117b;
        try {
            ViewGroup viewGroup = this.f24194P;
            if (viewGroup != null && (viewGroup instanceof FrameLayout)) {
                Context context = viewGroup.getContext();
                LinearLayout linearLayout = new LinearLayout(this.f24194P.getContext());
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                C6557rn.e eVarM24240I = this.f24922c.m24240I();
                if (!TextUtils.isEmpty(eVarM24240I.m24324a()) && (frameLayoutM21117b = AbstractC6181eq.m21117b(new MutableContextWrapper(context), eVarM24240I)) != null) {
                    linearLayout.addView(frameLayoutM21117b, new FrameLayout.LayoutParams(-2, -2, 17));
                    frameLayoutM21117b.setVisibility(0);
                    frameLayoutM21117b.setOnClickListener(new h());
                }
                C6557rn.e eVarM24292h = this.f24922c.m24292h();
                if (!TextUtils.isEmpty(eVarM24292h.m24324a()) && (viewM21114a = AbstractC6181eq.m21114a(new MutableContextWrapper(this.f24194P.getContext()), eVarM24292h)) != null) {
                    linearLayout.addView(viewM21114a, new FrameLayout.LayoutParams(-2, -2, 17));
                    viewM21114a.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM21114a.getLayoutParams();
                    layoutParams.setMargins(5, 0, 0, 0);
                    layoutParams.gravity = 17;
                    viewM21114a.setLayoutParams(layoutParams);
                }
                ((FrameLayout) this.f24194P).addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                int iM21113a = AbstractC6181eq.m21113a(context, 12.0f);
                layoutParams2.setMargins(0, 0, iM21113a, iM21113a);
                linearLayout.setLayoutParams(layoutParams2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m21501N() {
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn != null && this.f24194P != null) {
                int iM24237F = c6557rn.m24237F();
                if (iM24237F == 2 || iM24237F == 5) {
                    String strM24296j = this.f24922c.m24296j();
                    String strM24298k = this.f24922c.m24298k();
                    String strM24307q = this.f24922c.m24307q();
                    String strM24303o = this.f24922c.m24303o();
                    String strM24302n = !TextUtils.isEmpty(strM24303o) ? strM24303o : this.f24922c.m24302n();
                    String strM24305p = this.f24922c.m24305p();
                    String strM24309r = this.f24922c.m24309r();
                    Context context = this.f24194P.getContext();
                    TextView textView = new TextView(context);
                    textView.setText(Html.fromHtml("应用名称：" + strM24296j + " | 开发者：" + strM24298k + " | 应用版本：" + strM24307q + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
                    textView.setTextSize(2, 6.0f);
                    textView.setTextColor(Color.parseColor("#999999"));
                    textView.setShadowLayer(1.0f, 1.0f, 1.0f, Color.parseColor("#333333"));
                    textView.setPadding(10, 10, 10, 10);
                    textView.setOnClickListener(new i(context, strM24296j, strM24305p, strM24302n, strM24309r));
                    int iM25558i = (AbstractC6743wo.m25558i(context) * 2) / 3;
                    ViewGroup viewGroup = this.f24194P;
                    if (viewGroup instanceof FrameLayout) {
                        ((FrameLayout) viewGroup).addView(textView, new FrameLayout.LayoutParams(iM25558i, -2, 83));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: O */
    private void m21502O() {
        if (this.f24199U == EnumC6486p7.RENDER_PIC && !TextUtils.isEmpty(this.f24198T)) {
            C6549rf.m24132a((Context) null).m24139a(this.f24198T, false, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m21503P() {
        if (this.f24929j) {
            return;
        }
        this.f24926g = true;
        if (this.f24196R != null) {
            Log.e("BeiZisAd", "enter BeiZi ad load");
            this.f24196R.mo20408c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m21504S() {
        try {
            EnumC6486p7 enumC6486p7 = this.f24199U;
            if (enumC6486p7 == EnumC6486p7.RENDER_PIC) {
                if (TextUtils.isEmpty(this.f24198T)) {
                    mo19529a(3);
                    return;
                } else if (this.f24198T.startsWith("http")) {
                    m21505T();
                    return;
                } else {
                    mo19529a(7);
                    return;
                }
            }
            if (enumC6486p7 == EnumC6486p7.RENDER_H5) {
                if (TextUtils.isEmpty(this.f24198T)) {
                    mo19529a(3);
                    return;
                }
                if (this.f24198T.startsWith("http")) {
                    this.f24198T = "<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n  <meta charset=\"UTF-8\">\n  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n  <title>Document</title>\n  <style>\n    html, body { width: 100%; height: 100%; margin: 0; padding: 0 }\n    .material-wrap { overflow: hidden; position: relative; height: 100%; background-repeat: no-repeat; background-position: center center; background-size: cover }\n    .filter-shadow { content: \"\"; position: absolute; z-index: 2; top: -3%; left: -3%; right: -3%; bottom: -3%; background: inherit; filter: blur(10px) }\n    .material-wrap .black-shadow { position: absolute; z-index: 3; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0, 0, 0, .05) }\n    .material-wrap .material { position: absolute; z-index: 3; top: 0; left: 0; width: 100%; height: 100%; background-repeat: no-repeat; background-position: center center; background-size: contain }\n  </style>\n</head>\n<body>\n  <div class=\"material-wrap\" style=\"background-image: url('__IMAGE_SRC_PATH__')\">\n    <div class=\"filter-shadow\"></div>\n    <div class=\"black-shadow\"></div>\n    <div class=\"material\" style=\"background-image: url('__IMAGE_SRC_PATH__')\"></div>\n  </div>\n</body>\n</html>\n".replaceAll("__IMAGE_SRC_PATH__", this.f24198T);
                }
                m21507V();
                return;
            }
            if (enumC6486p7 != EnumC6486p7.RENDER_VIDEO) {
                mo19529a(3);
                return;
            }
            if (TextUtils.isEmpty(this.f24204Z)) {
                mo19529a(3);
            } else if (this.f24204Z.startsWith("http")) {
                m21506U();
            } else {
                mo19529a(7);
            }
        } catch (Exception unused) {
            mo19529a(3);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m21505T() {
        ImageView imageView;
        if (this.f24909E) {
            try {
                imageView = new ImageView(this.f24194P.getContext());
                try {
                    this.f24194P.addView(imageView);
                    if (this.f24912H) {
                        imageView.setAlpha(0.0f);
                    }
                    if (!this.f24910F) {
                        m21500M();
                        m21501N();
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                imageView = null;
            }
        } else {
            imageView = null;
        }
        C6549rf.m24132a((Context) null).m24138a(this.f24198T, new d(imageView));
    }

    /* JADX INFO: renamed from: U */
    private void m21506U() {
        try {
            if (this.f24194P == null) {
                mo19529a(10);
                return;
            }
            int i2 = this.f24200V;
            int i3 = this.f24201W;
            if (i3 <= 0) {
                i3 = -1;
            }
            this.f24205a0 = new BZVideoView(this.f24920a);
            this.f24205a0.setLayoutParams(new FrameLayout.LayoutParams(i2, i3));
            this.f24194P.setBackgroundColor(Color.parseColor("#000000"));
            this.f24194P.addView(this.f24205a0);
            C6557rn c6557rn = this.f24922c;
            boolean zM24301m0 = c6557rn != null ? c6557rn.m24301m0() : false;
            this.f24205a0.setPlayProgressCallback(new f());
            this.f24205a0.initVideoResource(this.f24204Z, null, zM24301m0);
            m21500M();
            m21501N();
            if (!this.f24909E) {
                m21503P();
                return;
            }
            InterfaceC6122cm interfaceC6122cm = this.f24203Y;
            if (interfaceC6122cm != null) {
                interfaceC6122cm.mo20478e();
            }
        } catch (Exception unused) {
            mo19529a(8);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m21507V() {
        ViewGroup viewGroup = this.f24194P;
        if (viewGroup == null) {
            mo19529a(10);
            return;
        }
        WebView webView = new WebView(viewGroup.getContext());
        this.f24202X = webView;
        AbstractC6449nq.m23449c(webView);
        if (this.f24909E) {
            this.f24194P.addView(this.f24202X);
            if (!this.f24910F) {
                m21500M();
                m21501N();
            }
        }
        this.f24202X.setWebViewClient(new e());
        this.f24202X.loadDataWithBaseURL(null, this.f24198T, "text/html", "UTF-8", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m21508W() {
        View view = this.f24195Q;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    /* JADX INFO: renamed from: Q */
    public void m21540Q() {
        try {
            this.f24922c.m24278c(true);
            this.f24922c.m24273b(m22648B());
            this.f24922c.m24263a(this.f24194P, "100", BasicPushStatus.SUCCESS_CODE, "105", "206", String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f24928i, this.f24931l);
            this.f24928i = true;
            AbstractC6480p1 abstractC6480p1 = this.f24196R;
            if (abstractC6480p1 == null) {
                return;
            }
            abstractC6480p1.mo20404a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: R */
    public BZVideoView m21541R() {
        return this.f24205a0;
    }

    /* JADX INFO: renamed from: X */
    public void m21542X() {
        CountDownTimer countDownTimer = this.f24197S;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (this.f24933n <= 0) {
            this.f24933n = 5;
        }
        g gVar = new g(this.f24933n * 1000, 200L);
        this.f24197S = gVar;
        gVar.start();
    }

    /* JADX INFO: renamed from: b */
    public void m21548b(int i2, int i3) {
        this.f24200V = i2;
        this.f24201W = i3;
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: c */
    public void mo21550c() {
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn != null) {
                c6557rn.m24268a(false);
            }
            AbstractC6480p1 abstractC6480p1 = this.f24196R;
            if (abstractC6480p1 != null) {
                abstractC6480p1.mo20407b();
            }
            CountDownTimer countDownTimer = this.f24197S;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21547a(AbstractC6480p1 abstractC6480p1) {
        this.f24196R = abstractC6480p1;
    }

    /* JADX INFO: renamed from: a */
    public void m21544a(View view) {
        ViewGroup viewGroup = this.f24194P;
        if (viewGroup == null) {
            mo19529a(11);
        } else {
            this.f24195Q = view;
            viewGroup.post(new c());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21549b(View.OnTouchListener onTouchListener) {
        WebView webView = this.f24202X;
        if (webView != null) {
            webView.setOnTouchListener(onTouchListener);
            return;
        }
        ViewGroup viewGroup = this.f24194P;
        if (viewGroup != null) {
            viewGroup.setOnTouchListener(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21545a(InterfaceC6122cm interfaceC6122cm) {
        this.f24203Y = interfaceC6122cm;
        m21504S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21509a(int i2, int i3) {
        double d2 = i3;
        double d3 = i2;
        if (d2 >= 0.25d * d3) {
            try {
                if (!this.f24207c0) {
                    this.f24207c0 = true;
                    m22655a(this.f24205a0, 25);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (d2 >= 0.5d * d3 && !this.f24208d0) {
            this.f24208d0 = true;
            m22655a(this.f24205a0, 50);
        }
        if (d2 < d3 * 0.75d || this.f24209e0) {
            return;
        }
        this.f24209e0 = true;
        m22655a(this.f24205a0, 75);
    }

    /* JADX INFO: renamed from: a */
    public void m21543a(View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            return;
        }
        WebView webView = this.f24202X;
        if (webView != null) {
            webView.setOnTouchListener(onTouchListener);
            return;
        }
        ViewGroup viewGroup = this.f24194P;
        if (viewGroup != null) {
            viewGroup.setOnTouchListener(onTouchListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21546a(C6245h5 c6245h5, int i2) {
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn != null && this.f24194P != null) {
                c6557rn.m24278c(true);
                this.f24922c.m24273b(m22648B());
                this.f24922c.m24261a(this.f24194P, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f24928i, this.f24931l, i2);
                this.f24928i = true;
                AbstractC6480p1 abstractC6480p1 = this.f24196R;
                if (abstractC6480p1 == null) {
                    return;
                }
                abstractC6480p1.mo20404a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i2) {
        if (this.f24196R == null || this.f24929j || this.f24926g) {
            return;
        }
        this.f24929j = true;
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new j(i2));
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19532a(C6557rn c6557rn) {
        this.f24933n = c6557rn.m24243L();
        this.f24198T = c6557rn.m24241J();
        this.f24204Z = c6557rn.m24290f0();
        this.f24199U = c6557rn.m24242K();
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        if (this.f24909E) {
            this.f24914J.post(new k());
            m21502O();
        } else {
            Handler handler = this.f24914J;
            if (handler != null) {
                handler.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gj$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f24214a;

        /* JADX INFO: renamed from: com.beizi.fusion.gj$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f24216a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f24217b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ ImageView f24218c;

            /* JADX INFO: renamed from: com.beizi.fusion.gj$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25931a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ BitmapDrawable f24220a;

                public RunnableC25931a(BitmapDrawable bitmapDrawable) {
                    this.f24220a = bitmapDrawable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ImageView imageView;
                    try {
                        BitmapDrawable bitmapDrawable = this.f24220a;
                        if (bitmapDrawable == null || (imageView = a.this.f24218c) == null) {
                            return;
                        }
                        imageView.setBackground(bitmapDrawable);
                    } catch (Throwable unused) {
                    }
                }
            }

            public a(Context context, Bitmap bitmap, ImageView imageView) {
                this.f24216a = context;
                this.f24217b = bitmap;
                this.f24218c = imageView;
            }

            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmap;
                try {
                    Context context = this.f24216a;
                    if (context == null || (bitmap = this.f24217b) == null) {
                        return;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(AbstractC6605tf.m24638a(context, bitmap, 20.0f));
                    if (C6231gj.this.f24914J != null) {
                        C6231gj.this.f24914J.post(new RunnableC25931a(bitmapDrawable));
                    }
                } catch (Exception unused) {
                }
            }
        }

        public d(ImageView imageView) {
            this.f24214a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            ViewGroup.LayoutParams layoutParams;
            try {
                if (C6231gj.this.f24194P == null) {
                    C6231gj.this.mo19529a(10);
                    return;
                }
                if (bitmap == null) {
                    C6231gj.this.mo19529a(8);
                    return;
                }
                Log.e("BeiZisAd", "renderImageView onBitmapLoaded");
                Context context = C6231gj.this.f24194P.getContext();
                float width = (float) ((((double) bitmap.getWidth()) * 1.0d) / ((double) bitmap.getHeight()));
                int i = C6231gj.this.f24200V;
                int i2 = C6231gj.this.f24201W > 0 ? C6231gj.this.f24201W : (int) (i / width);
                ImageView imageView = C6231gj.this.f24909E ? this.f24214a : new ImageView(context);
                if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
                    layoutParams.width = i;
                    layoutParams.height = i2;
                    imageView.setLayoutParams(layoutParams);
                }
                float fAbs = Math.abs(((float) ((((double) i) * 1.0d) / ((double) i2))) - width);
                if (fAbs > 0.1f) {
                    C6750x3.m25674c().m25679e().execute(new a(context, bitmap, imageView));
                } else if (fAbs > 0.07d) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                imageView.setImageBitmap(bitmap);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i2);
                if (!C6231gj.this.f24909E) {
                    C6231gj.this.f24194P.addView(imageView, layoutParams2);
                    C6231gj.this.m21500M();
                    C6231gj.this.m21501N();
                    C6231gj.this.m21503P();
                    return;
                }
                imageView.setLayoutParams(layoutParams2);
                if (C6231gj.this.f24912H) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                }
                if (C6231gj.this.f24910F) {
                    C6231gj.this.m21500M();
                    C6231gj.this.m21501N();
                }
                if (C6231gj.this.f24203Y != null) {
                    C6231gj.this.f24203Y.mo20478e();
                }
            } catch (Exception unused) {
                C6231gj.this.mo19529a(8);
            }
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            if (C6231gj.this.f24909E) {
                try {
                    ImageView imageView = this.f24214a;
                    if (imageView != null) {
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        this.f24214a.setImageResource(C5985R.drawable.beizi_bg_place_holder);
                        if (C6231gj.this.f24912H) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f24214a, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.start();
                        }
                    }
                    if (C6231gj.this.f24910F) {
                        C6231gj.this.m21500M();
                        C6231gj.this.m21501N();
                    }
                    if (C6231gj.this.f24203Y != null) {
                        C6231gj.this.f24203Y.mo20478e();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            C6231gj.this.mo19529a(8);
        }
    }
}
