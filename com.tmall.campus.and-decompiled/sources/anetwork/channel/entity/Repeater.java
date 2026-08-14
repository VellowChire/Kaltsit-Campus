package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.detect.NetworkDetector;
import anet.channel.flow.FlowStatHelper;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.fulltrace.SceneInfo;
import anet.channel.monitor.caton.CatonStatHelper;
import anet.channel.statist.BackgroundStatistic;
import anet.channel.statist.BlockingSceneStat;
import anet.channel.statist.CatonStatistic;
import anet.channel.statist.LongRequestMonitorStat;
import anet.channel.statist.MultiPathStatistic;
import anet.channel.statist.RequestBodyCompressStat;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestMonitorFullSampling;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.VpnFastDegradeStatistic;
import anet.channel.statist.WifiFgUseCellReqStatic;
import anet.channel.statist.ZstdErrorStatistic;
import anet.channel.status.NetworkFullLowLatency;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.ParcelableHeader;
import anetwork.channel.aidl.ParcelableNetworkListener;
import anetwork.channel.aidl.adapter.ParcelableInputStreamImpl;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.monitor.NetworkMetricsMonitor;
import anetwork.channel.monitor.NetworkQoSCenter;
import anetwork.channel.monitor.RRPSpeedCalculator;
import anetwork.channel.monitor.WifiFgDetector;
import anetwork.channel.stat.NetworkStat;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p115b.C4541e;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: loaded from: classes.dex */
public class Repeater implements Callback {
    public static AtomicLong requestingCount = new AtomicLong(0);
    public boolean bInputStreamListener;
    public RequestConfig config;
    public ParcelableNetworkListener mListenerWrapper;
    public String seqNo;
    public ParcelableInputStreamImpl inputStream = null;
    public long responseCbStart = 0;
    public long responseStartTime = -1;
    public long responseCbTime = -1;
    public long cbTime = 0;

    public Repeater(ParcelableNetworkListener parcelableNetworkListener, RequestConfig requestConfig) {
        this.bInputStreamListener = false;
        this.mListenerWrapper = parcelableNetworkListener;
        this.config = requestConfig;
        if (parcelableNetworkListener != null) {
            try {
                if ((parcelableNetworkListener.getListenerState() & 8) != 0) {
                    this.bInputStreamListener = true;
                }
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // anetwork.channel.interceptor.Callback
    public void onResponseCode(final int i, final Map<String, List<String>> map) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.Repeater", "[onResponseCode]", this.seqNo, new Object[0]);
        }
        this.responseStartTime = System.currentTimeMillis();
        final ParcelableNetworkListener parcelableNetworkListener = this.mListenerWrapper;
        if (parcelableNetworkListener != null) {
            dispatchCallBack(new Runnable() { // from class: anetwork.channel.entity.Repeater.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Repeater.this.responseCbStart = System.currentTimeMillis();
                        Repeater repeater = Repeater.this;
                        repeater.responseCbTime = repeater.responseCbStart - Repeater.this.responseStartTime;
                        parcelableNetworkListener.onResponseCode(i, new ParcelableHeader(i, map));
                        Repeater.this.cbTime = 0L;
                        Repeater.this.cbTime += System.currentTimeMillis() - Repeater.this.responseCbStart;
                    } catch (RemoteException unused) {
                    }
                }
            });
        }
    }

    @Override // anetwork.channel.interceptor.Callback
    public void onDataReceiveSize(final int i, final int i2, final ByteArray byteArray) {
        if (byteArray != null) {
            NetworkQoSCenter.getInstance().update(this.config.getHost(), System.currentTimeMillis(), byteArray.getDataLength());
            RRPSpeedCalculator.getInstance().receive(byteArray.getDataLength());
        }
        final ParcelableNetworkListener parcelableNetworkListener = this.mListenerWrapper;
        if (parcelableNetworkListener != null) {
            dispatchCallBack(new Runnable() { // from class: anetwork.channel.entity.Repeater.2
                @Override // java.lang.Runnable
                public void run() {
                    if (Repeater.this.bInputStreamListener) {
                        try {
                            if (Repeater.this.inputStream == null) {
                                Repeater.this.inputStream = new ParcelableInputStreamImpl();
                                Repeater.this.inputStream.init(Repeater.this.config, i2);
                                Repeater.this.inputStream.write(byteArray);
                                parcelableNetworkListener.onInputStreamGet(Repeater.this.inputStream);
                            } else {
                                Repeater.this.inputStream.write(byteArray);
                            }
                            return;
                        } catch (Throwable th) {
                            ALog.m356e("anet.Repeater", "[onDataReceiveSize] fail!", Repeater.this.seqNo, C4541e.f11120a, th);
                            if (Repeater.this.inputStream != null) {
                                try {
                                    ALog.m356e("anet.Repeater", "[onDataReceiveSize] fail! close", Repeater.this.seqNo, C4541e.f11120a, th);
                                    Repeater.this.inputStream.close();
                                } catch (RemoteException unused) {
                                    ALog.m356e("anet.Repeater", "[onDataReceiveSize] fail! close error ", Repeater.this.seqNo, C4541e.f11120a, th);
                                }
                            }
                            StackTraceElement[] stackTrace = th.getStackTrace();
                            if (stackTrace != null) {
                                for (int i3 = 0; i3 < stackTrace.length && i3 <= 40; i3++) {
                                    ALog.m356e("anet.Repeater", "[onDataReceiveSize] fail! i=" + i3, Repeater.this.seqNo, "str1", stackTrace[i3].toString());
                                }
                                return;
                            }
                            return;
                        }
                    }
                    DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent(i, byteArray.getDataLength(), i2, byteArray.getBuffer(), byteArray.getRangeIndex());
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (i == 1) {
                            Repeater.this.config.f160rs.putExtra("firstDataCbTime", Long.valueOf(System.currentTimeMillis() - Repeater.this.responseStartTime));
                        }
                        parcelableNetworkListener.onDataReceived(defaultProgressEvent);
                        Repeater.this.cbTime += System.currentTimeMillis() - jCurrentTimeMillis;
                    } catch (RemoteException e) {
                        ALog.m356e("anet.Repeater", "[onDataReceiveSize] fail!", Repeater.this.seqNo, C4541e.f11120a, e);
                    }
                }
            });
        }
    }

    @Override // anetwork.channel.interceptor.Callback
    public void onFinish(final DefaultFinishEvent defaultFinishEvent) {
        final ParcelableNetworkListener parcelableNetworkListener = this.mListenerWrapper;
        if (parcelableNetworkListener != null) {
            Runnable runnable = new Runnable() { // from class: anetwork.channel.entity.Repeater.3
                @Override // java.lang.Runnable
                public void run() {
                    int i;
                    long j;
                    DefaultFinishEvent defaultFinishEvent2 = defaultFinishEvent;
                    if (defaultFinishEvent2 != null) {
                        defaultFinishEvent2.setContext(null);
                    }
                    int i2 = 0;
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        RequestStatistic requestStatistic = defaultFinishEvent.f157rs;
                        NetworkQoSCenter networkQoSCenter = NetworkQoSCenter.getInstance();
                        double bandwidth = networkQoSCenter.getBandwidth(0, 0, null);
                        double bandwidth2 = networkQoSCenter.getBandwidth(0, 1, null);
                        double bandwidth3 = networkQoSCenter.getBandwidth(1, 0, Repeater.this.config.getHost());
                        try {
                            double bandwidth4 = networkQoSCenter.getBandwidth(1, 1, Repeater.this.config.getHost());
                            i2 = 0;
                            ALog.m356e("anet.Repeater", "[onFinish] GA=[" + bandwidth + "], GP=[" + bandwidth2 + "], HA=[" + bandwidth3 + "], HP=[" + bandwidth4 + "], host=" + Repeater.this.config.getHost(), Repeater.this.seqNo, new Object[0]);
                            if (requestStatistic != null) {
                                requestStatistic.rspCbStart = jCurrentTimeMillis;
                                requestStatistic.responseCbStart = Repeater.this.responseCbStart;
                                requestStatistic.responseCbTime = Repeater.this.responseCbTime;
                                AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspCbStart", null);
                                requestStatistic.lastProcessTime = jCurrentTimeMillis - requestStatistic.rspEnd;
                                requestStatistic.oneWayTime = requestStatistic.retryCostTime + (jCurrentTimeMillis - requestStatistic.start);
                                StringBuilder sb = new StringBuilder();
                                sb.append(requestStatistic.mtopZstdDictEnable);
                                sb.append("-");
                                sb.append(requestStatistic.isZstdDictFlag);
                                sb.append("-");
                                sb.append(requestStatistic.useZstdDict);
                                sb.append("-");
                                sb.append(requestStatistic.addSecAvailableDict);
                                sb.append("-");
                                sb.append(requestStatistic.bodyDeflatedType == 4 ? 1 : 0);
                                requestStatistic.zstddFlag = sb.toString();
                                requestStatistic.timeTrace = requestStatistic.getTimeTrace();
                                defaultFinishEvent.getStatisticData().filledBy(requestStatistic);
                                if (requestStatistic.firstDataTime <= 0 || requestStatistic.serverRT <= 0) {
                                    j = jCurrentTimeMillis;
                                } else {
                                    j = jCurrentTimeMillis;
                                    NetworkDetector.getRTTDetector().recordRTT(requestStatistic.host, 2, requestStatistic.firstDataTime - requestStatistic.serverRT);
                                }
                                requestStatistic.gaw = bandwidth;
                                requestStatistic.gpw = bandwidth2;
                                requestStatistic.haw = bandwidth3;
                                requestStatistic.hpw = bandwidth4;
                            } else {
                                j = jCurrentTimeMillis;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            parcelableNetworkListener.onFinished(defaultFinishEvent);
                            Repeater.this.cbTime += System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (requestStatistic != null) {
                                requestStatistic.cbTime = Repeater.this.cbTime;
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                requestStatistic.rspCbEnd = jCurrentTimeMillis3;
                                AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspCbEnd", null);
                                requestStatistic.callbackTime = jCurrentTimeMillis3 - j;
                                if (requestStatistic.ret == 1 && "no network".equals(requestStatistic.netType)) {
                                    requestStatistic.netType = NetworkStatusHelper.getNetworkSubType();
                                }
                                AnalysisFactory.getInstance().commitRequest(requestStatistic.falcoId, requestStatistic);
                                AnalysisFactory.getV3Instance().finishRequest(requestStatistic.span, requestStatistic);
                            }
                            if (Repeater.this.inputStream != null) {
                                Repeater.this.inputStream.writeEnd();
                            }
                            if (requestStatistic == null) {
                                return;
                            }
                            i = 0;
                            try {
                                ALog.m356e("anet.Repeater", "[falcoId:" + requestStatistic.falcoId + "]end, " + requestStatistic.toString(), Repeater.this.seqNo, new Object[0]);
                                AnalysisFactory.getV3Instance().log(requestStatistic.span, "netFinish", requestStatistic.toString());
                                CopyOnWriteArrayList<String> bucketInfo = GlobalAppRuntimeInfo.getBucketInfo();
                                if (bucketInfo != null) {
                                    int size = bucketInfo.size();
                                    for (int i3 = 0; i3 < size - 1; i3 += 2) {
                                        requestStatistic.putExtra(bucketInfo.get(i3), bucketInfo.get(i3 + 1));
                                    }
                                }
                                if (GlobalAppRuntimeInfo.isAppBackground()) {
                                    requestStatistic.putExtra("restrictBg", Integer.valueOf(NetworkStatusHelper.getRestrictBackgroundStatus()));
                                }
                                if (AwcnConfig.isWifiUnavailableUseCellOptOpened() && !requestStatistic.isSetForceCell && !requestStatistic.useWifiFgForceCell) {
                                    WifiFgDetector.updateWifiFgDetect(defaultFinishEvent.getHttpCode(), requestStatistic.host, requestStatistic.isWifi, requestStatistic.forceCellular);
                                    requestStatistic.useWifiFgForceCell = true;
                                }
                                SceneInfo sceneInfo = AnalysisFactory.getInstance().getSceneInfo();
                                if (sceneInfo != null) {
                                    ALog.m357i("anet.Repeater", sceneInfo.toString(), Repeater.this.seqNo, new Object[0]);
                                    long j2 = requestStatistic.start;
                                    long j3 = sceneInfo.appLaunchTime;
                                    requestStatistic.sinceInitTime = j2 - j3;
                                    int i4 = sceneInfo.startType;
                                    requestStatistic.startType = i4;
                                    if (i4 != 1) {
                                        requestStatistic.sinceLastLaunchTime = j3 - sceneInfo.lastLaunchTime;
                                    }
                                    requestStatistic.deviceLevel = sceneInfo.deviceLevel;
                                    requestStatistic.isFromExternal = sceneInfo.isUrlLaunch ? 1 : 0;
                                    requestStatistic.speedBucket = sceneInfo.speedBucket;
                                    requestStatistic.abTestBucket = sceneInfo.abTestBucket;
                                }
                                if (requestStatistic.start > 0 && GlobalAppRuntimeInfo.getInitTime() > 0 && requestStatistic.start > GlobalAppRuntimeInfo.getInitTime()) {
                                    requestStatistic.sinceNetworkInitTime = requestStatistic.start - GlobalAppRuntimeInfo.getInitTime();
                                }
                                requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                                requestStatistic.userInfo = Repeater.this.config.getRequestProperty("RequestUserInfo");
                                if ((requestStatistic.ret == 0 || (requestStatistic.oneWayTime >= C3774b.f5560a && !"mtlexternal.alibabausercontent.com".equalsIgnoreCase(requestStatistic.host))) && "fg".equals(requestStatistic.isBg) && requestStatistic.recvLimitBps <= 0 && !requestStatistic.host.endsWith(".tdum.alibaba.com")) {
                                    CatonStatHelper.updateCatonCount();
                                    AppMonitor.getInstance().commitStat(new CatonStatistic(requestStatistic));
                                }
                                if (requestStatistic.isZstdNotReadyUse) {
                                    ZstdErrorStatistic zstdErrorStatistic = new ZstdErrorStatistic(requestStatistic.host, requestStatistic.url, "zstd-remote");
                                    zstdErrorStatistic.isZstdNotReadyUse = 1;
                                    AppMonitor.getInstance().commitStat(zstdErrorStatistic);
                                }
                                if (!requestStatistic.isDetectReq) {
                                    AppMonitor.getInstance().commitStat(requestStatistic);
                                }
                                FlowStatHelper.dueToTrafficData(requestStatistic);
                                if (AwcnConfig.isWifiUnavailableUseCellOptOpened() && requestStatistic.isDetectReq) {
                                    AppMonitor.getInstance().commitStat(new WifiFgUseCellReqStatic(requestStatistic, "wifi_fg_cell_req"));
                                }
                                NetworkMetricsMonitor.updateMetrics(requestStatistic.ret == 0, "heic.alicdn.com".equalsIgnoreCase(requestStatistic.host) || "gw.alicdn.com".equalsIgnoreCase(requestStatistic.host), requestStatistic.srtt, requestStatistic.firstDataTime - requestStatistic.serverRT, requestStatistic.pktRetransRate, Repeater.this.seqNo);
                                if (requestStatistic.useMultiPath == 1) {
                                    AppMonitor.getInstance().commitStat(new MultiPathStatistic(requestStatistic));
                                }
                                if (requestStatistic.useVpnFastDegrade == 1 || requestStatistic.isVpn || requestStatistic.isProxy) {
                                    AppMonitor.getInstance().commitStat(new VpnFastDegradeStatistic(requestStatistic));
                                }
                                if ("bg".equalsIgnoreCase(requestStatistic.isBg)) {
                                    AppMonitor.getInstance().commitStat(new BackgroundStatistic(requestStatistic));
                                }
                                if (AwcnConfig.isUplinkEncodeOpened() && Repeater.this.config.isRequestUplinkEncodeEnable(0) && AwcnConfig.isHostInUplinkEncodeHostWhiteList(requestStatistic.host) && requestStatistic.requestBodyCompressType != null) {
                                    RequestBodyCompressStat requestBodyCompressStat = new RequestBodyCompressStat(requestStatistic.host, requestStatistic.url, requestStatistic.requestBodyCompressRet, requestStatistic.requestBodyCompressType, requestStatistic.requestBodyCompressCostTime, requestStatistic.requestBodyByteTime, requestStatistic.reqBodyInflateSize, requestStatistic.reqBodyDeflateSize, requestStatistic.isUplinkEncodeUpdateOpened);
                                    AppMonitor.getInstance().commitStat(requestBodyCompressStat);
                                    ALog.m356e("anet.Repeater", "commitStat RequestBodyCompressStat =" + requestBodyCompressStat.toString(), Repeater.this.seqNo, new Object[0]);
                                }
                                if (requestStatistic.isBlockingScene) {
                                    try {
                                        AppMonitor.getInstance().commitStat(new BlockingSceneStat(requestStatistic));
                                    } catch (Exception unused) {
                                    }
                                }
                                NetworkAnalysis.getInstance().commitFlow(requestStatistic);
                                Repeater.requestingCount.decrementAndGet();
                                requestStatistic.reqCount = Repeater.requestingCount.get();
                                i = 0;
                                ALog.m356e("anet.Repeater", "reqCount= " + requestStatistic.reqCount, Repeater.this.seqNo, new Object[0]);
                                if (requestStatistic.forceCellular > 0) {
                                    GlobalAppRuntimeInfo.showUserToast();
                                }
                                boolean zEqualsIgnoreCase = Pinger.PING_REQUEST.equalsIgnoreCase(requestStatistic.lowLatencyType);
                                NetworkFullLowLatency.finishTask(zEqualsIgnoreCase, Repeater.this.seqNo);
                                if (NetworkConfigCenter.isRequestInMonitorList(requestStatistic) || NetworkConfigCenter.isBizInMonitorRequestList(requestStatistic.bizId) || requestStatistic.isInternalAddr == 0 || AwcnConfig.isUrlInMonitorRequestList(requestStatistic.url) || zEqualsIgnoreCase) {
                                    AppMonitor.getInstance().commitStat(new RequestMonitorFullSampling(requestStatistic));
                                }
                                try {
                                    String str = requestStatistic.f142ip;
                                    JSONObject jSONObject = requestStatistic.extra;
                                    String strOptString = jSONObject == null ? null : jSONObject.optString("firstIp");
                                    if (Utils.isIPV6Address(str) || Utils.isIPV6Address(strOptString)) {
                                        AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                                    }
                                } catch (Exception unused2) {
                                }
                                NetworkStat.getNetworkStat().put(Repeater.this.config.getUrlString(), defaultFinishEvent.getStatisticData());
                                NetworkDetector.commitDetect(requestStatistic);
                                Repeater.this.checkLongRequest(requestStatistic);
                                return;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = i2;
                    }
                    ALog.m356e("anet.Repeater", "[onFinish] fail!", Repeater.this.seqNo, C4541e.f11120a, th);
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    if (stackTrace != null) {
                        for (int i5 = i; i5 < stackTrace.length && i5 <= 40; i5++) {
                            ALog.m356e("anet.Repeater", "[onFinish] fail! i=" + i5, Repeater.this.seqNo, "str1", stackTrace[i5].toString());
                        }
                    }
                }
            };
            RequestStatistic requestStatistic = defaultFinishEvent.f157rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
                AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspCbDispatch", null);
            }
            dispatchCallBack(runnable);
        }
        this.mListenerWrapper = null;
    }

    public final void dispatchCallBack(Runnable runnable) {
        if (this.config.isSyncRequest()) {
            runnable.run();
        } else {
            String str = this.seqNo;
            RepeatProcessor.submitTask(str != null ? str.hashCode() : hashCode(), runnable);
        }
    }

    public void setSeqNo(String str) {
        this.seqNo = str;
    }

    public final void checkLongRequest(final RequestStatistic requestStatistic) {
        if (NetworkConfigCenter.isLongRequestMonitorEnable()) {
            ThreadPoolExecutorFactory.submitRequestMonitorTask(new Runnable() { // from class: anetwork.channel.entity.Repeater.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Repeater.this.doCheckLongRequestTask(requestStatistic);
                    } catch (Exception e) {
                        ALog.m355e("anet.Repeater", "[checkLongRequet]error", null, e, new Object[0]);
                    }
                }
            });
        }
    }

    public final void doCheckLongRequestTask(RequestStatistic requestStatistic) {
        String urlString;
        String string;
        int length;
        int length2;
        int length3;
        if (requestStatistic != null && (length3 = (length = (urlString = this.config.getUrlString()).length()) + (length2 = (string = this.config.getHeaders().toString()).length())) >= 6144) {
            LongRequestMonitorStat longRequestMonitorStat = new LongRequestMonitorStat(this.config.getHttpUrl().simpleUrlString());
            longRequestMonitorStat.originUrl = urlString;
            longRequestMonitorStat.header = string;
            longRequestMonitorStat.headerSize = length2;
            longRequestMonitorStat.urlSize = length;
            longRequestMonitorStat.httpCode = requestStatistic.statusCode;
            longRequestMonitorStat.method = this.config.getAwcnRequest().getMethod();
            longRequestMonitorStat.refer = requestStatistic.f_refer;
            String key = null;
            int i = 0;
            for (Map.Entry<String, String> entry : this.config.getHeaders().entrySet()) {
                int length4 = entry.getValue().length();
                if (length4 > i) {
                    key = entry.getKey();
                    i = length4;
                }
            }
            longRequestMonitorStat.maxHeader = key;
            longRequestMonitorStat.maxHeaderSize = i;
            if (length3 >= 8192) {
                longRequestMonitorStat.reportType = 1;
            } else if (length3 >= 7168) {
                longRequestMonitorStat.reportType = 2;
            } else {
                longRequestMonitorStat.reportType = 3;
            }
            AppMonitor.getInstance().commitStat(longRequestMonitorStat);
        }
    }
}
