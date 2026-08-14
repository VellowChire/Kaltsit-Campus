package com.tmall.campus.p1494im;

import android.content.Context;
import android.os.Build;
import com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener;
import com.alibaba.dingpaas.aim.AIMConvCreateSingleConvParam;
import com.alibaba.dingpaas.aim.AIMConvGetConvListener;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMModule;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.base.DPSAuthService;
import com.alibaba.dingpaas.base.DPSConnectionStatus;
import com.alibaba.dingpaas.base.DPSEngine;
import com.alibaba.dingpaas.base.DPSEngineStartListener;
import com.alibaba.dingpaas.base.DPSEnvType;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.dingpaas.base.DPSLogLevel;
import com.alibaba.dingpaas.base.DPSLogoutListener;
import com.alibaba.dingpaas.base.DPSManager;
import com.alibaba.dingpaas.base.DPSManagerCreateListener;
import com.alibaba.dingpaas.base.DPSMediaHost;
import com.alibaba.dingpaas.base.DPSMediaHostType;
import com.alibaba.dingpaas.base.DPSSettingService;
import com.alibaba.dingpaas.base.DPSUserId;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p115b.C4541e;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.UserCookieKV;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DingPaaS.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bO\u0010\u0007J\u0015\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ(\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\fH\u0086@¢\u0006\u0004\b \u0010!J0\u0010%\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b%\u0010&J0\u0010'\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b'\u0010&J*\u0010*\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u0004\u0018\u00010\b2\u0006\u0010-\u001a\u00020,H\u0086@¢\u0006\u0004\b.\u0010/J\"\u00102\u001a\u0004\u0018\u00010\b2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\fH\u0086@¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u00032\u0006\u00104\u001a\u00020\f2\u0006\u0010\u0002\u001a\u000205¢\u0006\u0004\b6\u00107JS\u0010=\u001a\u00020\u00032\u0006\u00104\u001a\u00020\f2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\f2(\b\u0002\u0010;\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u000109j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u0001`:2\u0006\u0010\u0002\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\u00032\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\fH\u0002¢\u0006\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, m86443d2 = {"Lcom/tmall/campus/im/DingPaaS;", "Lcom/alibaba/dingpaas/base/DPSEngineStartListener;", "listener", "", "initEngine", "(Lcom/alibaba/dingpaas/base/DPSEngineStartListener;)V", "onSuccess", "()V", "Lcom/alibaba/dingpaas/base/DPSError;", C4541e.f11120a, "onFailure", "(Lcom/alibaba/dingpaas/base/DPSError;)V", "", "userId", "Lcom/tmall/campus/im/IMLoginCallback;", "callback", "login", "(Ljava/lang/String;Lcom/tmall/campus/im/IMLoginCallback;)V", "Lcom/alibaba/dingpaas/aim/AIMConvService;", "getSessionConvService", "()Lcom/alibaba/dingpaas/aim/AIMConvService;", "Lcom/alibaba/dingpaas/aim/AIMMsgService;", "getMessageService", "()Lcom/alibaba/dingpaas/aim/AIMMsgService;", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conv", "text", "Lcom/tmall/campus/im/MessageSendResult;", "sendMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "type", "sendCustomTextMessage", "(ILcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localPath", "width", "height", "sendImageMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVideoMessage", "", "duration", "sendAudioMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "message", "resendMessage", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", InnoMain.INNO_KEY_CID, "mid", "recallMessage", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetUserId", "Lcom/alibaba/dingpaas/aim/AIMConvGetConvListener;", "getSingleSession", "(Ljava/lang/String;Lcom/alibaba/dingpaas/aim/AIMConvGetConvListener;)V", "bizType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extMap", "Lcom/alibaba/dingpaas/aim/AIMConvCreateSingleConvListener;", "createSingleSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lcom/alibaba/dingpaas/aim/AIMConvCreateSingleConvListener;)V", "Lcom/alibaba/dingpaas/base/DPSLogoutListener;", C5718ay.f21134b, "(Lcom/alibaba/dingpaas/base/DPSLogoutListener;)V", "Lcom/alibaba/dingpaas/base/DPSUserId;", "createDPSUserId", "(Ljava/lang/String;)Lcom/alibaba/dingpaas/base/DPSUserId;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "newDataPath", "migrateImDataPath", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isEngineStarted", "Z", "currentUserId", "Lcom/alibaba/dingpaas/base/DPSUserId;", "<init>", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDingPaaS.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DingPaaS.kt\ncom/tmall/campus/im/DingPaaS\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
public final class DingPaaS implements DPSEngineStartListener {

    @NotNull
    public static final DingPaaS INSTANCE = new DingPaaS();

    @Nullable
    public static volatile DPSUserId currentUserId;
    public static volatile boolean isEngineStarted;

    /* JADX INFO: renamed from: com.tmall.campus.im.DingPaaS$sendAudioMessage$1 */
    /* JADX INFO: compiled from: DingPaaS.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.DingPaaS", m86453f = "DingPaaS.kt", m86454i = {}, m86455l = {201}, m86456m = "sendAudioMessage", m86457n = {}, m86458s = {})
    public static final class C223311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223311(Continuation<? super C223311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DingPaaS.this.sendAudioMessage(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.im.DingPaaS$sendCustomTextMessage$1 */
    /* JADX INFO: compiled from: DingPaaS.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.DingPaaS", m86453f = "DingPaaS.kt", m86454i = {}, m86455l = {180}, m86456m = "sendCustomTextMessage", m86457n = {}, m86458s = {})
    public static final class C223321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223321(Continuation<? super C223321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DingPaaS.this.sendCustomTextMessage(0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.im.DingPaaS$sendImageMessage$1 */
    /* JADX INFO: compiled from: DingPaaS.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.DingPaaS", m86453f = "DingPaaS.kt", m86454i = {}, m86455l = {187}, m86456m = "sendImageMessage", m86457n = {}, m86458s = {})
    public static final class C223331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223331(Continuation<? super C223331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DingPaaS.this.sendImageMessage(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.im.DingPaaS$sendMessage$1 */
    /* JADX INFO: compiled from: DingPaaS.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.DingPaaS", m86453f = "DingPaaS.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "sendMessage", m86457n = {}, m86458s = {})
    public static final class C223341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223341(Continuation<? super C223341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DingPaaS.this.sendMessage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.im.DingPaaS$sendVideoMessage$1 */
    /* JADX INFO: compiled from: DingPaaS.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.im.DingPaaS", m86453f = "DingPaaS.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY}, m86456m = "sendVideoMessage", m86457n = {}, m86458s = {})
    public static final class C223351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223351(Continuation<? super C223351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DingPaaS.this.sendVideoMessage(null, null, 0, 0, this);
        }
    }

    public final void initEngine(@NotNull final DPSEngineStartListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (isEngineStarted) {
            return;
        }
        DPSEngine dPSEngineCreateDPSEngine = DPSEngine.createDPSEngine();
        DPSSettingService settingService = dPSEngineCreateDPSEngine.getSettingService();
        Context appContext = AppInfo.getAppContext();
        StringBuilder sb = new StringBuilder();
        File externalFilesDir = appContext.getExternalFilesDir(null);
        sb.append(externalFilesDir != null ? externalFilesDir.getPath() : null);
        sb.append("/im");
        String string = sb.toString();
        migrateImDataPath(appContext, string);
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        settingService.setDataPath(string);
        AppInfo appInfo = AppInfo.INSTANCE;
        String appName = appInfo.getAppName();
        String utdid = appInfo.getUtdid();
        settingService.setAppID("tmall-campus");
        settingService.setAppKey("9b7d3ecf78817e06895a160ce3888dbd");
        settingService.setAppName(appName);
        settingService.setAppVersion(appInfo.getAppVersionName());
        settingService.setDeviceId(utdid);
        settingService.setDeviceName(Build.MODEL);
        settingService.setDeviceType(Build.BRAND);
        settingService.setDeviceLocale(Locale.getDefault().getLanguage());
        settingService.setOSName(MUSConfig.ANDROID);
        settingService.setOSVersion(Build.VERSION.RELEASE);
        int env = appInfo.getEnv();
        if (env == 0) {
            settingService.setEnvType(DPSEnvType.ENV_TYPE_ONLINE);
            IMSettings iMSettings = IMSettings.INSTANCE;
            settingService.setLonglinkServerAddress(iMSettings.getLongLinkAddress());
            settingService.setFileUploadServerAddress(iMSettings.getFileUploadService());
            DPSMediaHost dPSMediaHost = new DPSMediaHost();
            dPSMediaHost.host = iMSettings.getMediaHost();
            dPSMediaHost.type = DPSMediaHostType.MEDIA_HOST_TYPE_AUTH;
            settingService.setMediaHost(CollectionsKt__CollectionsKt.arrayListOf(dPSMediaHost));
        } else if (env == 1) {
            settingService.setEnvType(DPSEnvType.ENV_TYPE_PRE_RELEASE);
            settingService.setLonglinkServerAddress("https://pre-panama-long.dingtalk.com:443");
            settingService.setFileUploadServerAddress("https://lws-short-pre-impaas.dingtalk.com");
            settingService.setDisableSslVerify(true);
            DPSMediaHost dPSMediaHost2 = new DPSMediaHost();
            dPSMediaHost2.host = "https://pre-down-impaas.dingtalk.com";
            dPSMediaHost2.type = DPSMediaHostType.MEDIA_HOST_TYPE_AUTH;
            settingService.setMediaHost(CollectionsKt__CollectionsKt.arrayListOf(dPSMediaHost2));
        } else {
            settingService.setEnvType(DPSEnvType.ENV_TYPE_DAILY);
        }
        dPSEngineCreateDPSEngine.registerModule(AIMModule.getModuleInfo());
        settingService.setAuthTokenCallback(new AuthTokenProvider());
        DPSEngine.setLogHandler(DPSLogLevel.DPS_LOG_LEVEL_DEBUG, IMLogger.INSTANCE);
        dPSEngineCreateDPSEngine.start(new DPSEngineStartListener() { // from class: com.tmall.campus.im.DingPaaS.initEngine.1
            @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
            public void onSuccess() {
                DingPaaS.INSTANCE.onSuccess();
                listener.onSuccess();
            }

            @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
            public void onFailure(@Nullable DPSError error) {
                DingPaaS.INSTANCE.onFailure(error);
                listener.onFailure(error);
            }
        });
        IMTracker.INSTANCE.track(10, true, "init start");
    }

    @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
    public void onSuccess() {
        isEngineStarted = true;
        Logger.d$default(Logger.INSTANCE, "IMLogger", "start engine success", null, 4, null);
        IMTracker.INSTANCE.track(10, true, "init success");
    }

    @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
    public void onFailure(@Nullable DPSError e) {
        isEngineStarted = false;
        Logger.e$default(Logger.INSTANCE, "IMLogger", "start engine failed: " + JSON.toJSONString(e), null, 4, null);
        IMTracker.INSTANCE.track(10, false, "init failed: " + JSON.toJSONString(e));
    }

    public final DPSUserId createDPSUserId(String userId) {
        return new DPSUserId(userId, "tmall-campus");
    }

    public final void login(@NotNull final String userId, @Nullable final IMLoginCallback callback) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (isEngineStarted) {
            DPSEngine dPSEngine = DPSEngine.getDPSEngine();
            Intrinsics.checkNotNullExpressionValue(dPSEngine, "getDPSEngine(...)");
            DPSUserId dPSUserIdCreateDPSUserId = createDPSUserId(userId);
            currentUserId = dPSUserIdCreateDPSUserId;
            dPSEngine.createDPSManager(dPSUserIdCreateDPSUserId, new HashMap<>(), new DPSManagerCreateListener() { // from class: com.tmall.campus.im.DingPaaS.login.1
                @Override // com.alibaba.dingpaas.base.DPSManagerCreateListener
                public void onSuccess(@Nullable DPSManager manager) {
                    DPSAuthService authService = manager != null ? manager.getAuthService() : null;
                    if (authService != null) {
                        final IMLoginCallback iMLoginCallback = callback;
                        final String str = userId;
                        authService.addListener(new SimpleDPSAuthListener() { // from class: com.tmall.campus.im.DingPaaS$login$1$onSuccess$1
                            @Override // com.tmall.campus.p1494im.SimpleDPSAuthListener, com.alibaba.dingpaas.base.DPSAuthListener
                            public void onConnectionStatusChanged(@NotNull DPSConnectionStatus dpsConnectionStatus) {
                                Intrinsics.checkNotNullParameter(dpsConnectionStatus, "dpsConnectionStatus");
                                super.onConnectionStatusChanged(dpsConnectionStatus);
                                IMTracker iMTracker = IMTracker.INSTANCE;
                                String jSONString = JSON.toJSONString(dpsConnectionStatus);
                                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                                iMTracker.track(11, true, jSONString);
                                IMLogger.INSTANCE.m78656d("onConnectionStatusChanged: " + dpsConnectionStatus);
                            }

                            @Override // com.tmall.campus.p1494im.SimpleDPSAuthListener, com.alibaba.dingpaas.base.DPSAuthListener
                            public void onLocalLogin() {
                                super.onLocalLogin();
                                IMLoginCallback iMLoginCallback2 = iMLoginCallback;
                                if (iMLoginCallback2 != null) {
                                    iMLoginCallback2.authSuccess();
                                }
                            }

                            @Override // com.tmall.campus.p1494im.SimpleDPSAuthListener, com.alibaba.dingpaas.base.DPSAuthListener
                            public void onMainServerCookieRefresh(@NotNull String s) {
                                Intrinsics.checkNotNullParameter(s, "s");
                                super.onMainServerCookieRefresh(s);
                                UserCookieKV.INSTANCE.putCookie(s, str);
                                IMTracker.INSTANCE.track(12, true, s);
                            }

                            @Override // com.tmall.campus.p1494im.SimpleDPSAuthListener, com.alibaba.dingpaas.base.DPSAuthListener
                            public void onKickout(@NotNull String s) {
                                Intrinsics.checkNotNullParameter(s, "s");
                                super.onKickout(s);
                                IMLoginCallback iMLoginCallback2 = iMLoginCallback;
                                if (iMLoginCallback2 != null) {
                                    iMLoginCallback2.kickout(s);
                                }
                            }
                        });
                    }
                    if (authService != null) {
                        authService.login();
                    }
                }

                @Override // com.alibaba.dingpaas.base.DPSManagerCreateListener
                public void onFailure(@Nullable DPSError error) {
                    IMLoginCallback iMLoginCallback = callback;
                    if (iMLoginCallback != null) {
                        iMLoginCallback.authFail(error);
                    }
                    IMTracker iMTracker = IMTracker.INSTANCE;
                    String jSONString = JSON.toJSONString(error);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    iMTracker.track(11, false, jSONString);
                }
            });
        }
    }

    @Nullable
    public final AIMConvService getSessionConvService() {
        AIMModule moduleInstance;
        if (currentUserId == null || (moduleInstance = AIMModule.getModuleInstance(currentUserId)) == null) {
            return null;
        }
        return moduleInstance.getConvService();
    }

    @Nullable
    public final AIMMsgService getMessageService() {
        AIMModule moduleInstance;
        if (currentUserId == null || (moduleInstance = AIMModule.getModuleInstance(currentUserId)) == null) {
            return null;
        }
        return moduleInstance.getMsgService();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull Continuation<? super MessageSendResult> continuation) {
        C223341 c223341;
        if (continuation instanceof C223341) {
            c223341 = (C223341) continuation;
            int i = c223341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223341.label = i - Integer.MIN_VALUE;
            } else {
                c223341 = new C223341(continuation);
            }
        }
        Object objSendMessage = c223341.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSendMessage);
            DPSUserId dPSUserId = currentUserId;
            if (dPSUserId != null) {
                IMMessageSender iMMessageSender = new IMMessageSender(dPSUserId);
                c223341.label = 1;
                objSendMessage = iMMessageSender.sendMessage(aIMConversation, str, c223341);
                if (objSendMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new MessageSendResult(null, null, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSendMessage);
        MessageSendResult messageSendResult = (MessageSendResult) objSendMessage;
        if (messageSendResult != null) {
            return messageSendResult;
        }
        return new MessageSendResult(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendCustomTextMessage(int i, @NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull Continuation<? super MessageSendResult> continuation) {
        C223321 c223321;
        if (continuation instanceof C223321) {
            c223321 = (C223321) continuation;
            int i2 = c223321.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c223321.label = i2 - Integer.MIN_VALUE;
            } else {
                c223321 = new C223321(continuation);
            }
        }
        Object objSendCustomTextMessage = c223321.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c223321.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objSendCustomTextMessage);
            DPSUserId dPSUserId = currentUserId;
            if (dPSUserId != null) {
                IMMessageSender iMMessageSender = new IMMessageSender(dPSUserId);
                c223321.label = 1;
                objSendCustomTextMessage = iMMessageSender.sendCustomTextMessage(i, aIMConversation, str, c223321);
                if (objSendCustomTextMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new MessageSendResult(null, null, null);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSendCustomTextMessage);
        MessageSendResult messageSendResult = (MessageSendResult) objSendCustomTextMessage;
        if (messageSendResult != null) {
            return messageSendResult;
        }
        return new MessageSendResult(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendImageMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, int i, int i2, @NotNull Continuation<? super MessageSendResult> continuation) {
        C223331 c223331;
        if (continuation instanceof C223331) {
            c223331 = (C223331) continuation;
            int i3 = c223331.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c223331.label = i3 - Integer.MIN_VALUE;
            } else {
                c223331 = new C223331(continuation);
            }
        }
        C223331 c2233312 = c223331;
        Object objSendImageMessage = c2233312.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c2233312.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objSendImageMessage);
            DPSUserId dPSUserId = currentUserId;
            if (dPSUserId != null) {
                IMMessageSender iMMessageSender = new IMMessageSender(dPSUserId);
                c2233312.label = 1;
                objSendImageMessage = iMMessageSender.sendImageMessage(aIMConversation, str, i, i2, c2233312);
                if (objSendImageMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new MessageSendResult(null, null, null);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSendImageMessage);
        MessageSendResult messageSendResult = (MessageSendResult) objSendImageMessage;
        if (messageSendResult != null) {
            return messageSendResult;
        }
        return new MessageSendResult(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendVideoMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, int i, int i2, @NotNull Continuation<? super MessageSendResult> continuation) {
        C223351 c223351;
        if (continuation instanceof C223351) {
            c223351 = (C223351) continuation;
            int i3 = c223351.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c223351.label = i3 - Integer.MIN_VALUE;
            } else {
                c223351 = new C223351(continuation);
            }
        }
        C223351 c2233512 = c223351;
        Object objSendVideoMessage = c2233512.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c2233512.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objSendVideoMessage);
            DPSUserId dPSUserId = currentUserId;
            if (dPSUserId != null) {
                IMMessageSender iMMessageSender = new IMMessageSender(dPSUserId);
                c2233512.label = 1;
                objSendVideoMessage = iMMessageSender.sendVideoMessage(aIMConversation, str, i, i2, c2233512);
                if (objSendVideoMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new MessageSendResult(null, null, null);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSendVideoMessage);
        MessageSendResult messageSendResult = (MessageSendResult) objSendVideoMessage;
        if (messageSendResult != null) {
            return messageSendResult;
        }
        return new MessageSendResult(null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendAudioMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, long j, @NotNull Continuation<? super MessageSendResult> continuation) {
        C223311 c223311;
        if (continuation instanceof C223311) {
            c223311 = (C223311) continuation;
            int i = c223311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223311.label = i - Integer.MIN_VALUE;
            } else {
                c223311 = new C223311(continuation);
            }
        }
        C223311 c2233112 = c223311;
        Object objSendAudioMessage = c2233112.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2233112.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSendAudioMessage);
            DPSUserId dPSUserId = currentUserId;
            if (dPSUserId != null) {
                IMMessageSender iMMessageSender = new IMMessageSender(dPSUserId);
                c2233112.label = 1;
                objSendAudioMessage = iMMessageSender.sendAudioMessage(aIMConversation, str, j, c2233112);
                if (objSendAudioMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new MessageSendResult(null, null, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSendAudioMessage);
        MessageSendResult messageSendResult = (MessageSendResult) objSendAudioMessage;
        if (messageSendResult != null) {
            return messageSendResult;
        }
        return new MessageSendResult(null, null, null);
    }

    @Nullable
    public final Object resendMessage(@NotNull AIMMessage aIMMessage, @NotNull Continuation<? super DPSError> continuation) {
        DPSUserId dPSUserId = currentUserId;
        if (dPSUserId == null) {
            return null;
        }
        Object objResend = new IMMessageSender(dPSUserId).resend(aIMMessage, continuation);
        return objResend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objResend : (DPSError) objResend;
    }

    @Nullable
    public final Object recallMessage(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super DPSError> continuation) {
        DPSUserId dPSUserId = currentUserId;
        if (dPSUserId == null) {
            return null;
        }
        Object objRecall = new IMMessageSender(dPSUserId).recall(str, str2, continuation);
        return objRecall == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRecall : (DPSError) objRecall;
    }

    public final void getSingleSession(@NotNull String targetUserId, @NotNull AIMConvGetConvListener listener) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AIMConvService sessionConvService = getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.getSingleConversationsWithUserIds(CollectionsKt__CollectionsKt.arrayListOf(createDPSUserId(targetUserId)), listener);
    }

    public final void createSingleSession(@NotNull String targetUserId, @Nullable String bizType, @Nullable HashMap<String, String> extMap, @NotNull AIMConvCreateSingleConvListener listener) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AIMModule moduleInstance = AIMModule.getModuleInstance(currentUserId);
        if (moduleInstance == null) {
            return;
        }
        ArrayList<DPSUserId> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(createDPSUserId(targetUserId), currentUserId);
        AIMConvCreateSingleConvParam aIMConvCreateSingleConvParam = new AIMConvCreateSingleConvParam();
        aIMConvCreateSingleConvParam.uids = arrayListArrayListOf;
        aIMConvCreateSingleConvParam.bizType = bizType;
        aIMConvCreateSingleConvParam.ext = extMap;
        AIMConvService convService = moduleInstance.getConvService();
        if (convService != null) {
            convService.createSingleConversation(aIMConvCreateSingleConvParam, listener, new HashMap<>());
        }
    }

    public final void logout(@NotNull DPSLogoutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (currentUserId == null) {
            return;
        }
        DPSManager dPSManager = DPSEngine.getDPSEngine().getDPSManager(currentUserId);
        DPSAuthService authService = dPSManager != null ? dPSManager.getAuthService() : null;
        if (authService != null) {
            authService.logout(listener);
        }
        currentUserId = null;
    }

    public final void migrateImDataPath(Context context, String newDataPath) {
        String path;
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null || (path = externalCacheDir.getPath()) == null) {
                return;
            }
            String str = path + "/im";
            if (str == null) {
                return;
            }
            File file = new File(str);
            File file2 = new File(newDataPath);
            if (file.exists() && file.isDirectory() && !file2.exists()) {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                boolean zRenameTo = file.renameTo(file2);
                Logger.d$default(Logger.INSTANCE, "IMLogger", "migrate IM data from cache to files: " + zRenameTo, null, 4, null);
                IMTracker.INSTANCE.track(10, zRenameTo, "migrate data: " + zRenameTo);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "IMLogger", "migrate IM data failed: " + e.getMessage(), null, 4, null);
        }
    }

    static {
        System.loadLibrary("dmojo_support");
        System.loadLibrary("sqlite3");
        System.loadLibrary("openssl");
        System.loadLibrary("gaea");
        System.loadLibrary("dps");
        System.loadLibrary("aim");
    }
}
