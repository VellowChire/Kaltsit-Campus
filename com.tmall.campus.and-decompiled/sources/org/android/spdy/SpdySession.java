package org.android.spdy;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.adapter.AppLifecycle;
import org.android.adapter.SwitchConfig;
import org.android.agoo.common.AgooConstants;
import org.android.spdy.NetWorkStatusUtil;
import org.android.spdy.ProtectedPointer;
import org.android.spdy.SpdyProtocol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class SpdySession {
    private static final String APPKEY_SPLIT = "_";
    public static final int CUSTOM_FRAME_QUIC_DGRAM_UNRELIABLE_CHANNEL_TYPE = 202;
    public static final int CUSTOM_FRAME_QUIC_RELIABLE_CHANNEL_TYPE = 201;
    private static final int DEFAULE_UNRELIABLECHANNEL_MSS = -1;
    static final int NETWORK_CHANGED = 4;
    private static final int P_CONNECT_FEC_ENABLE = 16;
    private static final int P_CONNECT_QPACK_RESIZE_ENABLE = 32;
    private static final int P_CONNECT_QUIC_0RTT_FAST_TIMEOUT = 8;
    private static final int P_CONNECT_QUIC_PTO_OPT_ENABLE = 1;
    private static final int P_CONNECT_RECV_BUFFER_RESIZE_ENABLE = 4;
    private static final int P_REQUEST_LIMIT_SPEED_ENABLE = 2;
    private static final String SCHEME_SPLIT = "://";
    private static final String TAG = "tnetsdk.SpdySession";
    private NetWorkStatusUtil.NetworkStatusChangeListener NetworkStatusChangeListener;
    private final SpdyAgent agent;
    private final String authority;
    private final String certHost;
    private final AtomicBoolean closed;
    long connectTaskStartTime;
    SessionCustomExtraCb customExtraCb;
    private final String domain;
    private JSONObject extra;
    private int forceCellularType;
    Intenalcb intenalcb;
    AtomicBoolean isAddInterfaceListen;
    boolean isBg;
    private boolean isMultiPathCompensateEnable;
    private boolean isMultiPathParallelAddSpeedEnable;
    private boolean isTunnelProxyClose;
    private final Object lock;
    String mHost;
    SuperviseConnectInfo mSuperviseConnectInfo;
    private int mUsedProtocolMode;
    private int mode;
    int options;
    private final ProtectedPointer pptr4sessionNativePtr;
    private int pubkey_seqnum;
    volatile int refcount;
    private String seq;
    SessionCb sessionCallBack;
    private final AtomicBoolean sessionClearedFromSessionMgr;
    private volatile long sessionNativePtr;
    private int sessionParameter;
    private volatile String sessionPoolUniqueKey;
    private NetSparseArray<SpdyStreamContext> spdyStream;
    private int streamcount;
    private String tunnelHost;
    private ArrayList<StrategyInfo> tunnelInfoArrayList;
    int unreliableChannelMss;
    private Object userData;

    /* JADX INFO: Access modifiers changed from: private */
    public native int NotifyNotInvokeAnyMoreN(long j);

    private native int sendCustomControlFrameN(long j, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr);

    private native int sendHeadersN(long j, int i, String[] strArr, boolean z);

    private native int setOptionN(long j, int i, int i2);

    private native int streamCloseN(long j, int i, int i2);

    private native int streamSendDataN(long j, int i, byte[] bArr, int i2, int i3, boolean z);

    private native int submitPingN(long j);

    private native int submitRequestN(long j, String str, byte b, String[] strArr, byte[] bArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public SpdySession(long j, SpdyAgent spdyAgent, String str, String str2, String str3, String str4, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i, int i2, Object obj, String str5, ArrayList<StrategyInfo> arrayList, boolean z, boolean z2, int i3) {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.closed = atomicBoolean;
        this.sessionClearedFromSessionMgr = new AtomicBoolean(false);
        this.isTunnelProxyClose = false;
        this.isAddInterfaceListen = new AtomicBoolean(false);
        this.mHost = null;
        this.isMultiPathCompensateEnable = false;
        this.isMultiPathParallelAddSpeedEnable = false;
        this.connectTaskStartTime = 0L;
        this.unreliableChannelMss = -1;
        this.options = 0;
        this.isBg = false;
        this.sessionParameter = 0;
        this.extra = null;
        this.customExtraCb = null;
        this.sessionCallBack = null;
        this.pubkey_seqnum = 0;
        this.userData = null;
        this.mode = 0;
        this.tunnelInfoArrayList = null;
        this.lock = new Object();
        this.spdyStream = null;
        this.streamcount = 1;
        this.refcount = 1;
        this.forceCellularType = 0;
        this.mSuperviseConnectInfo = new SuperviseConnectInfo();
        this.NetworkStatusChangeListener = new NetWorkStatusUtil.NetworkStatusChangeListener() { // from class: org.android.spdy.SpdySession.2
            @Override // org.android.spdy.NetWorkStatusUtil.NetworkStatusChangeListener
            public void onNetworkStatusChanged(NetWorkStatusUtil.InterfaceStatus interfaceStatus, boolean z3) {
                int iSpdyErrorGetCode;
                if (AppLifecycle.isLastEnterBackgroundLong() && SwitchConfig.isInBackgroundMultiNetworkBrandBlockList() && interfaceStatus == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR && z3) {
                    return;
                }
                int interfaceStatus2 = interfaceStatus.getInterfaceStatus() << 16;
                if (z3) {
                    interfaceStatus2 |= 1;
                }
                try {
                    iSpdyErrorGetCode = SpdySession.this.setOption(4, interfaceStatus2);
                } catch (SpdyErrorException e) {
                    iSpdyErrorGetCode = e.SpdyErrorGetCode();
                } catch (Exception unused) {
                    iSpdyErrorGetCode = 0;
                }
                spduLog.Tloge(SpdySession.TAG, SpdySession.this.getSessionSeq(), "[onNetworkStatusChanged]", AtomString.ATOM_interface, Integer.valueOf(interfaceStatus.getInterfaceStatus()), "isAvaiable", Boolean.valueOf(z3), "changeValue", "0x" + Integer.toHexString(interfaceStatus2), "errcode", Integer.valueOf(iSpdyErrorGetCode));
            }
        };
        this.sessionNativePtr = j;
        ProtectedPointer protectedPointer = new ProtectedPointer(this);
        this.pptr4sessionNativePtr = protectedPointer;
        protectedPointer.setHow2close(new ProtectedPointer.ProtectedPointerOnClose() { // from class: org.android.spdy.SpdySession.1
            @Override // org.android.spdy.ProtectedPointer.ProtectedPointerOnClose
            public void close(Object obj2) {
                SpdySession spdySession = (SpdySession) obj2;
                spdySession.NotifyNotInvokeAnyMoreN(spdySession.sessionNativePtr);
                spdySession.setSessionNativePtr(0L);
            }
        });
        this.spdyStream = new NetSparseArray<>(5);
        this.intenalcb = new SpdySessionCallBack();
        this.agent = spdyAgent;
        this.authority = str;
        this.domain = str2;
        this.certHost = str4;
        this.sessionCallBack = sessionCb;
        this.customExtraCb = sessionCustomExtraCb;
        this.mode = i;
        this.mUsedProtocolMode = i;
        this.pubkey_seqnum = i2;
        this.userData = obj;
        this.tunnelHost = str5;
        this.tunnelInfoArrayList = arrayList;
        this.mHost = str3;
        this.isMultiPathParallelAddSpeedEnable = z2;
        this.isMultiPathCompensateEnable = z;
        this.options = i3;
        this.connectTaskStartTime = System.currentTimeMillis();
        this.isBg = AppLifecycle.isAppBackground();
        atomicBoolean.set(false);
    }

    public int getRefCount() {
        return this.refcount;
    }

    public void increRefCount() {
        this.refcount++;
    }

    private String getAuthority() {
        return this.authority;
    }

    public String getDomain() {
        return this.domain;
    }

    public Object getUserData() {
        return this.userData;
    }

    public String getSessionPoolUniqueKey() {
        return this.sessionPoolUniqueKey;
    }

    public void setSessionPoolUniqueKey(String str) {
        this.sessionPoolUniqueKey = str;
    }

    public String getSessionSeq() {
        if (TextUtils.isEmpty(this.seq)) {
            this.seq = Integer.toHexString(hashCode());
        }
        return this.seq;
    }

    public byte[] getTunnelInfoBytes() {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList == null || arrayList == Collections.EMPTY_LIST || arrayList.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.tunnelInfoArrayList.size(); i++) {
            sb.append(this.tunnelInfoArrayList.get(i).infoToString());
            sb.append("/");
        }
        return sb.toString().getBytes();
    }

    private StrategyInfo getStrategyInfoBySeq(int i) {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList != null && arrayList != Collections.EMPTY_LIST) {
            for (int i2 = 0; i2 < this.tunnelInfoArrayList.size(); i2++) {
                StrategyInfo strategyInfo = this.tunnelInfoArrayList.get(i2);
                if (strategyInfo.getTunnelStrategySeq() == i) {
                    return strategyInfo;
                }
            }
        }
        return null;
    }

    public boolean isQuicTry0RTT() {
        return this.mSuperviseConnectInfo.isQuicTry0RTT == 1;
    }

    public boolean isForceUseCellular() {
        return this.mSuperviseConnectInfo.isForceCellular > 0;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public int getMode() {
        return this.mode;
    }

    public int getUsedProtocolMode() {
        return this.mUsedProtocolMode;
    }

    public int getSessionParameter() {
        return this.sessionParameter;
    }

    public boolean isHTTP3() {
        return (this.mode & 256) != 0;
    }

    public boolean isMultiPathMode() {
        return ((this.mode & 2048) == 0 && (this.mUsedProtocolMode & 2048) == 0) ? false : true;
    }

    public boolean isTunnel() {
        return (this.mode & 512) != 0;
    }

    public boolean isQUIC() {
        return isHTTP3() || (this.mode & 4) != 0;
    }

    public void setTunnelProxyClose(boolean z) {
        this.isTunnelProxyClose = z;
    }

    public boolean isTunnelProxyClose() {
        return this.isTunnelProxyClose;
    }

    public static String getHostFromDomain(String str) {
        try {
            int iIndexOf = str.indexOf("_");
            return iIndexOf > 0 ? str.substring(str.indexOf(SCHEME_SPLIT) + 3, iIndexOf) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public int getConnectFastTimeout(int i) {
        long tcpConnectTimeoutMS;
        if (!SwitchConfig.isConnectFastTimeoutABEnable() || !SwitchConfig.isInConnectFastTimeoutHostWhiteList(this.mHost)) {
            return i;
        }
        if (isQUIC()) {
            if (i > 0 && SwitchConfig.getQuicConnectTimeoutMS() >= i) {
                return i;
            }
            tcpConnectTimeoutMS = SwitchConfig.getQuicConnectTimeoutMS();
        } else {
            if (i > 0 && SwitchConfig.getTcpConnectTimeoutMS() >= i) {
                return i;
            }
            tcpConnectTimeoutMS = SwitchConfig.getTcpConnectTimeoutMS();
        }
        return (int) tcpConnectTimeoutMS;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void preProcessProtocol(byte[] bArr, String str) {
        int i = this.mode;
        if ((i & 256) != 0 || (i & 4) != 0) {
            if (!SwitchConfig.isQuicSoPluginLoadEnable() || !SoInstallMgrSdk.loadQuicSucc) {
                spduLog.Tloge(TAG, null, "QUIC so load fail", "loadStat", Integer.valueOf(SoInstallMgrSdk.loadQuicStat));
                throw new SpdyErrorException("QUIC load fail", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
            }
            String str2 = Build.BRAND;
            if (!AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU.equalsIgnoreCase(str2) && !"xiaomi".equalsIgnoreCase(str2)) {
                "cmcc".equalsIgnoreCase(str2);
            }
            if ("samsung".equalsIgnoreCase(str2) && "sm-a7160".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 31) {
                throw new SpdyErrorException("platform not support", TnetStatusCode.TNET_JNI_ERR_NOT_SUPPORT_API);
            }
            int i2 = this.mode;
            if ((i2 & 4) != 0 && (i2 & 16) == 0) {
                throw new SpdyErrorException("QUIC should with custom", TnetStatusCode.TNET_JNI_ERR_PROTOCOL_NOT_SUPPORT);
            }
            if (this.certHost == null) {
                throw new SpdyErrorException("certHost is null", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
            }
            StringBuilder sb = new StringBuilder(64);
            boolean z = this.isMultiPathCompensateEnable || this.isMultiPathParallelAddSpeedEnable;
            boolean zIsSupportMultiNetwork = NetWorkStatusUtil.isSupportMultiNetwork();
            boolean zIsMpquicAllowIPv6 = SwitchConfig.isMpquicAllowIPv6();
            boolean zContains = str.contains(SymbolExpUtil.SYMBOL_COLON);
            sb.append("userOpen=");
            sb.append(z);
            sb.append(",netSpt=");
            sb.append(zIsSupportMultiNetwork);
            sb.append(",isIpv6=");
            sb.append(zContains);
            sb.append(",allowV6=");
            sb.append(zIsMpquicAllowIPv6);
            if (zIsSupportMultiNetwork && z && (!zContains || zIsMpquicAllowIPv6)) {
                boolean zIsAmdcMpPathABDisable = SwitchConfig.isAmdcMpPathABDisable();
                boolean zIsMpquicCompensateABEnable = SwitchConfig.isMpquicCompensateABEnable();
                boolean zIsInMpquicConnectCompensateHostWhiteList = SwitchConfig.isInMpquicConnectCompensateHostWhiteList(this.mHost);
                sb.append(",amdcDis=");
                sb.append(zIsAmdcMpPathABDisable);
                sb.append(",compenAB=");
                sb.append(zIsMpquicCompensateABEnable);
                sb.append(",compenList=");
                sb.append(zIsInMpquicConnectCompensateHostWhiteList);
                if (zIsAmdcMpPathABDisable || !SwitchConfig.isAmdcMulitPathEnable()) {
                    this.mUsedProtocolMode &= -2049;
                    spduLog.Tloge(TAG, getSessionSeq(), "amdc multipath disable", "ab", Boolean.valueOf(zIsAmdcMpPathABDisable), "orange", Boolean.valueOf(SwitchConfig.isAmdcMulitPathEnable()));
                }
                if (zIsMpquicCompensateABEnable && zIsInMpquicConnectCompensateHostWhiteList) {
                    this.mUsedProtocolMode |= 2048;
                }
            } else {
                this.mUsedProtocolMode &= -2049;
            }
            sb.append(",path=");
            sb.append((this.mUsedProtocolMode & 2048) != 0 ? 1 : 0);
            putExtra("mpEnv", sb.toString());
            int i3 = this.mUsedProtocolMode;
            if (((i3 & 512) != 0 && bArr == null) || ((i3 & 512) == 0 && bArr != null)) {
                this.mUsedProtocolMode = i3 & (-513);
                setTunnelProxyClose(true);
                SuperviseConnectInfo superviseConnectInfo = this.mSuperviseConnectInfo;
                superviseConnectInfo.tunnelDegraded = 1;
                superviseConnectInfo.tunnelErrorCode = TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM;
            }
            if (!SwitchConfig.isTunnelProxyEnable() || SwitchConfig.isTunnelClosedABEnable()) {
                this.mUsedProtocolMode &= -513;
                setTunnelProxyClose(true);
                SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
                superviseConnectInfo2.tunnelDegraded = 1;
                superviseConnectInfo2.tunnelErrorCode = -4990;
                if (SwitchConfig.isInFecHostWhiteList(this.mHost) && SwitchConfig.isFecABEnable()) {
                    this.sessionParameter |= 16;
                }
                putExtra("fec", Integer.valueOf((this.sessionParameter & 16) != 0 ? 1 : 0));
                if ((this.mUsedProtocolMode & 2048) != 0) {
                    registerNetworkStatusChangeListener();
                }
                if (SwitchConfig.isInQuic0RTTFastTimeoutHostWhiteList(this.mHost)) {
                    this.sessionParameter |= 8;
                }
                if (SwitchConfig.isInQuicPtoHostWhiteList(this.mHost)) {
                    this.sessionParameter |= 1;
                }
                if (SwitchConfig.isInQpackResizeHostWhiteList(this.mHost) && SwitchConfig.isQpackOptABEnable()) {
                    this.sessionParameter |= 32;
                }
            } else {
                int i4 = this.mUsedProtocolMode;
                if ((i4 & 512) != 0 && (i4 & 2048) != 0) {
                }
                if (SwitchConfig.isInFecHostWhiteList(this.mHost)) {
                    this.sessionParameter |= 16;
                }
                putExtra("fec", Integer.valueOf((this.sessionParameter & 16) != 0 ? 1 : 0));
                if ((this.mUsedProtocolMode & 2048) != 0) {
                }
                if (SwitchConfig.isInQuic0RTTFastTimeoutHostWhiteList(this.mHost)) {
                }
                if (SwitchConfig.isInQuicPtoHostWhiteList(this.mHost)) {
                }
                if (SwitchConfig.isInQpackResizeHostWhiteList(this.mHost)) {
                    this.sessionParameter |= 32;
                }
            }
        }
        if (SwitchConfig.isInRequestLimitSpeedHostWhiteList(this.mHost)) {
            this.sessionParameter |= 2;
        }
        if (SwitchConfig.isInRecvBufferResizeHostWhiteList(this.mHost)) {
            this.sessionParameter |= 4;
        }
    }

    public int getConnectTryForceCellular(boolean z) {
        try {
            if (z) {
                this.forceCellularType = 2;
            } else {
                if (!SwitchConfig.isInWeakNetworkForceCellularHostWhiteList(this.mHost) || SpdyAgent.wifiConsecutiveFailCount < 2) {
                    return 0;
                }
                this.forceCellularType = 1;
            }
            if (!SwitchConfig.isMultiNetworkEnable() || !this.isMultiPathCompensateEnable) {
                this.forceCellularType = -1;
            } else if (!NetWorkStatusUtil.isWifi() || NetWorkStatusUtil.cellularNetwork == null) {
                this.forceCellularType = -2;
            } else if (AppLifecycle.isLastEnterBackgroundLong() && SwitchConfig.isInBackgroundMultiNetworkBrandBlockList()) {
                this.forceCellularType = -3;
            }
        } catch (Exception unused) {
        }
        return this.forceCellularType;
    }

    public void checkWifiConsecutiveFailStatus(int i) {
        if (NetWorkStatusUtil.isWifi()) {
            if (i == -2003 || i == -5004 || ((isTunnel() && i == -4993) || i == -2613 || i == -2601 || ((!AppLifecycle.isAppBackground() && i == -2603) || (i == -2002 && this.mSuperviseConnectInfo.connRecvSize == 0 && this.connectTaskStartTime > 0 && System.currentTimeMillis() - this.connectTaskStartTime > C3774b.f5560a)))) {
                SpdyAgent.wifiConsecutiveFailCount++;
                spduLog.Tloge(TAG, "[netEnv]", "wifi env connect fail count:" + SpdyAgent.wifiConsecutiveFailCount, "error", Integer.valueOf(i));
            }
        }
    }

    public String getExternStat() {
        putExtra("qcStat", Integer.valueOf(SoInstallMgrSdk.loadQuicStat));
        putExtra("net", Integer.valueOf(NetWorkStatusUtil.getCurrentNetworkStats()));
        putExtra("mpNetEnv", NetWorkStatusUtil.getMultiNetEnvTrace());
        JSONObject jSONObject = this.extra;
        return jSONObject != null ? jSONObject.toString() : "null";
    }

    private void putExtra(String str, Object obj) {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void setSuperviseConnectInfoOnConnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        StrategyInfo strategyInfoBySeq;
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo.createTime = superviseConnectInfo2.createTime;
        superviseConnectInfo2.f78475ip = superviseConnectInfo.f78475ip;
        superviseConnectInfo2.connectTime = superviseConnectInfo.connectTime;
        superviseConnectInfo2.retryTimes = superviseConnectInfo.retryTimes;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        int i = superviseConnectInfo.isForceCellular;
        if ((i > 0 && this.forceCellularType > 0) || (i == 0 && this.forceCellularType < 0)) {
            superviseConnectInfo.isForceCellular = this.forceCellularType;
        }
        superviseConnectInfo2.isForceCellular = superviseConnectInfo.isForceCellular;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.scid = superviseConnectInfo.scid;
            superviseConnectInfo3.dcid = superviseConnectInfo.dcid;
            superviseConnectInfo3.congControlKind = superviseConnectInfo.congControlKind;
            superviseConnectInfo3.isQuicTry0RTT = superviseConnectInfo.isQuicTry0RTT;
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.currStrategySeq = superviseConnectInfo.currStrategySeq;
                superviseConnectInfo4.currStrategyStatus = superviseConnectInfo.currStrategyStatus;
                superviseConnectInfo4.tunnelScid = superviseConnectInfo.tunnelScid;
                superviseConnectInfo4.tunnelDcid = superviseConnectInfo.tunnelDcid;
                superviseConnectInfo4.tunnelConnectTime = superviseConnectInfo.tunnelConnectTime;
                superviseConnectInfo4.tunnelType = superviseConnectInfo.tunnelType;
                try {
                    if (this.isTunnelProxyClose) {
                        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
                        strategyInfoBySeq = (arrayList == null || arrayList == Collections.EMPTY_LIST) ? null : arrayList.get(0);
                    } else {
                        strategyInfoBySeq = getStrategyInfoBySeq(superviseConnectInfo.currStrategySeq);
                        if (strategyInfoBySeq != null) {
                            strategyInfoBySeq.setStrategyStatus(superviseConnectInfo.currStrategyStatus);
                        }
                    }
                    SuperviseConnectInfo superviseConnectInfo5 = this.mSuperviseConnectInfo;
                    superviseConnectInfo.tunnelInfo = strategyInfoBySeq;
                    superviseConnectInfo5.tunnelInfo = strategyInfoBySeq;
                } catch (Exception unused) {
                }
            }
        }
    }

    public void setSuperviseConnectInfoOnDisconnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo2.reused_counter = superviseConnectInfo.reused_counter;
        superviseConnectInfo2.keepalive_period_second = superviseConnectInfo.keepalive_period_second;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        superviseConnectInfo2.srtt = superviseConnectInfo.srtt;
        superviseConnectInfo2.connRecvSize = superviseConnectInfo.connRecvSize;
        superviseConnectInfo2.connSendSize = superviseConnectInfo.connSendSize;
        superviseConnectInfo2.recvPacketCount = superviseConnectInfo.recvPacketCount;
        superviseConnectInfo2.sendPacketCount = superviseConnectInfo.sendPacketCount;
        superviseConnectInfo2.recvPacketMax = superviseConnectInfo.recvPacketMax;
        superviseConnectInfo2.connLastRdEventIdleTime = superviseConnectInfo.connLastRdEventIdleTime;
        superviseConnectInfo2.pubkeyRetry = superviseConnectInfo.pubkeyRetry;
        superviseConnectInfo2.handshakeStat = superviseConnectInfo.handshakeStat;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.retransmissionRate = superviseConnectInfo.retransmissionRate;
            superviseConnectInfo3.lossRate = superviseConnectInfo.lossRate;
            superviseConnectInfo3.tlpCount = superviseConnectInfo.tlpCount;
            superviseConnectInfo3.rtoCount = superviseConnectInfo.rtoCount;
            superviseConnectInfo3.sendCount = superviseConnectInfo.sendCount;
            superviseConnectInfo3.recvCount = superviseConnectInfo.recvCount;
            superviseConnectInfo3.upMaxMtu = superviseConnectInfo.upMaxMtu;
            superviseConnectInfo3.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
            superviseConnectInfo3.multiNetStatus = superviseConnectInfo.multiNetStatus;
            superviseConnectInfo3.mpquicStatus = superviseConnectInfo.mpquicStatus;
            superviseConnectInfo3.defaultPathRecvWeight = superviseConnectInfo.defaultPathRecvWeight;
            superviseConnectInfo3.defaultPathSendWeight = superviseConnectInfo.defaultPathSendWeight;
            superviseConnectInfo3.mpquicPathInfo = superviseConnectInfo.mpquicPathInfo;
            superviseConnectInfo3.bgForbiddenTime = superviseConnectInfo.bgForbiddenTime;
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.tunnel0RTTStatus = superviseConnectInfo.tunnel0RTTStatus;
                if (superviseConnectInfo4.tunnelErrorCode == -1) {
                    superviseConnectInfo4.tunnelErrorCode = superviseConnectInfo.tunnelErrorCode;
                }
                if (superviseConnectInfo4.tunnelDegraded == -1) {
                    superviseConnectInfo4.tunnelDegraded = superviseConnectInfo.tunnelDegraded;
                }
                superviseConnectInfo4.tunnelRetryTimes = superviseConnectInfo.tunnelRetryTimes;
            }
        }
    }

    public String getConnectInfoOnConnected() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("mode=");
        sb.append(this.mode);
        sb.append(",ip=");
        sb.append(this.mSuperviseConnectInfo.f78475ip);
        sb.append(",createTime=");
        sb.append(this.mSuperviseConnectInfo.createTime);
        sb.append(",connectTime=");
        sb.append(this.mSuperviseConnectInfo.connectTime);
        sb.append(",handshakeTime=");
        sb.append(this.mSuperviseConnectInfo.handshakeTime);
        sb.append(",doHandshakeTime=");
        sb.append(this.mSuperviseConnectInfo.doHandshakeTime);
        sb.append(",isForceCellular=");
        sb.append(this.mSuperviseConnectInfo.isForceCellular);
        if (isQUIC()) {
            sb.append(",scid=");
            sb.append(this.mSuperviseConnectInfo.scid);
            sb.append(",dcid=");
            sb.append(this.mSuperviseConnectInfo.dcid);
            sb.append(",ccType=");
            sb.append(this.mSuperviseConnectInfo.congControlKind);
            sb.append(",try0RTT=");
            sb.append(this.mSuperviseConnectInfo.isQuicTry0RTT);
            if (isTunnel()) {
                sb.append(",isTlClose=");
                sb.append(this.isTunnelProxyClose);
                sb.append(",tlType=");
                sb.append(this.mSuperviseConnectInfo.tunnelType);
                sb.append(",tlScid=");
                sb.append(this.mSuperviseConnectInfo.tunnelScid);
                sb.append(",tlDcid=");
                sb.append(this.mSuperviseConnectInfo.tunnelDcid);
                sb.append(",tlConnectTime=");
                sb.append(this.mSuperviseConnectInfo.tunnelConnectTime);
                if (this.mSuperviseConnectInfo.tunnelInfo != null) {
                    sb.append(",tlIp=");
                    sb.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyHost());
                    sb.append(",tlPort=");
                    sb.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyPort());
                    sb.append(",tlStrategyStatus=");
                    sb.append(this.mSuperviseConnectInfo.currStrategyStatus);
                }
            }
        }
        return sb.toString();
    }

    public String getConnectInfoOnDisConnected() {
        StringBuilder sb = new StringBuilder(256);
        sb.append(getConnectInfoOnConnected());
        sb.append(",reusedCnt=");
        sb.append(this.mSuperviseConnectInfo.reused_counter);
        sb.append(",keepAlive=");
        sb.append(this.mSuperviseConnectInfo.keepalive_period_second);
        sb.append(",srtt=");
        sb.append(this.mSuperviseConnectInfo.srtt);
        sb.append(",sendSz=");
        sb.append(this.mSuperviseConnectInfo.connSendSize);
        sb.append(",recvSz=");
        sb.append(this.mSuperviseConnectInfo.connRecvSize);
        sb.append(",upMaxMtu=");
        sb.append(this.mSuperviseConnectInfo.upMaxMtu);
        sb.append(",recvMax=");
        sb.append(this.mSuperviseConnectInfo.recvPacketMax);
        sb.append(",sendPktCnt=");
        sb.append(this.mSuperviseConnectInfo.sendPacketCount);
        sb.append(",recvPktCnt=");
        sb.append(this.mSuperviseConnectInfo.recvPacketCount);
        sb.append(",connRdIdleTime=");
        sb.append(this.mSuperviseConnectInfo.connLastRdEventIdleTime);
        sb.append(",pubkeyRetry=");
        sb.append(this.mSuperviseConnectInfo.pubkeyRetry);
        sb.append(",sslHsk=");
        sb.append(this.mSuperviseConnectInfo.handshakeStat);
        sb.append(",datagramMss=");
        sb.append(this.unreliableChannelMss);
        if (isQUIC()) {
            sb.append(",retransRate=");
            sb.append(this.mSuperviseConnectInfo.retransmissionRate);
            sb.append(",tlpCnt=");
            sb.append(this.mSuperviseConnectInfo.tlpCount);
            sb.append(",rtoCnt=");
            sb.append(this.mSuperviseConnectInfo.rtoCount);
            sb.append(",sendCnt=");
            sb.append(this.mSuperviseConnectInfo.sendCount);
            sb.append(",recvCnt=");
            sb.append(this.mSuperviseConnectInfo.recvCount);
            sb.append(",lossRate=");
            sb.append(this.mSuperviseConnectInfo.lossRate);
            sb.append(",0RttStatus=");
            sb.append(this.mSuperviseConnectInfo.xqc0RttStatus);
            sb.append(",multiNet=");
            sb.append(this.mSuperviseConnectInfo.multiNetStatus);
            sb.append(",mpStatus=");
            sb.append(this.mSuperviseConnectInfo.mpquicStatus);
            sb.append(",sendWeight=");
            sb.append(this.mSuperviseConnectInfo.defaultPathSendWeight);
            sb.append(",recvWeight=");
            sb.append(this.mSuperviseConnectInfo.defaultPathRecvWeight);
            sb.append(",bgForbiddenTime=");
            sb.append(this.mSuperviseConnectInfo.bgForbiddenTime);
            sb.append(",mpPathInfo=");
            sb.append(this.mSuperviseConnectInfo.mpquicPathInfo);
            if (isTunnel()) {
                sb.append(",tl0RTTStatus=");
                sb.append(this.mSuperviseConnectInfo.tunnel0RTTStatus);
                sb.append(",tlRetryTimes=");
                sb.append(this.mSuperviseConnectInfo.tunnelRetryTimes);
                sb.append(",tlDegraded=");
                sb.append(this.mSuperviseConnectInfo.tunnelDegraded);
                sb.append(",tlErrorCode=");
                sb.append(this.mSuperviseConnectInfo.tunnelErrorCode);
            }
        }
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(getExternStat());
        return sb.toString();
    }

    public int putSpdyStreamCtx(SpdyStreamContext spdyStreamContext) {
        int i;
        synchronized (this.lock) {
            i = this.streamcount;
            this.streamcount = i + 1;
            this.spdyStream.put(i, spdyStreamContext);
        }
        return i;
    }

    public SpdyStreamContext getSpdyStream(int i) {
        SpdyStreamContext spdyStreamContext;
        if (i <= 0) {
            return null;
        }
        synchronized (this.lock) {
            spdyStreamContext = this.spdyStream.get(i);
        }
        return spdyStreamContext;
    }

    public void removeSpdyStream(int i) {
        if (i > 0) {
            synchronized (this.lock) {
                this.spdyStream.remove(i);
            }
        }
    }

    public SpdyStreamContext[] getAllStreamCb() {
        SpdyStreamContext[] spdyStreamContextArr;
        synchronized (this.lock) {
            try {
                int size = this.spdyStream.size();
                if (size > 0) {
                    spdyStreamContextArr = new SpdyStreamContext[size];
                    this.spdyStream.toArray(spdyStreamContextArr);
                } else {
                    spdyStreamContextArr = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return spdyStreamContextArr;
    }

    public void clearAllStreamCb() {
        spduLog.Logd(TAG, "[SpdySession.clearAllStreamCb] - ");
        synchronized (this.lock) {
            this.spdyStream.clear();
        }
    }

    public void setSessionNativePtr(long j) {
        this.sessionNativePtr = j;
    }

    public int setOption(int i, int i2) throws SpdyErrorException {
        int optionN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.enter()) {
            optionN = setOptionN(this.sessionNativePtr, i, i2);
            this.pptr4sessionNativePtr.exit();
        } else {
            optionN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (optionN == 0) {
            return optionN;
        }
        throw new SpdyErrorException("setOption error: " + optionN, optionN);
    }

    public int submitPing() throws SpdyErrorException {
        int iSubmitPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.enter()) {
            iSubmitPingN = submitPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.exit();
        } else {
            iSubmitPingN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitPingN == 0) {
            return iSubmitPingN;
        }
        throw new SpdyErrorException("submitPing error: " + iSubmitPingN, iSubmitPingN);
    }

    @Deprecated
    public int submitBioPing() throws SpdyErrorException {
        sessionIsOpen();
        throw new SpdyErrorException("submitBioPing deprecated: -1", -1);
    }

    public int streamReset(long j, int i) throws SpdyErrorException {
        int iStreamCloseN;
        sessionIsOpen();
        spduLog.Logd(TAG, "[SpdySession.streamReset] - ");
        if (this.pptr4sessionNativePtr.enter()) {
            iStreamCloseN = streamCloseN(this.sessionNativePtr, (int) j, i);
            this.pptr4sessionNativePtr.exit();
        } else {
            iStreamCloseN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iStreamCloseN == 0) {
            return iStreamCloseN;
        }
        throw new SpdyErrorException("streamReset error: " + iStreamCloseN, iStreamCloseN);
    }

    public int sendCustomControlFrame(int i, int i2, int i3, int i4, byte[] bArr) throws SpdyErrorException {
        return sendCustomControlFrame(SpdyProtocol.DataChannel.ReliableChannel, QosLevel.DEFAULT_LEVEL, i, i2, i3, i4, bArr);
    }

    public int sendCustomControlFrame(SpdyProtocol.DataChannel dataChannel, QosLevel qosLevel, int i, int i2, int i3, int i4, byte[] bArr) throws SpdyErrorException {
        int iSendCustomControlFrameN;
        int i5;
        byte[] bArr2 = bArr;
        sessionIsOpen();
        if (bArr2 != null && bArr2.length <= 0) {
            bArr2 = null;
        }
        byte[] bArr3 = bArr2;
        int i6 = this.mode;
        if ((i6 & 256) != 0 && (i6 & 16) != 0) {
            boolean z = dataChannel == SpdyProtocol.DataChannel.UnreliableChannel && i4 > (i5 = this.unreliableChannelMss) && i5 != -1;
            spduLog.Tloge(TAG, getSessionSeq(), "[accs2][sendCustomFrame]", "dataId", Integer.valueOf(i), "channel", Integer.valueOf(dataChannel.getDataChannelInt()), "qos", Integer.valueOf(qosLevel.getQosLevel()), DinamicConstant.LENGTH_PREFIX, Integer.valueOf(i4), "mss", Integer.valueOf(this.unreliableChannelMss), "type", Integer.valueOf(i2), "drop", Boolean.valueOf(z));
            if (z) {
                throw new SpdyErrorException("length " + i4 + " exceeds Mss:" + this.unreliableChannelMss, TnetStatusCode.EASY_SPDY_FRAME_TOO_LARGE);
            }
        }
        spduLog.Logi("tnet-jni", "[sendCustomControlFrame] - type: ", i2);
        if (this.pptr4sessionNativePtr.enter()) {
            iSendCustomControlFrameN = sendCustomControlFrameN(this.sessionNativePtr, dataChannel.getDataChannelInt(), qosLevel.getQosLevel(), i, i2, i3, i4, bArr3);
            this.pptr4sessionNativePtr.exit();
        } else {
            iSendCustomControlFrameN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSendCustomControlFrameN == 0) {
            return iSendCustomControlFrameN;
        }
        throw new SpdyErrorException("sendCustomControlFrame error: " + iSendCustomControlFrameN, iSendCustomControlFrameN);
    }

    public int submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Spdycb spdycb) throws SpdyErrorException {
        int i;
        SpdyStreamContext spdyStreamContext;
        int iSubmitRequestN;
        if (spdyRequest == null || obj == null || spdyRequest.getUrl() == null) {
            throw new SpdyErrorException("submitRequest error: -1102", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        sessionIsOpen();
        byte[] bArrDataproviderToByteArray = SpdyAgent.dataproviderToByteArray(spdyRequest, spdyDataProvider);
        if (bArrDataproviderToByteArray != null && bArrDataproviderToByteArray.length <= 0) {
            bArrDataproviderToByteArray = null;
        }
        byte[] bArr = bArrDataproviderToByteArray;
        boolean z = spdyDataProvider != null ? spdyDataProvider.finished : true;
        SpdyStreamContext spdyStreamContext2 = new SpdyStreamContext(obj, spdycb);
        int iPutSpdyStreamCtx = putSpdyStreamCtx(spdyStreamContext2);
        String[] strArrMapToByteArray = SpdyAgent.mapToByteArray(spdyRequest.getHeaders());
        spdyRequest.optimizeRequestTimeout();
        if (this.pptr4sessionNativePtr.enter()) {
            i = iPutSpdyStreamCtx;
            spdyStreamContext = spdyStreamContext2;
            iSubmitRequestN = submitRequestN(this.sessionNativePtr, spdyRequest.getUrlPath(), (byte) spdyRequest.getPriority(), strArrMapToByteArray, bArr, z, iPutSpdyStreamCtx, spdyRequest.getRequestTimeoutMs(), spdyRequest.getRequestRdTimeoutMs(), spdyRequest.getBodyRdTimeoutMs(), spdyRequest.getRequestRecvRateBps(), spdyRequest.getRequestFecSize(), spdyRequest.getRequestFecUpSize());
            this.pptr4sessionNativePtr.exit();
        } else {
            i = iPutSpdyStreamCtx;
            spdyStreamContext = spdyStreamContext2;
            iSubmitRequestN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitRequestN < 0) {
            removeSpdyStream(i);
            throw new SpdyErrorException("submitRequest error: " + iSubmitRequestN, iSubmitRequestN);
        }
        spdyStreamContext.streamId = iSubmitRequestN;
        return iSubmitRequestN;
    }

    private void sessionIsOpen() {
        if (this.closed.get()) {
            throw new SpdyErrorException("session is already closed: -1104", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
    }

    public int cleanUp() {
        spduLog.Logd(TAG, "[SpdySession.cleanUp] - ");
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        this.agent.removeSession(this);
        return closeprivate();
    }

    public int closeInternal() {
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        return closeprivate();
    }

    public int closeSession() {
        int iCloseSession;
        ProtectedPointer protectedPointer;
        spduLog.Logd(TAG, "[SpdySession.closeSession] - ");
        unRegisterNetworkStatusChangeListener();
        synchronized (this.lock) {
            iCloseSession = 0;
            if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                spduLog.Logd(TAG, "[SpdySession.closeSession] - ", this.authority);
                this.agent.clearSpdySession(this.sessionPoolUniqueKey);
                try {
                    if (this.pptr4sessionNativePtr.enter()) {
                        try {
                            iCloseSession = this.agent.closeSession(this.sessionNativePtr);
                            protectedPointer = this.pptr4sessionNativePtr;
                        } catch (UnsatisfiedLinkError e) {
                            e.printStackTrace();
                            protectedPointer = this.pptr4sessionNativePtr;
                        }
                        protectedPointer.exit();
                    } else {
                        iCloseSession = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
                    }
                } catch (Throwable th) {
                    this.pptr4sessionNativePtr.exit();
                    throw th;
                }
            }
        }
        return iCloseSession;
    }

    private int closeprivate() {
        synchronized (this.lock) {
            try {
                if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                    this.agent.clearSpdySession(this.sessionPoolUniqueKey);
                }
                unRegisterNetworkStatusChangeListener();
                SpdyStreamContext[] allStreamCb = getAllStreamCb();
                if (allStreamCb != null) {
                    for (SpdyStreamContext spdyStreamContext : allStreamCb) {
                        spduLog.Logi(TAG, "[spdyStreamCloseCallback] unfinished stm=", spdyStreamContext.streamId);
                        spdyStreamContext.callBack.spdyStreamCloseCallback(this, spdyStreamContext.streamId, TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS, spdyStreamContext.streamContext, null);
                    }
                }
                this.spdyStream.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    public void registerNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(true)) {
            return;
        }
        NetWorkStatusUtil.addInterfaceStatusChangeListener(this.NetworkStatusChangeListener);
    }

    public void unRegisterNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(false)) {
            NetWorkStatusUtil.removeInterfaceStatusChangeListener(this.NetworkStatusChangeListener);
        }
    }

    public void releasePptr() {
        this.pptr4sessionNativePtr.release();
    }

    public enum QosLevel {
        HIGHEST(1),
        HIGH(2),
        MEDIUM(3),
        NORMAL(4),
        LOW(5),
        LOWEST(6),
        DEFAULT_LEVEL(4);

        private int qosLevel;

        QosLevel(int i) {
            this.qosLevel = i;
        }

        public int getQosLevel() {
            return this.qosLevel;
        }
    }
}
