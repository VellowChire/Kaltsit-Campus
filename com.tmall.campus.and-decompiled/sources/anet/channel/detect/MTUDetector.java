package anet.channel.detect;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.MtuDetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.amap.api.services.core.AMapException;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: classes.dex */
public class MTUDetector {
    public static HashMap<String, Long> mtuDetectHistory = new HashMap<>();
    public static Map<String, Integer> availableMtu = new ConcurrentHashMap();

    public void register() {
        NetworkStatusHelper.addStatusChangeListener(new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.detect.MTUDetector.1
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(final NetworkStatusHelper.NetworkStatus networkStatus) {
                ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.detect.MTUDetector.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            NetworkStatusHelper.NetworkStatus networkStatus2 = networkStatus;
                            if (networkStatus2 != NetworkStatusHelper.NetworkStatus.NO && networkStatus2 != NetworkStatusHelper.NetworkStatus.NONE) {
                                String uniqueId = NetworkStatusHelper.getUniqueId(networkStatus2);
                                if (!"error".equalsIgnoreCase(uniqueId)) {
                                    MTUDetector.this.mtuDetectTask(uniqueId);
                                } else {
                                    ALog.m356e("anet.MTUDetector", "mtuDetectTask uniqueId = error", null, new Object[0]);
                                }
                            }
                        } catch (Throwable th) {
                            ALog.m355e("anet.MTUDetector", "MTU detecet fail.", null, th, new Object[0]);
                        }
                    }
                });
            }
        });
    }

    public final void mtuDetectTask(String str) {
        PingResponse pingResponse;
        if (!AwcnConfig.isMTUDetectEnable()) {
            ALog.m357i("anet.MTUDetector", "mtu detect closed.", null, new Object[0]);
            return;
        }
        ALog.m356e("anet.MTUDetector", "mtuDetectTask start", null, new Object[0]);
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = mtuDetectHistory.get(str);
        if (l == null || jCurrentTimeMillis >= l.longValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
            long j = defaultSharedPreferences.getLong("sp_mtu_" + str, 0L);
            if (jCurrentTimeMillis < j) {
                mtuDetectHistory.put(str, Long.valueOf(j));
                ALog.m356e("anet.MTUDetector", "mtuDetectTask in period of validity", null, new Object[0]);
                return;
            }
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN);
            String ip = (connStrategyListByHost == null || connStrategyListByHost.isEmpty()) ? null : connStrategyListByHost.get(0).getIp();
            if (TextUtils.isEmpty(ip)) {
                return;
            }
            ALog.m356e("anet.MTUDetector", "[mtuDetectTask]", null, TbAuthConstants.f4322IP, ip);
            String str2 = ip;
            Future<PingResponse> futureLaunch = new PingTask(str2, 1000, 3, 0, 0).launch();
            Future<PingResponse> futureLaunch2 = new PingTask(str2, 1000, 3, 972, 0).launch();
            Future<PingResponse> futureLaunch3 = new PingTask(str2, 1000, 3, 1172, 0).launch();
            Future<PingResponse> futureLaunch4 = new PingTask(str2, 1000, 3, 1272, 0).launch();
            Future<PingResponse> futureLaunch5 = new PingTask(str2, 1000, 3, 1372, 0).launch();
            Future<PingResponse> futureLaunch6 = new PingTask(str2, 1000, 3, 1432, 0).launch();
            try {
                pingResponse = futureLaunch.get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            if (pingResponse == null) {
                return;
            }
            if (pingResponse.getSuccessCnt() < 2) {
                ALog.m356e("anet.MTUDetector", "MTU detect preTask error", null, TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(pingResponse.getErrcode()), TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, Integer.valueOf(pingResponse.getSuccessCnt()));
                return;
            }
            int i = reportMtuDetectStat(ip, 1000, futureLaunch2) ? 1000 : 0;
            if (reportMtuDetectStat(ip, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, futureLaunch3)) {
                i = 1200;
            }
            if (reportMtuDetectStat(ip, SecExceptionCode.SEC_ERROR_MALDETECT, futureLaunch4)) {
                i = 1300;
            }
            if (reportMtuDetectStat(ip, 1400, futureLaunch5)) {
                i = 1400;
            }
            if (reportMtuDetectStat(ip, 1460, futureLaunch6)) {
                i = 1460;
            }
            ALog.m356e("anet.MTUDetector", "MTU detect.", null, "uniqueId", str, "maxAvailableMTU", Integer.valueOf(i));
            long j2 = jCurrentTimeMillis + 432000000;
            mtuDetectHistory.put(str, Long.valueOf(j2));
            availableMtu.put(str, Integer.valueOf(i));
            defaultSharedPreferences.edit().putLong("sp_mtu_" + str, j2).apply();
        }
    }

    public final boolean reportMtuDetectStat(String str, int i, Future<PingResponse> future) {
        PingResponse pingResponse;
        try {
            pingResponse = future.get();
        } catch (Exception unused) {
            pingResponse = null;
        }
        if (pingResponse == null) {
            return false;
        }
        int successCnt = pingResponse.getSuccessCnt();
        int i2 = 3 - successCnt;
        StringBuilder sb = new StringBuilder();
        PingEntry[] results = pingResponse.getResults();
        int length = results.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(results[i3].rtt);
            if (i3 != length - 1) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        ALog.m356e("anet.MTUDetector", "MTU detect result", null, "mtu", Integer.valueOf(i), TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, Integer.valueOf(successCnt), "timeoutCount", Integer.valueOf(i2));
        MtuDetectStat mtuDetectStat = new MtuDetectStat();
        mtuDetectStat.mtu = i;
        mtuDetectStat.f139ip = str;
        mtuDetectStat.pingSuccessCount = successCnt;
        mtuDetectStat.pingTimeoutCount = i2;
        mtuDetectStat.rtt = sb.toString();
        mtuDetectStat.errCode = pingResponse.getErrcode();
        AppMonitor.getInstance().commitStat(mtuDetectStat);
        return successCnt > i2;
    }

    public int getAvailableMTU() {
        Integer num = availableMtu.get(NetworkStatusHelper.getUniqueId(NetworkStatusHelper.getStatus()));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
