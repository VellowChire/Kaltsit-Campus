package com.alipay.sdk.p048m.p087u;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.APayEntranceActivity;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3780h {

    /* JADX INFO: renamed from: i */
    public static final String f5586i = "failed";

    /* JADX INFO: renamed from: j */
    public static final String f5587j = "scheme_failed";

    /* JADX INFO: renamed from: a */
    public Activity f5588a;

    /* JADX INFO: renamed from: b */
    public volatile IAlixPay f5589b;

    /* JADX INFO: renamed from: d */
    public boolean f5591d;

    /* JADX INFO: renamed from: e */
    public f f5592e;

    /* JADX INFO: renamed from: f */
    public final C3770a f5593f;

    /* JADX INFO: renamed from: c */
    public final Object f5590c = IAlixPay.class;

    /* JADX INFO: renamed from: g */
    public boolean f5594g = false;

    /* JADX INFO: renamed from: h */
    public String f5595h = null;

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$a */
    public class a implements APayEntranceActivity.InterfaceC3631a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f5596a;

        public a(Object obj) {
            this.f5596a = obj;
        }

        @Override // com.alipay.sdk.app.APayEntranceActivity.InterfaceC3631a
        /* JADX INFO: renamed from: a */
        public void mo2349a(String str) {
            C3780h.this.f5595h = str;
            synchronized (this.f5596a) {
                try {
                    this.f5596a.notify();
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ APayEntranceActivity.InterfaceC3631a f5598a;

        public b(APayEntranceActivity.InterfaceC3631a interfaceC3631a) {
            this.f5598a = interfaceC3631a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3780h.this.f5593f == null || C3780h.this.f5593f.m2895d()) {
                return;
            }
            C3718a.m2606b(C3780h.this.f5593f, C3719b.f5131l, C3719b.f5123e0, "");
            if (C3731a.m2683z().m2706t()) {
                C3780h.this.f5593f.m2892b(true);
                this.f5598a.mo2349a(C3713b.m2575a());
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Intent f5600a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f5601b;

        public c(Intent intent, Object obj) {
            this.f5600a = intent;
            this.f5601b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C3780h.this.f5588a != null) {
                    C3780h.this.f5588a.startActivity(this.f5600a);
                } else {
                    C3718a.m2606b(C3780h.this.f5593f, C3719b.f5131l, C3719b.f5121c0, "");
                    Context contextM2887a = C3780h.this.f5593f.m2887a();
                    if (contextM2887a != null) {
                        contextM2887a.startActivity(this.f5600a);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$d */
    public class d extends IRemoteServiceCallback.Stub {
        public d() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public int getVersion() throws RemoteException {
            return 4;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public boolean isHideLoadingScreen() throws RemoteException {
            return false;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z, String str) throws RemoteException {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C3718a.m2601a(C3780h.this.f5593f, C3719b.f5139p, str, str2);
            if (TextUtils.equals(str2, "ActivityStartSuccess")) {
                if (C3780h.this.f5592e != null) {
                    C3780h.this.f5592e.mo2359a();
                }
                if (C3780h.this.f5593f != null) {
                    C3780h.this.f5593f.m2894c(true);
                }
            }
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i);
                intent.putExtras(bundle);
            } catch (Exception e) {
                C3718a.m2602a(C3780h.this.f5593f, C3719b.f5131l, C3719b.f5118Z, e);
            }
            intent.setClassName(str, str2);
            try {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                C3718a.m2601a(C3780h.this.f5593f, C3719b.f5131l, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
            } catch (Throwable unused) {
            }
            try {
                if (C3780h.this.f5588a == null) {
                    C3718a.m2606b(C3780h.this.f5593f, C3719b.f5131l, C3719b.f5119a0, "");
                    Context contextM2887a = C3780h.this.f5593f.m2887a();
                    if (contextM2887a != null) {
                        contextM2887a.startActivity(intent);
                        return;
                    }
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C3780h.this.f5588a.startActivity(intent);
                C3718a.m2601a(C3780h.this.f5593f, C3719b.f5131l, "stAct2", "" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            } catch (Throwable th) {
                C3718a.m2602a(C3780h.this.f5593f, C3719b.f5131l, C3719b.f5120b0, th);
                throw th;
            }
        }

        public /* synthetic */ d(C3780h c3780h, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$e */
    public class e implements ServiceConnection {
        public e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3718a.m2600a(C3780h.this.f5593f, C3719b.f5131l, "srvCon");
            synchronized (C3780h.this.f5590c) {
                C3780h.this.f5589b = IAlixPay.Stub.asInterface(iBinder);
                C3780h.this.f5590c.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3718a.m2600a(C3780h.this.f5593f, C3719b.f5131l, "srvDis");
            C3780h.this.f5589b = null;
        }

        public /* synthetic */ e(C3780h c3780h, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.h$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo2359a();

        /* JADX INFO: renamed from: b */
        void mo2360b();
    }

    public C3780h(Activity activity, C3770a c3770a, f fVar) {
        this.f5588a = activity;
        this.f5593f = c3770a;
        this.f5592e = fVar;
        C3777e.m2959d(C3721a.f5176A, "alipaySdk");
    }

    /* JADX INFO: renamed from: a */
    public String m2976a(String str, boolean z) {
        C3786n.c cVarM3003a;
        String strM3025b = "";
        try {
            List<C3731a.b> listM2696j = C3731a.m2683z().m2696j();
            if (!C3731a.m2683z().f5315g || listM2696j == null) {
                listM2696j = C3712a.f5053d;
            }
            cVarM3003a = C3786n.m3003a(this.f5593f, this.f5588a, listM2696j);
        } catch (Throwable th) {
            th = th;
            cVarM3003a = null;
        }
        if (cVarM3003a != null) {
            try {
                if (cVarM3003a.m3055a(this.f5593f) || cVarM3003a.m3054a() || C3786n.m3018a(cVarM3003a.f5633a)) {
                    return "failed";
                }
                PackageInfo packageInfo = cVarM3003a.f5633a;
                if (packageInfo != null && !C3786n.f5621b.equals(packageInfo.packageName)) {
                    strM3025b = cVarM3003a.f5633a.packageName;
                } else {
                    strM3025b = C3786n.m3025b();
                }
                PackageInfo packageInfo2 = cVarM3003a.f5633a;
                packageInfo = packageInfo2 != null ? packageInfo2 : null;
                String strM2689c = C3731a.m2683z().m2689c();
                if (strM2689c != null) {
                    if (strM2689c.length() > 0) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strM2689c).optJSONObject(strM3025b);
                            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    int i = Integer.parseInt(next);
                                    if (packageInfo != null && packageInfo.versionCode >= i) {
                                        try {
                                            boolean zM2687a = C3731a.m2683z().m2687a(this.f5588a, Integer.parseInt(jSONObjectOptJSONObject.getString(next)));
                                            this.f5594g = zM2687a;
                                            if (zM2687a) {
                                                break;
                                            }
                                        } catch (Exception unused) {
                                            continue;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                C3718a.m2602a(this.f5593f, C3719b.f5131l, C3719b.f5106N, th);
            }
            boolean zM3031b = C3786n.m3031b(this.f5593f);
            if ((z || this.f5594g) && !zM3031b && m2972a(strM3025b, this.f5588a, this.f5593f)) {
                return m2969a(str, strM3025b, packageInfo);
            }
            return m2970a(str, strM3025b, packageInfo, cVarM3003a);
        }
        return "failed";
    }

    /* JADX INFO: renamed from: a */
    private void m2971a(C3786n.c cVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (cVar == null || (packageInfo = cVar.f5633a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.f5588a.startActivity(intent);
        } catch (Throwable th) {
            C3718a.m2602a(this.f5593f, C3719b.f5131l, C3719b.f5125g0, th);
        }
        Thread.sleep(200L);
    }

    /* JADX INFO: renamed from: a */
    private String m2969a(String str, String str2, PackageInfo packageInfo) {
        String str3 = packageInfo != null ? packageInfo.versionName : "";
        C3777e.m2959d(C3721a.f5176A, "pay payInvokeAct");
        C3718a.m2601a(this.f5593f, C3719b.f5131l, C3719b.f5116X, str2 + "|" + str3);
        Activity activity = this.f5588a;
        C3770a c3770a = this.f5593f;
        C3718a.m2599a(activity, c3770a, str, c3770a.f5528d);
        return m2968a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    private String m2970a(String str, String str2, PackageInfo packageInfo, C3786n.c cVar) {
        String str3;
        Activity activity;
        boolean zContains = false;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        C3777e.m2959d(C3721a.f5176A, "pay bind or scheme");
        C3770a c3770a = this.f5593f;
        if (c3770a != null && !TextUtils.isEmpty(c3770a.f5531g)) {
            zContains = this.f5593f.f5531g.toLowerCase().contains("auth");
        }
        if (!zContains && C3786n.m3039d(this.f5593f, str2)) {
            if (cVar != null) {
                try {
                    if (C3731a.m2683z().m2710x()) {
                        m2971a(cVar);
                    }
                } catch (Throwable unused) {
                }
            }
            C3718a.m2600a(this.f5593f, C3719b.f5131l, "BindSkipByL");
            str3 = "failed";
        } else {
            if (cVar != null) {
                try {
                    if (!C3731a.m2683z().m2700n()) {
                        m2971a(cVar);
                    }
                } catch (Throwable unused2) {
                }
            }
            Pair<String, Boolean> pairM2964a = m2964a(str, str2, this.f5593f);
            str3 = (String) pairM2964a.first;
            try {
                if ("failed".equals(str3) && ((Boolean) pairM2964a.second).booleanValue() && C3731a.m2683z().m2698l()) {
                    C3718a.m2600a(this.f5593f, C3719b.f5131l, "BindRetry");
                    str3 = (String) m2964a(str, str2, this.f5593f).first;
                }
            } catch (Throwable th) {
                C3718a.m2602a(this.f5593f, C3719b.f5131l, "BindRetryEx", th);
            }
        }
        C3777e.m2959d(C3721a.f5176A, "pay bind result: " + str3);
        Activity activity2 = this.f5588a;
        C3770a c3770a2 = this.f5593f;
        C3718a.m2599a(activity2, c3770a2, str, c3770a2.f5528d);
        if ("failed".equals(str3)) {
            if (!C3786n.f5621b.equals(str2)) {
                C3718a.m2601a(this.f5593f, C3719b.f5131l, "BSPNotStartByAlipay", str2 + "|" + i);
                return str3;
            }
            if (i >= 460 && !zContains && (activity = this.f5588a) != null && m2972a(str2, activity, this.f5593f)) {
                return m2969a(str, str2, packageInfo);
            }
        }
        return str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private Pair<String, Boolean> m2964a(String str, String str2, C3770a c3770a) {
        int i;
        e eVar;
        IRemoteServiceCallback dVar;
        Activity activity;
        int version;
        String strM2575a;
        Activity activity2;
        Activity activity3;
        String strPay;
        Activity activity4;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(C3786n.m3035c(str2));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(jElapsedRealtime);
        sb.append("|");
        sb.append(str != null ? str.length() : 0);
        C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5110R, sb.toString());
        C3718a.m2599a(this.f5588a, c3770a, str, c3770a.f5528d);
        try {
            try {
                if (!C3731a.m2683z().m2692f()) {
                    ComponentName componentNameStartService = this.f5588a.getApplication().startService(intent);
                    C3718a.m2601a(c3770a, C3719b.f5131l, "stSrv", componentNameStartService != null ? componentNameStartService.getPackageName() : "null");
                } else {
                    C3718a.m2601a(c3770a, C3719b.f5131l, "stSrv", "skipped");
                }
            } catch (Throwable th) {
                C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5103K, th);
            }
            if (C3731a.m2683z().m2688b()) {
                C3718a.m2601a(c3770a, C3719b.f5131l, "bindFlg", "imp");
                i = 65;
            } else {
                i = 1;
            }
            a aVar = null;
            e eVar2 = new e(this, aVar);
            if (this.f5588a.getApplicationContext().bindService(intent, eVar2, i)) {
                synchronized (this.f5590c) {
                    if (this.f5589b == null) {
                        try {
                            this.f5590c.wait(C3731a.m2683z().m2695i());
                        } catch (InterruptedException e2) {
                            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5104L, e2);
                        }
                    }
                }
                IAlixPay iAlixPay = this.f5589b;
                try {
                    if (iAlixPay == null) {
                        C3718a.m2606b(c3770a, C3719b.f5131l, C3719b.f5097E, "");
                        C3786n.m3016a("alipaySdk", C3722b.f5219o, this.f5588a, this.f5593f);
                        Pair<String, Boolean> pair = new Pair<>("failed", Boolean.TRUE);
                        try {
                            this.f5588a.getApplicationContext().unbindService(eVar2);
                        } catch (Throwable th2) {
                            C3777e.m2955a(th2);
                        }
                        C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5112T, "" + SystemClock.elapsedRealtime());
                        C3718a.m2599a(this.f5588a, c3770a, str, c3770a.f5528d);
                        this.f5589b = null;
                        if (this.f5591d && (activity4 = this.f5588a) != null) {
                            activity4.setRequestedOrientation(0);
                            this.f5591d = false;
                        }
                        return pair;
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5111S, "" + jElapsedRealtime2);
                    f fVar = this.f5592e;
                    if (fVar != null) {
                        fVar.mo2360b();
                    }
                    if (this.f5588a.getRequestedOrientation() == 0) {
                        this.f5588a.setRequestedOrientation(1);
                        this.f5591d = true;
                    }
                    try {
                        version = iAlixPay.getVersion();
                    } catch (Throwable th3) {
                        C3777e.m2955a(th3);
                        version = 0;
                    }
                    dVar = new d(this, aVar);
                    try {
                        if (version >= 3) {
                            iAlixPay.registerCallback03(dVar, str, null);
                        } else {
                            iAlixPay.registerCallback(dVar);
                        }
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append("");
                            sb2.append(jElapsedRealtime3);
                            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5113U, sb2.toString());
                            if (version >= 3) {
                                iAlixPay.r03(C3719b.f5131l, "bind_pay", null);
                            }
                            try {
                                if (version >= 2) {
                                    Map mapM2877a = C3770a.m2877a(c3770a);
                                    mapM2877a.put("ts_bind", String.valueOf(jElapsedRealtime));
                                    mapM2877a.put("ts_bend", String.valueOf(jElapsedRealtime2));
                                    mapM2877a.put("ts_pay", String.valueOf(jElapsedRealtime3));
                                    strPay = iAlixPay.pay02(str, mapM2877a);
                                } else {
                                    strPay = iAlixPay.Pay(str);
                                }
                                strM2575a = strPay;
                                eVar = eVar2;
                            } catch (Throwable th4) {
                                C3770a c3770a2 = this.f5593f;
                                if (c3770a2 != null && !c3770a2.m2897f()) {
                                    C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5100H, th4);
                                    C3786n.m3016a("alipaySdk", C3722b.f5220p, this.f5588a, this.f5593f);
                                    if (C3731a.m2683z().m2704r()) {
                                        Pair<String, Boolean> pair2 = new Pair<>("failed", Boolean.FALSE);
                                        try {
                                            iAlixPay.unregisterCallback(dVar);
                                        } catch (Throwable th5) {
                                            C3777e.m2955a(th5);
                                        }
                                        try {
                                            this.f5588a.getApplicationContext().unbindService(eVar2);
                                        } catch (Throwable th6) {
                                            C3777e.m2955a(th6);
                                        }
                                        C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5112T, "" + SystemClock.elapsedRealtime());
                                        C3718a.m2599a(this.f5588a, c3770a, str, c3770a.f5528d);
                                        this.f5589b = null;
                                        if (this.f5591d && (activity2 = this.f5588a) != null) {
                                            activity2.setRequestedOrientation(0);
                                            this.f5591d = false;
                                        }
                                        return pair2;
                                    }
                                }
                                eVar = eVar2;
                                try {
                                    strM2575a = C3713b.m2575a();
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            }
                            try {
                                iAlixPay.unregisterCallback(dVar);
                            } catch (Throwable th8) {
                                C3777e.m2955a(th8);
                            }
                            try {
                                this.f5588a.getApplicationContext().unbindService(eVar);
                            } catch (Throwable th9) {
                                C3777e.m2955a(th9);
                            }
                            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5112T, "" + SystemClock.elapsedRealtime());
                            C3718a.m2599a(this.f5588a, c3770a, str, c3770a.f5528d);
                            this.f5589b = null;
                            if (this.f5591d && (activity3 = this.f5588a) != null) {
                                activity3.setRequestedOrientation(0);
                                this.f5591d = false;
                            }
                            return new Pair<>(strM2575a, Boolean.FALSE);
                        } catch (Throwable th10) {
                            th = th10;
                            eVar = eVar2;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        eVar = eVar2;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    eVar = eVar2;
                    dVar = null;
                }
                try {
                    C3718a.m2603a(c3770a, C3719b.f5131l, C3719b.f5097E, th, "in_bind");
                    Pair<String, Boolean> pair3 = new Pair<>("failed", Boolean.TRUE);
                    if (dVar != null) {
                        try {
                            iAlixPay.unregisterCallback(dVar);
                        } catch (Throwable th13) {
                            C3777e.m2955a(th13);
                        }
                    }
                    try {
                        this.f5588a.getApplicationContext().unbindService(eVar);
                    } catch (Throwable th14) {
                        C3777e.m2955a(th14);
                    }
                    C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5112T, "" + SystemClock.elapsedRealtime());
                    C3718a.m2599a(this.f5588a, c3770a, str, c3770a.f5528d);
                    this.f5589b = null;
                    if (this.f5591d && (activity = this.f5588a) != null) {
                        activity.setRequestedOrientation(0);
                        this.f5591d = false;
                    }
                    return pair3;
                } finally {
                }
            } else {
                throw new Throwable("bindService fail");
            }
        } catch (Throwable th15) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5102J, th15);
            C3786n.m3016a("alipaySdk", C3722b.f5218n, this.f5588a, this.f5593f);
            return new Pair<>("failed", Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m2968a(String str, String str2) {
        JSONObject jSONObject;
        Object obj = new Object();
        String strM3005a = C3786n.m3005a(32);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3718a.m2601a(this.f5593f, C3719b.f5131l, "BSAStart", strM3005a + "|" + jElapsedRealtime);
        C3770a.a.m2901a(this.f5593f, strM3005a);
        a aVar = new a(obj);
        APayEntranceActivity.f4842h.put(strM3005a, aVar);
        try {
            HashMap<String, String> mapM2877a = C3770a.m2877a(this.f5593f);
            mapM2877a.put("ts_intent", String.valueOf(jElapsedRealtime));
            jSONObject = new JSONObject((Map<?, ?>) mapM2877a);
        } catch (Throwable th) {
            try {
                C3718a.m2602a(this.f5593f, C3719b.f5131l, "BSALocEx", th);
                jSONObject = null;
            } catch (InterruptedException e2) {
                C3718a.m2602a(this.f5593f, C3719b.f5131l, "BSAWaiting", e2);
                EnumC3714c enumC3714c = EnumC3714c.PAY_WAITTING;
                return C3713b.m2576a(enumC3714c.m2587b(), enumC3714c.m2584a(), "");
            } catch (Throwable th2) {
                C3718a.m2602a(this.f5593f, C3719b.f5131l, "BSAEx", th2);
                C3786n.m3016a("alipaySdk", C3722b.f5221q, this.f5588a, this.f5593f);
                return f5587j;
            }
        }
        Intent intent = new Intent(this.f5588a, (Class<?>) APayEntranceActivity.class);
        intent.putExtra(APayEntranceActivity.f4838d, str);
        intent.putExtra(APayEntranceActivity.f4839e, str2);
        intent.putExtra(APayEntranceActivity.f4840f, strM3005a);
        if (jSONObject != null) {
            intent.putExtra(APayEntranceActivity.f4841g, jSONObject.toString());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new b(aVar), C3731a.m2683z().m2695i());
        Activity activity = this.f5588a;
        C3770a c3770a = this.f5593f;
        C3718a.m2599a(activity, c3770a, str, c3770a.f5528d);
        if (C3731a.m2683z().m2709w()) {
            new Handler(Looper.getMainLooper()).post(new c(intent, obj));
        } else {
            try {
                Activity activity2 = this.f5588a;
                if (activity2 != null) {
                    activity2.startActivity(intent);
                } else {
                    C3718a.m2606b(this.f5593f, C3719b.f5131l, C3719b.f5119a0, "");
                    Context contextM2887a = this.f5593f.m2887a();
                    if (contextM2887a != null) {
                        contextM2887a.startActivity(intent);
                    }
                }
            } catch (Throwable th3) {
                C3718a.m2602a(this.f5593f, C3719b.f5131l, C3719b.f5120b0, th3);
                throw th3;
            }
        }
        synchronized (obj) {
            obj.wait();
        }
        String str3 = this.f5595h;
        String str4 = "unknown";
        try {
            String str5 = C3784l.m2991a(this.f5593f, str3).get(C3784l.f5616a);
            str4 = str5 == null ? "null" : str5;
        } catch (Throwable th4) {
            C3718a.m2602a(this.f5593f, C3719b.f5131l, "BSAStatEx", th4);
        }
        C3718a.m2600a(this.f5593f, C3719b.f5131l, "BSADone-" + str4);
        if (!TextUtils.isEmpty(str3)) {
            return str3;
        }
        C3718a.m2600a(this.f5593f, C3719b.f5131l, "BSAEmpty");
        return f5587j;
    }

    /* JADX INFO: renamed from: a */
    public void m2977a() {
        this.f5588a = null;
        this.f5592e = null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2972a(String str, Context context, C3770a c3770a) {
        try {
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C3718a.m2600a(c3770a, C3719b.f5131l, "BSADetectFail");
            return false;
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "BSADetectFail", th);
            return false;
        }
    }
}
