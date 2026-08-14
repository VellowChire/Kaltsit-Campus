package org.android.spdy;

import java.util.ArrayList;
import java.util.Collections;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class SessionInfo {
    private static final int INVALID_PUBLIC_SEQNUM = -1;
    private final String domain;
    private final String host;
    private final int mode;
    private final int port;
    private final String proxyHost;
    private final int proxyPort;
    private int recvRateBps;
    private final SessionCb sessionCb;
    private SessionCustomExtraCb sessionCustomExtraCb;
    private final Object sessionUserData;
    private int setMSS;
    private int tunnelRetryTimes;
    private String certHost = null;
    private volatile int connectIndex = 0;
    private boolean tryForceCellular = false;
    private ArrayList<StrategyInfo> tunnelInfoArrayList = null;
    private String tunnelInfo = null;
    private final String tunnelDomain = "test.xquic.com";
    private boolean multiPathCompensateEnable = false;
    private boolean multiPathParallelAddSpeedEnable = false;
    private int pubkey_seqnum = -1;
    private int connTimeoutMs = -1;
    private int cong_control = 0;

    @Deprecated
    public void setXquicLossDetect(boolean z) {
    }

    @Deprecated
    public void setXquicPacing(int i) {
    }

    public SessionInfo(String str, int i, String str2, String str3, int i2, Object obj, SessionCb sessionCb, int i3) {
        this.host = str;
        this.port = i;
        this.domain = str2;
        this.proxyHost = str3;
        this.proxyPort = i2;
        this.sessionUserData = obj;
        this.sessionCb = sessionCb;
        this.mode = i3;
    }

    public String getAuthority() {
        if (this.proxyHost != null && this.proxyPort != 0) {
            return this.host + SymbolExpUtil.SYMBOL_COLON + this.port + "/" + this.proxyHost + SymbolExpUtil.SYMBOL_COLON + this.proxyPort;
        }
        return this.host + SymbolExpUtil.SYMBOL_COLON + this.port;
    }

    public String getCertHost() {
        if (this.pubkey_seqnum != -1) {
            return null;
        }
        return this.certHost;
    }

    public void setCertHost(String str) {
        this.certHost = str;
    }

    public Object getSessonUserData() {
        return this.sessionUserData;
    }

    public SessionCb getSessionCb() {
        return this.sessionCb;
    }

    public SessionInfo setSessionCustomExtraCb(SessionCustomExtraCb sessionCustomExtraCb) {
        if (sessionCustomExtraCb != null) {
            this.sessionCustomExtraCb = sessionCustomExtraCb;
        }
        return this;
    }

    public SessionCustomExtraCb getSessionCustomExtraCb() {
        return this.sessionCustomExtraCb;
    }

    public int getMode() {
        return this.mode;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setConnectionTimeoutMs(int i) {
        this.connTimeoutMs = i;
    }

    public int getConnectionTimeoutMs() {
        return this.connTimeoutMs;
    }

    public void setPubKeySeqNum(int i) {
        this.pubkey_seqnum = i;
    }

    public int getPubKeySeqNum() {
        return this.pubkey_seqnum;
    }

    public void setXquicCongControl(int i) {
        this.cong_control = i;
    }

    public int getXquicCongControl() {
        return this.cong_control;
    }

    public void setRecvRateBps(int i) {
        this.recvRateBps = i;
    }

    public int getRecvRateBps() {
        return this.recvRateBps;
    }

    public void setMss(int i) {
        if (i <= 0 || i >= 1500) {
            return;
        }
        this.setMSS = i;
    }

    public int getMss() {
        return this.setMSS;
    }

    public void setConnectIndex(int i) {
        this.connectIndex = i;
    }

    public int getConnectIndex() {
        return this.connectIndex;
    }

    public String getTunnelDomain() {
        return "test.xquic.com";
    }

    public void setTunnelInfos(ArrayList<StrategyInfo> arrayList) {
        if (arrayList == null || arrayList == Collections.EMPTY_LIST) {
            return;
        }
        this.tunnelInfoArrayList = new ArrayList<>(arrayList);
    }

    public ArrayList<StrategyInfo> getTunnelStrategyList() {
        return this.tunnelInfoArrayList;
    }

    public SessionInfo setMultiPathCompensateEnable(boolean z) {
        this.multiPathCompensateEnable = z;
        return this;
    }

    public boolean getMultiPathCompensateEnable() {
        return this.multiPathCompensateEnable;
    }

    public SessionInfo setMultiPathParallelAddSpeedEnable(boolean z) {
        this.multiPathParallelAddSpeedEnable = z;
        return this;
    }

    public boolean getMultiPathParallelAddSpeedEnable() {
        return this.multiPathParallelAddSpeedEnable;
    }

    public SessionInfo setTryForceCellular(boolean z) {
        this.tryForceCellular = z;
        return this;
    }

    public boolean isTryForceCellular() {
        return this.tryForceCellular;
    }
}
