package com.meizu.cloud.pushsdk.handler.p1204a.p1209e;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.util.C16735b;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.e.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16679a extends AbstractC16657a<PushSwitchStatus> {
    public C16679a(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 256;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(PushSwitchStatus pushSwitchStatus, InterfaceC16700c interfaceC16700c) {
        if (m72958c() == null || pushSwitchStatus == null) {
            return;
        }
        m72958c().mo72311a(m72963d(), pushSwitchStatus);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start PushSwitchStatusHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PUSH_STATUS.equals(m72975k(intent));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo72959c(Intent intent) {
        PushSwitchStatus pushSwitchStatus = (PushSwitchStatus) intent.getSerializableExtra(PushConstants.EXTRA_APP_PUSH_SWITCH_STATUS);
        if (BasicPushStatus.SUCCESS_CODE.equals(pushSwitchStatus.getCode())) {
            String strM72970g = m72970g(intent);
            DebugLogger.m72305e("AbstractMessageHandler", "PushSwitchStatusHandler update local " + strM72970g + " switch status " + pushSwitchStatus);
            C16735b.m73331a(m72963d(), strM72970g, pushSwitchStatus.isSwitchNotificationMessage());
            C16735b.m73336b(m72963d(), strM72970g, pushSwitchStatus.isSwitchThroughMessage());
        }
        return pushSwitchStatus;
    }
}
