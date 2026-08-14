package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.XMPushService.C24424a;
import java.util.Collection;

/* JADX INFO: renamed from: com.xiaomi.push.service.o */
/* JADX INFO: loaded from: classes8.dex */
public class C24513o extends XMPushService.AbstractC24432i {

    /* JADX INFO: renamed from: a */
    public XMPushService f78132a;

    /* JADX INFO: renamed from: a */
    public String f78133a;

    /* JADX INFO: renamed from: a */
    public byte[] f78134a;

    /* JADX INFO: renamed from: b */
    public String f78135b;

    /* JADX INFO: renamed from: c */
    public String f78136c;

    public C24513o(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f78132a = xMPushService;
        this.f78133a = str;
        this.f78134a = bArr;
        this.f78135b = str2;
        this.f78136c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public String mo84945a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
    /* JADX INFO: renamed from: a */
    public void mo84946a() {
        C24462aw.b next;
        C24510l c24510lM86283a = C24511m.m86283a((Context) this.f78132a);
        if (c24510lM86283a == null) {
            try {
                c24510lM86283a = C24511m.m86284a(this.f78132a, this.f78133a, this.f78135b, this.f78136c);
            } catch (Exception e) {
                AbstractC24090b.m83718d("fail to register push account. " + e);
            }
        }
        if (c24510lM86283a == null) {
            AbstractC24090b.m83718d("no account for mipush");
            C24514p.m86302a(this.f78132a, 70000002, "no account.");
            return;
        }
        Collection<C24462aw.b> collectionM86129a = C24462aw.m86124a().m86129a("5");
        if (collectionM86129a.isEmpty()) {
            next = c24510lM86283a.m86280a(this.f78132a);
            C24525z.m86345a(this.f78132a, next);
            C24462aw.m86124a().m86135a(next);
        } else {
            next = collectionM86129a.iterator().next();
        }
        if (!this.f78132a.m85935c()) {
            this.f78132a.m85917a(true);
            return;
        }
        try {
            C24462aw.c cVar = next.f77951a;
            if (cVar == C24462aw.c.binded) {
                C24525z.m86347a(this.f78132a, this.f78133a, this.f78134a);
            } else if (cVar == C24462aw.c.unbind) {
                XMPushService xMPushService = this.f78132a;
                xMPushService.getClass();
                xMPushService.m85909a(xMPushService.new C24424a(next));
            }
        } catch (C24314fw e2) {
            AbstractC24090b.m83718d("meet error, disconnect connection. " + e2);
            this.f78132a.m85904a(10, e2);
        }
    }
}
