package com.taobao.orange;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.amap.api.services.core.AMapException;
import com.taobao.orange.OConstant;
import com.taobao.orange.aidl.IOrangeApiService;
import com.taobao.orange.aidl.OrangeApiServiceStub;
import com.taobao.orange.aidl.OrangeConfigListenerStub;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.service.OrangeApiService;
import com.taobao.orange.service.OrangeBindService;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.SPUtil;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeConfigImpl extends OrangeConfig {
    public static OrangeConfigImpl mInstance = new OrangeConfigImpl();
    public volatile CountDownLatch mBindServiceLock;
    public volatile OConfig mConfig;
    public volatile Context mContext;
    public volatile IOrangeApiService mRemoteService;
    public AtomicBoolean mIsBindingService = new AtomicBoolean(false);
    public volatile String mFailUserId = null;
    public final Set<String> mFailNamespaces = Collections.synchronizedSet(new HashSet());
    public final Map<String, Set<OrangeConfigListenerStub>> mFailListeners = new ConcurrentHashMap();
    public final Map<String, Set<OrangeConfigListenerStub>> mAllListeners = new ConcurrentHashMap();
    public final List<OCandidate> mFailCandidates = Collections.synchronizedList(new ArrayList());
    public final Set<String> mBlackNamespaces = new HashSet<String>() { // from class: com.taobao.orange.OrangeConfigImpl.1
        {
            add("android_download_task");
            add("flow_customs_config");
            add("custom_out_config");
        }
    };
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.taobao.orange.OrangeConfigImpl.8
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OLog.m78562e("OrangeConfigImpl", "mConnection onServiceDisconnected " + Process.myPid() + ", " + OrangeConfigImpl.this.mConnection.hashCode(), new Object[0]);
            OrangeConfigImpl.this.mRemoteService = null;
            OrangeConfigImpl.this.mIsBindingService.set(false);
            if (OrangeConfigImpl.this.mBindServiceLock != null) {
                OrangeConfigImpl.this.mBindServiceLock.countDown();
            }
            if (((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "rebindProcess", 1)).intValue() <= 0 || !GlobalOrange.isChannelProcess) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalOrange.isMainProcessAlive = false;
            OLog.m78562e("OrangeConfigImpl", "binderDied: " + Process.myPid(), new Object[0]);
            if (OrangeConfigImpl.this.mContext != null) {
                OLog.m78562e("OrangeConfigImpl", "binderDied: unbindService " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                OrangeConfigImpl.this.mContext.unbindService(OrangeConfigImpl.this.mConnection);
                OrangeMonitor.commitSuccess("OrangeConfig", "process_bind_mode", "unbind");
                OrangeConfigImpl.this.reInitRemoteService();
            }
            OLog.m78562e("OrangeConfigImpl", "binderDied: channel " + GlobalOrange.isChannelProcess + ", mainProcess alive " + GlobalOrange.isMainProcessAlive + ", duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            OLog.m78562e("OrangeConfigImpl", "mConnection onServiceConnected " + Process.myPid() + ", " + OrangeConfigImpl.this.mConnection.hashCode(), new Object[0]);
            OrangeConfigImpl.this.mRemoteService = IOrangeApiService.Stub.asInterface(iBinder);
            OrangeConfigImpl.this.mIsBindingService.set(false);
            if (OrangeConfigImpl.this.mBindServiceLock != null) {
                OrangeConfigImpl.this.mBindServiceLock.countDown();
            }
            try {
                if (((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "rebindProcess", 1)).intValue() > 0) {
                    OLog.m78562e("OrangeConfigImpl", "mConnection onServiceConnected: " + GlobalOrange.isChannelProcess + ", " + GlobalOrange.isMainProcess + ", " + GlobalOrange.isChannelProcessAlive, new Object[0]);
                    if (GlobalOrange.isMainProcess && GlobalOrange.isChannelProcessAlive) {
                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (OrangeConfigImpl.this.mContext != null) {
                                        Intent intent = new Intent(OrangeConfigImpl.this.mContext, (Class<?>) OrangeBindService.class);
                                        intent.setAction(OrangeBindService.class.getName());
                                        intent.addCategory("android.intent.category.DEFAULT");
                                        OrangeConfigImpl.this.mContext.bindService(intent, OrangeConfigImpl.this.mBindChannelConnection, 1);
                                        OLog.m78562e("OrangeConfigImpl", "bind OrangeBindService", new Object[0]);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                OLog.m78562e("OrangeConfigImpl", "bind service exception" + th.toString(), new Object[0]);
            }
        }
    };
    public ServiceConnection mBindChannelConnection = new ServiceConnection() { // from class: com.taobao.orange.OrangeConfigImpl.9
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            OLog.m78562e("OrangeConfigImpl", "mBindChannelConnection onServiceConnected: " + Process.myPid() + ", " + OrangeConfigImpl.this.mBindChannelConnection.hashCode(), new Object[0]);
            OrangeMonitor.commitSuccess("OrangeConfig", "process_bind_mode", "bind");
            if (OrangeConfigImpl.this.mContext != null) {
                OrangeConfigImpl.this.mContext.unbindService(OrangeConfigImpl.this.mBindChannelConnection);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OLog.m78562e("OrangeConfigImpl", "mBindChannelConnection onServiceDisconnected: " + Process.myPid() + ", " + OrangeConfigImpl.this.mBindChannelConnection.hashCode(), new Object[0]);
        }
    };

    private OrangeConfigImpl() {
    }

    @Override // com.taobao.orange.OrangeConfig
    public void init(@NonNull final Context context, @NonNull final OConfig oConfig) {
        if (context == null) {
            OLog.m78562e("OrangeConfigImpl", "init error as ctx is null", new Object[0]);
            return;
        }
        String packageName = context.getPackageName();
        GlobalOrange.isTaobaoPackage = !TextUtils.isEmpty(packageName) && packageName.equals("com.taobao.taobao");
        GlobalOrange.isMainProcess = AndroidUtil.isMainProcess(context);
        boolean z = (context.getApplicationInfo().flags & 2) != 0;
        if (z) {
            OLog.isUseTlog = false;
        } else {
            OLog.isUseTlog = true;
        }
        OLog.m78563i("OrangeConfigImpl", "init", TLogEventConst.PARAM_IS_DEBUG, Boolean.valueOf(z), "isMainProcess", Boolean.valueOf(GlobalOrange.isMainProcess));
        if (TextUtils.isEmpty(oConfig.appKey) || TextUtils.isEmpty(oConfig.appVersion)) {
            OLog.m78562e("OrangeConfigImpl", "init error as appKey or appVersion is empty", new Object[0]);
            return;
        }
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        GlobalOrange.context = this.mContext;
        GlobalOrange.env = OConstant.ENV.valueOf(oConfig.env);
        GlobalOrange.appKey = oConfig.appKey;
        GlobalOrange.appVersion = oConfig.appVersion;
        this.mConfig = oConfig;
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.2
            @Override // java.lang.Runnable
            public void run() {
                OrangeConfigImpl.this.initRemoteService(context, oConfig);
            }
        });
    }

    @Override // com.taobao.orange.OrangeConfig
    public void reInitRemoteService() {
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (OrangeConfigImpl.this.mContext == null || OrangeConfigImpl.this.mConfig == null || !AndroidUtil.isTaobaoChannelProcess(OrangeConfigImpl.this.mContext, true)) {
                        return;
                    }
                    OrangeConfigImpl.this.mRemoteService = null;
                    OrangeConfigImpl orangeConfigImpl = OrangeConfigImpl.this;
                    orangeConfigImpl.initRemoteService(orangeConfigImpl.mContext, OrangeConfigImpl.this.mConfig);
                    if (!(OrangeConfigImpl.this.mRemoteService instanceof OrangeApiServiceStub) || OrangeConfigImpl.this.mAllListeners.size() == 0) {
                        return;
                    }
                    for (Map.Entry<String, Set<OrangeConfigListenerStub>> entry : OrangeConfigImpl.this.mAllListeners.entrySet()) {
                        for (OrangeConfigListenerStub orangeConfigListenerStub : entry.getValue()) {
                            OrangeConfigImpl.this.mRemoteService.registerListener(entry.getKey(), orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
                        }
                    }
                } catch (Throwable th) {
                    OLog.m78562e("OrangeConfigImpl", "reInitRemoteService failed", th.toString());
                }
            }
        });
    }

    public void initRemoteService(Context context, OConfig oConfig) {
        asyncGetRemoteService(context, true);
        if (this.mRemoteService != null) {
            if (GlobalOrange.isChannelProcess && (this.mRemoteService instanceof OrangeApiServiceStub)) {
                try {
                    sendFailItems();
                    oConfig.time = 0L;
                    oConfig.channelIndexUpdate = true;
                    this.mRemoteService.init(oConfig);
                    OLog.m78562e("OrangeConfigImpl", "init local stub on channel process", new Object[0]);
                    trySendIndexTriggerQuery(context);
                    return;
                } catch (Throwable th) {
                    OLog.m78562e("OrangeConfigImpl", "int local stub failed", th.toString());
                }
            }
            try {
                sendFailItems();
                this.mRemoteService.init(oConfig);
            } catch (Throwable th2) {
                OLog.m78561e("OrangeConfigImpl", "asyncInit", th2, new Object[0]);
            }
        }
    }

    public final void trySendIndexTriggerQuery(Context context) {
        int iRandom;
        OLog.m78562e("OrangeConfigImpl", "processQuery ", Boolean.valueOf(GlobalOrange.processQuery));
        if (GlobalOrange.processQuery) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            final int iIntValue = 0;
            if (!TextUtils.isEmpty(GlobalOrange.processQueryForbidTime)) {
                String[] strArrSplit = GlobalOrange.processQueryForbidTime.split("#");
                long j = Long.parseLong(strArrSplit[0]);
                long j2 = Long.parseLong(strArrSplit[1]);
                if (jCurrentTimeMillis > j && jCurrentTimeMillis < j2) {
                    OLog.m78562e("OrangeConfigImpl", "hit query forbid time", new Object[0]);
                    return;
                }
            }
            long jLongValue = ((Long) SPUtil.getFromSharePreference(context, "keyQuerySentLastTimeSeconds", 0L)).longValue();
            if (TextUtils.isEmpty(GlobalOrange.processQueryStrategy)) {
                iRandom = AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS;
            } else {
                String[] strArrSplit2 = GlobalOrange.processQueryStrategy.split("#");
                iRandom = (int) ((Math.random() * ((double) Integer.parseInt(strArrSplit2[0]))) + 1.0d);
                if (jLongValue > 0) {
                    long j3 = jCurrentTimeMillis - jLongValue;
                    if (j3 < Long.parseLong(strArrSplit2[1])) {
                        OLog.m78562e("OrangeConfigImpl", "last query time send too near ", Long.valueOf(j3));
                        return;
                    }
                    int i = Integer.parseInt(strArrSplit2[2]);
                    Integer num = (Integer) SPUtil.getFromSharePreference(context, "keyQuerySentCount", 5);
                    iIntValue = num.intValue();
                    if (iIntValue >= i && isSameDay(jCurrentTimeMillis, jLongValue, TimeZone.getDefault())) {
                        OLog.m78562e("OrangeConfigImpl", "exceed sent count limit ", num, Integer.valueOf(i));
                        return;
                    }
                }
            }
            OLog.m78562e("OrangeConfigImpl", "ready to send query at delay time", Integer.valueOf(iRandom));
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    OLog.m78562e("OrangeConfigImpl", "trigger index update", new Object[0]);
                    OrangeConfigImpl.this.triggerIndexUpdate(iIntValue);
                }
            }, iRandom * 1000);
        }
    }

    public final void triggerIndexUpdate(int i) {
        INetConnection iNetConnectionNewInstance;
        INetConnection iNetConnection = null;
        try {
            iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
        } catch (Throwable th) {
            th = th;
        }
        try {
            String indexQueryUrl = getIndexQueryUrl();
            if (TextUtils.isEmpty(indexQueryUrl)) {
                OLog.m78562e("OrangeConfigImpl", "triggerIndexUpdate", "get request url failed");
                if (iNetConnectionNewInstance != null) {
                    iNetConnectionNewInstance.disconnect();
                    return;
                }
                return;
            }
            iNetConnectionNewInstance.openConnection(indexQueryUrl);
            iNetConnectionNewInstance.setMethod("GET");
            iNetConnectionNewInstance.connect();
            int responseCode = iNetConnectionNewInstance.getResponseCode();
            OLog.m78562e("OrangeConfigImpl", "triggerIndexUpdate", "send success", Integer.valueOf(responseCode));
            if (200 == responseCode) {
                SPUtil.saveToSharePreference(GlobalOrange.context, "keyQuerySentCount", Integer.valueOf(i + 1));
                SPUtil.saveToSharePreference(GlobalOrange.context, "keyQuerySentLastTimeSeconds", Long.valueOf(System.currentTimeMillis() / 1000));
            }
            iNetConnectionNewInstance.disconnect();
        } catch (Throwable th2) {
            th = th2;
            iNetConnection = iNetConnectionNewInstance;
            try {
                OLog.m78562e("OrangeConfigImpl", "triggerIndexUpdate", "send failed", th.getMessage());
            } finally {
                if (iNetConnection != null) {
                    iNetConnection.disconnect();
                }
            }
        }
    }

    public final String getIndexQueryUrl() {
        return "http://" + OConstant.SUB_PROCESS_INDEX_QUERY_HOSTS[GlobalOrange.env.getEnvMode()] + "/gw/mtop.taobao.aserver.concurrent.count/2.0";
    }

    public static boolean isSameDay(long j, long j2, TimeZone timeZone) {
        long j3 = j - j2;
        return j3 < 86400 && j3 > -86400 && millis2Days(j, timeZone) == millis2Days(j2, timeZone);
    }

    public static long millis2Days(long j, TimeZone timeZone) {
        return (((long) timeZone.getOffset(j)) + j) / 86400;
    }

    public void sendFailItems() {
        if (this.mRemoteService != null) {
            try {
                OLog.m78563i("OrangeConfigImpl", "sendFailItems start", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.mFailUserId != null) {
                    this.mRemoteService.setUserId(this.mFailUserId);
                    this.mFailUserId = null;
                }
                if (this.mFailNamespaces.size() > 0) {
                    IOrangeApiService iOrangeApiService = this.mRemoteService;
                    Set<String> set = this.mFailNamespaces;
                    iOrangeApiService.addFails((String[]) set.toArray(new String[set.size()]));
                }
                this.mFailNamespaces.clear();
                for (Map.Entry<String, Set<OrangeConfigListenerStub>> entry : this.mFailListeners.entrySet()) {
                    for (OrangeConfigListenerStub orangeConfigListenerStub : entry.getValue()) {
                        this.mRemoteService.registerListener(entry.getKey(), orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
                    }
                }
                this.mFailListeners.clear();
                if (GlobalOrange.isMainProcess) {
                    for (OCandidate oCandidate : this.mFailCandidates) {
                        this.mRemoteService.addCandidate(oCandidate.getKey(), oCandidate.getClientVal(), oCandidate.getCompare());
                    }
                }
                this.mFailCandidates.clear();
                OLog.m78563i("OrangeConfigImpl", "sendFailItems end", "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                OLog.m78561e("OrangeConfigImpl", "sendFailItems", th, new Object[0]);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public String getConfig(@NonNull String str, @NonNull String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            OLog.m78562e("OrangeConfigImpl", "getConfig error as param is empty", new Object[0]);
            return str3;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (!this.mFailNamespaces.add(str)) {
                return str3;
            }
            OLog.m78566w("OrangeConfigImpl", "getConfig wait", "namespace", str);
            return str3;
        }
        if (GlobalOrange.isTaobaoPackage && !GlobalOrange.isMainProcess && this.mBlackNamespaces.contains(str)) {
            return str3;
        }
        try {
            return this.mRemoteService.getConfig(str, str2, str3);
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "getConfig", th, new Object[0]);
            return str3;
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public Map<String, String> getConfigs(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            OLog.m78562e("OrangeConfigImpl", "getConfig error as param is empty", new Object[0]);
            return null;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (!this.mFailNamespaces.add(str)) {
                return null;
            }
            OLog.m78566w("OrangeConfigImpl", "getConfigs wait", "namespace", str);
            return null;
        }
        if (GlobalOrange.isTaobaoPackage && !GlobalOrange.isMainProcess && this.mBlackNamespaces.contains(str)) {
            return null;
        }
        try {
            return this.mRemoteService.getConfigs(str);
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "getConfigs", th, new Object[0]);
            return null;
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public String getCustomConfig(@NonNull String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            OLog.m78562e("OrangeConfigImpl", "getCustomConfig error as param is empty", new Object[0]);
            return null;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (this.mFailNamespaces.add(str)) {
                OLog.m78566w("OrangeConfigImpl", "getCustomConfig wait", "namespace", str);
            }
        } else {
            if (GlobalOrange.isTaobaoPackage && !GlobalOrange.isMainProcess && this.mBlackNamespaces.contains(str)) {
                return null;
            }
            try {
                return this.mRemoteService.getCustomConfig(str, str2);
            } catch (Throwable th) {
                OLog.m78561e("OrangeConfigImpl", "getCustomConfig", th, new Object[0]);
            }
        }
        return str2;
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OrangeConfigListener orangeConfigListener) {
        regCommonListener(strArr, orangeConfigListener, true);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OrangeConfigListenerV1 orangeConfigListenerV1) {
        regCommonListener(strArr, orangeConfigListenerV1, true);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OConfigListener oConfigListener, boolean z) {
        regCommonListener(strArr, oConfigListener, z);
    }

    public final <T extends OBaseListener> void regCommonListener(final String[] strArr, T t, boolean z) {
        if (strArr == null || strArr.length == 0 || t == null) {
            OLog.m78562e("OrangeConfigImpl", "registerListener error as param null", new Object[0]);
            return;
        }
        final OrangeConfigListenerStub orangeConfigListenerStub = new OrangeConfigListenerStub(t, z);
        if (GlobalOrange.isChannelProcess) {
            recordAllListener(strArr, orangeConfigListenerStub);
        }
        if (this.mRemoteService == null) {
            OLog.m78566w("OrangeConfigImpl", "registerListener wait", "namespaces", Arrays.asList(strArr));
            for (String str : strArr) {
                getFailListenerStubByKey(str).add(orangeConfigListenerStub);
            }
            return;
        }
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.7
            @Override // java.lang.Runnable
            public void run() {
                OrangeConfigImpl.this.registerListener(strArr, orangeConfigListenerStub);
            }
        });
    }

    public void registerListener(String[] strArr, OrangeConfigListenerStub orangeConfigListenerStub) {
        if (this.mRemoteService == null || strArr == null || strArr.length == 0 || orangeConfigListenerStub == null) {
            return;
        }
        for (String str : strArr) {
            try {
                this.mRemoteService.registerListener(str, orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
            } catch (Throwable th) {
                OLog.m78565w("OrangeConfigImpl", "registerListener", th, new Object[0]);
            }
        }
    }

    public void recordAllListener(String[] strArr, OrangeConfigListenerStub orangeConfigListenerStub) {
        if (strArr == null || strArr.length == 0 || orangeConfigListenerStub == null) {
            return;
        }
        for (String str : strArr) {
            Set<OrangeConfigListenerStub> hashSet = this.mAllListeners.get(str);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.mAllListeners.put(str, hashSet);
            }
            hashSet.add(orangeConfigListenerStub);
        }
    }

    public final Set<OrangeConfigListenerStub> getFailListenerStubByKey(String str) {
        Set<OrangeConfigListenerStub> set = this.mFailListeners.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.mFailListeners.put(str, hashSet);
        return hashSet;
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr, OrangeConfigListenerV1 orangeConfigListenerV1) {
        if (strArr == null || strArr.length == 0 || orangeConfigListenerV1 == null) {
            OLog.m78562e("OrangeConfigImpl", "unregisterListenerV1 error as param null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.m78566w("OrangeConfigImpl", "unregisterListenerV1 fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListener(str, new OrangeConfigListenerStub(orangeConfigListenerV1));
            }
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "unregisterListenerV1", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr, OConfigListener oConfigListener) {
        if (strArr == null || strArr.length == 0 || oConfigListener == null) {
            OLog.m78562e("OrangeConfigImpl", "unregisterListener error as param null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.m78566w("OrangeConfigImpl", "unregisterListener fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListener(str, new OrangeConfigListenerStub(oConfigListener));
            }
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "unregisterListener", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            OLog.m78562e("OrangeConfigImpl", "unregisterListeners error as namespaces is null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.m78566w("OrangeConfigImpl", "unregisterListeners fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListeners(str);
            }
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "unregisterListeners", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void forceCheckUpdate() {
        if (this.mRemoteService != null) {
            try {
                this.mRemoteService.forceCheckUpdate();
                return;
            } catch (Throwable th) {
                OLog.m78561e("OrangeConfigImpl", "forceCheckUpdate", th, new Object[0]);
                return;
            }
        }
        OLog.m78566w("OrangeConfigImpl", "forceCheckUpdate fail", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void enterForeground() {
        forceCheckUpdate();
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setUserId(String str) {
        if (str == null) {
            str = "";
        }
        if (this.mRemoteService == null) {
            this.mFailUserId = str;
            return;
        }
        try {
            this.mRemoteService.setUserId(str);
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "setUserId", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void addCandidate(@NonNull OCandidate oCandidate) {
        if (oCandidate == null) {
            OLog.m78562e("OrangeConfigImpl", "addCandidate error as candidate is null", new Object[0]);
            return;
        }
        String key = oCandidate.getKey();
        if ("app_ver".equals(key) || "os_ver".equals(key) || "m_fac".equals(key) || "m_brand".equals(key) || "m_model".equals(key) || "did_hash".equals(key)) {
            OLog.m78562e("OrangeConfigImpl", "addCandidate fail as not allow override build-in candidate", "key", key);
            return;
        }
        if (this.mRemoteService == null) {
            if (this.mFailCandidates.add(oCandidate)) {
                OLog.m78566w("OrangeConfigImpl", "addCandidate wait", "candidate", oCandidate);
            }
        } else {
            try {
                if (GlobalOrange.isMainProcess) {
                    this.mRemoteService.addCandidate(oCandidate.getKey(), oCandidate.getClientVal(), oCandidate.getCompare());
                }
            } catch (Throwable th) {
                OLog.m78561e("OrangeConfigImpl", "addCandidate", th, new Object[0]);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void enterBackground() {
        OLog.m78562e("OrangeConfigImpl", "enterBackground api is @Deprecated", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setAppSecret(String str) {
        OLog.m78562e("OrangeConfigImpl", "setAppSecret api is @Deprecated, please set appSecret in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setIndexUpdateMode(int i) {
        OLog.m78562e("OrangeConfigImpl", "setIndexUpdateMode api is @Deprecated, please set indexUpdateMode in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setHosts(List<String> list) {
        OLog.m78562e("OrangeConfigImpl", "setHosts api is @Deprecated, please set probeHosts in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setEnableDiffIndex(boolean z) {
        GlobalOrange.indexDiff = z ? 2 : 0;
    }

    public void asyncGetRemoteService(Context context, boolean z) {
        if (this.mRemoteService != null) {
            return;
        }
        bindRemoteService(context);
        if (z) {
            if (this.mBindServiceLock == null) {
                this.mBindServiceLock = new CountDownLatch(1);
            }
            if (this.mRemoteService != null) {
                return;
            }
            try {
                int iIntValue = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "bindTimeout", 3)).intValue() : 3;
                OLog.m78563i("OrangeConfigImpl", "syncGetBindService bindTimeout", Integer.valueOf(iIntValue));
                this.mBindServiceLock.await(iIntValue, TimeUnit.SECONDS);
            } catch (Throwable th) {
                OLog.m78561e("OrangeConfigImpl", "syncGetBindService", th, new Object[0]);
            }
            if (this.mRemoteService == null && context != null && GlobalOrange.isMainProcess) {
                OLog.m78566w("OrangeConfigImpl", "syncGetBindService", "bind service timeout local stub in main process");
                this.mRemoteService = new OrangeApiServiceStub(context);
                OrangeMonitor.commitFail("OrangeConfig", "other_exception", String.valueOf(System.currentTimeMillis()), "101", "bind fail and start local stub");
                return;
            }
            OrangeMonitor.commitFail("OrangeConfig", "other_exception", String.valueOf(System.currentTimeMillis()), "101", "bind fail in other process");
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void bindRemoteService(Context context) {
        String str;
        String str2;
        String str3;
        boolean z;
        ConfigDO configDO;
        Map<String, String> map;
        if (context != null && this.mRemoteService == null && this.mIsBindingService.compareAndSet(false, true)) {
            try {
                GlobalOrange.isChannelProcess = AndroidUtil.isTaobaoChannelProcess(context);
                OLog.m78562e("OrangeConfigImpl", "current process is channel", Boolean.valueOf(GlobalOrange.isChannelProcess));
                try {
                    if (GlobalOrange.isChannelProcess) {
                        ConfigDO configDO2 = (ConfigDO) FileUtil.restoreObjectLocked(".processIsolated");
                        if (configDO2 != null) {
                            str = "105";
                            Map<String, String> map2 = configDO2.content;
                            if (map2 != null) {
                                String str4 = map2.get("processIsolated");
                                if (!TextUtils.isEmpty(str4)) {
                                    GlobalOrange.processIsolated = Boolean.parseBoolean(str4);
                                }
                                String str5 = configDO2.content.get("processQuery");
                                if (!TextUtils.isEmpty(str5)) {
                                    GlobalOrange.processQuery = Boolean.parseBoolean(str5);
                                }
                                String str6 = configDO2.content.get("processQueryForbidTime");
                                if (!TextUtils.isEmpty(str6)) {
                                    GlobalOrange.processQueryForbidTime = str6;
                                }
                                String str7 = configDO2.content.get("processQueryStrategy");
                                if (!TextUtils.isEmpty(str7)) {
                                    GlobalOrange.processQueryStrategy = str7;
                                }
                                FileUtil.persistObjectLocked(configDO2, "orange.local.file");
                            }
                        } else {
                            str = "105";
                        }
                    } else {
                        str = "105";
                        if (GlobalOrange.isMainProcess && (configDO = (ConfigDO) FileUtil.restoreObjectLocked("orange.local.file")) != null && (map = configDO.content) != null) {
                            String str8 = map.get("processIsolated");
                            if (!TextUtils.isEmpty(str8)) {
                                GlobalOrange.processIsolated = Boolean.parseBoolean(str8);
                            }
                        }
                    }
                    if (GlobalOrange.processIsolated) {
                        OLog.m78563i("OrangeConfigImpl", "create local service at channel process start", new Object[0]);
                        if (GlobalOrange.isChannelProcess && !GlobalOrange.isMainProcessAlive) {
                            this.mRemoteService = new OrangeApiServiceStub(context);
                            this.mIsBindingService.set(false);
                            if (this.mBindServiceLock != null) {
                                this.mBindServiceLock.countDown();
                            }
                            OLog.m78562e("OrangeConfigImpl", "create local service at channel process done", new Object[0]);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    OLog.m78562e("OrangeConfigImpl", "parse from local process isolated result failed", th.toString());
                }
            } catch (Throwable th2) {
                th = th2;
                str = "105";
            }
            OLog.m78563i("OrangeConfigImpl", "bindRemoteService start", new Object[0]);
            try {
                OLog.m78562e("OrangeConfigImpl", "bindOrangeApiService: " + GlobalOrange.isChannelProcess + ", " + GlobalOrange.isMainProcess + ", " + GlobalOrange.isChannelProcessAlive, new Object[0]);
                Intent intent = new Intent(context, (Class<?>) OrangeApiService.class);
                intent.setAction(OrangeApiService.class.getName());
                intent.addCategory("android.intent.category.DEFAULT");
                if (context.bindService(intent, this.mConnection, 1)) {
                    z = true;
                } else {
                    OLog.m78562e("OrangeConfigImpl", "bindRemoteService fail", new Object[0]);
                    z = false;
                }
                OLog.m78563i("OrangeConfigImpl", "bindRemoteService", "serviceEnabled", Boolean.valueOf(z));
            } catch (Throwable th3) {
                str2 = "service disabled";
                str3 = str;
                try {
                    OLog.m78561e("OrangeConfigImpl", "bindRemoteService", th3, new Object[0]);
                    int iIntValue = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, "recoveryServiceState", 1)).intValue() : 1;
                    if (iIntValue == 0) {
                        recoverComponentState(context);
                    }
                    OLog.m78562e("OrangeConfigImpl", "recovery component", "state", Integer.valueOf(iIntValue));
                } catch (Throwable th4) {
                    int iIntValue2 = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, "recoveryServiceState", 1)).intValue() : 1;
                    if (iIntValue2 == 0) {
                        recoverComponentState(context);
                    }
                    OLog.m78562e("OrangeConfigImpl", "recovery component", "state", Integer.valueOf(iIntValue2));
                    OrangeMonitor.commitFail("OrangeConfig", "service_enabled", "bindService", str3, str2);
                    throw th4;
                }
            }
            if (z) {
                return;
            }
            int iIntValue3 = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, "recoveryServiceState", 1)).intValue() : 1;
            if (iIntValue3 == 0) {
                recoverComponentState(context);
            }
            OLog.m78562e("OrangeConfigImpl", "recovery component", "state", Integer.valueOf(iIntValue3));
            str2 = "service disabled";
            str3 = str;
            OrangeMonitor.commitFail("OrangeConfig", "service_enabled", "bindService", str3, str2);
        }
    }

    public static void recoverComponentState(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ComponentName componentName = new ComponentName(context.getPackageName(), "com.taobao.orange.service.OrangeApiService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
            }
        } catch (Throwable th) {
            OLog.m78561e("OrangeConfigImpl", "try to change component state failed, component:com.taobao.orange.service.OrangeApiService", th, new Object[0]);
        }
    }
}
