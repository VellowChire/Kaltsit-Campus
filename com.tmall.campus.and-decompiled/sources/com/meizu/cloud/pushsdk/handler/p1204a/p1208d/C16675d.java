package com.meizu.cloud.pushsdk.handler.p1204a.p1208d;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.util.C16737d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.d.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16675d extends AbstractC16657a<MessageV3> {

    /* JADX INFO: renamed from: a */
    public Context f62078a;

    public C16675d(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
        this.f62078a = context;
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 128;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(MessageV3 messageV3, InterfaceC16700c interfaceC16700c) {
        if (messageV3 == null) {
            return;
        }
        if (m72958c() == null) {
            m72958c().mo72322c(m72963d(), MzPushMessage.fromMessageV3(messageV3));
        }
        m72960c(messageV3);
        m72944a(this.f62078a, messageV3);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start NotificationDeleteMessageHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_DELETE.equals(m72975k(intent));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo72955b(MessageV3 messageV3) {
        C16737d.m73371a(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo72959c(Intent intent) {
        return (MessageV3) intent.getParcelableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
    }
}
