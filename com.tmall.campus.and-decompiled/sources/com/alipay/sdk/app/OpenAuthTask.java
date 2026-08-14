package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class OpenAuthTask {
    public static final int Duplex = 5000;
    public static final int NOT_INSTALLED = 4001;

    /* JADX INFO: renamed from: OK */
    public static final int f4860OK = 9000;
    public static final int SYS_ERR = 4000;

    /* JADX INFO: renamed from: e */
    public static final Map<String, Callback> f4861e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public static long f4862f = -1;

    /* JADX INFO: renamed from: g */
    public static final int f4863g = 122;

    /* JADX INFO: renamed from: b */
    public final Activity f4865b;

    /* JADX INFO: renamed from: c */
    public Callback f4866c;

    /* JADX INFO: renamed from: a */
    public volatile boolean f4864a = false;

    /* JADX INFO: renamed from: d */
    public final Handler f4867d = new Handler(Looper.getMainLooper());

    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");

        public String appId;

        BizType(String str) {
            this.appId = str;
        }
    }

    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    /* JADX INFO: renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    public static /* synthetic */ class C3634a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4868a;

        static {
            int[] iArr = new int[BizType.values().length];
            f4868a = iArr;
            try {
                iArr[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4868a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4868a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.app.OpenAuthTask$b */
    public final class RunnableC3635b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f4869a;

        /* JADX INFO: renamed from: b */
        public final String f4870b;

        /* JADX INFO: renamed from: c */
        public final Bundle f4871c;

        public /* synthetic */ RunnableC3635b(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, C3634a c3634a) {
            this(i, str, bundle);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f4866c != null) {
                OpenAuthTask.this.f4866c.onResult(this.f4869a, this.f4870b, this.f4871c);
            }
        }

        public RunnableC3635b(int i, String str, Bundle bundle) {
            this.f4869a = i;
            this.f4870b = str;
            this.f4871c = bundle;
        }
    }

    public OpenAuthTask(Activity activity) {
        this.f4865b = activity;
        C3771b.m2902d().m2905a(activity);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        C3770a c3770a = new C3770a(this.f4865b, String.valueOf(map), "oa-" + bizType);
        this.f4866c = callback;
        if (m2367a(c3770a, str, bizType, map, z)) {
            C3718a.m2605b(this.f4865b, c3770a, "", c3770a.f5528d);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m2367a(C3770a c3770a, String str, BizType bizType, Map<String, String> map, boolean z) {
        PackageInfo packageInfo;
        String strM2364a;
        if (this.f4864a) {
            this.f4867d.post(new RunnableC3635b(this, 4000, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.f4864a = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f4862f <= C3774b.f5560a) {
            this.f4867d.post(new RunnableC3635b(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        f4862f = jElapsedRealtime;
        C3712a.m2573a("");
        String strM3005a = C3786n.m3005a(32);
        HashMap map2 = new HashMap(map);
        map2.put("mqpPkgName", this.f4865b.getPackageName());
        map2.put("mqpScene", "sdk");
        List<C3731a.b> listM2696j = C3731a.m2683z().m2696j();
        if (!C3731a.m2683z().f5315g || listM2696j == null) {
            listM2696j = C3712a.f5053d;
        }
        C3786n.c cVarM3003a = C3786n.m3003a(c3770a, this.f4865b, listM2696j);
        if (cVarM3003a == null || cVarM3003a.m3055a(c3770a) || cVarM3003a.m3054a() || (packageInfo = cVarM3003a.f5633a) == null || packageInfo.versionCode < 122) {
            if (!z) {
                this.f4867d.post(new RunnableC3635b(this, 4001, "支付宝未安装或签名错误", null, null));
                return true;
            }
            map2.put("mqpScheme", String.valueOf(str));
            map2.put("mqpNotifyName", strM3005a);
            map2.put("mqpScene", "landing");
            String strM2365a = m2365a(bizType, map2);
            Intent intent = new Intent(this.f4865b, (Class<?>) H5OpenAuthActivity.class);
            intent.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(strM2365a)));
            C3770a.a.m2900a(c3770a, intent);
            this.f4865b.startActivity(intent);
            return false;
        }
        try {
            try {
                HashMap<String, String> mapM2877a = C3770a.m2877a(c3770a);
                mapM2877a.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                map2.put("mqpLoc", new JSONObject((Map<?, ?>) mapM2877a).toString());
            } catch (Throwable th) {
                C3718a.m2602a(c3770a, C3719b.f5131l, "OpenAuthLocEx", th);
            }
            String strM2365a2 = m2365a(bizType, map2);
            f4861e.put(strM3005a, this.f4866c);
            try {
                strM2364a = m2364a(jElapsedRealtime, strM3005a, bizType, strM2365a2);
            } catch (JSONException e) {
                C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5142q0, e);
                strM2364a = null;
            }
            if (TextUtils.isEmpty(strM2364a)) {
                this.f4867d.post(new RunnableC3635b(this, 4000, "参数错误", null, null));
                return true;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", "20001129").appendQueryParameter("payload", strM2364a).build());
            intent2.addFlags(268435456);
            intent2.setPackage(cVarM3003a.f5633a.packageName);
            try {
                C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5117Y, "" + jElapsedRealtime);
                C3770a.a.m2901a(c3770a, strM3005a);
                this.f4865b.startActivity(intent2);
            } catch (Throwable th2) {
                C3718a.m2602a(c3770a, C3719b.f5131l, "StartWalletEx", th2);
            }
            return false;
        } catch (Throwable unused) {
            this.f4867d.post(new RunnableC3635b(this, 4000, "业务参数错误", null, null));
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m2365a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path("startapp").appendQueryParameter("appId", bizType.appId);
            if (C3634a.f4868a[bizType.ordinal()] == 1) {
                builderAppendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return builderAppendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    /* JADX INFO: renamed from: a */
    private String m2364a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put("session", str);
        jSONObject.put("package", this.f4865b.getPackageName());
        if (bizType != null) {
            jSONObject.put("appId", bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.8.17");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    /* JADX INFO: renamed from: a */
    public static void m2366a(String str, int i, String str2, Bundle bundle) {
        Callback callbackRemove = f4861e.remove(str);
        if (callbackRemove != null) {
            try {
                callbackRemove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                C3777e.m2955a(th);
            }
        }
    }
}
