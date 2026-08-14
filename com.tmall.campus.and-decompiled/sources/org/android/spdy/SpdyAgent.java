package org.android.spdy;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.anythink.core.p215e.C5263b;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.text.Typography;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.adapter.AppLifecycle;
import org.android.adapter.RemoteConfigImp;
import org.android.adapter.SwitchConfig;
import org.android.adapter.ThreadPoolExecutorFactory;
import org.android.netCache.QuicSecureSpCache;
import org.android.netutil.UtilTool;
import org.android.spdy.NetWorkStatusUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes8.dex */
public final class SpdyAgent {

    @Deprecated
    public static final int ACCS_ONLINE_SERVER = 1;

    @Deprecated
    public static final int ACCS_TEST_SERVER = 0;
    private static final int JNI_ERR = -1;
    private static final int JNI_OK = 0;
    private static final int KB32 = 32768;
    private static final int KB8 = 8192;
    private static final int MAX_LONG_SESSION_COUNT = 150;
    private static final int MB5 = 5242880;
    private static final String TAG = "tnetsdk.SpdyAgent";
    private static Context context = null;
    private static final ConcurrentHashMap<String, Integer> domainHashMap;
    public static volatile boolean enableDebug = false;
    public static volatile boolean enableTimeGaurd = false;
    private static volatile SpdyAgent gSingleInstance = null;
    private static volatile long initStartTime = 0;
    private static volatile boolean loadTnetSoSucc = false;
    private static volatile int mSessionUniqueIndex;
    private static final Map<String, byte[]> mStorageMap;
    private static final QuicCacher quicSecureSpCache;

    /* JADX INFO: renamed from: r */
    private static final Lock f78472r;
    private static final ReentrantReadWriteLock rwLock;
    private static volatile long sinceInitStartLast;

    /* JADX INFO: renamed from: w */
    private static final Lock f78473w;
    static volatile int wifiConsecutiveFailCount;
    private volatile AccsSSLCallback accsSSLCallback;
    private long agentNativePtr;
    private final AtomicBoolean isAgentClosed = new AtomicBoolean();
    private final AtomicBoolean isAgentInit;
    private String proxyPassword;
    private String proxyUsername;
    private final HashMap<String, SpdySession> sessionMgr;
    private final LinkedList<SpdySession> sessionQueue;
    private static final Object loadSolock = new Object();
    private static final Object ssLCallbackLock = new Object();

    private native int closeSessionN(long j);

    private static native int configIpStackModeN(int i);

    private native int configLogFileN(String str, int i, int i2);

    private native int configLogFileN(String str, int i, int i2, int i3);

    private static native int configSwitchValueByKeyN(long j, int i, double d, String str);

    private native long createSessionN(long j, SpdySession spdySession, int i, byte[] bArr, char c, byte[] bArr2, char c2, byte[] bArr3, byte[] bArr4, Object obj, int i2, int i3, int i4, byte[] bArr5, int i5, int i6, int i7, int i8, int i9, byte[] bArr6, byte[] bArr7, byte[] bArr8);

    private native int freeAgent(long j);

    private native long initAgent(int i, int i2, int i3);

    private native void logFileCloseN();

    private native void logFileFlushN();

    private static native int pluginLoadQuicSoN(String str);

    private static native int pluginLoadZstdSoN(String str);

    @Deprecated
    public native String ResolveHost(String str, String str2, int i);

    @Deprecated
    public void switchAccsServer(int i) {
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        rwLock = reentrantReadWriteLock;
        f78472r = reentrantReadWriteLock.readLock();
        f78473w = reentrantReadWriteLock.writeLock();
        domainHashMap = new ConcurrentHashMap<>();
        mSessionUniqueIndex = 0;
        quicSecureSpCache = new QuicSecureSpCache();
        mStorageMap = new ConcurrentHashMap();
        initStartTime = 0L;
        sinceInitStartLast = 0L;
        enableDebug = false;
        enableTimeGaurd = false;
    }

    public static SpdyAgent getInstance(Context context2, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind) throws SpdyErrorException, UnsatisfiedLinkError {
        if (context2 != null && context == null) {
            context = context2;
        }
        return getInstance(context2, spdyVersion, spdySessionKind, null);
    }

    @Deprecated
    public static SpdyAgent getInstance(Context context2, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws SpdyErrorException, UnsatisfiedLinkError {
        if (gSingleInstance == null) {
            synchronized (loadSolock) {
                try {
                    if (gSingleInstance == null) {
                        gSingleInstance = new SpdyAgent(context2, accsSSLCallback);
                    }
                } finally {
                }
            }
        }
        return gSingleInstance;
    }

    private SpdyAgent(Context context2, AccsSSLCallback accsSSLCallback) throws UnsatisfiedLinkError {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.isAgentInit = atomicBoolean;
        this.proxyUsername = null;
        this.proxyPassword = null;
        this.sessionMgr = new HashMap<>(5);
        this.sessionQueue = new LinkedList<>();
        try {
            initStartTime = System.currentTimeMillis();
            setContext(context2);
            if (atomicBoolean.compareAndSet(false, true)) {
                RemoteConfigImp.initConfigFromCoreSP(context);
                loadTnetSoSucc = SoInstallMgrSdk.loadTnetSo();
                SoInstallMgrSdk.fetchLocalSoAndPluginLoad();
                this.agentNativePtr = initAgent(0, SwitchConfig.getMultiThreadNum(), SwitchConfig.getChannelMemOptEnable());
                setAccsSslCallback(accsSSLCallback);
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.spdy.SpdyAgent.1
                    @Override // java.lang.Runnable
                    public void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        RemoteConfigImp.register(SpdyAgent.context);
                        NetWorkStatusUtil.registerNetwork(SpdyAgent.context);
                        AppLifecycle.initialize(SpdyAgent.context);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        SpdyAgent.this.InitializeSecurityStuff();
                        spduLog.Tloge(SpdyAgent.TAG, "[tnetInit]", " Async task cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), "spTime", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.isAgentClosed.set(false);
        spduLog.Tloge(TAG, "[tnetInit]", " core cost:" + (System.currentTimeMillis() - initStartTime), "thread", Integer.valueOf(SwitchConfig.getMultiThreadNum()));
    }

    public static boolean isInAllowLaunchTimePass(long j) {
        if (sinceInitStartLast > j) {
            return false;
        }
        if (initStartTime == 0) {
            initStartTime = System.currentTimeMillis();
        }
        sinceInitStartLast = System.currentTimeMillis() - initStartTime;
        return sinceInitStartLast < j;
    }

    private int getDomainHashIndex(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = domainHashMap;
        Integer numValueOf = concurrentHashMap.get(str);
        if (numValueOf == null) {
            int i = mSessionUniqueIndex + 1;
            mSessionUniqueIndex = i;
            concurrentHashMap.put(str, Integer.valueOf(i));
            numValueOf = Integer.valueOf(mSessionUniqueIndex);
        }
        return numValueOf.intValue();
    }

    public void clearSpdySession(String str) {
        if (str == null) {
            return;
        }
        Lock lock = f78473w;
        lock.lock();
        try {
            this.sessionMgr.remove(str);
            lock.unlock();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f78473w.unlock();
            }
        }
    }

    public void InitializeSecurityStuff() {
        quicSecureSpCache.init(context);
        AndroidTrustAnchors.getInstance().InitializeFromPresetCertificat();
    }

    public static boolean isQuicReady() {
        return SoInstallMgrSdk.loadQuicSucc;
    }

    public static void registerQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        SoInstallMgrSdk.registerQuicListener(iPluginFetchCallback);
    }

    public static void unregisterQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        SoInstallMgrSdk.unregisterQuicListener(iPluginFetchCallback);
    }

    public static boolean checkLoadSucc() {
        return loadTnetSoSucc;
    }

    private void checkLoadSo() throws SpdyErrorException {
        if (SoInstallMgrSdk.fetchLocalSOStartTime == 0) {
            SoInstallMgrSdk.fetchLocalSoAndPluginLoad();
        }
        if (SoInstallMgrSdk.fetchRemoteSOStartTime == 0) {
            SoInstallMgrSdk.fetchRemoteSoAndPluginLoad();
        }
        if (loadTnetSoSucc) {
            return;
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        synchronized (loadSolock) {
            try {
                if (loadTnetSoSucc) {
                    return;
                }
                loadTnetSoSucc = SoInstallMgrSdk.loadTnetSo();
                this.agentNativePtr = initAgent(0, SwitchConfig.getMultiThreadNum(), SwitchConfig.getChannelMemOptEnable());
                if (!loadTnetSoSucc) {
                    throw new SpdyErrorException("So load fail", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
                }
            } finally {
            }
        }
    }

    public static void setContext(Context context2) {
        if (context2 == null) {
            context2 = UtilTool.getDefaultAppContext();
        }
        context = context2;
    }

    public static Context getContext() {
        if (context == null) {
            context = UtilTool.getDefaultAppContext();
        }
        return context;
    }

    public void setProxyUsernamePassword(String str, String str2) {
        this.proxyUsername = str;
        this.proxyPassword = str2;
    }

    public static void securityCheck(int i, int i2) {
        if (i >= 32768) {
            throw new SpdyErrorException("INVALID_PARAM:total1=" + i, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        if (i2 < 8192) {
            return;
        }
        throw new SpdyErrorException("INVALID_PARAM:value=" + i2, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public static void tableListJudge(int i) {
        if (i < 5242880) {
            return;
        }
        throw new SpdyErrorException("INVALID_PARAM:total2=" + i, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public static void InvlidCharJudge(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            if ((b & 255) < 32 || (b & 255) > 126) {
                bArr[i] = InterfaceC5106c.f17082c;
            }
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            byte b2 = bArr2[i2];
            if ((b2 & 255) < 32 || (b2 & 255) > 126) {
                bArr2[i2] = InterfaceC5106c.f17082c;
            }
        }
    }

    public static void headJudge(Map<String, String> map) {
        if (map != null) {
            int length = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                InvlidCharJudge(key.getBytes(), value.getBytes());
                length += key.length() + 1 + value.length();
                securityCheck(length, value.length());
            }
        }
    }

    public static String mapBodyToString(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map == null) {
            return null;
        }
        int length = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(key);
            sb.append(C3734a.f5362h);
            sb.append(value);
            sb.append(Typography.amp);
            length += key.length() + 1 + value.length();
            tableListJudge(length);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public static byte[] dataproviderToByteArray(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider) {
        byte[] bytes;
        headJudge(spdyRequest.getHeaders());
        if (spdyDataProvider == null) {
            return null;
        }
        String strMapBodyToString = mapBodyToString(spdyDataProvider.postBody);
        if (strMapBodyToString != null) {
            bytes = strMapBodyToString.getBytes();
        } else {
            bytes = spdyDataProvider.data;
        }
        if (bytes == null || bytes.length < 5242880) {
            return bytes;
        }
        throw new SpdyErrorException("INVALID_PARAM:total=" + bytes.length, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i, i2, -1);
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2, int i3) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i, i2, i3, null, 0, 0, -1, null, null, false, false, false, 0);
    }

    public SpdySession createSession(SessionInfo sessionInfo) throws SpdyErrorException {
        return createSession(sessionInfo.getAuthority(), sessionInfo.getDomain(), sessionInfo.getSessonUserData(), sessionInfo.getSessionCb(), sessionInfo.getSessionCustomExtraCb(), sessionInfo.getMode(), sessionInfo.getPubKeySeqNum(), sessionInfo.getConnectionTimeoutMs(), sessionInfo.getCertHost(), sessionInfo.getXquicCongControl(), sessionInfo.getRecvRateBps(), sessionInfo.getMss(), sessionInfo.getTunnelDomain(), sessionInfo.getTunnelStrategyList(), sessionInfo.getMultiPathCompensateEnable(), sessionInfo.getMultiPathParallelAddSpeedEnable(), sessionInfo.isTryForceCellular(), sessionInfo.getConnectIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i, int i2, int i3, String str3, int i4, int i5, int i6, String str4, ArrayList<StrategyInfo> arrayList, boolean z, boolean z2, boolean z3, int i7) throws Throwable {
        char c;
        byte[] bArr;
        char c2;
        int i8;
        int i9;
        byte[] bArr2;
        boolean z4;
        byte[] bArr3;
        SpdyAgent spdyAgent;
        int domainHashIndex;
        byte[] bytes;
        byte[] bytes2;
        int i10;
        SpdySession spdySession;
        String str5 = str;
        if (str5 == null) {
            throw new SpdyErrorException("invalid param, authority null,", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        if ((i & 2) != 0) {
            throw new SpdyErrorException("SPDY disable", TnetStatusCode.TNET_JNI_ERR_NOT_SUPPORT_API);
        }
        int i11 = (SwitchConfig.isPublicKeyToPlainEnable() && (i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10)) ? i2 + 1 : i2;
        String hostFromDomain = SpdySession.getHostFromDomain(str2);
        boolean zIsInMultiSessionHostWhiteList = SwitchConfig.isInMultiSessionHostWhiteList(hostFromDomain);
        int i12 = !zIsInMultiSessionHostWhiteList ? 0 : i7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = (SwitchConfig.isMultipathNetworkUpperEnable() && z3) ? 1 : 0;
        String[] strArrSplit = str5.split("/");
        int iLastIndexOf = strArrSplit[0].lastIndexOf(58);
        String strSubstring = strArrSplit[0].substring(0, iLastIndexOf);
        String strSubstring2 = strArrSplit[0].substring(iLastIndexOf + 1);
        byte[] bytes3 = "0.0.0.0".getBytes();
        if (strArrSplit.length != 1 && (i & MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME) == 0) {
            String[] strArrSplit2 = strArrSplit[1].split(SymbolExpUtil.SYMBOL_COLON);
            byte[] bytes4 = strArrSplit2[0].getBytes();
            c = (char) Integer.parseInt(strArrSplit2[1]);
            bArr = bytes4;
        } else {
            str5 = str5 + "/0.0.0.0:0";
            c = 0;
            bArr = bytes3;
        }
        String str6 = str5 + str2 + "_" + i + "_" + i13 + "_" + i12;
        SpdySession spdySession2 = getSpdySession(str6);
        int i14 = i13;
        if (spdySession2 != null) {
            spduLog.Tloge(TAG, spdySession2.getSessionSeq(), "old session", AtomString.ATOM_EXT_ref, Integer.valueOf(spdySession2.getRefCount()), "uniqueKey", str6);
            return spdySession2;
        }
        if (SwitchConfig.isDnsBlackConnectLockOptEnable()) {
            try {
                if (UtilTool.checkHostValidAndNotIp(strSubstring)) {
                    strSubstring = InetAddress.getByName(strSubstring).getHostAddress();
                    i9 = 0;
                    i8 = 1;
                    c2 = 3;
                    spduLog.Tloge(TAG, null, "host dns Resolver", "addr", strSubstring, "key", str6);
                } else {
                    c2 = 3;
                    i8 = 1;
                    i9 = 0;
                }
                bArr2 = null;
            } catch (Exception e) {
                spduLog.Tloge(TAG, null, "dns error", "key", str6, C4541e.f11120a, e);
                throw new SpdyErrorException("dns error: " + e.toString(), TnetStatusCode.TNET_SESSION_DNS_FAIL);
            }
        } else {
            bArr2 = null;
            c2 = 3;
            i8 = 1;
            i9 = 0;
        }
        Lock lock = f78473w;
        lock.lock();
        try {
            int i15 = i12;
            byte[] bArr4 = bArr2;
            char c3 = c2;
            String str7 = strSubstring;
            try {
                SpdySession spdySession3 = new SpdySession(0L, this, str5, str2, hostFromDomain, str3, sessionCb, sessionCustomExtraCb, i, i11, obj, str4, arrayList, z, z2, i14);
                spdySession3.setSessionPoolUniqueKey(str6);
                int connectFastTimeout = spdySession3.getConnectFastTimeout(i3);
                byte[] tunnelInfoBytes = spdySession3.getTunnelInfoBytes();
                String connectOptionConfig = ((i & 256) == 0 && (i & 4) == 0) ? bArr4 : SwitchConfig.getConnectOptionConfig(str3);
                spdySession3.preProcessProtocol(tunnelInfoBytes, str7);
                if ((spdySession3.getUsedProtocolMode() & 512) == 0) {
                    z4 = z3;
                    bArr3 = bArr4;
                } else {
                    z4 = z3;
                    bArr3 = tunnelInfoBytes;
                }
                int connectTryForceCellular = spdySession3.getConnectTryForceCellular(z4);
                byte[] bytes5 = str3 == null ? bArr4 : str3.getBytes();
                byte[] bytes6 = str4 == null ? bArr4 : str4.getBytes();
                if (zIsInMultiSessionHostWhiteList && i15 != 0) {
                    domainHashIndex = mSessionUniqueIndex + 1;
                    mSessionUniqueIndex = domainHashIndex;
                    spdyAgent = this;
                } else {
                    spdyAgent = this;
                    try {
                        domainHashIndex = spdyAgent.getDomainHashIndex(str2 + i);
                    } catch (Throwable th) {
                        th = th;
                        f78473w.unlock();
                        throw th;
                    }
                }
                int i16 = domainHashIndex;
                String str8 = spdyAgent.proxyUsername;
                if (str8 == null || spdyAgent.proxyPassword == null) {
                    bytes = bArr4;
                    bytes2 = bytes;
                } else {
                    bytes = str8.getBytes();
                    bytes2 = spdyAgent.proxyPassword.getBytes();
                }
                byte[] bArr5 = bArr3;
                Object obj2 = str5;
                long jCreateSessionN = createSessionN(spdyAgent.agentNativePtr, spdySession3, i16, str7.getBytes(), (char) Integer.parseInt(strSubstring2), bArr, c, bytes, bytes2, obj, spdySession3.getUsedProtocolMode(), i11, connectFastTimeout, bytes5, i4, spdySession3.getSessionParameter(), i5, i6, connectTryForceCellular > 0 ? i8 : i9, bytes6, bArr5, connectOptionConfig == 0 ? bArr4 : connectOptionConfig.getBytes());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                spdySession3.mSuperviseConnectInfo.createTime = jCurrentTimeMillis2;
                String sessionSeq = spdySession3.getSessionSeq();
                Object[] objArr = new Object[38];
                objArr[i9] = "authority";
                objArr[i8] = obj2;
                objArr[2] = C5263b.a.f18272H;
                objArr[c3] = str2;
                objArr[4] = "certHost";
                objArr[5] = str3;
                objArr[6] = "protocol";
                objArr[7] = Integer.valueOf(i);
                objArr[8] = "timeOut";
                objArr[9] = Integer.valueOf(connectFastTimeout);
                objArr[10] = "tunnel";
                objArr[11] = bArr5 == null ? bArr4 : new String(bArr5);
                objArr[12] = "cellular";
                objArr[13] = Integer.valueOf(connectTryForceCellular);
                objArr[14] = FileProvider.ATTR_PATH;
                objArr[15] = Boolean.valueOf((spdySession3.getUsedProtocolMode() & 2048) != 0 ? i8 : i9);
                objArr[16] = "timeoutChange";
                objArr[17] = Boolean.valueOf(i3 != connectFastTimeout ? i8 : i9);
                objArr[18] = "wifiFailCnt";
                objArr[19] = Integer.valueOf(wifiConsecutiveFailCount);
                objArr[20] = "para";
                objArr[21] = Integer.valueOf(spdySession3.getSessionParameter());
                objArr[22] = "option";
                objArr[23] = connectOptionConfig;
                objArr[24] = AtomString.ATOM_EXT_ref;
                objArr[25] = Integer.valueOf(spdySession3.getRefCount());
                objArr[26] = "index";
                objArr[27] = Integer.valueOf(i16);
                objArr[28] = "cIndex";
                objArr[29] = Integer.valueOf(i15);
                objArr[30] = "seqNum";
                objArr[31] = Integer.valueOf(i2);
                objArr[32] = "newSeq";
                objArr[33] = Integer.valueOf(i11);
                objArr[34] = "cost";
                objArr[35] = Long.valueOf(jCurrentTimeMillis2);
                objArr[36] = "mss";
                objArr[37] = Integer.valueOf(i6);
                spduLog.Tloge(TAG, sessionSeq, "create new session", objArr);
                if ((jCreateSessionN & 1) == 1) {
                    i10 = (int) (jCreateSessionN >> i8);
                    jCreateSessionN = 0;
                } else {
                    i10 = i9;
                }
                try {
                    if (jCreateSessionN != 0) {
                        spdySession3.setSessionNativePtr(jCreateSessionN);
                        this.sessionMgr.put(str6, spdySession3);
                        this.sessionQueue.add(spdySession3);
                        spdySession = spdySession3;
                    } else {
                        if (i10 != 0) {
                            throw new SpdyErrorException("create session error: " + i10, i10);
                        }
                        spdySession = bArr4;
                    }
                    lock.unlock();
                    return spdySession;
                } catch (Throwable th2) {
                    th = th2;
                    f78473w.unlock();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private SpdySession getSpdySession(String str) {
        SpdySession spdySession;
        agentIsOpen();
        Lock lock = f78472r;
        lock.lock();
        try {
            SpdySession spdySession2 = this.sessionMgr.get(str);
            boolean z = this.sessionMgr.size() >= 150;
            lock.unlock();
            if (z) {
                throw new SpdyErrorException("SPDY_SESSION_EXCEED_MAXED", TnetStatusCode.TNET_SESSION_EXCEED_MAXED);
            }
            if (spdySession2 != null) {
                spdySession2.increRefCount();
                return spdySession2;
            }
            Lock lock2 = f78473w;
            lock2.lock();
            try {
                spdySession = this.sessionMgr.get(str);
                lock2.unlock();
            } catch (Throwable unused) {
                f78473w.unlock();
                spdySession = null;
            }
            if (spdySession == null) {
                return null;
            }
            spdySession.increRefCount();
            return spdySession;
        } catch (Throwable th) {
            f78472r.unlock();
            throw th;
        }
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i, 0, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i, i2, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i, int i2) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, null, i, i2);
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, (SslCertcb) null, i);
    }

    private void agentIsOpen() {
        if (this.isAgentClosed.get()) {
            throw new SpdyErrorException("SPDY_JNI_ERR_ASYNC_CLOSE", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
        checkLoadSo();
    }

    public void close() {
        if (SwitchConfig.isAgentFreeEnable() && !this.isAgentClosed.getAndSet(true)) {
            f78473w.lock();
            try {
                SpdySession spdySessionPoll = this.sessionQueue.poll();
                while (true) {
                    SpdySession spdySession = spdySessionPoll;
                    if (spdySession == null) {
                        break;
                    }
                    spdySession.closeInternal();
                    spdySessionPoll = this.sessionQueue.poll();
                }
            } finally {
                try {
                    th.printStackTrace();
                } finally {
                }
            }
            long j = this.agentNativePtr;
            if (j != 0) {
                try {
                    freeAgent(j);
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                }
                this.agentNativePtr = 0L;
            }
            Lock lock = f78473w;
            lock.lock();
            try {
                this.sessionMgr.clear();
            } catch (Throwable th) {
                try {
                    lock = f78473w;
                } finally {
                }
            }
            lock.unlock();
        }
    }

    public void removeSession(SpdySession spdySession) {
        Lock lock = f78473w;
        lock.lock();
        try {
            this.sessionQueue.remove(spdySession);
            lock.unlock();
        } catch (Throwable th) {
            f78473w.unlock();
            throw th;
        }
    }

    public int closeSession(long j) {
        return closeSessionN(j);
    }

    public static String[] mapToByteArray(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i] = entry.getKey();
            strArr[i + 1] = entry.getValue();
            i += 2;
        }
        return strArr;
    }

    public static Map<String, List<String>> stringArrayToMap(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        HashMap map = new HashMap(5);
        int i = 0;
        while (true) {
            int i2 = i + 2;
            if (i2 > strArr.length) {
                return map;
            }
            String str = strArr[i];
            if (str == null) {
                break;
            }
            int i3 = i + 1;
            if (strArr[i3] == null) {
                break;
            }
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(strArr[i], arrayList);
            }
            arrayList.add(strArr[i3]);
            i = i2;
        }
        return null;
    }

    public void setAccsSslCallback(AccsSSLCallback accsSSLCallback) {
        if (accsSSLCallback == null) {
            spduLog.Tloge(TAG, null, "[setAccsSslCallback] cb null", new Object[0]);
            return;
        }
        synchronized (ssLCallbackLock) {
            this.accsSSLCallback = accsSSLCallback;
            spduLog.Tloge(TAG, null, "[setAccsSslCallback]", accsSSLCallback.getClass(), "cb", this.accsSSLCallback);
        }
    }

    private void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionConnectCB] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdySessionConnectCB] - session|session.intenalcb is null");
            return;
        }
        spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
        spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionConnectCB]", "stat", spdySession.getConnectInfoOnConnected());
        spdySession.intenalcb.spdySessionConnectCB(spdySession, superviseConnectInfo);
    }

    private void spdySessionFailedError(SpdySession spdySession, int i, Object obj, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionFailedError] - ");
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionFailedError] - session|session.intenalcb is null");
            return;
        }
        try {
            spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "spdySessionFailedError", "errcode", Integer.valueOf(i), "stat", spdySession.getConnectInfoOnDisConnected());
            spdySession.checkWifiConsecutiveFailStatus(i);
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionFailedError(spdySession, i, obj);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th) {
            spdySession.cleanUp();
            throw th;
        }
    }

    private void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        spduLog.Logi(TAG, "[spdySessionCloseCallback] - errorCode = ", i);
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionCloseCallback] - session|session.intenalcb is null");
            return;
        }
        try {
            if (!spdySession.isBg && AppLifecycle.isAppBackground() && i == -2301) {
                superviseConnectInfo.bgForbiddenTime = System.currentTimeMillis() - AppLifecycle.getLastEnterBackgroundTime();
            }
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spdySession.checkWifiConsecutiveFailStatus(i);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionCloseCallback]", "errcode", Integer.valueOf(i));
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th) {
            spdySession.cleanUp();
            throw th;
        }
    }

    private void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, int i, SpdyByteArray spdyByteArray, ByteBuffer byteBuffer, int i2, int i3) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - ");
        if (i2 == 1) {
            spdyByteArray.setDirectBufferMode(true);
            spdyByteArray.setDirectByteBuffer(byteBuffer);
        }
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataChunkRecvCB(spdySession, z, j, spdyByteArray, i3);
        }
    }

    private void spdyDataRecvCallback(SpdySession spdySession, boolean z, int i, int i2, int i3) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataRecvCallback] - ");
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataRecvCallback(spdySession, z, j, i2, i3);
        }
    }

    private void spdyDataSendCallback(SpdySession spdySession, boolean z, int i, int i2, int i3) {
        Intenalcb intenalcb;
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataSendCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataSendCallback(spdySession, z, j, i2, i3);
        }
    }

    private void spdyStreamCloseCallback(SpdySession spdySession, int i, int i2, int i3, SuperviseData superviseData) {
        int i4;
        spduLog.Logi(TAG, "[spdyStreamCloseCallback] - ");
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamCloseCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i2 == 0) {
            wifiConsecutiveFailCount = 0;
        }
        if (superviseData != null) {
            try {
                superviseData.spdySession = spdySession;
                if (spdySession.isQUIC() && (i4 = superviseData.unreliableChannelMss) != spdySession.unreliableChannelMss) {
                    spdySession.unreliableChannelMss = i4;
                }
                if (spdySession.isTunnel()) {
                    superviseData.tunnelType = spdySession.mSuperviseConnectInfo.tunnelType;
                    if (spdySession.isTunnelProxyClose()) {
                        superviseData.tunnelDegraded = 1;
                        superviseData.tunnelErrorCode = spdySession.mSuperviseConnectInfo.tunnelErrorCode;
                    }
                }
            } catch (Exception unused) {
            }
        }
        spdySession.intenalcb.spdyStreamCloseCallback(spdySession, j, i2, i3, superviseData);
    }

    private void spdyPingRecvCallback(SpdySession spdySession, int i, Object obj) {
        spduLog.Logi(TAG, "[spdyPingRecvCallback] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyPingRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i > 0) {
            wifiConsecutiveFailCount = 0;
        }
        spdySession.intenalcb.spdyPingRecvCallback(spdySession, i, obj);
    }

    private void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr, SuperviseData superviseData) {
        int i5;
        spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - ");
        if (spdySession == null || (spdySession.intenalcb == null && spdySession.customExtraCb == null)) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular()) {
            wifiConsecutiveFailCount = 0;
        }
        System.currentTimeMillis();
        SessionCustomExtraCb sessionCustomExtraCb = spdySession.customExtraCb;
        if (sessionCustomExtraCb != null) {
            sessionCustomExtraCb.onCustomFrameRecvCallback(spdySession, obj, i, i2, i3, i4, bArr, superviseData, null);
        } else {
            spdySession.intenalcb.spdyCustomControlFrameRecvCallback(spdySession, obj, i, i2, i3, i4, bArr);
        }
        if ((spdySession.getMode() & 256) == 0 || (spdySession.getMode() & 16) == 0 || superviseData == null || (i5 = superviseData.unreliableChannelMss) <= spdySession.unreliableChannelMss) {
            return;
        }
        spdySession.unreliableChannelMss = i5;
    }

    private void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyCustomControlFrameFailCallback(spdySession, obj, i, i2);
        }
    }

    private void bioPingRecvCallback(SpdySession spdySession, int i) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[bioPingRecvCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[bioPingRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.bioPingRecvCallback(spdySession, i);
        }
    }

    private void spdyRequestRecvCallback(SpdySession spdySession, int i, int i2) {
        Intenalcb intenalcb;
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyRequestRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyRequestRecvCallback(spdySession, j, i2);
        }
    }

    private void spdyStreamResponseRecv(SpdySession spdySession, int i, byte[] bArr, int[] iArr, int i2) {
        spduLog.Logi(TAG, "[spdyStreamResponseRecv] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamResponseRecv] - session|session.intenalcb is null");
            return;
        }
        String[] strArr = new String[iArr.length];
        HTTPHeaderPool hTTPHeaderPool = HTTPHeaderPool.getInstance();
        int i3 = 0;
        for (int i4 = 0; i4 < iArr.length; i4 += 2) {
            strArr[i4] = hTTPHeaderPool.GetValueString(ByteBuffer.wrap(bArr, i3, iArr[i4]));
            int i5 = i3 + iArr[i4];
            int i6 = i4 + 1;
            int i7 = iArr[i6];
            if (i7 > 32) {
                strArr[i6] = new String(bArr, i5, i7);
            } else {
                strArr[i6] = hTTPHeaderPool.GetValueString(ByteBuffer.wrap(bArr, i5, i7));
            }
            i3 = i5 + iArr[i6];
        }
        spdySession.intenalcb.spdyOnStreamResponse(spdySession, ((long) i) & 4294967295L, stringArrayToMap(strArr), i2);
    }

    private void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdySessionOnWritable] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdySessionOnWritable] - session|session.intenalcb is null");
            return;
        }
        try {
            intenalcb.spdySessionOnWritable(spdySession, obj, i);
        } catch (Throwable th) {
            spduLog.Loge(TAG, "[spdySessionOnWritable] - exception:", th);
        }
    }

    private byte[] getSSLPublicKey(int i, byte[] bArr) {
        byte[] sSLPublicKey;
        if (isInAllowLaunchTimePass(SwitchConfig.getAllowLaunchPassTime()) && SwitchConfig.isCDNPublicKeyToPlainEnable() && i == 1) {
            spduLog.Tloge(TAG, null, "[getSSLPublicKey] second refresh cdn pubkey to plain", "num", Integer.valueOf(i));
            return null;
        }
        synchronized (ssLCallbackLock) {
            try {
                if (this.accsSSLCallback != null) {
                    sSLPublicKey = this.accsSSLCallback.getSSLPublicKey(i, bArr);
                } else {
                    spduLog.Tloge(TAG, null, "getSSLPublicKey fail, cb is null", new Object[0]);
                    sSLPublicKey = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sSLPublicKey == null) {
            spduLog.Tloge(TAG, null, "getSSLPublicKey fail", "cb", this.accsSSLCallback, "num", Integer.valueOf(i), "cipher", bArr);
        }
        return sSLPublicKey;
    }

    private int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        Intenalcb intenalcb;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[putSSLMeta] - session|session.intenalcb is null");
            return -1;
        }
        return intenalcb.putSSLMeta(spdySession, bArr);
    }

    private byte[] getSSLMeta(SpdySession spdySession) {
        Intenalcb intenalcb;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[getSSLMeta] - session|session.intenalcb is null");
            return null;
        }
        return intenalcb.getSSLMeta(spdySession);
    }

    private int bindSocketFd2NetworkInterfaceN(int i, int i2) {
        if (i2 == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_WIFI.getInterfaceStatus()) {
            return NetWorkStatusUtil.bindSocketFdUnderWifiNetwork(i);
        }
        if (i2 == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR.getInterfaceStatus()) {
            return NetWorkStatusUtil.bindSocketFdUnderCellularNetwork(i);
        }
        return -1;
    }

    public HashMap<String, SpdySession> getAllSession() {
        return this.sessionMgr;
    }

    public int configLogFile(String str, int i, int i2) {
        if (loadTnetSoSucc) {
            return configLogFileN(str, i, i2);
        }
        return -1;
    }

    public int configLogFile(String str, int i, int i2, int i3) {
        if (loadTnetSoSucc) {
            return configLogFileN(str, i, i2, i3);
        }
        return -1;
    }

    public void logFileFlush() {
        if (loadTnetSoSucc) {
            logFileFlushN();
        }
    }

    public void logFileClose() {
        if (loadTnetSoSucc) {
            logFileFlushN();
            logFileCloseN();
        }
    }

    private boolean commonCacheStore(final String str, final String str2, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            mStorageMap.put(str, str2.getBytes());
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.spdy.SpdyAgent.2
                @Override // java.lang.Runnable
                public void run() {
                    if (SwitchConfig.isQuic0RttOptEnable()) {
                        SpdyAgent.quicSecureSpCache.store(str, str2);
                    }
                }
            });
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private byte[] commonCacheLoad(String str, int i) {
        try {
            Map<String, byte[]> map = mStorageMap;
            byte[] bArr = map.get(str);
            if (bArr != null) {
                return bArr;
            }
            if (!SwitchConfig.isQuic0RttOptEnable()) {
                return null;
            }
            byte[] bArrLoad = quicSecureSpCache.load(str);
            if (bArrLoad != null) {
                map.put(str, bArrLoad);
            }
            return bArrLoad;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private void commonCacheRemove(final String str, int i) {
        try {
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.spdy.SpdyAgent.3
                @Override // java.lang.Runnable
                public void run() {
                    SpdyAgent.mStorageMap.remove(str);
                    if (SwitchConfig.isQuic0RttOptEnable()) {
                        SpdyAgent.quicSecureSpCache.remove(str);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private int getNetWorkStatus() {
        boolean zIsWifi = NetWorkStatusUtil.isWifi();
        return NetWorkStatusUtil.isMobile() ? (zIsWifi ? 1 : 0) | 2 : zIsWifi ? 1 : 0;
    }

    private int AndroidVerifyProof(String[] strArr) {
        return QuicProofVerifier.VerifyProof(null, strArr);
    }

    private int getActiveInterfaceType() {
        return NetWorkStatusUtil.currentInterfaceStatus.getInterfaceStatus();
    }

    private int logOutput(final int i, final String str, final String str2, final String str3) {
        if (!SwitchConfig.isTLogEnable()) {
            return -1;
        }
        try {
            ThreadPoolExecutorFactory.submitLogTask(new Runnable() { // from class: org.android.spdy.SpdyAgent.4
                @Override // java.lang.Runnable
                public void run() {
                    spduLog.logAdapter(i, str, str2, str3, new Object[0]);
                }
            });
            return 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void configSwitchValueByKey(long j, int i, double d, String str) {
        if (loadTnetSoSucc) {
            configSwitchValueByKeyN(j, i, d, str);
        }
    }

    public static boolean pluginLoadQuicSo(String str) {
        return loadTnetSoSucc && pluginLoadQuicSoN(str) == 0;
    }

    public static boolean pluginLoadZstdSo(String str) {
        return loadTnetSoSucc && pluginLoadZstdSoN(str) == 0;
    }

    public static int configIpStackMode(int i) {
        if (loadTnetSoSucc) {
            return configIpStackModeN(i);
        }
        return -1;
    }
}
