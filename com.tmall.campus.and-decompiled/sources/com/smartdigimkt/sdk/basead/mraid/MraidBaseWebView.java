package com.smartdigimkt.sdk.basead.mraid;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.anythink.core.common.res.C5094d;
import com.smartdigimkt.p1295b1.C17530e;
import com.smartdigimkt.p1295b1.InterfaceC17531f;
import com.smartdigimkt.p1365m1.C18208b;
import com.smartdigimkt.p1365m1.C18221o;
import com.smartdigimkt.p1365m1.C18228v;
import com.smartdigimkt.p1365m1.RunnableC18211e;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1438y0.InterfaceC19215b;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;
import io.noties.markwon.image.file.FileSchemeHandler;

/* JADX INFO: loaded from: classes6.dex */
public class MraidBaseWebView extends BaseWebView {

    /* JADX INFO: renamed from: e */
    public C18228v f68978e;

    /* JADX INFO: renamed from: f */
    public C18208b f68979f;

    /* JADX INFO: renamed from: g */
    public C18221o f68980g;

    /* JADX INFO: renamed from: h */
    public Object f68981h;

    /* JADX INFO: renamed from: i */
    public Object f68982i;

    /* JADX INFO: renamed from: j */
    public String f68983j;

    /* JADX INFO: renamed from: k */
    public InterfaceC17531f f68984k;

    /* JADX INFO: renamed from: l */
    public String f68985l;

    /* JADX INFO: renamed from: m */
    public boolean f68986m;

    /* JADX INFO: renamed from: n */
    public String f68987n;

    public MraidBaseWebView(Context context) {
        super(context);
        this.f68986m = false;
    }

    @Override // com.smartdigimkt.sdk.basead.express.web.BaseWebView
    /* JADX INFO: renamed from: a */
    public final void mo77708a() {
        super.mo77708a();
        getSettings().setSavePassword(false);
        try {
            getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        } catch (Throwable unused) {
            getSettings().setUserAgentString(AbstractC19244h.m78292p() + " WindVane/3.0.2");
        }
        if (this.f68978e == null) {
            this.f68978e = new C18228v(this);
        }
        setWebViewChromeClient(this.f68978e);
        this.f68980g = new C18221o();
        if (this.f68979f == null) {
            C18208b c18208b = new C18208b();
            this.f68979f = c18208b;
            setSignalCommunication(c18208b);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.express.web.BaseWebView
    public String checkToGetUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains("../")) {
            if (!str.startsWith(FileSchemeHandler.SCHEME)) {
                return str;
            }
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.contains(C18479n.m77464a().f68313b.getAbsolutePath())) {
                return str;
            }
        }
        Log.e("sdm_express", "illegal URL: " + str);
        return C5094d.f16966a;
    }

    public void clearWebView() {
        if (this.f68986m) {
            return;
        }
        loadUrl(C5094d.f16966a);
    }

    public String getCampaignId() {
        return this.f68983j;
    }

    public Object getJsObject(String str) {
        C18221o c18221o = this.f68980g;
        if (c18221o == null) {
            return null;
        }
        Object obj = this.f68974a;
        c18221o.f67654a = this;
        try {
            if (obj instanceof InterfaceC19215b) {
                c18221o.f67655b = (InterfaceC19215b) obj;
            } else {
                if (getObject() != null && (getObject() instanceof InterfaceC19215b)) {
                    c18221o.f67655b = (InterfaceC19215b) getObject();
                }
                if (getMraidObject() != null && (getMraidObject() instanceof InterfaceC19215b)) {
                    c18221o.f67655b = (InterfaceC19215b) getMraidObject();
                }
            }
        } catch (Exception unused) {
        }
        return this.f68980g;
    }

    public String getLocalRequestId() {
        return this.f68987n;
    }

    public Object getMraidObject() {
        return this.f68982i;
    }

    public Object getObject() {
        return this.f68981h;
    }

    public String getRid() {
        return this.f68985l;
    }

    public C18208b getSignalCommunication() {
        return this.f68979f;
    }

    public InterfaceC17531f getWebViewListener() {
        return this.f68984k;
    }

    @Override // com.smartdigimkt.sdk.basead.express.web.BaseWebView
    public boolean isDestroyed() {
        return this.f68986m;
    }

    @Override // com.smartdigimkt.sdk.basead.express.web.BaseWebView
    public void release() {
        try {
            removeAllViews();
            setDownloadListener(null);
            this.f68981h = null;
            Context context = getContext();
            if (context == null) {
                context = C19229g.m78213f().m78225d();
            }
            float fM78320a = AbstractC19247k.m78320a(context);
            if (fM78320a == 0.0f) {
                this.f68986m = true;
                destroy();
            } else {
                C19202e.m78157a().m78160a((long) (fM78320a * 1000.0f), new RunnableC18211e(this));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCampaignId(String str) {
        this.f68983j = str;
    }

    public void setLocalRequestId(String str) {
        this.f68987n = str;
    }

    public void setMraidObject(Object obj) {
        this.f68982i = obj;
    }

    public void setObject(Object obj) {
        this.f68981h = obj;
    }

    public void setRid(String str) {
        this.f68985l = str;
    }

    public void setSignalCommunication(C18208b c18208b) {
        this.f68979f = c18208b;
        c18208b.f67636a = this;
    }

    public void setTempTypeForMetrics(int i) {
    }

    public void setWebViewChromeClient(C18228v c18228v) {
        this.f68978e = c18228v;
        setWebChromeClient(c18228v);
    }

    public void setWebViewListener(InterfaceC17531f interfaceC17531f) {
        this.f68984k = interfaceC17531f;
        C18228v c18228v = this.f68978e;
        if (c18228v != null) {
            c18228v.f67670b = interfaceC17531f;
        }
        C17530e c17530e = this.mWebViewClient;
        if (c17530e != null) {
            c17530e.f65092a = interfaceC17531f;
        }
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    public MraidBaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68986m = false;
    }

    public MraidBaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f68986m = false;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }
}
