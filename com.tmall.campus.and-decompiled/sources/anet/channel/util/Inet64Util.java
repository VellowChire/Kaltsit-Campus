package anet.channel.util;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.Ipv6Detector;
import anet.channel.entity.ConnType;
import anet.channel.statist.NetTypeStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.thread.ThreadPoolExecutorFactory;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.netutil.UdpConnectType;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: classes.dex */
public class Inet64Util {
    public static Nat64Prefix defaultNatPrefix;
    public static volatile int mLocalIpv4MTU;
    public static volatile int mLocalIpv6MTU;
    public static volatile String networkId;
    public static NetworkStatusHelper.INetworkStatusChangeListener networkStatusChangeListener;
    public static final byte[][] IPV4ONLY_IP = {new byte[]{-64, 0, 0, -86}, new byte[]{-64, 0, 0, -85}};
    public static volatile String mLocalIpv4 = null;
    public static volatile String mLocalIpv6 = null;
    public static ConcurrentHashMap<String, Nat64Prefix> nat64PrefixMap = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Integer> ipStackMap = new ConcurrentHashMap<>();
    public static AtomicBoolean isInit = new AtomicBoolean(false);

    static {
        networkId = null;
        defaultNatPrefix = null;
        try {
            defaultNatPrefix = new Nat64Prefix((Inet6Address) InetAddress.getAllByName("64:ff9b::")[0], 96);
            networkId = generateNetworkId(NetworkStatusHelper.getStatus());
        } catch (Exception unused) {
        }
        networkStatusChangeListener = new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.util.Inet64Util.1
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
                ALog.m356e("awcn.Inet64Util", "onNetworkStatusChanged: startIpStackDetect", null, new Object[0]);
                Inet64Util.forceStartIpStackDetect();
            }
        };
    }

    public static void registerListener() {
        if (isInit.compareAndSet(false, true)) {
            NetworkStatusHelper.addStatusChangeListener(networkStatusChangeListener);
        }
    }

    public static String generateNetworkId(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            String wifiBSSID = NetworkStatusHelper.getWifiBSSID();
            if (TextUtils.isEmpty(wifiBSSID)) {
                wifiBSSID = "";
            }
            return "WIFI$" + wifiBSSID;
        }
        if (networkStatus.isMobile()) {
            return networkStatus.getType() + "$" + NetworkStatusHelper.getApn();
        }
        return "UnknownNetwork";
    }

    public static void updateIpStackNetwork(int i) {
        ipStackMap.put(networkId, Integer.valueOf(i));
    }

    public static boolean isIPv6OnlyNetwork() {
        Integer num;
        return AwcnConfig.isIpv6OnlyEnable() && (num = ipStackMap.get(networkId)) != null && num.intValue() == 2;
    }

    public static boolean isIPv4OnlyNetwork() {
        Integer num = ipStackMap.get(networkId);
        return num != null && num.intValue() == 1;
    }

    public static int getStackType() {
        Integer num = ipStackMap.get(networkId);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static Nat64Prefix getNat64Prefix() {
        Nat64Prefix nat64Prefix = nat64PrefixMap.get(networkId);
        return nat64Prefix == null ? defaultNatPrefix : nat64Prefix;
    }

    public static String convertToIPv6(Inet4Address inet4Address) throws Exception {
        if (inet4Address == null) {
            throw new InvalidParameterException("address in null");
        }
        Nat64Prefix nat64Prefix = getNat64Prefix();
        if (nat64Prefix == null) {
            throw new Exception("cannot get nat64 prefix");
        }
        byte[] address = inet4Address.getAddress();
        byte[] address2 = nat64Prefix.mPrefix.getAddress();
        int i = nat64Prefix.mPrefixLength / 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + i;
            if (i4 > 15 || i3 >= 4) {
                break;
            }
            if (i4 != 8) {
                address2[i4] = (byte) (address[i3] | address2[i4]);
                i3++;
            }
            i2++;
        }
        return InetAddress.getByAddress(address2).getHostAddress();
    }

    public static String convertToIPv6ThrowsException(String str) throws Exception {
        return convertToIPv6((Inet4Address) InetAddress.getByName(str));
    }

    public static void getIpAddressByInterfaces() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    ALog.m357i("awcn.Inet64Util", "find NetworkInterface:" + displayName, null, new Object[0]);
                    if (displayName.toLowerCase().startsWith("wlan0") && NetworkStatusHelper.getStatus().isWifi()) {
                        Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                        while (it.hasNext()) {
                            InetAddress address = it.next().getAddress();
                            if (address instanceof Inet6Address) {
                                mLocalIpv6 = address.getHostAddress();
                                mLocalIpv6MTU = networkInterface.getMTU();
                            } else if (address instanceof Inet4Address) {
                                mLocalIpv4 = address.getHostAddress();
                                mLocalIpv4MTU = networkInterface.getMTU();
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static int getIpStackByInterfaces() throws SocketException {
        String str;
        int iIntValue;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            str = null;
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                ALog.m357i("awcn.Inet64Util", "find NetworkInterface:" + displayName, null, new Object[0]);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                int i = 0;
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!filterAddress(inet6Address)) {
                            ALog.m356e("awcn.Inet64Util", "Found IPv6 address:" + inet6Address.toString(), null, new Object[0]);
                            i |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!filterAddress(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            ALog.m356e("awcn.Inet64Util", "Found IPv4 address:" + inet4Address.toString(), null, new Object[0]);
                            i |= 1;
                        }
                    }
                }
                if (i != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(i));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        if (NetworkStatusHelper.getStatus().isWifi()) {
            str = "wlan";
        } else if (NetworkStatusHelper.getStatus().isMobile()) {
            str = "rmnet";
        }
        if (str != null) {
            Iterator it3 = treeMap.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                if (((String) entry.getKey()).startsWith(str)) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    break;
                }
            }
        }
        return (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) ? iIntValue | ((Integer) treeMap.remove("v4-wlan0")).intValue() : iIntValue;
    }

    public static int getIpStackByUdpConnect() {
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        boolean zTestUdpConnectIpv4 = UdpConnectType.testUdpConnectIpv4();
        return UdpConnectType.testUdpConnectIpv6() ? (zTestUdpConnectIpv4 ? 1 : 0) | 2 : zTestUdpConnectIpv4 ? 1 : 0;
    }

    public static void forceStartIpStackDetect() {
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.NO) {
            ALog.m356e("awcn.Inet64Util", "startIpStackDetect, no network，not forceStartIpStackDetect", null, new Object[0]);
            return;
        }
        networkId = generateNetworkId(NetworkStatusHelper.getStatus());
        final int iDetectIpStack = detectIpStack();
        ipStackMap.put(networkId, Integer.valueOf(iDetectIpStack));
        ALog.m356e("awcn.Inet64Util", "startIpStackDetect, forceStartIpStackDetect", null, "networkId", networkId, "status", Integer.valueOf(iDetectIpStack));
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.util.Inet64Util.2
            @Override // java.lang.Runnable
            public void run() {
                ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.util.Inet64Util.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String strGenerateNetworkId = Inet64Util.generateNetworkId(NetworkStatusHelper.getStatus());
                            ALog.m356e("awcn.Inet64Util", "startIpStackDetect double check, forceStartIpStackDetect", null, "tmpNetworkId", strGenerateNetworkId, "status", Integer.valueOf(iDetectIpStack));
                            Inet64Util.ipStackMap.put(strGenerateNetworkId, Integer.valueOf(Inet64Util.detectIpStack()));
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        }, 1500L, TimeUnit.MILLISECONDS);
    }

    public static void startIpStackDetect() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        networkId = generateNetworkId(NetworkStatusHelper.getStatus());
        if (ipStackMap.putIfAbsent(networkId, 0) != null) {
            return;
        }
        final NetTypeStat netTypeStat = new NetTypeStat();
        int iDetectIpStack = detectIpStack();
        ipStackMap.put(networkId, Integer.valueOf(iDetectIpStack));
        netTypeStat.ipStackType = iDetectIpStack;
        final String str = networkId;
        if (iDetectIpStack == 2 || iDetectIpStack == 3) {
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.util.Inet64Util.3
                @Override // java.lang.Runnable
                public void run() {
                    ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.util.Inet64Util.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Nat64Prefix nat64PrefixDetectNat64Prefix;
                            try {
                                String strGenerateNetworkId = Inet64Util.generateNetworkId(NetworkStatusHelper.getStatus());
                                ALog.m356e("awcn.Inet64Util", "startIpStackDetect run", null, "finalNetworkId", str, "tmpNetworkId", strGenerateNetworkId);
                                if (str.equals(strGenerateNetworkId)) {
                                    ALog.m356e("awcn.Inet64Util", "startIpStackDetect double check", null, new Object[0]);
                                    int iDetectIpStack2 = Inet64Util.detectIpStack();
                                    RunnableC11943 runnableC11943 = RunnableC11943.this;
                                    if (netTypeStat.ipStackType != iDetectIpStack2) {
                                        Inet64Util.ipStackMap.put(str, Integer.valueOf(iDetectIpStack2));
                                        NetTypeStat netTypeStat2 = netTypeStat;
                                        netTypeStat2.lastIpStackType = netTypeStat2.ipStackType;
                                        netTypeStat2.ipStackType = iDetectIpStack2;
                                    }
                                    if ((iDetectIpStack2 == 2 || iDetectIpStack2 == 3) && (nat64PrefixDetectNat64Prefix = Inet64Util.detectNat64Prefix()) != null) {
                                        Inet64Util.nat64PrefixMap.put(str, nat64PrefixDetectNat64Prefix);
                                        netTypeStat.nat64Prefix = nat64PrefixDetectNat64Prefix.toString();
                                    }
                                    if (GlobalAppRuntimeInfo.isTargetProcess()) {
                                        NetTypeStat netTypeStat3 = netTypeStat;
                                        netTypeStat3.isCheck = 1;
                                        netTypeStat3.sumCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
                                        AppMonitor.getInstance().commitStat(netTypeStat);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }, 1500L, TimeUnit.MILLISECONDS);
        } else if (GlobalAppRuntimeInfo.isTargetProcess()) {
            netTypeStat.isCheck = 0;
            netTypeStat.sumCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
            AppMonitor.getInstance().commitStat(netTypeStat);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static int detectIpStack() {
        int ipStackByUdpConnect;
        int i;
        int ipStackByInterfaces;
        try {
            ipStackByUdpConnect = getIpStackByUdpConnect();
        } catch (Throwable th) {
            th = th;
            ipStackByUdpConnect = 0;
            ALog.m355e("awcn.Inet64Util", "[detectIpStack]error.", null, th, new Object[0]);
            i = ipStackByUdpConnect;
            ALog.m356e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(i), "detectType", "udp_connect");
            return i;
        }
        try {
            i = 3;
            if (AwcnConfig.isIpv6RectificationEnable() && ipStackByUdpConnect == 3 && (ipStackByInterfaces = getIpStackByInterfaces()) == 1) {
                ALog.m356e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(ipStackByUdpConnect), "new stack", Integer.valueOf(ipStackByInterfaces));
                ipStackByUdpConnect = ipStackByInterfaces;
            }
        } catch (Throwable th2) {
            th = th2;
            ALog.m355e("awcn.Inet64Util", "[detectIpStack]error.", null, th, new Object[0]);
        }
        if (ipStackByUdpConnect != 1) {
            i = ipStackByUdpConnect;
        } else if (Ipv6Detector.detectIpv6Status() == 1) {
            ALog.m356e("awcn.Inet64Util", "[IpStackOpt] dueToIpStackDetectFix ipv4->6", null, new Object[0]);
        } else {
            Ipv6Detector.startIpv6Detect();
            ALog.m356e("awcn.Inet64Util", "[IpStackOpt] dueToIpStackDetectFix startIpv6Detect", null, new Object[0]);
            i = ipStackByUdpConnect;
        }
        ALog.m356e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(i), "detectType", "udp_connect");
        return i;
    }

    public static boolean filterAddress(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    public static Nat64Prefix detectNat64Prefix() throws UnknownHostException {
        InetAddress byName;
        byte b;
        try {
            byName = InetAddress.getByName("ipv4only.arpa");
        } catch (Exception unused) {
            byName = null;
        }
        if (byName instanceof Inet6Address) {
            ALog.m357i("awcn.Inet64Util", "Resolved AAAA: " + byName.toString(), null, new Object[0]);
            byte[] address = byName.getAddress();
            if (address.length != 16) {
                return null;
            }
            for (int i = 12; i >= 0; i--) {
                byte b2 = address[i];
                byte[][] bArr = IPV4ONLY_IP;
                byte[] bArr2 = bArr[0];
                if ((b2 & bArr2[0]) != 0 && address[i + 1] == 0 && address[i + 2] == 0 && ((b = address[i + 3]) == bArr2[3] || b == bArr[1][3])) {
                    address[i + 3] = 0;
                    address[i + 2] = 0;
                    address[i + 1] = 0;
                    address[i] = 0;
                    return new Nat64Prefix(Inet6Address.getByAddress("ipv4only.arpa", address, 0), i * 8);
                }
            }
        } else if (byName instanceof Inet4Address) {
            ALog.m357i("awcn.Inet64Util", "Resolved A: " + byName.toString(), null, new Object[0]);
        }
        return null;
    }

    public static boolean isHttp3(IConnStrategy iConnStrategy) {
        ConnType connTypeValueOf;
        if (iConnStrategy == null || (connTypeValueOf = ConnType.valueOf(iConnStrategy.getProtocol())) == null) {
            return false;
        }
        return connTypeValueOf.isHTTP3();
    }

    public static boolean isHttp(IConnStrategy iConnStrategy) {
        return "http".equalsIgnoreCase(iConnStrategy.getProtocol().protocol);
    }
}
