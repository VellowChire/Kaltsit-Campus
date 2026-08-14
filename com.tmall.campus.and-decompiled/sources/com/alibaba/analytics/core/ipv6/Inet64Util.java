package com.alibaba.analytics.core.ipv6;

import android.content.Context;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.utils.Logger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class Inet64Util {
    public static int mIpStack = -1;

    public static synchronized int detectIpStack() {
        int i = mIpStack;
        if (i >= 0) {
            return i;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mIpStack = 0;
        try {
            mIpStack = getIpStack();
        } catch (Exception unused) {
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Ipv6Monitor.setIpStack(mIpStack);
        Ipv6Monitor.sendIpv6DetectEvent(jCurrentTimeMillis2);
        Logger.m1869i("Inet64Util", "detectIpStack status", Integer.valueOf(mIpStack));
        return mIpStack;
    }

    public static int getIpStack() throws SocketException {
        int iIntValue;
        String str;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                Logger.m1871sd("Inet64Util", "find NetworkInterface", displayName);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!filterAddress(inet6Address)) {
                            Logger.m1869i("Inet64Util", "Found IPv6 address", inet6Address.toString());
                            iIntValue |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!filterAddress(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            Logger.m1871sd("Inet64Util", "Found IPv4 address", inet4Address.toString());
                            iIntValue |= 1;
                        }
                    }
                }
                if (iIntValue != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(iIntValue));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        Context context = Variables.getInstance().getContext();
        if (NetworkUtil.isWifi(context)) {
            str = "wlan";
        } else {
            str = NetworkUtil.isMobile(context) ? "rmnet" : null;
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
        if (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) {
            return 3;
        }
        return iIntValue;
    }

    public static boolean filterAddress(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }
}
