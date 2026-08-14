package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C24188ay;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.service.C24480bn;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.service.ab */
/* JADX INFO: loaded from: classes8.dex */
public final class C24443ab extends C24480bn.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f77881a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24510l f77882a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24443ab(String str, long j, XMPushService xMPushService, C24510l c24510l) {
        super(str, j);
        this.f77881a = xMPushService;
        this.f77882a = c24510l;
    }

    @Override // com.xiaomi.push.service.C24480bn.a
    /* JADX INFO: renamed from: a */
    public void mo85958a(C24480bn c24480bn) {
        C24188ay c24188ayM84091a = C24188ay.m84091a(this.f77881a);
        String strM86200a = c24480bn.m86200a("MSAID", "msaid");
        String str = c24188ayM84091a.mo84065a() + c24188ayM84091a.mo84069b() + c24188ayM84091a.mo84071c() + c24188ayM84091a.mo84072d();
        if (TextUtils.isEmpty(str) || TextUtils.equals(strM86200a, str)) {
            return;
        }
        c24480bn.m86202a("MSAID", "msaid", str);
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85522b(this.f77882a.f78122d);
        c24377ie.m85526c(EnumC24361hp.ClientInfoUpdate.f77187a);
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.m85511a(new HashMap());
        c24188ayM84091a.m84093a(c24377ie.m85515a());
        byte[] bArrM85766a = C24388ip.m85766a(C24525z.m86339a(this.f77881a.getPackageName(), this.f77882a.f78122d, c24377ie, EnumC24351hf.Notification));
        XMPushService xMPushService = this.f77881a;
        xMPushService.m85916a(xMPushService.getPackageName(), bArrM85766a, true);
    }
}
