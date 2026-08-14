package anet.channel.analysis;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.flow.FlowStat;
import anet.channel.flow.INetworkAnalysis;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.config.NetworkConfigCenter;
import com.taobao.analysis.FlowCenter;

/* JADX INFO: loaded from: classes.dex */
public class DefaultNetworkAnalysis implements INetworkAnalysis {
    public boolean isNetAnalysisValid;

    public DefaultNetworkAnalysis() {
        try {
            FlowCenter.getInstance();
            this.isNetAnalysisValid = true;
        } catch (Exception unused) {
            this.isNetAnalysisValid = false;
            ALog.m356e("DefaultNetworkAnalysis", "no NWNetworkAnalysisSDK sdk", null, new Object[0]);
        }
    }

    @Override // anet.channel.flow.INetworkAnalysis
    public void commitFlow(FlowStat flowStat) {
        if (this.isNetAnalysisValid) {
            FlowCenter.getInstance().commitFlow(GlobalAppRuntimeInfo.getContext(), flowStat.refer, flowStat.protocoltype, flowStat.req_identifier, flowStat.upstream, flowStat.downstream);
        }
    }

    @Override // anet.channel.flow.INetworkAnalysis
    public void commitFlow(RequestStatistic requestStatistic) {
        if (this.isNetAnalysisValid) {
            ALog.m354d("DefaultNetworkAnalysis", "commitFlow", null, new Object[0]);
            if (NetworkConfigCenter.isNetworkAnalysisMonitor() && (requestStatistic.useMultiPath == 1 || requestStatistic.isUseMPQuic)) {
                ALog.m354d("DefaultNetworkAnalysis", "multiPath commitFlow", null, new Object[0]);
                i = requestStatistic.useMultiPath == 1 ? 1 : 0;
                if (requestStatistic.isUseMPQuic) {
                    i = 2;
                }
            }
            FlowCenter.getInstance().commitFlow(i, requestStatistic.f_refer, requestStatistic.url, requestStatistic.sendDataSize, requestStatistic.recDataSize, requestStatistic.rspEnd, requestStatistic.sendStart);
        }
    }

    @Override // anet.channel.flow.INetworkAnalysis
    public void createConnectCount(String str, String str2, String str3) {
        if (this.isNetAnalysisValid) {
            ALog.m354d("DefaultNetworkAnalysis", "createConnect", null, new Object[0]);
            FlowCenter.getInstance().createConnectCount(str, str2, str3);
        }
    }
}
