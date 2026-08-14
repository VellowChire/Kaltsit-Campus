package com.hihonor.push.sdk;

import android.util.Log;
import org.json.JSONException;

/* JADX INFO: renamed from: com.hihonor.push.sdk.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12373a implements InterfaceC12403k0<HonorPushDataMsg> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HonorMessageService f52645a;

    public C12373a(HonorMessageService honorMessageService) {
        this.f52645a = honorMessageService;
    }

    @Override // com.hihonor.push.sdk.InterfaceC12403k0
    /* JADX INFO: renamed from: a */
    public void mo56018a(C12375a1 c12375a1) {
        if (!c12375a1.m56025e()) {
            boolean z = c12375a1.m56022b() instanceof JSONException;
            return;
        }
        HonorPushDataMsg honorPushDataMsg = (HonorPushDataMsg) c12375a1.m56023c();
        if (honorPushDataMsg == null) {
            Log.i("HonorMessageService", "parse remote data failed.");
            return;
        }
        Log.i("HonorMessageService", "onMessageReceived. msgId is " + honorPushDataMsg.getMsgId());
        this.f52645a.onMessageReceived(honorPushDataMsg);
    }
}
