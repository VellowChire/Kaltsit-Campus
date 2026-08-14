package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.manager.C24093a;
import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.bo */
/* JADX INFO: loaded from: classes8.dex */
public class C24205bo extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public Context f76167a;

    public C24205bo(Context context) {
        this.f76167a = context;
    }

    /* JADX INFO: renamed from: a */
    private boolean m84206a() {
        return C24093a.m83721a(this.f76167a).m83729a().isEventUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "100886";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m84206a()) {
                AbstractC24090b.m83717c(this.f76167a.getPackageName() + " begin upload event");
                C24093a.m83721a(this.f76167a).m83739b();
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }
}
