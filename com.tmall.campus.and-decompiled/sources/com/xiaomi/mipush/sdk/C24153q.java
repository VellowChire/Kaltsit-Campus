package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C24267ea;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.service.C24457ar;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.q */
/* JADX INFO: loaded from: classes8.dex */
public final class C24153q extends C24457ar.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76022a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24153q(int i, String str, Context context) {
        super(i, str);
        this.f76022a = context;
    }

    @Override // com.xiaomi.push.service.C24457ar.a
    public void onCallback() {
        C24267ea.m84676a(this.f76022a).m84682a(C24457ar.m86099a(this.f76022a).m86100a(EnumC24356hk.AwakeInfoUploadWaySwitch.m85185a(), 0));
    }
}
