package com.baidu.oauth.sdkbqt.view;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.baidu.mobads.sdk.internal.p232b.C5721a;
import com.baidu.oauth.sdkbqt.R;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.auth.C5846i;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5836i;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.a */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityC5868a extends Activity {

    /* JADX INFO: renamed from: a */
    public View f22018a;

    /* JADX INFO: renamed from: b */
    public TextView f22019b;

    /* JADX INFO: renamed from: c */
    public AuthInfo f22020c;
    public C5846i oauthWebView;

    public void setupViews() {
        int iOauthResID;
        int iOauthResID2;
        int iOauthResID3;
        this.oauthWebView = new C5846i(this);
        this.oauthWebView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        this.f22020c = authInfo;
        if (authInfo != null && authInfo.getFindViewDelegate() != null) {
            iOauthResID = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21242d);
            iOauthResID2 = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21244f);
            iOauthResID3 = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21243e);
        } else {
            iOauthResID = R.id.oauth_title_back;
            iOauthResID2 = R.id.oauth_title;
            iOauthResID3 = R.id.oauth_webview_container;
        }
        this.f22018a = findViewById(iOauthResID);
        this.f22019b = (TextView) findViewById(iOauthResID2);
        LinearLayout linearLayout = (LinearLayout) findViewById(iOauthResID3);
        if (linearLayout != null) {
            linearLayout.addView(this.oauthWebView);
        }
        this.f22018a.setOnClickListener(new a(this, null));
        m18843a();
        m18841b();
        m18842c();
        this.oauthWebView.m18800a(new C5869b(this));
        this.oauthWebView.m18799a(new C5870c(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        onFinish();
    }

    public void onFinish() {
        finish();
    }

    /* JADX INFO: renamed from: a */
    public final void m18843a() {
        int iOauthResID;
        int iOauthResID2;
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        AuthInfo authInfo = this.f22020c;
        if (authInfo != null && authInfo.getFindViewDelegate() != null) {
            iOauthResID = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21240b);
            iOauthResID2 = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21245g);
        } else {
            iOauthResID = R.layout.layout_bd_oauth_sdk_network_unavailable;
            iOauthResID2 = R.id.btn_network_settings;
        }
        View viewInflate = layoutInflater.inflate(iOauthResID, (ViewGroup) null);
        viewInflate.findViewById(iOauthResID2).setOnClickListener(new ViewOnClickListenerC5871d(this));
        this.oauthWebView.m18795a(viewInflate);
    }

    /* JADX INFO: renamed from: b */
    private void m18841b() {
        int iOauthResID;
        int iOauthResID2;
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        AuthInfo authInfo = this.f22020c;
        if (authInfo != null && authInfo.getFindViewDelegate() != null) {
            iOauthResID = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21241c);
            iOauthResID2 = this.f22020c.getFindViewDelegate().oauthResID(C5721a.b.f21246h);
        } else {
            iOauthResID = R.layout.layout_bd_oauth_sdk_loading_timeout;
            iOauthResID2 = R.id.btn_retry;
        }
        View viewInflate = layoutInflater.inflate(iOauthResID, (ViewGroup) null);
        viewInflate.findViewById(iOauthResID2).setOnClickListener(new ViewOnClickListenerC5872e(this, viewInflate));
        this.oauthWebView.m18806b(viewInflate);
    }

    /* JADX INFO: renamed from: c */
    private void m18842c() {
        try {
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            progressBar.setLayoutParams(new AbsoluteLayout.LayoutParams(-1, C5836i.m18748a(this, 2.0f), 0, 0));
            this.oauthWebView.m18796a(progressBar);
        } catch (Throwable th) {
            C5832d.m18730a(th);
        }
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        public /* synthetic */ a(ActivityC5868a activityC5868a, C5869b c5869b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityC5868a.this.oauthWebView.m18805b();
        }
    }

    public void setTitle(String str) {
        this.f22019b.setText(str);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.oauthWebView.m18797a(C5846i.b.ON_RESUME);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.oauthWebView.m18797a(C5846i.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.oauthWebView.destroy();
    }
}
