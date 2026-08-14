package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.assist.ICapability;
import anet.channel.assist.ISysNetworkCapability;
import anet.channel.assist.NetworkAssist;
import anet.channel.statist.NetworkDiagnosticStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.services.core.AMapException;
import com.anythink.core.common.p120g.C4598c;
import com.network.diagnosis.INetworkDiagnosisCenter;
import com.network.diagnosis.NetworkDiagnosis;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import org.android.netutil.NetUtils;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONException;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionDetector {
    public String accsCurrentIp;
    public String cdnCurrentIp;
    public long exceptionDetectExpiredTime;
    public String mtopCurrentIp;
    public int availableMTU = 0;
    public LimitedQueue<Pair<String, Integer>> recentRequestHistory = new LimitedQueue<>(10);

    public void register() {
        NetworkStatusHelper.addStatusChangeListener(new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.detect.ExceptionDetector.1
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
                ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.detect.ExceptionDetector.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ExceptionDetector.this.recentRequestHistory.clear();
                        ExceptionDetector.this.exceptionDetectExpiredTime = 0L;
                        ExceptionDetector.this.availableMTU = 0;
                    }
                });
            }
        });
    }

    public void commitDetect(final RequestStatistic requestStatistic) {
        if (!AwcnConfig.isNetworkDetectEnable()) {
            ALog.m357i("anet.ExceptionDetector", "exception detect closed.", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitDetectTask(new Runnable() { // from class: anet.channel.detect.ExceptionDetector.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        RequestStatistic requestStatistic2 = requestStatistic;
                        if (requestStatistic2 == null) {
                            return;
                        }
                        if (!TextUtils.isEmpty(requestStatistic2.f142ip) && requestStatistic.ret == 0) {
                            if (MtopUnitStrategy.GUIDE_ONLINE_DOMAIN.equalsIgnoreCase(requestStatistic.host)) {
                                ExceptionDetector.this.mtopCurrentIp = requestStatistic.f142ip;
                            } else if ("msgacs.m.taobao.com".equalsIgnoreCase(requestStatistic.host)) {
                                ExceptionDetector.this.accsCurrentIp = requestStatistic.f142ip;
                            } else if ("gw.alicdn.com".equalsIgnoreCase(requestStatistic.host)) {
                                ExceptionDetector.this.cdnCurrentIp = requestStatistic.f142ip;
                            }
                        }
                        if (!TextUtils.isEmpty(requestStatistic.url)) {
                            ExceptionDetector.this.recentRequestHistory.add(Pair.create(requestStatistic.url, Integer.valueOf(requestStatistic.statusCode)));
                        }
                        if (ExceptionDetector.this.isNeedExceptionDetect()) {
                            ExceptionDetector.this.exceptionDetectTask();
                            ICapability capability = NetworkAssist.getAssistManager().getCapability(3);
                            if (capability == null || !capability.isEnable()) {
                                return;
                            }
                            ((ISysNetworkCapability) capability).syncAppState(true);
                        }
                    } catch (Throwable th) {
                        ALog.m355e("anet.ExceptionDetector", "network detect fail.", null, th, new Object[0]);
                    }
                }
            });
        }
    }

    public final JSONObject getNetworkInfoJson(NetworkStatusHelper.NetworkStatus networkStatus) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", (Object) networkStatus.getType());
        jSONObject.put("subType", (Object) NetworkStatusHelper.getNetworkSubType());
        if (networkStatus != NetworkStatusHelper.NetworkStatus.NO) {
            if (networkStatus.isMobile()) {
                jSONObject.put("apn", (Object) NetworkStatusHelper.getApn());
                jSONObject.put("carrier", (Object) NetworkStatusHelper.getCarrier());
            } else {
                jSONObject.put("bssid", (Object) NetworkStatusHelper.getWifiBSSID());
                jSONObject.put("ssid", (Object) NetworkStatusHelper.getWifiSSID());
            }
            jSONObject.put(AtomString.ATOM_proxy, (Object) NetworkStatusHelper.getProxyType());
            jSONObject.put("ipStack", (Object) Integer.valueOf(Inet64Util.getStackType()));
        }
        return jSONObject;
    }

    public final JSONObject getLocalNetworkDetectJson(NetworkStatusHelper.NetworkStatus networkStatus) {
        String defaultGateway = networkStatus.isWifi() ? NetUtils.getDefaultGateway("114.114.114.114") : NetUtils.getPreferNextHop("114.114.114.114", 2);
        Future<PingResponse> futureLaunch = !TextUtils.isEmpty(defaultGateway) ? new PingTask(defaultGateway, 1000, 3, 0, 0).launch() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("nextHop", (Object) defaultGateway);
        jSONObject.put(Pinger.PING_REQUEST, (Object) getPingResponse(1, futureLaunch));
        return jSONObject;
    }

    public final JSONObject getBizDetectJson() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Pair<String, Integer> pair : this.recentRequestHistory) {
            jSONObject2.put((String) pair.first, pair.second);
        }
        jSONObject.put("bizDetect", (Object) jSONObject2);
        return jSONObject;
    }

    public final JSONObject exceptionDetectTask() throws JSONException {
        ALog.m356e("anet.ExceptionDetector", "[network_diagnosis_auto]start.", null, new Object[0]);
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        JSONObject jSONObject = new JSONObject();
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        jSONObject.put("networkInfo", (Object) getNetworkInfoJson(status));
        jSONObject.put("localDetect", (Object) getLocalNetworkDetectJson(status));
        DetectInfo detectInfoBuildPingInfo = buildPingInfo(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN, this.mtopCurrentIp);
        DetectInfo detectInfoBuildPingInfo2 = buildPingInfo("gw.alicdn.com", this.cdnCurrentIp);
        DetectInfo detectInfoBuildPingInfo3 = buildPingInfo("msgacs.m.taobao.com", this.accsCurrentIp);
        JSONArray jSONArray = new JSONArray();
        jSONArray.add(getPingResult(detectInfoBuildPingInfo));
        jSONArray.add(getPingResult(detectInfoBuildPingInfo2));
        jSONArray.add(getPingResult(detectInfoBuildPingInfo3));
        jSONObject.put("internetDetect", (Object) jSONArray);
        jSONObject.put("bizDetect", (Object) getBizDetectJson());
        ALog.m356e("anet.ExceptionDetector", "[network_diagnosis_auto]finish.", null, "result", jSONObject.toString());
        AppMonitor.getInstance().commitStat(new NetworkDiagnosticStat(2));
        INetworkDiagnosisCenter iNetworkDiagnosisCenter = NetworkDiagnosis.get();
        if (iNetworkDiagnosisCenter == null) {
            return jSONObject;
        }
        iNetworkDiagnosisCenter.getUserTypeDetector();
        throw null;
    }

    public final boolean isNeedExceptionDetect() {
        if (this.recentRequestHistory.size() != 10) {
            return false;
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.NO) {
            ALog.m356e("anet.ExceptionDetector", "no network", null, new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.exceptionDetectExpiredTime) {
            return false;
        }
        Iterator<Pair<String, Integer>> it = this.recentRequestHistory.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next().second).intValue();
            if (iIntValue == -202 || iIntValue == -400 || iIntValue == -401 || iIntValue == -405 || iIntValue == -406) {
                i++;
            }
        }
        boolean z = i * 2 > 10;
        if (z) {
            this.exceptionDetectExpiredTime = jCurrentTimeMillis + C4598c.f12292a;
        }
        return z;
    }

    public final ArrayList<String> traceRoute(String str, int i) {
        PingResponse pingResponse;
        ArrayList<String> arrayList = new ArrayList<>();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        int i2 = 0;
        while (i2 < i) {
            i2++;
            try {
                pingResponse = new PingTask(str, 0, 1, 0, i2).launch().get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            StringBuilder sb = new StringBuilder();
            if (pingResponse != null) {
                String lastHopIPStr = pingResponse.getLastHopIPStr();
                double d = pingResponse.getResults()[0].rtt;
                int errcode = pingResponse.getErrcode();
                if (TextUtils.isEmpty(lastHopIPStr)) {
                    lastHopIPStr = AtomString.ATOM__star_;
                }
                sb.append("hop=");
                sb.append(lastHopIPStr);
                sb.append(",rtt=");
                sb.append(d);
                sb.append(",errCode=");
                sb.append(errcode);
            }
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public final DetectInfo buildPingInfo(String str, String str2) {
        DetectInfo detectInfo = new DetectInfo();
        detectInfo.host = str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            detectInfo.localIp = InetAddress.getByName(str).getHostAddress();
            detectInfo.dnsTime = System.currentTimeMillis() - jCurrentTimeMillis;
        } catch (UnknownHostException unused) {
        }
        if (!TextUtils.isEmpty(str2)) {
            detectInfo.currentIp = str2;
        } else {
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str);
            if (connStrategyListByHost != null && !connStrategyListByHost.isEmpty()) {
                detectInfo.currentIp = connStrategyListByHost.get(0).getIp();
            }
        }
        String str3 = !TextUtils.isEmpty(detectInfo.currentIp) ? detectInfo.currentIp : detectInfo.localIp;
        if (!TextUtils.isEmpty(str3)) {
            String str4 = str3;
            detectInfo.defaultFuture = new PingTask(str4, 1000, 3, 0, 0).launch();
            detectInfo.mtu1000Future = new PingTask(str4, 1000, 3, 972, 0).launch();
            detectInfo.mtu1200Future = new PingTask(str4, 1000, 3, 1172, 0).launch();
            detectInfo.mtu1460Future = new PingTask(str4, 1000, 3, 1432, 0).launch();
        }
        return detectInfo;
    }

    public final JSONObject getPingResult(DetectInfo detectInfo) {
        JSONObject jSONObject = new JSONObject();
        if (detectInfo != null && detectInfo.defaultFuture != null) {
            jSONObject.put("host", (Object) detectInfo.host);
            jSONObject.put("currentIp", (Object) detectInfo.currentIp);
            jSONObject.put("localIp", (Object) detectInfo.localIp);
            jSONObject.put("dnsTime", (Object) Long.valueOf(detectInfo.dnsTime));
            jSONObject.put(Pinger.PING_REQUEST, (Object) getPingResponse(1, detectInfo.defaultFuture));
            jSONObject.put("MTU1000", (Object) getPingResponse(2, detectInfo.mtu1000Future));
            jSONObject.put("MTU1200", (Object) getPingResponse(3, detectInfo.mtu1200Future));
            jSONObject.put("MTU1460", (Object) getPingResponse(4, detectInfo.mtu1460Future));
            if (MtopUnitStrategy.GUIDE_ONLINE_DOMAIN.equals(detectInfo.host)) {
                ArrayList<String> arrayListTraceRoute = traceRoute(!TextUtils.isEmpty(detectInfo.currentIp) ? detectInfo.currentIp : detectInfo.localIp, 5);
                JSONObject jSONObject2 = new JSONObject();
                int i = 0;
                while (i < arrayListTraceRoute.size()) {
                    int i2 = i + 1;
                    jSONObject2.put(String.valueOf(i2), (Object) arrayListTraceRoute.get(i));
                    i = i2;
                }
                jSONObject.put("traceRoute", (Object) jSONObject2);
            }
        }
        return jSONObject;
    }

    public final JSONObject getPingResponse(int i, Future<PingResponse> future) {
        PingResponse pingResponse;
        JSONObject jSONObject = new JSONObject();
        if (future == null) {
            return jSONObject;
        }
        try {
            pingResponse = future.get();
        } catch (Exception unused) {
            pingResponse = null;
        }
        if (pingResponse == null) {
            return jSONObject;
        }
        jSONObject.put(TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(pingResponse.getErrcode()));
        int successCnt = pingResponse.getSuccessCnt();
        if (successCnt > 0) {
            if (i == 2) {
                this.availableMTU = Math.max(this.availableMTU, 1000);
            } else if (i == 3) {
                this.availableMTU = Math.max(this.availableMTU, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
            } else if (i == 4) {
                this.availableMTU = Math.max(this.availableMTU, 1460);
            }
        }
        jSONObject.put("successCnt", Integer.valueOf(successCnt));
        JSONArray jSONArray = new JSONArray();
        for (PingEntry pingEntry : pingResponse.getResults()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("seq", (Object) Integer.valueOf(pingEntry.seq));
            jSONObject2.put("hop", (Object) Integer.valueOf(pingEntry.hop));
            jSONObject2.put("rtt", (Object) Double.valueOf(pingEntry.rtt));
            jSONArray.add(jSONObject2);
        }
        jSONObject.put("pingCnt", Integer.valueOf(jSONArray.size()));
        jSONObject.put("response", (Object) jSONArray);
        return jSONObject;
    }

    public class DetectInfo {
        public String currentIp;
        public Future<PingResponse> defaultFuture;
        public long dnsTime;
        public String host;
        public String localIp;
        public Future<PingResponse> mtu1000Future;
        public Future<PingResponse> mtu1200Future;
        public Future<PingResponse> mtu1460Future;

        public DetectInfo() {
        }
    }

    public int getAvailableMTU() {
        return this.availableMTU;
    }
}
