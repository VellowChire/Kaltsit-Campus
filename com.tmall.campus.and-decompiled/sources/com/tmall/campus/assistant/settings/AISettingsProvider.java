package com.tmall.campus.assistant.settings;

import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.mobile.auth.gatewayauth.Constant;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.settings.AISettingsApiService;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISettingsProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b9\u0010\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0082@¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u0011\u0010#\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&R(\u0010)\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R \u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R \u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AISettingsProvider;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "", "init", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLatest", "", "pageName", "", "isFeelPageEvent", "(Ljava/lang/String;)Z", "isShowGuideView", "getPageScene", "(Ljava/lang/String;)Ljava/lang/String;", "onBackground", "()V", "", "getInterceptAPIList", "(Ljava/lang/String;)Ljava/util/List;", "", "getFeelStableTime", "()I", "getSupportCards", "()Ljava/util/List;", "registerLifecycleListener", "Lcom/tmall/campus/assistant/settings/AIConfigResponse;", "loadRemote", "data", "initConfigs", "(Lcom/tmall/campus/assistant/settings/AIConfigResponse;)V", "Lcom/tmall/campus/assistant/settings/PageInfo;", "findMatchedPageInfo", "(Ljava/lang/String;)Lcom/tmall/campus/assistant/settings/PageInfo;", "response", "cacheConfigs", "restoreConfigs", "()Lcom/tmall/campus/assistant/settings/AIConfigResponse;", "isAIEnable", "()Z", "", "Lcom/tmall/campus/assistant/settings/SceneInfo;", "scenesMap", "Ljava/util/Map;", "pageList", "Ljava/util/List;", Constant.API_PARAMS_KEY_ENABLE, "Z", "feelStableTime", "I", "refreshInterval", "supportCards", "", "lastRefreshTime", "J", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAISettingsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AISettingsProvider.kt\ncom/tmall/campus/assistant/settings/AISettingsProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
public final class AISettingsProvider extends AppLifecycle.LifecycleCallback {
    public static boolean isEnable;
    public static long lastRefreshTime;

    @Nullable
    public static List<PageInfo> pageList;

    @Nullable
    public static volatile Map<String, SceneInfo> scenesMap;

    @Nullable
    public static List<String> supportCards;

    @NotNull
    public static final AISettingsProvider INSTANCE = new AISettingsProvider();
    public static int feelStableTime = 3000;
    public static int refreshInterval = 600000;

    @NotNull
    public static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AISettingsProvider$init$1 */
    /* JADX INFO: compiled from: AISettingsProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AISettingsProvider", m86453f = "AISettingsProvider.kt", m86454i = {0}, m86455l = {38}, m86456m = "init", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C214181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C214181(Continuation<? super C214181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AISettingsProvider.this.init(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AISettingsProvider$loadRemote$1 */
    /* JADX INFO: compiled from: AISettingsProvider.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AISettingsProvider", m86453f = "AISettingsProvider.kt", m86454i = {}, m86455l = {56}, m86456m = "loadRemote", m86457n = {}, m86458s = {})
    public static final class C214191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C214191(Continuation<? super C214191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AISettingsProvider.this.loadRemote(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object init(@NotNull Continuation<? super Unit> continuation) {
        C214181 c214181;
        AISettingsProvider aISettingsProvider;
        if (continuation instanceof C214181) {
            c214181 = (C214181) continuation;
            int i = c214181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214181.label = i - Integer.MIN_VALUE;
            } else {
                c214181 = new C214181(continuation);
            }
        }
        Object obj = c214181.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214181.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AIConfigResponse aIConfigResponseRestoreConfigs = restoreConfigs();
            if (aIConfigResponseRestoreConfigs != null) {
                INSTANCE.initConfigs(aIConfigResponseRestoreConfigs);
            }
            c214181.L$0 = this;
            c214181.label = 1;
            if (fetchLatest(c214181) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aISettingsProvider = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aISettingsProvider = (AISettingsProvider) c214181.L$0;
            ResultKt.throwOnFailure(obj);
        }
        aISettingsProvider.registerLifecycleListener();
        return Unit.INSTANCE;
    }

    public final void registerLifecycleListener() {
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AISettingsProvider$fetchLatest$2 */
    /* JADX INFO: compiled from: AISettingsProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AISettingsProvider$fetchLatest$2", m86453f = "AISettingsProvider.kt", m86454i = {}, m86455l = {47}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214172(Continuation<? super C214172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISettingsProvider aISettingsProvider = AISettingsProvider.INSTANCE;
                this.label = 1;
                obj = aISettingsProvider.loadRemote(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AIConfigResponse aIConfigResponse = (AIConfigResponse) obj;
            if (aIConfigResponse == null) {
                return Unit.INSTANCE;
            }
            AISettingsProvider aISettingsProvider2 = AISettingsProvider.INSTANCE;
            aISettingsProvider2.cacheConfigs(aIConfigResponse);
            aISettingsProvider2.initConfigs(aIConfigResponse);
            Logger.d$default(Logger.INSTANCE, "PresetQuestionsProvider", "fetchLatest: " + JSON.toJSONString(aIConfigResponse), null, 4, null);
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object fetchLatest(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C214172(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadRemote(Continuation<? super AIConfigResponse> continuation) {
        C214191 c214191;
        if (continuation instanceof C214191) {
            c214191 = (C214191) continuation;
            int i = c214191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214191.label = i - Integer.MIN_VALUE;
            } else {
                c214191 = new C214191(continuation);
            }
        }
        Object objExecuteImpl = c214191.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214191.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecuteImpl);
                Object objCreate = APICenter.get().create(AISettingsApiService.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                APICall aPICallFetchAssistantSettings$default = AISettingsApiService.DefaultImpls.fetchAssistantSettings$default((AISettingsApiService) objCreate, null, 1, null);
                if (aPICallFetchAssistantSettings$default == null) {
                    return null;
                }
                c214191.label = 1;
                objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallFetchAssistantSettings$default, c214191);
                if (objExecuteImpl == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecuteImpl);
            }
            BaseResponse baseResponse = (BaseResponse) objExecuteImpl;
            if (baseResponse != null) {
                return (AIConfigResponse) baseResponse.getData();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void initConfigs(AIConfigResponse data) {
        pageList = data.getPages();
        scenesMap = data.getScenes();
        isEnable = Intrinsics.areEqual(data.getEnable(), Boolean.TRUE);
        Integer feelStableTime2 = data.getFeelStableTime();
        feelStableTime = feelStableTime2 != null ? feelStableTime2.intValue() : 3000;
        Integer refreshTime = data.getRefreshTime();
        refreshInterval = refreshTime != null ? refreshTime.intValue() : 600000;
        supportCards = data.getSupportCards();
    }

    public final PageInfo findMatchedPageInfo(String pageName) {
        List<PageInfo> list = pageList;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            PageInfo pageInfo = (PageInfo) obj2;
            if (pageInfo != null && Intrinsics.areEqual(pageInfo.isRegex(), Boolean.TRUE)) {
                String pattern = pageInfo.getPattern();
                if (pattern != null && new Regex(pattern).matches(pageName)) {
                    obj = obj2;
                    break;
                }
            } else {
                String pattern2 = pageInfo != null ? pageInfo.getPattern() : null;
                String lowerCase = pageName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(pattern2, lowerCase)) {
                    obj = obj2;
                    break;
                }
            }
        }
        return (PageInfo) obj;
    }

    public final boolean isFeelPageEvent(@NotNull String pageName) {
        PageInfo pageInfoFindMatchedPageInfo;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return isAIEnable() && (pageInfoFindMatchedPageInfo = findMatchedPageInfo(pageName)) != null && Intrinsics.areEqual(pageInfoFindMatchedPageInfo.getPerceptible(), Boolean.TRUE);
    }

    public final boolean isShowGuideView(@NotNull String pageName) {
        PageInfo pageInfoFindMatchedPageInfo;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return isAIEnable() && getPageScene(pageName) != null && (pageInfoFindMatchedPageInfo = findMatchedPageInfo(pageName)) != null && Intrinsics.areEqual(pageInfoFindMatchedPageInfo.getShowWindow(), Boolean.TRUE);
    }

    @Nullable
    public final String getPageScene(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        PageInfo pageInfoFindMatchedPageInfo = findMatchedPageInfo(pageName);
        if (pageInfoFindMatchedPageInfo != null) {
            return pageInfoFindMatchedPageInfo.getScene();
        }
        return null;
    }

    public final void cacheConfigs(AIConfigResponse response) {
        KVPreferences.INSTANCE.put("ai_scene_config", JSON.toJSONString(response));
    }

    public final AIConfigResponse restoreConfigs() {
        Object obj = KVPreferences.INSTANCE.get("ai_scene_config", "");
        if (!(!StringsKt__StringsJVMKt.isBlank((String) obj))) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            return (AIConfigResponse) JSON.parseObject(str, AIConfigResponse.class);
        }
        return null;
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onBackground() {
        super.onBackground();
        if (System.currentTimeMillis() - lastRefreshTime <= refreshInterval) {
            return;
        }
        lastRefreshTime = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C214201(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.settings.AISettingsProvider$onBackground$1 */
    /* JADX INFO: compiled from: AISettingsProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.settings.AISettingsProvider$onBackground$1", m86453f = "AISettingsProvider.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214201(Continuation<? super C214201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISettingsProvider aISettingsProvider = AISettingsProvider.INSTANCE;
                this.label = 1;
                if (aISettingsProvider.fetchLatest(this) == coroutine_suspended) {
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

    @Nullable
    public final List<String> getInterceptAPIList(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        PageInfo pageInfoFindMatchedPageInfo = findMatchedPageInfo(pageName);
        if (pageInfoFindMatchedPageInfo == null) {
            return null;
        }
        return pageInfoFindMatchedPageInfo.getInterceptedApis();
    }

    public final int getFeelStableTime() {
        return feelStableTime;
    }

    public final boolean isAIEnable() {
        return isEnable && !VersionManager.INSTANCE.isLatestVersion();
    }

    @Nullable
    public final List<String> getSupportCards() {
        List<String> list = supportCards;
        if (list != null) {
            return CollectionsKt___CollectionsKt.filterNotNull(list);
        }
        return null;
    }
}
