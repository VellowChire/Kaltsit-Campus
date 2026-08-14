package com.taobao.analysis.flow;

import com.taobao.analysis.monitor.AbnormalFlowMonitor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class AbnormalReferFlow {
    public HashMap<String, AbnormalFlow> abnormalReferFlowMap = new HashMap<>();

    public void update(AbnormalFlowMonitor.AbnormalFlowStat abnormalFlowStat, HashMap<String, AbnormalFlow> map) {
        if (map == null) {
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            if (abnormalFlowStat.flow.isBackground) {
                map2.put(abnormalFlowStat.flow.url, 1);
            } else {
                map3.put(abnormalFlowStat.flow.url, 1);
            }
            map.put(abnormalFlowStat.flow.activityName, new AbnormalFlow(map2, map3, abnormalFlowStat.bgDataSize.doubleValue(), abnormalFlowStat.fgDataSize.doubleValue()));
            return;
        }
        AbnormalFlow abnormalFlow = map.get(abnormalFlowStat.flow.activityName);
        if (abnormalFlow == null) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            if (abnormalFlowStat.flow.isBackground) {
                map4.put(abnormalFlowStat.flow.url, 1);
            } else {
                map5.put(abnormalFlowStat.flow.url, 1);
            }
            map.put(abnormalFlowStat.flow.activityName, new AbnormalFlow(map4, map5, abnormalFlowStat.bgDataSize.doubleValue(), abnormalFlowStat.fgDataSize.doubleValue()));
            return;
        }
        if (abnormalFlowStat.flow.isBackground) {
            abnormalFlow.bgDataSize += abnormalFlowStat.bgDataSize.doubleValue();
            if (abnormalFlow.bgUrlList.get(abnormalFlowStat.flow.url) == null) {
                abnormalFlow.bgUrlList.put(abnormalFlowStat.flow.url, 1);
                return;
            } else {
                abnormalFlow.bgUrlList.put(abnormalFlowStat.flow.url, Integer.valueOf(abnormalFlow.bgUrlList.get(abnormalFlowStat.flow.url).intValue() + 1));
                return;
            }
        }
        abnormalFlow.fgDataSize += abnormalFlowStat.fgDataSize.doubleValue();
        if (abnormalFlow.fgUrlList.get(abnormalFlowStat.flow.url) == null) {
            abnormalFlow.fgUrlList.put(abnormalFlowStat.flow.url, 1);
        } else {
            abnormalFlow.fgUrlList.put(abnormalFlowStat.flow.url, Integer.valueOf(abnormalFlow.fgUrlList.get(abnormalFlowStat.flow.url).intValue() + 1));
        }
    }

    public static class AbnormalFlow {
        public double bgDataSize;
        public HashMap<String, Integer> bgUrlList;
        public double fgDataSize;
        public HashMap<String, Integer> fgUrlList;

        public AbnormalFlow(HashMap<String, Integer> map, HashMap<String, Integer> map2, double d, double d2) {
            this.bgUrlList = map;
            this.fgUrlList = map2;
            this.bgDataSize = d;
            this.fgDataSize = d2;
        }
    }
}
