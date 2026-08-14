package com.meizu.cloud.pushsdk.handler.p1204a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.util.C16735b;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16671d extends AbstractC16657a<String> {
    public C16671d(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 16;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(String str, InterfaceC16700c interfaceC16700c) {
        if (m72958c() != null) {
            m72958c().mo72316a(m72963d(), str);
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start RegisterMessageHandler match");
        return PushConstants.MZ_PUSH_ON_REGISTER_ACTION.equals(intent.getAction()) || (PushConstants.REGISTRATION_CALLBACK_INTENT.equals(intent.getAction()) && !TextUtils.isEmpty(intent.getStringExtra("registration_id")));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo72959c(Intent intent) {
        String stringExtra = intent.getStringExtra("registration_id");
        C16735b.m73348g(m72963d(), stringExtra, m72963d().getPackageName());
        C16735b.m73324a(m72963d(), 0, m72963d().getPackageName());
        return stringExtra;
    }
}
