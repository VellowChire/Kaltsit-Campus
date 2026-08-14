package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.clientreport.processor.InterfaceC24104c;

/* JADX INFO: renamed from: com.xiaomi.push.bq */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24207bq implements Runnable {

    /* JADX INFO: renamed from: a */
    public Context f76169a;

    /* JADX INFO: renamed from: a */
    public InterfaceC24104c f76170a;

    /* JADX INFO: renamed from: a */
    public void m84208a(Context context) {
        this.f76169a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m84209a(InterfaceC24104c interfaceC24104c) {
        this.f76170a = interfaceC24104c;
    }

    @Override // java.lang.Runnable
    public void run() {
        C24211bu c24211buM84216a;
        String str;
        long jCurrentTimeMillis;
        try {
            InterfaceC24104c interfaceC24104c = this.f76170a;
            if (interfaceC24104c != null) {
                interfaceC24104c.mo83750a();
            }
            AbstractC24090b.m83717c("begin read and send perf / event");
            InterfaceC24104c interfaceC24104c2 = this.f76170a;
            if (interfaceC24104c2 instanceof IEventProcessor) {
                c24211buM84216a = C24211bu.m84216a(this.f76169a);
                str = "event_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (!(interfaceC24104c2 instanceof IPerfProcessor)) {
                    return;
                }
                c24211buM84216a = C24211bu.m84216a(this.f76169a);
                str = "perf_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c24211buM84216a.m84219a("sp_client_report_status", str, jCurrentTimeMillis);
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }
}
