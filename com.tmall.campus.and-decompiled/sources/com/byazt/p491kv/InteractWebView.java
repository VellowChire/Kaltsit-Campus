package com.byazt.p491kv;

import android.R;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.amap.api.services.core.AMapException;
import com.byazt.lgj.C8792vf;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p404hb.C8107vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9093h;
import com.byazt.p572os.C9365a;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.p823zt.C11194fo;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL})
public class InteractWebView extends SSWebView {

    /* JADX INFO: renamed from: g */
    public C9093h f38600g;

    /* JADX INFO: renamed from: i */
    public Context f38601i;

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> f38602mj;

    /* JADX INFO: renamed from: w */
    public C9397gn f38603w;

    /* JADX INFO: renamed from: y */
    public C7088k f38604y;

    public InteractWebView(Context context) {
        super(context);
        this.f38601i = context;
    }

    public void setUGenExtraMap(Map<String, Object> map) {
        this.f38602mj = map;
    }

    public void setUGenContext(C9093h c9093h) {
        this.f38600g = c9093h;
    }

    public C9093h getUGenContext() {
        return this.f38600g;
    }

    /* JADX INFO: renamed from: w */
    public void m40359w() {
        Map<String, Object> map = this.f38602mj;
        if (map == null || map.size() <= 0 || !this.f38602mj.containsKey("key_material")) {
            return;
        }
        Object obj = this.f38602mj.get("key_material");
        if (obj instanceof C7088k) {
            this.f38604y = (C7088k) obj;
            this.f38603w = (C9397gn) this.f38602mj.get("key_js_object");
            if (this.f38602mj.containsKey("key_data_list") && (this.f38602mj.get("key_data_list") instanceof List)) {
                this.f38603w.m44520a((List<JSONObject>) this.f38602mj.get("key_data_list"));
            }
            this.f38603w.m44518a(this).m44580vf(this.f38604y).m44595vf(C11136po.m54473a(this.f38604y)).m44519a(this.f38604y.mo28171dt()).m44528dt(this.f38604y.mo28488w_()).m44545i(C11136po.m54545tn(this.f38604y)).m44592vf((SSWebView) this);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m40358mj() {
        setBackgroundColor(0);
        setBackgroundResource(R.color.transparent);
        m40357vf((SSWebView) this);
        if (this.f38604y != null) {
            Context context = this.f38601i;
            C9397gn c9397gn = this.f38603w;
            C7088k c7088k = this.f38604y;
            setWebViewClient(new C8708vf(context, c9397gn, c7088k, c7088k.mo28171dt()));
        } else {
            setWebViewClient(new SSWebView.C8861vf());
        }
        C9665i.m46183vf().m46196vf(this, this.f38603w);
        setWebChromeClient(new C10865t(this.f38603w));
    }

    @Override // com.byazt.lrx.SSWebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX INFO: renamed from: vf */
    private void m40357vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            C10863a.m53018vf(this.f38601i).m53022vf(false).m53024vf(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f38604y));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e) {
            C8826qa.m41125dt("InteractWebView", e.toString());
        }
    }

    @Override // com.byazt.p827zz.BizWebView, com.byazt.p542nh.InterfaceC9139dt
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    /* JADX INFO: renamed from: com.byazt.kv.InteractWebView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 306, 578})
    public static class C8708vf extends C10864dt {

        /* JADX INFO: renamed from: vf */
        public C7088k f38605vf;

        public C8708vf(Context context, C9397gn c9397gn, C7088k c7088k, String str) {
            super(context, c9397gn, str);
            this.f38605vf = c7088k;
        }

        @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(final WebView webView, String str) {
            try {
                C8107vf c8107vfM40903vf = C8792vf.m40903vf(webView, this.f38605vf, str, new C8792vf.vf() { // from class: com.byazt.kv.InteractWebView.vf.1
                    @Override // com.byazt.lgj.C8792vf.vf
                    /* JADX INFO: renamed from: vf */
                    public boolean mo34560vf() {
                        return false;
                    }

                    @Override // com.byazt.lgj.C8792vf.vf
                    /* JADX INFO: renamed from: vf */
                    public C8107vf mo34559vf(String str2, C11194fo.vf vfVar, String str3) {
                        C8107vf c8107vf = new C8107vf();
                        c8107vf.m36451vf(5);
                        c8107vf.m36452vf(C9365a.m44260a().m44268vf(webView, vfVar, str2));
                        return c8107vf;
                    }
                });
                if (c8107vfM40903vf != null && c8107vfM40903vf.m36450vf() != null) {
                    return c8107vfM40903vf.m36450vf();
                }
            } catch (Throwable unused) {
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            } catch (Throwable th) {
                C8826qa.m41128t("InteractWebView", "shouldInterceptRequest error1", th);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }
}
