package com.taobao.analysis.monitor;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.analysis.flow.AbnormalReferFlow;
import com.taobao.analysis.flow.Flow;
import com.taobao.analysis.stat.AbnormalFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.orange.OrangeConfig;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class AbnormalFlowMonitor {
    public static volatile AbnormalFlowMonitor abnormalFlowMonitorInstance;
    public static LinkedHashMap<Long, AbnormalFlowStat> dataMap = new LinkedHashMap<>();
    public static double maxUnitTimeMultiPathBgFlow = 0.8d;
    public static double maxUnitTimeMultiPathFgFlow = 0.8d;
    public ThreadPoolExecutor multiPathFlowExecutor;
    public long startAppTime;
    public boolean firstInit = true;
    public double allBgStream = 0.0d;
    public double allFgStream = 0.0d;
    public HashMap<String, AbnormalReferFlow> abnormalFlowMap = new HashMap<>();
    public HashMap<String, AbnormalReferFlow> abnormalFlowMpQuicMap = new HashMap<>();
    public int flag = 0;

    public static class AbnormalFlowStat {
        public volatile Double bgDataSize;
        public volatile Double fgDataSize;
        public volatile Flow flow;
        public volatile int flowType;
        public volatile String host;

        public AbnormalFlowStat(Flow flow, String str, int i) {
            Double dValueOf = Double.valueOf(0.0d);
            this.bgDataSize = dValueOf;
            this.fgDataSize = dValueOf;
            this.flow = flow;
            this.host = str;
            if (flow.isBackground) {
                this.bgDataSize = Double.valueOf((((flow.downstream + flow.upstream) * 1.0d) / 1024.0d) / 1024.0d);
            } else {
                this.fgDataSize = Double.valueOf((((flow.downstream + flow.upstream) * 1.0d) / 1024.0d) / 1024.0d);
            }
            this.flowType = i;
        }
    }

    public void init() {
        ThreadPoolExecutor threadPoolExecutor = this.multiPathFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                MultiPathFlowDb.getInstance().initialize(GlobalAppRuntimeInfo.getContext());
            }
        });
    }

    public void putData(final String str, final String str2, final String str3, final boolean z, final long j, final long j2, final int i) {
        ThreadPoolExecutor threadPoolExecutor = this.multiPathFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                String strConvertUrl;
                try {
                    if (!TextUtils.isEmpty(str3) && str3.length() > 128) {
                        strConvertUrl = NetAnalyUtils.convertUrl(str3);
                    } else {
                        strConvertUrl = str3;
                    }
                    AbnormalFlowMonitor.this.handleAbnormal(new AbnormalFlowStat(new Flow(str, str2, strConvertUrl, z, j, j2), new URI(str3).getHost(), i));
                } catch (Throwable th) {
                    ALog.m355e("AbnormalFlowMonitor", "run putData failed", null, th, new Object[0]);
                }
            }
        });
    }

    public AbnormalFlowMonitor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.3
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "[network_multi_path_flow]");
            }
        });
        this.multiPathFlowExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static AbnormalFlowMonitor getMonitorInstance() {
        if (abnormalFlowMonitorInstance == null) {
            synchronized (AbnormalFlowMonitor.class) {
                try {
                    if (abnormalFlowMonitorInstance == null) {
                        abnormalFlowMonitorInstance = new AbnormalFlowMonitor();
                    }
                } finally {
                }
            }
        }
        return abnormalFlowMonitorInstance;
    }

    public synchronized void handleAbnormal(AbnormalFlowStat abnormalFlowStat) {
        boolean z;
        if (abnormalFlowStat == null) {
            return;
        }
        try {
            if (this.firstInit) {
                setStartAppTime();
                this.firstInit = false;
            }
            double dDoubleValue = abnormalFlowStat.bgDataSize.doubleValue() + abnormalFlowStat.fgDataSize.doubleValue();
            if (abnormalFlowStat.host == null) {
                abnormalFlowStat.host = "null";
            }
            MultiPathFlowDb.getInstance().updateData(dDoubleValue, abnormalFlowStat.host, abnormalFlowStat.flowType);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.allFgStream += abnormalFlowStat.fgDataSize.doubleValue();
            this.allBgStream += abnormalFlowStat.bgDataSize.doubleValue();
            double d = ((jCurrentTimeMillis - this.startAppTime) * 1.0d) / 1000.0d;
            if (dataMap.isEmpty()) {
                dataMap.put(Long.valueOf(jCurrentTimeMillis), abnormalFlowStat);
            }
            Iterator<Map.Entry<Long, AbnormalFlowStat>> it = dataMap.entrySet().iterator();
            if (this.allBgStream >= maxUnitTimeMultiPathBgFlow * d || this.allFgStream >= maxUnitTimeMultiPathFgFlow * d) {
                ALog.m354d("AbnormalFlowMonitor", "flow abnormal!", null, new Object[0]);
                loop2: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        Map.Entry<Long, AbnormalFlowStat> next = it.next();
                        Long key = next.getKey();
                        if (!diffTime(key.longValue(), jCurrentTimeMillis)) {
                            dataMap.remove(key);
                        } else {
                            this.flag = 1;
                        }
                        if (!it.hasNext()) {
                            if (next.getValue().flow.isBackground != abnormalFlowStat.flow.isBackground) {
                                z = true;
                            }
                        }
                    }
                }
            } else {
                loop0: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        Map.Entry<Long, AbnormalFlowStat> next2 = it.next();
                        Long key2 = next2.getKey();
                        if (!diffTime(key2.longValue(), System.currentTimeMillis())) {
                            dataMap.remove(key2);
                        }
                        if (!it.hasNext()) {
                            if (next2.getValue().flow.isBackground != abnormalFlowStat.flow.isBackground) {
                                z = true;
                            }
                        }
                    }
                }
            }
            boolean z2 = z;
            dataMap.put(Long.valueOf(jCurrentTimeMillis), abnormalFlowStat);
            if (this.flag == 1) {
                commitAbnormalFlow(jCurrentTimeMillis, d, abnormalFlowStat.flowType);
                this.flag = 0;
            }
            if (z2) {
                this.startAppTime = jCurrentTimeMillis;
                double d2 = 0.0d;
                if (abnormalFlowStat.flow.isBackground) {
                    double d3 = this.allFgStream;
                    if (d3 <= 0.0d) {
                        d2 = d3;
                    }
                    this.allFgStream = d2;
                } else {
                    double d4 = this.allBgStream;
                    if (d4 <= 0.0d) {
                        d2 = d4;
                    }
                    this.allBgStream = d2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void commitAbnormalFlow(long j, double d, int i) {
        Iterator<Map.Entry<Long, AbnormalFlowStat>> it = dataMap.entrySet().iterator();
        while (it.hasNext()) {
            AbnormalFlowStat value = it.next().getValue();
            if (value.flowType == 1) {
                AbnormalReferFlow abnormalReferFlow = this.abnormalFlowMap.get(value.flow.refer);
                if (abnormalReferFlow == null) {
                    abnormalReferFlow = new AbnormalReferFlow();
                }
                abnormalReferFlow.update(value, abnormalReferFlow.abnormalReferFlowMap);
                this.abnormalFlowMap.put(value.flow.refer, abnormalReferFlow);
            }
            if (value.flowType == 2) {
                AbnormalReferFlow abnormalReferFlow2 = this.abnormalFlowMpQuicMap.get(value.flow.refer);
                if (abnormalReferFlow2 == null) {
                    abnormalReferFlow2 = new AbnormalReferFlow();
                }
                abnormalReferFlow2.update(value, abnormalReferFlow2.abnormalReferFlowMap);
                this.abnormalFlowMpQuicMap.put(value.flow.refer, abnormalReferFlow2);
            }
        }
        commitFlow(j, d, 1, this.abnormalFlowMap);
        commitFlow(j, d, 2, this.abnormalFlowMpQuicMap);
        dataMap.clear();
    }

    public final void commitFlow(long j, double d, int i, HashMap<String, AbnormalReferFlow> map) {
        for (Map.Entry<String, AbnormalReferFlow> entry : map.entrySet()) {
            for (Map.Entry<String, AbnormalReferFlow.AbnormalFlow> entry2 : entry.getValue().abnormalReferFlowMap.entrySet()) {
                AbnormalFlowStatistic abnormalFlowStatistic = new AbnormalFlowStatistic(entry.getKey(), entry2.getKey(), entry2.getValue(), j, i, d);
                ALog.m354d("AbnormalFlowMonitor", "handle abnormal flow, refer = [%s] , activityName = [%s]", entry.getKey(), entry2.getKey());
                AppMonitor.getInstance().commitStat(abnormalFlowStatistic);
            }
        }
        map.clear();
    }

    public void setStartAppTime() {
        this.startAppTime = System.currentTimeMillis();
    }

    public static void getAbnormalFlowConfig(String str) {
        maxUnitTimeMultiPathBgFlow = Double.parseDouble(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeMultiPathBgFlow", "0.5"));
        maxUnitTimeMultiPathFgFlow = Double.parseDouble(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeMultiPathFgFlow", "0.5"));
    }

    public final boolean diffTime(long j, long j2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String str = simpleDateFormat.format(Long.valueOf(j2));
        String str2 = simpleDateFormat.format(Long.valueOf(j));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            long time = simpleDateFormat2.parse(str).getTime() - simpleDateFormat2.parse(str2).getTime();
            long j3 = time / 86400000;
            return ((time / 60000) - (j3 * 1440)) - (((time / C12930bg.f54279s) - (24 * j3)) * 60) <= 5;
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }
}
