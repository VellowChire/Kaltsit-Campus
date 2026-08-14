package com.meizu.cloud.pushsdk.handler.p1204a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16666d;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.util.C16737d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16678e extends AbstractC16657a<MessageV3> {
    public C16678e(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 8;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(MessageV3 messageV3, InterfaceC16700c interfaceC16700c) {
        if (m72958c() == null || messageV3 == null || TextUtils.isEmpty(messageV3.getThroughMessage())) {
            return;
        }
        m72958c().mo72321b(m72963d(), messageV3.getThroughMessage());
        m72958c().mo72317a(m72963d(), messageV3.getThroughMessage(), C16666d.m73021a().m73031a(messageV3.getTaskId()).m73033b(messageV3.getSeqId()).m73034c(messageV3.getPushTimestamp()).m73035d(messageV3.getDeviceId()).m73032a().m73022b());
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start ThroughMessageHandler match");
        if (!m72947a(1, m72970g(intent))) {
            return false;
        }
        if (PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction())) {
            if ("message".equals(m72975k(intent))) {
                return true;
            }
            if (TextUtils.isEmpty(m72975k(intent))) {
                String stringExtra = intent.getStringExtra("message");
                if (!TextUtils.isEmpty(stringExtra) && !m72950a(stringExtra)) {
                    return true;
                }
            }
        }
        return PushConstants.C2DM_INTENT.equals(intent.getAction());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo72955b(MessageV3 messageV3) {
        if (messageV3 == null || TextUtils.isEmpty(messageV3.getDeviceId()) || TextUtils.isEmpty(messageV3.getTaskId())) {
            return;
        }
        String strM72953b = m72953b(messageV3.getThroughMessage());
        if (TextUtils.isEmpty(strM72953b)) {
            C16737d.m73381c(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        } else {
            C16737d.m73381c(m72963d(), strM72953b, messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo72959c(Intent intent) {
        MessageV3 messageV3 = new MessageV3();
        if (PushConstants.C2DM_INTENT.equals(intent.getAction())) {
            m72958c().mo72309a(m72963d(), intent);
            return null;
        }
        messageV3.setThroughMessage(intent.getStringExtra("message"));
        messageV3.setTaskId(m72966e(intent));
        messageV3.setDeviceId(m72964d(intent));
        messageV3.setSeqId(m72968f(intent));
        messageV3.setPushTimestamp(m72972h(intent));
        messageV3.setUploadDataPackageName(m72970g(intent));
        return messageV3;
    }
}
