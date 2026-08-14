package com.alipay.sdk.p048m.p089w;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.ConditionVariable;
import android.text.TextUtils;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.sdk.p048m.p051b.C3650c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p076n0.C3739a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p089w.C3788a;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.alipay.sdk.m.w.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3789b {

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$a */
    public static class a implements C3788a.a<Object, Boolean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alipay.sdk.p048m.p089w.C3788a.a
        /* JADX INFO: renamed from: a */
        public Boolean mo3061a(Object obj) {
            return Boolean.valueOf((obj instanceof String) || obj == null);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$b */
    public static class b implements Callable<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f5644a;

        public b(Context context) {
            this.f5644a = context;
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            return C3650c.m2462a(this.f5644a);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$c */
    public static class c implements C3788a.a<Object, Boolean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alipay.sdk.p048m.p089w.C3788a.a
        /* JADX INFO: renamed from: a */
        public Boolean mo3061a(Object obj) {
            return Boolean.valueOf((obj instanceof NetworkInfo) || obj == null);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$d */
    public static class d implements Callable<NetworkInfo> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f5645a;

        public d(Context context) {
            this.f5645a = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public NetworkInfo call() {
            return ((ConnectivityManager) this.f5645a.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$e */
    public static class e implements C3788a.a<Object, Boolean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alipay.sdk.p048m.p089w.C3788a.a
        /* JADX INFO: renamed from: a */
        public Boolean mo3061a(Object obj) {
            return Boolean.valueOf((obj instanceof String) || obj == null);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$f */
    public static class f implements Callable<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f5646a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3770a f5647b;

        public f(Context context, C3770a c3770a) {
            this.f5646a = context;
            this.f5647b = c3770a;
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            try {
                return C3739a.m2750c(this.f5646a);
            } catch (Throwable th) {
                C3718a.m2606b(this.f5647b, C3719b.f5137o, C3719b.f5149u, th.getClass().getName());
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$g */
    public static class g implements C3788a.a<Object, Boolean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.alipay.sdk.p048m.p089w.C3788a.a
        /* JADX INFO: renamed from: a */
        public Boolean mo3061a(Object obj) {
            return Boolean.valueOf((obj instanceof String) || obj == null);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$h */
    public static class h implements Callable<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f5648a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f5649b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f5650c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3770a f5651d;

        /* JADX INFO: renamed from: com.alipay.sdk.m.w.b$h$a */
        public class a implements APSecuritySdk.InitResultListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String[] f5652a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ConditionVariable f5653b;

            public a(String[] strArr, ConditionVariable conditionVariable) {
                this.f5652a = strArr;
                this.f5653b = conditionVariable;
            }

            @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
            public void onResult(APSecuritySdk.TokenResult tokenResult) {
                if (tokenResult != null) {
                    this.f5652a[0] = tokenResult.apdidToken;
                }
                this.f5653b.open();
            }
        }

        public h(String str, String str2, Context context, C3770a c3770a) {
            this.f5648a = str;
            this.f5649b = str2;
            this.f5650c = context;
            this.f5651d = c3770a;
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            HashMap map = new HashMap();
            map.put("tid", this.f5648a);
            map.put("utdid", this.f5649b);
            String[] strArr = {""};
            try {
                APSecuritySdk aPSecuritySdk = APSecuritySdk.getInstance(this.f5650c);
                ConditionVariable conditionVariable = new ConditionVariable();
                aPSecuritySdk.initToken(0, map, new a(strArr, conditionVariable));
                conditionVariable.block(C3774b.f5560a);
            } catch (Throwable th) {
                C3777e.m2955a(th);
                C3718a.m2606b(this.f5651d, C3719b.f5137o, C3719b.f5143r, th.getClass().getName());
            }
            if (TextUtils.isEmpty(strArr[0])) {
                C3718a.m2606b(this.f5651d, C3719b.f5137o, C3719b.f5145s, "missing token");
            }
            return strArr[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static NetworkInfo m3062a(C3770a c3770a, Context context) {
        Context contextM3056a = C3788a.m3056a(context);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return (NetworkInfo) C3788a.m3058a(2, 10L, timeUnit, new c(), new d(contextM3056a), false, 10L, timeUnit, c3770a, false);
    }

    /* JADX INFO: renamed from: b */
    public static String m3064b(C3770a c3770a, Context context) {
        if (!C3731a.m2683z().m2707u()) {
            return "";
        }
        return (String) C3788a.m3058a(1, 1L, TimeUnit.DAYS, new a(), new b(C3788a.m3056a(context)), true, 200L, TimeUnit.MILLISECONDS, c3770a, true);
    }

    /* JADX INFO: renamed from: c */
    public static String m3065c(C3770a c3770a, Context context) {
        return (String) C3788a.m3058a(3, 1L, TimeUnit.DAYS, new e(), new f(C3788a.m3056a(context), c3770a), true, 3L, TimeUnit.SECONDS, c3770a, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m3063a(C3770a c3770a, Context context, String str, String str2) {
        Context contextM3056a = C3788a.m3056a(context);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return (String) C3788a.m3058a(4, 10L, timeUnit, new g(), new h(str, str2, contextM3056a, c3770a), true, 3L, timeUnit, c3770a, true);
    }
}
