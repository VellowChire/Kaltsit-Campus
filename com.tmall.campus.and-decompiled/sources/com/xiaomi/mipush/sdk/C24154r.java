package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.InterfaceC24251dj;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.r */
/* JADX INFO: loaded from: classes8.dex */
public class C24154r implements InterfaceC24251dj {

    /* JADX INFO: renamed from: a */
    public Context f76023a;

    public C24154r(Context context) {
        this.f76023a = context;
    }

    @Override // com.xiaomi.push.InterfaceC24251dj
    /* JADX INFO: renamed from: a */
    public String mo83991a() {
        return C24138b.m83918a(this.f76023a).m83936d();
    }

    @Override // com.xiaomi.push.InterfaceC24251dj
    /* JADX INFO: renamed from: a */
    public void mo83992a(C24377ie c24377ie, EnumC24351hf enumC24351hf, C24364hs c24364hs) {
        C24129an.m83860a(this.f76023a).m83878a(c24377ie, enumC24351hf, c24364hs);
    }
}
