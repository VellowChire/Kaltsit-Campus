package anet.channel.strategy;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.SessionCenter;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StrategyTemplate {
    public Map<String, ConnProtocol> templateMap = new ConcurrentHashMap();

    public enum LocalDnsSessionType {
        SHORT_LINK,
        USE_HTT2,
        USE_HTT3
    }

    public static class holder {
        public static StrategyTemplate instance = new StrategyTemplate();
    }

    public static StrategyTemplate getInstance() {
        return holder.instance;
    }

    public void registerConnProtocol(String str, ConnProtocol connProtocol) {
        registerConnProtocol(GlobalAppRuntimeInfo.getContext(), str, connProtocol);
    }

    public void registerConnProtocol(Context context, String str, ConnProtocol connProtocol) {
        ALog.m356e("anet.StrategyTemplate", "registerConnProtocol", null, "protocol=", connProtocol, " host=", str);
        if (connProtocol != null) {
            this.templateMap.put(str, connProtocol);
            try {
                IStrategyInstance strategyCenter = StrategyCenter.getInstance();
                if (strategyCenter instanceof StrategyInstance) {
                    if (((StrategyInstance) strategyCenter).holder == null) {
                        strategyCenter.initialize(context);
                    }
                    if (((StrategyInstance) strategyCenter).holder != null) {
                        ((StrategyInstance) strategyCenter).holder.localDnsStrategyTable.setProtocolForHost(str, connProtocol);
                    }
                }
            } catch (Exception e) {
                ALog.m355e("anet.StrategyTemplate", "registerConnProtocol fail", null, e, e.toString());
            }
        }
    }

    public void registerHTTP3ConnProtocol(Context context, String str, String str2, int i) {
        if (str == null || context == null) {
            return;
        }
        ALog.m356e("anet.StrategyTemplate", "registerHTTP3ConnProtocol", null, "host=", str, "degradeHTTP2Publickey=", str2);
        try {
            IStrategyInstance strategyCenter = StrategyCenter.getInstance();
            if (strategyCenter instanceof StrategyInstance) {
                if (((StrategyInstance) strategyCenter).holder == null) {
                    strategyCenter.initialize(context);
                }
                if (((StrategyInstance) strategyCenter).holder != null) {
                    if (SessionCenter.getInstance().isExistH3Session(str)) {
                        ALog.m356e("anet.StrategyTemplate", "registerHTTP3ConnProtocol, exist avail h3 strategy", null, new Object[0]);
                    } else {
                        ((StrategyInstance) strategyCenter).holder.localDnsStrategyTable.setHTTP3ProtocolForHost(str, str2, i);
                    }
                }
            }
        } catch (Exception e) {
            ALog.m355e("anet.StrategyTemplate", "registerHTTP3ConnProtocol fail", null, e, e.toString());
        }
    }

    public ConnProtocol getConnProtocol(String str) {
        return this.templateMap.get(str);
    }

    public void localDnsLookupByHost(List<String> list) {
        String str;
        int i;
        int i2;
        boolean z;
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                IStrategyInstance strategyCenter = StrategyCenter.getInstance();
                if (strategyCenter instanceof StrategyInstance) {
                    if (((StrategyInstance) strategyCenter).holder == null) {
                        strategyCenter.initialize(GlobalAppRuntimeInfo.getContext());
                    }
                    if (((StrategyInstance) strategyCenter).holder != null) {
                        for (String str2 : list) {
                            int iOrdinal = LocalDnsSessionType.SHORT_LINK.ordinal();
                            List<IConnStrategy> listQueryByHost = ((StrategyInstance) strategyCenter).holder.getCurrStrategyTable().queryByHost(str2);
                            for (IConnStrategy iConnStrategy : listQueryByHost) {
                                if (!"http".equalsIgnoreCase(iConnStrategy.getProtocol().protocol) && !"https".equalsIgnoreCase(iConnStrategy.getProtocol().protocol)) {
                                    ALog.m356e("anet.StrategyTemplate", "[strategy listener opt] exist strategy! return! ", null, "strategies", listQueryByHost);
                                    return;
                                }
                            }
                            ConcurrentHashMap<String, List<String>> presetHostWhiteList = AwcnConfig.getPresetHostWhiteList();
                            if (presetHostWhiteList == null || presetHostWhiteList.isEmpty()) {
                                str = null;
                                i = iOrdinal;
                                i2 = 0;
                                z = false;
                            } else {
                                List<String> list2 = presetHostWhiteList.get(str2);
                                String str3 = list2.get(0);
                                int i3 = Integer.parseInt(list2.get(1));
                                boolean z2 = Boolean.parseBoolean(list2.get(2));
                                i2 = Integer.parseInt(list2.get(3));
                                z = z2;
                                i = i3;
                                str = str3;
                            }
                            ((StrategyInstance) strategyCenter).holder.localDnsStrategyTable.localDnsLookupByHost(str2, str, i, i2, z);
                        }
                    }
                }
            } catch (Exception e) {
                ALog.m355e("anet.StrategyTemplate", "[Ipv6_H3] localDnsLookupByHost fail", null, e, e.toString());
            }
        }
    }

    public void loadStrategyInit() {
        try {
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.strategy.StrategyTemplate.1
                @Override // java.lang.Runnable
                public void run() {
                    IStrategyInstance strategyCenter = StrategyCenter.getInstance();
                    if ((strategyCenter instanceof StrategyInstance) && ((StrategyInstance) strategyCenter).holder == null) {
                        ALog.m356e("anet.StrategyTemplate", "[Launcher] loadStrategyInit, StrategyInstance initialize start!!!", null, new Object[0]);
                        strategyCenter.initialize(GlobalAppRuntimeInfo.getContext());
                        ALog.m356e("anet.StrategyTemplate", "[Launcher] loadStrategyInit, StrategyInstance initialize end!!!", null, new Object[0]);
                    }
                }
            });
        } catch (Exception e) {
            ALog.m355e("anet.StrategyTemplate", "[Launcher] loadStrategyInit start fail", null, e, e.toString());
        }
    }

    public void sendAmdcRequest(Set<String> set) {
        if (set != null) {
            try {
                if (set.isEmpty()) {
                    return;
                }
                IStrategyInstance strategyCenter = StrategyCenter.getInstance();
                if (strategyCenter instanceof StrategyInstance) {
                    if (((StrategyInstance) strategyCenter).holder == null) {
                        ALog.m356e("anet.StrategyTemplate", "[Launcher] sendAmdcRequest, StrategyInstance initialize start!!!", null, new Object[0]);
                        strategyCenter.initialize(GlobalAppRuntimeInfo.getContext());
                        ALog.m356e("anet.StrategyTemplate", "[Launcher] sendAmdcRequest, StrategyInstance initialize end!!!", null, new Object[0]);
                    }
                    if (((StrategyInstance) strategyCenter).holder != null) {
                        ((StrategyInstance) strategyCenter).holder.getCurrStrategyTable().sendAmdcRequest(set, HttpDispatcher.AmdcConditionType.LAUNCH_AMDC.ordinal(), false, true);
                        ALog.m356e("anet.StrategyTemplate", "[Launcher] force amdc start!!!", null, new Object[0]);
                    }
                }
            } catch (Exception e) {
                ALog.m355e("anet.StrategyTemplate", "[Launcher] force amdc start fail", null, e, e.toString());
            }
        }
    }
}
