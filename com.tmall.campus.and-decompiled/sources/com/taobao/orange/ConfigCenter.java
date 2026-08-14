package com.taobao.orange;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import anetwork.channel.interceptor.Interceptor;
import anetwork.channel.interceptor.InterceptorManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.android.AliConfigListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.orange.OConstant;
import com.taobao.orange.accssupport.OrangeAccsService;
import com.taobao.orange.aidl.OrangeConfigListenerStub;
import com.taobao.orange.aidl.ParcelableConfigListener;
import com.taobao.orange.cache.ConfigCache;
import com.taobao.orange.cache.IndexCache;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.inner.OInitListener;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.ConfigAckDO;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.model.CustomConfigDO;
import com.taobao.orange.model.IndexAckDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.receiver.OrangeReceiver;
import com.taobao.orange.sync.BaseAuthRequest;
import com.taobao.orange.sync.BaseCdnRequest;
import com.taobao.orange.sync.BaseRequest;
import com.taobao.orange.sync.IndexUpdateHandler;
import com.taobao.orange.sync.NetworkInterceptor;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeMonitorData;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.ReportAckUtils;
import com.taobao.orange.util.SPUtil;
import com.taobao.orange.util.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigCenter {
    public static final int DEFAULT_BIND_TIMEOUT = 3;
    public static volatile long failLastIndexUpdTime;
    public static ConfigCenter mInstance = new ConfigCenter();
    public AtomicBoolean mIsOrangeInit = new AtomicBoolean(false);
    public final Map<String, Long> mLoadingConfigMap = new ConcurrentHashMap();
    public final Set<String> mFailRequestsSet = new HashSet();
    public final Map<String, Set<ParcelableConfigListener>> mListeners = new HashMap();
    public final Set<ParcelableConfigListener> mGlobalListeners = Collections.synchronizedSet(new HashSet());
    public final ConcurrentLinkedQueue<NameSpaceDO> mConfigWaitingNetworkQueue = new ConcurrentLinkedQueue<>();
    public AtomicBoolean isAfterIdle = new AtomicBoolean(false);
    public volatile boolean mIsFirstInstall = false;
    public AtomicInteger mRequestCount = new AtomicInteger(0);
    public Map<String, Long> mDowngradeConfigMap = new ConcurrentHashMap();
    public boolean channelIndexUpdate = false;
    public AtomicBoolean isWaitingIdle = new AtomicBoolean(false);
    public Set<String> failCandidateSet = new HashSet();
    public IndexCache mIndexCache = new IndexCache();
    public ConfigCache mConfigCache = new ConfigCache();

    public void setInitListener(OInitListener oInitListener) {
    }

    public static ConfigCenter getInstance() {
        return mInstance;
    }

    public ConcurrentLinkedQueue<NameSpaceDO> getConfigWaitingNetworkQueue() {
        return this.mConfigWaitingNetworkQueue;
    }

    public ConfigCache getConfigCache() {
        return this.mConfigCache;
    }

    public boolean addGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    public boolean removeGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.remove(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    @Deprecated
    public void setGlobalListener(OConfigListener oConfigListener) {
        this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
    }

    public void init(Context context, OConfig oConfig) {
        if (context == null || TextUtils.isEmpty(oConfig.appKey) || TextUtils.isEmpty(oConfig.appVersion)) {
            OLog.m78562e("ConfigCenter", "init start", "input param error");
        } else {
            OThreadFactory.execute(new RunnableC207681(context, oConfig));
        }
    }

    /* JADX INFO: renamed from: com.taobao.orange.ConfigCenter$1 */
    public class RunnableC207681 implements Runnable {
        public final /* synthetic */ OConfig val$config;
        public final /* synthetic */ Context val$context;

        public RunnableC207681(Context context, OConfig oConfig) {
            this.val$context = context;
            this.val$config = oConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConfigCenter.this) {
                try {
                    if (!ConfigCenter.this.mIsOrangeInit.get()) {
                        GlobalOrange.deviceId = UTDevice.getUtdid(this.val$context);
                        if (OLog.isPrintLog(2)) {
                            SimplePropertyPreFilter simplePropertyPreFilter = new SimplePropertyPreFilter(OConfig.class, new String[0]);
                            simplePropertyPreFilter.getExcludes().add("appSecret");
                            OLog.m78563i("ConfigCenter", "init start", "sdkVersion", "1.6.11", "utdid", GlobalOrange.deviceId, WeexContainerFragment.KEY_CONFIG, JSON.toJSONString(this.val$config, simplePropertyPreFilter, SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue, SerializerFeature.SortField));
                        }
                        GlobalOrange.context = this.val$context.getApplicationContext();
                        OConfig oConfig = this.val$config;
                        GlobalOrange.appKey = oConfig.appKey;
                        GlobalOrange.appVersion = oConfig.appVersion;
                        GlobalOrange.userId = oConfig.userId;
                        GlobalOrange.appSecret = oConfig.appSecret;
                        GlobalOrange.authCode = oConfig.authCode;
                        GlobalOrange.reportUpdateAck = oConfig.reportAck;
                        OConfig oConfig2 = this.val$config;
                        GlobalOrange.statUsedConfig = oConfig2.statUsedConfig;
                        GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(oConfig2.indexUpdateMode);
                        GlobalOrange.env = OConstant.ENV.valueOf(this.val$config.env);
                        GlobalOrange.randomDelayAckInterval = ConfigCenter.this.updateRandomDelayAckInterval(10L);
                        GlobalOrange.probeHosts.addAll(Arrays.asList(this.val$config.probeHosts));
                        OConfig oConfig3 = this.val$config;
                        GlobalOrange.dcHost = oConfig3.dcHost;
                        String[] strArr = oConfig3.dcVips;
                        if (strArr != null) {
                            GlobalOrange.dcVips.addAll(Arrays.asList(strArr));
                        }
                        OConfig oConfig4 = this.val$config;
                        GlobalOrange.ackHost = oConfig4.ackHost;
                        String[] strArr2 = oConfig4.ackVips;
                        if (strArr2 != null) {
                            GlobalOrange.ackVips.addAll(Arrays.asList(strArr2));
                        }
                        if (this.val$config.enableDiffIndex) {
                            GlobalOrange.indexDiff = 2;
                        }
                        ConfigCenter.this.channelIndexUpdate = this.val$config.channelIndexUpdate;
                        ConfigCenter.this.mListeners.put("orange", new HashSet<ParcelableConfigListener>() { // from class: com.taobao.orange.ConfigCenter.1.1
                            {
                                add(new ParcelableConfigListener.Stub() { // from class: com.taobao.orange.ConfigCenter.1.1.1
                                    @Override // com.taobao.orange.aidl.ParcelableConfigListener
                                    public void onConfigUpdate(String str, Map map) throws RemoteException {
                                        ConfigCenter.this.updateSystemConfig(map);
                                    }
                                });
                            }
                        });
                        MultiAnalyze.initBuildInCandidates();
                        ConfigCenter.this.loadCaches();
                        ConfigCenter.this.mIsFirstInstall = !new File(FileUtil.getOrangeConfigDir(), "orange.index").exists();
                        OrangeMonitor.init();
                        try {
                            CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList = InterceptorManager.interceptors;
                            InterceptorManager.addInterceptor(new NetworkInterceptor());
                            OLog.m78563i("ConfigCenter", "init", "add orange interceptor success to networksdk");
                        } catch (ClassNotFoundException e) {
                            OLog.m78565w("ConfigCenter", "init", e, "add orange interceptor fail as not found networksdk");
                        }
                        ConfigCenter.this.mIsOrangeInit.set(true);
                        ConfigCenter.this.forceCheckUpdate();
                        OrangeAccsService.complete();
                        ConfigCenter.this.getClass();
                        if (this.val$config.time >= 0) {
                            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ConfigCenter.this.delayLoadConfigForeground();
                                    ConfigCenter.this.delayLoadConfig();
                                }
                            }, this.val$config.time);
                        }
                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
                                orangeMonitorData.performance.bootType = ConfigCenter.this.mIsFirstInstall;
                                orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
                                OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
                                performanceStat.monitorType = 2;
                                performanceStat.requestCount = ConfigCenter.this.mRequestCount.get();
                                orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
                                orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
                                orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
                                orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
                                orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
                                OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
                                OrangeMonitor.mPerformanceInfoRecordDone = true;
                            }
                        }, 90000L);
                        OLog.m78563i("ConfigCenter", "init completed", new Object[0]);
                    } else {
                        OLog.m78566w("ConfigCenter", "already init", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void loadCaches() {
        try {
            OLog.m78563i("ConfigCenter", "loadCaches", "start index");
            this.mIndexCache.load();
            Set<NameSpaceDO> highInitNameSpaces = GlobalOrange.loadConfigOptimize ? this.mIndexCache.getHighInitNameSpaces() : this.mIndexCache.getAllNameSpaces();
            long jCurrentTimeMillis = System.currentTimeMillis();
            restoreConfigs(highInitNameSpaces);
            OLog.m78562e("ConfigCenter", "loadCaches", "size", Integer.valueOf(highInitNameSpaces.size()), "time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalOrange.context.registerReceiver(new OrangeReceiver(), intentFilter);
        } catch (Throwable th) {
            OLog.m78561e("ConfigCenter", "loadCaches", th, new Object[0]);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            th.printStackTrace(new PrintStream(byteArrayOutputStream));
            OrangeMonitor.commitFail("OrangeConfig", "other_exception", "0", "102", byteArrayOutputStream.toString());
        }
    }

    public final void restoreConfigs(Set<NameSpaceDO> set) {
        Set<NameSpaceDO> setLoad;
        long jCurrentTimeMillis = System.currentTimeMillis();
        OLog.m78563i("ConfigCenter", "restoreConfigs", "start restore configs", Integer.valueOf(set.size()));
        if (this.channelIndexUpdate) {
            setLoad = this.mConfigCache.loadByUseNamespacesFilter(set);
        } else {
            setLoad = this.mConfigCache.load(set);
        }
        OLog.m78563i("ConfigCenter", "restoreConfigs", "finish restore configs", Integer.valueOf(set.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (setLoad == null || setLoad.isEmpty()) {
            return;
        }
        OLog.m78563i("ConfigCenter", "restoreConfigs", "start load notMatchNamespaces", Integer.valueOf(setLoad.size()));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        for (NameSpaceDO nameSpaceDO : setLoad) {
            OrangeMonitor.commitCount("private_orange", "config_notmatch_counts", nameSpaceDO.name, 1.0d);
            loadConfig(nameSpaceDO);
        }
        OLog.m78563i("ConfigCenter", "restoreConfigs", "finish load notMatchNamespaces", Integer.valueOf(setLoad.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
    }

    public void forceCheckUpdate() {
        if (!this.mIsOrangeInit.get()) {
            OLog.m78566w("ConfigCenter", "forceCheckUpdate fail as not finish orange init", new Object[0]);
        } else if (GlobalOrange.indexUpdMode != OConstant.UPDMODE.O_XMD) {
            OLog.m78563i("ConfigCenter", "forceCheckUpdate start", new Object[0]);
            IndexUpdateHandler.checkIndexUpdate(this.mIndexCache.getAppIndexVersion(), this.mIndexCache.getVersionIndexVersion());
        } else {
            OLog.m78566w("ConfigCenter", "forceCheckUpdate fail as not allow in O_XMD mode", new Object[0]);
        }
    }

    public String getConfig(String str, String str2, String str3) {
        String str4;
        Map<String, String> configs = getConfigs(str);
        if (configs != null && (str4 = configs.get(str2)) != null) {
            reportNullValue(str, str2, str4);
            return str4;
        }
        reportNullValue(str, str2, str3);
        return str3;
    }

    public final void reportNullValue(String str, String str2, String str3) {
        ConfigDO configDO;
        try {
            if (!TextUtils.equals("null", str3) || (configDO = this.mConfigCache.getConfigMap().get(str)) == null) {
                return;
            }
            OrangeMonitor.commitConfigMonitor("config_use_detail", str, configDO.version, configDO.getChangeVersion(), str2);
        } catch (Throwable th) {
            OLog.m78562e("ConfigCenter", "reportNullValue " + th.getMessage(), new Object[0]);
        }
    }

    public Map<String, String> getConfigs(String str) {
        try {
            return (Map) getConfigObj(str);
        } catch (Throwable th) {
            OLog.m78565w("ConfigCenter", "getConfigs error", th, "namespace", str);
            return null;
        }
    }

    public String getCustomConfig(String str, String str2) {
        try {
            String str3 = (String) getConfigObj(str);
            return str3 == null ? str2 : str3;
        } catch (Throwable th) {
            OLog.m78565w("ConfigCenter", "getCustomConfig error", th, "namespace", str);
            return str2;
        }
    }

    public final <T> T getConfigObj(String str) {
        if (TextUtils.isEmpty(str)) {
            OLog.m78562e("ConfigCenter", "getConfigObj error, namespace is empty", new Object[0]);
            return null;
        }
        if ("orange".equals(str) || "orange.index".equals(str)) {
            OLog.m78562e("ConfigCenter", "getConfigObj error, namespace is occupied by sdk", new Object[0]);
            return null;
        }
        T t = (T) this.mConfigCache.getConfigObj(str);
        if (t == null) {
            if (OLog.isPrintLog(0)) {
                OLog.m78564v("ConfigCenter", "getConfigObj", "namespace", str, "...null");
            }
            final NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(str);
            if (nameSpace != null && this.mIsOrangeInit.get()) {
                if (!checkLoading(str, false)) {
                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (OLog.isPrintLog(0)) {
                                OLog.m78560d("ConfigCenter", "getConfigObj force to load", "namespace", nameSpace.name);
                            }
                            ConfigCenter.this.loadConfigLazy(nameSpace);
                        }
                    });
                }
            } else {
                addFail(str);
            }
        }
        return t;
    }

    public void loadConfigLazy(NameSpaceDO nameSpaceDO) {
        if (nameSpaceDO == null) {
            OLog.m78562e("ConfigCenter", "loadConfigLazy fail", "nameSpaceDO is null");
            return;
        }
        if ("orange".equals(nameSpaceDO.name)) {
            loadConfig(nameSpaceDO);
            return;
        }
        if (GlobalOrange.downgrade > 0) {
            OLog.m78566w("ConfigCenter", "loadConfigLazy downgrade, back to old strategy", nameSpaceDO.name, nameSpaceDO.loadLevel, Integer.valueOf(GlobalOrange.downgrade));
            loadConfig(nameSpaceDO);
            if (OrangeMonitor.mAppMonitorValid && this.mDowngradeConfigMap.get(nameSpaceDO.name) == null) {
                this.mDowngradeConfigMap.put(nameSpaceDO.name, Long.valueOf(System.currentTimeMillis()));
                OrangeMonitor.commitCount("OrangeConfig", "getConfigDowngrade", nameSpaceDO.name, 1.0d);
                return;
            }
            return;
        }
        OLog.m78560d("ConfigCenter", "loadConfigLazy", nameSpaceDO.name, nameSpaceDO.loadLevel, nameSpaceDO.highLazy);
        if (nameSpaceDO.highLazy.intValue() != 0 && this.mIsFirstInstall) {
            if (this.isAfterIdle.get()) {
                loadConfig(nameSpaceDO);
                return;
            } else {
                getConfigWaitingNetworkQueue().offer(nameSpaceDO);
                OLog.m78560d("ConfigCenter", "offer a namespace", nameSpaceDO.name, "to network queue");
                return;
            }
        }
        loadConfig(nameSpaceDO);
    }

    public void loadConfig(NameSpaceDO nameSpaceDO) {
        loadConfig(nameSpaceDO, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x020e  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadConfig(final NameSpaceDO nameSpaceDO, boolean z) {
        final Class cls;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        ConfigDO configDO;
        int i;
        char c;
        String str11;
        int i2;
        int i3;
        char c2;
        if (nameSpaceDO == null) {
            OLog.m78562e("ConfigCenter", "loadConfig fail", "nameSpaceDO is null");
            return;
        }
        if (NameSpaceDO.TYPE_STANDARD.equals(nameSpaceDO.type)) {
            cls = ConfigDO.class;
        } else if ("CUSTOM".equals(nameSpaceDO.type)) {
            cls = CustomConfigDO.class;
        } else {
            OLog.m78562e("ConfigCenter", "loadConfig fail not support type", "namespace", nameSpaceDO.name, "type", nameSpaceDO.type);
            return;
        }
        if (checkLoading(nameSpaceDO.name, true)) {
            if (OLog.isPrintLog(3)) {
                OLog.m78566w("ConfigCenter", "loadConfig break as is loading", "namespace", nameSpaceDO.name);
                return;
            }
            return;
        }
        try {
            String cdnUrl = this.mIndexCache.getCdnUrl();
            if (TextUtils.isEmpty(cdnUrl)) {
                OLog.m78562e("ConfigCenter", "loadConfig fail", "cdnUrl is null");
                addFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            if (OLog.isPrintLog(1)) {
                OLog.m78560d("ConfigCenter", "loadConfig start", nameSpaceDO);
            }
            ConfigDO configDO2 = this.mConfigCache.getConfigMap().get(nameSpaceDO.name);
            if (!nameSpaceDO.checkValid(configDO2, z)) {
                removeFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            CandidateDO candidateDO = nameSpaceDO.curCandidateDO;
            if (candidateDO != null) {
                str4 = candidateDO.resourceId;
                str5 = candidateDO.md5;
                str6 = candidateDO.version;
            } else {
                str4 = nameSpaceDO.resourceId;
                str5 = nameSpaceDO.md5;
                str6 = nameSpaceDO.version;
            }
            String str12 = str5;
            String str13 = str6;
            if (OLog.isPrintLog(0)) {
                str7 = "namespace";
                try {
                    OLog.m78564v("ConfigCenter", "loadConfig check", WeexContainerFragment.KEY_CONFIG, nameSpaceDO.name, "version", str13);
                } catch (Throwable th) {
                    th = th;
                    str2 = "fail";
                    str3 = "loadConfig fail";
                    str = str7;
                    addFail(nameSpaceDO.name);
                    removeLoading(nameSpaceDO.name);
                    OrangeMonitor.commitFail("OrangeConfig", "config_rate", nameSpaceDO.name, "0", th.getMessage());
                    OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, str2, -1);
                    OLog.m78561e("ConfigCenter", str3, th, str, nameSpaceDO.name);
                }
            } else {
                str7 = "namespace";
            }
            BaseRequest baseRequest = new BaseCdnRequest<ConfigDO>(cdnUrl + File.separator + str4, str12) { // from class: com.taobao.orange.ConfigCenter.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.orange.sync.BaseCdnRequest
                public ConfigDO parseResContent(String str14) {
                    return (ConfigDO) JSON.parseObject(str14, cls);
                }
            };
            ConfigDO configDOSyncRequest = (ConfigDO) baseRequest.syncRequest();
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                this.mRequestCount.incrementAndGet();
            }
            try {
                if (GlobalOrange.fallbackAvoid) {
                    str10 = str13;
                    str9 = "loadConfig fail";
                    str8 = str7;
                    configDO = configDO2;
                    i = 1;
                    c = 4;
                    str11 = "fail";
                    i2 = 0;
                    OrangeMonitor.commitCount("private_orange", "fallback_avoid", nameSpaceDO.name, 1.0d);
                } else if (configDOSyncRequest != null && configDOSyncRequest.checkValid()) {
                    str10 = str13;
                    str9 = "loadConfig fail";
                    str8 = str7;
                    configDO = configDO2;
                    i = 1;
                    c = 4;
                    str11 = "fail";
                    i2 = 0;
                } else {
                    try {
                        if (OLog.isPrintLog(0)) {
                            c2 = 4;
                            i = 1;
                            OLog.m78564v("ConfigCenter", "loadConfig cdnReq fail downgrade to authReq", "code", baseRequest.getCode(), "msg", baseRequest.getMessage());
                        } else {
                            c2 = 4;
                            i = 1;
                        }
                        str9 = "loadConfig fail";
                        configDO = configDO2;
                        c = c2;
                        str10 = str13;
                        str8 = str7;
                        str11 = "fail";
                        i2 = 0;
                        final Class cls2 = cls;
                        BaseAuthRequest<ConfigDO> baseAuthRequest = new BaseAuthRequest<ConfigDO>(nameSpaceDO.md5, false, "/downloadResource") { // from class: com.taobao.orange.ConfigCenter.4
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                HashMap map = new HashMap();
                                map.put("resourceId", nameSpaceDO.resourceId);
                                return map;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public ConfigDO parseResContent(String str14) {
                                return (ConfigDO) JSON.parseObject(str14, cls2);
                            }
                        };
                        configDOSyncRequest = baseAuthRequest.syncRequest();
                        baseRequest = baseAuthRequest;
                    } catch (Throwable th2) {
                        th = th2;
                        str9 = "loadConfig fail";
                        str8 = str7;
                        str7 = "fail";
                        str2 = str7;
                        str3 = str9;
                        str = str8;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail("OrangeConfig", "config_rate", nameSpaceDO.name, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, str2, -1);
                        OLog.m78561e("ConfigCenter", str3, th, str, nameSpaceDO.name);
                    }
                }
                if (configDOSyncRequest != null && configDOSyncRequest.checkValid()) {
                    String str14 = str10;
                    if (configDOSyncRequest.version.equals(str14) && configDOSyncRequest.name.equals(nameSpaceDO.name)) {
                        configDOSyncRequest.candidate = nameSpaceDO.curCandidateDO;
                        if (((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", Integer.valueOf(i))).intValue() > 0) {
                            configDOSyncRequest.setChangeVersion(nameSpaceDO.getChangeVersion());
                            if (configDO != null) {
                                i3 = 2;
                                if (configDO.getConfigStatus() == 2) {
                                    configDOSyncRequest.setConfigStatus(i2);
                                }
                            } else {
                                i3 = 2;
                            }
                        }
                        removeFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitSuccess("OrangeConfig", "config_rate", nameSpaceDO.name);
                        OrangeMonitor.commitConfigMonitor("config_update", nameSpaceDO.name, str14, configDOSyncRequest.getChangeVersion());
                        OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, "success", baseRequest.getHttpCode());
                        if (this.channelIndexUpdate) {
                            this.mConfigCache.cacheAndUpdateUsedNamespaceFilterToLocal(configDOSyncRequest);
                        } else {
                            this.mConfigCache.cache(configDOSyncRequest);
                        }
                        if (OLog.isPrintLog(i3)) {
                            OLog.m78563i("ConfigCenter", "loadConfig success", configDOSyncRequest);
                        }
                        try {
                            ReportAckUtils.reportConfigAck(new ConfigAckDO(configDOSyncRequest.name, configDOSyncRequest.f71299id, OrangeUtils.getCurFormatTime(), configDOSyncRequest.version));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                if (((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", Integer.valueOf(i))).intValue() > 0 && configDO != null && configDO.getConfigStatus() == 2) {
                    if (this.channelIndexUpdate) {
                        this.mConfigCache.cacheAndUpdateUsedNamespaceFilterToLocal(configDO);
                    } else {
                        this.mConfigCache.cache(configDO);
                    }
                }
                addFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                if ("-200".equals(baseRequest.getCode())) {
                    str2 = str11;
                } else {
                    if (configDOSyncRequest != null && !configDOSyncRequest.checkValid()) {
                        baseRequest.setCode(-5);
                        baseRequest.setMessage("config is invaild");
                    }
                    OrangeMonitor.commitFail("OrangeConfig", "config_rate", nameSpaceDO.name, baseRequest.getCode(), baseRequest.getMessage());
                    str2 = str11;
                    try {
                        OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, str2, baseRequest.getHttpCode());
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = str9;
                        str = str8;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail("OrangeConfig", "config_rate", nameSpaceDO.name, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, str2, -1);
                        OLog.m78561e("ConfigCenter", str3, th, str, nameSpaceDO.name);
                    }
                }
                Object[] objArr = new Object[6];
                str = str8;
                try {
                    objArr[i2] = str;
                    objArr[i] = nameSpaceDO.name;
                    objArr[2] = "code";
                    objArr[3] = baseRequest.getCode();
                    objArr[c] = "msg";
                    objArr[5] = baseRequest.getMessage();
                    str3 = str9;
                    try {
                        OLog.m78562e("ConfigCenter", str3, objArr);
                    } catch (Throwable th4) {
                        th = th4;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail("OrangeConfig", "config_rate", nameSpaceDO.name, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor("config_load", nameSpaceDO.name, str2, -1);
                        OLog.m78561e("ConfigCenter", str3, th, str, nameSpaceDO.name);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str3 = str9;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            str = "namespace";
            str2 = "fail";
            str3 = "loadConfig fail";
        }
    }

    public void registerListener(final String str, ParcelableConfigListener parcelableConfigListener, boolean z) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> setNewSetFromMap = this.mListeners.get(str);
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new LinkedHashMap<ParcelableConfigListener, Boolean>() { // from class: com.taobao.orange.ConfigCenter.5
                        @Override // java.util.LinkedHashMap
                        public boolean removeEldestEntry(Map.Entry<ParcelableConfigListener, Boolean> entry) {
                            return ((long) size()) > 10;
                        }
                    });
                    this.mListeners.put(str, setNewSetFromMap);
                }
                if (setNewSetFromMap.contains(parcelableConfigListener)) {
                    return;
                }
                if (z) {
                    setNewSetFromMap.add(parcelableConfigListener);
                    if (OLog.isPrintLog(1)) {
                        OLog.m78560d("ConfigCenter", "registerListener append", "namespace", str, "size", Integer.valueOf(setNewSetFromMap.size()));
                    }
                } else {
                    if (OLog.isPrintLog(1)) {
                        OLog.m78560d("ConfigCenter", "registerListener cover", "namespace", str);
                    }
                    setNewSetFromMap.clear();
                    setNewSetFromMap.add(parcelableConfigListener);
                }
                ConfigDO configDO = this.mConfigCache.getConfigMap().get(str);
                if (configDO != null) {
                    String curVersion = configDO.getCurVersion();
                    if (OLog.isPrintLog(0)) {
                        OLog.m78564v("ConfigCenter", "registerListener onConfigUpdate", "namespace", str, "version", curVersion);
                    }
                    try {
                        HashMap map = new HashMap();
                        map.put(AliConfigListener.FROM_CACHE, "true");
                        map.put(AliConfigListener.CONFIG_VERSION, curVersion);
                        parcelableConfigListener.onConfigUpdate(str, map);
                        return;
                    } catch (Throwable th) {
                        OLog.m78565w("ConfigCenter", "registerListener", th, new Object[0]);
                        return;
                    }
                }
                IndexCache indexCache = this.mIndexCache;
                if (indexCache != null && indexCache.getNameSpace(str) != null && this.mIsOrangeInit.get()) {
                    if (checkLoading(str, false)) {
                        return;
                    }
                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.6
                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigCenter configCenter = ConfigCenter.this;
                            configCenter.loadConfigLazy(configCenter.mIndexCache.getNameSpace(str));
                        }
                    });
                    return;
                }
                addFail(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unregisterListener(String str, ParcelableConfigListener parcelableConfigListener) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0 && set.remove(parcelableConfigListener) && OLog.isPrintLog(1)) {
                    OLog.m78560d("ConfigCenter", "unregisterListener", "namespace", str, "size", Integer.valueOf(set.size()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterListeners(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(str);
        }
    }

    public void notifyListeners(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(AliConfigListener.FROM_CACHE, String.valueOf(z));
        map.put(AliConfigListener.CONFIG_VERSION, str2);
        if (!z && !this.mGlobalListeners.isEmpty()) {
            Iterator<ParcelableConfigListener> it = this.mGlobalListeners.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onConfigUpdate(str, map);
                } catch (Throwable th) {
                    OLog.m78565w("ConfigCenter", "notifyGlobalListeners", th, new Object[0]);
                }
            }
        }
        HashSet hashSet = new HashSet();
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0) {
                    hashSet.addAll(set);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hashSet.size() > 0) {
            if (OLog.isPrintLog(1)) {
                OLog.m78560d("ConfigCenter", "notifyListeners ", "namespace", str, "args", map, "listenerSet.size", Integer.valueOf(hashSet.size()));
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                try {
                    ((ParcelableConfigListener) it2.next()).onConfigUpdate(str, map);
                } catch (Throwable th3) {
                    OLog.m78565w("ConfigCenter", "notifyListeners", th3, new Object[0]);
                }
            }
        }
    }

    public synchronized void updateIndex(IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        Set<NameSpaceDO> updateNameSpaces;
        if (!loadIndex(indexUpdateInfo)) {
            if (OLog.isPrintLog(0)) {
                OLog.m78564v("ConfigCenter", "updateIndex", "no need update or update fail index file");
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet((int) (((double) (this.mConfigCache.getConfigMap().size() + this.mFailRequestsSet.size())) * 1.4d));
        hashSet.addAll(this.mConfigCache.getConfigMap().keySet());
        synchronized (this.mFailRequestsSet) {
            hashSet.addAll(this.mFailRequestsSet);
        }
        if (this.channelIndexUpdate) {
            updateNameSpaces = this.mIndexCache.getUpdateNameSpacesByUsedList(hashSet);
        } else {
            updateNameSpaces = this.mIndexCache.getUpdateNameSpaces(hashSet);
        }
        OLog.m78563i("ConfigCenter", "updateIndex", "start load updateNameSpaces", Integer.valueOf(updateNameSpaces.size()));
        Iterator<NameSpaceDO> it = updateNameSpaces.iterator();
        while (it.hasNext()) {
            loadConfigLazy(it.next());
        }
        OLog.m78563i("ConfigCenter", "updateIndex", "finish load updateNameSpaces", Integer.valueOf(updateNameSpaces.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final boolean loadIndex(final IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        ?? r3;
        BaseRequest baseRequest;
        IndexDO indexDOSyncRequest;
        ?? r32;
        String str;
        String str2;
        int i;
        double d;
        ?? r5;
        if (indexUpdateInfo == null || !indexUpdateInfo.checkValid()) {
            OLog.m78562e("ConfigCenter", "updateIndex param is null", new Object[0]);
            return false;
        }
        if (!TextUtils.isEmpty(this.mIndexCache.getIndex().md5) && this.mIndexCache.getIndex().md5.equals(indexUpdateInfo.md5)) {
            OLog.m78566w("ConfigCenter", "loadIndex fail", "cdnMd5 is match");
            return false;
        }
        if (GlobalOrange.indexContinueFailsNum.get() >= 10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (failLastIndexUpdTime == 0) {
                failLastIndexUpdTime = jCurrentTimeMillis;
                if (OLog.isPrintLog(3)) {
                    OLog.m78566w("ConfigCenter", "updateIndex continuous fail numbers exceed 10", new Object[0]);
                }
                return false;
            }
            if (jCurrentTimeMillis - failLastIndexUpdTime <= 180000) {
                return false;
            }
            GlobalOrange.indexContinueFailsNum.set(0);
            failLastIndexUpdTime = 0L;
            if (OLog.isPrintLog(3)) {
                OLog.m78566w("ConfigCenter", "updateIndex continuous fail already wait 100s", new Object[0]);
            }
        }
        GlobalOrange.indexContinueFailsNum.incrementAndGet();
        if (OLog.isPrintLog(2)) {
            OLog.m78563i("ConfigCenter", "loadIndex start", "cdn", indexUpdateInfo.cdn, "resource", indexUpdateInfo.resourceId, "md5", indexUpdateInfo.md5);
        }
        try {
            baseRequest = new BaseCdnRequest<IndexDO>(GlobalOrange.schema + "://" + indexUpdateInfo.cdn + File.separator + indexUpdateInfo.resourceId, indexUpdateInfo.md5) { // from class: com.taobao.orange.ConfigCenter.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.orange.sync.BaseCdnRequest
                public IndexDO parseResContent(String str3) {
                    return (IndexDO) JSON.parseObject(str3, IndexDO.class);
                }
            };
            indexDOSyncRequest = (IndexDO) baseRequest.syncRequest();
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                this.mRequestCount.incrementAndGet();
            }
            r32 = 4;
        } catch (Throwable th) {
            th = th;
            r3 = "loadIndex fail";
        }
        try {
            if (!GlobalOrange.fallbackAvoid) {
                if (indexDOSyncRequest == null || !indexDOSyncRequest.checkValid()) {
                    try {
                        if (OLog.isPrintLog(0)) {
                            OLog.m78564v("ConfigCenter", "loadIndex cdnReq fail downgrade to authReq", "code", baseRequest.getCode(), "msg", baseRequest.getMessage());
                        }
                        String str3 = "/downloadResource";
                        boolean z = false;
                        String str4 = indexUpdateInfo.md5;
                        str2 = "private_orange";
                        i = 1;
                        str = "loadIndex fail";
                        d = 1.0d;
                        BaseAuthRequest<IndexDO> baseAuthRequest = new BaseAuthRequest<IndexDO>(str4, z, str3) { // from class: com.taobao.orange.ConfigCenter.8
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                HashMap map = new HashMap();
                                map.put("resourceId", indexUpdateInfo.resourceId);
                                return map;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public IndexDO parseResContent(String str5) {
                                return (IndexDO) JSON.parseObject(str5, IndexDO.class);
                            }
                        };
                        baseRequest = baseAuthRequest;
                        indexDOSyncRequest = baseAuthRequest.syncRequest();
                        r32 = str4;
                    } catch (Throwable th2) {
                        th = th2;
                        str = "loadIndex fail";
                        r3 = str;
                        OrangeMonitor.commitFail("OrangeConfig", "index_rate", indexUpdateInfo.resourceId, "0", th.getMessage());
                        OLog.m78561e("ConfigCenter", r3, th, new Object[0]);
                        return false;
                    }
                } else {
                    str = "loadIndex fail";
                    str2 = "private_orange";
                    i = 1;
                    d = 1.0d;
                }
            } else {
                str = "loadIndex fail";
                str2 = "private_orange";
                i = 1;
                d = 1.0d;
                String str5 = indexUpdateInfo.resourceId;
                OrangeMonitor.commitCount(str2, "fallback_avoid", str5, 1.0d);
                r32 = str5;
            }
            try {
                if (indexDOSyncRequest != null && indexDOSyncRequest.checkValid()) {
                    GlobalOrange.indexContinueFailsNum.set(0);
                    if (indexDOSyncRequest.f71300id.equals(this.mIndexCache.getIndex().f71300id) || indexDOSyncRequest.version.equals(this.mIndexCache.getIndex().version)) {
                        Object[] objArr = new Object[i];
                        objArr[0] = "id or version is match";
                        OLog.m78566w("ConfigCenter", str, objArr);
                        return false;
                    }
                    indexDOSyncRequest.md5 = indexUpdateInfo.md5;
                    List<String> listCache = this.mIndexCache.cache(indexDOSyncRequest);
                    OrangeMonitor.commitSuccess("OrangeConfig", "index_rate", indexUpdateInfo.resourceId);
                    OrangeMonitor.commitIndexUpdateMonitor(indexDOSyncRequest.appIndexVersion, indexDOSyncRequest.baseVersion, GlobalOrange.indexResponseHeader);
                    if (OLog.isPrintLog(i)) {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = "indexDO";
                        int i2 = i;
                        objArr2[i2 == true ? 1 : 0] = OrangeUtils.formatIndexDO(indexDOSyncRequest);
                        OLog.m78560d("ConfigCenter", "loadIndex success", objArr2);
                        r5 = i2;
                    } else {
                        r5 = i;
                    }
                    try {
                        ReportAckUtils.reportIndexAck(new IndexAckDO(indexDOSyncRequest.f71300id, OrangeUtils.getCurFormatTime(), indexUpdateInfo.md5));
                    } catch (Exception e) {
                        OLog.m78565w("ConfigCenter", "loadIndex", e, new Object[0]);
                    }
                    if (listCache.size() > 0) {
                        if (OLog.isPrintLog(2)) {
                            Object[] objArr3 = new Object[2];
                            objArr3[0] = "removeNamespaces";
                            objArr3[r5] = listCache;
                            OLog.m78563i("ConfigCenter", "loadIndex remove diff namespace", objArr3);
                        }
                        for (String str6 : listCache) {
                            OrangeMonitor.commitCount(str2, "config_remove_counts", str6, d);
                            this.mConfigCache.remove(str6);
                        }
                    }
                    return r5;
                }
                int i3 = i;
                String str7 = str;
                if (!"-200".equals(baseRequest.getCode())) {
                    if (indexDOSyncRequest != null && !indexDOSyncRequest.checkValid()) {
                        baseRequest.setCode(-5);
                        baseRequest.setMessage("index is invaild");
                    }
                    OrangeMonitor.commitFail("OrangeConfig", "index_rate", indexUpdateInfo.resourceId, baseRequest.getCode(), baseRequest.getMessage());
                }
                Object[] objArr4 = new Object[4];
                objArr4[0] = "code";
                objArr4[i3] = baseRequest.getCode();
                objArr4[2] = "msg";
                objArr4[3] = baseRequest.getMessage();
                OLog.m78562e("ConfigCenter", str7, objArr4);
                return false;
            } catch (Throwable th3) {
                th = th3;
                r3 = r32;
                OrangeMonitor.commitFail("OrangeConfig", "index_rate", indexUpdateInfo.resourceId, "0", th.getMessage());
                OLog.m78561e("ConfigCenter", r3, th, new Object[0]);
                return false;
            }
        } catch (Throwable th4) {
            th = th4;
            r3 = str;
            OrangeMonitor.commitFail("OrangeConfig", "index_rate", indexUpdateInfo.resourceId, "0", th.getMessage());
            OLog.m78561e("ConfigCenter", r3, th, new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0317 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0349 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0369 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0384 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039f A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df A[Catch: all -> 0x0059, PHI: r24
  0x00df: PHI (r24v6 java.lang.Object) = (r24v4 java.lang.Object), (r24v7 java.lang.Object) binds: [B:38:0x00dd, B:36:0x00da] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019b A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ed A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0230 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0256 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0284 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a0 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02bc A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e5 A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x002c, B:5:0x003f, B:9:0x005f, B:11:0x0065, B:13:0x0074, B:18:0x0083, B:20:0x0092, B:25:0x00a2, B:27:0x00b1, B:32:0x00c1, B:34:0x00d0, B:39:0x00df, B:41:0x00ed, B:42:0x0123, B:44:0x012f, B:45:0x0147, B:47:0x0153, B:48:0x016b, B:50:0x0177, B:51:0x018f, B:53:0x019b, B:56:0x01a3, B:57:0x01b7, B:59:0x01c3, B:63:0x01cd, B:64:0x01e1, B:66:0x01ed, B:68:0x0207, B:69:0x0222, B:71:0x0230, B:72:0x024a, B:74:0x0256, B:76:0x0260, B:78:0x0265, B:79:0x0276, B:81:0x0284, B:83:0x028a, B:85:0x0290, B:86:0x029a, B:88:0x02a0, B:90:0x02b0, B:91:0x02b3, B:92:0x02b6, B:94:0x02bc, B:95:0x02d7, B:98:0x02e5, B:100:0x02eb, B:102:0x02f1, B:103:0x0309, B:105:0x0317, B:107:0x031d, B:109:0x0323, B:110:0x033b, B:112:0x0349, B:116:0x0354, B:117:0x035b, B:119:0x0369, B:120:0x0376, B:122:0x0384, B:123:0x0391, B:125:0x039f), top: B:129:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateSystemConfig(Map map) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        boolean z3;
        boolean z4;
        String str4;
        Object obj;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Object obj2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        List array;
        List array2;
        JSONArray array3;
        ArrayList arrayList;
        int i;
        int i2;
        ConfigDO configDO;
        try {
            Map map2 = (Map) this.mConfigCache.getConfigObj("orange");
            int i3 = 3;
            if (OLog.isPrintLog(2)) {
                OLog.m78563i("ConfigCenter", "updateSystemConfig", "args", map, "orangeConfigs", map2);
            }
            if (map2 == null || map2.isEmpty()) {
                return;
            }
            String str20 = (String) map2.get("processIsolated");
            if (TextUtils.isEmpty(str20)) {
                str = "bindTimeout";
            } else {
                str = "bindTimeout";
                boolean z5 = Boolean.parseBoolean(str20) != GlobalOrange.processIsolated;
                str2 = (String) map2.get("processQuery");
                if (TextUtils.isEmpty(str2)) {
                    z = z5;
                    if (Boolean.parseBoolean(str2) != GlobalOrange.processQuery) {
                        z2 = true;
                    }
                    str3 = (String) map2.get("processQueryForbidTime");
                    if (TextUtils.isEmpty(str3)) {
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if (!GlobalOrange.processQueryForbidTime.equals(str3)) {
                            z4 = true;
                        }
                        str4 = (String) map2.get("processQueryStrategy");
                        if (TextUtils.isEmpty(str4)) {
                            obj = "ackVips";
                            if (!GlobalOrange.processQueryStrategy.equals(str4)) {
                            }
                            configDO = this.mConfigCache.getConfigMap().get("orange");
                            if (configDO != null) {
                                ConfigDO configDO2 = new ConfigDO();
                                configDO2.appKey = configDO.appKey;
                                configDO2.appVersion = configDO.appVersion;
                                configDO2.f71299id = configDO.f71299id;
                                configDO2.name = configDO.name;
                                configDO2.resourceId = configDO.resourceId;
                                configDO2.type = configDO.type;
                                configDO2.loadLevel = configDO.loadLevel;
                                configDO2.version = configDO.version;
                                HashMap map3 = new HashMap();
                                configDO2.content = map3;
                                map3.putAll(configDO.content);
                                FileUtil.persistObjectLocked(configDO2, ".processIsolated");
                            }
                            str5 = (String) map2.get("indexDiff");
                            if (!TextUtils.isEmpty(str5)) {
                                GlobalOrange.indexDiff = Integer.parseInt(str5);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "indexDiff", Integer.valueOf(GlobalOrange.indexDiff));
                            }
                            str6 = (String) map2.get("fallbackAvoid");
                            if (!TextUtils.isEmpty(str6)) {
                                GlobalOrange.fallbackAvoid = Boolean.parseBoolean(str6);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "fallbackAvoid", Boolean.valueOf(GlobalOrange.fallbackAvoid));
                            }
                            str7 = (String) map2.get("indexEnvCheck");
                            if (!TextUtils.isEmpty(str7)) {
                                GlobalOrange.indexEnvCheck = Boolean.parseBoolean(str7);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "indexEnvCheck", Boolean.valueOf(GlobalOrange.indexEnvCheck));
                            }
                            str8 = (String) map2.get("reqRetryNum");
                            if (!TextUtils.isEmpty(str8)) {
                                int i4 = Integer.parseInt(str8);
                                if (i4 > 5) {
                                    i4 = 5;
                                }
                                GlobalOrange.reqRetryNum = i4;
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "reqRetryNum", Integer.valueOf(GlobalOrange.reqRetryNum));
                            }
                            str9 = (String) map2.get("reportUpdateAck");
                            if (!TextUtils.isEmpty(str9)) {
                                GlobalOrange.reportUpdateAck = Integer.parseInt(str9) == 1;
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "reportUpdateAck", Boolean.valueOf(GlobalOrange.reportUpdateAck));
                            }
                            str10 = (String) map2.get("delayAckInterval");
                            if (!TextUtils.isEmpty(str10)) {
                                long j = Long.parseLong(str10);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "delayAckInterval", Long.valueOf(j));
                                if (j > 0) {
                                    GlobalOrange.randomDelayAckInterval = updateRandomDelayAckInterval(j);
                                    OLog.m78563i("ConfigCenter", "updateSystemConfig", "randomDelayAckInterval", Long.valueOf(GlobalOrange.randomDelayAckInterval));
                                }
                            }
                            str11 = (String) map2.get("indexUpdateMode");
                            if (!TextUtils.isEmpty(str11)) {
                                GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(Integer.parseInt(str11));
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "indexUpdMode", GlobalOrange.indexUpdMode);
                            }
                            str12 = (String) map2.get("downgrade");
                            if (!TextUtils.isEmpty(str12)) {
                                if (Boolean.valueOf(str12).booleanValue()) {
                                    i2 = 2;
                                    GlobalOrange.downgrade = 2;
                                } else {
                                    i2 = 2;
                                }
                                Object[] objArr = new Object[i2];
                                objArr[0] = "downgrade";
                                objArr[1] = Integer.valueOf(GlobalOrange.downgrade);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", objArr);
                            }
                            str13 = (String) map2.get("hosts");
                            if (!TextUtils.isEmpty(str13) && (array3 = JSON.parseArray(str13)) != null && array3.size() >= 0) {
                                arrayList = new ArrayList(array3.size());
                                for (i = 0; i < array3.size(); i++) {
                                    String string = array3.getJSONObject(i).getString("host");
                                    if (!TextUtils.isEmpty(string)) {
                                        arrayList.add(string);
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    GlobalOrange.probeHosts.clear();
                                    GlobalOrange.probeHosts.addAll(arrayList);
                                    OLog.m78563i("ConfigCenter", "updateSystemConfig", "probeHosts", GlobalOrange.probeHosts);
                                }
                            }
                            str14 = (String) map2.get("dcVips");
                            if (!TextUtils.isEmpty(str14) && (array2 = JSON.parseArray(str14, String.class)) != null && array2.size() > 0) {
                                GlobalOrange.dcVips.clear();
                                GlobalOrange.dcVips.addAll(array2);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", "dcVips", GlobalOrange.dcVips);
                            }
                            obj2 = obj;
                            str15 = (String) map2.get(obj2);
                            if (!TextUtils.isEmpty(str15) && (array = JSON.parseArray(str15, String.class)) != null && array.size() > 0) {
                                GlobalOrange.ackVips.clear();
                                GlobalOrange.ackVips.addAll(array);
                                OLog.m78563i("ConfigCenter", "updateSystemConfig", obj2, GlobalOrange.ackVips);
                            }
                            String str21 = str;
                            str16 = (String) map2.get(str21);
                            if (!TextUtils.isEmpty(str16)) {
                                int i5 = StringUtil.parseInt(str16);
                                Context context = GlobalOrange.context;
                                if (i5 != 0) {
                                    i3 = i5;
                                }
                                SPUtil.saveToSharePreference(context, str21, Integer.valueOf(i3));
                            }
                            str17 = (String) map2.get("recoveryServiceState");
                            if (!TextUtils.isEmpty(str17)) {
                                SPUtil.saveToSharePreference(GlobalOrange.context, "recoveryServiceState", Integer.valueOf(StringUtil.parseInt(str17)));
                            }
                            str18 = (String) map2.get("enableChangeVersion");
                            if (!TextUtils.isEmpty(str18)) {
                                SPUtil.saveToSharePreference(GlobalOrange.context, "enableChangeVersion", Integer.valueOf(StringUtil.parseInt(str18)));
                            }
                            str19 = (String) map2.get("rebindProcess");
                            if (TextUtils.isEmpty(str19)) {
                                return;
                            }
                            SPUtil.saveToSharePreference(GlobalOrange.context, "rebindProcess", Integer.valueOf(StringUtil.parseInt(str19)));
                            return;
                        }
                        obj = "ackVips";
                        if (z4) {
                            configDO = this.mConfigCache.getConfigMap().get("orange");
                            if (configDO != null) {
                            }
                        }
                        str5 = (String) map2.get("indexDiff");
                        if (!TextUtils.isEmpty(str5)) {
                        }
                        str6 = (String) map2.get("fallbackAvoid");
                        if (!TextUtils.isEmpty(str6)) {
                        }
                        str7 = (String) map2.get("indexEnvCheck");
                        if (!TextUtils.isEmpty(str7)) {
                        }
                        str8 = (String) map2.get("reqRetryNum");
                        if (!TextUtils.isEmpty(str8)) {
                        }
                        str9 = (String) map2.get("reportUpdateAck");
                        if (!TextUtils.isEmpty(str9)) {
                        }
                        str10 = (String) map2.get("delayAckInterval");
                        if (!TextUtils.isEmpty(str10)) {
                        }
                        str11 = (String) map2.get("indexUpdateMode");
                        if (!TextUtils.isEmpty(str11)) {
                        }
                        str12 = (String) map2.get("downgrade");
                        if (!TextUtils.isEmpty(str12)) {
                        }
                        str13 = (String) map2.get("hosts");
                        if (!TextUtils.isEmpty(str13)) {
                            arrayList = new ArrayList(array3.size());
                            while (i < array3.size()) {
                            }
                            if (arrayList.size() > 0) {
                            }
                        }
                        str14 = (String) map2.get("dcVips");
                        if (!TextUtils.isEmpty(str14)) {
                            GlobalOrange.dcVips.clear();
                            GlobalOrange.dcVips.addAll(array2);
                            OLog.m78563i("ConfigCenter", "updateSystemConfig", "dcVips", GlobalOrange.dcVips);
                        }
                        obj2 = obj;
                        str15 = (String) map2.get(obj2);
                        if (!TextUtils.isEmpty(str15)) {
                            GlobalOrange.ackVips.clear();
                            GlobalOrange.ackVips.addAll(array);
                            OLog.m78563i("ConfigCenter", "updateSystemConfig", obj2, GlobalOrange.ackVips);
                        }
                        String str212 = str;
                        str16 = (String) map2.get(str212);
                        if (!TextUtils.isEmpty(str16)) {
                        }
                        str17 = (String) map2.get("recoveryServiceState");
                        if (!TextUtils.isEmpty(str17)) {
                        }
                        str18 = (String) map2.get("enableChangeVersion");
                        if (!TextUtils.isEmpty(str18)) {
                        }
                        str19 = (String) map2.get("rebindProcess");
                        if (TextUtils.isEmpty(str19)) {
                        }
                    }
                    z4 = z3;
                    str4 = (String) map2.get("processQueryStrategy");
                    if (TextUtils.isEmpty(str4)) {
                    }
                    if (z4) {
                    }
                    str5 = (String) map2.get("indexDiff");
                    if (!TextUtils.isEmpty(str5)) {
                    }
                    str6 = (String) map2.get("fallbackAvoid");
                    if (!TextUtils.isEmpty(str6)) {
                    }
                    str7 = (String) map2.get("indexEnvCheck");
                    if (!TextUtils.isEmpty(str7)) {
                    }
                    str8 = (String) map2.get("reqRetryNum");
                    if (!TextUtils.isEmpty(str8)) {
                    }
                    str9 = (String) map2.get("reportUpdateAck");
                    if (!TextUtils.isEmpty(str9)) {
                    }
                    str10 = (String) map2.get("delayAckInterval");
                    if (!TextUtils.isEmpty(str10)) {
                    }
                    str11 = (String) map2.get("indexUpdateMode");
                    if (!TextUtils.isEmpty(str11)) {
                    }
                    str12 = (String) map2.get("downgrade");
                    if (!TextUtils.isEmpty(str12)) {
                    }
                    str13 = (String) map2.get("hosts");
                    if (!TextUtils.isEmpty(str13)) {
                    }
                    str14 = (String) map2.get("dcVips");
                    if (!TextUtils.isEmpty(str14)) {
                    }
                    obj2 = obj;
                    str15 = (String) map2.get(obj2);
                    if (!TextUtils.isEmpty(str15)) {
                    }
                    String str2122 = str;
                    str16 = (String) map2.get(str2122);
                    if (!TextUtils.isEmpty(str16)) {
                    }
                    str17 = (String) map2.get("recoveryServiceState");
                    if (!TextUtils.isEmpty(str17)) {
                    }
                    str18 = (String) map2.get("enableChangeVersion");
                    if (!TextUtils.isEmpty(str18)) {
                    }
                    str19 = (String) map2.get("rebindProcess");
                    if (TextUtils.isEmpty(str19)) {
                    }
                } else {
                    z = z5;
                }
                z2 = z;
                str3 = (String) map2.get("processQueryForbidTime");
                if (TextUtils.isEmpty(str3)) {
                }
                z4 = z3;
                str4 = (String) map2.get("processQueryStrategy");
                if (TextUtils.isEmpty(str4)) {
                }
                if (z4) {
                }
                str5 = (String) map2.get("indexDiff");
                if (!TextUtils.isEmpty(str5)) {
                }
                str6 = (String) map2.get("fallbackAvoid");
                if (!TextUtils.isEmpty(str6)) {
                }
                str7 = (String) map2.get("indexEnvCheck");
                if (!TextUtils.isEmpty(str7)) {
                }
                str8 = (String) map2.get("reqRetryNum");
                if (!TextUtils.isEmpty(str8)) {
                }
                str9 = (String) map2.get("reportUpdateAck");
                if (!TextUtils.isEmpty(str9)) {
                }
                str10 = (String) map2.get("delayAckInterval");
                if (!TextUtils.isEmpty(str10)) {
                }
                str11 = (String) map2.get("indexUpdateMode");
                if (!TextUtils.isEmpty(str11)) {
                }
                str12 = (String) map2.get("downgrade");
                if (!TextUtils.isEmpty(str12)) {
                }
                str13 = (String) map2.get("hosts");
                if (!TextUtils.isEmpty(str13)) {
                }
                str14 = (String) map2.get("dcVips");
                if (!TextUtils.isEmpty(str14)) {
                }
                obj2 = obj;
                str15 = (String) map2.get(obj2);
                if (!TextUtils.isEmpty(str15)) {
                }
                String str21222 = str;
                str16 = (String) map2.get(str21222);
                if (!TextUtils.isEmpty(str16)) {
                }
                str17 = (String) map2.get("recoveryServiceState");
                if (!TextUtils.isEmpty(str17)) {
                }
                str18 = (String) map2.get("enableChangeVersion");
                if (!TextUtils.isEmpty(str18)) {
                }
                str19 = (String) map2.get("rebindProcess");
                if (TextUtils.isEmpty(str19)) {
                }
            }
            str2 = (String) map2.get("processQuery");
            if (TextUtils.isEmpty(str2)) {
            }
            z2 = z;
            str3 = (String) map2.get("processQueryForbidTime");
            if (TextUtils.isEmpty(str3)) {
            }
            z4 = z3;
            str4 = (String) map2.get("processQueryStrategy");
            if (TextUtils.isEmpty(str4)) {
            }
            if (z4) {
            }
            str5 = (String) map2.get("indexDiff");
            if (!TextUtils.isEmpty(str5)) {
            }
            str6 = (String) map2.get("fallbackAvoid");
            if (!TextUtils.isEmpty(str6)) {
            }
            str7 = (String) map2.get("indexEnvCheck");
            if (!TextUtils.isEmpty(str7)) {
            }
            str8 = (String) map2.get("reqRetryNum");
            if (!TextUtils.isEmpty(str8)) {
            }
            str9 = (String) map2.get("reportUpdateAck");
            if (!TextUtils.isEmpty(str9)) {
            }
            str10 = (String) map2.get("delayAckInterval");
            if (!TextUtils.isEmpty(str10)) {
            }
            str11 = (String) map2.get("indexUpdateMode");
            if (!TextUtils.isEmpty(str11)) {
            }
            str12 = (String) map2.get("downgrade");
            if (!TextUtils.isEmpty(str12)) {
            }
            str13 = (String) map2.get("hosts");
            if (!TextUtils.isEmpty(str13)) {
            }
            str14 = (String) map2.get("dcVips");
            if (!TextUtils.isEmpty(str14)) {
            }
            obj2 = obj;
            str15 = (String) map2.get(obj2);
            if (!TextUtils.isEmpty(str15)) {
            }
            String str212222 = str;
            str16 = (String) map2.get(str212222);
            if (!TextUtils.isEmpty(str16)) {
            }
            str17 = (String) map2.get("recoveryServiceState");
            if (!TextUtils.isEmpty(str17)) {
            }
            str18 = (String) map2.get("enableChangeVersion");
            if (!TextUtils.isEmpty(str18)) {
            }
            str19 = (String) map2.get("rebindProcess");
            if (TextUtils.isEmpty(str19)) {
            }
        } catch (Throwable th) {
            OLog.m78561e("ConfigCenter", "updateSystemConfig", th, new Object[0]);
        }
    }

    public long updateRandomDelayAckInterval(long j) {
        if (j == 0) {
            return 0L;
        }
        return OrangeUtils.hash(GlobalOrange.deviceId) % (j * 1000);
    }

    public void addFails(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.addAll(arrayList) && OLog.isPrintLog(2)) {
                    OLog.m78563i("ConfigCenter", "addFails", "namespaces", arrayList);
                }
            } finally {
            }
        }
    }

    public final void addFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.add(str) && OLog.isPrintLog(2)) {
                    OLog.m78563i("ConfigCenter", "addFail", "namespace", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.remove(str) && OLog.isPrintLog(2)) {
                    OLog.m78563i("ConfigCenter", "removeFail", "namespace", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void retryFailRequests() {
        try {
            HashSet hashSet = new HashSet();
            synchronized (this.mFailRequestsSet) {
                try {
                    Iterator<String> it = this.mFailRequestsSet.iterator();
                    while (it.hasNext()) {
                        NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(it.next());
                        if (nameSpace != null) {
                            hashSet.add(nameSpace);
                        }
                    }
                } finally {
                }
            }
            if (!hashSet.isEmpty()) {
                OLog.m78563i("ConfigCenter", "retryFailRequests", "start load retryNamespaces", Integer.valueOf(hashSet.size()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    loadConfig((NameSpaceDO) it2.next());
                }
                OLog.m78563i("ConfigCenter", "retryFailRequests", "finish load retryNamespaces", Integer.valueOf(hashSet.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else if (OLog.isPrintLog(1)) {
                OLog.m78560d("ConfigCenter", "retryFailRequests no any", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean checkLoading(String str, boolean z) {
        if (this.mLoadingConfigMap.get(str) != null) {
            OLog.m78560d("ConfigCenter", WeexContainerFragment.KEY_CONFIG, str, "is loading");
            return true;
        }
        if (!z) {
            return false;
        }
        this.mLoadingConfigMap.put(str, Long.valueOf(System.currentTimeMillis()));
        return false;
    }

    public final void removeLoading(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLoadingConfigMap.remove(str);
    }

    public void rematchNamespace(final Set<String> set, final boolean z) {
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.9
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Set<String>> map;
                synchronized (ConfigCenter.this) {
                    try {
                        Set set2 = set;
                        if (set2 != null && !set2.isEmpty() && (map = ConfigCenter.this.mIndexCache.candidateNamespace) != null && !map.isEmpty()) {
                            set.addAll(ConfigCenter.this.failCandidateSet);
                            ConfigCenter.this.failCandidateSet.clear();
                            if (OLog.isPrintLog(1)) {
                                OLog.m78560d("ConfigCenter", "rematchNamespace", "<<<<<<<<<<<<<< START >>>>>>>>>>>>>>");
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.m78560d("ConfigCenter", "rematchNamespace", "candidateKeys", set);
                            }
                            HashSet<String> hashSet = new HashSet();
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                Set<String> set3 = ConfigCenter.this.mIndexCache.candidateNamespace.get((String) it.next());
                                if (set3 != null) {
                                    hashSet.addAll(set3);
                                }
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.m78560d("ConfigCenter", "rematchNamespace", "specialNamespaces", hashSet);
                            }
                            for (String str : hashSet) {
                                if (!ConfigCenter.this.mConfigCache.getConfigMap().containsKey(str)) {
                                    OLog.m78566w("ConfigCenter", "rematchNamespace break as not used DEFAULT", "namespace", str);
                                } else {
                                    ConfigCenter configCenter = ConfigCenter.this;
                                    configCenter.loadConfig(configCenter.mIndexCache.getNameSpace(str), z);
                                }
                            }
                            ConfigCenter.this.updateLocalEnvironment(true);
                            if (OLog.isPrintLog(1)) {
                                OLog.m78560d("ConfigCenter", "rematchNamespace", "<<<<<<<<<<<<<< END >>>>>>>>>>>>>>");
                            }
                            return;
                        }
                        if (OLog.isPrintLog(3)) {
                            OLog.m78566w("ConfigCenter", "rematchNamespace fail", new Object[0]);
                        }
                        ConfigCenter.this.failCandidateSet.addAll(set);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public final void updateLocalEnvironment(boolean z) {
        if (!this.isAfterIdle.get() && !this.isWaitingIdle.get()) {
            this.isWaitingIdle.set(true);
            return;
        }
        if ((z || this.isWaitingIdle.get()) && ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", 1)).intValue() > 0) {
            String str = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "appVersion", "");
            String str2 = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "osVersion", "");
            if (!TextUtils.equals(str, GlobalOrange.appVersion)) {
                SPUtil.saveToSharePreference(GlobalOrange.context, "appVersion", GlobalOrange.appVersion);
            }
            int i = Build.VERSION.SDK_INT;
            if (TextUtils.equals(str2, String.valueOf(i))) {
                return;
            }
            SPUtil.saveToSharePreference(GlobalOrange.context, "osVersion", String.valueOf(i));
        }
    }

    public void delayLoadConfigForeground() {
        if (GlobalOrange.loadConfigOptimize) {
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.10
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ConfigCenter.this) {
                        Set<NameSpaceDO> notHighInitNameSpaces = ConfigCenter.this.mIndexCache.getNotHighInitNameSpaces();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ConfigCenter.this.restoreConfigs(notHighInitNameSpaces);
                        OLog.m78562e("ConfigCenter", "delayLoadConfigForeground", "size", Integer.valueOf(notHighInitNameSpaces.size()), "time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        MultiAnalyze.initBuildInCandidates();
                    }
                }
            });
        }
    }

    public void delayLoadConfig() {
        OLog.m78560d("ConfigCenter", "delayLoadConfig", new Object[0]);
        if (!this.mIsOrangeInit.get()) {
            this.isAfterIdle.compareAndSet(false, true);
            OLog.m78566w("ConfigCenter", "delayLoadConfig fail as not finish orange init", new Object[0]);
            return;
        }
        if (this.isAfterIdle.compareAndSet(false, true)) {
            OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
            orangeMonitorData.performance.bootType = this.mIsFirstInstall;
            orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
            OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
            performanceStat.monitorType = 0;
            performanceStat.requestCount = this.mRequestCount.get();
            orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
            orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
            orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
            orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
            orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
            if (getConfigWaitingNetworkQueue() != null) {
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.11
                    @Override // java.lang.Runnable
                    public void run() {
                        HashSet<NameSpaceDO> hashSet = new HashSet();
                        while (!ConfigCenter.this.getConfigWaitingNetworkQueue().isEmpty()) {
                            NameSpaceDO nameSpaceDOPoll = ConfigCenter.this.getConfigWaitingNetworkQueue().poll();
                            if (nameSpaceDOPoll != null) {
                                hashSet.add(nameSpaceDOPoll);
                            }
                        }
                        for (NameSpaceDO nameSpaceDO : hashSet) {
                            if (nameSpaceDO != null) {
                                if (OLog.isPrintLog(0)) {
                                    OLog.m78560d("ConfigCenter", "idle load config", "namespace", nameSpaceDO.name);
                                }
                                ConfigCenter.this.loadConfig(nameSpaceDO);
                            }
                        }
                    }
                });
            }
            Iterator<String> it = getConfigCache().getConfigMap().keySet().iterator();
            while (it.hasNext()) {
                final ConfigDO configDO = getConfigCache().getConfigMap().get(it.next());
                if (configDO != null && !configDO.persisted) {
                    OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.ConfigCenter.12
                        @Override // java.lang.Runnable
                        public void run() {
                            if (OLog.isPrintLog(0)) {
                                OLog.m78560d("ConfigCenter", "idle persist config", "namespace", configDO.name);
                            }
                            ConfigDO configDO2 = configDO;
                            configDO2.persisted = true;
                            FileUtil.persistObject(configDO2, configDO2.name);
                        }
                    });
                }
            }
            if (!GlobalOrange.loadConfigOptimize) {
                updateLocalEnvironment(false);
            }
            OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
        }
    }

    public JSONObject getIndexAndConfigs() {
        try {
            HashMap map = new HashMap();
            map.put("index", getIndex());
            map.put(WeexContainerFragment.KEY_CONFIG, getAllConfigs());
            return new JSONObject((Map<?, ?>) map);
        } catch (Exception e) {
            OLog.m78561e("ConfigCenter", "getIndexAndConfigs", e, new Object[0]);
            return null;
        }
    }

    public JSONObject getAllConfigs() {
        try {
            return new JSONObject(JSON.toJSONString(OrangeUtils.sortMapByKey(this.mConfigCache.getConfigMap(), true)));
        } catch (Exception e) {
            OLog.m78561e("ConfigCenter", "getAllConfigs", e, new Object[0]);
            return null;
        }
    }

    public JSONObject getIndex() {
        try {
            IndexDO indexDO = new IndexDO(this.mIndexCache.getIndex());
            Collections.sort(indexDO.mergedNamespaces, new Comparator<NameSpaceDO>() { // from class: com.taobao.orange.ConfigCenter.13
                @Override // java.util.Comparator
                public int compare(NameSpaceDO nameSpaceDO, NameSpaceDO nameSpaceDO2) {
                    return nameSpaceDO.name.compareTo(nameSpaceDO2.name);
                }
            });
            return new JSONObject(JSON.toJSONString(indexDO));
        } catch (Exception e) {
            OLog.m78561e("ConfigCenter", "getIndex", e, new Object[0]);
            return null;
        }
    }
}
