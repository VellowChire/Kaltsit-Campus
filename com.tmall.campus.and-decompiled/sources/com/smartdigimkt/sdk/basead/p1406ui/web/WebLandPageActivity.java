package com.smartdigimkt.sdk.basead.p1406ui.web;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.anythink.core.basead.C4463a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.p1378o2.C18398c;
import com.smartdigimkt.p1378o2.C18399d;
import com.smartdigimkt.p1378o2.C18401f;
import com.smartdigimkt.p1378o2.C18407l;
import com.smartdigimkt.p1378o2.DialogInterfaceOnClickListenerC18402g;
import com.smartdigimkt.p1378o2.DialogInterfaceOnClickListenerC18403h;
import com.smartdigimkt.p1378o2.DialogInterfaceOnClickListenerC18408m;
import com.smartdigimkt.p1378o2.DialogInterfaceOnClickListenerC18409n;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.p1378o2.ViewOnClickListenerC18400e;
import com.smartdigimkt.p1378o2.ViewOnClickListenerC18404i;
import com.smartdigimkt.p1378o2.ViewOnClickListenerC18405j;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class WebLandPageActivity extends Activity implements InterfaceC18397b {

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ int f69855E = 0;

    /* JADX INFO: renamed from: A */
    public JSONArray f69856A;

    /* JADX INFO: renamed from: D */
    public long f69859D;

    /* JADX INFO: renamed from: a */
    public WebProgressBarView f69860a;

    /* JADX INFO: renamed from: b */
    public BaseWebView f69861b;

    /* JADX INFO: renamed from: c */
    public ImageView f69862c;

    /* JADX INFO: renamed from: d */
    public ImageView f69863d;

    /* JADX INFO: renamed from: e */
    public TextView f69864e;

    /* JADX INFO: renamed from: g */
    public ValueAnimator f69866g;

    /* JADX INFO: renamed from: h */
    public Random f69867h;

    /* JADX INFO: renamed from: i */
    public int f69868i;

    /* JADX INFO: renamed from: j */
    public long f69869j;

    /* JADX INFO: renamed from: k */
    public LinkedHashMap f69870k;

    /* JADX INFO: renamed from: n */
    public WebLoadFailRefrshView f69873n;

    /* JADX INFO: renamed from: o */
    public RelativeLayout f69874o;

    /* JADX INFO: renamed from: s */
    public AbstractC18074c f69878s;

    /* JADX INFO: renamed from: t */
    public C18016a f69879t;

    /* JADX INFO: renamed from: u */
    public String f69880u;

    /* JADX INFO: renamed from: v */
    public IOfferClickHandler f69881v;

    /* JADX INFO: renamed from: w */
    public C18398c f69882w;

    /* JADX INFO: renamed from: x */
    public int f69883x;

    /* JADX INFO: renamed from: f */
    public int f69865f = 8;

    /* JADX INFO: renamed from: l */
    public String f69871l = "";

    /* JADX INFO: renamed from: m */
    public int f69872m = 0;

    /* JADX INFO: renamed from: p */
    public final boolean f69875p = false;

    /* JADX INFO: renamed from: q */
    public boolean f69876q = true;

    /* JADX INFO: renamed from: r */
    public String f69877r = "";

    /* JADX INFO: renamed from: y */
    public boolean f69884y = false;

    /* JADX INFO: renamed from: z */
    public ValueCallback f69885z = null;

    /* JADX INFO: renamed from: B */
    public int f69857B = 0;

    /* JADX INFO: renamed from: C */
    public int f69858C = 0;

    /* JADX INFO: renamed from: a */
    public static void m77851a(int i, WebLandPageActivity webLandPageActivity, String str) {
        webLandPageActivity.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webLandPageActivity, AbstractC19247k.m78322a(webLandPageActivity, "system_dialog", "style"));
        builder.setMessage(webLandPageActivity.getString(AbstractC19247k.m78322a(webLandPageActivity, "web_download_file_confirm_title", "string"))).setCancelable(true).setPositiveButton(webLandPageActivity.getString(AbstractC19247k.m78322a(webLandPageActivity, "web_download_file_confirm", "string")), new DialogInterfaceOnClickListenerC18403h(i, webLandPageActivity, str)).setNegativeButton(webLandPageActivity.getString(AbstractC19247k.m78322a(webLandPageActivity, "web_download_file_cancel", "string")), new DialogInterfaceOnClickListenerC18402g(webLandPageActivity, str));
        builder.create().show();
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void callbackClickResult(C18082k c18082k) {
        this.f69865f = c18082k.f67088a;
        if (c18082k.f67090c) {
            if (c18082k.f67089b) {
                this.f69857B = 1;
                this.f69872m = 2;
                m77854a();
            } else {
                this.f69857B = 2;
                if (c18082k.f67092e) {
                    AbstractC19029h.m77923a(this.f69878s, this.f69879t, 2, this.f69859D > 0, 0, c18082k.f67091d);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f69859D = System.currentTimeMillis();
            this.f69876q = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final void finish() {
        AbstractC18075d abstractC18075d;
        C18016a c18016a = this.f69879t;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18075d.f66836N1 != 1) {
            m77854a();
            return;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this, AbstractC19247k.m78322a(this, "system_dialog", "style"));
            builder.setMessage(getString(AbstractC19247k.m78322a(this, "web_land_page_dialog_title", "string"))).setCancelable(true).setPositiveButton(getString(AbstractC19247k.m78322a(this, "web_land_page_dialog_stay", "string")), new DialogInterfaceOnClickListenerC18409n(this)).setNegativeButton(getString(AbstractC19247k.m78322a(this, "web_land_page_dialog_yes", "string")), new DialogInterfaceOnClickListenerC18408m(this));
            builder.create().show();
        } catch (Throwable unused) {
            m77854a();
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final AbstractC18074c getBaseAdContent() {
        return this.f69878s;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final C18016a getBaseAdRequestInfo() {
        return this.f69879t;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final String getOriginalUrl() {
        return this.f69877r;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final WebProgressBarView getWebProgressBarView() {
        return this.f69860a;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri[] uriArr;
        ClipData clipData;
        if (i == 512) {
            try {
                if (this.f69885z == null) {
                    return;
                }
                if (i2 != -1 || intent == null) {
                    uriArr = null;
                } else {
                    String dataString = intent.getDataString();
                    try {
                        clipData = intent.getClipData();
                    } catch (Throwable unused) {
                    }
                    if (clipData != null) {
                        uriArr = new Uri[clipData.getItemCount()];
                        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                            try {
                                uriArr[i3] = clipData.getItemAt(i3).getUri();
                            } catch (Throwable unused2) {
                            }
                        }
                    } else {
                        uriArr = null;
                    }
                    if (dataString != null) {
                        uriArr = new Uri[]{Uri.parse(dataString)};
                    }
                }
                this.f69885z.onReceiveValue(uriArr);
                this.f69885z = null;
            } catch (Throwable unused3) {
            }
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        BaseWebView baseWebView = this.f69861b;
        if (baseWebView == null || !baseWebView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.f69861b.goBack();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19229g.m78213f().m78215a(getApplicationContext());
        this.f69869j = SystemClock.elapsedRealtime();
        this.f69870k = new LinkedHashMap();
        setResult(-1);
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Serializable serializableExtra = intent.getSerializableExtra(C4463a.a.f10388c);
                if (serializableExtra != null && (serializableExtra instanceof AbstractC18074c)) {
                    AbstractC18074c abstractC18074c = (AbstractC18074c) serializableExtra;
                    this.f69878s = abstractC18074c;
                    this.f69882w = new C18398c(abstractC18074c);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                Serializable serializableExtra2 = intent.getSerializableExtra(C4463a.a.f10390e);
                if (serializableExtra2 != null && (serializableExtra2 instanceof C18016a)) {
                    this.f69879t = (C18016a) serializableExtra2;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                Serializable serializableExtra3 = intent.getSerializableExtra(C4463a.a.f10396k);
                if (serializableExtra3 != null && (serializableExtra3 instanceof IOfferClickHandler)) {
                    this.f69881v = (IOfferClickHandler) serializableExtra3;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                this.f69880u = intent.getStringExtra(C4463a.a.f10394i);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            try {
                this.f69883x = intent.getIntExtra(C4463a.a.f10401p, -1);
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
            this.f69876q = true;
            try {
                this.f69876q = intent.getBooleanExtra(C4463a.a.f10402q, true);
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
            try {
                this.f69884y = intent.getBooleanExtra("extra_need_limit_redirect", false);
            } catch (Throwable th7) {
                th7.printStackTrace();
            }
        }
        String str = this.f69880u;
        if (TextUtils.isEmpty(str)) {
            AbstractC18074c abstractC18074c2 = this.f69878s;
            str = abstractC18074c2 != null ? abstractC18074c2.f66780l : "";
        }
        Context applicationContext = getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(applicationContext, AbstractC19247k.m78322a(applicationContext, "basead_click_empty", "string"), 0).show();
            this.f69872m = 3;
            m77854a();
            return;
        }
        if (this.f69876q) {
            C18082k c18082kM78175a = AbstractC19210e.m78175a(applicationContext, str, this.f69878s);
            if (c18082kM78175a.f67089b) {
                callbackClickResult(c18082kM78175a);
                return;
            }
            callbackClickResult(c18082kM78175a);
        }
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setId(343452);
        char[] cArr = AbstractC19247k.f70998a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) ((getResources().getDisplayMetrics().density * 55.0f) + 0.5f));
        layoutParams.addRule(10);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        int i = (int) ((getResources().getDisplayMetrics().density * 16.0f) + 0.5f);
        linearLayout.setPadding(i, 0, i, 0);
        relativeLayout.addView(linearLayout);
        this.f69862c = m77853a(getResources().getDrawable(AbstractC19247k.m78322a(this, "browser_left_icon", "drawable")));
        this.f69863d = m77853a(getResources().getDrawable(AbstractC19247k.m78322a(this, "browser_close_icon", "drawable")));
        linearLayout.addView(this.f69862c);
        linearLayout.addView(this.f69863d);
        TextView textView = new TextView(this);
        new LinearLayout.LayoutParams(0, -2, 1.0f);
        textView.setPadding((int) ((getResources().getDisplayMetrics().density * 20.0f) + 0.5f), 0, 0, (int) ((getResources().getDisplayMetrics().density * 2.0f) + 0.5f));
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(Color.parseColor("#666666"));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.f69864e = textView;
        linearLayout.addView(textView);
        try {
            this.f69861b = new BaseWebView(getApplicationContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(3, 343452);
            this.f69861b.setLayoutParams(layoutParams2);
            relativeLayout.addView(this.f69861b);
            View view = new View(this);
            view.setBackgroundColor(-2434342);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int) ((getResources().getDisplayMetrics().density * 1.0f) + 0.5f));
            layoutParams3.addRule(3, 343452);
            view.setLayoutParams(layoutParams3);
            relativeLayout.addView(view);
            WebProgressBarView webProgressBarView = new WebProgressBarView(this);
            this.f69860a = webProgressBarView;
            webProgressBarView.setProgress(0);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, (int) ((getResources().getDisplayMetrics().density * 4.0f) + 0.5f));
            layoutParams4.addRule(3, 343452);
            relativeLayout.addView(this.f69860a, layoutParams4);
            Random random = new Random();
            this.f69867h = random;
            this.f69868i = random.nextInt(12) + 3;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 70);
            this.f69866g = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(1000L);
            this.f69866g.addUpdateListener(new C18399d(this));
            this.f69866g.start();
        } catch (Throwable unused) {
            relativeLayout = null;
        }
        this.f69874o = relativeLayout;
        if (relativeLayout == null) {
            AbstractC19311f.m78416a(str);
            m77854a();
            return;
        }
        setContentView(relativeLayout);
        RelativeLayout relativeLayout2 = this.f69874o;
        if (relativeLayout2 != null) {
            relativeLayout2.setFitsSystemWindows(true);
            this.f69874o.requestApplyInsets();
        }
        this.f69862c.setOnClickListener(new ViewOnClickListenerC18404i(this));
        this.f69863d.setOnClickListener(new ViewOnClickListenerC18405j(this));
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().startSync();
        AbstractC18344z.m77358a(this.f69861b, this, this.f69884y);
        this.f69861b.setDownloadListener(new C18401f(this));
        C18082k c18082kM78187d = AbstractC19210e.m78187d(str);
        this.f69865f = c18082kM78187d.f67088a;
        String str2 = c18082kM78187d.f67091d;
        this.f69877r = str2;
        this.f69861b.loadUrl(str2);
        recordRedirectUrl(this.f69861b.getUrl());
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C18016a c18016a;
        super.onDestroy();
        ValueAnimator valueAnimator = this.f69866g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f69866g = null;
        }
        BaseWebView baseWebView = this.f69861b;
        if (baseWebView != null) {
            baseWebView.setDownloadListener(null);
            this.f69861b.destroy();
        }
        this.f69861b = null;
        AbstractC18074c abstractC18074c = this.f69878s;
        if (abstractC18074c == null || (c18016a = this.f69879t) == null) {
            return;
        }
        int iMo76847e = abstractC18074c.mo76847e();
        String str = this.f69878s.f66765a;
        LinkedHashMap linkedHashMap = this.f69870k;
        int i = this.f69857B;
        int i2 = this.f69858C;
        int i3 = this.f69865f;
        String str2 = this.f69880u;
        int i4 = this.f69879t.f66589b;
        int i5 = this.f69883x;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f69869j;
        String str3 = this.f69871l;
        int i6 = this.f69872m;
        if (i6 == 0) {
            i6 = 1;
        }
        AbstractC19029h.m77914a(c18016a, iMo76847e, str, linkedHashMap, i, i2, i3, str2, i4, i5, jElapsedRealtime, str3, i6, this.f69875p);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
        BaseWebView baseWebView = this.f69861b;
        if (baseWebView != null) {
            baseWebView.setWebChromeClient(null);
            BaseWebView baseWebView2 = this.f69861b;
            if (isFinishing()) {
                baseWebView2.stopLoading();
                baseWebView2.loadUrl("");
            }
            baseWebView2.onPause();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
        BaseWebView baseWebView = this.f69861b;
        if (baseWebView != null) {
            baseWebView.setWebChromeClient(new C18407l(this));
            this.f69861b.onResume();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebFinish() {
        m77854a();
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageFinish(WebView webView, String str) {
        BaseWebView baseWebView;
        WebLoadFailRefrshView webLoadFailRefrshView = this.f69873n;
        if (webLoadFailRefrshView != null && webLoadFailRefrshView.getParent() == null && (baseWebView = this.f69861b) != null) {
            baseWebView.setVisibility(0);
        }
        webView.canGoBack();
        webView.canGoForward();
        if (!TextUtils.isEmpty(str) && this.f69872m != 3 && TextUtils.equals(this.f69871l, str) && !isFinishing()) {
            this.f69872m = 2;
            JSONArray jSONArray = (JSONArray) this.f69870k.get(str);
            if (jSONArray != null) {
                try {
                    jSONArray.put(1, "" + System.currentTimeMillis());
                    this.f69870k.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        C18398c c18398c = this.f69882w;
        if (c18398c != null) {
            c18398c.m77393a(webView, str);
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageLoadError(WebView webView, String str) {
        if (TextUtils.equals(this.f69871l, str)) {
            this.f69872m = 3;
        }
        WebLoadFailRefrshView webLoadFailRefrshView = this.f69873n;
        if (webLoadFailRefrshView != null) {
            AbstractC19107d.m78052a(webLoadFailRefrshView);
        } else {
            WebLoadFailRefrshView webLoadFailRefrshView2 = new WebLoadFailRefrshView(this);
            this.f69873n = webLoadFailRefrshView2;
            BaseWebView baseWebView = this.f69861b;
            if (baseWebView != null) {
                webLoadFailRefrshView2.setLayoutParams(baseWebView.getLayoutParams());
            }
            this.f69873n.setOnRefreshListener(new ViewOnClickListenerC18400e(this));
        }
        BaseWebView baseWebView2 = this.f69861b;
        if (baseWebView2 != null) {
            baseWebView2.setVisibility(8);
        }
        this.f69874o.addView(this.f69873n);
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageStart(WebView webView, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(this.f69871l, str)) {
                this.f69872m = 1;
            }
            JSONArray jSONArray = (JSONArray) this.f69870k.get(str);
            if (jSONArray != null) {
                try {
                    jSONArray.put(0, "" + System.currentTimeMillis());
                    jSONArray.put(1, "");
                    this.f69870k.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        WebLoadFailRefrshView webLoadFailRefrshView = this.f69873n;
        if (webLoadFailRefrshView != null) {
            AbstractC19107d.m78052a(webLoadFailRefrshView);
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void recordRedirectUrl(String str) {
        if (this.f69856A == null) {
            this.f69856A = new JSONArray();
        }
        this.f69856A.put(str);
        if (this.f69870k.size() > 0) {
            JSONArray jSONArray = (JSONArray) this.f69870k.get(this.f69871l);
            try {
                if (this.f69872m == 0 && jSONArray != null) {
                    if (TextUtils.isEmpty(jSONArray.getString(1))) {
                        jSONArray.put(1, "" + System.currentTimeMillis());
                    }
                    this.f69870k.put(this.f69871l, jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("" + System.currentTimeMillis());
        jSONArray2.put("");
        this.f69870k.put(str, jSONArray2);
        this.f69871l = str;
        this.f69872m = 0;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final boolean supportDeeplinkJump() {
        return this.f69876q;
    }

    /* JADX INFO: renamed from: a */
    public static void m77852a(Context context, String str) {
        Intent intent = new Intent();
        intent.setClass(context, WebLandPageActivity.class);
        intent.putExtra(C4463a.a.f10388c, (Serializable) null);
        intent.putExtra(C4463a.a.f10390e, (Serializable) null);
        intent.putExtra(C4463a.a.f10394i, str);
        intent.putExtra(C4463a.a.f10401p, -1);
        intent.putExtra(C4463a.a.f10402q, true);
        intent.putExtra("extra_need_limit_redirect", false);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public final void m77854a() {
        try {
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        } catch (Throwable unused) {
        }
        super.finish();
    }

    /* JADX INFO: renamed from: a */
    public final ImageView m77853a(Drawable drawable) {
        ImageView imageView = new ImageView(this);
        char[] cArr = AbstractC19247k.f70998a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) ((getResources().getDisplayMetrics().density * 48.0f) + 0.5f), (int) ((getResources().getDisplayMetrics().density * 48.0f) + 0.5f));
        layoutParams.gravity = 16;
        layoutParams.rightMargin = (int) ((getResources().getDisplayMetrics().density * 6.0f) + 0.5f);
        imageView.setLayoutParams(layoutParams);
        int i = (int) ((getResources().getDisplayMetrics().density * 16.0f) + 0.5f);
        imageView.setPadding(i, i, i, i);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(drawable);
        return imageView;
    }
}
