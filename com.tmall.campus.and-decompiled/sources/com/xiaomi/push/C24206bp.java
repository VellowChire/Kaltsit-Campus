package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.manager.C24093a;
import com.xiaomi.push.C24173aj;

/* JADX INFO: renamed from: com.xiaomi.push.bp */
/* JADX INFO: loaded from: classes8.dex */
public class C24206bp extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public Context f76168a;

    public C24206bp(Context context) {
        this.f76168a = context;
    }

    /* JADX INFO: renamed from: a */
    private boolean m84207a() {
        return C24093a.m83721a(this.f76168a).m83729a().isPerfUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "100887";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m84207a()) {
                C24093a.m83721a(this.f76168a).m83742c();
                AbstractC24090b.m83717c(this.f76168a.getPackageName() + " perf begin upload");
            }
        } catch (Exception e) {
            AbstractC24090b.m83718d("fail to send perf data. " + e);
        }
    }
}
