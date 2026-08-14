package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import java.lang.ref.WeakReference;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.xiaomi.push.service.b */
/* JADX INFO: loaded from: classes8.dex */
public class C24466b extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public C24377ie f77981a;

    /* JADX INFO: renamed from: a */
    public WeakReference<XMPushService> f77982a;

    /* JADX INFO: renamed from: a */
    public boolean f77983a;

    public C24466b(C24377ie c24377ie, WeakReference<XMPushService> weakReference, boolean z) {
        this.f77981a = c24377ie;
        this.f77982a = weakReference;
        this.f77983a = z;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return AgooConstants.REPORT_ENCRYPT_FAIL;
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f77982a;
        if (weakReference == null || this.f77981a == null || (xMPushService = weakReference.get()) == null) {
            return;
        }
        this.f77981a.m85509a(C24460au.m86117a());
        this.f77981a.m85512a(false);
        AbstractC24090b.m83717c("MoleInfo aw_ping : send aw_Ping msg " + this.f77981a.m85514a());
        try {
            String strM85527c = this.f77981a.m85527c();
            xMPushService.m85916a(strM85527c, C24388ip.m85766a(C24525z.m86339a(strM85527c, this.f77981a.m85523b(), this.f77981a, EnumC24351hf.Notification)), this.f77983a);
        } catch (Exception e) {
            AbstractC24090b.m83718d("MoleInfo aw_ping : send help app ping error" + e.toString());
        }
    }
}
