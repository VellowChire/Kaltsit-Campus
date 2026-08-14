package com.xiaomi.push.service;

import com.xiaomi.push.C24355hj;
import com.xiaomi.push.InterfaceC24350he;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.j */
/* JADX INFO: loaded from: classes8.dex */
public class C24508j implements InterfaceC24350he {

    /* JADX INFO: renamed from: a */
    public final XMPushService f78113a;

    public C24508j(XMPushService xMPushService) {
        this.f78113a = xMPushService;
    }

    /* JADX INFO: renamed from: a */
    public final String m86276a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f78113a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.InterfaceC24350he
    /* JADX INFO: renamed from: a */
    public void mo85137a(List<C24355hj> list, String str, String str2) {
        this.f78113a.m85909a(new C24509k(this, 4, str, list, str2));
    }
}
