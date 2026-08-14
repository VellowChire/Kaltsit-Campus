package com.hihonor.push.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p119f.C4576a;
import com.hihonor.push.framework.aidl.entity.PushTokenResult;
import com.hihonor.push.sdk.common.data.DownMsgType;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.m */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12406m implements Callable<String> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f52704a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12418s f52705b;

    public CallableC12406m(C12418s c12418s, boolean z) {
        this.f52705b = c12418s;
        this.f52704a = z;
    }

    @Override // java.util.concurrent.Callable
    public String call() throws Exception {
        this.f52705b.f52722b.getClass();
        try {
            C12388e1 c12388e1 = new C12388e1(UpMsgType.REQUEST_PUSH_TOKEN, null);
            c12388e1.f52677e = C12376b.m56026a();
            String pushToken = ((PushTokenResult) C12376b.m56030a(C12432z.f52754c.m56073a(c12388e1))).getPushToken();
            if (this.f52704a) {
                C12418s c12418s = this.f52705b;
                c12418s.getClass();
                if (!TextUtils.isEmpty(pushToken)) {
                    Bundle bundle = new Bundle();
                    bundle.putString(C4576a.a.f11990b, DownMsgType.RECEIVE_TOKEN);
                    bundle.putString("push_token", pushToken);
                    ServiceConnectionC12393g0 serviceConnectionC12393g0 = new ServiceConnectionC12393g0();
                    Context context = c12418s.f52721a;
                    Log.i("MessengerSrvConnection", "start bind service.");
                    try {
                        Intent intent = new Intent();
                        intent.setPackage(context.getPackageName());
                        intent.setAction("com.hihonor.push.action.MESSAGING_EVENT");
                        Context applicationContext = context.getApplicationContext();
                        serviceConnectionC12393g0.f52682c = applicationContext;
                        serviceConnectionC12393g0.f52681b = bundle;
                        if (applicationContext.bindService(intent, serviceConnectionC12393g0, 1)) {
                            Log.i("MessengerSrvConnection", "bind service succeeded.");
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }
            return pushToken;
        } catch (Exception e2) {
            throw C12376b.m56029a(e2);
        }
    }
}
