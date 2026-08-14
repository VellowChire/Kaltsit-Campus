package com.meizu.cloud.pushsdk.handler.p1204a.p1208d;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16665c;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.notification.p1213c.C16702b;
import com.meizu.cloud.pushsdk.util.C16737d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.d.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16676e extends AbstractC16657a<C16665c> {
    public C16676e(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 32768;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo72955b(C16665c c16665c) {
        String str;
        int iM73018c = c16665c.m73018c();
        if (iM73018c == -2) {
            DebugLogger.m72305e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_ACCESS_DENY");
            C16737d.m73384d(m72963d(), c16665c.m73013a().getUploadDataPackageName(), c16665c.m73013a().getDeviceId(), c16665c.m73013a().getTaskId(), c16665c.m73013a().getSeqId(), c16665c.m73013a().getPushTimestamp(), c16665c.m73013a().getDelayedReportMillis());
        } else {
            if (iM73018c == -1) {
                DebugLogger.m72305e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_INBOX");
                C16737d.m73382c(m72963d(), c16665c.m73013a().getUploadDataPackageName(), c16665c.m73013a().getDeviceId(), c16665c.m73013a().getTaskId(), c16665c.m73013a().getSeqId(), c16665c.m73013a().getPushTimestamp(), c16665c.m73013a().getDelayedReportMillis());
                return;
            }
            if (iM73018c == 0) {
                str = "notification STATE_NOTIFICATION_SHOW_NORMAL";
            } else if (iM73018c != 1) {
                return;
            } else {
                str = "notification STATE_NOTIFICATION_SHOW_FLOAT";
            }
            DebugLogger.m72305e("AbstractMessageHandler", str);
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(C16665c c16665c, InterfaceC16700c interfaceC16700c) {
        DebugLogger.m72305e("AbstractMessageHandler", "store notification id " + c16665c.m73016b());
        C16702b.m73151b(m72963d(), c16665c.m73013a().getUploadDataPackageName(), c16665c.m73016b());
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start NotificationStateMessageHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "notification_state".equals(m72975k(intent));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C16665c mo72959c(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_SHOW_PACKAGE_NAME);
        String stringExtra2 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_TASK_ID);
        String stringExtra3 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_SEQ_ID);
        String stringExtra4 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID);
        String stringExtra5 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP);
        String stringExtra6 = intent.getStringExtra(PushConstants.MZ_PUSH_NOTIFICATION_STATE_MESSAGE);
        boolean booleanExtra = intent.getBooleanExtra(PushConstants.MZ_PUSH_WHITE_LIST, false);
        long longExtra = intent.getLongExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, 0L);
        DebugLogger.m72307i("AbstractMessageHandler", "current taskId " + stringExtra2 + " seqId " + stringExtra3 + " deviceId " + stringExtra4 + " packageName " + stringExtra);
        C16665c c16665c = new C16665c(MessageV3.parse(m72963d().getPackageName(), stringExtra, stringExtra5, stringExtra4, stringExtra2, stringExtra3, stringExtra6, booleanExtra, longExtra));
        String stringExtra7 = intent.getStringExtra("flyme:notification_pkg");
        int intExtra = intent.getIntExtra("flyme:notification_id", 0);
        int intExtra2 = intent.getIntExtra("flyme:notification_state", 0);
        c16665c.m73014a(intExtra);
        c16665c.m73015a(stringExtra7);
        c16665c.m73017b(intExtra2);
        return c16665c;
    }
}
