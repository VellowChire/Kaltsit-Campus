package com.byazt.p370fm;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.lgj.C8792vf;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p404hb.C8102a;
import com.byazt.p404hb.C8107vf;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8814h;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p592pr.C9518y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p823zt.C11194fo;
import com.byazt.xyy.C10864dt;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.fm.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 120})
public class C7833mj extends C10864dt {

    /* JADX INFO: renamed from: fo */
    public C7088k f33545fo;

    /* JADX INFO: renamed from: g */
    public final C9518y f33546g;

    /* JADX INFO: renamed from: l */
    public C10653ju f33547l;

    /* JADX INFO: renamed from: vf */
    public ArrayList<Integer> f33548vf;

    /* JADX INFO: renamed from: z */
    public boolean f33549z;

    public C7833mj(Context context, C9397gn c9397gn, C7088k c7088k, C8574w c8574w, boolean z, C9518y c9518y, C10653ju c10653ju) {
        super(context, c9397gn, c7088k.mo28171dt(), c8574w);
        this.f33548vf = new ArrayList<>();
        this.f33545fo = c7088k;
        this.f33549z = z;
        this.f33546g = c9518y;
        this.f33547l = c10653ju;
    }

    @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            C8826qa.m41128t("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m34558vf() {
        for (Integer num : this.f33548vf) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(m34555dt()) ? -1 : 1;
    }

    @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            C9518y c9518y = this.f33546g;
            if (c9518y != null) {
                c9518y.m45616y(str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8107vf c8107vfM40903vf = C8792vf.m40903vf(webView, this.f33545fo, str, new C8792vf.vf() { // from class: com.byazt.fm.mj.1
                @Override // com.byazt.lgj.C8792vf.vf
                /* JADX INFO: renamed from: vf */
                public boolean mo34560vf() {
                    return true;
                }

                @Override // com.byazt.lgj.C8792vf.vf
                /* JADX INFO: renamed from: vf */
                public C8107vf mo34559vf(String str2, C11194fo.vf vfVar, String str3) {
                    return C8102a.m36393vf(str2, vfVar, str3, C7833mj.this.m34555dt());
                }
            });
            m34557vf(jCurrentTimeMillis, System.currentTimeMillis(), str, (c8107vfM40903vf == null || c8107vfM40903vf.m36450vf() == null) ? 2 : 1);
            if (c8107vfM40903vf != null && c8107vfM40903vf.getType() != 5) {
                this.f33548vf.add(Integer.valueOf(c8107vfM40903vf.getType()));
            }
            if (c8107vfM40903vf != null && c8107vfM40903vf.m36450vf() != null) {
                C9518y c9518y2 = this.f33546g;
                if (c9518y2 != null) {
                    c9518y2.m45570g(str);
                }
                return c8107vfM40903vf.m36450vf();
            }
        } catch (Throwable th) {
            C8826qa.m41128t("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public String m34555dt() {
        if (C7084if.m28068w(this.f33545fo) != null) {
            return C7084if.m28068w(this.f33545fo).m28032z();
        }
        if (C7084if.m28058mj(this.f33545fo) != null) {
            return "v3";
        }
        return null;
    }

    @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f49438w = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f49435mj = false;
        super.onPageStarted(webView, str, bitmap);
        C10653ju c10653ju = this.f33547l;
        if (c10653ju == null || !c10653ju.m52009pw()) {
            return;
        }
        C8814h.m41002vf(webView, "javascript:window.SDK_INJECT_DATA=" + this.f33547l.m52000i());
    }

    /* JADX INFO: renamed from: vf */
    private void m34557vf(long j, long j2, String str, int i) {
        C8574w c8574w = this.f49434i;
        if (c8574w == null || c8574w.m39643t() == null) {
            return;
        }
        C11194fo.vf vfVarM54931vf = C11194fo.m54931vf(str);
        if (vfVarM54931vf == C11194fo.vf.HTML) {
            this.f49434i.m39643t().mo39562vf(str, j, j2, i);
        } else if (vfVarM54931vf == C11194fo.vf.JS) {
            this.f49434i.m39643t().mo39541a(str, j, j2, i);
        }
    }
}
