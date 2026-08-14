package com.meizu.cloud.pushsdk.handler.p1204a.p1209e;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.p1182b.p1185c.ExecutorC16572a;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.e.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16681c extends AbstractC16657a<RegisterStatus> {
    public C16681c(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 512;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo72961c(RegisterStatus registerStatus) {
        ExecutorC16572a.m72426a().execute(new Runnable() { // from class: com.meizu.cloud.pushsdk.handler.a.e.c.1
            @Override // java.lang.Runnable
            public void run() {
                C16681c.this.m73101e();
            }
        });
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(RegisterStatus registerStatus, InterfaceC16700c interfaceC16700c) {
        if (m72958c() == null || registerStatus == null) {
            return;
        }
        m72958c().mo72312a(m72963d(), registerStatus);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start RegisterStatusHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_REGISTER_STATUS.equals(m72975k(intent));
    }

    /* JADX INFO: renamed from: e */
    public final void m73101e() {
        String mzPushServicePackageName = MzSystemUtils.getMzPushServicePackageName(m72963d());
        if (C16735b.m73357l(m72963d(), mzPushServicePackageName)) {
            C16735b.m73340c(m72963d(), mzPushServicePackageName, false);
            if (TextUtils.isEmpty(C16735b.m73355k(m72963d(), mzPushServicePackageName))) {
                String strM72952b = m72952b();
                if (TextUtils.isEmpty(strM72952b)) {
                    return;
                }
                C16735b.m73356k(m72963d(), mzPushServicePackageName, strM72952b);
            }
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo72959c(Intent intent) {
        RegisterStatus registerStatus = (RegisterStatus) intent.getSerializableExtra(PushConstants.EXTRA_APP_PUSH_REGISTER_STATUS);
        if (!TextUtils.isEmpty(registerStatus.getPushId())) {
            C16735b.m73348g(m72963d(), registerStatus.getPushId(), m72963d().getPackageName());
            C16735b.m73324a(m72963d(), (int) ((System.currentTimeMillis() / 1000) + ((long) registerStatus.getExpireTime())), m72963d().getPackageName());
        }
        return registerStatus;
    }
}
