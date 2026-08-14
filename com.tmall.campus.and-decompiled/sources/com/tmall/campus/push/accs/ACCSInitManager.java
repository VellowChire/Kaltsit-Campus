package com.tmall.campus.push.accs;

import android.content.Context;
import anetwork.channel.http.NetworkSdkSetting;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.taobao.android.tlog.message.TLogMessage;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.tao.log.TLogInitializer;
import com.tmall.campus.push.agoo.AgooTracker;
import com.tmall.campus.push.agoo.CampusAgooService;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;
import org.android.agoo.assist.AssistCallback;
import org.android.agoo.assist.AssistManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ACCSInitManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0005*\u0002\u0016\u0019\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0004R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/push/accs/ACCSInitManager;", "", "", "initACCS", "()V", "initAgooAssist", "initTLogMessage", "initAgoo", "Lcom/taobao/accs/ACCSClient;", "accsClient", "bindApp", "(Lcom/taobao/accs/ACCSClient;)V", "bindUser", "registerAgoo", "retryRegisterAgoo", "setUserAlias", "", "", "serviceMap", "Ljava/util/Map;", "TAG", "Ljava/lang/String;", "com/tmall/campus/push/accs/ACCSInitManager$iAppReceiver$1", "iAppReceiver", "Lcom/tmall/campus/push/accs/ACCSInitManager$iAppReceiver$1;", "com/tmall/campus/push/accs/ACCSInitManager$callback$1", "callback", "Lcom/tmall/campus/push/accs/ACCSInitManager$callback$1;", "<init>", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ACCSInitManager {

    @NotNull
    public static final ACCSInitManager INSTANCE = new ACCSInitManager();

    @NotNull
    public static final Map<String, String> serviceMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("orange", "com.taobao.orange.accssupport.OrangeAccsService"), TuplesKt.m86450to(GlobalClientInfo.AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService"));

    @NotNull
    public static final String TAG = "ACCSInitManager" + AppInfo.INSTANCE.getCurrentProcessName();

    @NotNull
    public static final ACCSInitManager$iAppReceiver$1 iAppReceiver = new IAppReceiver() { // from class: com.tmall.campus.push.accs.ACCSInitManager$iAppReceiver$1
        @Override // com.taobao.accs.IAppReceiver
        public void onData(@Nullable String userId, @Nullable String dataId, @Nullable byte[] data) {
            AgooTracker.INSTANCE.reportInit("onData: userId: " + userId + ", dataId: " + dataId + ", data: " + data);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindApp(int errorCode) {
            AgooTracker.INSTANCE.reportInit("onBindApp errorCode: " + errorCode);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindApp(int errorCode) {
            AgooTracker.INSTANCE.reportInit("onUnbindApp errorCode: " + errorCode);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindUser(@Nullable String userId, int errorCode) {
            AgooTracker.INSTANCE.reportInit("onBindUser userId: " + userId + ", errorCode: " + errorCode);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindUser(int errorCode) {
            AgooTracker.INSTANCE.reportInit("onUnbindUser errorCode: " + errorCode);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onSendData(@Nullable String dataId, int errorCode) {
            AgooTracker.INSTANCE.reportInit("onSendData dataId: " + dataId + ", errorCode: " + errorCode);
        }

        @Override // com.taobao.accs.IAppReceiver
        @NotNull
        public String getService(@Nullable String serviceId) {
            String str;
            return (serviceId == null || (str = (String) ACCSInitManager.serviceMap.get(serviceId)) == null) ? "" : str;
        }

        @Override // com.taobao.accs.IAppReceiver
        @NotNull
        public Map<String, String> getAllServices() {
            return ACCSInitManager.serviceMap;
        }
    };

    @NotNull
    public static final ACCSInitManager$callback$1 callback = new IRegister() { // from class: com.tmall.campus.push.accs.ACCSInitManager$callback$1
        @Override // com.taobao.agoo.IRegister
        public void onSuccess(@Nullable String deviceToken) {
            AgooTracker.INSTANCE.reportInit("register agoo success");
            ACCSInitManager.INSTANCE.setUserAlias();
        }

        @Override // com.taobao.agoo.IRegister, com.taobao.agoo.ICallback
        public void onFailure(@Nullable String errCode, @Nullable String errDesc) {
            AgooTracker.INSTANCE.reportInit("register agoo failed", "errorCode: " + errCode + ", errorDesc: " + errDesc);
            ACCSInitManager.INSTANCE.retryRegisterAgoo();
        }
    };

    public final void initACCS() throws AccsException {
        NetworkSdkSetting.init(AppInfo.getAppContext());
        Context appContext = AppInfo.getAppContext();
        AppInfo appInfo = AppInfo.INSTANCE;
        ACCSClient.setEnvironment(appContext, appInfo.getEnv());
        TaobaoRegister.setEnv(AppInfo.getAppContext(), appInfo.getEnv());
        if (appInfo.isDebug()) {
            ALog.setUseTlog(true);
        }
        AgooTracker.INSTANCE.reportInit("init ACCS start");
        ACCSClient.init(AppInfo.getAppContext(), new AccsClientConfig.Builder().setAppKey(appInfo.getAppKey()).setConfigEnv(appInfo.getEnv() == 0 ? 0 : 1).setTag("default").build());
        final ACCSClient accsClient = ACCSClient.getAccsClient("default");
        if (accsClient != null) {
            accsClient.registerConnectStateListener(new AccsConnectStateListener() { // from class: com.tmall.campus.push.accs.ACCSInitManager.initACCS.1
                @Override // com.taobao.accs.base.AccsConnectStateListener
                public void onDisconnected(@Nullable TaoBaseService.ConnectInfo connectInfo) {
                }

                @Override // com.taobao.accs.base.AccsConnectStateListener
                public void onConnected(@Nullable TaoBaseService.ConnectInfo connectInfo) {
                    if (OrangeAdapter.isRegIdSwitchEnableAndValid(AppInfo.getAppContext())) {
                        ACCSInitManager aCCSInitManager = ACCSInitManager.INSTANCE;
                        ACCSClient accsClient2 = accsClient;
                        Intrinsics.checkNotNullExpressionValue(accsClient2, "$accsClient");
                        aCCSInitManager.bindApp(accsClient2);
                    }
                }
            });
        }
        Intrinsics.checkNotNull(accsClient);
        bindApp(accsClient);
        bindUser(accsClient);
        initAgoo();
        initTLogMessage();
    }

    public final void initTLogMessage() {
        TLogInitializer.getInstance().setMessageSender(new TLogMessage());
    }

    public final void initAgooAssist() {
        AssistManager.init(AppInfo.getAppContext(), new AssistCallback() { // from class: com.tmall.campus.push.accs.ACCSInitManager.initAgooAssist.1
            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterFlyme(@Nullable Context context, @Nullable String mzAppId, @Nullable String mzAppKey) {
            }

            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterHonor(@Nullable Context context) {
            }

            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterHuawei(@Nullable Context context, @Nullable String hwAppId) {
            }

            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterOppo(@Nullable Context context, @Nullable String oppoAppKey, @Nullable String oppoAppSecret) {
            }

            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterVivo(@Nullable Context context) {
            }

            @Override // org.android.agoo.assist.AssistCallback
            public void onRegisterXiaomi(@Nullable Context context, @Nullable String xmAppId, @Nullable String xmAppKey) {
            }
        });
    }

    public final void initAgoo() {
        registerAgoo();
    }

    public final void bindApp(ACCSClient accsClient) {
        try {
            accsClient.bindApp(AppInfo.getTTID(), iAppReceiver);
        } catch (Exception e) {
            AgooTracker.INSTANCE.reportInit("bindApp failed", String.valueOf(e.getMessage()));
        }
    }

    public final void bindUser(final ACCSClient accsClient) {
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.push.accs.ACCSInitManager.bindUser.1

            /* JADX INFO: renamed from: com.tmall.campus.push.accs.ACCSInitManager$bindUser$1$WhenMappings */
            /* JADX INFO: compiled from: ACCSInitManager.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LoginAction.values().length];
                    try {
                        iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LoginAction.NOTIFY_H5_CANCEL_SITE_ACCOUNT_SUCCESS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[LoginAction.NOTIFY_LOGOUT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull LoginAction action, boolean z) {
                Intrinsics.checkNotNullParameter(action, "action");
                int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
                if (i == 1) {
                    accsClient.bindUser(UserCenter.INSTANCE.getUIDSync());
                } else if (i == 2 || i == 3) {
                    accsClient.unbindUser();
                }
            }
        });
    }

    public final void registerAgoo() {
        AgooTracker.INSTANCE.reportInit("register aggo");
        try {
            Context appContext = AppInfo.getAppContext();
            AppInfo appInfo = AppInfo.INSTANCE;
            TaobaoRegister.setEnv(appContext, appInfo.getEnv() == 0 ? 0 : 1);
            TaobaoRegister.setAccsConfigTag(AppInfo.getAppContext(), "default");
            TaobaoRegister.setAgooMsgReceiveService(CampusAgooService.class.getName());
            TaobaoRegister.register(AppInfo.getAppContext(), "default", appInfo.getAppKey(), null, AppInfo.getTTID(), callback);
        } catch (AccsException e) {
            AgooTracker.INSTANCE.reportInit("failed to init agoo", String.valueOf(e.getMessage()));
            retryRegisterAgoo();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.push.accs.ACCSInitManager$retryRegisterAgoo$1 */
    /* JADX INFO: compiled from: ACCSInitManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.push.accs.ACCSInitManager$retryRegisterAgoo$1", m86453f = "ACCSInitManager.kt", m86454i = {}, m86455l = {165}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227951(Continuation<? super C227951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227951(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(C3774b.f5560a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ACCSInitManager.INSTANCE.registerAgoo();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    public final void retryRegisterAgoo() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C227951(null), 3, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tmall.campus.push.accs.ACCSInitManager$setUserAlias$iCallback$1] */
    public final void setUserAlias() {
        final ?? r0 = new ICallback() { // from class: com.tmall.campus.push.accs.ACCSInitManager$setUserAlias$iCallback$1
            @Override // com.taobao.agoo.ICallback
            public void onSuccess() {
                AgooTracker.INSTANCE.reportInit("setAlias success");
            }

            @Override // com.taobao.agoo.ICallback
            public void onFailure(@Nullable String errCode, @Nullable String errDesc) {
                TaobaoRegister.setAlias(AppInfo.getAppContext(), UserCenter.INSTANCE.getUIDSync(), this);
                AgooTracker.INSTANCE.reportInit("setAlias failed", errCode + errDesc);
            }
        };
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.push.accs.ACCSInitManager.setUserAlias.1

            /* JADX INFO: renamed from: com.tmall.campus.push.accs.ACCSInitManager$setUserAlias$1$WhenMappings */
            /* JADX INFO: compiled from: ACCSInitManager.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LoginAction.values().length];
                    try {
                        iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LoginAction.NOTIFY_LOGOUT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull LoginAction action, boolean z) {
                Intrinsics.checkNotNullParameter(action, "action");
                int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
                if (i == 1) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(r0, null), 3, null);
                } else {
                    if (i != 2) {
                        return;
                    }
                    AgooTracker.INSTANCE.reportInit("user logout, removeAlias");
                    TaobaoRegister.removeAlias(AppInfo.getAppContext(), r0);
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.push.accs.ACCSInitManager$setUserAlias$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: ACCSInitManager.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.push.accs.ACCSInitManager$setUserAlias$1$1", m86453f = "ACCSInitManager.kt", m86454i = {}, m86455l = {192}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ ACCSInitManager$setUserAlias$iCallback$1 $iCallback;
                Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ACCSInitManager$setUserAlias$iCallback$1 aCCSInitManager$setUserAlias$iCallback$1, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$iCallback = aCCSInitManager$setUserAlias$iCallback$1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$iCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Context context;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Context appContext = AppInfo.getAppContext();
                        UserCenter userCenter = UserCenter.INSTANCE;
                        this.L$0 = appContext;
                        this.label = 1;
                        Object uid = userCenter.getUID(this);
                        if (uid == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        context = appContext;
                        obj = uid;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        context = (Context) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    TaobaoRegister.setAlias(context, (String) obj, this.$iCallback);
                    return Unit.INSTANCE;
                }
            }
        });
    }
}
