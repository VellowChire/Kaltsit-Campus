package com.byazt.p703uo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8460w;
import com.byazt.kmn.C8661a;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p334dt.C7555a;
import com.byazt.p377fu.C7887t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p568on.C9321a;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.xtd.TTViewStub;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.uo.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class AlertDialogC10241g extends AlertDialog {

    /* JADX INFO: renamed from: dt */
    public static volatile AtomicInteger f46297dt = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public Context f46298a;

    /* JADX INFO: renamed from: cz */
    public int f46299cz;

    /* JADX INFO: renamed from: fo */
    public C7555a f46300fo;

    /* JADX INFO: renamed from: g */
    public TextView f46301g;

    /* JADX INFO: renamed from: h */
    public TTViewStub f46302h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f46303i;

    /* JADX INFO: renamed from: ju */
    public C9321a f46304ju;

    /* JADX INFO: renamed from: l */
    public String f46305l;

    /* JADX INFO: renamed from: lg */
    public TTViewStub f46306lg;

    /* JADX INFO: renamed from: mj */
    public ImageView f46307mj;

    /* JADX INFO: renamed from: qa */
    public FrameLayout f46308qa;

    /* JADX INFO: renamed from: t */
    public vf f46309t;

    /* JADX INFO: renamed from: vf */
    public SSWebView f46310vf;

    /* JADX INFO: renamed from: w */
    public ImageView f46311w;

    /* JADX INFO: renamed from: y */
    public TextView f46312y;

    /* JADX INFO: renamed from: z */
    public Intent f46313z;

    /* JADX INFO: renamed from: com.byazt.uo.g$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo49992vf(Dialog dialog);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m49985a(AlertDialogC10241g alertDialogC10241g) {
        int i = alertDialogC10241g.f46299cz;
        alertDialogC10241g.f46299cz = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ int m49986t(AlertDialogC10241g alertDialogC10241g) {
        int i = alertDialogC10241g.f46299cz;
        alertDialogC10241g.f46299cz = i + 1;
        return i;
    }

    public AlertDialogC10241g(Context context, Intent intent) {
        super(context);
        this.f46299cz = 0;
        this.f46298a = context;
        this.f46313z = intent;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C7088k c7088k;
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        getWindow().clearFlags(131072);
        getWindow().setBackgroundDrawable(new ColorDrawable(-1));
        LinearLayout linearLayout = new LinearLayout(this.f46298a);
        this.f46303i = linearLayout;
        linearLayout.setBackgroundColor(-1);
        this.f46303i.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f46303i.setOrientation(1);
        this.f46310vf = new SSWebView(this.f46298a);
        if (this.f46313z != null && (c7088k = TTDelegateActivity.f52034vf) != null) {
            this.f46304ju = c7088k.m28319nn();
            this.f46305l = this.f46313z.getStringExtra("event_tag");
        }
        setContentView(C8460w.m38720po(this.f46298a));
        m49989a();
    }

    /* JADX INFO: renamed from: t */
    private void m49987t() {
        TTViewStub tTViewStub;
        this.f46308qa = (FrameLayout) findViewById(2114387634);
        this.f46302h = (TTViewStub) findViewById(2114387770);
        this.f46306lg = (TTViewStub) findViewById(2114387792);
        this.f46308qa.addView(this.f46310vf, new LinearLayout.LayoutParams(-1, -1));
        int iM44971yz = C9420y.m44864qa().m44971yz();
        if (iM44971yz == 0) {
            TTViewStub tTViewStub2 = this.f46302h;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
        } else if (iM44971yz == 1 && (tTViewStub = this.f46306lg) != null) {
            tTViewStub.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.f46311w = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.g.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AlertDialogC10241g.f46297dt.set(0);
                    SSWebView sSWebView = AlertDialogC10241g.this.f46310vf;
                    if (sSWebView != null && sSWebView.canGoBack() && AlertDialogC10241g.this.f46299cz > 1) {
                        AlertDialogC10241g.this.f46310vf.goBack();
                        AlertDialogC10241g.m49985a(AlertDialogC10241g.this);
                        return;
                    }
                    AlertDialogC10241g.this.dismiss();
                    AlertDialogC10241g alertDialogC10241g = AlertDialogC10241g.this;
                    vf vfVar = alertDialogC10241g.f46309t;
                    if (vfVar != null) {
                        vfVar.mo49992vf(alertDialogC10241g);
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.f46307mj = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.g.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AlertDialogC10241g.f46297dt.set(0);
                    AlertDialogC10241g.this.dismiss();
                    AlertDialogC10241g alertDialogC10241g = AlertDialogC10241g.this;
                    vf vfVar = alertDialogC10241g.f46309t;
                    if (vfVar != null) {
                        vfVar.mo49992vf(alertDialogC10241g);
                    }
                }
            });
        }
        this.f46312y = (TextView) findViewById(2114387952);
        TextView textView = (TextView) findViewById(2114387627);
        this.f46301g = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.g.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AlertDialogC10241g.this.m49991vf();
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49991vf() {
        C9321a c9321a;
        Context context = this.f46298a;
        if (context == null || (c9321a = this.f46304ju) == null) {
            return;
        }
        if (this.f46300fo == null) {
            C7555a c7555a = new C7555a(context, c9321a, this.f46305l, true, C8661a.m40081vf());
            this.f46300fo = c7555a;
            C7887t.m34887vf(this.f46298a, TTDelegateActivity.f52034vf, c7555a);
        }
        this.f46300fo.showDislikeDialog();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        getWindow().getAttributes().height = C11112ab.m54244i(this.f46298a) - C11112ab.m54256t(this.f46298a, 50.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: a */
    public void m49989a() {
        C7088k c7088k;
        m49987t();
        if (this.f46312y != null && (c7088k = TTDelegateActivity.f52034vf) != null && !TextUtils.isEmpty(c7088k.mo28422v_())) {
            this.f46312y.setText(TTDelegateActivity.f52034vf.mo28422v_());
        }
        C10863a.m53018vf(this.f46298a).m53022vf(false).m53021a(false).m53024vf(this.f46310vf);
        this.f46310vf.setWebViewClient(new C10864dt(this.f46298a, null, 0 == true ? 1 : 0) { // from class: com.byazt.uo.g.4
            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.getDefault());
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    AlertDialogC10241g.m49986t(AlertDialogC10241g.this);
                    return true;
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    return true;
                }
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49959vf(WebView webView, WebResourceRequest webResourceRequest) {
                this.f49439y = AlertDialogC10241g.f46297dt;
                return super.mo49959vf(webView, webResourceRequest);
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49960vf(WebView webView, String str) {
                this.f49439y = AlertDialogC10241g.f46297dt;
                return super.mo49960vf(webView, str);
            }
        });
        this.f46310vf.setJavaScriptEnabled(true);
        this.f46310vf.setDisplayZoomControls(false);
        this.f46310vf.setCacheMode(2);
        this.f46310vf.loadUrl("https://phoniex.toutiao.com");
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        f46297dt.set(0);
        vf vfVar = this.f46309t;
        if (vfVar != null) {
            vfVar.mo49992vf(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10241g m49990vf(vf vfVar) {
        this.f46309t = vfVar;
        return this;
    }
}
