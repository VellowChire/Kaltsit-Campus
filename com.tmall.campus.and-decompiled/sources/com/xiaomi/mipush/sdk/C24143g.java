package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.service.C24457ar;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.g */
/* JADX INFO: loaded from: classes8.dex */
public class C24143g extends C24457ar.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24142f f76008a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24143g(C24142f c24142f, int i, String str) {
        super(i, str);
        this.f76008a = c24142f;
    }

    @Override // com.xiaomi.push.service.C24457ar.a
    public void onCallback() {
        boolean zM86107a = C24457ar.m86099a(this.f76008a.f76004a).m86107a(EnumC24356hk.AggregatePushSwitch.m85185a(), true);
        if (this.f76008a.f76007a != zM86107a) {
            this.f76008a.f76007a = zM86107a;
            C24145i.m83972b(this.f76008a.f76004a);
        }
    }
}
