package com.tmall.campus.assistant.settings;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.settings.AITopicResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.CampusChangeEvent;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AITopicsProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b,\u0010\bJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\bR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0019\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AITopicsProvider;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "", "fetchLatest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/assistant/settings/AITopicResponse;", "loadRemote", "registerLifecycleListener", "()V", "init", "getTopicResponse", "()Lcom/tmall/campus/assistant/settings/AITopicResponse;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "registerCampusChange", "(Landroidx/lifecycle/LifecycleOwner;)V", "", "pageName", "", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "getTopicsByPage", "(Ljava/lang/String;)Ljava/util/List;", "refreshIfEmpty", "onBackground", "response", "cacheConfigs", "(Lcom/tmall/campus/assistant/settings/AITopicResponse;)V", "restoreConfigs", "registerLoginListener", "", "REFRESH_INTERVAL", "J", "Landroidx/lifecycle/MutableLiveData;", "_topicLiveData", "Landroidx/lifecycle/MutableLiveData;", "refreshInterval", "lastRefreshTime", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/LiveData;", "getTopicLiveData", "()Landroidx/lifecycle/LiveData;", "topicLiveData", "<init>", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAITopicsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AITopicsProvider.kt\ncom/tmall/campus/assistant/settings/AITopicsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public final class AITopicsProvider extends AppLifecycle.LifecycleCallback {

    @NotNull
    public static final AITopicsProvider INSTANCE = new AITopicsProvider();
    public static final long REFRESH_INTERVAL;

    @NotNull
    public static final MutableLiveData<AITopicResponse> _topicLiveData;
    public static long lastRefreshTime;
    public static final long refreshInterval;

    @NotNull
    public static final CoroutineScope scope;

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AITopicsProvider$fetchLatest$1 */
    /* JADX INFO: compiled from: AITopicsProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AITopicsProvider", m86453f = "AITopicsProvider.kt", m86454i = {0}, m86455l = {91}, m86456m = "fetchLatest", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C214211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C214211(Continuation<? super C214211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AITopicsProvider.this.fetchLatest(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AITopicsProvider$init$1 */
    /* JADX INFO: compiled from: AITopicsProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AITopicsProvider", m86453f = "AITopicsProvider.kt", m86454i = {0}, m86455l = {57}, m86456m = "init", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C214221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C214221(Continuation<? super C214221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AITopicsProvider.this.init(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AITopicsProvider$loadRemote$1 */
    /* JADX INFO: compiled from: AITopicsProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AITopicsProvider", m86453f = "AITopicsProvider.kt", m86454i = {}, m86455l = {98, 100}, m86456m = "loadRemote", m86457n = {}, m86458s = {})
    public static final class C214231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C214231(Continuation<? super C214231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AITopicsProvider.this.loadRemote(this);
        }
    }

    static {
        long longConfig = ConfigUtils.readLongConfig("ai_topic_refresh_interval", 600000L);
        REFRESH_INTERVAL = longConfig;
        _topicLiveData = new MutableLiveData<>();
        if (AppInfo.INSTANCE.isDebug()) {
            longConfig = 5000;
        }
        refreshInterval = longConfig;
        scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));
    }

    @NotNull
    public final LiveData<AITopicResponse> getTopicLiveData() {
        return _topicLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object init(@NotNull Continuation<? super Unit> continuation) {
        C214221 c214221;
        AITopicsProvider aITopicsProvider;
        if (continuation instanceof C214221) {
            c214221 = (C214221) continuation;
            int i = c214221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214221.label = i - Integer.MIN_VALUE;
            } else {
                c214221 = new C214221(continuation);
            }
        }
        Object obj = c214221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AITopicResponse aITopicResponseRestoreConfigs = restoreConfigs();
            if (aITopicResponseRestoreConfigs != null) {
                _topicLiveData.postValue(aITopicResponseRestoreConfigs);
            }
            c214221.L$0 = this;
            c214221.label = 1;
            if (fetchLatest(c214221) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aITopicsProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aITopicsProvider = (AITopicsProvider) c214221.L$0;
            ResultKt.throwOnFailure(obj);
        }
        aITopicsProvider.registerLoginListener();
        aITopicsProvider.registerLifecycleListener();
        return Unit.INSTANCE;
    }

    @Nullable
    public final AITopicResponse getTopicResponse() {
        return _topicLiveData.getValue();
    }

    public final void registerCampusChange(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusChangeEvent.class), lifecycleOwner, null, false, new Observer() { // from class: com.tmall.campus.assistant.settings.AITopicsProvider$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AITopicsProvider.registerCampusChange$lambda$1((CampusChangeEvent) obj);
            }
        }, 6, null);
    }

    public static final void registerCampusChange$lambda$1(CampusChangeEvent campusChangeEvent) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AITopicsProvider$registerCampusChange$1$1(null), 3, null);
    }

    @Nullable
    public final List<TopicInfo> getTopicsByPage(@NotNull String pageName) {
        AITopicResponse topicResponse;
        Map<String, AITopicResponse.TopicInfoList> sceneTopicMap;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            String pageScene = AISettingsProvider.INSTANCE.getPageScene(pageName);
            if (pageScene == null || (topicResponse = getTopicResponse()) == null || (sceneTopicMap = topicResponse.getSceneTopicMap()) == null) {
                return null;
            }
            return sceneTopicMap.get(pageScene);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AITopicsProvider$refreshIfEmpty$1 */
    /* JADX INFO: compiled from: AITopicsProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AITopicsProvider$refreshIfEmpty$1", m86453f = "AITopicsProvider.kt", m86454i = {}, m86455l = {87}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214251(Continuation<? super C214251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214251(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AITopicsProvider aITopicsProvider = AITopicsProvider.INSTANCE;
                this.label = 1;
                if (aITopicsProvider.fetchLatest(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void refreshIfEmpty() {
        if (getTopicResponse() != null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C214251(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchLatest(Continuation<? super Unit> continuation) {
        C214211 c214211;
        AITopicsProvider aITopicsProvider;
        if (continuation instanceof C214211) {
            c214211 = (C214211) continuation;
            int i = c214211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214211.label = i - Integer.MIN_VALUE;
            } else {
                c214211 = new C214211(continuation);
            }
        }
        Object objLoadRemote = c214211.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLoadRemote);
            c214211.L$0 = this;
            c214211.label = 1;
            objLoadRemote = loadRemote(c214211);
            if (objLoadRemote == coroutine_suspended) {
                return coroutine_suspended;
            }
            aITopicsProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aITopicsProvider = (AITopicsProvider) c214211.L$0;
            ResultKt.throwOnFailure(objLoadRemote);
        }
        AITopicResponse aITopicResponse = (AITopicResponse) objLoadRemote;
        if (aITopicResponse == null) {
            return Unit.INSTANCE;
        }
        aITopicsProvider.cacheConfigs(aITopicResponse);
        _topicLiveData.postValue(aITopicResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[Catch: Exception -> 0x0076, TRY_LEAVE, TryCatch #0 {Exception -> 0x0076, blocks: (B:12:0x0029, B:28:0x006b, B:30:0x006f, B:23:0x0050, B:25:0x0062), top: B:34:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadRemote(Continuation<? super AITopicResponse> continuation) {
        C214231 c214231;
        APICall<AITopicResponse> aPICallFetchCategoryTopics;
        BaseResponse baseResponse;
        if (continuation instanceof C214231) {
            c214231 = (C214231) continuation;
            int i = c214231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214231.label = i - Integer.MIN_VALUE;
            } else {
                c214231 = new C214231(continuation);
            }
        }
        Object objIsLogin = c214231.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214231.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objIsLogin);
                UserCenter userCenter = UserCenter.INSTANCE;
                c214231.label = 1;
                objIsLogin = userCenter.isLogin(c214231);
                if (objIsLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objIsLogin);
                    baseResponse = (BaseResponse) objIsLogin;
                    if (baseResponse == null) {
                        return (AITopicResponse) baseResponse.getData();
                    }
                    return null;
                }
                ResultKt.throwOnFailure(objIsLogin);
            }
            if (!((Boolean) objIsLogin).booleanValue() || (aPICallFetchCategoryTopics = ((AISettingsApiService) APICenter.get().create(AISettingsApiService.class)).fetchCategoryTopics()) == null) {
                return null;
            }
            c214231.label = 2;
            objIsLogin = MtopResponseExtensionsKt.executeImpl(aPICallFetchCategoryTopics, c214231);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseResponse = (BaseResponse) objIsLogin;
            if (baseResponse == null) {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final void cacheConfigs(AITopicResponse response) {
        KVPreferences.INSTANCE.put("ai_topic_config", JSON.toJSONString(response));
    }

    public final AITopicResponse restoreConfigs() {
        Object obj = KVPreferences.INSTANCE.get("ai_topic_config", "");
        if (!(!StringsKt__StringsJVMKt.isBlank((String) obj))) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            return (AITopicResponse) JSON.parseObject(str, AITopicResponse.class);
        }
        return null;
    }

    public final void registerLoginListener() {
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.assistant.settings.AITopicsProvider.registerLoginListener.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public void invoke(@NotNull LoginAction action, boolean isAutoLogin) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action == LoginAction.NOTIFY_LOGIN_SUCCESS) {
                    BuildersKt__Builders_commonKt.launch$default(AITopicsProvider.scope, null, null, new AITopicsProvider$registerLoginListener$1$invoke$1(null), 3, null);
                }
            }
        });
    }

    private final void registerLifecycleListener() {
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(this);
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onBackground() {
        if (System.currentTimeMillis() - lastRefreshTime <= refreshInterval) {
            return;
        }
        lastRefreshTime = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C214241(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AITopicsProvider$onBackground$1 */
    /* JADX INFO: compiled from: AITopicsProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AITopicsProvider$onBackground$1", m86453f = "AITopicsProvider.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214241(Continuation<? super C214241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AITopicsProvider aITopicsProvider = AITopicsProvider.INSTANCE;
                this.label = 1;
                if (aITopicsProvider.fetchLatest(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
