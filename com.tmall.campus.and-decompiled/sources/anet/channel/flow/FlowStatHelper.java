package anet.channel.flow;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.encode.FileHelper;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppTimer;
import com.taobao.accs.utl.UtilityImpl;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FlowStatHelper {
    public static long DELAY_TIME = 30;
    public static String TAG = "awcn.FlowStatHelper";
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static HashMap<String, FlowAttribute> flowAttributesHashMap = null;
    public static AppTimer fgAppTimer = new AppTimer("fg");
    public static AppTimer bgAppTimer = new AppTimer("bg");
    public static AppTimer cellAppTimer = new AppTimer("cell");
    public static AppTimer wifiAppTimer = new AppTimer(UtilityImpl.NET_TYPE_WIFI);
    public static String curDate = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());

    public static synchronized void initFlow() {
        try {
            if (isInit.compareAndSet(false, true)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (NetworkStatusHelper.getStatus().isWifi()) {
                    cellAppTimer.stop(jCurrentTimeMillis);
                    wifiAppTimer.start(jCurrentTimeMillis);
                } else if (NetworkStatusHelper.getStatus().isMobile()) {
                    wifiAppTimer.stop(jCurrentTimeMillis);
                    cellAppTimer.start(jCurrentTimeMillis);
                }
                if (!GlobalAppRuntimeInfo.isAppBackground()) {
                    bgAppTimer.stop(jCurrentTimeMillis);
                    fgAppTimer.start(jCurrentTimeMillis);
                } else {
                    fgAppTimer.stop(jCurrentTimeMillis);
                    bgAppTimer.start(jCurrentTimeMillis);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void dueToTrafficData(final RequestStatistic requestStatistic) {
        ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.flow.FlowStatHelper.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap<String, Long> map;
                HashMap<String, Double> map2;
                HashMap<String, DayFlowStat> map3;
                DayFlowStat dayFlowStat;
                HashMap<String, SingleFlowStat> map4;
                try {
                    if (FlowStatHelper.isInit.compareAndSet(false, true)) {
                        FlowStatHelper.initFlow();
                    }
                    if (FlowStatHelper.flowAttributesHashMap == null) {
                        FlowStatHelper.loadCurDateFlow();
                        if (FlowStatHelper.flowAttributesHashMap == null) {
                            FlowStatHelper.flowAttributesHashMap = new HashMap<>();
                        }
                    }
                    FlowAttribute flowAttribute = FlowStatHelper.flowAttributesHashMap.get(FlowStatHelper.curDate);
                    if (FlowManager.curTopTrafficUrl == null && flowAttribute != null && (map4 = flowAttribute.topTrafficUrl) != null) {
                        Iterator<Map.Entry<String, SingleFlowStat>> it = map4.entrySet().iterator();
                        while (it.hasNext()) {
                            FlowManager.dueToCurTrafficUrlData(it.next().getValue());
                        }
                    }
                    if (FlowManager.curTopTraffic == null && flowAttribute != null && (map3 = flowAttribute.topTraffic) != null && (dayFlowStat = map3.get(FlowStatHelper.curDate)) != null) {
                        FlowManager.dueToCurTrafficData(dayFlowStat);
                    }
                    if (FlowManager.useCellFlow == null && flowAttribute != null && (map2 = flowAttribute.useCellFlow) != null) {
                        double dDoubleValue = map2.get(FlowStatHelper.curDate).doubleValue();
                        if (dDoubleValue != 0.0d) {
                            FlowManager.dueToCurCellData(dDoubleValue);
                        }
                    }
                    if (FlowManager.reportUseCellFlow == null && flowAttribute != null && (map = flowAttribute.reportUseCellFlow) != null) {
                        long jLongValue = map.get(FlowStatHelper.curDate).longValue();
                        if (jLongValue != -1) {
                            FlowManager.dueToReportData(jLongValue);
                        }
                    }
                    FlowManager.dueToCurTrafficData(requestStatistic);
                    FlowManager.commitWifiFgUseCellReqStatic(requestStatistic);
                } catch (Exception e) {
                    ALog.m356e(FlowStatHelper.TAG, "[flow] dueToTrafficData fail, e=" + e.toString(), null, new Object[0]);
                }
            }
        });
    }

    public static void commitFlowStat() {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.flow.FlowStatHelper.2
            @Override // java.lang.Runnable
            public void run() {
                HashMap<String, DayFlowStat> map;
                try {
                    FlowStatHelper.initFlow();
                    if (FlowStatHelper.flowAttributesHashMap == null) {
                        FlowStatHelper.loadCurDateFlow();
                    }
                    boolean z = false;
                    boolean z2 = false;
                    for (Map.Entry<String, FlowAttribute> entry : FlowStatHelper.flowAttributesHashMap.entrySet()) {
                        String key = entry.getKey();
                        FlowAttribute value = entry.getValue();
                        boolean z3 = true;
                        boolean z4 = (FlowStatHelper.curDate.equalsIgnoreCase(key) || (map = value.topTraffic) == null || map.get(key) == null) ? false : true;
                        HashMap<String, SingleFlowStat> map2 = value.topTrafficUrl;
                        if (map2 == null) {
                            z3 = false;
                        }
                        if (z4) {
                            FlowManager.commitDayFlowStat(value.topTraffic);
                        } else if (z3) {
                            FlowManager.commitSingleFlowStat(map2);
                        }
                        z = z4;
                        z2 = z3;
                    }
                    if (z || z2) {
                        FlowFileHelper.updateData(null);
                    }
                } catch (Exception e) {
                    ALog.m356e(FlowStatHelper.TAG, "[flow] commitFlowStat fail, e=" + e.toString(), null, new Object[0]);
                }
            }
        }, DELAY_TIME, TimeUnit.SECONDS);
    }

    public static void loadCurDateFlow() {
        if (flowAttributesHashMap != null) {
            return;
        }
        flowAttributesHashMap = (HashMap) FileHelper.loadFile(null, FileHelper.getFile(null, "awcn_flow_dir/", "flow_stat", "[flow]"), "[flow]");
    }

    public static synchronized void updateFlow(long j) {
        try {
            if (flowAttributesHashMap == null) {
                return;
            }
            try {
                timerStop(j);
                FlowAttribute flowAttribute = new FlowAttribute();
                if (FlowManager.curTopTraffic != null) {
                    ArrayList arrayList = new ArrayList(FlowManager.curTopTraffic.entrySet());
                    Collections.sort(arrayList, new Comparator<Map.Entry<String, DayFlowStat>>() { // from class: anet.channel.flow.FlowStatHelper.3
                        @Override // java.util.Comparator
                        public int compare(Map.Entry<String, DayFlowStat> entry, Map.Entry<String, DayFlowStat> entry2) {
                            return Double.compare(entry.getValue().oneFlowStat.sumFlowSize, entry2.getValue().oneFlowStat.sumFlowSize);
                        }
                    });
                    for (int i = 0; i < Math.min(arrayList.size(), 10); i++) {
                        Map.Entry entry = (Map.Entry) arrayList.get(i);
                        DayFlowStat dayFlowStat = (DayFlowStat) entry.getValue();
                        OneFlowStat oneFlowStat = dayFlowStat.oneFlowStat;
                        if (oneFlowStat != null) {
                            oneFlowStat.updateTime(fgAppTimer.getTimes(), bgAppTimer.getTimes(), cellAppTimer.getTimes(), wifiAppTimer.getTimes());
                            flowAttribute.topTraffic.put((String) entry.getKey(), dayFlowStat);
                        }
                    }
                }
                if (FlowManager.curTopTrafficUrl != null) {
                    ArrayList arrayList2 = new ArrayList(FlowManager.curTopTrafficUrl.entrySet());
                    Collections.sort(arrayList2, new Comparator<Map.Entry<String, SingleFlowStat>>() { // from class: anet.channel.flow.FlowStatHelper.4
                        @Override // java.util.Comparator
                        public int compare(Map.Entry<String, SingleFlowStat> entry2, Map.Entry<String, SingleFlowStat> entry3) {
                            return Double.compare(entry2.getValue().oneFlowStat.sumFlowSize, entry3.getValue().oneFlowStat.sumFlowSize);
                        }
                    });
                    for (int i2 = 0; i2 < Math.min(arrayList2.size(), 10); i2++) {
                        Map.Entry entry2 = (Map.Entry) arrayList2.get(i2);
                        SingleFlowStat singleFlowStat = (SingleFlowStat) entry2.getValue();
                        OneFlowStat oneFlowStat2 = singleFlowStat.oneFlowStat;
                        if (oneFlowStat2 != null) {
                            oneFlowStat2.updateTime(fgAppTimer.getTimes(), bgAppTimer.getTimes(), cellAppTimer.getTimes(), wifiAppTimer.getTimes());
                            flowAttribute.topTrafficUrl.put((String) entry2.getKey(), singleFlowStat);
                        }
                    }
                }
                HashMap<String, Double> map = FlowManager.useCellFlow;
                if (map != null) {
                    Double d = map.get(curDate);
                    double dDoubleValue = d == null ? 0.0d : d.doubleValue();
                    HashMap<String, Double> map2 = new HashMap<>();
                    map2.put(curDate, Double.valueOf(dDoubleValue));
                    flowAttribute.useCellFlow = map2;
                }
                HashMap<String, Long> map3 = FlowManager.reportUseCellFlow;
                if (map3 != null) {
                    Long l = map3.get(curDate);
                    long jLongValue = l == null ? 0L : l.longValue();
                    HashMap<String, Long> map4 = new HashMap<>();
                    map4.put(curDate, Long.valueOf(jLongValue));
                    flowAttribute.reportUseCellFlow = map4;
                }
                HashMap<String, FlowAttribute> map5 = flowAttributesHashMap;
                if (map5 != null) {
                    map5.remove(curDate);
                } else {
                    flowAttributesHashMap = new HashMap<>();
                }
                flowAttributesHashMap.put(curDate, flowAttribute);
                FlowFileHelper.updateData(null);
                clear();
            } catch (Exception e) {
                ALog.m356e(TAG, "[flow] updateFlow fail, e=" + e.toString(), null, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void clear() {
        flowAttributesHashMap = null;
        FlowManager.clear();
        fgAppTimer.clear();
        bgAppTimer.clear();
        cellAppTimer.clear();
        wifiAppTimer.clear();
    }

    public static synchronized void timerStop(long j) {
        fgAppTimer.stop(j);
        bgAppTimer.stop(j);
        cellAppTimer.stop(j);
        wifiAppTimer.stop(j);
    }

    public static void dueToNetworkChangedFlowStat(NetworkStatusHelper.NetworkStatus networkStatus) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        updateFlow(jCurrentTimeMillis);
        setNetworkStatusTimer(networkStatus, jCurrentTimeMillis);
    }

    public static void dueToForgroundFlowStat() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        fgAppTimer.start(jCurrentTimeMillis);
        bgAppTimer.stop(jCurrentTimeMillis);
        setNetworkStatusTimer(NetworkStatusHelper.getStatus(), jCurrentTimeMillis);
    }

    public static void dueToBackgroundFlowStat() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        updateFlow(jCurrentTimeMillis);
        bgAppTimer.start(jCurrentTimeMillis);
        setNetworkStatusTimer(NetworkStatusHelper.getStatus(), jCurrentTimeMillis);
    }

    public static void setNetworkStatusTimer(NetworkStatusHelper.NetworkStatus networkStatus, long j) {
        if (networkStatus.isWifi()) {
            cellAppTimer.stop(j);
            wifiAppTimer.start(j);
        } else if (networkStatus.isMobile()) {
            wifiAppTimer.stop(j);
            cellAppTimer.start(j);
        }
    }
}
