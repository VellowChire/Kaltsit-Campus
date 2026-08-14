package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p039a.C3568a;
import com.alipay.apmobilesecuritysdk.p040b.C3569a;
import com.alipay.apmobilesecuritysdk.p043e.C3578a;
import com.alipay.apmobilesecuritysdk.p043e.C3581d;
import com.alipay.apmobilesecuritysdk.p043e.C3584g;
import com.alipay.apmobilesecuritysdk.p043e.C3585h;
import com.alipay.apmobilesecuritysdk.p043e.C3586i;
import com.alipay.apmobilesecuritysdk.p044f.C3588b;
import com.alipay.sdk.p048m.p050a0.InterfaceC3647f;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class APSecuritySdk implements InterfaceC3647f {

    /* JADX INFO: renamed from: a */
    public static APSecuritySdk f4814a;
    public static APSecBgCheckerInterface bgChecker;

    /* JADX INFO: renamed from: c */
    public static IDeviceInfo f4815c;

    /* JADX INFO: renamed from: d */
    public static Object f4816d = new Object();

    /* JADX INFO: renamed from: b */
    public Context f4817b;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    public APSecuritySdk(Context context) {
        this.f4817b = context;
    }

    public static IDeviceInfo getDeviceInfo() {
        return f4815c;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f4814a == null) {
            synchronized (f4816d) {
                try {
                    if (f4814a == null) {
                        f4814a = new APSecuritySdk(context);
                    }
                } finally {
                }
            }
        }
        return f4814a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public static void registerBgChecker(APSecBgCheckerInterface aPSecBgCheckerInterface) {
        bgChecker = aPSecBgCheckerInterface;
    }

    public static void registerDeviceInfo(IDeviceInfo iDeviceInfo) {
        f4815c = iDeviceInfo;
    }

    @Override // com.alipay.sdk.p048m.p050a0.InterfaceC3647f
    public String getAndroidId() {
        IDeviceInfo iDeviceInfo = f4815c;
        if (iDeviceInfo != null) {
            return iDeviceInfo.getAndroidId();
        }
        return null;
    }

    public String getApdidToken() {
        String strM2223a = C3568a.m2223a(this.f4817b, "");
        if (C3799a.m3146a(strM2223a)) {
            initToken(0, new HashMap(), null);
        }
        return strM2223a;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAYSDK";
    }

    public String getSdkVersion() {
        return "3.4.0.202311031119";
    }

    @Override // com.alipay.sdk.p048m.p050a0.InterfaceC3647f
    public String getSubscriberId() {
        IDeviceInfo iDeviceInfo = f4815c;
        if (iDeviceInfo != null) {
            return iDeviceInfo.getSubscriberId();
        }
        return null;
    }

    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = C3568a.m2223a(this.f4817b, "");
            tokenResult.clientKey = C3585h.m2292f(this.f4817b);
            tokenResult.apdid = C3568a.m2222a(this.f4817b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f4817b);
            if (C3799a.m3146a(tokenResult.apdid) || C3799a.m3146a(tokenResult.apdidToken) || C3799a.m3146a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C3569a.m2229a().m2231a(i);
        String strM2284b = C3585h.m2284b(this.f4817b);
        String strM2233c = C3569a.m2229a().m2233c();
        if (C3799a.m3149b(strM2284b) && !C3799a.m3147a(strM2284b, strM2233c)) {
            C3578a.m2252a(this.f4817b);
            C3581d.m2259a(this.f4817b);
            C3584g.m2277a(this.f4817b);
            C3586i.m2313h();
        }
        if (!C3799a.m3147a(strM2284b, strM2233c)) {
            C3585h.m2286c(this.f4817b, strM2233c);
        }
        String strM3145a = C3799a.m3145a(map, "utdid", "");
        String strM3145a2 = C3799a.m3145a(map, "tid", "");
        String strM3145a3 = C3799a.m3145a(map, "userId", "");
        if (C3799a.m3146a(strM3145a)) {
            strM3145a = UtdidWrapper.getUtdid(this.f4817b);
        }
        final HashMap map2 = new HashMap();
        map2.put("utdid", strM3145a);
        map2.put("tid", strM3145a2);
        map2.put("userId", strM3145a3);
        map2.put("appName", "");
        map2.put("appKeyClient", "");
        map2.put("appchannel", "");
        map2.put("rpcVersion", "8");
        C3588b.m2318a().m2321a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C3568a(APSecuritySdk.this.f4817b).m2228a(map2);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }

    @Override // com.alipay.sdk.p048m.p050a0.InterfaceC3647f
    public boolean isBackgroundRunning() {
        APSecBgCheckerInterface aPSecBgCheckerInterface = bgChecker;
        if (aPSecBgCheckerInterface != null) {
            return aPSecBgCheckerInterface.isBackgroundRunning();
        }
        return false;
    }
}
