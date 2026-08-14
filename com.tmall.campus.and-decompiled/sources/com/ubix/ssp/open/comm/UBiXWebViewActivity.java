package com.ubix.ssp.open.comm;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23160d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23331v;
import com.ubix.ssp.p1504ad.p1509e.p1563x.C23398a;
import com.ubix.ssp.p1504ad.p1509e.p1563x.C23399b;
import com.ubix.ssp.p1504ad.p1509e.p1563x.C23400c;
import com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class UBiXWebViewActivity extends Activity implements C23399b.a, C23401d.a, View.OnClickListener {
    private byte[] adBytes;
    private FrameLayout container;
    private ProgressBar progressBar;
    private String replacePgk;
    private String webUrl;
    private C23400c webView;
    private boolean sendTracker = false;
    private boolean needRemovePackageName = false;
    private String reg = "\\b([a-z][a-z0-9_]*\\.)+[a-z][a-z0-9_]*\\b";
    private boolean hasError = false;

    /* JADX INFO: renamed from: bl */
    private ArrayList<C23160d> f73746bl = new ArrayList<>();

    private void finishCurrentActivity() {
        try {
            try {
                setResult(-1, new Intent("closeImmediately"));
                C23400c c23400c = this.webView;
                if (c23400c != null) {
                    this.container.removeView(c23400c);
                    this.webView.getSettings().setJavaScriptEnabled(false);
                    this.webView.stopLoading();
                    this.webView.removeAllViews();
                    this.webView.clearHistory();
                    this.webView.clearCache(true);
                    this.webView.freeMemory();
                    this.webView.destroy();
                    this.webView = null;
                }
            } catch (Throwable th) {
                C23329t.m80220d(th.toString());
            }
            FrameLayout frameLayout = this.container;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            Runtime.getRuntime().gc();
            finish();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private ArrayList<C23160d> generalBlockList() {
        C23160d c23160dM78963a;
        String[] strArr = C23158b.f71789h;
        if (strArr != null && strArr.length > 0) {
            ArrayList<C23160d> arrayList = new ArrayList<>();
            for (String str : C23158b.f71789h) {
                if (!TextUtils.isEmpty(str) && (c23160dM78963a = C23160d.m78963a(str, C23158b.f71790i)) != null) {
                    arrayList.add(c23160dM78963a);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return new ArrayList<>();
    }

    private void initBrowser(String str, String str2) {
        C23400c c23400c = new C23400c((Activity) this);
        this.webView = c23400c;
        c23400c.setWebChromeClient(new C23399b(this, this));
        this.webView.setWebViewClient(new C23401d(this, this));
        this.container.addView(this.webView, 0, new FrameLayout.LayoutParams(-1, -1));
        this.webView.setMaterial(this.adBytes);
        if (!TextUtils.isEmpty(this.webUrl) && this.needRemovePackageName) {
            updateCookies(this.webUrl);
        }
        this.webView.setTag(str + "_" + str2);
        this.webView.loadUrl(this.webUrl);
    }

    private void updateCookies(String str) {
        String[] strArrSplit;
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            String cookie = cookieManager.getCookie(str);
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(cookie) || (strArrSplit = cookie.split(";")) == null) {
                return;
            }
            for (String str2 : strArrSplit) {
                arrayList.add(str2.replaceAll(getPackageName(), ""));
            }
            if (arrayList.size() > 0) {
                cookieManager.removeAllCookie();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    cookieManager.setCookie(str, (String) it.next());
                }
                cookieManager.flush();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    public void fullScreenOrShowStatusBar() {
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public boolean needReplace() {
        return this.replacePgk != null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C23400c c23400c = this.webView;
        if (c23400c == null || !c23400c.canGoBack()) {
            finishCurrentActivity();
        } else {
            this.webView.goBack();
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == 10003) {
            onBackPressed();
        } else {
            setResult(-1, new Intent("closeImmediately"));
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(new C23398a(this));
        try {
            Window window = getWindow();
            window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
            window.clearFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(-1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.webUrl = getIntent().getStringExtra("webUrl");
        String stringExtra = getIntent().getStringExtra("adType");
        String stringExtra2 = getIntent().getStringExtra("slotId");
        this.adBytes = getIntent().getByteArrayExtra("ubixAdBytes");
        this.replacePgk = getIntent().getStringExtra("replacePkg");
        this.needRemovePackageName = getIntent().getBooleanExtra("removePkg", false);
        C23329t.m80220d("---------webUrl " + this.webUrl);
        this.progressBar = (ProgressBar) findViewById(10002);
        this.container = (FrameLayout) findViewById(10006);
        try {
            initBrowser(stringExtra, stringExtra2);
            findViewById(10003).setOnClickListener(this);
            findViewById(10007).setOnClickListener(this);
            findViewById(10004).setOnClickListener(this);
            C23331v.f73009a.m80237a(this);
            if ("9".equals(stringExtra)) {
                findViewById(10007).setVisibility(0);
                findViewById(10001).setVisibility(8);
                ((FrameLayout.LayoutParams) findViewById(10006).getLayoutParams()).topMargin = 0;
                findViewById(10006).invalidate();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            finishCurrentActivity();
        }
        this.f73746bl = generalBlockList();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            C23400c c23400c = this.webView;
            if (c23400c != null) {
                c23400c.stopLoading();
                ViewGroup viewGroup = (ViewGroup) this.webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.webView);
                }
                this.webView.removeAllViews();
                this.webView.destroy();
            }
            this.webView = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 0) {
            C23400c c23400c = this.webView;
            if (c23400c != null && c23400c.canGoBack()) {
                this.webView.goBack();
                return false;
            }
            finishCurrentActivity();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        try {
            C23400c c23400c = this.webView;
            if (c23400c != null) {
                c23400c.onPause();
                this.webView.pauseTimers();
            }
        } catch (Exception unused) {
        }
        super.onPause();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest) {
        this.hasError = true;
    }

    @Override // android.app.Activity
    public void onResume() {
        try {
            this.webView.onResume();
            this.webView.resumeTimers();
        } catch (Exception e) {
            C23329t.m80220d(e.toString());
        }
        super.onResume();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public void onTwiceClicked(int i) {
        HashMap<String, String> map = new HashMap<>();
        map.put("__MP_RESULT__", i + "");
        C23400c c23400c = this.webView;
        if (c23400c != null) {
            c23400c.m80519a(202, map);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public String replacePackageName() {
        return this.replacePgk;
    }

    public void sendTracker() {
        if (this.sendTracker) {
            return;
        }
        try {
            this.sendTracker = true;
            HashMap map = new HashMap();
            C23329t.m80216b("--------webView page_url: " + this.webView.getTag());
            if (!TextUtils.isEmpty(this.webView.getTag().toString())) {
                String[] strArrSplit = this.webView.getTag().toString().split("_");
                if (strArrSplit.length > 1) {
                    map.put("ad_type", strArrSplit[0]);
                    map.put(o0O0o.o0OoO0o, strArrSplit[1]);
                }
            }
            map.put(IWeex2ExceptionAdapter.KEY_CRASH_INFO_URL, this.webUrl);
            map.put("ad_sizes", this.webView.getWidth() + "x" + this.webView.getHeight());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23399b.a
    public void setTitle(String str) {
        ((TextView) findViewById(10005)).setText(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23399b.a, com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public void setWebViewProgress(int i, boolean z, boolean z2) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            if (z) {
                progressBar.setVisibility(0);
            }
            if (z2) {
                this.progressBar.setVisibility(8);
            }
            this.progressBar.setProgress(i);
            if (i == 100) {
                this.progressBar.setVisibility(8);
                Intent intent = new Intent("MainFrameHasError");
                intent.putExtra("error", this.hasError);
                C23321l.m80121a(getApplicationContext()).m80125a(intent);
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1563x.C23401d.a
    public ArrayList<C23160d> shouldCheckRule() {
        try {
            if (this.webView == null) {
                return null;
            }
            return this.f73746bl;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
