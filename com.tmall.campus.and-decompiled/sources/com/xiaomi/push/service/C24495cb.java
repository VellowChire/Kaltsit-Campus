package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24304fm;
import com.xiaomi.push.InterfaceC24307fp;
import com.xiaomi.push.du$b;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.service.cb */
/* JADX INFO: loaded from: classes8.dex */
public class C24495cb extends C24304fm {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78078a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24495cb(XMPushService xMPushService, Map map, int i, String str, InterfaceC24307fp interfaceC24307fp) {
        super(map, i, str, interfaceC24307fp);
        this.f78078a = xMPushService;
    }

    @Override // com.xiaomi.push.C24304fm
    /* JADX INFO: renamed from: a */
    public byte[] mo84922a() {
        try {
            du$b du_b = new du$b();
            du_b.m84516a(C24478bl.m86182a().m86186a());
            return du_b.m84675a();
        } catch (Exception e) {
            AbstractC24090b.m83710a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
