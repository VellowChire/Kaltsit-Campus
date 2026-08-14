package com.beizi.p235ad.internal.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.beizi.fusion.C5985R;
import com.beizi.p235ad.internal.download.BeiZiWebView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class DownloadAppInfoActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private ImageView f22125a;

    /* JADX INFO: renamed from: b */
    private TextView f22126b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f22127c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f22128d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f22129e;

    /* JADX INFO: renamed from: f */
    private TextView f22130f;

    /* JADX INFO: renamed from: g */
    private TextView f22131g;

    /* JADX INFO: renamed from: h */
    private TextView f22132h;

    /* JADX INFO: renamed from: i */
    private View f22133i;

    /* JADX INFO: renamed from: j */
    private View f22134j;

    /* JADX INFO: renamed from: k */
    private View f22135k;

    /* JADX INFO: renamed from: l */
    private int f22136l = 0;

    /* JADX INFO: renamed from: m */
    private String f22137m = "";

    /* JADX INFO: renamed from: n */
    private String f22138n = "";

    /* JADX INFO: renamed from: o */
    private String f22139o = "";

    /* JADX INFO: renamed from: p */
    private String f22140p = "";

    /* JADX INFO: renamed from: q */
    private ScrollView f22141q;

    /* JADX INFO: renamed from: r */
    private ScrollView f22142r;

    /* JADX INFO: renamed from: s */
    private ScrollView f22143s;

    /* JADX INFO: renamed from: t */
    private TextView f22144t;

    /* JADX INFO: renamed from: u */
    private TextView f22145u;

    /* JADX INFO: renamed from: v */
    private TextView f22146v;

    /* JADX INFO: renamed from: w */
    private BeiZiWebView f22147w;

    /* JADX INFO: renamed from: x */
    private BeiZiWebView f22148x;

    /* JADX INFO: renamed from: y */
    private BeiZiWebView f22149y;

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.DownloadAppInfoActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5889a implements View.OnClickListener {
        public ViewOnClickListenerC5889a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAppInfoActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.DownloadAppInfoActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5890b implements View.OnClickListener {
        public ViewOnClickListenerC5890b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAppInfoActivity.this.m18939a(0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.DownloadAppInfoActivity$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5891c implements View.OnClickListener {
        public ViewOnClickListenerC5891c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAppInfoActivity.this.m18939a(1);
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.activity.DownloadAppInfoActivity$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC5892d implements View.OnClickListener {
        public ViewOnClickListenerC5892d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAppInfoActivity.this.m18939a(2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18942b() {
        this.f22125a = (ImageView) findViewById(C5985R.id.beizi_download_appinfo_back);
        this.f22126b = (TextView) findViewById(C5985R.id.beizi_download_appinfo_title);
        this.f22127c = (LinearLayout) findViewById(C5985R.id.beizi_appinfo_permission_layout);
        this.f22130f = (TextView) findViewById(C5985R.id.beizi_appinfo_permission_textview);
        this.f22133i = findViewById(C5985R.id.beizi_appinfo_permission_below_line);
        this.f22128d = (LinearLayout) findViewById(C5985R.id.beizi_appinfo_privacy_layout);
        this.f22131g = (TextView) findViewById(C5985R.id.beizi_appinfo_privacy_textview);
        this.f22134j = findViewById(C5985R.id.beizi_appinfo_privacy_below_line);
        this.f22129e = (LinearLayout) findViewById(C5985R.id.beizi_appinfo_intro_layout);
        this.f22132h = (TextView) findViewById(C5985R.id.beizi_appinfo_intro_textview);
        this.f22135k = findViewById(C5985R.id.beizi_appinfo_intro_below_line);
        this.f22141q = (ScrollView) findViewById(C5985R.id.beizi_download_appinfo_persmission_content_scrollview);
        this.f22144t = (TextView) findViewById(C5985R.id.beizi_download_appinfo_persmission_content_textview);
        this.f22147w = (BeiZiWebView) findViewById(C5985R.id.beizi_download_appinfo_persmission_content_webview);
        this.f22142r = (ScrollView) findViewById(C5985R.id.beizi_download_appinfo_privacy_content_scrollview);
        this.f22145u = (TextView) findViewById(C5985R.id.beizi_download_appinfo_privacy_content_textview);
        this.f22148x = (BeiZiWebView) findViewById(C5985R.id.beizi_download_appinfo_privacy_content_webview);
        this.f22143s = (ScrollView) findViewById(C5985R.id.beizi_download_appinfo_intro_content_scrollview);
        this.f22146v = (TextView) findViewById(C5985R.id.beizi_download_appinfo_intro_content_textview);
        this.f22149y = (BeiZiWebView) findViewById(C5985R.id.beizi_download_appinfo_intro_content_webview);
    }

    /* JADX INFO: renamed from: c */
    private void m18943c() {
        this.f22132h.setTextColor(ContextCompat.getColor(this, C5985R.color.appinfo_tab_unselected_color));
        this.f22135k.setVisibility(4);
        this.f22130f.setTextColor(ContextCompat.getColor(this, C5985R.color.appinfo_tab_unselected_color));
        this.f22133i.setVisibility(4);
        this.f22131g.setTextColor(ContextCompat.getColor(this, C5985R.color.appinfo_tab_unselected_color));
        this.f22134j.setVisibility(4);
        this.f22143s.setVisibility(8);
        this.f22149y.setVisibility(8);
        this.f22146v.setVisibility(8);
        this.f22141q.setVisibility(8);
        this.f22144t.setVisibility(8);
        this.f22147w.setVisibility(8);
        this.f22142r.setVisibility(8);
        this.f22145u.setVisibility(8);
        this.f22148x.setVisibility(8);
    }

    /* JADX INFO: renamed from: d */
    private void m18944d() {
        if (!TextUtils.isEmpty(this.f22140p)) {
            this.f22126b.setText(this.f22140p);
        }
        this.f22125a.setOnClickListener(new ViewOnClickListenerC5889a());
        this.f22127c.setOnClickListener(new ViewOnClickListenerC5890b());
        this.f22128d.setOnClickListener(new ViewOnClickListenerC5891c());
        this.f22129e.setOnClickListener(new ViewOnClickListenerC5892d());
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m18938a();
        setContentView(C5985R.layout.beizi_download_appinfo_activity);
        m18942b();
        m18939a(this.f22136l);
        m18944d();
    }

    /* JADX INFO: renamed from: a */
    private void m18938a() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f22138n = extras.getString("privacy_content_key");
        this.f22140p = extras.getString("title_content_key");
        this.f22137m = extras.getString("permission_content_key");
        this.f22139o = extras.getString("intro_content_key");
        this.f22136l = extras.getInt("from_position_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18939a(int i) {
        if (i == 2) {
            m18943c();
            m18940a(this.f22132h, this.f22135k, this.f22139o, this.f22146v, this.f22143s, this.f22149y);
        } else if (i == 1) {
            m18943c();
            m18940a(this.f22131g, this.f22134j, this.f22138n, this.f22145u, this.f22142r, this.f22148x);
        } else {
            m18943c();
            m18940a(this.f22130f, this.f22133i, this.f22137m, this.f22144t, this.f22141q, this.f22147w);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18940a(TextView textView, View view, String str, TextView textView2, ScrollView scrollView, WebView webView) {
        textView.setTextColor(ContextCompat.getColor(this, C5985R.color.appinfo_tab_selected_color));
        view.setBackgroundColor(ContextCompat.getColor(this, C5985R.color.appinfo_tab_selected_color));
        view.setVisibility(0);
        if (str.startsWith("http")) {
            textView2.setText("");
            scrollView.setVisibility(8);
            webView.setVisibility(0);
            webView.loadUrl(str);
            return;
        }
        textView2.setText(str);
        textView2.setVisibility(0);
        scrollView.setVisibility(0);
        webView.setVisibility(8);
    }
}
