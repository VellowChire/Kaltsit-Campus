package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p039a.C3568a;
import com.alipay.apmobilesecuritysdk.p044f.C3588b;
import com.alipay.sdk.p048m.p092z.C3799a;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TMNTokenClient {

    /* JADX INFO: renamed from: a */
    public static TMNTokenClient f4822a;

    /* JADX INFO: renamed from: b */
    public Context f4823b;

    public interface InitResultListener {
        void onResult(String str, int i);
    }

    public TMNTokenClient(Context context) {
        this.f4823b = null;
        if (context == null) {
            throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
        }
        this.f4823b = context;
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f4822a == null) {
            synchronized (TMNTokenClient.class) {
                try {
                    if (f4822a == null) {
                        f4822a = new TMNTokenClient(context);
                    }
                } finally {
                }
            }
        }
        return f4822a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C3799a.m3146a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C3799a.m3146a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap map = new HashMap();
        map.put("utdid", UtdidWrapper.getUtdid(this.f4823b));
        map.put("tid", "");
        map.put("userId", "");
        map.put("appName", str);
        map.put("appKeyClient", str2);
        map.put("appchannel", "openapi");
        map.put(ChannelProtocol.SessionId, str3);
        map.put("rpcVersion", "8");
        C3588b.m2318a().m2321a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int iM2228a = new C3568a(TMNTokenClient.this.f4823b).m2228a(map);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 == null) {
                    return;
                }
                if (iM2228a != 0) {
                    initResultListener2.onResult("", iM2228a);
                } else {
                    initResultListener.onResult(C3568a.m2223a(TMNTokenClient.this.f4823b, str), 0);
                }
            }
        });
    }
}
