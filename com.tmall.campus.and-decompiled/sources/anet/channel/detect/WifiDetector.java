package anet.channel.detect;

import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
public class WifiDetector {
    public static DetectHistoryRecord detectWifiFgHistoryRecord;

    public static boolean isForceCell(String str, String str2) {
        if (!AwcnConfig.isWifiUnavailableUseCellOptOpened() || !AwcnConfig.isHostInWifiFgForceCellWhiteList(str) || GlobalAppRuntimeInfo.isAppBackground() || !NetworkStatusHelper.getStatus().isWifi() || NetworkStatusHelper.getCellularNetwork() == null || detectWifiFgStatus(str2) != 0) {
            return false;
        }
        ALog.m356e("awcn.WifiDetector", "[wifi fg detect opt][DetectOpt] isForceCell true", str2, new Object[0]);
        return true;
    }

    public static int detectWifiFgStatus(String str) {
        if (detectWifiFgHistoryRecord == null) {
            return -1;
        }
        String uniqueId = NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus());
        int iDetectStatus = detectWifiFgHistoryRecord.detectStatus(uniqueId);
        if (iDetectStatus == 0) {
            ALog.m356e("awcn.WifiDetector", "[wifi fg detect opt][DetectOpt] detectWifiFgStatus ", str, "uniqueId", uniqueId, "status", Integer.valueOf(iDetectStatus));
        }
        return iDetectStatus;
    }
}
