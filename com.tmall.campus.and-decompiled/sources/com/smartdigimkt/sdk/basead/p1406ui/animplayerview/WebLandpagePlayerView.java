package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.TranslateAnimation;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1378o2.C18398c;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1415u1.C19019s;
import com.smartdigimkt.p1415u1.RunnableC19016p;
import com.smartdigimkt.p1415u1.RunnableC19020t;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class WebLandpagePlayerView extends BaseAnimPlayerView implements InterfaceC18397b {

    /* JADX INFO: renamed from: S */
    public static final /* synthetic */ int f69533S = 0;

    /* JADX INFO: renamed from: B */
    public LinearLayout f69534B;

    /* JADX INFO: renamed from: C */
    public TranslateAnimation f69535C;

    /* JADX INFO: renamed from: D */
    public TranslateAnimation f69536D;

    /* JADX INFO: renamed from: E */
    public TranslateAnimation f69537E;

    /* JADX INFO: renamed from: F */
    public BaseWebView f69538F;

    /* JADX INFO: renamed from: G */
    public int f69539G;

    /* JADX INFO: renamed from: H */
    public int f69540H;

    /* JADX INFO: renamed from: I */
    public IOfferClickHandler f69541I;

    /* JADX INFO: renamed from: J */
    public C18398c f69542J;

    /* JADX INFO: renamed from: K */
    public ValueCallback f69543K;

    /* JADX INFO: renamed from: L */
    public int f69544L;

    /* JADX INFO: renamed from: M */
    public String f69545M;

    /* JADX INFO: renamed from: N */
    public boolean f69546N;

    /* JADX INFO: renamed from: O */
    public String f69547O;

    /* JADX INFO: renamed from: P */
    public int f69548P;

    /* JADX INFO: renamed from: Q */
    public LinkedHashMap f69549Q;

    /* JADX INFO: renamed from: R */
    public final boolean f69550R;

    public WebLandpagePlayerView(Context context) {
        super(context, null);
        this.f69539G = 8;
        this.f69540H = 0;
        this.f69543K = null;
        this.f69544L = 0;
        this.f69546N = false;
        this.f69547O = "";
        this.f69548P = 0;
        this.f69550R = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77805a() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: b */
    public final void mo77807b() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: c */
    public final void mo77808c() {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void callbackClickResult(C18082k c18082k) {
        this.f69539G = c18082k.f67088a;
        if (c18082k.f67090c) {
            if (!c18082k.f67089b) {
                this.f69544L = 2;
            } else {
                this.f69544L = 1;
                this.f69548P = 2;
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: d */
    public final void mo77809d() {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public AbstractC18074c getBaseAdContent() {
        return this.f69523p;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public C18016a getBaseAdRequestInfo() {
        return null;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public String getOriginalUrl() {
        return "";
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public WebProgressBarView getWebProgressBarView() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        super.init(abstractC18074c, c18016a, z, list, c18491c);
        Context context = getContext();
        m77810a(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels - AbstractC19247k.m78321a(context, 40.0f));
        this.f69549Q = new LinkedHashMap();
        LinearLayout linearLayout = new LinearLayout(context);
        this.f69534B = linearLayout;
        linearLayout.setGravity(1);
        this.f69534B.setOrientation(1);
        this.f69534B.setBackgroundColor(-1);
        RecycleImageView recycleImageView = new RecycleImageView(context);
        recycleImageView.setImageResource(AbstractC19247k.m78322a(getContext(), "myoffer_arrow_up", "drawable"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 9.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 9.0f) + 0.5f));
        layoutParams.topMargin = (int) ((context.getResources().getDisplayMetrics().density * 3.0f) + 0.5f);
        this.f69534B.addView(recycleImageView, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(AbstractC19247k.m78322a(getContext(), "myoffer_slide_hint", "string"));
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = (int) ((context.getResources().getDisplayMetrics().density * 1.0f) + 0.5f);
        this.f69534B.addView(textView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int) ((context.getResources().getDisplayMetrics().density * 54.0f) + 0.5f));
        layoutParams3.addRule(12);
        layoutParams3.setMargins(0, 0, 0, 0);
        addView(this.f69534B, layoutParams3);
        if (this.f69535C == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (int) ((context.getResources().getDisplayMetrics().density * 18.0f) + 0.5f), 0.0f);
            this.f69535C = translateAnimation;
            translateAnimation.setFillAfter(true);
            this.f69535C.setRepeatMode(2);
            this.f69535C.setRepeatCount(-1);
            this.f69535C.setInterpolator(new AnticipateInterpolator());
            this.f69535C.setDuration(600L);
        }
        this.f69534B.startAnimation(this.f69535C);
        post(new RunnableC19016p(this, context));
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri[] uriArr;
        ClipData clipData;
        if (i == 512) {
            try {
                if (this.f69543K == null) {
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
                this.f69543K.onReceiveValue(uriArr);
                this.f69543K = null;
            } catch (Throwable unused3) {
            }
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void onWebFinish() {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void onWebPageFinish(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && this.f69548P != 3) {
            this.f69548P = 2;
            JSONArray jSONArray = (JSONArray) this.f69549Q.get(str);
            if (jSONArray != null) {
                try {
                    jSONArray.put(1, "" + System.currentTimeMillis());
                    this.f69549Q.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        C18398c c18398c = this.f69542J;
        if (c18398c != null) {
            c18398c.m77393a(webView, str);
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void onWebPageLoadError(WebView webView, String str) {
        this.f69548P = 3;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void onWebPageStart(WebView webView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f69548P = 1;
        JSONArray jSONArray = (JSONArray) this.f69549Q.get(str);
        if (jSONArray != null) {
            try {
                jSONArray.put(0, "" + System.currentTimeMillis());
                jSONArray.put(1, "");
                this.f69549Q.put(str, jSONArray);
            } catch (JSONException unused) {
            }
        }
    }

    public synchronized boolean openInternalWebView(String str, IOfferClickHandler iOfferClickHandler) {
        try {
            if (TextUtils.isEmpty(this.f69545M)) {
                this.f69545M = str;
                this.f69541I = iOfferClickHandler;
                post(new RunnableC19020t(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f69546N;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void pause() {
        super.pause();
        if (this.f69538F != null) {
            CookieSyncManager.getInstance().stopSync();
            this.f69538F.setWebChromeClient(null);
            boolean zIsFinishing = getContext() instanceof Activity ? ((Activity) getContext()).isFinishing() : false;
            BaseWebView baseWebView = this.f69538F;
            if (zIsFinishing) {
                baseWebView.stopLoading();
                baseWebView.loadUrl("");
            }
            baseWebView.onPause();
        }
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public void recordRedirectUrl(String str) {
        if (this.f69549Q.size() > 0) {
            JSONArray jSONArray = (JSONArray) this.f69549Q.get(this.f69547O);
            try {
                if (this.f69548P == 0 && jSONArray != null) {
                    if (TextUtils.isEmpty(jSONArray.getString(1))) {
                        jSONArray.put(1, "" + System.currentTimeMillis());
                    }
                    this.f69549Q.put(this.f69547O, jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("" + System.currentTimeMillis());
        jSONArray2.put("");
        this.f69549Q.put(str, jSONArray2);
        this.f69547O = str;
        this.f69548P = 0;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void release(int i) {
        C18016a c18016a;
        super.release(i);
        BaseWebView baseWebView = this.f69538F;
        if (baseWebView != null) {
            baseWebView.setDownloadListener(null);
            this.f69538F.destroy();
        }
        this.f69538F = null;
        AbstractC18074c abstractC18074c = this.f69523p;
        if (abstractC18074c == null || (c18016a = this.f69524q) == null) {
            return;
        }
        int iMo76847e = abstractC18074c.mo76847e();
        String str = this.f69523p.f66765a;
        LinkedHashMap linkedHashMap = this.f69549Q;
        int i2 = this.f69544L;
        int i3 = this.f69540H;
        int i4 = this.f69539G;
        String str2 = this.f69545M;
        int i5 = this.f69524q.f66589b;
        String str3 = this.f69547O;
        int i6 = this.f69548P;
        if (i6 == 0) {
            i6 = 1;
        }
        AbstractC19029h.m77914a(c18016a, iMo76847e, str, linkedHashMap, i2, i3, i4, str2, i5, 1, 0L, str3, i6, this.f69550R);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void start() {
        super.start();
        if (this.f69538F != null) {
            CookieSyncManager.getInstance().startSync();
            this.f69538F.setWebChromeClient(new C19019s(this));
            this.f69538F.onResume();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void stop() {
        super.stop();
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public boolean supportDeeplinkJump() {
        return true;
    }

    public WebLandpagePlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f69539G = 8;
        this.f69540H = 0;
        this.f69543K = null;
        this.f69544L = 0;
        this.f69546N = false;
        this.f69547O = "";
        this.f69548P = 0;
        this.f69550R = false;
    }

    public WebLandpagePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69539G = 8;
        this.f69540H = 0;
        this.f69543K = null;
        this.f69544L = 0;
        this.f69546N = false;
        this.f69547O = "";
        this.f69548P = 0;
        this.f69550R = false;
    }
}
