package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.C24480bn;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.service.aa */
/* JADX INFO: loaded from: classes8.dex */
public final class C24442aa extends C24480bn.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f77879a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24510l f77880a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24442aa(String str, long j, XMPushService xMPushService, C24510l c24510l) {
        super(str, j);
        this.f77879a = xMPushService;
        this.f77880a = c24510l;
    }

    @Override // com.xiaomi.push.service.C24480bn.a
    /* JADX INFO: renamed from: a */
    public void mo85958a(C24480bn c24480bn) {
        String strM86200a = c24480bn.m86200a("GAID", "gaid");
        String strM85419a = C24372i.m85419a((Context) this.f77879a);
        if (TextUtils.isEmpty(strM85419a) || TextUtils.equals(strM86200a, strM85419a)) {
            return;
        }
        c24480bn.m86202a("GAID", "gaid", strM85419a);
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(this.f77880a.f78122d);
        c24377ie.m85526c(EnumC24361hp.ClientInfoUpdate.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.m85511a(new HashMap());
        c24377ie.m85515a().put("gaid", strM85419a);
        byte[] bArrM85766a = C24388ip.m85766a(C24525z.m86339a(this.f77879a.getPackageName(), this.f77880a.f78122d, c24377ie, EnumC24351hf.Notification));
        XMPushService xMPushService = this.f77879a;
        xMPushService.m85916a(xMPushService.getPackageName(), bArrM85766a, true);
    }
}
