package mtopsdk.mtop.intf;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ali.user.open.mtop.UccRemoteLogin;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.global.init.IExtendMtopInitTask;
import mtopsdk.mtop.global.init.IMtopInitTask;
import mtopsdk.mtop.global.init.MtopInitTaskFactory;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.network.NetworkPropertyService;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.xstate.XState;

/* JADX INFO: loaded from: classes8.dex */
public class Mtop {
    public static final String CHANNEL_PROCESS_NAME = "com.taobao.taobao:channel";
    public static final String MAIN_PROCESS_NAME = "com.taobao.taobao";
    private static final int MAX_PREFETCH_LENGTH = 50;
    private static final String MTOP_ID_ELEME = "MTOP_ID_ELEME";
    private static final String MTOP_ID_INNER = "INNER";
    private static final String MTOP_ID_KOUBEI = "MTOP_ID_KOUBEI";
    public static final String MTOP_ID_TAOBAO = "MTOP_ID_TAOBAO";
    private static final String MTOP_ID_XIANYU = "MTOP_ID_XIANYU";
    private static final String MTOP_SITE_ELEME = "eleme";
    private static final String MTOP_SITE_INNER = "taobao";
    private static final String MTOP_SITE_KOUBEI = "koubei";
    private static final String MTOP_SITE_XIANYU = "xianyu";
    private static final String TAG = "mtopsdk.Mtop";
    public static final String WIDGET_PROCESS_NAME = "com.taobao.taobao:widget";
    public static final String XIAOMI_WIDGET_PROCESS_NAME = "com.taobao.taobao:widgetProvider";
    protected static final Map<String, Mtop> instanceMap = new ConcurrentHashMap();
    public static boolean mIsFullTrackValid = false;
    final byte[] initLock;
    final IMtopInitTask initTask;
    private final String instanceId;
    private volatile boolean isInit;
    volatile boolean isInited;
    volatile boolean isLaunchFirstFrame;
    volatile boolean isSignDegradeInited;
    public volatile long lastPrefetchResponseTime;
    final byte[] launchOptLock;
    final MtopConfig mtopConfig;
    private Map<String, MtopBuilder> prefetchBuilderMap;
    final byte[] signDegradeInitLock;
    private int type;

    /* JADX INFO: renamed from: mtopsdk.mtop.intf.Mtop$Id */
    public interface InterfaceC25476Id {
        public static final String CUTE = "CUTE";
        public static final String INNER = "INNER";
        public static final String OPEN = "OPEN";
        public static final String PRODUCT = "PRODUCT";
        public static final String SSR = "SSR";

        /* JADX INFO: renamed from: mtopsdk.mtop.intf.Mtop$Id$Definition */
        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface Site {
        public static final String ELEME = "eleme";
        public static final String TAOBAO = "taobao";
        public static final String XIANYU = "xianyu";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface Type {
        public static final int CUTE = 3;
        public static final int INNER = 0;
        public static final int OPEN = 1;
        public static final int PRODUCT = 2;
        public static final int SSR = 4;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    private Mtop(String str, @NonNull MtopConfig mtopConfig) {
        this.prefetchBuilderMap = new ConcurrentHashMap();
        this.lastPrefetchResponseTime = System.currentTimeMillis();
        this.isInit = false;
        this.isInited = false;
        this.isSignDegradeInited = false;
        this.initLock = new byte[0];
        this.signDegradeInitLock = new byte[0];
        this.launchOptLock = new byte[0];
        this.isLaunchFirstFrame = false;
        this.type = 0;
        this.instanceId = str;
        this.mtopConfig = mtopConfig;
        IMtopInitTask mtopInitTask = MtopInitTaskFactory.getMtopInitTask(str, 0);
        this.initTask = mtopInitTask;
        if (mtopInitTask == null) {
            throw new RuntimeException("IMtopInitTask is null,instanceId=" + str);
        }
        try {
            String str2 = SceneIdentifier.TAG;
            int i = ABTestCenter.$r8$clinit;
            mIsFullTrackValid = true;
        } catch (Throwable unused) {
            mIsFullTrackValid = false;
        }
    }

    @Deprecated
    public static Mtop instance(Context context) {
        return instance(null, context, null);
    }

    @Deprecated
    public static Mtop instance(Context context, String str) {
        return instance(null, context, str);
    }

    public static Mtop instance(String str, @NonNull Context context) {
        return instance(str, context, null);
    }

    private static void channelLazyConfig(Context context, Mtop mtop) {
        String str;
        if (SwitchConfig.getInstance().getEnableChannelLazy() && "com.taobao.taobao:channel".equals(MtopUtils.getCurrentProcessName(context))) {
            String instanceId = mtop.getInstanceId();
            if ("INNER".equals(instanceId)) {
                MtopAccountSiteUtils.bindInstanceId("INNER", "taobao");
                return;
            }
            String str2 = MTOP_ID_ELEME;
            if (MTOP_ID_ELEME.equals(instanceId)) {
                str = "eleme";
            } else {
                str2 = MTOP_ID_XIANYU;
                if (MTOP_ID_XIANYU.equals(instanceId)) {
                    str = "xianyu";
                } else {
                    str2 = MTOP_ID_KOUBEI;
                    if (!MTOP_ID_KOUBEI.equals(instanceId)) {
                        str2 = "";
                        str = "";
                    } else {
                        str = "koubei";
                    }
                }
            }
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                return;
            }
            MtopAccountSiteUtils.bindInstanceId(str2, str);
            try {
                RemoteLogin.setLoginImpl(mtop, (IRemoteLogin) UccRemoteLogin.class.getMethod("getUccLoginImplWithSite", String.class).invoke(null, str));
            } catch (ClassNotFoundException e) {
                TBSdkLog.m86610e(TAG, e.toString());
            } catch (IllegalAccessException e2) {
                TBSdkLog.m86610e(TAG, e2.toString());
            } catch (NoSuchMethodException e3) {
                TBSdkLog.m86610e(TAG, e3.toString());
            } catch (InvocationTargetException e4) {
                TBSdkLog.m86610e(TAG, e4.toString());
            }
        }
    }

    public static Mtop instance(String str, @NonNull Context context, String str2) {
        if (!StringUtils.isNotBlank(str)) {
            str = "INNER";
        }
        Map<String, Mtop> map = instanceMap;
        Mtop mtop = map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = map.get(str);
                    if (mtop == null) {
                        MtopConfig mtopConfig = MtopSetting.mtopConfigMap.get(str);
                        if (mtopConfig == null) {
                            mtopConfig = new MtopConfig(str);
                        }
                        Mtop mtop2 = new Mtop(str, mtopConfig);
                        mtopConfig.mtopInstance = mtop2;
                        map.put(str, mtop2);
                        channelLazyConfig(context, mtop2);
                        mtop = mtop2;
                    }
                } finally {
                }
            }
        }
        if (!mtop.isInit) {
            mtop.init(context, str2);
        }
        return mtop;
    }

    private Mtop(String str, int i, @NonNull MtopConfig mtopConfig) {
        this.prefetchBuilderMap = new ConcurrentHashMap();
        this.lastPrefetchResponseTime = System.currentTimeMillis();
        this.isInit = false;
        this.isInited = false;
        this.isSignDegradeInited = false;
        this.initLock = new byte[0];
        this.signDegradeInitLock = new byte[0];
        this.launchOptLock = new byte[0];
        this.isLaunchFirstFrame = false;
        this.instanceId = str;
        this.mtopConfig = mtopConfig;
        this.type = i;
        IMtopInitTask mtopInitTask = MtopInitTaskFactory.getMtopInitTask(str, i);
        this.initTask = mtopInitTask;
        if (mtopInitTask == null) {
            throw new RuntimeException("IMtopInitTask is null,instanceId=" + str);
        }
        try {
            String str2 = SceneIdentifier.TAG;
            int i2 = ABTestCenter.$r8$clinit;
            mIsFullTrackValid = true;
        } catch (Throwable unused) {
            mIsFullTrackValid = false;
        }
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i) {
        if (!StringUtils.isNotBlank(str)) {
            str = "INNER";
        }
        Map<String, Mtop> map = instanceMap;
        Mtop mtop = map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = map.get(str);
                    if (mtop == null) {
                        MtopConfig mtopConfig = MtopSetting.mtopConfigMap.get(str);
                        if (mtopConfig == null) {
                            mtopConfig = new MtopConfig(str);
                        }
                        Mtop mtop2 = new Mtop(str, i, mtopConfig);
                        mtopConfig.mtopInstance = mtop2;
                        map.put(str, mtop2);
                        channelLazyConfig(context, mtop2);
                        mtop = mtop2;
                    }
                } finally {
                }
            }
        }
        if (!mtop.isInit) {
            mtop.init(context, str2);
        }
        return mtop;
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i, MtopConfig mtopConfig) {
        if (!StringUtils.isNotBlank(str)) {
            str = "INNER";
        }
        Map<String, Mtop> map = instanceMap;
        Mtop mtop = map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = map.get(str);
                    if (mtop == null) {
                        MtopConfig mtopConfig2 = MtopSetting.mtopConfigMap.get(str);
                        if (mtopConfig2 != null) {
                            mtopConfig = mtopConfig2;
                        } else if (mtopConfig == null) {
                            mtopConfig = new MtopConfig(str);
                        }
                        mtop = new Mtop(str, i, mtopConfig);
                        mtopConfig.mtopInstance = mtop;
                        map.put(str, mtop);
                        channelLazyConfig(context, mtop);
                    }
                } finally {
                }
            }
        }
        if (!mtop.isInit) {
            mtop.init(context, str2);
        }
        return mtop;
    }

    @Nullable
    public static Mtop getInstance(String str) {
        return getMtopInstance(str);
    }

    @Deprecated
    public static Mtop getMtopInstance(String str) {
        if (!StringUtils.isNotBlank(str)) {
            str = "INNER";
        }
        return instanceMap.get(str);
    }

    @Nullable
    public static Mtop getInstanceWithAccountSite(String str) {
        String instanceId = MtopAccountSiteUtils.getInstanceId(str);
        if (StringUtils.isBlank(instanceId)) {
            return null;
        }
        return getMtopInstance(instanceId);
    }

    public int getType() {
        return this.type;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public MtopConfig getMtopConfig() {
        return this.mtopConfig;
    }

    private synchronized void init(Context context, String str) {
        if (this.isInit) {
            return;
        }
        if (context == null) {
            TBSdkLog.m86610e(TAG, this.instanceId + " [init] The Parameter context can not be null.");
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, this.instanceId + " [init] context=" + context + ", ttid=" + str);
        }
        this.mtopConfig.context = context.getApplicationContext();
        if (StringUtils.isNotBlank(str)) {
            this.mtopConfig.ttid = str;
        }
        MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.intf.Mtop.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis;
                try {
                    synchronized (Mtop.this.initLock) {
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            Mtop.this.executeCoreTask();
                            Mtop mtop = Mtop.this;
                            mtop.checkLaunchFirstFrame(mtop.mtopConfig.context);
                            Mtop mtop2 = Mtop.this;
                            IMtopInitTask iMtopInitTask = mtop2.initTask;
                            if (iMtopInitTask instanceof IExtendMtopInitTask) {
                                ((IExtendMtopInitTask) iMtopInitTask).executeSignTask(mtop2.mtopConfig);
                            }
                            MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.intf.Mtop.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Mtop mtop3 = Mtop.this;
                                        mtop3.initTask.executeExtraTask(mtop3.mtopConfig);
                                    } catch (Throwable th) {
                                        TBSdkLog.m86613e(Mtop.TAG, Mtop.this.instanceId + " [init] executeExtraTask error.", th);
                                    }
                                }
                            });
                            TBSdkLog.m86614i(Mtop.TAG, Mtop.this.instanceId + " [init]do executeAllTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            Mtop.this.isInited = true;
                            Mtop.this.initLock.notifyAll();
                        } catch (Throwable th) {
                            TBSdkLog.m86614i(Mtop.TAG, Mtop.this.instanceId + " [init]do executeAllTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            Mtop.this.isInited = true;
                            Mtop.this.initLock.notifyAll();
                            throw th;
                        } finally {
                        }
                    }
                } catch (Exception e) {
                    TBSdkLog.m86613e(Mtop.TAG, Mtop.this.instanceId + " [init] executeCoreTask error.", e);
                }
            }
        });
        this.isInit = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeCoreTask() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            synchronized (this.signDegradeInitLock) {
                try {
                    try {
                        updateAppKeyIndex();
                        this.initTask.executeCoreTask(this.mtopConfig);
                    } finally {
                        TBSdkLog.m86614i(TAG, this.instanceId + " [init]do executeCoreTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        this.isSignDegradeInited = true;
                        this.signDegradeInitLock.notifyAll();
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, this.instanceId + " [init]do executeCoreTask " + th.getMessage());
        }
    }

    public void unInit() {
        this.isInited = false;
        this.isInit = false;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, this.instanceId + "[unInit] MTOPSDK unInit called");
        }
    }

    public void updateAppKeyIndex() {
        EnvModeEnum envModeEnum = this.mtopConfig.envMode;
        if (envModeEnum == null) {
            return;
        }
        int i = C254753.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
        if (i == 1 || i == 2) {
            MtopConfig mtopConfig = this.mtopConfig;
            mtopConfig.appKeyIndex = mtopConfig.onlineAppKeyIndex;
        } else if (i == 3 || i == 4) {
            MtopConfig mtopConfig2 = this.mtopConfig;
            mtopConfig2.appKeyIndex = mtopConfig2.dailyAppkeyIndex;
        }
    }

    /* JADX INFO: renamed from: mtopsdk.mtop.intf.Mtop$3 */
    public static /* synthetic */ class C254753 {
        static final /* synthetic */ int[] $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Mtop switchEnvMode(final EnvModeEnum envModeEnum) {
        if (envModeEnum != null) {
            MtopConfig mtopConfig = this.mtopConfig;
            if (mtopConfig.envMode != envModeEnum) {
                if (!MtopUtils.isApkDebug(mtopConfig.context) && !this.mtopConfig.isAllowSwitchEnv.compareAndSet(true, false)) {
                    TBSdkLog.m86610e(TAG, this.instanceId + " [switchEnvMode]release package can switch environment only once!");
                    return this;
                }
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, this.instanceId + " [switchEnvMode]MtopSDK switchEnvMode called.envMode=" + envModeEnum);
                }
                MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.intf.Mtop.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Mtop.this.checkMtopSDKInit();
                        if (Mtop.this.mtopConfig.envMode == envModeEnum) {
                            TBSdkLog.m86614i(Mtop.TAG, Mtop.this.instanceId + " [switchEnvMode] Current EnvMode matches target EnvMode,envMode=" + envModeEnum);
                            return;
                        }
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86614i(Mtop.TAG, Mtop.this.instanceId + " [switchEnvMode]MtopSDK switchEnvMode start");
                        }
                        Mtop mtop = Mtop.this;
                        mtop.mtopConfig.envMode = envModeEnum;
                        try {
                            mtop.updateAppKeyIndex();
                            if (EnvModeEnum.ONLINE == envModeEnum) {
                                TBSdkLog.setPrintLog(false);
                            }
                            Mtop mtop2 = Mtop.this;
                            mtop2.initTask.executeCoreTask(mtop2.mtopConfig);
                            Mtop mtop3 = Mtop.this;
                            IMtopInitTask iMtopInitTask = mtop3.initTask;
                            if (iMtopInitTask instanceof IExtendMtopInitTask) {
                                ((IExtendMtopInitTask) iMtopInitTask).executeSignTask(mtop3.mtopConfig);
                            }
                            Mtop mtop4 = Mtop.this;
                            mtop4.initTask.executeExtraTask(mtop4.mtopConfig);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86614i(Mtop.TAG, Mtop.this.instanceId + " [switchEnvMode]MtopSDK switchEnvMode end. envMode =" + envModeEnum);
                        }
                    }
                });
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: all -> 0x0033, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x000e, B:12:0x001a, B:18:0x0055, B:17:0x0036), top: B:23:0x000a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkMtopSDKInit() {
        if (this.isInited) {
            return this.isInited;
        }
        synchronized (this.initLock) {
            try {
            } catch (Exception e) {
                TBSdkLog.m86610e(TAG, this.instanceId + " [checkMtopSDKInit] wait Mtop initLock failed---" + e.toString());
            }
            if (!this.isInited) {
                this.initLock.wait(60000L);
                if (!this.isInited) {
                    TBSdkLog.m86610e(TAG, this.instanceId + " [checkMtopSDKInit]Didn't call Mtop.instance(...),please execute global init.");
                }
            }
        }
        return this.isInited;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[Catch: all -> 0x0032, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x000e, B:12:0x0019, B:18:0x0054, B:17:0x0035), top: B:23:0x000a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkMtopSDKSignDegradeInit() {
        if (this.isSignDegradeInited) {
            return this.isSignDegradeInited;
        }
        synchronized (this.signDegradeInitLock) {
            try {
            } catch (Exception e) {
                TBSdkLog.m86610e(TAG, this.instanceId + " [checkMtopSDKSignDegradeInit] wait Mtop signDegradeInitLock failed---" + e.toString());
            }
            if (!this.isSignDegradeInited) {
                this.signDegradeInitLock.wait(20000L);
                if (!this.isSignDegradeInited) {
                    TBSdkLog.m86610e(TAG, this.instanceId + " [checkMtopSDKSignDegradeInit]Didn't call Mtop.instance(...),please execute global init.");
                }
            }
        }
        return this.isSignDegradeInited;
    }

    public boolean isInited() {
        return this.isInited;
    }

    @Deprecated
    public Mtop registerSessionInfo(String str, @Deprecated String str2, String str3) {
        return registerMultiAccountSession(null, str, str3);
    }

    @Deprecated
    public static void setAppKeyIndex(int i, int i2) {
        MtopSetting.setAppKeyIndex(i, i2);
    }

    @Deprecated
    public static void setAppVersion(String str) {
        MtopSetting.setAppVersion(str);
    }

    @Deprecated
    public static void setSecurityAppKey(String str) {
        MtopSetting.setSecurityAppKey(str);
    }

    @Deprecated
    public static void setMtopDomain(String str, String str2, String str3) {
        MtopSetting.setMtopDomain(str, str2, str3);
    }

    public Mtop registerSessionInfo(String str, String str2) {
        return registerMultiAccountSession(null, str, str2);
    }

    public Mtop logout() {
        return logoutMultiAccountSession(null);
    }

    public Mtop registerMultiAccountSession(@Nullable String str, String str2, String str3) {
        String str4 = this.instanceId;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        String strConcatStr = StringUtils.concatStr(str4, str);
        XState.setValue(strConcatStr, "sid", str2);
        XState.setValue(strConcatStr, "uid", str3);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(strConcatStr);
            sb.append(" [registerSessionInfo]register sessionInfo succeed: sid=");
            sb.append(str2);
            sb.append(",uid=");
            sb.append(str3);
            TBSdkLog.m86610e(TAG, sb.toString());
        }
        NetworkPropertyService networkPropertyService = this.mtopConfig.networkPropertyService;
        if (networkPropertyService != null) {
            networkPropertyService.setUserId(str3);
        }
        return this;
    }

    public Mtop logoutMultiAccountSession(@Nullable String str) {
        String str2 = this.instanceId;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        String strConcatStr = StringUtils.concatStr(str2, str);
        XState.removeKey(strConcatStr, "sid");
        XState.removeKey(strConcatStr, "uid");
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append(strConcatStr);
            sb.append(" [logout] remove sessionInfo succeed.");
            TBSdkLog.m86614i(TAG, sb.toString());
        }
        NetworkPropertyService networkPropertyService = this.mtopConfig.networkPropertyService;
        if (networkPropertyService != null) {
            networkPropertyService.setUserId(null);
        }
        return this;
    }

    public Mtop registerTtid(String str) {
        if (str != null) {
            this.mtopConfig.ttid = str;
            XState.setValue(this.instanceId, "ttid", str);
            NetworkPropertyService networkPropertyService = this.mtopConfig.networkPropertyService;
            if (networkPropertyService != null) {
                networkPropertyService.setTtid(str);
            }
        }
        return this;
    }

    public Mtop registerUtdid(String str) {
        if (str != null) {
            this.mtopConfig.utdid = str;
            XState.setValue("utdid", str);
        }
        return this;
    }

    public Mtop registerDeviceId(String str) {
        if (str != null) {
            this.mtopConfig.deviceId = str;
            XState.setValue(this.instanceId, "deviceId", str);
        }
        return this;
    }

    @Deprecated
    public String getSid() {
        return getMultiAccountSid(null);
    }

    public String getMultiAccountSid(String str) {
        String str2 = this.instanceId;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        return XState.getValue(StringUtils.concatStr(str2, str), "sid");
    }

    @Deprecated
    public String getUserId() {
        return getMultiAccountUserId(null);
    }

    public String getMultiAccountUserId(String str) {
        String str2 = this.instanceId;
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        return XState.getValue(StringUtils.concatStr(str2, str), "uid");
    }

    public String getTtid() {
        String value = XState.getValue(this.instanceId, "ttid");
        if (TextUtils.isEmpty(value)) {
            TBSdkLog.m86610e(TAG, this.instanceId + " [getTtid] TTID is empty from XState");
            value = this.mtopConfig.ttid;
            if (!TextUtils.isEmpty(value)) {
                TBSdkLog.m86610e(TAG, this.instanceId + "[getTtid]restore to XState, ttid=" + value);
                XState.setValue(this.instanceId, "ttid", value);
            }
        }
        return value;
    }

    public String getDeviceId() {
        return XState.getValue(this.instanceId, "deviceId");
    }

    public String getUtdid() {
        return XState.getValue("utdid");
    }

    public Mtop setCoordinates(String str, String str2) {
        XState.setValue("lng", str);
        XState.setValue("lat", str2);
        return this;
    }

    public boolean removeCacheBlock(String str) {
        this.mtopConfig.getClass();
        return false;
    }

    public boolean unintallCacheBlock(String str) {
        this.mtopConfig.getClass();
        return false;
    }

    public boolean removeCacheItem(String str, String str2) {
        if (StringUtils.isBlank(str2)) {
            TBSdkLog.m86610e(TAG, "[removeCacheItem] remove CacheItem failed,invalid cacheKey=" + str2);
            return false;
        }
        this.mtopConfig.getClass();
        return false;
    }

    public Mtop logSwitch(boolean z) {
        TBSdkLog.setPrintLog(z);
        return this;
    }

    public MtopBuilder build(IMTOPDataObject iMTOPDataObject, String str) {
        return new MtopBuilder(this, iMTOPDataObject, str);
    }

    public MtopBuilder build(MtopRequest mtopRequest, String str) {
        return new MtopBuilder(this, mtopRequest, str);
    }

    @Deprecated
    public MtopBuilder build(Object obj, String str) {
        return new MtopBuilder(this, obj, str);
    }

    public Map<String, MtopBuilder> getPrefetchBuilderMap() {
        return this.prefetchBuilderMap;
    }

    public void addPrefetchBuilderToMap(@NonNull MtopBuilder mtopBuilder, String str) {
        if (this.prefetchBuilderMap.size() >= 50) {
            MtopPrefetch.cleanPrefetchCache(mtopBuilder.mtopInstance);
        }
        if (this.prefetchBuilderMap.size() >= 50) {
            MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_FULL, mtopBuilder.getMtopPrefetch(), mtopBuilder.getMtopContext(), null);
        }
        this.prefetchBuilderMap.put(str, mtopBuilder);
    }

    public void setLaunchFirstFrame() {
        if ("INNER".equals(this.instanceId)) {
            try {
                synchronized (this.launchOptLock) {
                    this.isLaunchFirstFrame = true;
                    this.launchOptLock.notifyAll();
                }
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, this.instanceId + " [init]do executeCoreTask " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkLaunchFirstFrame(Context context) {
        if (!"INNER".equals(this.instanceId) || !"com.taobao.taobao".equals(MtopUtils.getCurrentProcessName(context))) {
            return true;
        }
        if (this.isLaunchFirstFrame) {
            return this.isLaunchFirstFrame;
        }
        synchronized (this.launchOptLock) {
            try {
            } catch (Exception e) {
                TBSdkLog.m86610e(TAG, this.instanceId + " [checkFirstFrame] wait Mtop checkFirstFrame failed---" + e.toString());
            }
            if (!this.isLaunchFirstFrame) {
                TBSdkLog.m86610e(TAG, this.instanceId + " [checkLaunchFirstFrame]wait to first frame.");
                this.launchOptLock.wait(5000L);
                TBSdkLog.m86610e(TAG, this.instanceId + " [checkLaunchFirstFrame]isLaunchFirstFrame=" + this.isLaunchFirstFrame);
            }
        }
        return this.isLaunchFirstFrame;
    }
}
