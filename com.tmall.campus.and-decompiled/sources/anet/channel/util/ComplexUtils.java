package anet.channel.util;

import anet.channel.AwcnConfig;
import anet.channel.Session;
import anet.channel.detect.Ipv6Detector;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.ConnType;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class ComplexUtils {
    public static boolean isAllowComplexConnect(String str, String str2) {
        return AwcnConfig.isComplexConnectEnable() && AwcnConfig.isAllowComplexConnect(str) && anet.channel.strategy.utils.Utils.isIPV6Address(str2);
    }

    public static long getComplexConnectDelayTime() {
        return AwcnConfig.getComplexConnectDelayTime();
    }

    public static List<ConnInfo> getComplexIpList(Session session, List<ConnInfo> list, int i) {
        if (i == 1) {
            return getIpDegradeList(session, list);
        }
        return null;
    }

    public static List<ConnInfo> getIpDegradeList(Session session, List<ConnInfo> list) {
        String str;
        boolean zIsHttpType;
        ArrayList arrayList = new ArrayList();
        if (session == null) {
            return arrayList;
        }
        try {
            zIsHttpType = session.getConnType().isHttpType();
            if (list != null && list.size() != 0) {
                ListIterator<ConnInfo> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    ConnInfo next = listIterator.next();
                    if (anet.channel.strategy.utils.Utils.isIPV4Address(next.getIp()) && !(next.getConnType().isHttpType() ^ zIsHttpType)) {
                        arrayList.add(new ConnInfo(next.getHost(), "COMPLEX-" + next.getSeq(), next.strategy));
                    }
                }
            }
        } catch (Exception e) {
            str = null;
            ALog.m355e("awcn.ComplexUtils", "getIpDegradeList failed", null, e, new Object[0]);
        }
        if (arrayList.isEmpty()) {
            List<IConnStrategy> ipv4ConnStrategyListByHost = StrategyCenter.getInstance().getIpv4ConnStrategyListByHost(session.getRealHost(), session.getHost().startsWith("https"), session.getConnType().getType());
            if (ipv4ConnStrategyListByHost.isEmpty()) {
                return arrayList;
            }
            int i = 0;
            for (int i2 = 0; i2 < ipv4ConnStrategyListByHost.size(); i2++) {
                IConnStrategy iConnStrategy = ipv4ConnStrategyListByHost.get(i2);
                if (!(ConnType.valueOf(iConnStrategy.getProtocol()).isHttpType() ^ zIsHttpType)) {
                    int retryTimes = iConnStrategy.getRetryTimes();
                    for (int i3 = 0; i3 <= retryTimes; i3++) {
                        i++;
                        ConnInfo connInfo = new ConnInfo(session.getHost(), "COMPLEX-" + session.mSeq + "_" + i, iConnStrategy);
                        connInfo.retryTime = i3;
                        connInfo.maxRetryTime = retryTimes;
                        arrayList.add(connInfo);
                    }
                }
            }
            ALog.m354d("awcn.ComplexUtils", "getIpDegradeList" + arrayList.toString(), str, new Object[0]);
            return arrayList;
        }
        str = null;
        ALog.m354d("awcn.ComplexUtils", "getIpDegradeList" + arrayList.toString(), str, new Object[0]);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<ConnInfo> getVpnRacingList(Session session, List<ConnInfo> list, String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        try {
        } catch (Exception e) {
            e = e;
            z = false;
        }
        if (session == null) {
            ALog.m356e("awcn.ComplexUtils", "[vpn complex] not need vpnRacing! connecting session is null", str, new Object[0]);
            return arrayList;
        }
        if (!session.getConnType().isHTTP3()) {
            ALog.m356e("awcn.ComplexUtils", "[vpn complex] not need vpnRacing! connecting session not h3", str, new Object[0]);
            return arrayList;
        }
        if (Inet64Util.getStackType() == 2) {
            z = Ipv6Detector.detectIpv6Status() == 1;
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        ListIterator<ConnInfo> listIterator = list.listIterator();
                        while (listIterator.hasNext()) {
                            ConnInfo next = listIterator.next();
                            if (next.getConnType().isH2()) {
                                if (!z || !anet.channel.strategy.utils.Utils.isIPV6Address(next.getIp())) {
                                    if (z || !anet.channel.strategy.utils.Utils.isIPV4Address(next.getIp())) {
                                    }
                                }
                                arrayList.add(new ConnInfo(next.getHost(), "VPN-COMPLEX-" + next.getSeq(), next.strategy));
                                return arrayList;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    ALog.m355e("awcn.ComplexUtils", "getVpnRacingList failed", str, e, new Object[0]);
                }
            }
        }
        ALog.m356e("awcn.ComplexUtils", "[vpn complex] getVpnRacingList" + arrayList.toString(), str, "isOnlyIpv6", Boolean.valueOf(z));
        return arrayList;
    }
}
