package anet.channel.flow;

import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.DayFlowStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SingleFlowStatistic;
import anet.channel.statist.WifiFgUseCellReqStatic;
import anet.channel.util.ALog;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FlowManager {
    public static AtomicBoolean flag = new AtomicBoolean(false);
    public static Map<String, DayFlowStat> curTopTraffic = null;
    public static Map<String, SingleFlowStat> curTopTrafficUrl = null;
    public static HashMap<String, Double> useCellFlow = null;
    public static HashMap<String, Long> reportUseCellFlow = null;
    public static double curUseCellFlow = 0.0d;
    public static String curDate = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());

    public static synchronized void dueToCurTrafficData(RequestStatistic requestStatistic) {
        OneFlowStat oneFlowStat = new OneFlowStat(requestStatistic);
        dueToCurTrafficUrlData(new SingleFlowStat(requestStatistic, oneFlowStat));
        dueToCurTrafficData(new DayFlowStat(requestStatistic, oneFlowStat));
        if (requestStatistic.isWifi && requestStatistic.forceCellular > 0) {
            double d = oneFlowStat.bg_cell_down_flowSize + oneFlowStat.bg_cell_up_flowSize + oneFlowStat.fg_cell_down_flowSize + oneFlowStat.fg_cell_up_flowSize;
            dueToCurCellData(d);
            curUseCellFlow += d;
        }
    }

    public static synchronized void dueToCurTrafficUrlData(SingleFlowStat singleFlowStat) {
        String key;
        try {
            if (curTopTrafficUrl == null) {
                curTopTrafficUrl = new HashMap();
            }
            if (curTopTrafficUrl.size() >= 128) {
                String str = singleFlowStat.url;
                if (curTopTrafficUrl.containsKey(str)) {
                    SingleFlowStat singleFlowStat2 = curTopTrafficUrl.get(str);
                    if (singleFlowStat2 != null) {
                        OneFlowStat oneFlowStat = singleFlowStat.oneFlowStat;
                        singleFlowStat.oneFlowStat = oneFlowStat.updateOneStat(singleFlowStat2.oneFlowStat, oneFlowStat);
                    }
                    curTopTrafficUrl.remove(str);
                } else {
                    Iterator<SingleFlowStat> it = curTopTrafficUrl.values().iterator();
                    double dMin = Double.MAX_VALUE;
                    while (it.hasNext()) {
                        dMin = Math.min(dMin, it.next().oneFlowStat.sumFlowSize);
                    }
                    if (singleFlowStat.oneFlowStat.sumFlowSize < dMin) {
                        return;
                    }
                    Iterator<Map.Entry<String, SingleFlowStat>> it2 = curTopTrafficUrl.entrySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            key = null;
                            break;
                        }
                        Map.Entry<String, SingleFlowStat> next = it2.next();
                        if (next.getValue().oneFlowStat.sumFlowSize == dMin) {
                            key = next.getKey();
                            break;
                        }
                    }
                    curTopTrafficUrl.remove(key);
                }
            }
            curTopTrafficUrl.put(singleFlowStat.url, singleFlowStat);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void dueToCurTrafficData(DayFlowStat dayFlowStat) {
        DayFlowStat dayFlowStat2;
        try {
            if (curTopTraffic == null) {
                curTopTraffic = new HashMap();
            }
            if (curTopTraffic.containsKey(curDate) && (dayFlowStat2 = curTopTraffic.get(curDate)) != null) {
                OneFlowStat oneFlowStat = dayFlowStat.oneFlowStat;
                dayFlowStat.oneFlowStat = oneFlowStat.updateOneStat(dayFlowStat2.oneFlowStat, oneFlowStat);
                dayFlowStat.startUpCount = dayFlowStat2.startUpCount;
                if (flag.compareAndSet(false, true)) {
                    dayFlowStat.startUpCount++;
                }
            }
            curTopTraffic.put(curDate, dayFlowStat);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void dueToCurCellData(double d) {
        try {
            if (useCellFlow == null) {
                useCellFlow = new HashMap<>();
            }
            if (useCellFlow.containsKey(curDate)) {
                Double d2 = useCellFlow.get(curDate);
                d += d2 == null ? 0.0d : d2.doubleValue();
            }
            useCellFlow.put(curDate, Double.valueOf(d));
            if (isOverCellFlow(d)) {
                AwcnConfig.setWifiUnavailableUseCellOptOpened(false);
                ALog.m356e("awcn.FlowAttributes", "[wifi fg detect opt] [flow] not allow use cell! cell=" + d + " > " + AwcnConfig.getAllowUseCellFlowSize(), null, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void dueToReportData(long j) {
        try {
            if (reportUseCellFlow == null) {
                reportUseCellFlow = new HashMap<>();
            }
            if (reportUseCellFlow.containsKey(curDate)) {
                Long l = reportUseCellFlow.get(curDate);
                long jLongValue = l == null ? 0L : l.longValue();
                if (jLongValue != -1) {
                    j = jLongValue;
                }
            }
            reportUseCellFlow.put(curDate, Long.valueOf(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized boolean isOverCellFlow(double d) {
        return d > ((double) AwcnConfig.getAllowUseCellFlowSize());
    }

    public static void commitWifiFgUseCellReqStatic(RequestStatistic requestStatistic) {
        if (reportUseCellFlow == null) {
            reportUseCellFlow = new HashMap<>();
        }
        Long l = reportUseCellFlow.get(curDate);
        if ((l == null ? 0L : l.longValue()) == 1) {
            return;
        }
        if (useCellFlow == null) {
            useCellFlow = new HashMap<>();
        }
        Double d = useCellFlow.get(curDate);
        double dDoubleValue = d == null ? 0.0d : d.doubleValue();
        if (isOverCellFlow(dDoubleValue)) {
            commitWifiFgUseCellReqStatic(requestStatistic, dDoubleValue, 1);
        }
    }

    public static void commitWifiFgUseCellReqStatic(RequestStatistic requestStatistic, double d, int i) {
        String str;
        if (i != 1) {
            str = "bg_report";
        } else {
            reportUseCellFlow.put(curDate, 1L);
            str = "over_cell_flow";
        }
        WifiFgUseCellReqStatic wifiFgUseCellReqStatic = new WifiFgUseCellReqStatic(requestStatistic, str);
        wifiFgUseCellReqStatic.useForceCellFlowByDay = d;
        ALog.m356e("awcn.FlowAttributes", "[wifi fg detect opt] [flow] " + str + ", commitWifiFgUseCellReqStatic", null, "useForceCellFlowByDay", Double.valueOf(wifiFgUseCellReqStatic.useForceCellFlowByDay));
        AppMonitor.getInstance().commitStat(wifiFgUseCellReqStatic);
    }

    public static void commitSingleFlowStat(HashMap<String, SingleFlowStat> map) {
        ArrayList arrayList;
        if (map == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, SingleFlowStat> entry : map.entrySet()) {
            SingleFlowStat value = entry.getValue();
            OneFlowStat oneFlowStat = value.oneFlowStat;
            if (oneFlowStat != null) {
                SingleFlowStatistic singleFlowStatistic = new SingleFlowStatistic(oneFlowStat.date, value.launchTime, value.host, value.url);
                arrayList = arrayList2;
                singleFlowStatistic.setFlowSize(oneFlowStat.fg_wifi_up_flowSize, oneFlowStat.bg_wifi_up_flowSize, oneFlowStat.fg_wifi_down_flowSize, oneFlowStat.bg_wifi_down_flowSize, oneFlowStat.fg_cell_up_flowSize, oneFlowStat.bg_cell_up_flowSize, oneFlowStat.fg_cell_down_flowSize, oneFlowStat.bg_cell_down_flowSize);
                singleFlowStatistic.setFlowTime(oneFlowStat.fg_time, oneFlowStat.bg_time, oneFlowStat.cell_time, oneFlowStat.wifi_time);
                ALog.m356e("awcn.FlowAttributes", "[flow] commitSingleFlowStat", null, "fg_wifi", Double.valueOf(singleFlowStatistic.fg_wifi_up_flowSize + singleFlowStatistic.fg_wifi_down_flowSize), "bg_wifi", Double.valueOf(singleFlowStatistic.bg_wifi_up_flowSize + singleFlowStatistic.bg_wifi_down_flowSize), "fg_cell", Double.valueOf(singleFlowStatistic.fg_cell_up_flowSize + singleFlowStatistic.fg_cell_down_flowSize), "bg_cell", Double.valueOf(singleFlowStatistic.bg_cell_up_flowSize + singleFlowStatistic.bg_cell_down_flowSize));
                AppMonitor.getInstance().commitStat(singleFlowStatistic);
                arrayList.add(entry.getKey());
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    public static void commitDayFlowStat(HashMap<String, DayFlowStat> map) {
        ArrayList arrayList;
        if (map == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, DayFlowStat> entry : map.entrySet()) {
            DayFlowStat value = entry.getValue();
            OneFlowStat oneFlowStat = value.oneFlowStat;
            if (oneFlowStat != null) {
                DayFlowStatistic dayFlowStatistic = new DayFlowStatistic(oneFlowStat.date, value.startUpCount);
                arrayList = arrayList2;
                dayFlowStatistic.setFlowSize(oneFlowStat.fg_wifi_up_flowSize, oneFlowStat.bg_wifi_up_flowSize, oneFlowStat.fg_wifi_down_flowSize, oneFlowStat.bg_wifi_down_flowSize, oneFlowStat.fg_cell_up_flowSize, oneFlowStat.bg_cell_up_flowSize, oneFlowStat.fg_cell_down_flowSize, oneFlowStat.bg_cell_down_flowSize);
                dayFlowStatistic.setFlowTime(oneFlowStat.fg_time, oneFlowStat.bg_time, oneFlowStat.cell_time, oneFlowStat.wifi_time);
                ALog.m356e("awcn.FlowAttributes", "[flow] commitDayFlowStat", null, "fg_wifi", Double.valueOf(dayFlowStatistic.fg_wifi_up_flowSize + dayFlowStatistic.fg_wifi_down_flowSize), "bg_wifi", Double.valueOf(dayFlowStatistic.bg_wifi_up_flowSize + dayFlowStatistic.bg_wifi_down_flowSize), "fg_cell", Double.valueOf(dayFlowStatistic.fg_cell_up_flowSize + dayFlowStatistic.fg_cell_down_flowSize), "bg_cell", Double.valueOf(dayFlowStatistic.bg_cell_up_flowSize + dayFlowStatistic.bg_cell_down_flowSize));
                AppMonitor.getInstance().commitStat(dayFlowStatistic);
                arrayList.add(entry.getKey());
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    public static void clear() {
        curTopTraffic = null;
        curTopTrafficUrl = null;
    }
}
