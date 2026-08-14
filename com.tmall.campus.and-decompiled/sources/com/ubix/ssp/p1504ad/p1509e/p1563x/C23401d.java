package com.ubix.ssp.p1504ad.p1509e.p1563x;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1508d.C23160d;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23236c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23324o;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23332w;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23401d extends WebViewClient {

    /* JADX INFO: renamed from: a */
    private Context f73272a;

    /* JADX INFO: renamed from: b */
    private a f73273b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.d$a */
    public interface a {
        boolean needReplace();

        void onReceivedError(WebView webView, WebResourceRequest webResourceRequest);

        void onTwiceClicked(int i);

        String replacePackageName();

        void setWebViewProgress(int i, boolean z, boolean z2);

        ArrayList<C23160d> shouldCheckRule();
    }

    public C23401d(Context context, a aVar) {
        this.f73272a = context;
        this.f73273b = aVar;
    }

    /* JADX INFO: renamed from: a */
    private int m80520a(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return 0;
            }
            Context context = this.f73272a;
            String strM80234d = context != null ? C23330u.m80234d(context.getApplicationContext(), "ubix_sp_named_wx", "wxid") : null;
            String queryParameter = uri.getQueryParameter(DMRequester.KEY_USER_NAME);
            String queryParameter2 = uri.getQueryParameter(FileProvider.ATTR_PATH);
            if (TextUtils.isEmpty(strM80234d) || TextUtils.isEmpty(queryParameter)) {
                return 1;
            }
            if (!C23324o.m80151a("com.tencent.mm")) {
                return 2;
            }
            if (!C23332w.m80238a()) {
                return 3;
            }
            C23332w.m80240a(this.f73272a, strM80234d, queryParameter, queryParameter2);
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m80521a(Uri uri) {
        a aVar;
        ArrayList<C23160d> arrayListShouldCheckRule;
        if (uri != null && (aVar = this.f73273b) != null && (arrayListShouldCheckRule = aVar.shouldCheckRule()) != null && !arrayListShouldCheckRule.isEmpty()) {
            Iterator<C23160d> it = arrayListShouldCheckRule.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (!it.next().m78966a(uri.getScheme(), uri.getHost())) {
                    z = true;
                }
            }
            if (z) {
                return false;
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C23329t.m80216b("onPageFinished:" + str);
        a aVar = this.f73273b;
        if (aVar != null) {
            aVar.setWebViewProgress(webView.getProgress(), false, true);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        a aVar = this.f73273b;
        if (aVar != null) {
            aVar.setWebViewProgress(webView.getProgress(), true, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        a aVar;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (!webResourceRequest.isForMainFrame() || (aVar = this.f73273b) == null) {
            return;
        }
        aVar.onReceivedError(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        a aVar;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (!webResourceRequest.isForMainFrame() || (aVar = this.f73273b) == null) {
            return;
        }
        aVar.onReceivedError(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            C23329t.m80212a("shouldInterceptRequest:" + webResourceRequest.getUrl().toString() + " is " + webResourceRequest.isForMainFrame());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!webResourceRequest.isForMainFrame() && !m80521a(webResourceRequest.getUrl())) {
            return new WebResourceResponse("text/html", SymbolExpUtil.CHARSET_UTF8, null);
        }
        a aVar = this.f73273b;
        if (aVar != null && aVar.needReplace()) {
            Uri url = webResourceRequest.getUrl();
            String lowerCase = url.getScheme().toLowerCase();
            if (lowerCase.equals("http") || lowerCase.equals("https")) {
                HashMap map = (HashMap) webResourceRequest.getRequestHeaders();
                if (map != null) {
                    map.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                    map.put("X-Requested-With", this.f73273b.replacePackageName());
                }
                HttpURLConnection httpURLConnectionM79628a = C23236c.m79628a(url.toString(), webResourceRequest.getMethod(), map);
                if (httpURLConnectionM79628a.getResponseCode() >= 400) {
                    try {
                        String contentType = httpURLConnectionM79628a.getContentType();
                        if (TextUtils.isEmpty(contentType)) {
                            return new WebResourceResponse("text/html", SymbolExpUtil.CHARSET_UTF8, httpURLConnectionM79628a.getInputStream());
                        }
                        String[] strArrSplit = contentType.split(";");
                        String str = strArrSplit[0];
                        String strReplace = strArrSplit.length == 2 ? strArrSplit[1].replace("charset=", "") : null;
                        if (TextUtils.isEmpty(str)) {
                            str = "text/html";
                        }
                        if (TextUtils.isEmpty(strReplace)) {
                            strReplace = SymbolExpUtil.CHARSET_UTF8;
                        }
                        return new WebResourceResponse(str, strReplace, httpURLConnectionM79628a.getInputStream());
                    } catch (Throwable unused) {
                        return new WebResourceResponse("text/html", SymbolExpUtil.CHARSET_UTF8, httpURLConnectionM79628a.getInputStream());
                    }
                }
                String contentType2 = httpURLConnectionM79628a.getContentType();
                if (TextUtils.isEmpty(contentType2)) {
                    C23329t.m80216b("Can Not invoke package replace");
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
                String[] strArrSplit2 = contentType2.split(";");
                String str2 = strArrSplit2[0];
                String strReplace2 = strArrSplit2.length == 2 ? strArrSplit2[1].replace("charset=", "") : null;
                Map<String, List<String>> headerFields = httpURLConnectionM79628a.getHeaderFields();
                HashMap map2 = new HashMap();
                for (String str3 : headerFields.keySet()) {
                    List<String> list = headerFields.get(str3);
                    if (list != null && !list.isEmpty()) {
                        map2.put(str3, list.get(0));
                    }
                }
                return new WebResourceResponse(str2, strReplace2, httpURLConnectionM79628a.getResponseCode(), C5750cb.f21390k, map2, httpURLConnectionM79628a.getInputStream());
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            C23329t.m80212a("shouldOverrideUrlLoading:" + webResourceRequest.getUrl().toString() + " is " + webResourceRequest.isForMainFrame());
            if (!m80521a(webResourceRequest.getUrl())) {
                return true;
            }
            Uri url = webResourceRequest.getUrl();
            String string = url.toString();
            String lowerCase = url.getScheme().toLowerCase();
            if (!lowerCase.equals("http") && !lowerCase.equals("https")) {
                String host = url.getHost();
                if (!"ubixad".equals(lowerCase) || !"mini_program".equals(host)) {
                    a aVar = this.f73273b;
                    C23312c.m79984a(this.f73272a, string, aVar != null ? aVar.replacePackageName() : null);
                    return true;
                }
                int iM80520a = m80520a(string);
                a aVar2 = this.f73273b;
                if (aVar2 != null) {
                    aVar2.onTwiceClicked(iM80520a);
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        } catch (Exception e) {
            e.printStackTrace();
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
