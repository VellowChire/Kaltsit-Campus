package com.beizi.fusion.asnp.adn.p237ad.widget.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6292ip;
import com.beizi.fusion.C6662vg;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.LandingPageWebView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPLandingPageActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private LandingPageWebView f23124a;

    /* JADX INFO: renamed from: b */
    private TextView f23125b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f23126c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f23127d;

    /* JADX INFO: renamed from: e */
    private View f23128e;

    /* JADX INFO: renamed from: f */
    private String f23129f = "";

    /* JADX INFO: renamed from: g */
    private C6662vg.e f23130g;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPLandingPageActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6067a implements OnBackInvokedCallback {
        public C6067a() {
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPLandingPageActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6068b implements BasicWebView.InterfaceC6027d {
        private C6068b() {
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView.InterfaceC6027d
        /* JADX INFO: renamed from: a */
        public void mo19671a(Context context, String str, boolean z) {
            if (ASNPLandingPageActivity.this.f23130g != null) {
                ASNPLandingPageActivity.this.f23130g.mo25018a(context, str, z);
            }
        }

        public /* synthetic */ C6068b(ASNPLandingPageActivity aSNPLandingPageActivity, C6067a c6067a) {
            this();
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView.InterfaceC6027d
        /* JADX INFO: renamed from: a */
        public void mo19670a() {
            if (ASNPLandingPageActivity.this.f23130g != null) {
                ASNPLandingPageActivity.this.f23130g.mo25022d();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19943b() {
        this.f23126c.setBackgroundColor(Color.parseColor(C6292ip.m22165a().m22170a("#FFFFFF")));
        this.f23128e.setBackgroundColor(Color.parseColor(C6292ip.m22165a().m22170a("#FFC1C1C1")));
        this.f23125b.setTextColor(Color.parseColor(C6292ip.m22165a().m22170a("#000000")));
    }

    /* JADX INFO: renamed from: c */
    private void m19944c() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f23129f = intent.getStringExtra("url");
            Bundle bundleExtra = intent.getBundleExtra("ext");
            if (bundleExtra != null) {
                this.f23124a.setAllowDeeplinkDirect(bundleExtra.getBoolean("allow", false));
            }
            this.f23124a.setWebViewClientListener(new C6068b(this, null));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19945d() {
        this.f23127d = (FrameLayout) findViewById(C5985R.id.landing_page_root);
        this.f23126c = (LinearLayout) findViewById(C5985R.id.landing_page_container);
        this.f23128e = findViewById(C5985R.id.landing_page_divider);
        this.f23124a = (LandingPageWebView) findViewById(C5985R.id.landing_page_main);
        TextView textView = (TextView) findViewById(C5985R.id.landing_page_close);
        this.f23125b = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPLandingPageActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m19941a(view);
            }
        });
        try {
            m19943b();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19946e() {
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new C6067a());
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        m19946e();
        setContentView(C5985R.layout.asnp_landing_page_layout);
        m19945d();
        m19944c();
        m19942a(this.f23129f);
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        C6662vg.e eVar = this.f23130g;
        if (eVar != null) {
            eVar.mo25021c();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        C6662vg.e eVar = this.f23130g;
        if (eVar != null) {
            eVar.mo25020b();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        C6662vg.e eVar = this.f23130g;
        if (eVar != null) {
            eVar.mo25017a();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        C6662vg.e eVar = this.f23130g;
        if (eVar != null) {
            eVar.mo25023e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19941a(View view) {
        m19940a();
    }

    /* JADX INFO: renamed from: a */
    private void m19940a() {
        finish();
    }

    /* JADX INFO: renamed from: a */
    private void m19942a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("X-Requested-With", "");
        this.f23124a.loadUrl(str, map);
    }

    /* JADX INFO: renamed from: a */
    public void m19947a(C6662vg.e eVar) {
        this.f23130g = eVar;
        if (eVar != null) {
            eVar.mo25019a(this.f23127d);
        }
    }
}
