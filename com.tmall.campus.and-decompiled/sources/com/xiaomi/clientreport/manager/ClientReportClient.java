package com.xiaomi.clientreport.manager;

import android.content.Context;
import android.os.Process;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.C24318g;

/* JADX INFO: loaded from: classes8.dex */
public class ClientReportClient {
    public static void init(Context context, Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        AbstractC24090b.m83717c("init in process " + C24318g.m84964a(context) + " pid :" + Process.myPid() + " threadId: " + Thread.currentThread().getId());
        C24093a.m83721a(context).m83732a(config, iEventProcessor, iPerfProcessor);
        if (C24318g.m84967a(context)) {
            AbstractC24090b.m83717c("init in process\u3000start scheduleJob");
            C24093a.m83721a(context).m83731a();
        }
    }

    public static void reportEvent(Context context, EventClientReport eventClientReport) {
        if (eventClientReport != null) {
            C24093a.m83721a(context).m83733a(eventClientReport);
        }
    }

    public static void reportPerf(Context context, PerfClientReport perfClientReport) {
        if (perfClientReport != null) {
            C24093a.m83721a(context).m83734a(perfClientReport);
        }
    }

    public static void updateConfig(Context context, Config config) {
        if (config == null) {
            return;
        }
        C24093a.m83721a(context).m83737a(config.isEventUploadSwitchOpen(), config.isPerfUploadSwitchOpen(), config.getEventUploadFrequency(), config.getPerfUploadFrequency());
    }
}
