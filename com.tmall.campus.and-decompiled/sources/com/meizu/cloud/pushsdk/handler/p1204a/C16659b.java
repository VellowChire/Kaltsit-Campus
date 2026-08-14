package com.meizu.cloud.pushsdk.handler.p1204a;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.cloud.pushsdk.util.C16737d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16659b extends C16662c {
    public C16659b(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a */
    public void mo72946a(MessageV3 messageV3, InterfaceC16700c interfaceC16700c) {
        if (interfaceC16700c != null) {
            interfaceC16700c.mo73128b(messageV3);
            m72958c().mo72320b(m72963d(), MzPushMessage.fromMessageV3(messageV3));
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start MessageV2Handler match");
        return m72947a(0, m72970g(intent)) && PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW.equals(m72975k(intent));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: d */
    public void mo72955b(MessageV3 messageV3) {
        C16737d.m73380b(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: e */
    public void mo72961c(MessageV3 messageV3) {
        C16737d.m73373a(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.C16662c, com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l */
    public MessageV3 mo72959c(Intent intent) {
        MPushMessage mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
        return MessageV3.parse(m72970g(intent), m72964d(intent), mPushMessage.getTaskId(), mPushMessage);
    }
}
