package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p071l.C3723c;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.alipay.sdk.p048m.p081q.C3764f;
import com.alipay.sdk.p048m.p083r.C3767b;
import com.alipay.sdk.p048m.p083r.EnumC3766a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3780h;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.alipay.sdk.p048m.p090x.C3790a;
import com.alipay.sdk.util.H5PayResultModel;
import com.anythink.core.p215e.C5273l;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: loaded from: classes2.dex */
public class PayTask {

    /* JADX INFO: renamed from: h */
    public static final Object f4885h = C3780h.class;

    /* JADX INFO: renamed from: i */
    public static long f4886i;

    /* JADX INFO: renamed from: a */
    public Activity f4887a;

    /* JADX INFO: renamed from: b */
    public C3790a f4888b;

    /* JADX INFO: renamed from: c */
    public final String f4889c = "wappaygw.alipay.com/service/rest.htm";

    /* JADX INFO: renamed from: d */
    public final String f4890d = "mclient.alipay.com/service/rest.htm";

    /* JADX INFO: renamed from: e */
    public final String f4891e = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* JADX INFO: renamed from: f */
    public final String f4892f = "mclient.alipay.com/cashier/mobilepay.htm";

    /* JADX INFO: renamed from: g */
    public Map<String, C3640c> f4893g = new HashMap();

    /* JADX INFO: renamed from: com.alipay.sdk.app.PayTask$a */
    public class RunnableC3638a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f4894a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f4895b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ H5PayCallback f4896c;

        public RunnableC3638a(String str, boolean z, H5PayCallback h5PayCallback) {
            this.f4894a = str;
            this.f4895b = z;
            this.f4896c = h5PayCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            H5PayResultModel h5PayResultModelH5Pay = PayTask.this.h5Pay(new C3770a(PayTask.this.f4887a, this.f4894a, "payInterceptorWithUrl"), this.f4894a, this.f4895b);
            C3777e.m2959d(C3721a.f5176A, "inc finished: " + h5PayResultModelH5Pay.getResultCode());
            this.f4896c.onPayResult(h5PayResultModelH5Pay);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.app.PayTask$b */
    public class C3639b implements C3780h.f {
        public C3639b() {
        }

        @Override // com.alipay.sdk.p048m.p087u.C3780h.f
        /* JADX INFO: renamed from: a */
        public void mo2359a() {
            PayTask.this.dismissLoading();
        }

        @Override // com.alipay.sdk.p048m.p087u.C3780h.f
        /* JADX INFO: renamed from: b */
        public void mo2360b() {
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.app.PayTask$c */
    public class C3640c {

        /* JADX INFO: renamed from: a */
        public String f4899a;

        /* JADX INFO: renamed from: b */
        public String f4900b;

        /* JADX INFO: renamed from: c */
        public String f4901c;

        /* JADX INFO: renamed from: d */
        public String f4902d;

        public C3640c() {
            this.f4899a = "";
            this.f4900b = "";
            this.f4901c = "";
            this.f4902d = "";
        }

        /* JADX INFO: renamed from: a */
        public String m2387a() {
            return this.f4901c;
        }

        /* JADX INFO: renamed from: b */
        public String m2389b() {
            return this.f4899a;
        }

        /* JADX INFO: renamed from: c */
        public String m2391c() {
            return this.f4900b;
        }

        /* JADX INFO: renamed from: d */
        public String m2393d() {
            return this.f4902d;
        }

        /* JADX INFO: renamed from: a */
        public void m2388a(String str) {
            this.f4901c = str;
        }

        /* JADX INFO: renamed from: b */
        public void m2390b(String str) {
            this.f4899a = str;
        }

        /* JADX INFO: renamed from: c */
        public void m2392c(String str) {
            this.f4900b = str;
        }

        /* JADX INFO: renamed from: d */
        public void m2394d(String str) {
            this.f4902d = str;
        }

        public /* synthetic */ C3640c(PayTask payTask, RunnableC3638a runnableC3638a) {
            this();
        }
    }

    public PayTask(Activity activity) {
        this.f4887a = activity;
        C3771b.m2902d().m2905a(this.f4887a);
        this.f4888b = new C3790a(activity, C3790a.f5656j);
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        try {
            C3771b.m2902d().m2905a(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - f4886i < C3731a.m2683z().m2690d()) {
                return false;
            }
            f4886i = jElapsedRealtime;
            C3731a.m2683z().m2685a(C3770a.m2886h(), context.getApplicationContext(), false, 4);
            return true;
        } catch (Exception e) {
            C3777e.m2955a(e);
            return false;
        }
    }

    public void dismissLoading() {
        C3790a c3790a = this.f4888b;
        if (c3790a != null) {
            c3790a.m3072a();
            this.f4888b = null;
        }
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String strTrim = str.trim();
                if (strTrim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || strTrim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String strTrim2 = strTrim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim2)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + C3786n.m3011a("<request_token>", "</request_token>", C3786n.m3030b(strTrim2).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + m2375a(this.f4887a) + "\"";
                    }
                }
                if (strTrim.startsWith("https://mclient.alipay.com/service/rest.htm") || strTrim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String strTrim3 = strTrim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(strTrim3)) {
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + C3786n.m3011a("<request_token>", "</request_token>", C3786n.m3030b(strTrim3).get("req_data")) + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + m2375a(this.f4887a) + "\"";
                    }
                }
                if ((strTrim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || strTrim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((strTrim.contains("alipay.wap.create.direct.pay.by.user") || strTrim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(strTrim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", m2375a(this.f4887a));
                    return C3770a.f5510C + jSONObject.toString();
                }
                RunnableC3638a runnableC3638a = null;
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String strM3011a = C3786n.m3011a("?", "", str);
                    if (!TextUtils.isEmpty(strM3011a)) {
                        Map<String, String> mapM3030b = C3786n.m3030b(strM3011a);
                        StringBuilder sb = new StringBuilder();
                        if (m2386a(false, true, C3719b.f5092B0, sb, mapM3030b, C3719b.f5092B0, "alipay_trade_no")) {
                            m2386a(true, false, "pay_phase_id", sb, mapM3030b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = mapM3030b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(mapM3030b.get(InnoMain.INNO_KEY_CID))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(mapM3030b.get("sid")) || !TextUtils.isEmpty(mapM3030b.get(C5273l.a.f18662aD)))) {
                                str2 = Common.tbStr;
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m2386a(true, true, "extern_token", sb, mapM3030b, "extern_token", InnoMain.INNO_KEY_CID, "sid", C5273l.a.f18662aD)) {
                                return "";
                            }
                            m2386a(true, false, "appenv", sb, mapM3030b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C3640c c3640c = new C3640c(this, runnableC3638a);
                            c3640c.m2390b(mapM3030b.get("return_url"));
                            c3640c.m2392c(mapM3030b.get("show_url"));
                            c3640c.m2388a(mapM3030b.get("pay_order_id"));
                            String str3 = sb.toString() + "&bizcontext=\"" + m2375a(this.f4887a) + "\"";
                            this.f4893g.put(str3, c3640c);
                            return str3;
                        }
                    }
                }
                if (!strTrim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !strTrim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.isSandBox() || !strTrim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (C3731a.m2683z().m2693g() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(strTrim).find()) {
                        Uri uri = Uri.parse(strTrim);
                        String queryParameter = uri.getQueryParameter("return_url");
                        String queryParameter2 = uri.getQueryParameter("show_url");
                        String queryParameter3 = uri.getQueryParameter("pay_order_id");
                        String strM2384a = m2384a(uri.getQueryParameter("trade_nos"), uri.getQueryParameter("alipay_trade_no"));
                        String strM2384a2 = m2384a(uri.getQueryParameter("payPhaseId"), uri.getQueryParameter("pay_phase_id"), uri.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = uri.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(uri.getQueryParameter(InnoMain.INNO_KEY_CID)) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(uri.getQueryParameter("sid")) ? Common.tbStr : "";
                        strArr[3] = !TextUtils.isEmpty(uri.getQueryParameter(C5273l.a.f18662aD)) ? Common.tbStr : "";
                        String strM2384a3 = m2384a(strArr);
                        String strM2384a4 = m2384a(uri.getQueryParameter("extern_token"), uri.getQueryParameter(InnoMain.INNO_KEY_CID), uri.getQueryParameter("sid"), uri.getQueryParameter(C5273l.a.f18662aD));
                        String strM2384a5 = m2384a(uri.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(strM2384a) && !TextUtils.isEmpty(strM2384a3) && !TextUtils.isEmpty(strM2384a4)) {
                            String str4 = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", strM2384a, strM2384a2, strM2384a3, strM2384a4, strM2384a5, m2375a(this.f4887a));
                            C3640c c3640c2 = new C3640c(this, null);
                            c3640c2.m2390b(queryParameter);
                            c3640c2.m2392c(queryParameter2);
                            c3640c2.m2388a(queryParameter3);
                            c3640c2.m2394d(strM2384a);
                            this.f4893g.put(str4, c3640c2);
                            return str4;
                        }
                    }
                }
                String strM2375a = m2375a(this.f4887a);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", strTrim);
                jSONObject2.put("bizcontext", strM2375a);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
        return "";
    }

    public synchronized String fetchTradeToken() {
        return C3781i.m2978a(new C3770a(this.f4887a, "", "fetchTradeToken"), this.f4887a.getApplicationContext());
    }

    public String getVersion() {
        return "15.8.17";
    }

    public synchronized H5PayResultModel h5Pay(C3770a c3770a, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            String[] strArrSplit = m2380a(c3770a, str, z).split(";");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                int iIndexOf = str2.indexOf("={");
                if (iIndexOf >= 0) {
                    String strSubstring = str2.substring(0, iIndexOf);
                    map.put(strSubstring, m2382a(str2, strSubstring));
                }
            }
            if (map.containsKey(C3784l.f5616a)) {
                h5PayResultModel.setResultCode(map.get(C3784l.f5616a));
            }
            h5PayResultModel.setReturnUrl(m2383a(str, map));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
                C3718a.m2606b(c3770a, C3719b.f5131l, C3719b.f5136n0, "");
            }
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5138o0, th);
            C3777e.m2955a(th);
        }
        return h5PayResultModel;
    }

    public synchronized String pay(String str, boolean z) {
        if (C3774b.m2941a()) {
            return C3713b.m2579b();
        }
        return m2380a(new C3770a(this.f4887a, str, "pay"), str, z);
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String strFetchOrderInfoFromH5PayUrl;
        try {
            strFetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
            if (!TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl)) {
                C3777e.m2959d(C3721a.f5176A, "intercepted: " + strFetchOrderInfoFromH5PayUrl);
                new Thread(new RunnableC3638a(strFetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
            }
        } catch (Throwable th) {
            throw th;
        }
        return !TextUtils.isEmpty(strFetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        String strM2380a;
        C3770a c3770a;
        try {
            if (C3774b.m2941a()) {
                strM2380a = C3713b.m2579b();
                c3770a = null;
            } else {
                C3770a c3770a2 = new C3770a(this.f4887a, str, "payV2");
                strM2380a = m2380a(c3770a2, str, z);
                c3770a = c3770a2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return C3784l.m2991a(c3770a, strM2380a);
    }

    public void showLoading() {
        C3790a c3790a = this.f4888b;
        if (c3790a != null) {
            c3790a.m3077d();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0163 A[Catch: all -> 0x0007, PHI: r9
  0x0163: PHI (r9v18 java.lang.String) = (r9v17 java.lang.String), (r9v20 java.lang.String) binds: [B:36:0x0161, B:31:0x010b] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0007, blocks: (B:4:0x0003, B:7:0x000a, B:9:0x0013, B:11:0x0027, B:12:0x002b, B:14:0x004c, B:16:0x0054, B:17:0x0057, B:19:0x005b, B:21:0x0063, B:22:0x0070, B:24:0x0078, B:30:0x00c0, B:38:0x0170, B:37:0x0163, B:35:0x0116, B:42:0x0197, B:44:0x01e4, B:45:0x01f1, B:46:0x01ff, B:13:0x0047, B:34:0x010f, B:27:0x0089, B:29:0x00a3), top: B:51:0x0003, inners: #0, #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized String m2380a(C3770a c3770a, String str, boolean z) {
        String strM2575a;
        if (z) {
            try {
                showLoading();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str.contains("payment_inst=")) {
            String strSubstring = str.substring(str.indexOf("payment_inst=") + 13);
            int iIndexOf = strSubstring.indexOf(38);
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            C3712a.m2573a(strSubstring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C3712a.m2573a("");
        }
        if (str.contains(C3721a.f5201w)) {
            C3721a.f5202x = true;
        }
        if (C3721a.f5202x) {
            if (str.startsWith(C3721a.f5203y)) {
                str = str.substring(str.indexOf(C3721a.f5203y) + 53);
            } else if (str.startsWith(C3721a.f5204z)) {
                str = str.substring(str.indexOf(C3721a.f5204z) + 52);
            }
        }
        strM2575a = "";
        try {
            C3777e.m2959d(C3721a.f5176A, "pay prepared: " + str);
            strM2575a = m2381a(str, c3770a);
            C3777e.m2959d(C3721a.f5176A, "pay raw result: " + strM2575a);
            C3781i.m2980a(c3770a, this.f4887a.getApplicationContext(), strM2575a);
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
        } catch (Throwable th2) {
            try {
                strM2575a = C3713b.m2575a();
                C3777e.m2955a(th2);
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
                if (!C3731a.m2683z().m2702p()) {
                }
            } catch (Throwable th3) {
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5115W, C3784l.m2989a(strM2575a, C3784l.f5616a) + "|" + C3784l.m2989a(strM2575a, C3784l.f5617b));
                if (!C3731a.m2683z().m2702p()) {
                    C3731a.m2683z().m2685a(c3770a, this.f4887a.getApplicationContext(), false, 3);
                }
                dismissLoading();
                C3718a.m2605b(this.f4887a.getApplicationContext(), c3770a, str, c3770a.f5528d);
                throw th3;
            }
        }
        if (!C3731a.m2683z().m2702p()) {
            C3731a.m2683z().m2685a(c3770a, this.f4887a.getApplicationContext(), false, 3);
        }
        dismissLoading();
        C3718a.m2605b(this.f4887a.getApplicationContext(), c3770a, str, c3770a.f5528d);
        C3777e.m2959d(C3721a.f5176A, "pay returning: " + strM2575a);
        return strM2575a;
    }

    /* JADX INFO: renamed from: a */
    public static String m2375a(Context context) {
        String str;
        String str2;
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            str = packageInfo.versionName;
        } catch (Exception e) {
            e = e;
            str = "";
        }
        try {
            str2 = packageInfo.packageName;
        } catch (Exception e2) {
            e = e2;
            C3777e.m2955a(e);
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", C3721a.f5185g);
            jSONObject.put(C3770a.f5517s, "and_lite");
            jSONObject.put(C3770a.f5518t, "h.a.3.8.17");
            jSONObject.put(C3770a.f5519u, str2);
            jSONObject.put(C3770a.f5521w, str);
            jSONObject.put("sdk_start_time", System.currentTimeMillis());
            if (!TextUtils.isEmpty("sc")) {
                jSONObject.put("sc", "h5tonative");
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C3777e.m2955a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m2384a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private boolean m2386a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append("&");
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    /* JADX INFO: renamed from: a */
    private String m2383a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean zEquals = "9000".equals(map.get(C3784l.f5616a));
        String str2 = map.get("result");
        C3640c c3640cRemove = this.f4893g.remove(str);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String strM2384a = m2384a(C3786n.m3011a("&callBackUrl=\"", "\"", str2), C3786n.m3011a("&call_back_url=\"", "\"", str2), C3786n.m3011a(C3721a.f5199u, "\"", str2), URLDecoder.decode(C3786n.m3011a(C3721a.f5200v, "&", str2), SymbolExpUtil.CHARSET_UTF8), URLDecoder.decode(C3786n.m3011a("&callBackUrl=", "&", str2), SymbolExpUtil.CHARSET_UTF8), C3786n.m3011a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(strM2384a)) {
                return strM2384a;
            }
        }
        if (c3640cRemove != null) {
            String strM2389b = zEquals ? c3640cRemove.m2389b() : c3640cRemove.m2391c();
            if (!TextUtils.isEmpty(strM2389b)) {
                return strM2389b;
            }
        }
        return c3640cRemove != null ? C3731a.m2683z().m2701o() : "";
    }

    /* JADX INFO: renamed from: a */
    private String m2382a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C3781i.f5608d));
    }

    /* JADX INFO: renamed from: a */
    private C3780h.f m2374a() {
        return new C3639b();
    }

    /* JADX INFO: renamed from: a */
    private String m2381a(String str, C3770a c3770a) {
        String strM2888a = c3770a.m2888a(str);
        if (strM2888a.contains("paymethod=\"expressGateway\"")) {
            return m2378a(c3770a, strM2888a);
        }
        List<C3731a.b> listM2696j = C3731a.m2683z().m2696j();
        if (!C3731a.m2683z().f5315g || listM2696j == null) {
            listM2696j = C3712a.f5053d;
        }
        if (C3786n.m3019a(c3770a, (Context) this.f4887a, listM2696j, true)) {
            C3780h c3780h = new C3780h(this.f4887a, c3770a, m2374a());
            C3777e.m2959d(C3721a.f5176A, "pay inner started: " + strM2888a);
            String strM2976a = c3780h.m2976a(strM2888a, false);
            if (!TextUtils.isEmpty(strM2976a)) {
                if (strM2976a.contains("resultStatus={" + EnumC3714c.ACTIVITY_NOT_START_EXIT.m2587b() + C3781i.f5608d)) {
                    C3786n.m3016a("alipaySdk", C3722b.f5221q, this.f4887a, c3770a);
                    strM2976a = c3780h.m2976a(strM2888a, true);
                }
            }
            C3777e.m2959d(C3721a.f5176A, "pay inner raw result: " + strM2976a);
            c3780h.m2977a();
            boolean zM2706t = C3731a.m2683z().m2706t();
            if (!TextUtils.equals(strM2976a, "failed") && !TextUtils.equals(strM2976a, C3780h.f5587j) && (!zM2706t || !c3770a.m2896e())) {
                if (TextUtils.isEmpty(strM2976a)) {
                    return C3713b.m2575a();
                }
                if (!strM2976a.contains(PayResultActivity.f4873b)) {
                    return strM2976a;
                }
                C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5130k0);
                return m2379a(c3770a, strM2888a, listM2696j, strM2976a, this.f4887a);
            }
            C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5127i0);
            return m2378a(c3770a, strM2888a);
        }
        C3718a.m2600a(c3770a, C3719b.f5131l, C3719b.f5128j0);
        return m2378a(c3770a, strM2888a);
    }

    /* JADX INFO: renamed from: a */
    public static String m2379a(C3770a c3770a, String str, List<C3731a.b> list, String str2, Activity activity) {
        C3786n.c cVarM3003a = C3786n.m3003a(c3770a, activity, list);
        if (cVarM3003a == null || cVarM3003a.m3055a(c3770a) || cVarM3003a.m3054a() || !TextUtils.equals(cVarM3003a.f5633a.packageName, "hk.alipay.wallet")) {
            return str2;
        }
        C3777e.m2957b(C3721a.f5176A, "PayTask not_login");
        String strValueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> map = PayResultActivity.f4874c;
        map.put(strValueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra(PayResultActivity.f4877f, str);
        intent.putExtra(PayResultActivity.f4878g, activity.getPackageName());
        intent.putExtra(PayResultActivity.f4876e, strValueOf);
        C3770a.a.m2900a(c3770a, intent);
        activity.startActivity(intent);
        synchronized (map.get(strValueOf)) {
            try {
                C3777e.m2957b(C3721a.f5176A, "PayTask wait");
                map.get(strValueOf).wait();
            } catch (InterruptedException unused) {
                C3777e.m2957b(C3721a.f5176A, "PayTask interrupted");
                return C3713b.m2575a();
            }
        }
        String str3 = PayResultActivity.C3637b.f4884b;
        C3777e.m2957b(C3721a.f5176A, "PayTask ret: " + str3);
        return str3;
    }

    /* JADX INFO: renamed from: a */
    private String m2378a(C3770a c3770a, String str) {
        showLoading();
        EnumC3714c enumC3714cM2583b = null;
        try {
            try {
                JSONObject jSONObjectM2798c = new C3764f().mo2814a(c3770a, this.f4887a.getApplicationContext(), str).m2798c();
                String strOptString = jSONObjectM2798c.optString("end_code", null);
                List<C3767b> listM2854a = C3767b.m2854a(jSONObjectM2798c.optJSONObject(C3723c.f5224c).optJSONObject(C3723c.f5225d));
                for (int i = 0; i < listM2854a.size(); i++) {
                    if (listM2854a.get(i).m2858a() == EnumC3766a.Update) {
                        C3767b.m2855a(listM2854a.get(i));
                    }
                }
                m2385a(c3770a, jSONObjectM2798c);
                dismissLoading();
                C3718a.m2599a(this.f4887a, c3770a, str, c3770a.f5528d);
                for (int i2 = 0; i2 < listM2854a.size(); i2++) {
                    C3767b c3767b = listM2854a.get(i2);
                    if (c3767b.m2858a() == EnumC3766a.WapPay) {
                        return m2376a(c3770a, c3767b);
                    }
                    if (c3767b.m2858a() == EnumC3766a.OpenWeb) {
                        return m2377a(c3770a, c3767b, strOptString);
                    }
                }
            } finally {
                dismissLoading();
                C3718a.m2599a(this.f4887a, c3770a, str, c3770a.f5528d);
            }
        } catch (IOException e) {
            EnumC3714c enumC3714cM2583b2 = EnumC3714c.m2583b(EnumC3714c.NETWORK_ERROR.m2587b());
            C3718a.m2604a(c3770a, "net", e);
            dismissLoading();
            C3718a.m2599a(this.f4887a, c3770a, str, c3770a.f5528d);
            enumC3714cM2583b = enumC3714cM2583b2;
        } catch (Throwable th) {
            C3777e.m2955a(th);
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5091B, th);
            dismissLoading();
            C3718a.m2599a(this.f4887a, c3770a, str, c3770a.f5528d);
        }
        if (enumC3714cM2583b == null) {
            enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.FAILED.m2587b());
        }
        return C3713b.m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
    }

    /* JADX INFO: renamed from: a */
    private void m2385a(C3770a c3770a, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("tid");
            String strOptString2 = jSONObject.optString(C3772a.f5545j);
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            C3772a.m2908a(C3771b.m2902d().m2906b()).m2919a(strOptString, strOptString2);
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5108P, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        r0 = r6.m2860c();
        r11 = com.alipay.sdk.p048m.p067j.C3713b.m2576a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.p048m.p087u.C3786n.m3043e(r10, r0[2]));
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m2377a(C3770a c3770a, C3767b c3767b, String str) {
        boolean zM2580c;
        String strM2581d;
        String[] strArrM2860c = c3767b.m2860c();
        Intent intent = new Intent(this.f4887a, (Class<?>) H5PayActivity.class);
        try {
            JSONObject jSONObjectM3050h = C3786n.m3050h(new String(C3734a.m2736a(strArrM2860c[2])));
            intent.putExtra("url", strArrM2860c[0]);
            intent.putExtra("title", strArrM2860c[1]);
            intent.putExtra("version", AbstractC3792c.f5672d);
            intent.putExtra("method", jSONObjectM3050h.optString("method", "POST"));
            C3713b.m2578a(false);
            C3713b.m2577a((String) null);
            C3770a.a.m2900a(c3770a, intent);
            this.f4887a.startActivity(intent);
            Object obj = f4885h;
            synchronized (obj) {
                try {
                    obj.wait();
                    zM2580c = C3713b.m2580c();
                    strM2581d = C3713b.m2581d();
                    C3713b.m2578a(false);
                    C3713b.m2577a((String) null);
                } catch (InterruptedException e) {
                    C3777e.m2955a(e);
                    return C3713b.m2575a();
                }
            }
            String strM2576a = "";
            if (zM2580c) {
                try {
                    List<C3767b> listM2854a = C3767b.m2854a(C3786n.m3050h(new String(C3734a.m2736a(strM2581d))));
                    int i = 0;
                    while (true) {
                        if (i >= listM2854a.size()) {
                            break;
                        }
                        C3767b c3767b2 = listM2854a.get(i);
                        if (c3767b2.m2858a() == EnumC3766a.SetResult) {
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    C3777e.m2955a(th);
                    C3718a.m2603a(c3770a, C3719b.f5131l, C3719b.f5091B, th, strM2581d);
                }
            }
            if (!TextUtils.isEmpty(strM2576a)) {
                return strM2576a;
            }
            try {
                return C3713b.m2576a(Integer.valueOf(str).intValue(), "", "");
            } catch (Throwable th2) {
                C3718a.m2603a(c3770a, C3719b.f5131l, C3719b.f5091B, th2, "endCode: " + str);
                return C3713b.m2576a(8000, "", "");
            }
        } catch (Throwable th3) {
            C3777e.m2955a(th3);
            C3718a.m2603a(c3770a, C3719b.f5131l, C3719b.f5091B, th3, Arrays.toString(strArrM2860c));
            return C3713b.m2575a();
        }
    }

    /* JADX INFO: renamed from: a */
    private String m2376a(C3770a c3770a, C3767b c3767b) {
        String[] strArrM2860c = c3767b.m2860c();
        Intent intent = new Intent(this.f4887a, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrM2860c[0]);
        if (strArrM2860c.length == 2) {
            bundle.putString("cookie", strArrM2860c[1]);
        }
        intent.putExtras(bundle);
        C3770a.a.m2900a(c3770a, intent);
        this.f4887a.startActivity(intent);
        Object obj = f4885h;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e) {
                C3777e.m2955a(e);
                return C3713b.m2575a();
            }
        }
        String strM2581d = C3713b.m2581d();
        return TextUtils.isEmpty(strM2581d) ? C3713b.m2575a() : strM2581d;
    }
}
