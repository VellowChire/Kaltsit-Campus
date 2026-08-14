package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.C24091a;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24205bo;
import com.xiaomi.push.C24206bp;
import com.xiaomi.push.C24208br;
import com.xiaomi.push.C24211bu;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.RunnableC24207bq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.xiaomi.clientreport.manager.a */
/* JADX INFO: loaded from: classes8.dex */
public class C24093a {

    /* JADX INFO: renamed from: a */
    public static final int f75875a;

    /* JADX INFO: renamed from: a */
    public static volatile C24093a f75876a;

    /* JADX INFO: renamed from: a */
    public Context f75877a;

    /* JADX INFO: renamed from: a */
    public Config f75878a;

    /* JADX INFO: renamed from: a */
    public IEventProcessor f75879a;

    /* JADX INFO: renamed from: a */
    public IPerfProcessor f75880a;

    /* JADX INFO: renamed from: a */
    public String f75881a;

    /* JADX INFO: renamed from: a */
    public ExecutorService f75883a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a */
    public HashMap<String, HashMap<String, C24091a>> f75882a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public HashMap<String, ArrayList<C24091a>> f75884b = new HashMap<>();

    static {
        f75875a = C24414l.m85850a() ? 30 : 10;
    }

    public C24093a(Context context) {
        this.f75877a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24093a m83721a(Context context) {
        if (f75876a == null) {
            synchronized (C24093a.class) {
                try {
                    if (f75876a == null) {
                        f75876a = new C24093a(context);
                    }
                } finally {
                }
            }
        }
        return f75876a;
    }

    /* JADX INFO: renamed from: a */
    public final int m83728a() {
        HashMap<String, ArrayList<C24091a>> map = this.f75884b;
        if (map == null) {
            return 0;
        }
        Iterator<String> it = map.keySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            ArrayList<C24091a> arrayList = this.f75884b.get(it.next());
            size += arrayList != null ? arrayList.size() : 0;
        }
        return size;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Config m83729a() {
        try {
            if (this.f75878a == null) {
                this.f75878a = Config.defaultConfig(this.f75877a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f75878a;
    }

    /* JADX INFO: renamed from: a */
    public EventClientReport m83730a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = C24204bn.m84193a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f75877a.getPackageName());
        eventClientReport.setSdkVersion(this.f75881a);
        return eventClientReport;
    }

    /* JADX INFO: renamed from: a */
    public void m83731a() {
        m83721a(this.f75877a).m83745f();
        m83721a(this.f75877a).m83746g();
    }

    /* JADX INFO: renamed from: a */
    public void m83732a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f75878a = config;
        this.f75879a = iEventProcessor;
        this.f75880a = iPerfProcessor;
        iEventProcessor.setEventMap(this.f75884b);
        this.f75880a.setPerfMap(this.f75882a);
    }

    /* JADX INFO: renamed from: a */
    public void m83733a(EventClientReport eventClientReport) {
        if (m83729a().isEventUploadSwitchOpen()) {
            this.f75883a.execute(new RunnableC24094b(this, eventClientReport));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83734a(PerfClientReport perfClientReport) {
        if (m83729a().isPerfUploadSwitchOpen()) {
            this.f75883a.execute(new RunnableC24095c(this, perfClientReport));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83735a(C24173aj.a aVar, int i) {
        C24173aj.m84029a(this.f75877a).m84041b(aVar, i);
    }

    /* JADX INFO: renamed from: a */
    public void m83736a(String str) {
        this.f75881a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m83737a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f75878a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f75878a.isPerfUploadSwitchOpen() && j == this.f75878a.getEventUploadFrequency() && j2 == this.f75878a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f75878a.getEventUploadFrequency();
            long perfUploadFrequency = this.f75878a.getPerfUploadFrequency();
            Config configBuild = Config.getBuilder().setAESKey(C24208br.m84211a(this.f75877a)).setEventEncrypted(this.f75878a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f75877a);
            this.f75878a = configBuild;
            if (!configBuild.isEventUploadSwitchOpen()) {
                C24173aj.m84029a(this.f75877a).m84040a("100886");
            } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                AbstractC24090b.m83717c(this.f75877a.getPackageName() + "reset event job " + configBuild.getEventUploadFrequency());
                m83745f();
            }
            if (!this.f75878a.isPerfUploadSwitchOpen()) {
                C24173aj.m84029a(this.f75877a).m84040a("100887");
                return;
            }
            if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                AbstractC24090b.m83717c(this.f75877a.getPackageName() + " reset perf job " + configBuild.getPerfUploadFrequency());
                m83746g();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m83738b() {
        HashMap<String, HashMap<String, C24091a>> map = this.f75882a;
        int i = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, C24091a> map2 = this.f75882a.get(it.next());
                if (map2 != null) {
                    Iterator<String> it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        C24091a c24091a = map2.get(it2.next());
                        if (c24091a instanceof PerfClientReport) {
                            i = (int) (((long) i) + ((PerfClientReport) c24091a).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public void m83739b() {
        if (m83729a().isEventUploadSwitchOpen()) {
            RunnableC24207bq runnableC24207bq = new RunnableC24207bq();
            runnableC24207bq.m84208a(this.f75877a);
            runnableC24207bq.m84209a(this.f75879a);
            this.f75883a.execute(runnableC24207bq);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83740b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f75879a;
        if (iEventProcessor != null) {
            iEventProcessor.mo83752a(eventClientReport);
            if (m83728a() < 10) {
                m83735a(new C24096d(this), f75875a);
            } else {
                m83743d();
                C24173aj.m84029a(this.f75877a).m84040a("100888");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83741b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f75880a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo83752a(perfClientReport);
            if (m83738b() < 10) {
                m83735a(new C24098f(this), f75875a);
            } else {
                m83744e();
                C24173aj.m84029a(this.f75877a).m84040a("100889");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m83742c() {
        if (m83729a().isPerfUploadSwitchOpen()) {
            RunnableC24207bq runnableC24207bq = new RunnableC24207bq();
            runnableC24207bq.m84209a(this.f75880a);
            runnableC24207bq.m84208a(this.f75877a);
            this.f75883a.execute(runnableC24207bq);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m83743d() {
        try {
            this.f75879a.mo83759b();
        } catch (Exception e) {
            AbstractC24090b.m83718d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m83744e() {
        try {
            this.f75880a.mo83759b();
        } catch (Exception e) {
            AbstractC24090b.m83718d("wp: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m83745f() {
        if (m83721a(this.f75877a).m83729a().isEventUploadSwitchOpen()) {
            C24205bo c24205bo = new C24205bo(this.f75877a);
            int eventUploadFrequency = (int) m83721a(this.f75877a).m83729a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - C24211bu.m84216a(this.f75877a).m84217a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                C24173aj.m84029a(this.f75877a).m84035a(new RunnableC24100h(this, c24205bo), 10);
            }
            synchronized (C24093a.class) {
                try {
                    if (!C24173aj.m84029a(this.f75877a).m84037a((C24173aj.a) c24205bo, eventUploadFrequency)) {
                        C24173aj.m84029a(this.f75877a).m84040a("100886");
                        C24173aj.m84029a(this.f75877a).m84037a((C24173aj.a) c24205bo, eventUploadFrequency);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m83746g() {
        if (m83721a(this.f75877a).m83729a().isPerfUploadSwitchOpen()) {
            C24206bp c24206bp = new C24206bp(this.f75877a);
            int perfUploadFrequency = (int) m83721a(this.f75877a).m83729a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - C24211bu.m84216a(this.f75877a).m84217a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                C24173aj.m84029a(this.f75877a).m84035a(new RunnableC24101i(this, c24206bp), 15);
            }
            synchronized (C24093a.class) {
                try {
                    if (!C24173aj.m84029a(this.f75877a).m84037a((C24173aj.a) c24206bp, perfUploadFrequency)) {
                        C24173aj.m84029a(this.f75877a).m84040a("100887");
                        C24173aj.m84029a(this.f75877a).m84037a((C24173aj.a) c24206bp, perfUploadFrequency);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
