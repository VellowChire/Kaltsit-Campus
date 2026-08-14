package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.C24166ac;
import com.xiaomi.push.C24304fm;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.service.ch */
/* JADX INFO: loaded from: classes8.dex */
public class C24501ch extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78085a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f78086a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] f78087a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78088b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24501ch(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.f78085a = xMPushService;
        this.f78088b = i2;
        this.f78087a = bArr;
        this.f78086a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        C24511m.m86287a((Context) this.f78085a);
        C24462aw.m86124a().m86136a("5");
        C24166ac.m84016a(this.f78088b);
        this.f78085a.f77828a.m84926c(C24304fm.m84916a());
        this.f78085a.m85918a(this.f78087a, this.f78086a);
    }
}
