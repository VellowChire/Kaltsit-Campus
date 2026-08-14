package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import anet.channel.SessionParamStat;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.entity.ProtocolType;
import anet.channel.entity.SessionType;
import anet.channel.statist.SwitchFlowStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.dispatch.IAmdcSign;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.HttpUrl;
import anet.channel.util.SessionSeq;
import anet.channel.util.StringUtils;
import anet.channel.util.Utils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: classes.dex */
public class SessionCenter {
    public static Map<Config, SessionCenter> instancesMap = new HashMap();
    public static boolean mInit = false;
    public final AccsSessionManager accsSessionManager;
    public Config config;
    public Context context;
    public final InnerListener innerListener;
    public String seqNum;
    public final SessionPool sessionPool = new SessionPool();
    public final SessionPool retryReqSessionPool = new SessionPool();
    public final Map<String, SessionRequest> srCacheMap = new HashMap();
    public final LruCache<String, SessionRequest> srConcurrencyCache = new LruCache<>(32);
    public final SessionAttributeManager attributeManager = new SessionAttributeManager();

    public static synchronized void init(Context context) {
        try {
            if (context == null) {
                ALog.m356e("awcn.SessionCenter", "context is null!", null, new Object[0]);
                throw new NullPointerException("init failed. context is null");
            }
            GlobalAppRuntimeInfo.setContext(context.getApplicationContext());
            if (!mInit) {
                Map<Config, SessionCenter> map = instancesMap;
                Config config = Config.DEFAULT_CONFIG;
                map.put(config, new SessionCenter(config));
                AppLifecycle.initialize();
                if (!AwcnConfig.isTbNextLaunch()) {
                    StrategyCenter.getInstance().initialize(GlobalAppRuntimeInfo.getContext());
                }
                mInit = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void init(Context context, Config config) {
        if (context == null) {
            ALog.m356e("awcn.SessionCenter", "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
        if (config == null) {
            ALog.m356e("awcn.SessionCenter", "paramter config is null!", null, new Object[0]);
            throw new NullPointerException("init failed. config is null");
        }
        init(context);
        if (!instancesMap.containsKey(config)) {
            instancesMap.put(config, new SessionCenter(config));
        }
    }

    public SessionCenter(final Config config) {
        InnerListener innerListener = new InnerListener();
        this.innerListener = innerListener;
        this.context = GlobalAppRuntimeInfo.getContext();
        this.config = config;
        this.seqNum = config.getAppkey();
        innerListener.registerAll();
        this.accsSessionManager = new AccsSessionManager(this);
        if (config.getAppkey().equals("[default]")) {
            return;
        }
        final String appkey = config.getAppkey();
        ALog.m356e("awcn.SessionCenter", "amdc set sign start！", null, new Object[0]);
        AmdcRuntimeInfo.setSign(new IAmdcSign() { // from class: anet.channel.SessionCenter.1
            @Override // anet.channel.strategy.dispatch.IAmdcSign
            public String getAppkey() {
                return appkey;
            }

            @Override // anet.channel.strategy.dispatch.IAmdcSign
            public String sign(String str) {
                return config.getSecurity().sign(SessionCenter.this.context, "HMAC_SHA1", getAppkey(), str);
            }

            @Override // anet.channel.strategy.dispatch.IAmdcSign
            public String aesEncryptStr(String str) {
                return config.getSecurity().aesEncryptStr(appkey, str);
            }

            @Override // anet.channel.strategy.dispatch.IAmdcSign
            public String aesDecryptStr(String str) {
                return config.getSecurity().aesDecryptStr(appkey, str);
            }

            @Override // anet.channel.strategy.dispatch.IAmdcSign
            public boolean useSecurityGuard() {
                return !config.getSecurity().isSecOff();
            }
        });
    }

    public static synchronized void switchEnvironment(ENV env) {
        try {
            if (GlobalAppRuntimeInfo.getEnv() != env) {
                ALog.m356e("awcn.SessionCenter", "switch env", null, "old", GlobalAppRuntimeInfo.getEnv(), AtomString.ATOM_new, env);
                GlobalAppRuntimeInfo.setEnv(env);
                StrategyCenter.getInstance().switchEnv();
                SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).switchAccsServer(env == ENV.TEST ? 0 : 1);
            }
            Iterator<Map.Entry<Config, SessionCenter>> it = instancesMap.entrySet().iterator();
            while (it.hasNext()) {
                SessionCenter value = it.next().getValue();
                if (value.config.getEnv() != env) {
                    ALog.m356e("awcn.SessionCenter", "remove instance", value.seqNum, "ENVIRONMENT", value.config.getEnv());
                    value.accsSessionManager.forceCloseSession("accs_switch_env", false);
                    value.innerListener.unRegisterAll();
                    it.remove();
                }
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.SessionCenter", "switch env error.", null, th, new Object[0]);
        }
    }

    public static synchronized SessionCenter getInstance(String str) {
        Config configByTag;
        configByTag = Config.getConfigByTag(str);
        if (configByTag == null) {
            throw new RuntimeException("tag not exist!");
        }
        return getInstance(configByTag);
    }

    public static synchronized SessionCenter getInstance(Config config) {
        SessionCenter sessionCenter;
        Context appContext;
        try {
            if (config == null) {
                throw new NullPointerException("config is null!");
            }
            if (!mInit && (appContext = Utils.getAppContext()) != null) {
                init(appContext);
            }
            sessionCenter = instancesMap.get(config);
            if (sessionCenter == null) {
                sessionCenter = new SessionCenter(config);
                instancesMap.put(config, sessionCenter);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sessionCenter;
    }

    @Deprecated
    public static synchronized SessionCenter getInstance() {
        Context appContext;
        try {
            if (!mInit && (appContext = Utils.getAppContext()) != null) {
                init(appContext);
            }
            SessionCenter sessionCenter = null;
            for (Map.Entry<Config, SessionCenter> entry : instancesMap.entrySet()) {
                SessionCenter value = entry.getValue();
                if (entry.getKey() != Config.DEFAULT_CONFIG) {
                    return value;
                }
                sessionCenter = value;
            }
            return sessionCenter;
        } catch (Throwable th) {
            throw th;
        }
    }

    public Session getThrowsException(String str, long j) throws Exception {
        return getInternal(HttpUrl.parse(str), SessionType.ALL, ProtocolType.ALL, j, null);
    }

    @Deprecated
    public Session getThrowsException(String str, ConnType.TypeLevel typeLevel, long j) throws Exception {
        return getInternal(HttpUrl.parse(str), typeLevel == ConnType.TypeLevel.SPDY ? SessionType.LONG_LINK : SessionType.SHORT_LINK, ProtocolType.ALL, j, null);
    }

    public Session getThrowsException(HttpUrl httpUrl, int i, long j, SessionParamStat sessionParamStat) throws Exception {
        return getInternal(httpUrl, i, ProtocolType.ALL, j, null, sessionParamStat);
    }

    public Session getThrowsException(HttpUrl httpUrl, int i, long j) throws Exception {
        return getInternal(httpUrl, i, ProtocolType.ALL, j, null);
    }

    public Session get(String str, long j) {
        return get(HttpUrl.parse(str), SessionType.ALL, j);
    }

    @Deprecated
    public Session get(String str, ConnType.TypeLevel typeLevel, long j) {
        return get(HttpUrl.parse(str), typeLevel == ConnType.TypeLevel.SPDY ? SessionType.LONG_LINK : SessionType.SHORT_LINK, j);
    }

    public Session get(HttpUrl httpUrl, int i, long j) {
        return get(httpUrl, i, ProtocolType.ALL, j);
    }

    public Session get(HttpUrl httpUrl, int i, int i2, long j) {
        return get(httpUrl, i, i2, j, null);
    }

    public Session get(HttpUrl httpUrl, int i, int i2, long j, SessionParamStat sessionParamStat) {
        try {
            return getInternal(httpUrl, i, i2, j, null, sessionParamStat);
        } catch (NoAvailStrategyException e) {
            httpUrl.isNoStrategy = true;
            ALog.m356e("awcn.SessionCenter", "[Get] no strategy! " + e.getMessage(), this.seqNum, "url", httpUrl.urlString());
            return null;
        } catch (NoSocketPermissionInBgException unused) {
            throw new NoSocketPermissionInBgException("no socket permissions in background");
        } catch (ConnectException e2) {
            ALog.m356e("awcn.SessionCenter", "[Get]connect exception", this.seqNum, TLogEventConst.PARAM_ERR_MSG, e2.getMessage(), "url", httpUrl.urlString());
            return null;
        } catch (InvalidParameterException e3) {
            ALog.m355e("awcn.SessionCenter", "[Get]param url is invalid", this.seqNum, e3, "url", httpUrl);
            return null;
        } catch (TimeoutException e4) {
            ALog.m355e("awcn.SessionCenter", "[Get]timeout exception", this.seqNum, e4, "url", httpUrl.urlString());
            return null;
        } catch (Exception e5) {
            ALog.m356e("awcn.SessionCenter", "[Get]" + e5.getMessage(), this.seqNum, "url", httpUrl.urlString());
            return null;
        }
    }

    public void asyncGet(HttpUrl httpUrl, int i, long j, SessionGetCallback sessionGetCallback, SessionParamStat sessionParamStat) {
        if (sessionGetCallback == null) {
            throw new NullPointerException("cb is null");
        }
        if (j <= 0) {
            throw new InvalidParameterException("timeout must > 0");
        }
        try {
            getInternalAsync(httpUrl, i, j, sessionGetCallback, sessionParamStat);
        } catch (NoAvailStrategyException e) {
            httpUrl.isNoStrategy = true;
            sessionGetCallback.onSessionGetFail();
            ALog.m356e("awcn.SessionCenter", "[Get] no strategy! " + e.getMessage(), this.seqNum, "url", httpUrl.urlString());
        } catch (NoSocketPermissionInBgException unused) {
            sessionGetCallback.onSessionGetFail();
            throw new NoSocketPermissionInBgException("no socket permissions in background");
        } catch (Exception e2) {
            sessionGetCallback.onSessionGetFail();
            ALog.m356e("awcn.SessionCenter", "[asyncGet] fail! ", this.seqNum, "url", httpUrl.urlString(), "error", e2);
        }
    }

    public void asyncGet(HttpUrl httpUrl, int i, long j, SessionGetCallback sessionGetCallback) {
        asyncGet(httpUrl, i, j, sessionGetCallback, (SessionParamStat) null);
    }

    public void asyncGet(HttpUrl httpUrl, int i, long j, boolean z, SessionGetCallback sessionGetCallback) throws Exception {
        SessionRequest sessionRequestByUrl;
        if (!mInit) {
            ALog.m356e("awcn.SessionCenter", "[fragmentation] getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        String str = this.seqNum;
        Object[] objArr = new Object[6];
        objArr[0] = C13009t.f54748i;
        objArr[1] = httpUrl.urlString();
        objArr[2] = "sessionType";
        objArr[3] = i == SessionType.LONG_LINK ? "LongLink" : "ShortLink";
        objArr[4] = "timeout";
        objArr[5] = Long.valueOf(j);
        ALog.m356e("awcn.SessionCenter", "[fragmentation] getInternal", str, objArr);
        if (z) {
            sessionRequestByUrl = getConcurrencyRequestByUrl(httpUrl);
        } else {
            sessionRequestByUrl = getSessionRequestByUrl(httpUrl);
        }
        sessionRequestByUrl.setForceCellular(z);
        Session session = this.sessionPool.getSession(sessionRequestByUrl, i);
        if (session != null) {
            ALog.m356e("awcn.SessionCenter", "fragmentation get internal hit cache session", this.seqNum, "session", session);
            sessionGetCallback.onSessionGetSuccess(session);
            return;
        }
        ALog.m356e("awcn.SessionCenter", "[fragmentation] create session, isMultipath=[" + z + "]", this.seqNum, new Object[0]);
        sessionRequestByUrl.startAsync(this.context, i, SessionSeq.createSequenceNo(this.seqNum), sessionGetCallback, j, z, null);
    }

    public void registerSessionInfo(SessionInfo sessionInfo) {
        this.attributeManager.registerSessionInfo(sessionInfo);
        if (sessionInfo.isKeepAlive) {
            this.accsSessionManager.checkAndStartSession();
        }
    }

    public void unregisterSessionInfo(String str) {
        SessionInfo sessionInfoUnregisterSessionInfo = this.attributeManager.unregisterSessionInfo(str);
        if (sessionInfoUnregisterSessionInfo == null || !sessionInfoUnregisterSessionInfo.isKeepAlive) {
            return;
        }
        this.accsSessionManager.checkAndStartSession();
    }

    public void registerAccsSessionListener(ISessionListener iSessionListener) {
        this.accsSessionManager.registerListener(iSessionListener);
    }

    public void unregisterAccsSessionListener(ISessionListener iSessionListener) {
        this.accsSessionManager.unregisterListener(iSessionListener);
    }

    public void registerPublicKey(String str, int i) {
        this.attributeManager.registerPublicKey(str, i);
    }

    public void forceRecreateAccsSession() {
        this.accsSessionManager.forceCloseSession("force_recreate_accs_session", true);
    }

    public final SessionRequest getSessionRequestByUrl(HttpUrl httpUrl) {
        String cNameByHost = StrategyCenter.getInstance().getCNameByHost(httpUrl.host());
        if (cNameByHost == null) {
            cNameByHost = httpUrl.host();
        }
        String strScheme = httpUrl.scheme();
        if (!httpUrl.isSchemeLocked()) {
            strScheme = StrategyCenter.getInstance().getSchemeByHost(cNameByHost, strScheme);
        }
        return getSessionRequest(StringUtils.concatString(strScheme, "://", cNameByHost));
    }

    public final SessionRequest getConcurrencyRequestByUrl(HttpUrl httpUrl) {
        SessionRequest sessionRequest;
        String strConcatString = StringUtils.concatString(httpUrl.scheme(), "://", httpUrl.host());
        if (TextUtils.isEmpty(strConcatString)) {
            return null;
        }
        synchronized (this.srConcurrencyCache) {
            try {
                sessionRequest = this.srConcurrencyCache.get(strConcatString);
                if (sessionRequest == null) {
                    sessionRequest = new SessionRequest(strConcatString, this);
                    this.srConcurrencyCache.put(strConcatString, sessionRequest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sessionRequest;
    }

    public Session getInternal(HttpUrl httpUrl, int i, int i2, long j, SessionGetCallback sessionGetCallback) throws Exception {
        return getInternal(httpUrl, i, i2, j, sessionGetCallback, null);
    }

    public Session getInternal(HttpUrl httpUrl, int i, int i2, long j, SessionGetCallback sessionGetCallback, SessionParamStat sessionParamStat) throws Exception {
        Session session;
        SessionInfo sessionInfo;
        String str = sessionParamStat == null ? "" : sessionParamStat.req;
        boolean z = sessionParamStat != null && sessionParamStat.isRetry;
        if (!mInit) {
            ALog.m356e("awcn.SessionCenter", "getInternal not inited!", this.seqNum, "reqSeq", str);
            throw new IllegalStateException("getInternal not inited");
        }
        if (httpUrl == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        String str2 = this.seqNum;
        Object[] objArr = new Object[12];
        objArr[0] = C13009t.f54748i;
        objArr[1] = httpUrl.urlString();
        objArr[2] = "sessionType";
        objArr[3] = i == SessionType.LONG_LINK ? "LongLink" : "ShortLink";
        objArr[4] = "protocolType";
        objArr[5] = Integer.valueOf(i2);
        objArr[6] = "timeout";
        objArr[7] = Long.valueOf(j);
        objArr[8] = "reqSeq";
        objArr[9] = str;
        objArr[10] = TLogEventConst.PARAM_IS_RETRY;
        objArr[11] = Boolean.valueOf(z);
        ALog.m356e("awcn.SessionCenter", "getInternal", str2, objArr);
        SessionRequest sessionRequestByUrl = getSessionRequestByUrl(httpUrl);
        Session session2 = this.sessionPool.getSession(sessionRequestByUrl, i, i2, sessionParamStat);
        if (session2 != null) {
            ALog.m356e("awcn.SessionCenter", "fragmentation get internal hit cache session", this.seqNum, "session", session2, "reqSeq", str);
            session = session2;
        } else {
            if (this.config == Config.DEFAULT_CONFIG && i != SessionType.SHORT_LINK) {
                if (sessionGetCallback == null) {
                    return null;
                }
                sessionGetCallback.onSessionGetFail();
                return null;
            }
            if (GlobalAppRuntimeInfo.isAppBackground() && i == SessionType.LONG_LINK && AwcnConfig.isAccsSessionCreateForbiddenInBg() && (sessionInfo = this.attributeManager.getSessionInfo(httpUrl.host())) != null && sessionInfo.isAccs) {
                ALog.m359w("awcn.SessionCenter", "app background, forbid to create accs session", this.seqNum, "reqSeq", str);
                throw new ConnectException("accs session connecting forbidden in background");
            }
            session = session2;
            sessionRequestByUrl.start(this.context, i, i2, SessionSeq.createSequenceNo(this.seqNum), sessionGetCallback, j, sessionParamStat);
            if (sessionGetCallback == null && j > 0 && ((i == SessionType.ALL || sessionRequestByUrl.getConnectingType() == i) && (i2 == ProtocolType.ALL || sessionRequestByUrl.getConnectingProtocolType() == i2))) {
                sessionRequestByUrl.await(j);
                Session session3 = this.sessionPool.getSession(sessionRequestByUrl, i, i2, sessionParamStat);
                if (session3 != null) {
                    return session3;
                }
                throw new ConnectException("session connecting failed or timeout");
            }
        }
        return session;
    }

    public void getInternalAsync(HttpUrl httpUrl, int i, long j, SessionGetCallback sessionGetCallback, SessionParamStat sessionParamStat) throws Exception {
        SessionInfo sessionInfo;
        String str = sessionParamStat == null ? "" : sessionParamStat.req;
        boolean z = sessionParamStat != null && sessionParamStat.isRetry;
        if (!mInit) {
            ALog.m356e("awcn.SessionCenter", "getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (httpUrl == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        if (sessionGetCallback == null) {
            throw new InvalidParameterException("sessionGetCallback is null");
        }
        String str2 = this.seqNum;
        Object[] objArr = new Object[10];
        objArr[0] = C13009t.f54748i;
        objArr[1] = httpUrl.urlString();
        objArr[2] = "sessionType";
        objArr[3] = i == SessionType.LONG_LINK ? "LongLink" : "ShortLink";
        objArr[4] = "timeout";
        objArr[5] = Long.valueOf(j);
        objArr[6] = "reqSeq";
        objArr[7] = str;
        objArr[8] = TLogEventConst.PARAM_IS_RETRY;
        objArr[9] = Boolean.valueOf(z);
        ALog.m354d("awcn.SessionCenter", "getInternal", str2, objArr);
        SessionRequest sessionRequestByUrl = getSessionRequestByUrl(httpUrl);
        Session session = (sessionParamStat == null || sessionParamStat.sessionFlag != SessionParamStat.UseConnectType.DEFAULT.ordinal()) ? null : this.sessionPool.getSession(sessionRequestByUrl, i, ProtocolType.ALL, sessionParamStat);
        if (session != null) {
            ALog.m356e("awcn.SessionCenter", "get internal hit cache session", this.seqNum, "session", session, "reqSeq", str);
            sessionGetCallback.onSessionGetSuccess(session);
            return;
        }
        if (this.config == Config.DEFAULT_CONFIG && i != SessionType.SHORT_LINK) {
            sessionGetCallback.onSessionGetFail();
            return;
        }
        if (GlobalAppRuntimeInfo.isAppBackground() && i == SessionType.LONG_LINK && AwcnConfig.isAccsSessionCreateForbiddenInBg() && (sessionInfo = this.attributeManager.getSessionInfo(httpUrl.host())) != null && sessionInfo.isAccs) {
            ALog.m359w("awcn.SessionCenter", "app background, forbid to create accs session", this.seqNum, "reqSeq", str);
            throw new ConnectException("accs session connecting forbidden in background");
        }
        sessionRequestByUrl.startAsync(this.context, i, SessionSeq.createSequenceNo(this.seqNum), sessionGetCallback, j, false, sessionParamStat);
    }

    public Session getSessionBySessionPool(HttpUrl httpUrl, int i, SessionParamStat sessionParamStat) {
        return this.sessionPool.getSession(getSessionRequestByUrl(httpUrl), i, ProtocolType.ALL, sessionParamStat);
    }

    public Session getSessionBySessionPool(String str, int i) {
        return this.sessionPool.getSession(getSessionRequestByUrl(HttpUrl.parse(StringUtils.buildKey("https", str))), i, ProtocolType.ALL, null);
    }

    public final void checkAndUpdateStrategy(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
        String str;
        try {
            StrategyResultParser.Dns[] dnsArr = httpDnsResponse.dns;
            if (dnsArr != null && dnsArr.length != 0) {
                for (StrategyResultParser.Dns dns : dnsArr) {
                    if (AwcnConfig.isAllowAccessPoint() || (AwcnConfig.isAccessPointOpened() && httpDnsResponse.statusChangeType != HttpDispatcher.AmdcConditionType.DEFAULT_AMDC.ordinal())) {
                        String str2 = httpDnsResponse.accessPoint;
                        if (str2 != null || httpDnsResponse.clientIp != null) {
                            handleAccessPointChange(dns.safeAisles, dns.host, ((str2 != null && !str2.isEmpty()) || (str = httpDnsResponse.clientIp) == null || str.isEmpty()) ? httpDnsResponse.accessPoint : httpDnsResponse.clientIp);
                        }
                    } else {
                        if (dns.effectNow) {
                            handleEffectNowByDns(dns);
                        }
                        String str3 = dns.unit;
                        if (str3 != null) {
                            handleUnitChange(dns.safeAisles, dns.host, str3);
                        }
                        if (dns.hasIPv6) {
                            handleIPv6Reconnect(dns.safeAisles, dns.host);
                        }
                    }
                    if (dns.hasHttp3) {
                        handleHttp3Reconnect(dns.safeAisles, dns.host);
                    }
                    handleInvalidStrategyReconnect(dns.safeAisles, dns.host);
                    handlePreSession(dns.safeAisles, dns.host, "amdc");
                    AwcnConfig.updateAccessPointStatus(dns.host);
                }
            }
        } catch (Exception e) {
            ALog.m355e("awcn.SessionCenter", "checkStrategy failed", this.seqNum, e, new Object[0]);
        }
    }

    public final void handleIPv6Reconnect(String str, String str2) {
        String strBuildKey = StringUtils.buildKey(str, str2);
        for (Session session : this.sessionPool.getSessions(getSessionRequest(strBuildKey))) {
            if (!anet.channel.strategy.utils.Utils.isIPV6Address(session.mIp) && !session.isComplex) {
                ALog.m356e("awcn.SessionCenter", "[handleSession] reconnect to ipv6", session.mSeq, "session host", session.mHost, TbAuthConstants.f4322IP, session.mIp);
                handleSession(str2, strBuildKey, session, SessionParamStat.UseConnectType.IPV6, null, "ipv6");
            }
        }
    }

    public final void handleHttp3Reconnect(String str, String str2) {
        if (AwcnConfig.isHttp3ReconnectEnable()) {
            String strBuildKey = StringUtils.buildKey(str, str2);
            for (Session session : this.sessionPool.getSessions(getSessionRequest(strBuildKey))) {
                if (!session.mConnType.isHTTP3() && !session.isDeprecated) {
                    ALog.m356e("awcn.SessionCenter", "[handleSession] reconnect to http3 ", session.mSeq, "session host", session.mHost, TbAuthConstants.f4322IP, session.mIp);
                    handleSession(str2, strBuildKey, session, SessionParamStat.UseConnectType.H3, null, "http3_reconnect");
                }
            }
        }
    }

    public final void handleInvalidStrategyReconnect(String str, String str2) {
        if (AwcnConfig.isAmdcStrategyUpdateEnable()) {
            String strBuildKey = StringUtils.buildKey(str, str2);
            for (Session session : this.sessionPool.getSessions(getSessionRequest(strBuildKey))) {
                if (session.isStrategyInvalid && !session.isDeprecated) {
                    ALog.m356e("awcn.SessionCenter", "[handleSession] reconnect to invalid strategy", session.mSeq, "session host", session.mHost, TbAuthConstants.f4322IP, session.mIp);
                    handleSession(str2, strBuildKey, session, SessionParamStat.UseConnectType.INVALID_STRATEGY, null, "invalid_strategy");
                }
            }
        }
    }

    public void handlePreSession(String str, String str2, String str3) {
        try {
            if (AwcnConfig.isPreSessionOptEnable() && AwcnConfig.isPreSessionWhiteList(str2) && AwcnConfig.isAllowUsePreSession(str2)) {
                AwcnConfig.updateUsePreSession(str2);
                String strBuildKey = StringUtils.buildKey(str, str2);
                Session session = this.sessionPool.getSession(getSessionRequest(strBuildKey), SessionType.LONG_LINK);
                if (session == null) {
                    getThrowsException(HttpUrl.parse(strBuildKey), SessionType.LONG_LINK, 0L);
                    ALog.m356e("awcn.SessionCenter", "[handlePreSession] pre session = ", null, "host", str2, "msg", str3);
                } else {
                    ALog.m356e("awcn.SessionCenter", "[handlePreSession] exist pre session = " + session, session.mSeq, "host", str2, "msg", str3);
                }
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.SessionCenter", "[handlePreSession] error = " + th.toString(), null, "host", str2);
        }
    }

    public final void handleUnitChange(String str, String str2, String str3) {
        String strBuildKey = StringUtils.buildKey(str, str2);
        for (Session session : this.sessionPool.getSessions(getSessionRequest(strBuildKey))) {
            if (!StringUtils.isStringEqual(session.unit, str3)) {
                ALog.m356e("awcn.SessionCenter", "[handleSession] reconnect to unit", session.mSeq, "session unit", session.unit, "unit", str3);
                handleSession(str2, strBuildKey, session, SessionParamStat.UseConnectType.UNIT, str3, "unit");
            }
        }
    }

    public final void handleAccessPointChange(String str, String str2, String str3) {
        if (AwcnConfig.isVpnOptOpened() && AwcnConfig.isHostInVpnProxySessionWhiteList(str2)) {
            String strBuildKey = StringUtils.buildKey(str, str2);
            for (Session session : this.sessionPool.getSessions(getSessionRequest(strBuildKey))) {
                if (!StringUtils.isStringEqual(session.accessPoint, str3)) {
                    ALog.m356e("awcn.SessionCenter", "[handleSession] reconnect to ap", session.mSeq, "session accessPoint", session.accessPoint, "accessPoint", str3, "session host", session.mHost, TbAuthConstants.f4322IP, session.mIp);
                    handleSession(str2, strBuildKey, session, SessionParamStat.UseConnectType.ACCESS_POINT, str3, "accessPoint");
                }
            }
        }
    }

    public boolean isExistH3Session(String str) {
        for (Session session : this.sessionPool.getSessions(getSessionRequest(StringUtils.buildKey("https", str)))) {
            if (session.mConnType.isHTTP3()) {
                ALog.m356e("awcn.SessionCenter", "[registerHTTP3ConnProtocol] isExistH3Session", session.mSeq, "host", str, TbAuthConstants.f4322IP, session.mConnStrategy.getIp(), "protocol", session.mConnStrategy.getProtocol().toString());
                return true;
            }
        }
        List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(false, str);
        if (connStrategyListByHost != null && !connStrategyListByHost.isEmpty()) {
            ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
            while (listIterator.hasNext()) {
                IConnStrategy next = listIterator.next();
                ConnType connTypeValueOf = ConnType.valueOf(next.getProtocol());
                if (connTypeValueOf != null && connTypeValueOf.isHTTP3()) {
                    ALog.m356e("awcn.SessionCenter", "[registerHTTP3ConnProtocol] isExistH3Strategy", this.seqNum, "host", str, "connType", connTypeValueOf.toString(), TbAuthConstants.f4322IP, next.getIp());
                    return true;
                }
            }
        }
        return false;
    }

    public void handleSession(String str, String str2, final Session session, SessionParamStat.UseConnectType useConnectType, String str3, final String str4) {
        final SwitchFlowStat switchFlowStat = new SwitchFlowStat(str, str4);
        if (AwcnConfig.isSmoothReconnectEnable() && session.isSupportSmoothReconnect()) {
            ALog.m356e("awcn.SessionCenter", "[handleSession] smooth reconnect start " + str4, session.mSeq, "host", str);
            if (AwcnConfig.isSmoothReconnectOptOpened()) {
                asyncGet(HttpUrl.parse(str2), SessionType.LONG_LINK, C3774b.f5560a, new SessionGetCallback() { // from class: anet.channel.SessionCenter.2
                    @Override // anet.channel.SessionGetCallback
                    public void onSessionGetSuccess(Session session2) {
                        String str5 = "[handleSession] need smooth reconnect, scene=" + str4 + " ,onSessionGetSuccess! ";
                        String str6 = session.mSeq;
                        ALog.m356e("awcn.SessionCenter", str5, str6, "newSession", session2.mSeq, "oldSession", str6);
                        switchFlowStat.smoothReconnect = 1;
                        session.isDeprecated = true;
                    }

                    @Override // anet.channel.SessionGetCallback
                    public void onSessionGetFail() {
                        String str5 = "[handleSession] not smooth reconnect, scene=" + str4 + " ,onSessionGetFail";
                        Session session2 = session;
                        ALog.m356e("awcn.SessionCenter", str5, session2.mSeq, "Session", session2);
                    }
                }, new SessionParamStat(useConnectType.ordinal()));
            } else {
                switchFlowStat.smoothReconnect = 1;
                session.isDeprecated = true;
                get(HttpUrl.parse(str2), session.getConnType().isHttpType() ? SessionType.SHORT_LINK : SessionType.LONG_LINK, 0L);
            }
        } else {
            session.close(true, str4 + "connect_change");
        }
        AppMonitor.getInstance().commitStat(switchFlowStat);
    }

    public void handleSessionNetworkStatus(List<Session> list, boolean z, NetworkStatusHelper.NetworkStatus networkStatus) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Session session : list) {
            if (AwcnConfig.isLastStatusNoneOpt() && networkStatus != null && networkStatus.isLastNone.get()) {
                StringBuilder sb = new StringBuilder();
                sb.append("[handleSessionNetworkStatus] isLastNone=");
                sb.append(networkStatus.isLastNone.get() ? 1 : 2);
                ALog.m356e("awcn.SessionCenter", sb.toString(), session.mSeq, new Object[0]);
                session.ping(true, 2000);
            } else if (session.mConnType.isHTTP3() && ((z || session.mConnStrategy.isSupportMultiPath()) && session.isSupportSmoothReconnect())) {
                ALog.m356e("awcn.SessionCenter", "[handleSessionNetworkStatus]smooth reconnect", session.mSeq, new Object[0]);
                session.isDeprecated = true;
                session.isNetworkStatusChangeDeprecated = true;
                session.ping(true, 2000);
            } else if (session.isSupportSmoothReconnect()) {
                session.isDeprecated = true;
                session.isNetworkStatusChangeDeprecated = true;
                session.autoReCreate = true;
                session.ping(true, 1000);
                ALog.m356e("awcn.SessionCenter", "[network status opt] [handleSessionNetworkStatus] smooth reconnect", session.mSeq, new Object[0]);
            } else {
                session.close(true, "network_change");
            }
        }
    }

    public final void handleEffectNowByDns(StrategyResultParser.Dns dns) {
        boolean z;
        boolean z2;
        ALog.m357i("awcn.SessionCenter", "find effectNow by dns", this.seqNum, "host", dns.host);
        StrategyResultParser.Server[] serverArr = dns.servers;
        if (serverArr == null || serverArr.length == 0) {
            return;
        }
        for (Session session : this.sessionPool.getSessions(getSessionRequest(StringUtils.buildKey(dns.safeAisles, dns.host)))) {
            if (!session.getConnType().isHttpType()) {
                int i = 0;
                while (true) {
                    StrategyResultParser.Server[] serverArr2 = dns.servers;
                    if (i < serverArr2.length) {
                        StrategyResultParser.Channel[] channelArr = serverArr2[i].channels;
                        if (channelArr != null && channelArr.length != 0) {
                            for (StrategyResultParser.Channel channel : channelArr) {
                                StrategyResultParser.ChannelAttribute[] channelAttributeArr = channel.attributes;
                                String[] strArr = channel.ips;
                                if (channelAttributeArr != null && channelAttributeArr.length != 0 && strArr != null && strArr.length != 0) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= strArr.length) {
                                            z = false;
                                            break;
                                        } else {
                                            if (session.getIp().equals(strArr[i2])) {
                                                z = true;
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= channelAttributeArr.length) {
                                            z2 = false;
                                            break;
                                        } else {
                                            if (session.getPort() == channelAttributeArr[i3].port && session.getConnType().equals(ConnType.valueOf(ConnProtocol.valueOf(channelAttributeArr[i3])))) {
                                                z2 = true;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                    if (z & z2) {
                                        if (ALog.isPrintLog(2)) {
                                            ALog.m357i("awcn.SessionCenter", "ip & ConnStrategy match", session.mSeq, TbAuthConstants.f4322IP, session.getIp(), "port", Integer.valueOf(session.getPort()), "connType", session.getConnType());
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                        i++;
                    } else {
                        session.close(true, "ip_ConnStrategy_not_match");
                        break;
                    }
                }
            }
        }
    }

    public SessionRequest getSessionRequest(String str) {
        SessionRequest sessionRequest;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.srCacheMap) {
            try {
                sessionRequest = this.srCacheMap.get(str);
                if (sessionRequest == null) {
                    sessionRequest = new SessionRequest(str, this);
                    this.srCacheMap.put(str, sessionRequest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sessionRequest;
    }

    public class InnerListener implements NetworkStatusHelper.INetworkStatusChangeListener, AppLifecycle.AppLifecycleListener, IStrategyListener, NetworkStatusHelper.IVpnProxyStatusChangeListener {
        public boolean foreGroundCheckRunning;

        public InnerListener() {
            this.foreGroundCheckRunning = false;
        }

        public void registerAll() {
            AppLifecycle.registerLifecycleListener(this);
            NetworkStatusHelper.addStatusChangeListener(this);
            StrategyCenter.getInstance().registerListener(this);
            NetworkStatusHelper.registerVpnProxyStatusListener(this);
        }

        public void unRegisterAll() {
            StrategyCenter.getInstance().unregisterListener(this);
            AppLifecycle.unregisterLifecycleListener(this);
            NetworkStatusHelper.removeStatusChangeListener(this);
            NetworkStatusHelper.unregisterVpnProxyStatusListener(this);
        }

        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            String str = "onNetworkStatusChanged. config=" + SessionCenter.this.config.getTag();
            String str2 = SessionCenter.this.seqNum;
            Object[] objArr = new Object[4];
            objArr[0] = "networkStatus";
            int i = 1;
            objArr[1] = networkStatus;
            objArr[2] = "isLastNone";
            if (networkStatus == null) {
                i = -1;
            } else if (!networkStatus.isLastNone.get()) {
                i = 2;
            }
            objArr[3] = Integer.valueOf(i);
            ALog.m356e("awcn.SessionCenter", str, str2, objArr);
            List<SessionRequest> infos = SessionCenter.this.sessionPool.getInfos();
            if (!infos.isEmpty()) {
                for (SessionRequest sessionRequest : infos) {
                    ALog.m354d("awcn.SessionCenter", "network change, try recreate session", SessionCenter.this.seqNum, new Object[0]);
                    sessionRequest.reCreateSession(null, networkStatus);
                }
            }
            SessionCenter.this.accsSessionManager.checkAndStartSession();
        }

        @Override // anet.channel.strategy.IStrategyListener
        public void onStrategyUpdated(StrategyResultParser.HttpDnsResponse httpDnsResponse) {
            SessionCenter.this.checkAndUpdateStrategy(httpDnsResponse);
            SessionCenter.this.accsSessionManager.checkAndStartSession();
        }

        @Override // anet.channel.status.NetworkStatusHelper.IVpnProxyStatusChangeListener
        public void onVpnProxyStatusChanged(boolean z, boolean z2) {
            List<SessionRequest> infos = SessionCenter.this.sessionPool.getInfos();
            if (infos.isEmpty()) {
                return;
            }
            for (SessionRequest sessionRequest : infos) {
                ALog.m356e("awcn.SessionCenter", "[ap] onVpnProxyStatusChanged check session available. request=" + sessionRequest.getHost(), SessionCenter.this.config.getTag(), new Object[0]);
                sessionRequest.checkSession(1500, SessionCenter.this.config.getTag());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void forground() {
            ALog.m356e("awcn.SessionCenter", "[forground] config=" + SessionCenter.this.config.getTag(), SessionCenter.this.seqNum, new Object[0]);
            if (SessionCenter.this.context == null || this.foreGroundCheckRunning) {
                return;
            }
            this.foreGroundCheckRunning = true;
            if (!SessionCenter.mInit) {
                ALog.m356e("awcn.SessionCenter", "forground not inited!", SessionCenter.this.seqNum, new Object[0]);
                return;
            }
            try {
                try {
                    if (AppLifecycle.lastEnterBackgroundTime != 0 && System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime > 60000) {
                        SessionCenter.this.accsSessionManager.checkSessions("accs_fg");
                    } else {
                        SessionCenter.this.accsSessionManager.checkAndStartSession();
                    }
                    if (AppLifecycle.lastEnterBackgroundTime != 0) {
                        ALog.m356e("awcn.SessionCenter", "foreground check session available.", SessionCenter.this.seqNum, new Object[0]);
                        List<SessionRequest> infos = SessionCenter.this.sessionPool.getInfos();
                        if (!infos.isEmpty()) {
                            Iterator<SessionRequest> it = infos.iterator();
                            while (it.hasNext()) {
                                it.next().checkSessionsAvailable();
                            }
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void background() {
            ALog.m356e("awcn.SessionCenter", "[background] config=" + SessionCenter.this.config.getTag(), SessionCenter.this.seqNum, new Object[0]);
            if (!SessionCenter.mInit) {
                ALog.m356e("awcn.SessionCenter", "background not inited!", SessionCenter.this.seqNum, new Object[0]);
                return;
            }
            try {
                StrategyCenter.getInstance().saveData();
                if (AwcnConfig.isAccsSessionCreateForbiddenInBg()) {
                    ALog.m356e("awcn.SessionCenter", "close session", SessionCenter.this.seqNum, new Object[0]);
                    SessionCenter.this.accsSessionManager.forceCloseSession("accs_bg", false);
                }
            } catch (Exception unused) {
            }
        }
    }
}
