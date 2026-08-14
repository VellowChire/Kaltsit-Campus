package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.strategy.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class DispatchConstants {
    public static String[] initHostArray = new String[0];
    public static String[] AMDC_SERVER_DOMAIN = {"amdc.m.taobao.com", "amdc.wapa.taobao.com", "amdc.taobao.net"};
    public static String[] AMDC_SERVER_CHANNEL_DOMAIN = {"amdc.m.taobao.com", "msgacs.m.taobao.com", "dorangesource.alicdn.com", "msgacs.wapa.taobao.com", "channel-acs.m.taobao.com"};
    public static String[][] AMDC_SERVER_OVER_SEA_IP = {new String[]{"47.246.103.9", "47.246.103.10"}, null, null};
    public static String[][] AMDC_SERVER_FIX_IP = {new String[]{Utils.longToIP(59082113219L), Utils.longToIP(59082113010L)}, new String[]{Utils.longToIP(106011052006L)}, null};
    public static String[][] AMDC_SERVER_FIX_IPV6 = {new String[]{Utils.stringToIP6("7f1*-00f-1004-8042"), Utils.stringToIP6("77*-01f-1004-8042")}, new String[]{Utils.stringToIP6("7f1*-00f-1004-8042"), Utils.stringToIP6("77*-01f-1004-8042")}, null};

    public static String getAmdcServerDomain() {
        return AMDC_SERVER_DOMAIN[GlobalAppRuntimeInfo.getEnv().getEnvMode()];
    }

    public static boolean isAmdcServerDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(getAmdcServerDomain());
    }

    public static boolean isAmdcServerChannelDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = AMDC_SERVER_CHANNEL_DOMAIN;
            if (i >= strArr.length) {
                return false;
            }
            if (str.equalsIgnoreCase(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    public static String[] getAmdcServerFixIp() {
        return AMDC_SERVER_FIX_IP[GlobalAppRuntimeInfo.getEnv().getEnvMode()];
    }

    public static String[] getAmdcServerOverSeaIp() {
        return AMDC_SERVER_OVER_SEA_IP[GlobalAppRuntimeInfo.getEnv().getEnvMode()];
    }

    public static String[] getAmdcServerFixIpv6() {
        return AMDC_SERVER_FIX_IPV6[GlobalAppRuntimeInfo.getEnv().getEnvMode()];
    }
}
