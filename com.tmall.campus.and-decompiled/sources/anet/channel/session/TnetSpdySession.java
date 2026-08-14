package anet.channel.session;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.Config;
import anet.channel.CustomDataFrameCb;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.SessionInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.assist.ICapability;
import anet.channel.assist.ISocketBoostCapability;
import anet.channel.assist.NetworkAssist;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.ByteArrayPool;
import anet.channel.detect.NetworkDetector;
import anet.channel.encode.EncodingHelper;
import anet.channel.encode.ZstdDictHelper;
import anet.channel.encode.ZstdResponseHelper;
import anet.channel.entity.ConnInfo;
import anet.channel.entity.Event;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.heartbeat.HeartbeatManager;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.heartbeat.SelfKillHeartbeatImpl;
import anet.channel.monitor.SRttMonitor;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.request.TnetCancelable;
import anet.channel.security.ISecurity;
import anet.channel.security.SecurityHelper;
import anet.channel.statist.CustomFrameStat;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SessionMonitor;
import anet.channel.statist.SessionStatistic;
import anet.channel.statist.ZstdErrorStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.DispatchZstdDictEvent;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.Inet64Util;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.android.taobao.zstd.ZstdStreamInflater;
import com.android.taobao.zstd.dict.ZstdDecompressDict;
import com.luck.picture.lib.config.PictureMimeType;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1574uc.webview.base.cyclone.ZipError;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.login4android.qrcode.result.Result;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.network.util.Constants;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.StrategyInfo;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import org.json.JSONObject;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: loaded from: classes.dex */
public class TnetSpdySession extends Session implements SessionCb, SessionExtraCb {
    public static Map<String, SessionSslTicket> mSslTicketMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: sp */
    public static SharedPreferences f128sp = null;
    public IAuth auth;
    public CustomDataFrameCb dataFrameCb;
    public AtomicBoolean eagainStatus;
    public int errorCode;
    public boolean forceCellular;
    public IHeartbeat heartbeat;
    public ISecurity iSecurity;
    public boolean isAccs;
    public boolean isQuicTry0RTT;
    public volatile boolean isRequestSuccess;
    public boolean isSecondRefreshEnable;
    public boolean isSslSpOptEnable;
    public boolean isUseMPQuic;
    public SpdyAgent mAgent;
    public String mAppkey;
    public Config mConfig;
    public long mConnectedTime;
    public volatile boolean mHasUnrevPing;
    public long mLastPingTime;
    public SpdySession mSession;
    public int requestTimeoutCount;
    public String tnetExternStatMsg;
    public int tnetPublicKey;
    public JSONObject tunnelInfo;
    public List<WaitingFrameData> waitingFrameDataList;

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i) {
    }

    public static /* synthetic */ int access$1504(TnetSpdySession tnetSpdySession) {
        int i = tnetSpdySession.requestTimeoutCount + 1;
        tnetSpdySession.requestTimeoutCount = i;
        return i;
    }

    public static class SessionSslTicket {
        public String secretKey;
        public String ticket;

        public SessionSslTicket(String str, String str2) {
            this.ticket = str2;
            this.secretKey = str;
        }
    }

    public TnetSpdySession(Context context, ConnInfo connInfo) {
        super(context, connInfo);
        this.mHasUnrevPing = false;
        this.mConnectedTime = 0L;
        this.requestTimeoutCount = 0;
        this.forceCellular = false;
        this.tnetPublicKey = -1;
        this.dataFrameCb = null;
        this.heartbeat = null;
        this.auth = null;
        this.mAppkey = null;
        this.iSecurity = null;
        this.isAccs = false;
        this.isRequestSuccess = false;
        this.isUseMPQuic = false;
        this.waitingFrameDataList = new ArrayList();
        this.eagainStatus = new AtomicBoolean(false);
        this.errorCode = -1;
        this.tnetExternStatMsg = null;
        this.mConfig = null;
        this.isSecondRefreshEnable = false;
        this.isSslSpOptEnable = false;
    }

    @Override // anet.channel.Session
    public void setForceCellular(boolean z) {
        this.forceCellular = z;
    }

    @Override // anet.channel.Session
    public boolean getForceCellular() {
        return this.forceCellular;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getTnetExternStatMsg() {
        return this.tnetExternStatMsg;
    }

    public void initConfig(Config config) {
        if (config == null) {
            ALog.m356e("awcn.TnetSpdySession", "[initConfig] initConfig, config is null!", this.mSeq, new Object[0]);
            return;
        }
        this.mAppkey = config.getAppkey();
        boolean z = AwcnConfig.isTnetLazyLoadSecEnable() || "orange-dc.m.taobao.com".equalsIgnoreCase(this.mRealHost);
        this.isSecondRefreshEnable = z;
        if (z) {
            this.mConfig = config;
            boolean zIsSslSpOptEnable = AwcnConfig.isSslSpOptEnable();
            this.isSslSpOptEnable = zIsSslSpOptEnable;
            ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] initConfig, lazyLoadTnetSec true", this.mSeq, "isSslSpOptEnable", Boolean.valueOf(zIsSslSpOptEnable));
            return;
        }
        this.iSecurity = config.getSecurity();
        ALog.m356e("awcn.TnetSpdySession", "[initConfig] initConfig, lazyLoadTnetSec false!", this.mSeq, new Object[0]);
    }

    public void initSessionInfo(SessionInfo sessionInfo) {
        if (sessionInfo != null) {
            this.dataFrameCb = sessionInfo.customDataFrameCb;
            this.auth = sessionInfo.auth;
            if (sessionInfo.isKeepAlive) {
                this.mSessionStat.isKL = 1L;
                this.autoReCreate = true;
                IHeartbeat iHeartbeat = sessionInfo.heartbeat;
                this.heartbeat = iHeartbeat;
                boolean z = sessionInfo.isAccs;
                this.isAccs = z;
                if (iHeartbeat == null) {
                    if (z && !AwcnConfig.isAccsSessionCreateForbiddenInBg()) {
                        this.heartbeat = HeartbeatManager.getDefaultBackgroundAccsHeartbeat();
                    } else {
                        this.heartbeat = HeartbeatManager.getDefaultHeartbeat();
                    }
                }
            }
        }
        if (this.heartbeat == null) {
            this.heartbeat = new SelfKillHeartbeatImpl();
        }
    }

    public void setTnetPublicKey(int i) {
        this.tnetPublicKey = i;
    }

    @Override // anet.channel.Session
    public Cancelable request(Request request, RequestCb requestCb) {
        SpdyRequest spdyRequest;
        boolean zEquals;
        TnetCancelable tnetCancelable = TnetCancelable.NULL;
        RequestStatistic requestStatistic = request != null ? request.f126rs : new RequestStatistic(this.mRealHost, null);
        if (!this.forceCellular) {
            requestStatistic.setConnType(this.mConnType);
        }
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.setIPAndPort(this.mConnectIp, this.mPort);
        requestStatistic.ipRefer = this.mConnStrategy.getIpSource();
        requestStatistic.ipType = this.mConnStrategy.getIpType();
        requestStatistic.unit = this.unit;
        if (this.mConnType.isHTTP3()) {
            requestStatistic.cid = this.mSessionStat.scid + "|" + this.mSessionStat.dcid;
            requestStatistic.isTunnel = this.isTunnel;
        }
        SessionStatistic sessionStatistic = this.mSessionStat;
        requestStatistic.xqcConnEnv = sessionStatistic.xqcConnEnv;
        requestStatistic.isComplex = sessionStatistic.isComplex;
        requestStatistic.forceCellular = sessionStatistic.forceCellular;
        if (request == null || requestCb == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), requestStatistic);
            }
            return tnetCancelable;
        }
        try {
            if (this.mSession == null || (this.mStatus != 0 && this.mStatus != 4)) {
                ALog.m356e("awcn.TnetSpdySession", "send request status invalid.", this.mSeq, "spdySession", this.mSession, "status", Integer.valueOf(this.mStatus), " bizReqId", request.f126rs.bizReqId);
                requestCb.onFinish(-301, ErrorConstant.getErrMsg(-301), request.f126rs);
                return tnetCancelable;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (this.mIpToHost) {
                request.setDnsOptimize(this.mIp, this.mPort);
            }
            request.setUrlScheme(this.mConnType.isSSL());
            URL url = request.getUrl();
            if (ALog.isPrintLog(2)) {
                ALog.m357i("awcn.TnetSpdySession", "", request.getSeq(), "request URL", url.toString(), " bizReqId", request.f126rs.bizReqId);
                ALog.m357i("awcn.TnetSpdySession", "", request.getSeq(), "request Method", request.getMethod(), " bizReqId", request.f126rs.bizReqId);
                ALog.m357i("awcn.TnetSpdySession", "", request.getSeq(), "request headers", request.getHeaders(), " bizReqId", request.f126rs.bizReqId);
            }
            if (TextUtils.isEmpty(this.mProxyIp) || this.mProxyPort <= 0) {
                spdyRequest = new SpdyRequest(url, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout());
            } else {
                spdyRequest = new SpdyRequest(url, url.getHost(), url.getPort(), this.mProxyIp, this.mProxyPort, request.getMethod(), RequestPriority.DEFAULT_PRIORITY, -1, request.getConnectTimeout(), 0);
            }
            spdyRequest.setRequestRdTimeoutMs(request.getReadTimeout());
            Map<String, String> headers = request.getHeaders();
            if (!headers.containsKey("Host")) {
                spdyRequest.addHeaders(headers);
                spdyRequest.addHeader(":host", this.mIpToHost ? this.mIp : request.getHost());
            } else {
                headers = new HashMap<>(request.getHeaders());
                String strRemove = headers.remove("Host");
                if (this.mIpToHost) {
                    strRemove = this.mIp;
                }
                headers.put(":host", strRemove);
                spdyRequest.addHeaders(headers);
            }
            if (request.recvRateBpsLimit > 0) {
                ALog.m356e("awcn.TnetSpdySession", "[RemoteFeatureQoS] setRequestRecvRateBps: " + request.recvRateBpsLimit, request.getSeq(), " bizReqId", request.f126rs.bizReqId);
                spdyRequest.setRequestRecvRateBps(request.recvRateBpsLimit);
            }
            if (AwcnConfig.isReqFecSizeOptEnable()) {
                int reqDownFecSize = AwcnConfig.getReqDownFecSize(request.getUrlString(), request.getSeq());
                spdyRequest.setRequestFecSize(reqDownFecSize);
                int reqUpFecSize = AwcnConfig.getReqUpFecSize(request.getUrlString(), request.getSeq());
                spdyRequest.setRequestFecUpSize(reqUpFecSize);
                ALog.m356e("awcn.TnetSpdySession", "[fec] setRequestFecSize: down=" + reqDownFecSize + " ,up=" + reqUpFecSize, request.getSeq(), " url", request.getUrlString());
            }
            String path = request.getUrl().getPath();
            if (path != null && path.endsWith(PictureMimeType.MP4)) {
                String bizId = request.getBizId();
                String str = headers.get("x-preload");
                if (str != null || bizId != null) {
                    boolean zIsQosHostWhiteList = AwcnConfig.isQosHostWhiteList(request.getHost());
                    boolean z = zIsQosHostWhiteList ? AwcnConfig.isQoSRecvWndABSwitch : false;
                    if (z) {
                        zEquals = str != null ? str.equals("true") : false;
                        if (!zEquals && bizId != null) {
                            zEquals = AwcnConfig.isQosBizWhiteList(bizId);
                        }
                    } else {
                        zEquals = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(zIsQosHostWhiteList ? "1-" : "0-");
                    sb.append(z ? "1-" : "0-");
                    sb.append(zEquals ? "1" : "0");
                    requestStatistic.envinfo4QoS = sb.toString();
                    ALog.m356e("awcn.TnetSpdySession", "[QoS] domain= " + this.mHost + ", envinfo4QoS=" + ((Object) sb), this.mSeq, " bizReqId", request.f126rs.bizReqId);
                    if (zEquals) {
                        int qoSRecvSpeed = AwcnConfig.getQoSRecvSpeed();
                        ALog.m356e("awcn.TnetSpdySession", "[QoS] setRequestRecvRateBps = " + qoSRecvSpeed, this.mSeq, " bizReqId", request.f126rs.bizReqId);
                        spdyRequest.setRequestRecvRateBps(qoSRecvSpeed);
                    }
                }
            }
            SpdyDataProvider spdyDataProvider = new SpdyDataProvider(request.getBodyBytes());
            request.f126rs.sendStart = System.currentTimeMillis();
            RequestStatistic requestStatistic2 = request.f126rs;
            requestStatistic2.requestTime = requestStatistic2.sendStart - jCurrentTimeMillis2;
            AnalysisFactory.getV3Instance().log(request.f126rs.span, "netReqSendStart", "type=TnetSpdySession");
            RequestStatistic requestStatistic3 = request.f126rs;
            requestStatistic3.processTime = requestStatistic3.sendStart - request.f126rs.start;
            int iSubmitRequest = this.mSession.submitRequest(spdyRequest, spdyDataProvider, this, new RequestCallback(request, requestCb));
            if (ALog.isPrintLog(1)) {
                ALog.m354d("awcn.TnetSpdySession", "", request.getSeq(), "streamId", Integer.valueOf(iSubmitRequest), " bizReqId", request.f126rs.bizReqId);
            }
            TnetCancelable tnetCancelable2 = new TnetCancelable(this.mSession, iSubmitRequest, request.getSeq());
            try {
                SessionStatistic sessionStatistic2 = this.mSessionStat;
                sessionStatistic2.requestCount++;
                sessionStatistic2.stdRCount++;
                this.mLastPingTime = System.currentTimeMillis();
                IHeartbeat iHeartbeat = this.heartbeat;
                if (iHeartbeat != null) {
                    iHeartbeat.reSchedule();
                }
                return tnetCancelable2;
            } catch (SpdyErrorException e) {
                e = e;
                tnetCancelable = tnetCancelable2;
                if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                    ALog.m356e("awcn.TnetSpdySession", "Send request on closed session!!!", this.mSeq, " bizReqId", request.f126rs.bizReqId);
                    notifyStatus(6, new Event(2));
                }
                requestCb.onFinish(-300, ErrorConstant.formatMsg(-300, String.valueOf(e.SpdyErrorGetCode())), requestStatistic);
                return tnetCancelable;
            } catch (Exception e2) {
                e = e2;
                tnetCancelable = tnetCancelable2;
                ALog.m355e("awcn.TnetSpdySession", "send request error.", this.mSeq, e, " bizReqId", request.f126rs.bizReqId);
                requestCb.onFinish(-101, ErrorConstant.getErrMsg(-101), requestStatistic);
                return tnetCancelable;
            }
        } catch (SpdyErrorException e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
        }
    }

    @Override // anet.channel.Session
    public void sendCustomFrame(int i, byte[] bArr, int i2) throws Throwable {
        sendCustomFrame(i, bArr, i2, 1, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x020c A[Catch: all -> 0x0168, TryCatch #5 {all -> 0x0168, blocks: (B:66:0x014f, B:68:0x0164, B:95:0x01d2, B:99:0x01f1, B:101:0x020c, B:103:0x0212, B:110:0x0254, B:114:0x0276, B:65:0x014c, B:83:0x0184, B:85:0x01a4), top: B:126:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0276 A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #5 {all -> 0x0168, blocks: (B:66:0x014f, B:68:0x0164, B:95:0x01d2, B:99:0x01f1, B:101:0x020c, B:103:0x0212, B:110:0x0254, B:114:0x0276, B:65:0x014c, B:83:0x0184, B:85:0x01a4), top: B:126:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0184 A[Catch: all -> 0x0168, Exception -> 0x016b, SpdyErrorException -> 0x016d, TRY_LEAVE, TryCatch #5 {all -> 0x0168, blocks: (B:66:0x014f, B:68:0x0164, B:95:0x01d2, B:99:0x01f1, B:101:0x020c, B:103:0x0212, B:110:0x0254, B:114:0x0276, B:65:0x014c, B:83:0x0184, B:85:0x01a4), top: B:126:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf A[PHI: r2
  0x01bf: PHI (r2v13 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String), (r2v15 java.lang.String) binds: [B:97:0x01ee, B:116:0x0288, B:87:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c2 A[PHI: r2 r9
  0x01c2: PHI (r2v11 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String), (r2v15 java.lang.String) binds: [B:97:0x01ee, B:116:0x0288, B:87:0x01bd] A[DONT_GENERATE, DONT_INLINE]
  0x01c2: PHI (r9v6 ??) = (r9v33 ??), (r9v34 ??), (r9v35 ??) binds: [B:97:0x01ee, B:116:0x0288, B:87:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v14, types: [anet.channel.appmonitor.IAppMonitor] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [anet.channel.appmonitor.IAppMonitor] */
    /* JADX WARN: Type inference failed for: r0v58, types: [anet.channel.appmonitor.IAppMonitor] */
    /* JADX WARN: Type inference failed for: r0v8, types: [anet.channel.appmonitor.IAppMonitor] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [anet.channel.statist.StatObject] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [anet.channel.statist.CustomFrameStat] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v4, types: [anet.channel.statist.CustomFrameStat, anet.channel.statist.StatObject] */
    /* JADX WARN: Type inference failed for: r11v5, types: [anet.channel.statist.CustomFrameStat, anet.channel.statist.StatObject] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r20v0, types: [anet.channel.Session, anet.channel.session.TnetSpdySession] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendCustomFrame(int i, byte[] bArr, int i2, int i3, int i4) throws Throwable {
        ?? r11;
        ?? r9;
        int i5;
        int i6;
        ?? r1;
        ?? r13;
        int i7;
        String str;
        int iSpdyErrorGetCode;
        ?? r92;
        long length;
        CustomFrameStat customFrameStat;
        Object obj;
        byte[] bArr2;
        char c;
        CustomFrameStat customFrameStat2;
        Object obj2;
        byte[] bArr3;
        char c2;
        CustomFrameStat customFrameStat3;
        Object obj3;
        byte[] bArr4;
        SpdySession.QosLevel qosLevel;
        if (this.eagainStatus.get()) {
            ALog.m356e("awcn.TnetSpdySession", "[sendCustomFrame]add waiting frame data.", this.mSeq, "frameDataId", Integer.valueOf(i));
            addWaitingFrameData(new WaitingFrameData(i, bArr, i2, i3, i4));
            return;
        }
        CustomFrameStat customFrameStat4 = new CustomFrameStat();
        customFrameStat4.host = this.mRealHost;
        customFrameStat4.isAccs = this.isAccs;
        customFrameStat4.connType = this.mConnType.toString();
        ?? r12 = 2;
        r12 = 2;
        ?? r132 = 1;
        r132 = 1;
        String str2 = null;
        try {
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                    AppMonitor.getInstance().commitStat(customFrameStat4);
                    commitFlow(this.mHost, bArr == null ? 0L : bArr.length, 0L);
                    throw th;
                }
            } catch (SpdyErrorException e) {
                e = e;
                i7 = 2;
                r11 = customFrameStat4;
                r9 = bArr;
                i5 = i;
                i6 = 0;
                r1 = 1;
                str2 = "awcn.TnetSpdySession";
                r13 = "sendCustomFrame error";
            } catch (Exception e2) {
                e = e2;
                r11 = customFrameStat4;
                r9 = bArr;
                i5 = i;
                i6 = 0;
                r1 = 1;
                str2 = "awcn.TnetSpdySession";
                r13 = "sendCustomFrame error";
            }
            if (this.dataFrameCb == null) {
                ALog.m356e("awcn.TnetSpdySession", "sendCustomFrame error dataFrameCb is null", this.mSeq, new Object[0]);
                customFrameStat4.errCode = -1;
                AppMonitor.getInstance().commitStat(customFrameStat4);
                commitFlow(this.mHost, bArr == null ? 0L : bArr.length, 0L);
                return;
            }
            String str3 = this.mSeq;
            ?? r93 = 4;
            r93 = 4;
            ?? ValueOf = Integer.valueOf(i2);
            ?? r10 = {"dataId", Integer.valueOf(i), "type", ValueOf};
            ALog.m356e("awcn.TnetSpdySession", "sendCustomFrame", str3, r10);
            i5 = this.mStatus;
            try {
            } catch (SpdyErrorException e3) {
                e = e3;
                r1 = r12;
                r9 = r93;
                i7 = r10;
                r11 = ValueOf;
                r13 = r132;
            } catch (Exception e4) {
                e = e4;
                r1 = r12;
                r9 = r93;
                r11 = ValueOf;
                r13 = r132;
            }
            if (i5 == 4) {
                try {
                } catch (SpdyErrorException e5) {
                    e = e5;
                    i7 = 2;
                    r11 = customFrameStat4;
                    str2 = "awcn.TnetSpdySession";
                    r9 = bArr;
                    i5 = i;
                    r1 = 1;
                    r13 = "sendCustomFrame error";
                } catch (Exception e6) {
                    e = e6;
                    r11 = customFrameStat4;
                    str2 = "awcn.TnetSpdySession";
                    r9 = bArr;
                    i5 = i;
                    r1 = 1;
                    r13 = "sendCustomFrame error";
                }
                if (this.mSession != null) {
                    if (bArr == null || bArr.length <= 16384) {
                        try {
                            if (this.mConnType.isHTTP3()) {
                                SpdyProtocol.DataChannel dataChannel = SpdyProtocol.DataChannel.ReliableChannel;
                                if (i3 == 2) {
                                    dataChannel = SpdyProtocol.DataChannel.UnreliableChannel;
                                }
                                SpdyProtocol.DataChannel dataChannel2 = dataChannel;
                                switch (i4) {
                                    case 1:
                                        qosLevel = SpdySession.QosLevel.HIGHEST;
                                        break;
                                    case 2:
                                        qosLevel = SpdySession.QosLevel.HIGH;
                                        break;
                                    case 3:
                                        qosLevel = SpdySession.QosLevel.MEDIUM;
                                        break;
                                    case 4:
                                        qosLevel = SpdySession.QosLevel.NORMAL;
                                        break;
                                    case 5:
                                        qosLevel = SpdySession.QosLevel.LOW;
                                        break;
                                    case 6:
                                        qosLevel = SpdySession.QosLevel.LOWEST;
                                        break;
                                    default:
                                        qosLevel = SpdySession.QosLevel.DEFAULT_LEVEL;
                                        break;
                                }
                                SpdySession.QosLevel qosLevel2 = qosLevel;
                                customFrameStat4.dataQoS = i4;
                                customFrameStat4.dataChannel = i3;
                                this.mSession.sendCustomControlFrame(dataChannel2, qosLevel2, i, i2, 0, bArr == null ? 0 : bArr.length, bArr);
                                c2 = 2;
                                customFrameStat3 = customFrameStat4;
                                str2 = "awcn.TnetSpdySession";
                                obj3 = "sendCustomFrame error";
                                bArr4 = bArr;
                                i5 = i;
                            } else {
                                c2 = 2;
                                customFrameStat3 = customFrameStat4;
                                str2 = "awcn.TnetSpdySession";
                                obj3 = "sendCustomFrame error";
                                bArr4 = bArr;
                                i5 = i;
                                try {
                                    this.mSession.sendCustomControlFrame(i, i2, 0, bArr == null ? 0 : bArr.length, bArr);
                                    bArr4 = bArr4;
                                    c2 = c2;
                                    customFrameStat3 = customFrameStat3;
                                    obj3 = obj3;
                                } catch (SpdyErrorException e7) {
                                    e = e7;
                                    bArr3 = bArr4;
                                    c = c2;
                                    customFrameStat2 = customFrameStat3;
                                    obj2 = obj3;
                                    r1 = 1;
                                    r9 = bArr3;
                                    i7 = c;
                                    r11 = customFrameStat2;
                                    r13 = obj2;
                                    i6 = 0;
                                    iSpdyErrorGetCode = e.SpdyErrorGetCode();
                                    String str4 = this.mSeq;
                                    Object[] objArr = new Object[i7];
                                    objArr[i6] = "error";
                                    objArr[r1] = Integer.valueOf(iSpdyErrorGetCode);
                                    ALog.m356e(str2, r13, str4, objArr);
                                    r11.errCode = iSpdyErrorGetCode;
                                    if (iSpdyErrorGetCode != -3848) {
                                    }
                                    onDataFrameException(i5, -300, r1, "SpdyErrorException: " + e.toString());
                                    if (iSpdyErrorGetCode == -1104) {
                                        notifyStatus(6, new Event(i7));
                                        AppMonitor.getInstance().commitStat(r11);
                                        str = this.mHost;
                                        r92 = r9;
                                        if (r9 != 0) {
                                        }
                                    }
                                    commitFlow(str, length, 0L);
                                } catch (Exception e8) {
                                    e = e8;
                                    bArr2 = bArr4;
                                    customFrameStat = customFrameStat3;
                                    obj = obj3;
                                    r1 = 1;
                                    r9 = bArr2;
                                    r11 = customFrameStat;
                                    r13 = obj;
                                    i6 = 0;
                                    ALog.m355e(str2, r13, this.mSeq, e, new Object[i6]);
                                    r11.errCode = -4;
                                    onDataFrameException(i5, -101, r1, e.toString());
                                    AppMonitor.getInstance().commitStat(r11);
                                    str = this.mHost;
                                    r92 = r9;
                                    if (r9 != 0) {
                                    }
                                    commitFlow(str, length, 0L);
                                }
                            }
                            SessionStatistic sessionStatistic = this.mSessionStat;
                            sessionStatistic.requestCount++;
                            sessionStatistic.cfRCount++;
                            this.mLastPingTime = System.currentTimeMillis();
                            r12 = 1;
                            customFrameStat3.ret = 1;
                            r93 = bArr4;
                            r10 = c2;
                            ValueOf = customFrameStat3;
                            r132 = obj3;
                        } catch (SpdyErrorException e9) {
                            e = e9;
                            c = 2;
                            customFrameStat2 = customFrameStat4;
                            str2 = "awcn.TnetSpdySession";
                            obj2 = "sendCustomFrame error";
                            bArr3 = bArr;
                            i5 = i;
                        } catch (Exception e10) {
                            e = e10;
                            customFrameStat = customFrameStat4;
                            str2 = "awcn.TnetSpdySession";
                            obj = "sendCustomFrame error";
                            bArr2 = bArr;
                            i5 = i;
                        }
                    } else {
                        customFrameStat4.errCode = -2;
                        onDataFrameException(i, -303, false, null);
                        ValueOf = customFrameStat4;
                        r93 = bArr;
                        AppMonitor.getInstance().commitStat(ValueOf);
                        str = this.mHost;
                        r92 = r93;
                        length = r93 != 0 ? 0L : r92.length;
                    }
                    i6 = 0;
                    iSpdyErrorGetCode = e.SpdyErrorGetCode();
                    String str42 = this.mSeq;
                    Object[] objArr2 = new Object[i7];
                    objArr2[i6] = "error";
                    objArr2[r1] = Integer.valueOf(iSpdyErrorGetCode);
                    ALog.m356e(str2, r13, str42, objArr2);
                    r11.errCode = iSpdyErrorGetCode;
                    if (iSpdyErrorGetCode != -3848 && AwcnConfig.isEagainOptimizeEnable()) {
                        this.eagainStatus.set(r1);
                        String str5 = this.mSeq;
                        Object[] objArr3 = new Object[i7];
                        objArr3[i6] = "dataId";
                        objArr3[r1] = Integer.valueOf(i);
                        ALog.m356e(str2, "[sendCustomFrame]eagain, add waiting list.", str5, objArr3);
                        addWaitingFrameData(new WaitingFrameData(i, bArr, i2, i3, i4));
                        AppMonitor.getInstance().commitStat(r11);
                        commitFlow(this.mHost, r9 == 0 ? 0L : r9.length, 0L);
                        return;
                    }
                    onDataFrameException(i5, -300, r1, "SpdyErrorException: " + e.toString());
                    if (iSpdyErrorGetCode == -1104 || iSpdyErrorGetCode == -1103) {
                        notifyStatus(6, new Event(i7));
                    }
                    AppMonitor.getInstance().commitStat(r11);
                    str = this.mHost;
                    r92 = r9;
                    if (r9 != 0) {
                    }
                } else {
                    i7 = 2;
                    r11 = customFrameStat4;
                    str2 = "awcn.TnetSpdySession";
                    r9 = bArr;
                    i5 = i;
                    r1 = 1;
                    r13 = "sendCustomFrame error";
                    String str6 = this.mSeq;
                    Object[] objArr4 = new Object[1];
                    i6 = 0;
                    try {
                        objArr4[0] = "sendCustomFrame con invalid mStatus:" + this.mStatus;
                        ALog.m356e(str2, "sendCustomFrame", str6, objArr4);
                        r11.errCode = -3;
                        onDataFrameException(i5, -301, true, "session invalid");
                        r12 = r1;
                        r93 = r9;
                        r10 = i7;
                        ValueOf = r11;
                        r132 = r13;
                    } catch (SpdyErrorException e11) {
                        e = e11;
                        iSpdyErrorGetCode = e.SpdyErrorGetCode();
                        String str422 = this.mSeq;
                        Object[] objArr22 = new Object[i7];
                        objArr22[i6] = "error";
                        objArr22[r1] = Integer.valueOf(iSpdyErrorGetCode);
                        ALog.m356e(str2, r13, str422, objArr22);
                        r11.errCode = iSpdyErrorGetCode;
                        if (iSpdyErrorGetCode != -3848) {
                        }
                        onDataFrameException(i5, -300, r1, "SpdyErrorException: " + e.toString());
                        if (iSpdyErrorGetCode == -1104) {
                        }
                        commitFlow(str, length, 0L);
                    } catch (Exception e12) {
                        e = e12;
                        ALog.m355e(str2, r13, this.mSeq, e, new Object[i6]);
                        r11.errCode = -4;
                        onDataFrameException(i5, -101, r1, e.toString());
                        AppMonitor.getInstance().commitStat(r11);
                        str = this.mHost;
                        r92 = r9;
                        if (r9 != 0) {
                        }
                        commitFlow(str, length, 0L);
                    }
                }
                AppMonitor.getInstance().commitStat(ValueOf);
                str = this.mHost;
                r92 = r93;
                if (r93 != 0) {
                }
            }
            commitFlow(str, length, 0L);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void commitFlow(String str, long j, long j2) {
        try {
            FlowStat flowStat = new FlowStat();
            flowStat.refer = "accs";
            flowStat.protocoltype = this.mConnType.toString();
            flowStat.req_identifier = str;
            flowStat.upstream = j;
            flowStat.downstream = j2;
            NetworkAnalysis.getInstance().commitFlow(flowStat);
        } catch (Exception e) {
            ALog.m355e("awcn.TnetSpdySession", "accs commit flow info failed!", null, e, new Object[0]);
        }
    }

    public final void addWaitingFrameData(final WaitingFrameData waitingFrameData) {
        ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.session.TnetSpdySession.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (TnetSpdySession.this.waitingFrameDataList) {
                    try {
                        Iterator it = TnetSpdySession.this.waitingFrameDataList.iterator();
                        while (it.hasNext()) {
                            if (waitingFrameData.equals((WaitingFrameData) it.next())) {
                                ALog.m356e("awcn.TnetSpdySession", "[addWaitingFrameData]frame in waiting list.", TnetSpdySession.this.mSeq, new Object[0]);
                                return;
                            }
                        }
                        TnetSpdySession.this.waitingFrameDataList.add(waitingFrameData);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, ThreadPoolExecutorFactory.Priority.NORMAL);
    }

    public final void flushWaitingFrameData() {
        ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.session.TnetSpdySession.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (TnetSpdySession.this.waitingFrameDataList) {
                    try {
                        Iterator it = TnetSpdySession.this.waitingFrameDataList.iterator();
                        while (it.hasNext()) {
                            WaitingFrameData waitingFrameData = (WaitingFrameData) it.next();
                            if (TnetSpdySession.this.eagainStatus.get()) {
                                return;
                            }
                            TnetSpdySession.this.sendCustomFrame(waitingFrameData.dataId, waitingFrameData.data, waitingFrameData.type, waitingFrameData.channel, waitingFrameData.qos);
                            it.remove();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, ThreadPoolExecutorFactory.Priority.NORMAL);
    }

    @Override // org.android.spdy.SessionExtraCb
    public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
        if (this.eagainStatus.compareAndSet(true, false)) {
            ALog.m356e("awcn.TnetSpdySession", "[spdySessionOnWritable] session writable", this.mSeq, "size", Integer.valueOf(i));
            flushWaitingFrameData();
        }
    }

    public static class WaitingFrameData {
        public int channel;
        public byte[] data;
        public int dataId;
        public int qos;
        public int type;

        public WaitingFrameData(int i, byte[] bArr, int i2, int i3, int i4) {
            this.dataId = i;
            this.data = bArr;
            this.type = i2;
            this.channel = i3;
            this.qos = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WaitingFrameData)) {
                return false;
            }
            WaitingFrameData waitingFrameData = (WaitingFrameData) obj;
            return this.dataId == waitingFrameData.dataId && this.type == waitingFrameData.type && this.channel == waitingFrameData.channel && this.qos == waitingFrameData.qos && Arrays.equals(this.data, waitingFrameData.data);
        }
    }

    public final void onDataFrameException(int i, int i2, boolean z, String str) {
        CustomDataFrameCb customDataFrameCb = this.dataFrameCb;
        if (customDataFrameCb != null) {
            customDataFrameCb.onException(i, i2, z, str, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029e A[Catch: all -> 0x0232, Exception -> 0x02b9, TRY_LEAVE, TryCatch #3 {all -> 0x0232, blocks: (B:75:0x01de, B:76:0x01fa, B:78:0x0200, B:83:0x020c, B:85:0x0216, B:88:0x0236, B:90:0x023c, B:92:0x0244, B:94:0x0248, B:96:0x0250, B:98:0x025c, B:106:0x027b, B:107:0x029e, B:99:0x0263, B:101:0x026b, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a7 A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03ab A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03ae A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03cf A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03fe A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0416 A[Catch: all -> 0x0232, SpdyErrorException -> 0x02f9, TryCatch #0 {SpdyErrorException -> 0x02f9, blocks: (B:75:0x01de, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025c A[Catch: all -> 0x0232, Exception -> 0x02b9, TryCatch #3 {all -> 0x0232, blocks: (B:75:0x01de, B:76:0x01fa, B:78:0x0200, B:83:0x020c, B:85:0x0216, B:88:0x0236, B:90:0x023c, B:92:0x0244, B:94:0x0248, B:96:0x0250, B:98:0x025c, B:106:0x027b, B:107:0x029e, B:99:0x0263, B:101:0x026b, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0263 A[Catch: all -> 0x0232, Exception -> 0x02b9, TryCatch #3 {all -> 0x0232, blocks: (B:75:0x01de, B:76:0x01fa, B:78:0x0200, B:83:0x020c, B:85:0x0216, B:88:0x0236, B:90:0x023c, B:92:0x0244, B:94:0x0248, B:96:0x0250, B:98:0x025c, B:106:0x027b, B:107:0x029e, B:99:0x0263, B:101:0x026b, B:111:0x02d3, B:113:0x02db, B:115:0x02e3, B:118:0x02ed, B:120:0x02f1, B:158:0x03c7, B:160:0x03cf, B:162:0x03d5, B:164:0x03da, B:166:0x03e0, B:167:0x03e3, B:169:0x03fe, B:171:0x0416, B:173:0x043c, B:123:0x02fd, B:125:0x0301, B:152:0x03a1, B:126:0x0321, B:128:0x0327, B:130:0x032b, B:132:0x0331, B:133:0x0333, B:135:0x0339, B:151:0x0386, B:138:0x0344, B:140:0x0348, B:142:0x034e, B:149:0x037a, B:145:0x0371, B:153:0x03a7, B:155:0x03ab, B:157:0x03b0, B:156:0x03ae, B:110:0x02c9), top: B:186:0x01de }] */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // anet.channel.Session
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void connect() {
        int i;
        Event event;
        SpdyErrorException spdyErrorException;
        Throwable th;
        ArrayList<StrategyInfo> arrayList;
        int i2;
        org.android.spdy.SessionInfo sessionInfo;
        int availableMTU;
        SpdySession spdySessionCreateSession;
        ?? r1;
        String str;
        int hostMtu;
        if (this.mStatus == 1 || this.mStatus == 0 || this.mStatus == 4) {
            return;
        }
        try {
            try {
                if (this.mAgent == null) {
                    try {
                        try {
                            initSpdyAgent();
                        } catch (SpdyErrorException e) {
                            spdyErrorException = e;
                            i = 2;
                            event = null;
                            this.errorCode = spdyErrorException.SpdyErrorGetCode();
                            notifyStatus(i, event);
                            ALog.m355e("awcn.TnetSpdySession", "connect exception, xquicErrorCode = " + this.errorCode, this.mSeq, spdyErrorException, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = 2;
                        notifyStatus(i, null);
                        ALog.m355e("awcn.TnetSpdySession", "connect exception ", this.mSeq, th, new Object[0]);
                        return;
                    }
                }
                try {
                    if (AwcnConfig.isAllowConvertIPv4ToIPv6() && Inet64Util.isIPv6OnlyNetwork() && Utils.isIPV4Address(this.mIp)) {
                        try {
                            this.mConnectIp = Inet64Util.convertToIPv6ThrowsException(this.mIp);
                        } catch (Exception unused) {
                        }
                    }
                    int tnetConType = this.mConnType.getTnetConType();
                    List<ProxyStrategy> proxyStrategies = this.mConnStrategy.getProxyStrategies();
                    if (!AwcnConfig.isTunnelEnable() || !this.mConnType.isHTTP3() || proxyStrategies == null || proxyStrategies.isEmpty()) {
                        arrayList = null;
                    } else {
                        ArrayList<StrategyInfo> arrayList2 = new ArrayList<>();
                        Map<String, Object> commonInfo = this.mConnStrategy.getCommonInfo();
                        if (commonInfo != null) {
                            ProxyStrategy proxyStrategy = (ProxyStrategy) commonInfo.get("selectProxyStrategy");
                            this.useProxyStrategy = proxyStrategy;
                            if (proxyStrategy != null) {
                                ALog.m356e("awcn.TnetSpdySession", "[tunnel_opt]", this.mSeq, "host", this.mHost, TbAuthConstants.f4322IP, this.mConnectIp, "port", Integer.valueOf(this.mPort), "selectProxyStrategy", this.useProxyStrategy);
                                arrayList2.add(new StrategyInfo(this.useProxyStrategy.f151ip, this.useProxyStrategy.port, this.useProxyStrategy.hashCode()));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            this.isTunnel = true;
                            tnetConType |= 512;
                        } else {
                            this.useProxyStrategy = null;
                        }
                        arrayList = arrayList2;
                    }
                    if (AwcnConfig.isMPQuicEnable() && this.mConnType.isHTTP3() && this.mConnStrategy.isSupportMultiPath()) {
                        this.mSessionStat.isMPQuic = true;
                        tnetConType |= 2048;
                    }
                    if (this.mConnType.isHTTP3() && this.isAccs) {
                        tnetConType |= 16;
                    }
                    if (!this.mConnType.isHTTP3() || ((this.isSecondRefreshEnable && AwcnConfig.isHostIn0RttHttp3WhiteList(this.mRealHost)) || !AwcnConfig.isHostIn1RttHttp3WhiteList(this.mRealHost))) {
                        i2 = tnetConType;
                        String strValueOf = String.valueOf(System.currentTimeMillis());
                        ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "host", this.mHost, TbAuthConstants.f4322IP, this.mConnectIp, "port", Integer.valueOf(this.mPort), ChannelProtocol.SessionId, strValueOf, "SpdyProtocol,", this.mConnType, "proxyIp,", this.mProxyIp, "proxyPort,", Integer.valueOf(this.mProxyPort), "proxyStrategies", proxyStrategies, "index", Integer.valueOf(GlobalAppRuntimeInfo.getSessionIndex(this.mRealHost)));
                        i = 2;
                        try {
                            try {
                                sessionInfo = new org.android.spdy.SessionInfo(this.mConnectIp, this.mPort, this.mHost + "_" + this.mAppkey, this.mProxyIp, this.mProxyPort, strValueOf, this, i2);
                                sessionInfo.setConnectionTimeoutMs((int) (this.mConnTimeout * anet.channel.util.Utils.getNetworkTimeFactor()));
                                sessionInfo.setConnectIndex(GlobalAppRuntimeInfo.getSessionIndex(this.mRealHost));
                                availableMTU = NetworkDetector.getAvailableMTU();
                                try {
                                    if (AwcnConfig.isMTUWifiOptEnable() && AwcnConfig.isMTUConnectOptimize() && availableMTU > 0 && availableMTU < 1460 && NetworkStatusHelper.getStatus().isWifi()) {
                                        sessionInfo.setMss(availableMTU);
                                        this.mSessionStat.mss = availableMTU;
                                        ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "setMss", Integer.valueOf(availableMTU));
                                    }
                                    if (AwcnConfig.isMTUConnectUpdate() && this.mConnType.isHTTP3() && (str = this.mRealHost) != null && !str.equalsIgnoreCase(this.mConnectIp)) {
                                        boolean zIsIPV6Address = Utils.isIPV6Address(this.mConnectIp);
                                        if (!NetworkStatusHelper.isVpn()) {
                                            hostMtu = AwcnConfig.getVpnMtu(this.mSeq, zIsIPV6Address);
                                        } else {
                                            hostMtu = AwcnConfig.isHostInMtuWhiteList(this.mRealHost) ? AwcnConfig.getHostMtu(this.mSeq, this.mRealHost, zIsIPV6Address) : -1;
                                        }
                                        if (hostMtu <= 0 && hostMtu < 1500) {
                                            this.mSessionStat.mss = hostMtu;
                                            sessionInfo.setMss(hostMtu);
                                            ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "[update] need setMss", Integer.valueOf(hostMtu), "host", this.mRealHost);
                                        } else {
                                            ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "[update] not need setMsss", Integer.valueOf(hostMtu), "host", this.mRealHost);
                                        }
                                    }
                                } catch (Exception unused2) {
                                }
                                try {
                                    sessionInfo.setMultiPathCompensateEnable(AwcnConfig.isMPQuicUserSwitch()).setMultiPathParallelAddSpeedEnable(AwcnConfig.isMPQuicUserSwitch());
                                } catch (Throwable unused3) {
                                    ALog.m356e("awcn.TnetSpdySession", "SessionInfo setMultiPath error.", this.mSeq, new Object[0]);
                                }
                                if (!this.mConnType.isPublicKeyAuto() || this.mConnType.isH2S() || this.mConnType.isHTTP3()) {
                                    sessionInfo.setCertHost(!this.mIpToHost ? this.mIp : this.mRealHost);
                                    this.secondRefreshOpt = 3;
                                    ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] connect, setCertHost", this.mSeq, "host", this.mRealHost);
                                } else {
                                    int i3 = this.tnetPublicKey;
                                    if (i3 >= 0) {
                                        this.secondRefreshOpt = 0;
                                        sessionInfo.setPubKeySeqNum(i3);
                                    } else {
                                        if (this.isSecondRefreshEnable) {
                                            this.secondRefreshOpt = 1;
                                            this.pubKeyMode = 1;
                                            this.tnetPublicKey = this.mConnType.getTnetPublicKey(true);
                                            ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] connect, lazyLoadTnetSec true", this.mSeq, "host", this.mRealHost);
                                        } else {
                                            this.secondRefreshOpt = 2;
                                            if (this.iSecurity == null) {
                                                Config config = this.mConfig;
                                                this.iSecurity = config != null ? config.getSecurity() : null;
                                            }
                                            if (AwcnConfig.isTnetForcePubKey()) {
                                                r1 = 1;
                                            } else if (this.forcePubKeyMode.get() == 1) {
                                                r1 = 1;
                                            } else {
                                                ISecurity iSecurity = this.iSecurity;
                                                ?? IsSecOff = iSecurity != null ? iSecurity.isSecOff() : 1;
                                                this.pubKeyMode = IsSecOff;
                                                this.tnetPublicKey = this.mConnType.getTnetPublicKey(IsSecOff);
                                                String str2 = this.mSeq;
                                                Object[] objArr = new Object[4];
                                                objArr[0] = "host";
                                                objArr[1] = this.mRealHost;
                                                objArr[2] = "iSecurity";
                                                ISecurity iSecurity2 = this.iSecurity;
                                                objArr[3] = Integer.valueOf(iSecurity2 == null ? 0 : iSecurity2.isSecOff() ? 1 : 2);
                                                ALog.m356e("awcn.TnetSpdySession", "[pubKey] connect ", str2, objArr);
                                            }
                                            this.pubKeyMode = r1;
                                            this.tnetPublicKey = this.mConnType.getTnetPublicKey(r1);
                                            ALog.m356e("awcn.TnetSpdySession", "[pubKey] connect, forcePubKeyMode = 1", this.mSeq, "host", this.mRealHost);
                                        }
                                        sessionInfo.setPubKeySeqNum(this.tnetPublicKey);
                                    }
                                }
                                if (this.mConnType.isHTTP3()) {
                                    int xquicCongControl = AwcnConfig.getXquicCongControl();
                                    if (xquicCongControl >= 0) {
                                        sessionInfo.setXquicCongControl(xquicCongControl);
                                    }
                                    if (arrayList != null && !arrayList.isEmpty()) {
                                        sessionInfo.setTunnelInfos(arrayList);
                                    }
                                }
                                notifyStatus(1, null);
                                sessionInfo.setTryForceCellular(getForceCellular());
                                spdySessionCreateSession = this.mAgent.createSession(sessionInfo);
                                this.mSession = spdySessionCreateSession;
                                if (spdySessionCreateSession.getRefCount() <= 1) {
                                    ALog.m356e("awcn.TnetSpdySession", "get session ref count > 1!!!", this.mSeq, new Object[0]);
                                    this.isCreated = true;
                                    notifyStatus(0, new Event(1));
                                    auth();
                                    return;
                                }
                                this.mLastPingTime = System.currentTimeMillis();
                                this.mSessionStat.isProxy = !TextUtils.isEmpty(this.mProxyIp) ? 1 : 0;
                                SessionStatistic sessionStatistic = this.mSessionStat;
                                sessionStatistic.isTunnel = this.isTunnel;
                                sessionStatistic.isBackground = GlobalAppRuntimeInfo.isAppBackground();
                                this.mConnectedTime = 0L;
                                SpdySession spdySession = this.mSession;
                                if (spdySession != null) {
                                    this.tnetExternStatMsg = spdySession.getExternStat();
                                    return;
                                }
                                return;
                            } catch (SpdyErrorException e2) {
                                e = e2;
                                spdyErrorException = e;
                                event = null;
                                this.errorCode = spdyErrorException.SpdyErrorGetCode();
                                notifyStatus(i, event);
                                ALog.m355e("awcn.TnetSpdySession", "connect exception, xquicErrorCode = " + this.errorCode, this.mSeq, spdyErrorException, new Object[0]);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            notifyStatus(i, null);
                            ALog.m355e("awcn.TnetSpdySession", "connect exception ", this.mSeq, th, new Object[0]);
                            return;
                        }
                    }
                    if (Http3ConnectionDetector.detectHttp3Status() == -1) {
                        i2 = tnetConType | 8192;
                    }
                    String strValueOf2 = String.valueOf(System.currentTimeMillis());
                    ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "host", this.mHost, TbAuthConstants.f4322IP, this.mConnectIp, "port", Integer.valueOf(this.mPort), ChannelProtocol.SessionId, strValueOf2, "SpdyProtocol,", this.mConnType, "proxyIp,", this.mProxyIp, "proxyPort,", Integer.valueOf(this.mProxyPort), "proxyStrategies", proxyStrategies, "index", Integer.valueOf(GlobalAppRuntimeInfo.getSessionIndex(this.mRealHost)));
                    i = 2;
                    sessionInfo = new org.android.spdy.SessionInfo(this.mConnectIp, this.mPort, this.mHost + "_" + this.mAppkey, this.mProxyIp, this.mProxyPort, strValueOf2, this, i2);
                    sessionInfo.setConnectionTimeoutMs((int) (this.mConnTimeout * anet.channel.util.Utils.getNetworkTimeFactor()));
                    sessionInfo.setConnectIndex(GlobalAppRuntimeInfo.getSessionIndex(this.mRealHost));
                    availableMTU = NetworkDetector.getAvailableMTU();
                    if (AwcnConfig.isMTUWifiOptEnable()) {
                        sessionInfo.setMss(availableMTU);
                        this.mSessionStat.mss = availableMTU;
                        ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "setMss", Integer.valueOf(availableMTU));
                    }
                    if (AwcnConfig.isMTUConnectUpdate()) {
                        boolean zIsIPV6Address2 = Utils.isIPV6Address(this.mConnectIp);
                        if (!NetworkStatusHelper.isVpn()) {
                        }
                        if (hostMtu <= 0) {
                            ALog.m356e("awcn.TnetSpdySession", "connect", this.mSeq, "[update] not need setMsss", Integer.valueOf(hostMtu), "host", this.mRealHost);
                        }
                    }
                    sessionInfo.setMultiPathCompensateEnable(AwcnConfig.isMPQuicUserSwitch()).setMultiPathParallelAddSpeedEnable(AwcnConfig.isMPQuicUserSwitch());
                    if (!this.mConnType.isPublicKeyAuto()) {
                        sessionInfo.setCertHost(!this.mIpToHost ? this.mIp : this.mRealHost);
                        this.secondRefreshOpt = 3;
                        ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] connect, setCertHost", this.mSeq, "host", this.mRealHost);
                    }
                    if (this.mConnType.isHTTP3()) {
                    }
                    notifyStatus(1, null);
                    sessionInfo.setTryForceCellular(getForceCellular());
                    spdySessionCreateSession = this.mAgent.createSession(sessionInfo);
                    this.mSession = spdySessionCreateSession;
                    if (spdySessionCreateSession.getRefCount() <= 1) {
                    }
                } catch (SpdyErrorException e3) {
                    e = e3;
                    i = 2;
                }
            } catch (SpdyErrorException e4) {
                i = 2;
                event = null;
                spdyErrorException = e4;
            }
            this.errorCode = spdyErrorException.SpdyErrorGetCode();
            notifyStatus(i, event);
            ALog.m355e("awcn.TnetSpdySession", "connect exception, xquicErrorCode = " + this.errorCode, this.mSeq, spdyErrorException, new Object[0]);
        } catch (Throwable th4) {
            th = th4;
            i = 2;
        }
    }

    @Override // anet.channel.Session
    public void close(String str) {
        updateCloseReason(str);
        ALog.m356e("awcn.TnetSpdySession", "force close! closeReason=" + str, this.mSeq, "session", this);
        notifyStatus(7, null);
        try {
            IHeartbeat iHeartbeat = this.heartbeat;
            if (iHeartbeat != null) {
                iHeartbeat.stop();
                this.heartbeat = null;
            }
            SpdySession spdySession = this.mSession;
            if (spdySession != null) {
                spdySession.closeSession();
            }
        } catch (Exception unused) {
        }
    }

    @Override // anet.channel.Session
    public void close() {
        close((String) null);
    }

    @Override // anet.channel.Session
    public void onDisconnect() {
        this.mHasUnrevPing = false;
    }

    @Override // anet.channel.Session
    public Runnable getRecvTimeOutRunnable() {
        return new Runnable() { // from class: anet.channel.session.TnetSpdySession.3
            @Override // java.lang.Runnable
            public void run() {
                if (TnetSpdySession.this.mHasUnrevPing) {
                    TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                    ALog.m356e("awcn.TnetSpdySession", "send msg time out!", tnetSpdySession.mSeq, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.mHasUnrevPing));
                    try {
                        TnetSpdySession.this.handleCallbacks(2048, null);
                        ConnEvent connEvent = new ConnEvent();
                        connEvent.isSuccess = false;
                        connEvent.isAccs = TnetSpdySession.this.isAccs;
                        TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                        connEvent.isTunnel = tnetSpdySession2.isTunnel;
                        connEvent.isForceCell = tnetSpdySession2.forceCellular;
                        connEvent.useProxyStrategy = TnetSpdySession.this.useProxyStrategy;
                        StrategyCenter.getInstance().notifyConnEvent(TnetSpdySession.this.mRealHost, TnetSpdySession.this.mConnStrategy, connEvent);
                        TnetSpdySession.this.close(true, "ping time out");
                    } catch (Exception unused) {
                    }
                }
            }
        };
    }

    @Override // anet.channel.Session
    public void ping(boolean z) {
        ping(z, this.mReadTimeout);
    }

    @Override // anet.channel.Session
    public void ping(boolean z, int i) {
        if (ALog.isPrintLog(1)) {
            ALog.m354d("awcn.TnetSpdySession", Pinger.PING_REQUEST, this.mSeq, "host", this.mHost, "thread", Thread.currentThread().getName());
        }
        if (z) {
            try {
                if (this.mSession != null) {
                    if (this.mStatus != 0 && this.mStatus != 4) {
                        return;
                    }
                    handleCallbacks(64, null);
                    if (this.mHasUnrevPing) {
                        return;
                    }
                    this.mHasUnrevPing = true;
                    this.mSessionStat.ppkgCount++;
                    this.mSession.submitPing();
                    if (ALog.isPrintLog(1)) {
                        ALog.m354d("awcn.TnetSpdySession", this.mHost + " submit ping ms:" + (System.currentTimeMillis() - this.mLastPingTime) + " force:" + z, this.mSeq, new Object[0]);
                    }
                    setPingTimeout(i);
                    this.mLastPingTime = System.currentTimeMillis();
                    IHeartbeat iHeartbeat = this.heartbeat;
                    if (iHeartbeat != null) {
                        iHeartbeat.reSchedule();
                        return;
                    }
                    return;
                }
                ALog.m356e("awcn.TnetSpdySession", this.mHost + " session null", this.mSeq, new Object[0]);
                close("session null");
            } catch (SpdyErrorException e) {
                if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                    ALog.m356e("awcn.TnetSpdySession", "Send request on closed session!!!", this.mSeq, new Object[0]);
                    notifyStatus(6, new Event(2));
                }
                ALog.m355e("awcn.TnetSpdySession", Pinger.PING_REQUEST, this.mSeq, e, new Object[0]);
            } catch (Exception e2) {
                ALog.m355e("awcn.TnetSpdySession", Pinger.PING_REQUEST, this.mSeq, e2, new Object[0]);
            }
        }
    }

    public void auth() {
        IAuth iAuth = this.auth;
        if (iAuth != null) {
            iAuth.auth(this, new IAuth.AuthCallback() { // from class: anet.channel.session.TnetSpdySession.4
                @Override // anet.channel.IAuth.AuthCallback
                public void onAuthSuccess() {
                    TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                    SessionStatistic sessionStatistic = tnetSpdySession.mSessionStat;
                    sessionStatistic.ret = 1;
                    ALog.m354d("awcn.TnetSpdySession", "spdyOnStreamResponse", tnetSpdySession.mSeq, "authTime", Long.valueOf(sessionStatistic.authTime));
                    TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                    if (tnetSpdySession2.mConnectedTime > 0) {
                        tnetSpdySession2.mSessionStat.authTime = System.currentTimeMillis() - TnetSpdySession.this.mConnectedTime;
                    }
                    TnetSpdySession.this.notifyStatus(4, null);
                    TnetSpdySession.this.mLastPingTime = System.currentTimeMillis();
                    TnetSpdySession tnetSpdySession3 = TnetSpdySession.this;
                    IHeartbeat iHeartbeat = tnetSpdySession3.heartbeat;
                    if (iHeartbeat != null) {
                        iHeartbeat.start(tnetSpdySession3);
                    }
                }

                @Override // anet.channel.IAuth.AuthCallback
                public void onAuthFail(int i, String str) {
                    TnetSpdySession.this.notifyStatus(5, null);
                    TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                    SessionStatistic sessionStatistic = tnetSpdySession.mSessionStat;
                    if (sessionStatistic != null) {
                        sessionStatistic.errorCode = i;
                    }
                    tnetSpdySession.close("Accs_Auth_Fail:" + i);
                }
            });
            return;
        }
        notifyStatus(4, null);
        this.mSessionStat.ret = 1;
        IHeartbeat iHeartbeat = this.heartbeat;
        if (iHeartbeat != null) {
            iHeartbeat.start(this);
        }
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        return this.mStatus == 4;
    }

    @Override // anet.channel.Session
    public boolean isSupportSmoothReconnect() {
        return !this.isAccs;
    }

    @Override // anet.channel.Session
    public boolean isReuse(Session session) {
        if (session != null) {
            try {
                if (getConnType().equals(session.getConnType())) {
                    boolean z = this.isCreated && this.mSession.equals(((TnetSpdySession) session).mSession);
                    ALog.m356e("awcn.TnetSpdySession", "reuse session.", this.mSeq, "result", Boolean.valueOf(z), "session", session.mSeq);
                    return z;
                }
            } catch (Exception unused) {
                ALog.m356e("awcn.TnetSpdySession", "[isReuse]error.", null, new Object[0]);
            }
        }
        return false;
    }

    public final void initSpdyAgent() {
        SpdyAgent.enableDebug = false;
        this.mAgent = SpdyAgent.getInstance(this.mContext, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] setAccsSslCallback start!", this.mSeq, new Object[0]);
        if (this.isSecondRefreshEnable) {
            ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] 0 isSecondRefreshEnable true!", this.mSeq, new Object[0]);
            this.mAgent.setAccsSslCallback(new AccsSSLCallback() { // from class: anet.channel.session.TnetSpdySession.5
                @Override // org.android.spdy.AccsSSLCallback
                public byte[] getSSLPublicKey(int i, byte[] bArr) {
                    byte[] bArrDecrypt = null;
                    try {
                        TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                        if (tnetSpdySession.iSecurity == null) {
                            tnetSpdySession.iSecurity = tnetSpdySession.mConfig != null ? TnetSpdySession.this.mConfig.getSecurity() : null;
                        }
                        ISecurity iSecurity = TnetSpdySession.this.iSecurity;
                        int i2 = 2;
                        if (iSecurity != null && !iSecurity.isSecOff()) {
                            TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                            bArrDecrypt = tnetSpdySession2.iSecurity.decrypt(tnetSpdySession2.mContext, "ASE128", SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
                            if (bArrDecrypt != null && ALog.isPrintLog(2)) {
                                ALog.m357i("awcn.TnetSpdySession", "[initSpdyAgent] 0 getSSLPublicKey", TnetSpdySession.this.mSeq, "decrypt", new String(bArrDecrypt));
                            }
                        } else {
                            TnetSpdySession tnetSpdySession3 = TnetSpdySession.this;
                            String str = tnetSpdySession3.mSeq;
                            Object[] objArr = new Object[2];
                            objArr[0] = "type";
                            ISecurity iSecurity2 = tnetSpdySession3.iSecurity;
                            if (iSecurity2 == null) {
                                i2 = 0;
                            } else if (iSecurity2.isSecOff()) {
                                i2 = 1;
                            }
                            objArr[1] = Integer.valueOf(i2);
                            ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] 0 getSSLPublicKey", str, objArr);
                        }
                    } catch (Throwable th) {
                        ALog.m355e("awcn.TnetSpdySession", "[initSpdyAgent] 0 getSSLPublicKey fail! ", TnetSpdySession.this.mSeq, th, new Object[0]);
                    }
                    return bArrDecrypt;
                }
            });
        } else {
            ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] 1 isSecondRefreshEnable false!", this.mSeq, new Object[0]);
            ISecurity iSecurity = this.iSecurity;
            if (iSecurity != null && !iSecurity.isSecOff()) {
                this.mAgent.setAccsSslCallback(new AccsSSLCallback() { // from class: anet.channel.session.TnetSpdySession.6
                    @Override // org.android.spdy.AccsSSLCallback
                    public byte[] getSSLPublicKey(int i, byte[] bArr) {
                        byte[] bArrDecrypt = null;
                        try {
                            TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                            bArrDecrypt = tnetSpdySession.iSecurity.decrypt(tnetSpdySession.mContext, "ASE128", SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
                            if (bArrDecrypt != null && ALog.isPrintLog(2)) {
                                ALog.m357i("awcn.TnetSpdySession", "[initSpdyAgent] 1 getSSLPublicKey", TnetSpdySession.this.mSeq, "decrypt", new String(bArrDecrypt));
                            }
                        } catch (Throwable th) {
                            ALog.m355e("awcn.TnetSpdySession", "[initSpdyAgent] 1 getSSLPublicKey fail! ", TnetSpdySession.this.mSeq, th, new Object[0]);
                        }
                        return bArrDecrypt;
                    }
                });
            } else {
                String str = this.mSeq;
                int i = 2;
                Object[] objArr = new Object[2];
                objArr[0] = "type";
                ISecurity iSecurity2 = this.iSecurity;
                if (iSecurity2 == null) {
                    i = 0;
                } else if (iSecurity2.isSecOff()) {
                    i = 1;
                }
                objArr[1] = Integer.valueOf(i);
                ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] 1 getSSLPublicKey", str, objArr);
            }
        }
        ALog.m356e("awcn.TnetSpdySession", "[initSpdyAgent] setAccsSslCallback end!", this.mSeq, new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        ICapability capability;
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.connectionTime = superviseConnectInfo.connectTime;
        sessionStatistic.sslTime = superviseConnectInfo.handshakeTime;
        sessionStatistic.sslCalTime = superviseConnectInfo.doHandshakeTime;
        sessionStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        this.mConnectedTime = System.currentTimeMillis();
        try {
            SessionStatistic sessionStatistic2 = this.mSessionStat;
            int i = superviseConnectInfo.isForceCellular;
            sessionStatistic2.forceCellular = i;
            this.isActualCellular = i > 0;
        } catch (Exception unused) {
        }
        if (this.mConnType.isHTTP3()) {
            SessionStatistic sessionStatistic3 = this.mSessionStat;
            sessionStatistic3.scid = superviseConnectInfo.scid;
            sessionStatistic3.dcid = superviseConnectInfo.dcid;
            sessionStatistic3.congControlKind = superviseConnectInfo.congControlKind;
            this.isQuicTry0RTT = spdySession.isQuicTry0RTT();
            http3ConnectionDetectorUpdate();
            if (this.isTunnel) {
                try {
                    StrategyInfo currStrategyInfo = superviseConnectInfo.getCurrStrategyInfo();
                    if (this.tunnelInfo == null) {
                        this.tunnelInfo = new JSONObject();
                    }
                    if (currStrategyInfo != null) {
                        this.tunnelInfo.put(TbAuthConstants.f4322IP, currStrategyInfo.getTunnelStrategyHost());
                        this.tunnelInfo.put("port", currStrategyInfo.getTunnelStrategyPort());
                    }
                    this.tunnelInfo.put("connectTime", superviseConnectInfo.tunnelConnectTime);
                    this.tunnelInfo.put(InnoMain.INNO_KEY_CID, superviseConnectInfo.tunnelScid + "|" + superviseConnectInfo.tunnelDcid);
                    this.tunnelInfo.put("tunnelType", superviseConnectInfo.tunnelType);
                } catch (Exception e) {
                    ALog.m355e("awcn.TnetSpdySession", "[Tunnel Info Error]", this.mSeq, e, new Object[0]);
                }
            }
            ALog.m356e("awcn.TnetSpdySession", "[HTTP3 spdySessionConnectCB]", this.mSeq, "connectInfo", spdySession.getConnectInfoOnConnected());
        }
        notifyStatus(0, new Event(1));
        auth();
        ALog.m356e("awcn.TnetSpdySession", "spdySessionConnectCB connect", this.mSeq, "connectTime", Integer.valueOf(superviseConnectInfo.connectTime), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime));
        if (AwcnConfig.isSocketBoostHost(this.mRealHost) && (capability = NetworkAssist.getAssistManager().getCapability(1)) != null && capability.isEnable()) {
            ((ISocketBoostCapability) capability).set(this.mIp, this.mPort, this.mConnType.isHTTP3() ? 1 : 0, 0);
        }
    }

    public final void http3ConnectionDetectorUpdate() {
        ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.session.TnetSpdySession.7
            @Override // java.lang.Runnable
            public void run() {
                if (TnetSpdySession.this.mConnType.is1RttHTTP3()) {
                    Http3ConnectionDetector.updateHttp3Status(true);
                }
            }
        }, ThreadPoolExecutorFactory.Priority.NORMAL);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("awcn.TnetSpdySession", "ping receive", this.mSeq, "Host", this.mHost, "id", Long.valueOf(j));
        }
        if (j < 0) {
            return;
        }
        this.mHasUnrevPing = false;
        this.requestTimeoutCount = 0;
        IHeartbeat iHeartbeat = this.heartbeat;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
        handleCallbacks(128, null);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("frameRecvTime", Long.valueOf(jElapsedRealtime));
        ALog.m356e("awcn.TnetSpdySession", "[spdyCustomControlFrameRecvCallback]", this.mSeq, "dataId", Integer.valueOf(i), "type", Integer.valueOf(i2), DinamicConstant.LENGTH_PREFIX, Integer.valueOf(i4), "frameCb", this.dataFrameCb);
        if (ALog.isPrintLog(1) && i4 < 512) {
            String str = "";
            for (byte b : bArr) {
                str = str + Integer.toHexString(b & 255) + TextNode.PADDING_TEXT;
            }
            ALog.m356e("awcn.TnetSpdySession", null, this.mSeq, "str", str);
        }
        CustomDataFrameCb customDataFrameCb = this.dataFrameCb;
        if (customDataFrameCb != null) {
            customDataFrameCb.onDataReceive(this, bArr, i, i2, i4, map);
        } else {
            ALog.m356e("awcn.TnetSpdySession", "AccsFrameCb is null", this.mSeq, new Object[0]);
            AppMonitor.getInstance().commitStat(new ExceptionStatistic(Result.ERROR_CANCEL, null, "rt"));
        }
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.inceptCount++;
        if (i2 == 201) {
            sessionStatistic.reliableChannelCount++;
        } else if (i2 == 202) {
            sessionStatistic.unreliableChannelCount++;
        }
        IHeartbeat iHeartbeat = this.heartbeat;
        if (iHeartbeat != null) {
            iHeartbeat.reSchedule();
        }
        commitFlow(this.mHost, 0L, bArr == null ? 0L : bArr.length);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        if (spdySession != null) {
            try {
                this.mSessionStat.putExtra("tnetExternStat", spdySession.getExternStat());
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.m355e("awcn.TnetSpdySession", "[spdySessionFailedError]session clean up failed!", null, e, new Object[0]);
            }
        }
        notifyStatus(2, new Event(256, i, "tnet connect fail"));
        ALog.m356e("awcn.TnetSpdySession", null, this.mSeq, " errorId:", Integer.valueOf(i));
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.errorCode = i;
        sessionStatistic.ret = 0;
        if (!sessionStatistic.isReported) {
            sessionStatistic.ret = 2;
        }
        sessionStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        AppMonitor.getInstance().commitStat(this.mSessionStat);
        if (Utils.isIPV6Address(this.mSessionStat.f144ip)) {
            AppMonitor.getInstance().commitStat(new SessionMonitor(this.mSessionStat));
        }
        AppMonitor.getInstance().commitAlarm(this.mSessionStat.getAlarmObject());
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        ICapability capability;
        ALog.m356e("awcn.TnetSpdySession", "spdySessionCloseCallback", this.mSeq, " errorCode:", Integer.valueOf(i));
        IHeartbeat iHeartbeat = this.heartbeat;
        if (iHeartbeat != null) {
            iHeartbeat.stop();
            this.heartbeat = null;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.m355e("awcn.TnetSpdySession", "session clean up failed!", null, e, new Object[0]);
            }
        }
        if (i == -3516 || i == -5004) {
            ConnEvent connEvent = new ConnEvent();
            connEvent.isSuccess = false;
            connEvent.isTunnel = this.isTunnel;
            connEvent.isForceCell = this.forceCellular;
            connEvent.useProxyStrategy = this.useProxyStrategy;
            StrategyCenter.getInstance().notifyConnEvent(this.mRealHost, this.mConnStrategy, connEvent);
        }
        Event event = new Event(2);
        event.errorCode = i;
        notifyStatus(6, event);
        if (superviseConnectInfo != null) {
            SessionStatistic sessionStatistic = this.mSessionStat;
            sessionStatistic.requestCount = superviseConnectInfo.reused_counter;
            sessionStatistic.liveTime = superviseConnectInfo.keepalive_period_second;
            sessionStatistic.fecSendCount = superviseConnectInfo.fecSendCount;
            sessionStatistic.connectInfo = superviseConnectInfo.connectInfo;
            ALog.m356e("awcn.TnetSpdySession", "[fec] fecSendCount = " + this.mSessionStat.fecSendCount, this.mSeq, "connectInfo", this.mSessionStat.connectInfo);
            SessionStatistic sessionStatistic2 = this.mSessionStat;
            sessionStatistic2.bgForbiddenTime = superviseConnectInfo.bgForbiddenTime;
            sessionStatistic2.pubkeyRetry = superviseConnectInfo.pubkeyRetry;
            sessionStatistic2.connSendSize = superviseConnectInfo.connSendSize;
            sessionStatistic2.connRecvSize = superviseConnectInfo.connRecvSize;
            sessionStatistic2.handshakeStat = superviseConnectInfo.handshakeStat;
            sessionStatistic2.putExtra("tnetExternStat", spdySession.getExternStat());
            this.mSessionStat.ticketSize = superviseConnectInfo.ticketSize;
            try {
                if (this.mConnType.isHTTP3()) {
                    SessionStatistic sessionStatistic3 = this.mSessionStat;
                    sessionStatistic3.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
                    sessionStatistic3.retransmissionRate = superviseConnectInfo.retransmissionRate;
                    sessionStatistic3.lossRate = superviseConnectInfo.lossRate;
                    sessionStatistic3.tlpCount = superviseConnectInfo.tlpCount;
                    sessionStatistic3.rtoCount = superviseConnectInfo.rtoCount;
                    sessionStatistic3.srtt = superviseConnectInfo.srtt;
                    double d = superviseConnectInfo.standbyPathWeight;
                    sessionStatistic3.standbyPathWeight = d;
                    if (d > 0.1d) {
                        GlobalAppRuntimeInfo.showUserToast();
                    }
                    if (this.isTunnel) {
                        try {
                            if (this.tunnelInfo == null) {
                                this.tunnelInfo = new JSONObject();
                            }
                            this.tunnelInfo.put("0RTTStatus", superviseConnectInfo.tunnel0RTTStatus);
                            this.tunnelInfo.put("errorCode", superviseConnectInfo.tunnelErrorCode);
                            this.tunnelInfo.put("degraded", superviseConnectInfo.tunnelDegraded);
                            this.tunnelInfo.put("retryTimes", superviseConnectInfo.tunnelRetryTimes);
                            this.tunnelInfo.put("srtt", superviseConnectInfo.tunnelSrtt);
                            this.tunnelInfo.put("retransmissionRate", superviseConnectInfo.tunnelRetransmissionRate);
                            this.tunnelInfo.put("lossRate", superviseConnectInfo.tunnelLossRate);
                            String string = this.tunnelInfo.toString();
                            ALog.m356e("awcn.TnetSpdySession", "[spdySessionCloseCallback]", this.mSeq, "tunnelInfo", string);
                            this.mSessionStat.tunnelInfo = string;
                        } catch (Exception e2) {
                            ALog.m355e("awcn.TnetSpdySession", "[Tunnel Info Error]", this.mSeq, e2, new Object[0]);
                        }
                    }
                    try {
                        SessionStatistic sessionStatistic4 = this.mSessionStat;
                        sessionStatistic4.mpquicStatus = superviseConnectInfo.mpquicStatus;
                        sessionStatistic4.mpquicSendWeight = superviseConnectInfo.defaultPathSendWeight;
                        sessionStatistic4.mpquicRecvWeight = superviseConnectInfo.defaultPathRecvWeight;
                        sessionStatistic4.multiNetworkStatus = superviseConnectInfo.multiNetStatus;
                        sessionStatistic4.mpquicPathInfo = superviseConnectInfo.mpquicPathInfo;
                        sessionStatistic4.mpquicOpened = AwcnConfig.isMPQuicEnable() ? 1 : 0;
                    } catch (Exception e3) {
                        ALog.m355e("awcn.TnetSpdySession", "[MPQUIC stat error]", this.mSeq, e3, new Object[0]);
                    }
                }
                ALog.m356e("awcn.TnetSpdySession", "[spdySessionCloseCallback]", this.mSeq, "connectInfo", spdySession.getConnectInfoOnDisConnected());
            } catch (Exception unused) {
            }
        }
        SessionStatistic sessionStatistic5 = this.mSessionStat;
        if (sessionStatistic5.errorCode == 0) {
            sessionStatistic5.errorCode = i;
        }
        sessionStatistic5.lastPingInterval = (int) (System.currentTimeMillis() - this.mLastPingTime);
        AppMonitor.getInstance().commitStat(this.mSessionStat);
        if (Utils.isIPV6Address(this.mSessionStat.f144ip)) {
            AppMonitor.getInstance().commitStat(new SessionMonitor(this.mSessionStat));
        }
        AppMonitor.getInstance().commitAlarm(this.mSessionStat.getAlarmObject());
        if (AwcnConfig.isSocketBoostHost(this.mRealHost) && (capability = NetworkAssist.getAssistManager().getCapability(1)) != null && capability.isEnable()) {
            ((ISocketBoostCapability) capability).clear(this.mIp, this.mPort, this.mConnType.isHTTP3() ? 1 : 0);
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        ALog.m356e("awcn.TnetSpdySession", "spdyCustomControlFrameFailCallback", this.mSeq, "dataId", Integer.valueOf(i));
        onDataFrameException(i, i2, true, "tnet error");
        CustomFrameStat customFrameStat = new CustomFrameStat();
        customFrameStat.host = this.mRealHost;
        customFrameStat.isAccs = this.isAccs;
        customFrameStat.errCode = i2;
        customFrameStat.ret = 0;
        AppMonitor.getInstance().commitStat(customFrameStat);
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String domain = spdySession.getDomain();
        byte[] bytes = null;
        if (this.secondRefreshOpt == 1) {
            if (this.isSslSpOptEnable) {
                byte[] sslTicket = getSslTicket("accs_ssl_key2_" + domain);
                if (sslTicket != null && sslTicket.length > 0) {
                    this.mSessionStat.isHitTicket = 1;
                }
                this.mSessionStat.ticketTime = System.currentTimeMillis() - jCurrentTimeMillis;
                return sslTicket;
            }
            ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] secondRefreshOpt=1, getSSLMeta return null", this.mSeq, "host", this.mRealHost);
            return null;
        }
        if (TextUtils.isEmpty(domain)) {
            ALog.m357i("awcn.TnetSpdySession", "get sslticket host is null", null, new Object[0]);
            return null;
        }
        try {
            if (this.iSecurity == null) {
                Config config = this.mConfig;
                this.iSecurity = config != null ? config.getSecurity() : null;
            }
            ISecurity iSecurity = this.iSecurity;
            if (iSecurity != null) {
                bytes = iSecurity.getBytes(this.mContext, "accs_ssl_key2_" + domain);
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.TnetSpdySession", "getSSLMeta", null, th, new Object[0]);
        }
        if (bytes != null && bytes.length > 0) {
            this.mSessionStat.isHitTicket = 1;
        }
        this.mSessionStat.ticketTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return bytes;
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        String domain = spdySession.getDomain();
        if (this.secondRefreshOpt == 1) {
            if (this.isSslSpOptEnable) {
                putAsyncSSLMetaVal(this.mContext, "accs_ssl_key2_" + domain, "accs_ssl_key2_" + domain, bArr);
                return 0;
            }
            ALog.m356e("awcn.TnetSpdySession", "[lazyLoadTnetSec] secondRefreshOpt=1, putSSLMeta return -1", this.mSeq, "host", this.mRealHost);
            return -1;
        }
        if (TextUtils.isEmpty(domain)) {
            return -1;
        }
        try {
            if (this.iSecurity == null) {
                Config config = this.mConfig;
                this.iSecurity = config != null ? config.getSecurity() : null;
            }
            ISecurity iSecurity = this.iSecurity;
            if (iSecurity == null) {
                return -1;
            }
            Context context = this.mContext;
            StringBuilder sb = new StringBuilder();
            sb.append("accs_ssl_key2_");
            sb.append(domain);
            return iSecurity.saveBytes(context, sb.toString(), bArr) ? 0 : -1;
        } catch (Throwable th) {
            ALog.m355e("awcn.TnetSpdySession", "putSSLMeta", null, th, new Object[0]);
            return -1;
        }
    }

    public final byte[] getSslTicket(String str) {
        SharedPreferences sharedPreferences;
        String str2;
        Context context = GlobalAppRuntimeInfo.getContext();
        try {
            SessionSslTicket sessionSslTicket = mSslTicketMap.get(str);
            boolean z = true;
            if (sessionSslTicket != null && (str2 = sessionSslTicket.ticket) != null && !str2.isEmpty()) {
                byte[] bytes = sessionSslTicket.ticket.getBytes();
                ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] getSslTicket get map!!", this.mSeq, "key", str, "sk", sessionSslTicket.secretKey);
                return bytes;
            }
            if (context != null && f128sp == null) {
                f128sp = PreferenceManager.getDefaultSharedPreferences(context);
            }
            if (context == null || (sharedPreferences = f128sp) == null) {
                String str3 = this.mSeq;
                Object[] objArr = new Object[2];
                objArr[0] = "sp";
                objArr[1] = Boolean.valueOf(f128sp == null);
                ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] getSslTicket not need try get sp!!", str3, objArr);
                return null;
            }
            String string = sharedPreferences.getString(str, null);
            if (string != null && !string.isEmpty()) {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("sk");
                String strOptString2 = jSONObject.optString(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP);
                if (strOptString2 == null || strOptString2.isEmpty() || strOptString == null || strOptString.isEmpty()) {
                    return null;
                }
                String strDecryptNoDeps = SecurityHelper.decryptNoDeps(strOptString, strOptString2, this.mSeq, "[ticket_opt]");
                String str4 = this.mSeq;
                Object[] objArr2 = new Object[8];
                objArr2[0] = "key";
                objArr2[1] = str;
                objArr2[2] = "isTicketStrNull";
                if (strDecryptNoDeps != null) {
                    z = false;
                }
                objArr2[3] = Boolean.valueOf(z);
                objArr2[4] = "tStr";
                objArr2[5] = strOptString2;
                objArr2[6] = "tsk";
                objArr2[7] = strOptString;
                ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] getSslTicket get sp!!", str4, objArr2);
                if (strDecryptNoDeps != null && !strDecryptNoDeps.isEmpty()) {
                    mSslTicketMap.put(str, new SessionSslTicket(strOptString, strOptString2));
                    return strDecryptNoDeps.getBytes();
                }
                f128sp.edit().remove(str).apply();
                return null;
            }
            ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] getSslTicket, sp not find!!", this.mSeq, new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.m355e("awcn.TnetSpdySession", "[ticket_opt] getSslTicket error", this.mSeq, th, new Object[0]);
            return null;
        }
    }

    public void putAsyncSSLMetaVal(final Context context, final String str, final String str2, final byte[] bArr) {
        ThreadPoolExecutorFactory.submitBackupTask(new Runnable() { // from class: anet.channel.session.TnetSpdySession.8
            @Override // java.lang.Runnable
            public void run() {
                TnetSpdySession.this.putSSLMetaVal(context, str, str2, bArr);
            }
        });
    }

    public final boolean putSSLMetaVal(Context context, String str, String str2, byte[] bArr) {
        SessionSslTicket sessionSslTicket;
        String strEncryptNoDeps;
        try {
            String str3 = new String(bArr);
            if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || str3.isEmpty()) {
                sessionSslTicket = null;
                strEncryptNoDeps = null;
            } else {
                sessionSslTicket = new SessionSslTicket(str2, str3);
                mSslTicketMap.put(str, sessionSslTicket);
                strEncryptNoDeps = SecurityHelper.encryptNoDeps(str2, str3, this.mSeq, "[ticket_opt]");
                ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] putSSLMetaVal", this.mSeq, "key", str, "sk", str2, "encryptTicket", strEncryptNoDeps);
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.TnetSpdySession", "[ticket_opt] putSSLMetaVal error", this.mSeq, th, new Object[0]);
        }
        if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() && strEncryptNoDeps != null && !strEncryptNoDeps.isEmpty()) {
            if (context != null && f128sp == null) {
                f128sp = PreferenceManager.getDefaultSharedPreferences(context);
            }
            if (f128sp != null && sessionSslTicket != null && !strEncryptNoDeps.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sk", sessionSslTicket.secretKey);
                jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, strEncryptNoDeps);
                f128sp.edit().putString(str, jSONObject.toString()).apply();
                ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] putSSLMetaVal sp put", this.mSeq, "key", str, "sslTicket", strEncryptNoDeps);
            }
            return true;
        }
        ALog.m356e("awcn.TnetSpdySession", "[ticket_opt] putSSLMetaVal null", this.mSeq, "key", str, "secretKey", str2, "encryptTicket", strEncryptNoDeps);
        return false;
    }

    public class RequestCallback extends DftSpdyCb {
        public RequestCb callback;
        public Request request;
        public int statusCode = 0;
        public long recDataCount = 0;
        public long rspBodyInflateSize = 0;
        public long recvCallCount = 0;
        public long responseStart = 0;
        public ZstdStreamInflater zstdStreamInflater = null;
        public ZstdDecompressDict zstdDecompressDict = null;
        public ByteArrayOutputStream recData = null;
        public String contentEncoding = null;
        public boolean isZstd = false;
        public boolean isZstdDict = false;
        public String useAsDictionaryStr = null;
        public String LatestDictionaryStr = null;
        public String urlKey = null;
        public ZstdResponseHelper zstdResponseHelper = null;
        public boolean isGzip = false;
        public boolean isGzipDecompressOpend = AwcnConfig.isGzipDecompressOpend();
        public boolean isDecompressOpend = AwcnConfig.isDecompressOpend();
        public boolean isZstdStreamDecompressOpened = AwcnConfig.isZstdStreamDecompressOpened();
        public boolean isZstdDictDecompressOpened = AwcnConfig.isZstdDictDecompressMtopEnable();
        public boolean isSetZstdDictFinish = false;
        public long recDataStart = 0;
        public long chunkCbTime = 0;

        public RequestCallback(Request request, RequestCb requestCb) {
            this.request = request;
            this.callback = requestCb;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0122 A[Catch: Error -> 0x0118, Exception -> 0x011b, TryCatch #2 {Error -> 0x0118, Exception -> 0x011b, blocks: (B:30:0x010f, B:32:0x0113, B:41:0x0122, B:39:0x011e, B:42:0x0129, B:44:0x012d, B:48:0x0145, B:47:0x013c, B:49:0x014d, B:51:0x0153, B:53:0x0176, B:55:0x017b, B:52:0x0169), top: B:67:0x010f }] */
        @Override // org.android.spdy.Spdycb
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, long j, SpdyByteArray spdyByteArray, Object obj) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int dataLength = spdyByteArray.getDataLength();
            if (spdyByteArray.isUseDirectBuffer()) {
                if (spdyByteArray.getByteBuffer() == null) {
                    ALog.m356e("awcn.TnetSpdySession", "spdyDataChunkRecvCB, isTnetRecvUpdate=true, data.getByteBuffer() is null, return", this.request.getSeq(), DinamicConstant.LENGTH_PREFIX, Integer.valueOf(dataLength), "fin", Boolean.valueOf(z), " bizReqId", this.request.f126rs.bizReqId);
                    return;
                } else {
                    dataLength = spdyByteArray.getByteBuffer().limit();
                    ALog.m354d("awcn.TnetSpdySession", "spdyDataChunkRecvCB, isTnetRecvUpdate=true", this.request.getSeq(), DinamicConstant.LENGTH_PREFIX, Integer.valueOf(dataLength), "fin", Boolean.valueOf(z), " bizReqId", this.request.f126rs.bizReqId);
                }
            }
            if (ALog.isPrintLog(1)) {
                ALog.m354d("awcn.TnetSpdySession", "spdyDataChunkRecvCB", this.request.getSeq(), DinamicConstant.LENGTH_PREFIX, Integer.valueOf(dataLength), "fin", Boolean.valueOf(z), " bizReqId", this.request.f126rs.bizReqId);
            }
            RequestStatistic requestStatistic = this.request.f126rs;
            long j2 = dataLength;
            requestStatistic.oneRecMaxDataSize = Math.max(j2, requestStatistic.oneRecMaxDataSize);
            long j3 = this.recvCallCount + 1;
            this.recvCallCount = j3;
            if (z) {
                this.request.f126rs.putExtra("recvCallCount", Long.valueOf(j3));
                this.request.f126rs.putExtra("isUseDirectBuffer", Boolean.valueOf(spdyByteArray.isUseDirectBuffer()));
            }
            this.request.f126rs.recDataSize += j2;
            this.request.f126rs.lastRecvDataTime = System.currentTimeMillis() - this.request.f126rs.sendStart;
            IHeartbeat iHeartbeat = TnetSpdySession.this.heartbeat;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
            this.recDataCount += j2;
            this.recDataStart = jCurrentTimeMillis;
            if (this.callback != null) {
                ByteArray byteArrayCreate = ByteArray.create(0);
                if (this.isDecompressOpend && ((this.isGzipDecompressOpend && this.isGzip) || this.isZstd || this.isZstdDict)) {
                    try {
                        if (!this.isZstdStreamDecompressOpened || !this.isZstd) {
                            if (this.isZstdDict) {
                                zstdStreamDecompress("finDataChunkRecvCB", spdyByteArray, z, dataLength);
                            } else {
                                if (this.recData == null) {
                                    this.recData = new ByteArrayOutputStream((int) (this.request.f126rs.contentLength <= 0 ? 1024L : this.request.f126rs.contentLength * 2));
                                }
                                if (spdyByteArray.isUseDirectBuffer()) {
                                    this.recData.write(ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteBuffer(), dataLength).getBuffer(), 0, dataLength);
                                } else {
                                    this.recData.write(spdyByteArray.getByteArray(), 0, spdyByteArray.getDataLength());
                                }
                                spdyByteArray.recycle();
                                if (z) {
                                    this.request.f126rs.bodyDeflatedRefer = 0;
                                    this.recDataStart = System.currentTimeMillis();
                                    byte[] bArrDecompress = EncodingHelper.decompress(this.contentEncoding, this.recData.toByteArray());
                                    this.request.f126rs.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
                                    this.rspBodyInflateSize += (long) Math.max(bArrDecompress.length, 0);
                                    ByteArray byteArrayRetrieveAndCopy = ByteArrayPool.getInstance().retrieveAndCopy(bArrDecompress, bArrDecompress.length);
                                    this.request.f126rs.bodyDeflatedRet = 1;
                                    this.callback.onDataReceive(byteArrayRetrieveAndCopy, z);
                                    this.recData = null;
                                }
                            }
                        }
                    } catch (Error e) {
                        e = e;
                        RequestStatistic requestStatistic2 = this.request.f126rs;
                        requestStatistic2.bodyDeflatedRet = 0;
                        requestStatistic2.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
                        this.callback.onFinish(-408, "finDataChunkRecvCB error", this.request.f126rs);
                        ALog.m356e("awcn.TnetSpdySession", "finDataChunkRecvCB error=" + e.toString(), this.request.getSeq(), " bizReqId", this.request.f126rs.bizReqId);
                    } catch (Exception e2) {
                        e = e2;
                        RequestStatistic requestStatistic22 = this.request.f126rs;
                        requestStatistic22.bodyDeflatedRet = 0;
                        requestStatistic22.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
                        this.callback.onFinish(-408, "finDataChunkRecvCB error", this.request.f126rs);
                        ALog.m356e("awcn.TnetSpdySession", "finDataChunkRecvCB error=" + e.toString(), this.request.getSeq(), " bizReqId", this.request.f126rs.bizReqId);
                    }
                } else {
                    if (dataLength != 0) {
                        if (spdyByteArray.isUseDirectBuffer()) {
                            byteArrayCreate = ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteBuffer(), dataLength);
                        } else {
                            byteArrayCreate = ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteArray(), spdyByteArray.getDataLength());
                        }
                    }
                    RequestStatistic requestStatistic3 = this.request.f126rs;
                    requestStatistic3.bodyDeflatedRefer = 1;
                    requestStatistic3.bodyDeflatedRet = 1;
                    this.callback.onDataReceive(byteArrayCreate, z);
                    spdyByteArray.recycle();
                }
                TnetSpdySession.this.handleCallbacks(32, null);
            }
            this.chunkCbTime += System.currentTimeMillis() - jCurrentTimeMillis;
        }

        public final void zstdStreamDecompress(String str, SpdyByteArray spdyByteArray, boolean z, int i) {
            int iDecompress;
            ByteArray byteArrayRetrieveAndCopy;
            ZstdResponseHelper zstdResponseHelper;
            if (this.zstdStreamInflater == null) {
                this.zstdStreamInflater = new ZstdStreamInflater();
            }
            try {
                if (this.isZstdDictDecompressOpened && EncodingHelper.isZstdValid() && (zstdResponseHelper = this.zstdResponseHelper) != null && this.isZstdDict && !this.isSetZstdDictFinish) {
                    byte[] dictionary = zstdResponseHelper.getDictionary(this.urlKey, this.request.getSeq());
                    if (this.zstdDecompressDict == null && dictionary != null) {
                        ZstdDecompressDict zstdDecompressDict = new ZstdDecompressDict(dictionary, 0, dictionary.length);
                        this.zstdDecompressDict = zstdDecompressDict;
                        this.zstdStreamInflater.setDict(zstdDecompressDict);
                        ALog.m356e("awcn.TnetSpdySession", "[zstd-d] zstdStreamDecompress zstd dict decompress setDict success!", this.request.getSeq(), new Object[0]);
                    }
                    this.isSetZstdDictFinish = true;
                }
            } catch (Throwable th) {
                ALog.m356e("awcn.TnetSpdySession", "[zstd-d] zstd dict decompress error=" + th.toString(), this.request.getSeq(), new Object[0]);
            }
            if (z && i == 0) {
                if (spdyByteArray.isUseDirectBuffer()) {
                    byteArrayRetrieveAndCopy = ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteBuffer(), i);
                } else {
                    byteArrayRetrieveAndCopy = ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteArray(), spdyByteArray.getDataLength());
                }
                zstdStreamFinish("zstdStreamDecompress_0", byteArrayRetrieveAndCopy);
                return;
            }
            if (spdyByteArray.isUseDirectBuffer()) {
                ByteArray byteArrayRetrieveAndCopy2 = ByteArrayPool.getInstance().retrieveAndCopy(spdyByteArray.getByteBuffer(), i);
                spdyByteArray.recycle();
                this.zstdStreamInflater.setInput(byteArrayRetrieveAndCopy2.getBuffer(), 0, byteArrayRetrieveAndCopy2.getDataLength());
            } else {
                byte[] bArrCopyOf = Arrays.copyOf(spdyByteArray.getByteArray(), spdyByteArray.getDataLength());
                spdyByteArray.recycle();
                this.zstdStreamInflater.setInput(bArrCopyOf, 0, bArrCopyOf.length);
            }
            byte[] bArr = new byte[131072];
            while (true) {
                try {
                    iDecompress = this.zstdStreamInflater.decompress(bArr);
                    this.rspBodyInflateSize += (long) Math.max(iDecompress, 0);
                    if (iDecompress <= 0) {
                        break;
                    }
                    ByteArray byteArrayRetrieveAndCopy3 = ByteArrayPool.getInstance().retrieveAndCopy(bArr, iDecompress);
                    RequestStatistic requestStatistic = this.request.f126rs;
                    requestStatistic.bodyDeflatedRefer = 2;
                    requestStatistic.bodyDeflatedRet = 1;
                    this.callback.onDataReceive(byteArrayRetrieveAndCopy3, z && this.zstdStreamInflater.frameFinished());
                } catch (Exception e) {
                    RequestStatistic requestStatistic2 = this.request.f126rs;
                    requestStatistic2.bodyDeflatedRefer = 2;
                    requestStatistic2.bodyDeflatedRet = 0;
                    requestStatistic2.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
                    this.callback.onFinish(ZipError.MZ_ZIP_DECOMPRESSION_FAILED, str + " zstd stream catch error", this.request.f126rs);
                    String string = e.toString();
                    ALog.m356e("awcn.TnetSpdySession", str + " zstd stream catch error=" + string, this.request.getSeq(), " bizReqId", this.request.f126rs.bizReqId);
                    try {
                        ZstdErrorStatistic zstdErrorStatistic = new ZstdErrorStatistic(this.request.getHost(), this.request.getUrlString(), "nw_zstd_error");
                        int iIndexOf = string.indexOf("errCode=");
                        String strSubstring = "";
                        if (iIndexOf != -1) {
                            strSubstring = string.substring(iIndexOf + 8);
                        }
                        zstdErrorStatistic.errorCode = strSubstring;
                        AppMonitor.getInstance().commitStat(zstdErrorStatistic);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            if (z) {
                zstdStreamFinish("zstdStreamDecompress_2", ByteArrayPool.getInstance().retrieveAndCopy(bArr, iDecompress));
            }
        }

        public final void zstdStreamFinish(String str, ByteArray byteArray) {
            if (this.zstdStreamInflater.frameFinished()) {
                this.zstdStreamInflater.close();
                ZstdDecompressDict zstdDecompressDict = this.zstdDecompressDict;
                if (zstdDecompressDict != null) {
                    zstdDecompressDict.close();
                }
                RequestStatistic requestStatistic = this.request.f126rs;
                requestStatistic.bodyDeflatedRefer = 2;
                requestStatistic.bodyDeflatedRet = 1;
                requestStatistic.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
                this.callback.onDataReceive(byteArray, true);
                ALog.m356e("awcn.TnetSpdySession", str + " zstd stream close ", this.request.getSeq(), new Object[0]);
                return;
            }
            RequestStatistic requestStatistic2 = this.request.f126rs;
            requestStatistic2.bodyDeflatedRefer = 2;
            requestStatistic2.bodyDeflatedRet = 0;
            requestStatistic2.rspDecompressionTime = System.currentTimeMillis() - this.recDataStart;
            this.callback.onFinish(ZipError.MZ_ZIP_UNSUPPORTED_MULTIDISK, str + " zstd stream error", this.request.f126rs);
            ALog.m356e("awcn.TnetSpdySession", str + " zstd stream  error ", this.request.getSeq(), " bizReqId", this.request.f126rs.bizReqId);
            try {
                AppMonitor.getInstance().commitStat(new ZstdErrorStatistic(this.request.getHost(), this.request.getUrlString(), "nw_zstd_error"));
            } catch (Exception unused) {
            }
        }

        @Override // org.android.spdy.Spdycb
        public void spdyStreamCloseCallback(SpdySession spdySession, long j, int i, Object obj, SuperviseData superviseData) {
            String msg;
            if (ALog.isPrintLog(1)) {
                ALog.m354d("awcn.TnetSpdySession", "spdyStreamCloseCallback", this.request.getSeq(), "streamId", Long.valueOf(j), "errorCode", Integer.valueOf(i), " bizReqId", this.request.f126rs.bizReqId);
            }
            if (this.isZstdDictDecompressOpened && EncodingHelper.isZstdValid() && this.zstdResponseHelper != null) {
                ALog.m356e("awcn.TnetSpdySession", "[zstd-d] dueToZstdLinkDictionary!", this.request.getSeq(), new Object[0]);
                this.zstdResponseHelper.dueToLinkDictionary(this.urlKey, this.request.getSeq());
            }
            if (i == 0) {
                msg = "SUCCESS";
            } else {
                this.statusCode = -304;
                msg = ErrorConstant.formatMsg(-304, String.valueOf(i));
                if (i != -2005) {
                    AppMonitor.getInstance().commitStat(new ExceptionStatistic(-300, msg, this.request.f126rs, null));
                }
                ALog.m356e("awcn.TnetSpdySession", "spdyStreamCloseCallback error", this.request.getSeq(), "session", TnetSpdySession.this.mSeq, "status code", Integer.valueOf(i), MonitorItemConstants.KEY_URL, this.request.getHttpUrl().simpleUrlString(), " bizReqId", this.request.f126rs.bizReqId);
            }
            RequestStatistic requestStatistic = this.request.f126rs;
            int i2 = requestStatistic.bodyDeflatedRefer;
            if (i2 == 0 || i2 == 2) {
                requestStatistic.bodyDeflatedType = EncodingHelper.getBodyDeflatedType(this.contentEncoding);
            }
            this.request.f126rs.tnetErrorCode = i;
            setStatisticData(superviseData, this.statusCode, msg);
            RequestCb requestCb = this.callback;
            if (requestCb != null) {
                requestCb.onFinish(this.statusCode, msg, this.request.f126rs);
            }
            if (AwcnConfig.isZstdDictDecompressMtopEnable() && EncodingHelper.isZstdValid()) {
                Request request = this.request;
                RequestStatistic requestStatistic2 = request.f126rs;
                if (requestStatistic2.bodyDeflatedRet == 0 && requestStatistic2.bodyDeflatedType == 4) {
                    ZstdDictHelper.updateZstdDictFail(this.urlKey, request.getSeq());
                }
            }
            if (i == -2004) {
                if (!TnetSpdySession.this.mHasUnrevPing) {
                    TnetSpdySession.this.ping(true);
                }
                if (TnetSpdySession.access$1504(TnetSpdySession.this) >= 2) {
                    ConnEvent connEvent = new ConnEvent();
                    connEvent.isSuccess = false;
                    connEvent.isAccs = TnetSpdySession.this.isAccs;
                    TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                    connEvent.isTunnel = tnetSpdySession.isTunnel;
                    connEvent.isForceCell = tnetSpdySession.forceCellular;
                    connEvent.useProxyStrategy = TnetSpdySession.this.useProxyStrategy;
                    StrategyCenter.getInstance().notifyConnEvent(TnetSpdySession.this.mRealHost, TnetSpdySession.this.mConnStrategy, connEvent);
                    TnetSpdySession.this.close(true, "continuous -2004");
                }
            }
        }

        public final void setStatisticData(SuperviseData superviseData, int i, String str) {
            try {
                this.request.f126rs.rspEnd = System.currentTimeMillis();
                this.request.f126rs.chunkCbTime = this.chunkCbTime;
                AnalysisFactory.getV3Instance().log(this.request.f126rs.span, "netRspRecvEnd", null);
                if (this.request.f126rs.isDone.get()) {
                    return;
                }
                RequestStatistic requestStatistic = this.request.f126rs;
                requestStatistic.sessionCloseReason = TnetSpdySession.this.mSessionStat.closeReason;
                if (i > 0) {
                    requestStatistic.ret = 1;
                    TnetSpdySession.this.isRequestSuccess = true;
                }
                this.request.f126rs.statusCode = i;
                this.request.f126rs.msg = str;
                if (superviseData != null) {
                    RequestStatistic requestStatistic2 = this.request.f126rs;
                    if (requestStatistic2.bodyDeflatedRefer == 1) {
                        requestStatistic2.bodyDeflatedType = superviseData.bodyDeflatedType;
                    }
                    requestStatistic2.fecRecoverCnt = superviseData.fecRecoverCnt;
                    this.request.f126rs.fecProtected = superviseData.fecProtected;
                    RequestStatistic requestStatistic3 = this.request.f126rs;
                    requestStatistic3.externInfo = superviseData.externInfo;
                    requestStatistic3.streamId = superviseData.streamId;
                    requestStatistic3.rspEnd = superviseData.responseEnd;
                    this.request.f126rs.rspDecompressionTime = superviseData.rspDecompressionTime;
                    RequestStatistic requestStatistic4 = this.request.f126rs;
                    if (requestStatistic4.waitConnectStat == -1) {
                        requestStatistic4.waitConnectStat = superviseData.waitConnectStat;
                    }
                    requestStatistic4.tnetSendStart = superviseData.sendStart;
                    this.request.f126rs.tnetStreamPktSendStart = superviseData.streamPktSendStart;
                    this.request.f126rs.tnetStreamPktRecvStart = superviseData.streamPktRecvStart;
                    this.request.f126rs.tnetStreamRecvStart = superviseData.streamRecvStart;
                    this.request.f126rs.tnetResponseStart = superviseData.responseStart;
                    this.request.f126rs.sendBeforeTime = superviseData.sendStart - superviseData.requestStart;
                    RequestStatistic requestStatistic5 = this.request.f126rs;
                    requestStatistic5.sendDataTime = superviseData.sendEnd - requestStatistic5.sendStart;
                    long j = superviseData.responseStart;
                    long j2 = superviseData.sendEnd;
                    if (j - j2 > 0) {
                        this.request.f126rs.firstDataTime = j - j2;
                        RequestStatistic requestStatistic6 = this.request.f126rs;
                        requestStatistic6.putExtra("firstDataChunkTime", Long.valueOf(requestStatistic6.firstChunkTime - superviseData.responseStart));
                        this.request.f126rs.putExtra("streamH2bTime", Long.valueOf(superviseData.streamRecvBodyStart - superviseData.streamRecvStart));
                        this.request.f126rs.putExtra("rspH2bTime", Long.valueOf(superviseData.responseBodyStart - superviseData.responseStart));
                        RequestStatistic requestStatistic7 = this.request.f126rs;
                        requestStatistic7.putExtra("rspCbH2bTime", Long.valueOf(requestStatistic7.firstChunkTime - this.responseStart));
                        this.request.f126rs.putExtra("fbTimeTrace", superviseData.streamRecvStart + "-" + superviseData.responseStart + "-" + this.responseStart + "-" + superviseData.streamRecvBodyStart + "-" + superviseData.responseBodyStart + "-" + this.request.f126rs.firstChunkTime + "|" + this.request.f126rs.responseCbStart);
                    }
                    long j3 = superviseData.responseEnd;
                    long j4 = superviseData.responseStart;
                    if (j3 - j4 > 0) {
                        this.request.f126rs.recDataTime = j3 - j4;
                    } else if (this.responseStart != 0) {
                        this.request.f126rs.recDataTime = System.currentTimeMillis() - this.responseStart;
                    }
                    this.request.f126rs.putExtra("tnetExternStat", superviseData.getExternStat());
                    this.request.f126rs.putExtra("recvBodyTime", Long.valueOf(superviseData.responseEnd - superviseData.responseBodyStart));
                    this.request.f126rs.tnetTotalTime = superviseData.responseEnd - superviseData.requestStart;
                    this.request.f126rs.streamTotalTime = superviseData.responseEnd - superviseData.sendStart;
                    this.request.f126rs.streamRecvTime = superviseData.streamRecvTime;
                    this.request.f126rs.sendDataSize = superviseData.bodySize + superviseData.compressSize;
                    this.request.f126rs.recDataSize = this.recDataCount + ((long) superviseData.recvUncompressSize);
                    this.request.f126rs.reqHeadInflateSize = superviseData.uncompressSize;
                    this.request.f126rs.reqHeadDeflateSize = superviseData.compressSize;
                    if (this.request.f126rs.reqBodyInflateSize <= 0) {
                        this.request.f126rs.reqBodyInflateSize = superviseData.bodySize;
                    }
                    if (this.request.f126rs.reqBodyDeflateSize <= 0) {
                        this.request.f126rs.reqBodyDeflateSize = superviseData.bodySize;
                    }
                    this.request.f126rs.rspHeadDeflateSize = superviseData.recvCompressSize;
                    this.request.f126rs.rspHeadInflateSize = superviseData.recvUncompressSize;
                    RequestStatistic requestStatistic8 = this.request.f126rs;
                    if (requestStatistic8.bodyDeflatedRefer != 1) {
                        requestStatistic8.rspBodyDeflateSize = this.recDataCount;
                        this.request.f126rs.rspBodyInflateSize = this.rspBodyInflateSize;
                    } else {
                        requestStatistic8.rspBodyDeflateSize = superviseData.recvBodySize;
                        this.request.f126rs.rspBodyInflateSize = this.recDataCount;
                    }
                    if (this.request.f126rs.contentLength == 0) {
                        this.request.f126rs.contentLength = superviseData.originContentLength;
                    }
                    SessionStatistic sessionStatistic = TnetSpdySession.this.mSessionStat;
                    sessionStatistic.recvSizeCount += (long) (superviseData.recvBodySize + superviseData.recvCompressSize);
                    sessionStatistic.sendSizeCount += (long) (superviseData.bodySize + superviseData.compressSize);
                    RequestStatistic requestStatistic9 = this.request.f126rs;
                    requestStatistic9.srtt = superviseData.srtt;
                    requestStatistic9.minRtt = superviseData.minRtt;
                    requestStatistic9.connInFlight = superviseData.connInFlight;
                    requestStatistic9.recvLimitBps = superviseData.rateLimit;
                    try {
                        requestStatistic9.pktRetransRate = (((double) superviseData.streamPktRetrans) * 1.0d) / ((double) superviseData.streamPktSend);
                    } catch (Throwable th) {
                        ALog.m356e("awcn.TnetSpdySession", "spdyStreamCloseCallback, data pktRetransRate error=" + th.toString(), this.request.getSeq(), "session", TnetSpdySession.this.mSeq);
                    }
                    SRttMonitor.putDomainSRtt(this.request.getHost(), superviseData.srtt);
                    if (TnetSpdySession.this.mConnType.isHTTP3() && TnetSpdySession.this.isTunnel) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("0RTTStatus", superviseData.tunnel0RTTStatus);
                            jSONObject.put("degraded", superviseData.tunnelDegraded);
                            jSONObject.put("errorCode", superviseData.tunnelErrorCode);
                            jSONObject.put("retryTimes", superviseData.tunnelRetryTimes);
                            jSONObject.put("tunnelType", superviseData.tunnelType);
                            if (TnetSpdySession.this.tunnelInfo != null) {
                                jSONObject.put(TbAuthConstants.f4322IP, TnetSpdySession.this.tunnelInfo.get(TbAuthConstants.f4322IP));
                                jSONObject.put(InnoMain.INNO_KEY_CID, TnetSpdySession.this.tunnelInfo.get(InnoMain.INNO_KEY_CID));
                            }
                            this.request.f126rs.tunnelInfo = jSONObject.toString();
                        } catch (Exception e) {
                            ALog.m355e("awcn.TnetSpdySession", "[Tunnel Info Error]", TnetSpdySession.this.mSeq, e, " bizReqId", this.request.f126rs.bizReqId);
                        }
                    }
                    if (TnetSpdySession.this.mConnType.isHTTP3()) {
                        TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                        int i2 = superviseData.reqMultipathStatus;
                        tnetSpdySession.isUseMPQuic = i2 == 1 || i2 == 2;
                        this.request.f126rs.isUseMPQuic = TnetSpdySession.this.isUseMPQuic;
                        RequestStatistic requestStatistic10 = this.request.f126rs;
                        TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                        requestStatistic10.isMPQuic = tnetSpdySession2.mSessionStat.isMPQuic;
                        requestStatistic10.mpquicStatus = superviseData.reqMultipathStatus;
                        requestStatistic10.mpquicSendWeight = superviseData.defaultPathSendWeight;
                        requestStatistic10.mpquicRecvWeight = superviseData.defaultPathRecvWeight;
                        if (tnetSpdySession2.isUseMPQuic && GlobalAppRuntimeInfo.isAppBackground()) {
                            ALog.m356e("awcn.TnetSpdySession", "[setStatisticData]mpquic use in background.", TnetSpdySession.this.mSeq, " bizReqId", this.request.f126rs.bizReqId);
                        }
                    }
                    ALog.m356e("awcn.TnetSpdySession", "[falcoId:" + this.request.f126rs.falcoId + "] [setStatisticData]", this.request.getSeq(), "tnetStat", superviseData.superviseDataToString(), "session", TnetSpdySession.this.mSeq, " bizReqId", this.request.f126rs.bizReqId);
                }
            } catch (Exception unused) {
            }
        }

        @Override // org.android.spdy.Spdycb
        public void spdyOnStreamResponse(SpdySession spdySession, long j, Map<String, List<String>> map, Object obj) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.responseStart = jCurrentTimeMillis;
            this.request.f126rs.rspStart = jCurrentTimeMillis;
            RequestStatistic requestStatistic = this.request.f126rs;
            requestStatistic.firstDataTime = this.responseStart - requestStatistic.sendStart;
            this.statusCode = HttpHelper.parseStatusCode(map);
            TnetSpdySession.this.requestTimeoutCount = 0;
            ALog.m357i("awcn.TnetSpdySession", "", this.request.getSeq(), "statusCode", Integer.valueOf(this.statusCode), " bizReqId", this.request.f126rs.bizReqId);
            ALog.m357i("awcn.TnetSpdySession", "", this.request.getSeq(), "response headers", map, " bizReqId", this.request.f126rs.bizReqId);
            String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, Constants.Protocol.CONTENT_ENCODING);
            this.contentEncoding = singleHeaderFieldByKey;
            this.request.f126rs.contentEncoding = singleHeaderFieldByKey;
            this.request.f126rs.contentLength = HttpHelper.parseContentLength(map);
            this.isZstd = "zstd".equalsIgnoreCase(this.contentEncoding);
            this.request.f126rs.isZstdNotReadyUse = !EncodingHelper.isZstdValid() && this.isZstd;
            this.isGzip = "gzip".equalsIgnoreCase(this.contentEncoding);
            this.isZstdDict = "zstd-d".equalsIgnoreCase(this.contentEncoding);
            this.useAsDictionaryStr = HttpHelper.getSingleHeaderFieldByKey(map, "Use-As-Dictionary");
            this.LatestDictionaryStr = HttpHelper.getSingleHeaderFieldByKey(map, "Latest-Dictionary");
            String str = this.request.getHttpUrl().host() + this.request.getHttpUrl().path();
            this.urlKey = str;
            DispatchZstdDictEvent dispatchZstdDictEvent = ZstdDictHelper.getDispatchZstdDictEvent(str, this.request.f126rs.isZstdDictFlag == 1, this.request.f126rs.contentEncoding, this.useAsDictionaryStr, this.LatestDictionaryStr, this.request.getSeq());
            if (dispatchZstdDictEvent != null) {
                this.zstdResponseHelper = new ZstdResponseHelper().parseZstdResponseHeader(dispatchZstdDictEvent.urlKey, dispatchZstdDictEvent.contentEncodeStr, dispatchZstdDictEvent.useAsDictionaryStr, dispatchZstdDictEvent.LatestDictionaryStr, this.request.getSeq());
            }
            if (this.contentEncoding != null && (this.isZstd || this.isGzip || this.isZstdDict)) {
                ALog.m356e("awcn.TnetSpdySession", "spdyOnStreamResponse contentEncoding=" + this.contentEncoding + " ,contentLength=" + this.request.f126rs.contentLength, this.request.getSeq(), " bizReqId", this.request.f126rs.bizReqId);
                HttpHelper.removeHeaderFiledByKey(map, Constants.Protocol.CONTENT_ENCODING);
                HttpHelper.removeHeaderFiledByKey(map, Constants.Protocol.CONTENT_LENGTH);
                if (this.isZstd || this.isZstdDict) {
                    this.zstdStreamInflater = new ZstdStreamInflater();
                }
            }
            RequestCb requestCb = this.callback;
            if (requestCb != null) {
                requestCb.onResponseCode(this.statusCode, HttpHelper.cloneMap(map));
            }
            TnetSpdySession.this.handleCallbacks(16, null);
            this.request.f126rs.server_cc = HttpHelper.getSingleHeaderFieldByKey(map, "quic_co_tags");
            this.request.f126rs.contentType = HttpHelper.getSingleHeaderFieldByKey(map, "Content-Type");
            this.request.f126rs.serverRT = HttpHelper.parseServerRT(map, 1);
            this.request.f126rs.serverBRT = HttpHelper.parseServerRT(map, 2);
            this.request.f126rs.eagleEyeId = HttpHelper.parseEagleId(map);
            this.request.f126rs.isHitCache = HttpHelper.parseCache(map);
            this.request.f126rs.hitCache = HttpHelper.parseXCache(map);
            this.request.f126rs.via = HttpHelper.parseVia(map);
            TnetSpdySession.this.handleResponseCode(this.request, this.statusCode);
            TnetSpdySession.this.handleResponseHeaders(this.request, map);
            IHeartbeat iHeartbeat = TnetSpdySession.this.heartbeat;
            if (iHeartbeat != null) {
                iHeartbeat.reSchedule();
            }
        }
    }
}
