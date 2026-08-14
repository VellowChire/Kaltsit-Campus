package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24482bp;
import com.xiaomi.push.service.C24483bq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ek */
/* JADX INFO: loaded from: classes8.dex */
public class C24277ek {

    /* JADX INFO: renamed from: a */
    public static a f76485a;

    /* JADX INFO: renamed from: a */
    public static Map<String, EnumC24361hp> f76486a;

    /* JADX INFO: renamed from: com.xiaomi.push.ek$a */
    public interface a {
        void uploader(Context context, C24355hj c24355hj);
    }

    /* JADX INFO: renamed from: a */
    public static int m84697a(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m84698a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof EnumC24351hf) {
                return r1.ordinal() + 1001;
            }
            if (r1 instanceof EnumC24361hp) {
                return r1.ordinal() + 2001;
            }
            if (r1 instanceof EnumC24286ev) {
                return r1.ordinal() + 3001;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static Config m84699a(Context context) {
        boolean zM86107a = C24457ar.m86099a(context).m86107a(EnumC24356hk.PerfUploadSwitch.m85185a(), false);
        boolean zM86107a2 = C24457ar.m86099a(context).m86107a(EnumC24356hk.EventUploadNewSwitch.m85185a(), false);
        return Config.getBuilder().setEventUploadSwitchOpen(zM86107a2).setEventUploadFrequency(C24457ar.m86099a(context).m86100a(EnumC24356hk.EventUploadFrequency.m85185a(), 86400)).setPerfUploadSwitchOpen(zM86107a).setPerfUploadFrequency(C24457ar.m86099a(context).m86100a(EnumC24356hk.PerfUploadFrequency.m85185a(), 86400)).build(context);
    }

    /* JADX INFO: renamed from: a */
    public static EventClientReport m84700a(Context context, String str, String str2, int i, long j, String str3) {
        EventClientReport eventClientReportM84701a = m84701a(str);
        eventClientReportM84701a.eventId = str2;
        eventClientReportM84701a.eventType = i;
        eventClientReportM84701a.eventTime = j;
        eventClientReportM84701a.eventContent = str3;
        return eventClientReportM84701a;
    }

    /* JADX INFO: renamed from: a */
    public static EventClientReport m84701a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    /* JADX INFO: renamed from: a */
    public static PerfClientReport m84702a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    /* JADX INFO: renamed from: a */
    public static PerfClientReport m84703a(Context context, int i, long j, long j2) {
        PerfClientReport perfClientReportM84702a = m84702a();
        perfClientReportM84702a.code = i;
        perfClientReportM84702a.perfCounts = j;
        perfClientReportM84702a.perfLatencies = j2;
        return perfClientReportM84702a;
    }

    /* JADX INFO: renamed from: a */
    public static C24355hj m84704a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C24355hj c24355hj = new C24355hj();
        c24355hj.m85171d("category_client_report_data");
        c24355hj.m85152a("push_sdk_channel");
        c24355hj.m85151a(1L);
        c24355hj.m85163b(str);
        c24355hj.m85154a(true);
        c24355hj.m85162b(System.currentTimeMillis());
        c24355hj.m85179g(context.getPackageName());
        c24355hj.m85174e("com.xiaomi.xmsf");
        c24355hj.m85177f(C24482bp.m86204a());
        c24355hj.m85167c("quality_support");
        return c24355hj;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24361hp m84705a(String str) {
        if (f76486a == null) {
            synchronized (EnumC24361hp.class) {
                try {
                    if (f76486a == null) {
                        f76486a = new HashMap();
                        for (EnumC24361hp enumC24361hp : EnumC24361hp.values()) {
                            f76486a.put(enumC24361hp.f77187a.toLowerCase(), enumC24361hp);
                        }
                    }
                } finally {
                }
            }
        }
        EnumC24361hp enumC24361hp2 = f76486a.get(str.toLowerCase());
        return enumC24361hp2 != null ? enumC24361hp2 : EnumC24361hp.Invalid;
    }

    /* JADX INFO: renamed from: a */
    public static String m84706a(int i) {
        return i == 1000 ? "E100000" : i == 3000 ? "E100002" : i == 2000 ? "E100001" : i == 6000 ? "E100003" : "";
    }

    /* JADX INFO: renamed from: a */
    public static void m84707a(Context context) {
        ClientReportClient.updateConfig(context, m84699a(context));
    }

    /* JADX INFO: renamed from: a */
    public static void m84708a(Context context, Config config) {
        ClientReportClient.init(context, config, new C24275ei(context), new C24276ej(context));
    }

    /* JADX INFO: renamed from: a */
    public static void m84709a(Context context, C24355hj c24355hj) {
        if (m84712a(context.getApplicationContext())) {
            C24483bq.m86209a(context.getApplicationContext(), c24355hj);
            return;
        }
        a aVar = f76485a;
        if (aVar != null) {
            aVar.uploader(context, c24355hj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m84710a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C24355hj c24355hjM84704a = m84704a(context, it.next());
                if (!C24482bp.m86207a(c24355hjM84704a, false)) {
                    m84709a(context, c24355hjM84704a);
                }
            }
        } catch (Throwable th) {
            AbstractC24090b.m83718d(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m84711a(a aVar) {
        f76485a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84712a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }
}
