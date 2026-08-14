package com.hihonor.push.sdk;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushCallback;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.ResponseHeader;
import com.hihonor.push.sdk.C12432z;
import com.hihonor.push.sdk.common.data.ApiException;

/* JADX INFO: renamed from: com.hihonor.push.sdk.h0 */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC12396h0 extends IPushCallback.Stub {

    /* JADX INFO: renamed from: a */
    public final Object f52685a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12399i0 f52686b;

    public BinderC12396h0(Object obj, InterfaceC12399i0 interfaceC12399i0) {
        this.f52685a = obj;
        this.f52686b = interfaceC12399i0;
    }

    @Override // com.hihonor.push.framework.aidl.IPushCallback
    public void onResult(DataBuffer dataBuffer) {
        Log.i("IPCCallback", "onResult parse start.");
        Bundle header = dataBuffer.getHeader();
        Bundle body = dataBuffer.getBody();
        ResponseHeader responseHeader = new ResponseHeader();
        MessageCodec.parseMessageEntity(header, responseHeader);
        Object obj = this.f52685a;
        if (obj instanceof IMessageEntity) {
            MessageCodec.parseMessageEntity(body, (IMessageEntity) obj);
        }
        InterfaceC12399i0 interfaceC12399i0 = this.f52686b;
        ApiException apiException = new ApiException(responseHeader.getStatusCode(), responseHeader.getStatusMessage());
        Object obj2 = this.f52685a;
        C12432z.b bVar = (C12432z.b) interfaceC12399i0;
        bVar.getClass();
        C12432z c12432z = C12432z.f52754c;
        AbstractC12391f1<?> abstractC12391f1 = bVar.f52763a;
        c12432z.getClass();
        Log.i("HonorApiManager", "sendResolveResult start");
        Handler handler = c12432z.f52755a;
        handler.sendMessage(handler.obtainMessage(2, abstractC12391f1));
        bVar.f52763a.m56057b(apiException, obj2);
        Log.i("IPCCallback", "onResult parse end.");
    }
}
