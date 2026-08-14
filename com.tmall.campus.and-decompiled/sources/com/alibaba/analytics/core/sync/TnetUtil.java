package com.alibaba.analytics.core.sync;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SpdyCloseCallbackConfigListener;
import com.alibaba.analytics.utils.ByteUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.ZipDictUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.SuperviseConnectInfo;

/* JADX INFO: loaded from: classes2.dex */
public class TnetUtil {
    public static final Object Lock_Event = new Object();
    public static final Object Lock_Object = new Object();
    public static boolean bFirstSpdySession = true;
    public static int errorCode = -1;
    public static boolean isGetWuaBeforeSpdySession = false;
    public static int mErrorCode;
    public static ByteArrayOutputStream mResponseCache;
    public static long mResponseLen;
    public static long mResponseReceiveLen;
    public static byte[] protocolBytes;
    public static int sendBytes;
    public static SpdySession spdySessionUT;

    public static boolean shouldCreateSession() {
        if (spdySessionUT == null) {
            return bFirstSpdySession || Variables.getInstance().isGzipUpload();
        }
        return false;
    }

    public static BizResponse sendRequest(byte[] bArr) {
        long jCurrentTimeMillis;
        Logger.m1863d();
        BizResponse bizResponse = new BizResponse();
        synchronized (Lock_Object) {
            protocolBytes = bArr;
            sendBytes = 0;
            bizResponse.f4332rs = bArr.length;
        }
        synchronized (Lock_Event) {
            ByteArrayOutputStream byteArrayOutputStream = mResponseCache;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
            }
            mResponseCache = null;
            mResponseReceiveLen = 0L;
            mResponseLen = 0L;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            errorCode = -1;
            try {
                if (shouldCreateSession()) {
                    SpdyAgent spdyAgent = SpdyAgent.getInstance(Variables.getInstance().getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
                    if (TnetSecuritySDK.getInstance().getInitSecurityCheck()) {
                        spdyAgent.setAccsSslCallback(new AccsSSLCallback() { // from class: com.alibaba.analytics.core.sync.TnetUtil.1
                            @Override // org.android.spdy.AccsSSLCallback
                            public byte[] getSSLPublicKey(int i, byte[] bArr2) {
                                return TnetSecuritySDK.getInstance().staticBinarySafeDecryptNoB64(16, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr2);
                            }
                        });
                    }
                    TnetHostPort tnetHostPortTemp = TnetHostPortMgrCenter.getInstance().getTnetHostPortTemp();
                    String host = tnetHostPortTemp.getHost();
                    int port = tnetHostPortTemp.getPort();
                    Logger.m1865d("TnetUtil", "host", host, "port", Integer.valueOf(port));
                    SessionInfo sessionInfo = new SessionInfo(host, port, null, null, 0, null, new UTSessionCb(host), SpdyProtocol.SSSL_0RTT_CUSTOM);
                    if (TnetSecuritySDK.getInstance().getInitSecurityCheck()) {
                        sessionInfo.setPubKeySeqNum(8);
                    } else {
                        sessionInfo.setPubKeySeqNum(9);
                    }
                    sessionInfo.setConnectionTimeoutMs(10000);
                    synchronized (Lock_Object) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        spdySessionUT = spdyAgent.createSession(sessionInfo);
                        bizResponse.f4331ct = System.currentTimeMillis() - jCurrentTimeMillis3;
                        isGetWuaBeforeSpdySession = false;
                    }
                    Logger.m1865d("TnetUtil", "createSession");
                    Lock_Event.wait(60000L);
                } else if (spdySessionUT != null && (!bFirstSpdySession || Variables.getInstance().isGzipUpload())) {
                    sendCustomControlFrame(spdySessionUT);
                    Lock_Event.wait(60000L);
                } else {
                    closeSession();
                }
            } catch (Exception e) {
                closeSession();
                Logger.m1868e("TnetUtil", "CreateSession Exception", e);
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (jCurrentTimeMillis >= 60000) {
                closeSession();
                Logger.m1873w("TnetUtil", "WAIT_TIMEOUT");
            }
        }
        BizRequest.recordTraffic(sendBytes);
        synchronized (Lock_Object) {
            protocolBytes = null;
            sendBytes = 0;
        }
        bizResponse.errCode = errorCode;
        bizResponse.f4333rt = jCurrentTimeMillis;
        bizResponse.data = BizRequest.mResponseAdditionalData;
        BizRequest.mResponseAdditionalData = null;
        mErrorCode = errorCode;
        Logger.m1865d("TnetUtil", "PostData isSuccess", Boolean.valueOf(bizResponse.isSuccess()), TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(bizResponse.errCode), "rt", Long.valueOf(bizResponse.f4333rt));
        return bizResponse;
    }

    public static void sendCustomControlFrame(SpdySession spdySession) {
        byte[] bArr;
        synchronized (Lock_Object) {
            while (true) {
                try {
                    SpdySession spdySession2 = spdySessionUT;
                    if (spdySession == spdySession2 && spdySession2 != null && (bArr = protocolBytes) != null) {
                        int length = bArr.length;
                        int i = sendBytes;
                        if (length <= i) {
                            break;
                        }
                        try {
                            if (bArr.length - i > 131072) {
                                spdySession.sendCustomControlFrame(-1, -1, -1, 131072, ByteUtils.subBytes(bArr, i, 131072));
                                sendBytes += 131072;
                            } else {
                                int length2 = bArr.length - i;
                                if (length2 > 0) {
                                    spdySession.sendCustomControlFrame(-1, -1, -1, length2, ByteUtils.subBytes(bArr, i, length2));
                                    sendBytes += length2;
                                }
                            }
                        } catch (SpdyErrorException e) {
                            Logger.m1868e("TnetUtil", "SpdyErrorException", e);
                            if (e.SpdyErrorGetCode() != -3848) {
                                errorCode = e.SpdyErrorGetCode();
                                closeSession();
                            }
                            return;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void forceCloseSession() {
        Logger.m1863d();
        synchronized (Lock_Object) {
            try {
                SpdySession spdySession = spdySessionUT;
                if (spdySession != null) {
                    spdySession.closeSession();
                }
                bFirstSpdySession = true;
                spdySessionUT = null;
                BizRequest.closeOutputStream();
                ZipDictUtils.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        sendCallbackNotify();
    }

    public static void closeSession() {
        Logger.m1863d();
        synchronized (Lock_Object) {
            try {
                SpdySession spdySession = spdySessionUT;
                if (spdySession != null) {
                    spdySession.closeSession();
                }
                spdySessionUT = null;
                BizRequest.closeOutputStream();
                ZipDictUtils.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        sendCallbackNotify();
    }

    public static void sendCallbackNotify() {
        Object obj = Lock_Event;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static class UTSessionCb implements SessionCb, SessionExtraCb {
        public String mSecurityGuardHost;
        public byte[] sslMeta;

        @Override // org.android.spdy.SessionCb
        public void bioPingRecvCallback(SpdySession spdySession, int i) {
        }

        @Override // org.android.spdy.SessionCb
        public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        }

        @Override // org.android.spdy.SessionCb
        public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        }

        public UTSessionCb(String str) {
            this.mSecurityGuardHost = "accs_ssl_key2_" + str;
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
            if (spdySession == TnetUtil.spdySessionUT) {
                TnetUtil.sendCustomControlFrame(spdySession);
            }
        }

        @Override // org.android.spdy.SessionCb
        public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
            if (spdySession == TnetUtil.spdySessionUT) {
                if (TnetUtil.mResponseCache == null) {
                    ByteArrayOutputStream unused = TnetUtil.mResponseCache = new ByteArrayOutputStream(1024);
                    long unused2 = TnetUtil.mResponseLen = TnetUtil.getResponseBodyLen(bArr);
                }
                if (TnetUtil.mResponseLen != -1) {
                    try {
                        TnetUtil.mResponseCache.write(bArr);
                    } catch (IOException unused3) {
                    }
                    TnetUtil.mResponseReceiveLen += (long) bArr.length;
                    if (TnetUtil.mResponseLen == TnetUtil.mResponseReceiveLen - 8) {
                        try {
                            TnetUtil.mResponseCache.flush();
                        } catch (IOException unused4) {
                        }
                        byte[] byteArray = TnetUtil.mResponseCache.toByteArray();
                        try {
                            TnetUtil.mResponseCache.close();
                        } catch (IOException unused5) {
                        }
                        int unused6 = TnetUtil.errorCode = BizRequest.parseResult(byteArray);
                        if (TnetUtil.errorCode != 0) {
                            TnetUtil.closeSession();
                        }
                        TnetUtil.sendCallbackNotify();
                        return;
                    }
                    return;
                }
                int unused7 = TnetUtil.errorCode = -1;
                TnetUtil.closeSession();
                TnetUtil.sendCallbackNotify();
                return;
            }
            Logger.m1873w("TnetUtil", "[spdyCustomControlFrameRecvCallback] session != spdySessionUT");
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
            if (spdySession == TnetUtil.spdySessionUT) {
                int unused = TnetUtil.errorCode = i;
                TnetUtil.closeSession();
            }
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
            if (spdySession == TnetUtil.spdySessionUT) {
                int unused = TnetUtil.errorCode = i;
                if (SpdyCloseCallbackConfigListener.isDisable()) {
                    synchronized (TnetUtil.Lock_Object) {
                        SpdySession unused2 = TnetUtil.spdySessionUT = null;
                    }
                    return;
                }
                TnetUtil.closeSession();
            }
        }

        @Override // org.android.spdy.SessionCb
        public byte[] getSSLMeta(SpdySession spdySession) {
            if (TnetSecuritySDK.getInstance().getInitSecurityCheck()) {
                byte[] byteArray = TnetSecuritySDK.getInstance().getByteArray(this.mSecurityGuardHost);
                return byteArray != null ? byteArray : new byte[0];
            }
            return this.sslMeta;
        }

        @Override // org.android.spdy.SessionCb
        public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
            if (TnetSecuritySDK.getInstance().getInitSecurityCheck()) {
                return securityGuardPutSslTicket2(bArr);
            }
            this.sslMeta = bArr;
            return 0;
        }

        @Override // org.android.spdy.SessionExtraCb
        public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
            if (spdySession == TnetUtil.spdySessionUT) {
                TnetUtil.sendCustomControlFrame(spdySession);
            }
        }

        public final int securityGuardPutSslTicket2(byte[] bArr) {
            return (bArr == null || TnetSecuritySDK.getInstance().putByteArray(this.mSecurityGuardHost, bArr) == 0) ? -1 : 0;
        }
    }

    public static long getResponseBodyLen(byte[] bArr) {
        if (bArr == null || bArr.length < 12) {
            return -1L;
        }
        return ByteUtils.bytesToInt(bArr, 1, 3);
    }

    public static void initTnetStream() {
        synchronized (Lock_Object) {
            try {
                if (spdySessionUT == null) {
                    ZipDictUtils.clear();
                    BizRequest.initOutputStream();
                    bFirstSpdySession = true;
                } else {
                    bFirstSpdySession = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
