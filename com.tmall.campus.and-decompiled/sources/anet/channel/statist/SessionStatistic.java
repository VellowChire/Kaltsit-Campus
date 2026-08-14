package anet.channel.statist;

import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.entity.ConnInfo;
import anet.channel.monitor.BandWidthSampler;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.strategy.IConnStrategy;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import anet.channel.util.Utils;
import com.amap.api.maps.model.WeightedLatLng;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "session")
public class SessionStatistic extends StatObject {

    @Measure
    public long ackTime;

    @Measure(max = 15000.0d)
    public long authTime;

    @Measure
    public long cfRCount;

    @Dimension
    public String closeReason;

    @Dimension
    public int congControlKind;

    @Measure
    public long connRecvSize;

    @Measure
    public long connSendSize;

    @Dimension
    public String connectInfo;

    @Measure(max = 15000.0d, name = "connTime")
    public long connectionTime;

    @Dimension(name = "protocolType")
    public String conntype;

    @Dimension
    public String dcid;

    @Dimension
    public long errorCode;

    @Measure
    public int fecSendCount;

    @Measure
    public int handshakeStat;

    @Dimension
    public String harmonyVersion;

    @Dimension
    public String host;

    @Measure
    public long inceptCount;

    /* JADX INFO: renamed from: ip */
    @Dimension
    public String f144ip;

    @Dimension
    public int ipRefer;

    @Dimension
    public int ipStackType;

    @Dimension
    public int ipType;

    @Dimension
    public boolean isBackground;

    @Dimension
    public String isBg;

    @Dimension
    public boolean isComplex;

    @Dimension
    public boolean isComplexEnable;

    @Dimension
    public int isHarmonyOS;

    @Dimension
    public int isHitTicket;

    @Dimension
    public long isKL;

    @Dimension
    public boolean isTicketStore;

    @Dimension
    public boolean isTunnel;

    @Measure
    public int lastPingInterval;

    @Measure
    public double lossRate;
    public int maxRetryTime;

    @Dimension
    public String mpquicPathInfo;

    @Measure
    public double mpquicRecvWeight;

    @Measure
    public double mpquicSendWeight;

    @Dimension
    public int mpquicStatus;

    @Dimension
    public int mss;

    @Dimension
    public int netSpeed;

    @Dimension
    public String netType;

    @Measure
    public long pRate;

    @Dimension
    public int port;

    @Measure
    public long ppkgCount;

    @Measure
    public int pubkeyRetry;

    @Measure
    public long recvSizeCount;

    @Measure
    public long reliableChannelCount;

    @Dimension
    public int ret;

    @Measure
    public double retransmissionRate;

    @Dimension
    public long retryTimes;

    @Measure
    public int rtoCount;

    @Dimension
    public String scid;

    @Dimension
    public int sdkv;

    @Measure
    public long sendSizeCount;

    @Measure
    public long srtt;

    @Measure(max = 15000.0d)
    public long sslCalTime;

    @Measure(max = 15000.0d)
    public long sslTime;

    @Measure
    public double standbyPathWeight;

    @Measure
    public int ticketSize;

    @Dimension
    public long ticketTime;

    @Measure
    public int tlpCount;

    @Dimension
    public String tunnelInfo;

    @Measure
    public long unreliableChannelCount;

    @Dimension
    public int xqc0RttStatus;

    @Dimension
    public String xqcConnEnv;

    @Dimension
    public int isProxy = 0;

    @Dimension
    public JSONObject extra = null;

    @Dimension
    public int selectSessionType = 0;

    @Dimension
    public int mpquicOpened = 0;

    @Dimension
    public int forceCellular = 0;

    @Dimension
    public int multiNetworkStatus = 0;

    @Dimension
    public boolean isMPQuic = false;

    @Measure(max = 86400.0d)
    public long liveTime = 0;

    @Measure(constantValue = WeightedLatLng.DEFAULT_INTENSITY)
    public long requestCount = 1;

    @Measure(constantValue = 0.0d)
    public long stdRCount = 1;

    @Measure
    public long sinceInitTime = -1;

    @Measure
    public long bgForbiddenTime = 0;
    public boolean isCommitted = false;
    public boolean isReported = true;

    public SessionStatistic(ConnInfo connInfo) {
        this.ipRefer = 0;
        this.ipType = 1;
        this.isHarmonyOS = 0;
        if (connInfo == null) {
            return;
        }
        this.f144ip = connInfo.getIp();
        this.port = connInfo.getPort();
        IConnStrategy iConnStrategy = connInfo.strategy;
        if (iConnStrategy != null) {
            this.ipRefer = iConnStrategy.getIpSource();
            this.ipType = connInfo.strategy.getIpType();
        }
        this.pRate = connInfo.getHeartbeat();
        this.conntype = connInfo.getConnType().toString();
        this.retryTimes = connInfo.retryTime;
        this.maxRetryTime = connInfo.maxRetryTime;
        int iDetectHttp3Status = Http3ConnectionDetector.detectHttp3Status();
        this.xqcConnEnv = "Orange=" + AwcnConfig.isHttp3Enable() + "-Detect=" + iDetectHttp3Status + "-AB=" + AwcnConfig.isDetectCenterEnable() + "-Ready=" + Http3ConnectionDetector.isQuicReady();
        this.isBg = GlobalAppRuntimeInfo.isAppBackground() ? "bg" : "fg";
        this.ipStackType = Inet64Util.getStackType();
        this.netSpeed = BandWidthSampler.getInstance().getNetworkSpeed();
        this.isComplexEnable = AwcnConfig.isComplexConnectEnable();
        this.isTicketStore = AwcnConfig.isTicketStoreUpgrade();
        if (Utils.isHarmonyOS()) {
            this.isHarmonyOS = 1;
            this.harmonyVersion = Utils.getHarmonyVersion();
        }
    }

    @Override // anet.channel.statist.StatObject
    public boolean beforeCommit() {
        if (this.ret == 0 && this.retryTimes != this.maxRetryTime) {
            if (ALog.isPrintLog(1)) {
                ALog.m354d("SessionStat no need commit", null, "retry:", Long.valueOf(this.retryTimes), "maxRetryTime", Integer.valueOf(this.maxRetryTime), "errorCode", Long.valueOf(this.errorCode));
            }
            return false;
        }
        if (this.isCommitted) {
            return false;
        }
        this.isCommitted = true;
        return true;
    }

    public AlarmObject getAlarmObject() {
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = "connect_succ_rate";
        boolean z = this.ret != 0;
        alarmObject.isSuccess = z;
        if (z) {
            alarmObject.arg = this.closeReason;
        } else {
            alarmObject.errorCode = String.valueOf(this.errorCode);
        }
        return alarmObject;
    }

    public void putExtra(String str, Object obj) {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
