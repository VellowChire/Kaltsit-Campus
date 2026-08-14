package com.kwad.sdk.core.p1116f;

import android.content.Context;
import android.util.Log;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.ResponseDfpCallback;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.f.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15040c {
    public static String doSign(Context context, String str) {
        return C15039b.doSign(context, str);
    }

    public static void handlePolicy(JSONObject jSONObject) {
        C15039b.handlePolicy(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m68474a(Context context, final InterfaceC15038a interfaceC15038a) {
        KWEGIDDFP.instance().getEGidByCallback(context, false, new ResponseDfpCallback() { // from class: com.kwad.sdk.core.f.c.1
            @Override // com.yxcorp.kuaishou.addfp.ResponseDfpCallback
            public final void onSuccess(String str, String str2) {
                InterfaceC15038a interfaceC15038a2 = interfaceC15038a;
                if (interfaceC15038a2 != null) {
                    interfaceC15038a2.mo63381aw(str2);
                }
                Log.d("KsSecSDKWrapper", "initGId onSuccessdeviceInfo：" + str2);
            }

            @Override // com.yxcorp.kuaishou.addfp.ResponseDfpCallback
            public final void onFailed(int i, String str) {
                InterfaceC15038a interfaceC15038a2 = interfaceC15038a;
                if (interfaceC15038a2 != null) {
                    interfaceC15038a2.onFailed(i, str);
                }
                Log.e("KsSecSDKWrapper", "initGId onFailed errorCode:" + i + "errorMessage :" + str);
            }
        });
    }

    public static boolean setEgid(Context context, String str) {
        return KWEGIDDFP.instance().setEgid(context, str);
    }
}
