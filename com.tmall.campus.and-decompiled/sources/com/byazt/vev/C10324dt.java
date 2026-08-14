package com.byazt.vev;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.byazt.p271az.C7088k;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7892fo;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7904w;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p660sq.AbstractC9988vf;
import com.byazt.p660sq.C9985a;
import com.byazt.p660sq.C9987t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10182i;
import com.byazt.ski.C9944a;
import com.byazt.zjh.C11072a;
import com.byazt.zjh.C11073vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vev.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 847, 71})
public class C10324dt implements InterfaceC10326vf {

    /* JADX INFO: renamed from: vf */
    public static final AtomicInteger f46913vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: w */
    public String f46918w;

    /* JADX INFO: renamed from: dt */
    public List<AbstractC9988vf> f46915dt = new ArrayList();

    /* JADX INFO: renamed from: i */
    public HashMap<String, HashMap<String, byte[]>> f46916i = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public AtomicInteger f46914a = new AtomicInteger(0);

    /* JADX INFO: renamed from: t */
    public final ExecutorService f46917t = C10182i.m49726vf();

    /* JADX INFO: renamed from: t */
    public static boolean m50432t() {
        return true;
    }

    @Override // com.byazt.vev.InterfaceC10326vf
    /* JADX INFO: renamed from: a */
    public AtomicInteger mo50442a() {
        return this.f46914a;
    }

    @Override // com.byazt.vev.InterfaceC10326vf
    /* JADX INFO: renamed from: vf */
    public HashMap<String, HashMap<String, byte[]>> mo50446vf() {
        return this.f46916i;
    }

    /* JADX INFO: renamed from: vf */
    public static C10325t m50437vf(C7088k c7088k, Context context) {
        boolean z = false;
        boolean z2 = c7088k.m28150cm() == 1;
        boolean zM48004vf = C9944a.m48004vf(c7088k.m28529yz() / 100.0f, false);
        boolean z3 = C9390c.m44357a().m52388tc() == 1;
        boolean z4 = C8816jq.m41017dt(context) || !(C9390c.m44357a().m52341or() == 1);
        boolean zM50432t = m50432t();
        boolean z5 = z2 && z3 && z4 && zM50432t;
        if (zM48004vf && z3 && zM50432t) {
            z = true;
        }
        C10325t c10325t = new C10325t();
        c10325t.m50452vf(z5);
        c10325t.m50450a(z);
        return c10325t;
    }

    /* JADX INFO: renamed from: vf */
    public static C10324dt m50436vf(Context context, C7088k c7088k, String str) {
        JSONObject jSONObjectMo28351q_;
        C10325t c10325tM50437vf = m50437vf(c7088k, context);
        if ((!c10325tM50437vf.m50453vf() && !c10325tM50437vf.m50451a()) || (jSONObjectMo28351q_ = c7088k.mo28351q_()) == null) {
            return null;
        }
        String strOptString = jSONObjectMo28351q_.optString(InnoMain.INNO_KEY_CID);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        String strOptString2 = jSONObjectMo28351q_.optString("req_id");
        if (TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new C10324dt(c10325tM50437vf, strOptString, strOptString2, jSONObjectMo28351q_, c7088k.mo28488w_(), str);
    }

    private C10324dt(C10325t c10325t, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        if (c10325t != null) {
            if (c10325t.m50453vf()) {
                C9985a c9985a = new C9985a(this, str, str2, jSONObject, str3, str4);
                c9985a.m48191a();
                this.f46915dt.add(c9985a);
            }
            if (c10325t.m50451a()) {
                C9987t c9987t = new C9987t(this, str, str2, jSONObject, str3, str4);
                c9987t.m48191a();
                this.f46915dt.add(c9987t);
            }
            this.f46918w = str4;
            f46913vf.incrementAndGet();
            m50448vf((WebView) null, this.f46918w);
        }
    }

    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m50445vf(WebView webView, C10323a c10323a, WebResourceResponse webResourceResponse) {
        Iterator<AbstractC9988vf> it = this.f46915dt.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().mo48187vf(webView)) {
                z = true;
            }
        }
        return !z ? webResourceResponse : m50441a(webView, c10323a, webResourceResponse);
    }

    @Override // com.byazt.vev.InterfaceC10326vf
    /* JADX INFO: renamed from: vf */
    public void mo50449vf(final Runnable runnable) {
        this.f46917t.submit(new Runnable() { // from class: com.byazt.vev.dt.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C10324dt.this.f46917t) {
                    try {
                        runnable.run();
                    } finally {
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public WebResourceResponse m50441a(WebView webView, final C10323a c10323a, WebResourceResponse webResourceResponse) {
        String strM50428a;
        if (c10323a != null && (strM50428a = c10323a.m50428a()) != null && TextUtils.equals(strM50428a, "get")) {
            if (C9390c.m44357a().m52320ls() == 1) {
                WebResourceResponse webResourceResponseM50444vf = m50444vf(C9390c.getContext(), this.f46918w, c10323a);
                if (webResourceResponseM50444vf != null) {
                    webResourceResponseM50444vf.getResponseHeaders().put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                    return webResourceResponseM50444vf;
                }
            } else {
                mo50449vf(new Runnable() { // from class: com.byazt.vev.dt.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C10324dt.this.m50444vf(C9390c.getContext(), C10324dt.this.f46918w, c10323a);
                    }
                });
            }
        }
        return webResourceResponse;
    }

    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m50444vf(final Context context, final String str, final C10323a c10323a) {
        WebResourceResponse webResourceResponse;
        final Pair<WebResourceResponse, WebResourceResponse> pairM50433vf;
        final Pair<WebResourceResponse, C7892fo> pairM50434vf = m50434vf(c10323a);
        if (pairM50434vf == null || (webResourceResponse = (WebResourceResponse) pairM50434vf.first) == null) {
            return null;
        }
        Iterator<AbstractC9988vf> it = this.f46915dt.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().mo48188vf((C7892fo) pairM50434vf.second)) {
                z = true;
            }
        }
        if (!z || (pairM50433vf = m50433vf(webResourceResponse)) == null) {
            return null;
        }
        for (final AbstractC9988vf abstractC9988vf : this.f46915dt) {
            abstractC9988vf.mo48182vf(c10323a, (WebResourceResponse) pairM50433vf.second, (C7892fo) pairM50434vf.second, new AbstractC9988vf.vf() { // from class: com.byazt.vev.dt.3
                @Override // com.byazt.p660sq.AbstractC9988vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo48192vf(boolean z2, final Map<String, Object> map) {
                    if (z2) {
                        C10324dt.this.mo50449vf(new Runnable() { // from class: com.byazt.vev.dt.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    AtomicBoolean atomicBoolean = abstractC9988vf.f44931i;
                                    if (atomicBoolean == null || atomicBoolean.get()) {
                                        return;
                                    }
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    C10324dt.this.m50447vf(context, str, c10323a, (WebResourceResponse) pairM50433vf.second, (C7892fo) pairM50434vf.second, map, abstractC9988vf);
                                } catch (Throwable th) {
                                    C8826qa.m41139vf(th);
                                }
                            }
                        });
                    }
                }
            });
        }
        return (WebResourceResponse) pairM50433vf.first;
    }

    /* JADX INFO: renamed from: vf */
    public void m50447vf(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map, AbstractC9988vf abstractC9988vf) {
        if (abstractC9988vf.mo48188vf(c7892fo)) {
            C9390c.m44357a().m52312kn();
            if (C9390c.m44357a().m52312kn() == 1) {
                abstractC9988vf.mo48181vf(context, str, c10323a, webResourceResponse, c7892fo, map);
            } else {
                abstractC9988vf.mo48176a(context, str, c10323a, webResourceResponse, c7892fo, map);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private Pair<WebResourceResponse, WebResourceResponse> m50433vf(WebResourceResponse webResourceResponse) {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (C11072a.m54017vf(webResourceResponse.getData(), byteArrayOutputStream) != -1) {
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                try {
                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e) {
                    e = e;
                    C8826qa.m41139vf(e);
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                    byteArrayInputStream2 = null;
                }
            } else {
                byteArrayInputStream2 = null;
                byteArrayInputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            byteArrayInputStream = null;
        }
        if (!m50432t()) {
            return null;
        }
        String mimeType = webResourceResponse.getMimeType();
        String encoding = webResourceResponse.getEncoding();
        int statusCode = webResourceResponse.getStatusCode();
        String reasonPhrase = webResourceResponse.getReasonPhrase();
        Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
        if (byteArrayInputStream == null) {
            byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
        }
        WebResourceResponse webResourceResponse2 = new WebResourceResponse(mimeType, encoding, statusCode, reasonPhrase, responseHeaders, byteArrayInputStream);
        String mimeType2 = webResourceResponse.getMimeType();
        String encoding2 = webResourceResponse.getEncoding();
        int statusCode2 = webResourceResponse.getStatusCode();
        String reasonPhrase2 = webResourceResponse.getReasonPhrase();
        Map<String, String> responseHeaders2 = webResourceResponse.getResponseHeaders();
        if (byteArrayInputStream2 == null) {
            byteArrayInputStream2 = new ByteArrayInputStream(new byte[0]);
        }
        return new Pair<>(webResourceResponse2, new WebResourceResponse(mimeType2, encoding2, statusCode2, reasonPhrase2, responseHeaders2, byteArrayInputStream2));
    }

    /* JADX INFO: renamed from: vf */
    private Pair<WebResourceResponse, C7892fo> m50434vf(C10323a c10323a) {
        if (m50432t() && c10323a != null) {
            try {
                C7898l c7898lM53998w = C9530i.m45672vf().m45673a().m53998w();
                AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
                Map<String, String> mapM50429t = c10323a.m50429t();
                if (mapM50429t != null) {
                    for (String str : mapM50429t.keySet()) {
                        vfVar.m34919a(str, mapM50429t.get(str));
                    }
                }
                vfVar.m34927vf(c10323a.m50430vf().toString());
                AbstractC7901qa abstractC7901qaMo34890a = c7898lM53998w.mo34934vf(vfVar.m34920a()).mo34890a();
                int iMo34993t = abstractC7901qaMo34890a.mo34993t();
                if (iMo34993t == 200) {
                    HashMap map = new HashMap();
                    C7904w c7904wMo34992mj = abstractC7901qaMo34890a.mo34992mj();
                    if (c7904wMo34992mj != null) {
                        for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                            map.put(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i));
                        }
                    }
                    InputStream inputStreamMo34898t = abstractC7901qaMo34890a.mo34997w().mo34898t();
                    C7892fo c7892foM50435vf = m50435vf(map);
                    return new Pair<>(new WebResourceResponse(c7892foM50435vf.m34907vf() + "/" + c7892foM50435vf.m34905a(), c7892foM50435vf.m34906t() == null ? null : c7892foM50435vf.m34906t().toString(), iMo34993t, m50438vf(iMo34993t), map, inputStreamMo34898t), c7892foM50435vf);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C7892fo m50435vf(Map<String, String> map) {
        String str;
        if (map == null) {
            str = null;
        } else if (map.containsKey("Content-Type")) {
            str = map.get("Content-Type");
        } else if (map.containsKey("content-type")) {
            str = map.get("content-type");
        } else if (map.containsKey("CONTENT-TYPE")) {
            str = map.get("CONTENT-TYPE");
        }
        if (TextUtils.isEmpty(str)) {
            str = "text/html; charset=UTF-8";
        }
        return C7892fo.m34904vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m50440vf(Context context) {
        if (m50432t()) {
            try {
                File file = new File(m50431a(context));
                if (System.currentTimeMillis() - file.lastModified() <= C3774b.f5560a || !file.exists()) {
                    return;
                }
                C11073vf.m54020a(m50431a(context));
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m50431a(Context context) {
        return C8821mj.m41055a(context, false, null).getAbsolutePath() + File.separator + ".lp_cache";
    }

    /* JADX INFO: renamed from: dt */
    public void m50443dt() {
        if (!this.f46915dt.isEmpty()) {
            Iterator<AbstractC9988vf> it = this.f46915dt.iterator();
            while (it.hasNext()) {
                it.next().mo48179t();
            }
        }
        this.f46915dt.clear();
    }

    /* JADX INFO: renamed from: vf */
    public void m50448vf(WebView webView, String str) {
        if (C8816jq.m41022vf(str)) {
            this.f46914a.incrementAndGet();
            this.f46914a.get();
            Iterator<AbstractC9988vf> it = this.f46915dt.iterator();
            while (it.hasNext()) {
                it.next().mo48183vf(str);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m50438vf(int i) {
        if (i == 100) {
            return "Continue";
        }
        if (i == 101) {
            return "Switching Protocols";
        }
        switch (i) {
            case 200:
                return C5750cb.f21390k;
            case 201:
                return "Created";
            case 202:
                return "Accepted";
            case 203:
                return "Non-Authoritative Information";
            case 204:
                return "No Content";
            case 205:
                return "Reset Content";
            case 206:
                return "Partial Content";
            default:
                switch (i) {
                    case 400:
                        return "Bad Request";
                    case 401:
                        return "Unauthorized";
                    case 402:
                        return "Payment Required";
                    case 403:
                        return "Forbidden";
                    case 404:
                        return "Not Found";
                    case 405:
                        return "Method Not Allowed";
                    case 406:
                        return "Not Acceptable";
                    case 407:
                        return "Proxy Authentication Required";
                    case 408:
                        return "Request Time-out";
                    case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                        return "Conflict";
                    case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                        return "Gone";
                    case TTAdConstant.IMAGE_CODE /* 411 */:
                        return "Length Required";
                    case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                        return "Precondition Failed";
                    case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                        return "Request Entity Too Large";
                    case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                        return "Request-URI Too Large";
                    case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                        return "Unsupported Media Type";
                    case 416:
                        return "Requested range not satisfiable";
                    case 417:
                        return "Expectation Failed";
                    default:
                        switch (i) {
                            case 500:
                                return "Internal Server Error";
                            case 501:
                                return "Not Implemented";
                            case 502:
                                return "Bad Gateway";
                            case 503:
                                return "Service Unavailable";
                            case 504:
                                return "Gateway Time-out";
                            case 505:
                                return "HTTP Version not supported";
                            default:
                                return "";
                        }
                }
        }
    }
}
