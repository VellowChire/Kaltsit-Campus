package com.byazt.p452iz;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.byazt.ivl.C8457mj;
import com.byazt.kmn.C8661a;
import com.byazt.lra.C8857vf;
import com.byazt.lra.InterfaceC8855i;
import com.byazt.lrx.SSWebView;
import com.byazt.mzf.C9041a;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7075fj;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7118vf;
import com.byazt.p278bf.C7178y;
import com.byazt.p326dk.C7521vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p349el.C7646t;
import com.byazt.p353ep.C7669a;
import com.byazt.p364fe.C7762a;
import com.byazt.p377fu.C7887t;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p542nh.C9141vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9419xj;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p810zg.C11067vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11149yz;
import com.byazt.sto.C10008a;
import com.byazt.sto.C10012vf;
import com.byazt.vev.C10324dt;
import com.byazt.xtd.TTViewStub;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import com.byazt.yvs.C11012y;
import com.byazt.yzq.UgenBanner;
import com.byazt.zjs.C11074a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME, 2414})
public abstract class BaseLandingPageActivity extends BaseThemeActivity implements InterfaceC8855i {

    /* JADX INFO: renamed from: a */
    public String f37300a;

    /* JADX INFO: renamed from: ab */
    public boolean f37301ab;

    /* JADX INFO: renamed from: cp */
    public SSWebView f37303cp;

    /* JADX INFO: renamed from: cz */
    public TextView f37304cz;

    /* JADX INFO: renamed from: dt */
    public int f37305dt;

    /* JADX INFO: renamed from: e */
    public TTProgressBar f37306e;

    /* JADX INFO: renamed from: fo */
    public String f37308fo;

    /* JADX INFO: renamed from: g */
    public TTViewStub f37309g;

    /* JADX INFO: renamed from: gn */
    public AbstractC10633vf f37310gn;

    /* JADX INFO: renamed from: h */
    public ImageView f37311h;

    /* JADX INFO: renamed from: i */
    public Activity f37312i;

    /* JADX INFO: renamed from: jq */
    public C8574w f37313jq;

    /* JADX INFO: renamed from: ju */
    public String f37314ju;

    /* JADX INFO: renamed from: lg */
    public ImageView f37316lg;

    /* JADX INFO: renamed from: mj */
    public TTViewStub f37319mj;

    /* JADX INFO: renamed from: n */
    public TextView f37321n;

    /* JADX INFO: renamed from: ot */
    public C10864dt f37322ot;

    /* JADX INFO: renamed from: p */
    public C10324dt f37323p;

    /* JADX INFO: renamed from: po */
    public UgenBanner f37324po;

    /* JADX INFO: renamed from: pw */
    public C7555a f37325pw;

    /* JADX INFO: renamed from: qa */
    public TextView f37326qa;

    /* JADX INFO: renamed from: r */
    public View f37327r;

    /* JADX INFO: renamed from: t */
    public String f37329t;

    /* JADX INFO: renamed from: tn */
    public C9041a f37331tn;

    /* JADX INFO: renamed from: vf */
    public String f37332vf;

    /* JADX INFO: renamed from: w */
    public TTViewStub f37333w;

    /* JADX INFO: renamed from: ww */
    public C9397gn f37334ww;

    /* JADX INFO: renamed from: y */
    public TTViewStub f37336y;

    /* JADX INFO: renamed from: yz */
    public Button f37337yz;

    /* JADX INFO: renamed from: z */
    public boolean f37338z;

    /* JADX INFO: renamed from: mp */
    public boolean f37320mp = false;

    /* JADX INFO: renamed from: l */
    public int f37315l = 0;

    /* JADX INFO: renamed from: c */
    public boolean f37302c = false;

    /* JADX INFO: renamed from: td */
    public JSONArray f37330td = null;

    /* JADX INFO: renamed from: f */
    public String f37307f = "立即下载";

    /* JADX INFO: renamed from: mg */
    public AtomicBoolean f37318mg = new AtomicBoolean(true);

    /* JADX INFO: renamed from: m */
    public long f37317m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: s */
    public final Map<String, InterfaceC8941t> f37328s = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: xj */
    public InterfaceC8942vf f37335xj = new InterfaceC8942vf() { // from class: com.byazt.iz.BaseLandingPageActivity.1
        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29633vf() {
            BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
            baseLandingPageActivity.m38787a(baseLandingPageActivity.m38794vf());
            C8857vf.m41245vf(BaseLandingPageActivity.this.f37332vf);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29634vf(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.m38787a("下载中...");
            C8857vf.m41246vf(BaseLandingPageActivity.this.f37332vf, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: a */
        public void mo29631a(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.m38787a("暂停");
            C8857vf.m41242a(BaseLandingPageActivity.this.f37332vf, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: t */
        public void mo29632t(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.m38787a("下载失败");
            C8857vf.m41244t(BaseLandingPageActivity.this.f37332vf, j, j2);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29635vf(long j, String str, String str2) {
            BaseLandingPageActivity.this.m38787a("点击安装");
            C8857vf.m41241a(BaseLandingPageActivity.this.f37332vf);
        }

        @Override // com.byazt.p521mh.InterfaceC8942vf
        /* JADX INFO: renamed from: vf */
        public void mo29636vf(String str, String str2) {
            BaseLandingPageActivity.this.m38787a("点击打开");
            C8857vf.m41243t(BaseLandingPageActivity.this.f37332vf);
        }
    };

    /* JADX INFO: renamed from: i */
    public void mo38791i() {
    }

    /* JADX INFO: renamed from: mj */
    public abstract View mo38792mj();

    /* JADX INFO: renamed from: vf */
    public void mo38796vf(Bundle bundle) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo38799vf(String str) {
    }

    /* JADX INFO: renamed from: vf */
    public String m38794vf() {
        C7088k c7088k = this.f37357fj;
        if (c7088k != null && !TextUtils.isEmpty(c7088k.m28526yr())) {
            this.f37307f = this.f37357fj.m28526yr();
        }
        return this.f37307f;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m38785a();
    }

    /* JADX INFO: renamed from: a */
    public void m38785a() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || c7088k.mo28209g() != 4) {
            return;
        }
        TTViewStub tTViewStub = this.f37309g;
        if (tTViewStub != null) {
            tTViewStub.setVisibility(0);
        }
        Button button = (Button) findViewById(2114387729);
        this.f37337yz = button;
        if (button != null) {
            m38787a(m38794vf());
            if (this.f37310gn == null) {
                this.f37310gn = C7178y.m29416vf(this.f37312i, this.f37357fj, TextUtils.isEmpty(this.f37329t) ? C11136po.m54552vf(this.f37305dt) : this.f37329t);
            }
            this.f37310gn.mo41816vf(this.f37312i, false);
            this.f37310gn.mo41814vf(C10635y.m51845vf(this.f37357fj));
            this.f37310gn.mo51826w(true);
            this.f37310gn.mo41807dt(this.f37320mp);
            this.f37310gn.mo41820vf(this.f37335xj, false);
            C10012vf c10012vf = new C10012vf(this.f37312i, this.f37357fj, "embeded_ad_landingpage", this.f37305dt);
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48080t(true);
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48093vf(true);
            ((C9957vf) c10012vf.m48344vf(C9957vf.class)).m48087vf((InterfaceC8941t) this.f37310gn);
            this.f37337yz.setOnClickListener(c10012vf);
            this.f37337yz.setOnTouchListener(c10012vf);
            TextView textView = this.f37321n;
            if (textView != null) {
                textView.setOnClickListener(c10012vf);
                this.f37321n.setOnTouchListener(c10012vf);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38798vf(final C7555a.vf vfVar, boolean z) {
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.f37311h = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.iz.BaseLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.mo38793t();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.f37316lg = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.iz.BaseLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.mo38788dt();
                }
            });
        }
        TextView textView = (TextView) findViewById(2114387952);
        this.f37326qa = textView;
        if (textView != null) {
            textView.setText(TextUtils.isEmpty(this.f37314ju) ? "广告" : this.f37314ju);
        }
        TextView textView2 = (TextView) findViewById(2114387627);
        this.f37304cz = textView2;
        if (textView2 != null) {
            C7088k c7088k = this.f37357fj;
            if (c7088k != null && c7088k.m28319nn() != null) {
                this.f37357fj.m28319nn().m44045vf("landing_page");
            }
            this.f37304cz.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.iz.BaseLandingPageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.m38797vf(vfVar);
                }
            });
        }
        mo38795vf(4);
    }

    /* JADX INFO: renamed from: t */
    public void mo38793t() {
        if (C11112ab.m54286vf(this.f37303cp)) {
            return;
        }
        C9041a c9041a = this.f37331tn;
        if (c9041a != null) {
            c9041a.m42517vf(0);
        }
        onBackPressed();
    }

    /* JADX INFO: renamed from: dt */
    public void mo38788dt() {
        mo38799vf("detail_skip");
        finish();
    }

    /* JADX INFO: renamed from: vf */
    public void m38797vf(C7555a.vf vfVar) {
        if (this.f37357fj == null || isFinishing()) {
            return;
        }
        if (this.f37325pw == null) {
            m38786a(vfVar);
        }
        C7555a c7555a = this.f37325pw;
        if (c7555a != null) {
            c7555a.showDislikeDialog();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38786a(C7555a.vf vfVar) {
        try {
            C7555a c7555a = new C7555a(this.f37312i, this.f37357fj.m28319nn(), this.f37329t, true, C8661a.m40081vf());
            this.f37325pw = c7555a;
            C7887t.m34887vf(this.f37312i, this.f37357fj, c7555a);
            this.f37325pw.setDislikeInteractionCallback(vfVar);
        } catch (Exception e) {
            C8826qa.m41126t(e.getMessage());
        }
    }

    @Override // com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        mo38789fo();
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f37329t = intent.getStringExtra("event_tag");
        this.f37332vf = intent.getStringExtra(MediationConstant.EXTRA_ADID);
        this.f37305dt = intent.getIntExtra("landing_page_source", -1);
        this.f37338z = intent.getBooleanExtra("is_outer_click", false);
        this.f37308fo = intent.getStringExtra("url");
        this.f37320mp = intent.getBooleanExtra("web_dl_factors", false) && !TextUtils.isEmpty(this.f37308fo) && this.f37308fo.contains("chengzijianzhan");
        this.f37308fo = C11136po.m54474a(this.f37357fj, this.f37308fo);
        this.f37314ju = intent.getStringExtra("title");
        this.f37315l = intent.getIntExtra("get_phone_num_status", 0);
        this.f37302c = intent.getBooleanExtra("video_is_auto_play", true);
        C7088k c7088k = this.f37357fj;
        if (c7088k == null) {
            finish();
            return;
        }
        this.f37300a = c7088k.mo28488w_();
        this.f37312i = this;
        mo38796vf(bundle);
        try {
            C9390c.m44360vf(this.f37312i);
        } catch (Throwable unused) {
        }
        View viewMo38792mj = mo38792mj();
        this.f37327r = viewMo38792mj;
        setContentView(viewMo38792mj);
        mo38791i();
        mo38801w();
        if (this.f37357fj.m28222gn() || !Build.BRAND.equalsIgnoreCase("xiaomi") || Build.VERSION.SDK_INT < 36) {
            return;
        }
        this.f37327r.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.iz.BaseLandingPageActivity.6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                View view = BaseLandingPageActivity.this.f37327r;
                if (view != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float fM54239fo = C11112ab.m54239fo((Context) null);
                    if (iArr[1] <= 0) {
                        view.setPadding(0, (int) fM54239fo, 0, 0);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m38800vf(boolean z) {
        C10863a.m53018vf(this.f37312i).m53022vf(z).m53021a(false).m53024vf(this.f37303cp);
        SSWebView sSWebView = this.f37303cp;
        Context applicationContext = getApplicationContext();
        C7088k c7088k = this.f37357fj;
        sSWebView.addJavascriptInterface(new C11067vf(sSWebView, applicationContext, c7088k != null ? c7088k.mo28301mj() : this.f37315l, this.f37357fj), "CCWifiJSBridge");
        this.f37313jq = new C8574w(this.f37357fj, this.f37303cp).m39636a(true).m39635a(System.currentTimeMillis()).m39639dt(this.f37303cp.getCreateDuration());
        m38784z();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adid", this.f37332vf);
            jSONObject.put("url", this.f37308fo);
            jSONObject.put("web_title", this.f37314ju);
            jSONObject.put("is_multi_process", C7669a.m33293vf());
            jSONObject.put("event_tag", this.f37329t);
        } catch (JSONException unused) {
        }
        this.f37313jq.m39654vf(jSONObject);
        m38780l();
        C10864dt c10864dt = new C10864dt(this.f37312i, this.f37334ww, this.f37332vf, this.f37313jq, this.f37323p) { // from class: com.byazt.iz.BaseLandingPageActivity.7

            /* JADX INFO: renamed from: g */
            public final long f37347g = System.currentTimeMillis();

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                    if (baseLandingPageActivity.f37306e != null && !baseLandingPageActivity.isFinishing()) {
                        BaseLandingPageActivity.this.f37306e.setVisibility(8);
                    }
                    if (webView != null) {
                        webView.evaluateJavascript(BaseLandingPageActivity.m38783vf(this.f37347g), null);
                    }
                } catch (Throwable unused2) {
                }
            }
        };
        this.f37322ot = c10864dt;
        this.f37303cp.setWebViewClient(c10864dt);
        C11113c.m54300vf(this.f37303cp, C9414td.f41929dt, C7088k.m28105i(this.f37357fj));
        this.f37303cp.setMixedContentMode(0);
        this.f37303cp.setWebChromeClient(new C10865t(this.f37334ww, this.f37313jq) { // from class: com.byazt.iz.BaseLandingPageActivity.8
            @Override // com.byazt.xyy.C10865t, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                if (baseLandingPageActivity.f37306e == null || baseLandingPageActivity.isFinishing()) {
                    return;
                }
                if (i == 100 && BaseLandingPageActivity.this.f37306e.isShown()) {
                    BaseLandingPageActivity.this.f37306e.setVisibility(8);
                } else {
                    BaseLandingPageActivity.this.f37306e.setProgress(i);
                }
            }
        });
        this.f37303cp.setDownloadListener(new C8483vf(this.f37328s, this.f37357fj, this.f37312i, this.f37329t, this.f37320mp));
        this.f37303cp.setVisibility(0);
        this.f37313jq.m39644t(System.currentTimeMillis());
        this.f37303cp.loadUrl(this.f37308fo);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C9041a c9041a = this.f37331tn;
        if (c9041a != null) {
            c9041a.m42518vf(this.f37312i, this.f37357fj);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m38784z() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null) {
            return;
        }
        this.f37323p = C10324dt.m50436vf(this.f37312i, c7088k, this.f37308fo);
    }

    /* JADX INFO: renamed from: l */
    private void m38780l() {
        if (this.f37303cp == null) {
            return;
        }
        m38779ju();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f37357fj);
        C9397gn c9397gn = new C9397gn(this.f37312i);
        this.f37334ww = c9397gn;
        c9397gn.m44531dt(this.f37338z);
        this.f37334ww.m44518a(this.f37303cp).m44580vf(this.f37357fj).m44572t(arrayList).m44519a(this.f37332vf).m44528dt(this.f37300a).m44570t(this.f37305dt).m44595vf(this.f37329t).m44545i(C11136po.m54545tn(this.f37357fj)).m44592vf(this.f37303cp).m44598vf(true).m44517a(C10635y.m51845vf(this.f37357fj)).m44591vf(this);
    }

    /* JADX INFO: renamed from: ju */
    private void m38779ju() {
        C7088k c7088k = this.f37357fj;
        if (c7088k == null || this.f37303cp == null) {
            return;
        }
        String strMo28330ot = c7088k.mo28330ot();
        if (TextUtils.isEmpty(strMo28330ot)) {
            return;
        }
        C9141vf.m42910vf(strMo28330ot, this.f37303cp.getInnerIWebView());
    }

    /* JADX INFO: renamed from: w */
    public void mo38801w() {
        C8567dt.m39481vf(this.f37357fj, getClass().getName());
        C8567dt.m39447a(this.f37357fj);
        this.f37331tn = new C9041a(this.f37313jq.m39645vf());
    }

    /* JADX INFO: renamed from: vf */
    public void mo38795vf(int i) {
        if (C7088k.m28103dt(this.f37357fj)) {
            C11112ab.m54270vf((View) this.f37316lg, 4);
        } else if (C7088k.m28103dt(this.f37357fj)) {
            C11112ab.m54270vf((View) this.f37316lg, i);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C9041a c9041a = this.f37331tn;
        if (c9041a != null) {
            c9041a.m42517vf(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        C7646t c7646tM33134vf = C7646t.m33134vf();
        C7088k c7088k = this.f37357fj;
        c7646tM33134vf.m33148vf(this, c7088k, C11136po.m54530pw(c7088k));
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C9397gn c9397gn = this.f37334ww;
        if (c9397gn != null) {
            c9397gn.m44541gn();
        }
        for (Map.Entry<String, InterfaceC8941t> entry : this.f37328s.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue();
            }
        }
        C10864dt c10864dt = this.f37322ot;
        if (c10864dt != null) {
            c10864dt.m53031t();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38787a(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.f37337yz) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.byazt.iz.BaseLandingPageActivity.9
            @Override // java.lang.Runnable
            public void run() {
                BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                if (baseLandingPageActivity.f37337yz == null || baseLandingPageActivity.isFinishing()) {
                    return;
                }
                BaseLandingPageActivity.this.f37337yz.setText(str);
            }
        });
    }

    @Override // android.app.Activity
    public void onResume() {
        String strM28340pe;
        super.onResume();
        Window window = getWindow();
        if (this.f37317m == Long.MIN_VALUE) {
            this.f37317m = System.currentTimeMillis();
        }
        if (window != null) {
            C11012y.m53799vf(window.getDecorView());
        }
        C9397gn c9397gn = this.f37334ww;
        if (c9397gn != null) {
            c9397gn.m44556mg();
            this.f37334ww.m44610vf(new SSWebView.InterfaceC8859a() { // from class: com.byazt.iz.BaseLandingPageActivity.10
                @Override // com.byazt.lrx.SSWebView.InterfaceC8859a
                /* JADX INFO: renamed from: vf */
                public void mo34601vf(int i) {
                    BaseLandingPageActivity.this.f37334ww.m44605vf(i);
                }
            });
        }
        AbstractC10633vf abstractC10633vf = this.f37310gn;
        if (abstractC10633vf != null) {
            abstractC10633vf.mo41805a();
        }
        for (Map.Entry<String, InterfaceC8941t> entry : this.f37328s.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().mo41805a();
            }
        }
        C8574w c8574w = this.f37313jq;
        if (c8574w != null) {
            c8574w.m39640dt();
        }
        C10864dt c10864dt = this.f37322ot;
        if (c10864dt != null) {
            c10864dt.m53029a(true);
        }
        m38790g();
        if (this.f37357fj == null || !m38781lg()) {
            return;
        }
        if (this.f37324po == null) {
            this.f37324po = new UgenBanner(this);
        }
        addContentView(this.f37324po, new ViewGroup.LayoutParams(-1, -2));
        this.f37301ab = true;
        C7083i c7083iMo28284lg = this.f37357fj.mo28284lg();
        if (c7083iMo28284lg != null) {
            strM28340pe = c7083iMo28284lg.m28041t();
        } else {
            strM28340pe = this.f37357fj.m28340pe();
        }
        String str = strM28340pe;
        this.f37324po.setTopMargin(C11112ab.m54256t(this, 50.0f));
        this.f37324po.m53859vf(m38778h(), this.f37357fj, new C10008a(this, this.f37357fj, this.f37329t, this.f37305dt), str, this.f37357fj.mo28422v_(), "立即打开", true);
    }

    /* JADX INFO: renamed from: h */
    private C7521vf m38778h() {
        C7065cz c7065czMo28227h = this.f37357fj.mo28227h();
        if (c7065czMo28227h == null) {
            return null;
        }
        String strM27677w = c7065czMo28227h.m27677w();
        if (TextUtils.isEmpty(strM27677w)) {
            return null;
        }
        C7521vf c7521vf = new C7521vf();
        c7521vf.m32187t(strM27677w);
        c7521vf.m32184a(c7065czMo28227h.m27669mj());
        c7521vf.m32190vf(strM27677w);
        return c7521vf;
    }

    /* JADX INFO: renamed from: lg */
    private boolean m38781lg() {
        C7065cz c7065czMo28227h = this.f37357fj.mo28227h();
        if (c7065czMo28227h == null) {
            return false;
        }
        c7065czMo28227h.m27675vf(true);
        int iM27670t = c7065czMo28227h.m27670t();
        return (iM27670t == 1 || iM27670t == 2) && !this.f37301ab;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        C8574w c8574w = this.f37313jq;
        if (c8574w != null) {
            c8574w.m39641i();
        }
        C7646t.m33134vf().m33140a((Context) this, this.f37357fj, false);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (mo38802y()) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: renamed from: y */
    public boolean mo38802y() {
        try {
            if ((C7088k.m28103dt(this.f37357fj) || C7075fj.m27850vf(this.f37357fj)) && C11112ab.m54286vf(this.f37303cp)) {
                return true;
            }
            C9041a c9041a = this.f37331tn;
            if (c9041a != null) {
                return c9041a.m42515a(this.f37312i, this.f37357fj);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        C11074a c11074a;
        super.onDestroy();
        C8574w c8574w = this.f37313jq;
        if (c8574w != null) {
            c8574w.m39642mj();
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        SSWebView sSWebView = this.f37303cp;
        if (sSWebView != null) {
            C9141vf.m42906vf(sSWebView);
            C9419xj.m44853vf(this.f37312i, this.f37303cp);
            C9419xj.m44854vf(this.f37303cp);
        }
        this.f37303cp = null;
        C10324dt c10324dt = this.f37323p;
        if (c10324dt != null) {
            c10324dt.m50443dt();
        }
        C9397gn c9397gn = this.f37334ww;
        if (c9397gn != null) {
            c9397gn.m44561n();
        }
        AbstractC10633vf abstractC10633vf = this.f37310gn;
        if (abstractC10633vf != null) {
            abstractC10633vf.mo41811t();
        }
        for (Map.Entry<String, InterfaceC8941t> entry : this.f37328s.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().mo41811t();
            }
        }
        this.f37328s.clear();
        C8574w c8574w2 = this.f37313jq;
        if (c8574w2 != null) {
            c8574w2.m39656w();
        }
        UgenBanner ugenBanner = this.f37324po;
        if (ugenBanner != null) {
            ugenBanner.m53857vf();
        }
        C7088k c7088k = this.f37357fj;
        if (c7088k == null) {
            return;
        }
        C7065cz c7065czMo28227h = c7088k.mo28227h();
        if (c7065czMo28227h != null) {
            c7065czMo28227h.m27675vf(false);
        }
        if (!this.f37357fj.m28540zi() || this.f37357fj.m28494wq() < 0 || (c11074a = (C11074a) C9407ot.m44698vf(this.f37357fj.mo28330ot(), C11074a.class)) == null) {
            return;
        }
        boolean z = System.currentTimeMillis() - this.f37317m >= ((long) this.f37357fj.m28494wq()) * 1000;
        if (z) {
            C8567dt.m39480vf(this.f37357fj, 4);
        }
        c11074a.m54026vf(z ? 5 : 6, null);
    }

    @Override // com.byazt.lra.InterfaceC8855i
    /* JADX INFO: renamed from: vf */
    public void mo38321vf(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.f37330td = jSONArray;
        m38790g();
    }

    /* JADX INFO: renamed from: g */
    public void m38790g() {
        if (this.f37357fj == null) {
            return;
        }
        JSONArray jSONArrayM38782t = m38782t(this.f37308fo);
        int iM54514l = C11136po.m54514l(this.f37357fj);
        int iM54586z = C11136po.m54586z(this.f37357fj);
        InterfaceC9408p<C8573vf> interfaceC9408pM44358vf = C9390c.m44358vf();
        if (jSONArrayM38782t == null || interfaceC9408pM44358vf == null || iM54514l <= 0 || iM54586z <= 0) {
            return;
        }
        C7101oi c7101oi = new C7101oi();
        c7101oi.f29445w = jSONArrayM38782t;
        C7762a c7762aM28208fy = this.f37357fj.m28208fy();
        if (c7762aM28208fy == null) {
            return;
        }
        interfaceC9408pM44358vf.mo44458vf(C11149yz.m54694a(c7762aM28208fy).m34131t(6).m34141vf(), c7101oi, iM54586z, new InterfaceC9408p.a() { // from class: com.byazt.iz.BaseLandingPageActivity.2
            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38803vf(int i, String str, C7058a c7058a) {
                BaseLandingPageActivity.this.mo38795vf(0);
                c7058a.m27567vf(i);
                C7058a.m27551vf(c7058a);
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                if (c7118vf != null) {
                    try {
                        BaseLandingPageActivity.this.f37318mg.set(false);
                        BaseLandingPageActivity.this.f37334ww.m44597vf(c7118vf.m28916t());
                    } catch (Exception unused) {
                        BaseLandingPageActivity.this.mo38795vf(0);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private JSONArray m38782t(String str) {
        int i;
        JSONArray jSONArray = this.f37330td;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.f37330td;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?id=");
        int iIndexOf2 = str.indexOf("&");
        if (iIndexOf == -1 || iIndexOf2 == -1 || (i = iIndexOf + 4) >= iIndexOf2) {
            return null;
        }
        String strSubstring = str.substring(i, iIndexOf2);
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(strSubstring);
        return jSONArray2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m38783vf(long j) {
        return "const existingScript = document.getElementById('" + j + "');if (!existingScript) {var script = document.createElement('script');script.id = '" + j + "';script.src = '" + ("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/stylex-infra-mono/landing-sdk/index.js?t=" + System.currentTimeMillis()) + "';document.head?.appendChild(script);}";
    }

    /* JADX INFO: renamed from: fo */
    public void mo38789fo() {
        C8457mj.m38675vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.iz.BaseLandingPageActivity$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME, 1927})
    public static class C8483vf implements DownloadListener {

        /* JADX INFO: renamed from: a */
        public C7088k f37352a;

        /* JADX INFO: renamed from: dt */
        public String f37353dt;

        /* JADX INFO: renamed from: i */
        public boolean f37354i;

        /* JADX INFO: renamed from: t */
        public Context f37355t;

        /* JADX INFO: renamed from: vf */
        public Map<String, InterfaceC8941t> f37356vf;

        public C8483vf(Map<String, InterfaceC8941t> map, C7088k c7088k, Context context, String str, boolean z) {
            this.f37356vf = map;
            this.f37352a = c7088k;
            this.f37355t = context;
            this.f37353dt = str;
            this.f37354i = z;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            Map<String, InterfaceC8941t> map = this.f37356vf;
            if (map != null && map.containsKey(str)) {
                InterfaceC8941t interfaceC8941t = this.f37356vf.get(str);
                if (interfaceC8941t != null) {
                    interfaceC8941t.mo41821vf(C11136po.m54482cp(this.f37352a), false);
                    return;
                }
                return;
            }
            InterfaceC8941t interfaceC8941tM29415vf = C7178y.m29415vf(this.f37355t, str, this.f37352a, this.f37353dt);
            interfaceC8941tM29415vf.mo41814vf(C10635y.m51845vf(this.f37352a));
            interfaceC8941tM29415vf.mo41807dt(this.f37354i);
            this.f37356vf.put(str, interfaceC8941tM29415vf);
            interfaceC8941tM29415vf.mo41821vf(C11136po.m54482cp(this.f37352a), false);
        }
    }
}
