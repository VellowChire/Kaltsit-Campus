package com.meizu.cloud.pushsdk.handler.p1204a.p1208d;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16563b;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1205a.C16658a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16664b;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16670h;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.util.C16737d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.d.f */
/* JADX INFO: loaded from: classes5.dex */
public class C16677f extends AbstractC16657a<C16670h> {
    public C16677f(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 262144;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo72955b(C16670h c16670h) {
        C16737d.m73379b(m72963d(), c16670h.m73076c(), c16670h.m73074a().m73010b().m73063d(), c16670h.m73074a().m73010b().m73056a(), c16670h.m73074a().m73010b().m73065e(), c16670h.m73074a().m73010b().m73059b());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(C16670h c16670h, InterfaceC16700c interfaceC16700c) {
        NotificationManager notificationManager = (NotificationManager) m72963d().getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null) {
            DebugLogger.m72305e("AbstractMessageHandler", "start cancel notification id " + c16670h.m73075b());
            notificationManager.cancel(c16670h.m73075b());
            C16658a c16658aM72381c = C16563b.m72373a(m72963d()).m72381c();
            if (c16658aM72381c != null) {
                c16658aM72381c.m72977a(c16670h.m73075b());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo72985a(Intent intent) {
        int iM73000a;
        DebugLogger.m72307i("AbstractMessageHandler", "start WithDrawMessageHandler match");
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        if (!TextUtils.isEmpty(stringExtra)) {
            C16664b c16664bM73006a = C16664b.m73006a(stringExtra);
            iM73000a = c16664bM73006a.m73007a() != null ? c16664bM73006a.m73007a().m73000a() : 0;
        }
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "4".equals(String.valueOf(iM73000a));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C16670h mo72959c(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        String stringExtra2 = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
        return new C16670h(intent.getStringExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE), m72970g(intent), stringExtra, intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), stringExtra2);
    }
}
