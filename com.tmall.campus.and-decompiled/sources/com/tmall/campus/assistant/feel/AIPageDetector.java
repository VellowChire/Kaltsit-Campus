package com.tmall.campus.assistant.feel;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.base.utils.PageUtils;
import com.tmall.campus.assistant.base.view.InnerNotification;
import com.tmall.campus.assistant.guide.AIGuideViewInjector;
import com.tmall.campus.assistant.settings.AISettingsProvider;
import com.tmall.campus.baseapi.mtop.MTOPApiOnceFetcher;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.lifecycle.FragmentLifecycleObserver;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPageDetector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJT\u0010(\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\f\u001a\u00020\"2'\u0010'\u001a#\b\u0001\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0%\u0012\u0006\u0012\u0004\u0018\u00010\u001a0#¢\u0006\u0002\b&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\bJ\u0019\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J$\u0010/\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0082@¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u0010\u0011J)\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b5\u00106R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R0\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020<0;j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020<`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/assistant/feel/AIPageDetector;", "Lcom/tmall/campus/utils/ActivityLifecycleCallbacks;", "Lcom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver$OnFragmentLifecycleListener;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "pageName", "", "isFeelPageEvent", "(Ljava/lang/String;)Z", "Landroid/app/Application;", "application", "", "start", "(Landroid/app/Application;)V", "Landroid/app/Activity;", "activity", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_RESUMED, "(Landroid/app/Activity;)V", "Landroidx/fragment/app/Fragment;", IAKPopRender.RenderType.FRAGMENT, "onFragmentResumed", "(Landroidx/fragment/app/Fragment;)V", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_PAUSED, "data", "onMessageReceived", "(Ljava/lang/String;)V", "", "holder", "onNewPageEnter", "(Ljava/lang/String;Ljava/lang/Object;)V", "registerMTOPOnceFetcher", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", AtomString.ATOM_EXT_context, "Lkotlinx/coroutines/CoroutineStart;", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", AtomString.ATOM_EXT_block, "lifeScopeLaunch", "(Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)V", "isNeedInterceptAPI", "getPageTargetApi", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$MTOPDetailInfo;", ApiConstants.ApiField.INFO, "reportToAIAgent", "(Ljava/lang/String;Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$MTOPDetailInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregisterCallbacks", "text", "url", MediationConstant.KEY_EXTRA_INFO, "showNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/concurrent/ConcurrentMap;", "Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$OnceFetchCallback;", "callbackMap", "Ljava/util/concurrent/ConcurrentMap;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "pageEnterTimeMap", "Ljava/util/HashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/tmall/campus/assistant/feel/PageSession;", "pageSessionMap", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIPageDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPageDetector.kt\ncom/tmall/campus/assistant/feel/AIPageDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class AIPageDetector extends ActivityLifecycleCallbacks implements FragmentLifecycleObserver.OnFragmentLifecycleListener, MessageSubscriber {

    @NotNull
    public static final AIPageDetector INSTANCE = new AIPageDetector();

    @NotNull
    public static final ConcurrentMap<Object, MTOPApiOnceFetcher.OnceFetchCallback> callbackMap = new ConcurrentHashMap();

    @NotNull
    public static final HashMap<String, Long> pageEnterTimeMap = new HashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, PageSession> pageSessionMap = new ConcurrentHashMap<>();

    public final void start(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerActivityLifecycleCallbacks(this);
        FragmentLifecycleObserver.INSTANCE.registerCallback(this);
        MessageDispatcher.INSTANCE.subscribe("AIEventFeel", this);
    }

    @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityResumed(activity);
        String pageName = PageUtils.INSTANCE.getPageName(activity);
        if (pageName == null) {
            return;
        }
        onNewPageEnter(pageName, activity);
    }

    @Override // com.tmall.campus.utils.lifecycle.FragmentLifecycleObserver.OnFragmentLifecycleListener
    public void onFragmentResumed(@NotNull Fragment fragment) {
        String pageExtensions;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        BaseFragment baseFragment = fragment instanceof BaseFragment ? (BaseFragment) fragment : null;
        if (baseFragment == null || (pageExtensions = baseFragment.getUrl()) == null) {
            String pageName = baseFragment != null ? baseFragment.getWebTitle() : null;
            if (pageName == null) {
                return;
            } else {
                pageExtensions = pageName;
            }
        }
        onNewPageEnter(pageExtensions, fragment);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.feel.AIPageDetector$onNewPageEnter$1 */
    /* JADX INFO: compiled from: AIPageDetector.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.feel.AIPageDetector$onNewPageEnter$1", m86453f = "AIPageDetector.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $holder;
        final /* synthetic */ String $pageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213911(String str, Object obj, Continuation<? super C213911> continuation) {
            super(2, continuation);
            this.$pageName = str;
            this.$holder = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213911(this.$pageName, this.$holder, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AIGuideViewInjector.INSTANCE.tryInject(this.$pageName, this.$holder);
            Long l = (Long) AIPageDetector.pageEnterTimeMap.get(this.$pageName);
            int feelStableTime = AISettingsProvider.INSTANCE.getFeelStableTime();
            if (l != null && System.currentTimeMillis() - l.longValue() < feelStableTime) {
                return Unit.INSTANCE;
            }
            AIPageDetector.pageEnterTimeMap.put(this.$pageName, Boxing.boxLong(System.currentTimeMillis()));
            Logger.d$default(Logger.INSTANCE, "PageDetector", "onNewPageEnter: " + this.$pageName + ", holder: " + this.$holder, null, 4, null);
            AIPageDetector aIPageDetector = AIPageDetector.INSTANCE;
            if (!aIPageDetector.isFeelPageEvent(this.$pageName)) {
                return Unit.INSTANCE;
            }
            if (aIPageDetector.isNeedInterceptAPI(this.$pageName)) {
                aIPageDetector.registerMTOPOnceFetcher(this.$holder, this.$pageName);
            } else {
                AIPageDetector.lifeScopeLaunch$default(aIPageDetector, this.$holder, null, null, new AnonymousClass1(this.$pageName, null), 6, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.assistant.feel.AIPageDetector$onNewPageEnter$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AIPageDetector.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.assistant.feel.AIPageDetector$onNewPageEnter$1$1", m86453f = "AIPageDetector.kt", m86454i = {}, m86455l = {76}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $pageName;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$pageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$pageName, continuation);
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
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AIPageDetector aIPageDetector = AIPageDetector.INSTANCE;
                    String str = this.$pageName;
                    this.label = 1;
                    if (AIPageDetector.reportToAIAgent$default(aIPageDetector, str, null, this, 2, null) == coroutine_suspended) {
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

    public final void onNewPageEnter(String pageName, Object holder) {
        lifeScopeLaunch$default(this, holder, Dispatchers.getMain(), null, new C213911(pageName, holder, null), 4, null);
    }

    public final void registerMTOPOnceFetcher(final Object holder, final String pageName) {
        String pageTargetApi = getPageTargetApi(pageName);
        if (pageTargetApi == null) {
            return;
        }
        MTOPApiOnceFetcher.OnceFetchCallback onceFetchCallback = new MTOPApiOnceFetcher.OnceFetchCallback() { // from class: com.tmall.campus.assistant.feel.AIPageDetector$registerMTOPOnceFetcher$callback$1
            @Override // com.tmall.campus.baseapi.mtop.MTOPApiOnceFetcher.OnceFetchCallback
            public void onFetched(@Nullable MTOPApiOnceFetcher.MTOPDetailInfo info) {
                AIPageDetector.lifeScopeLaunch$default(AIPageDetector.INSTANCE, holder, null, null, new AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1(pageName, info, null), 6, null);
            }
        };
        callbackMap.put(holder, onceFetchCallback);
        MTOPApiOnceFetcher.INSTANCE.registerFetchTargetApiCallback(pageTargetApi, onceFetchCallback);
    }

    public static /* synthetic */ void lifeScopeLaunch$default(AIPageDetector aIPageDetector, Object obj, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj2) {
        if ((i & 2) != 0) {
            coroutineContext = Dispatchers.getIO();
        }
        if ((i & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        aIPageDetector.lifeScopeLaunch(obj, coroutineContext, coroutineStart, function2);
    }

    public final void lifeScopeLaunch(Object holder, CoroutineContext context, CoroutineStart start, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        if (holder instanceof Activity) {
            CoroutineExtensionsKt.launch((Context) holder, context, start, block);
            return;
        }
        Fragment fragment = holder instanceof Fragment ? (Fragment) holder : null;
        if (fragment != null) {
            CoroutineExtensionsKt.launch(fragment, context, start, block);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFeelPageEvent(String pageName) {
        return AISettingsProvider.INSTANCE.isFeelPageEvent(pageName);
    }

    public final boolean isNeedInterceptAPI(String pageName) {
        return getPageTargetApi(pageName) != null;
    }

    public final String getPageTargetApi(String pageName) {
        List<String> interceptAPIList = AISettingsProvider.INSTANCE.getInterceptAPIList(pageName);
        if (interceptAPIList != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) interceptAPIList);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.feel.AIPageDetector$reportToAIAgent$2 */
    /* JADX INFO: compiled from: AIPageDetector.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.feel.AIPageDetector$reportToAIAgent$2", m86453f = "AIPageDetector.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS}, m86456m = "invokeSuspend", m86457n = {"id", "pageSession"}, m86458s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nAIPageDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPageDetector.kt\ncom/tmall/campus/assistant/feel/AIPageDetector$reportToAIAgent$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
    public static final class C213922 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MTOPApiOnceFetcher.MTOPDetailInfo $info;
        final /* synthetic */ String $pageName;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213922(MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo, String str, Continuation<? super C213922> continuation) {
            super(2, continuation);
            this.$info = mTOPDetailInfo;
            this.$pageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213922(this.$info, this.$pageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213922) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String strNewOne;
            PageSession pageSession;
            PageSession pageSession2;
            PageSessionReportResponse pageSessionReportResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Boolean boolBoxBoolean = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                strNewOne = UUIDGenerator.INSTANCE.newOne();
                HashMap map = new HashMap();
                MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo = this.$info;
                map.put("apiName", mTOPDetailInfo != null ? mTOPDetailInfo.getApiName() : null);
                MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo2 = this.$info;
                map.put("requestHeaders", JSON.toJSONString(mTOPDetailInfo2 != null ? mTOPDetailInfo2.getRequestHeaders() : null));
                MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo3 = this.$info;
                map.put("requestBody", mTOPDetailInfo3 != null ? mTOPDetailInfo3.getRequestBody() : null);
                MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo4 = this.$info;
                map.put("responseHeaders", JSON.toJSONString(mTOPDetailInfo4 != null ? mTOPDetailInfo4.getResponseHeaders() : null));
                MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo5 = this.$info;
                map.put("responseBody", mTOPDetailInfo5 != null ? mTOPDetailInfo5.getResponseBody() : null);
                String jSONString = this.$info != null ? JSON.toJSONString(map) : null;
                HashMap map2 = new HashMap();
                if (jSONString != null) {
                    map2.put("apiData", jSONString);
                }
                pageSession = new PageSession(strNewOne, this.$pageName, map2, null, 8, null);
                APICall<PageSessionReportResponse> aPICallFeelPageSession = ((PageSessionApiService) APICenter.get().create(PageSessionApiService.class)).feelPageSession(strNewOne, this.$pageName, jSONString);
                if (aPICallFeelPageSession != null) {
                    this.L$0 = strNewOne;
                    this.L$1 = pageSession;
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImpl(aPICallFeelPageSession, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pageSession2 = pageSession;
                }
                pageSession2 = pageSession;
                if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
                    AIPageDetector.pageSessionMap.put(strNewOne, pageSession2);
                }
                Logger.d$default(Logger.INSTANCE, "PageDetector", "reportToAIAgent: " + JSON.toJSONString(pageSession2) + ", result: " + boolBoxBoolean, null, 4, null);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pageSession2 = (PageSession) this.L$1;
            strNewOne = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && (pageSessionReportResponse = (PageSessionReportResponse) baseResponse.getData()) != null) {
                boolBoxBoolean = Boxing.boxBoolean(pageSessionReportResponse.getSuccess());
                if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
                }
                Logger.d$default(Logger.INSTANCE, "PageDetector", "reportToAIAgent: " + JSON.toJSONString(pageSession2) + ", result: " + boolBoxBoolean, null, 4, null);
                return Unit.INSTANCE;
            }
            pageSession = pageSession2;
            pageSession2 = pageSession;
            if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
            }
            Logger.d$default(Logger.INSTANCE, "PageDetector", "reportToAIAgent: " + JSON.toJSONString(pageSession2) + ", result: " + boolBoxBoolean, null, 4, null);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object reportToAIAgent$default(AIPageDetector aIPageDetector, String str, MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            mTOPDetailInfo = null;
        }
        return aIPageDetector.reportToAIAgent(str, mTOPDetailInfo, continuation);
    }

    public final Object reportToAIAgent(String str, MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C213922(mTOPDetailInfo, str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPaused(activity);
        String pageName = PageUtils.INSTANCE.getPageName(activity);
        if (pageName == null) {
            return;
        }
        ConcurrentHashMap<String, PageSession> concurrentHashMap = pageSessionMap;
        if (concurrentHashMap.contains(pageName)) {
            concurrentHashMap.remove(pageName);
        }
        if (activity.isFinishing()) {
            unregisterCallbacks(activity);
        }
    }

    public final void unregisterCallbacks(Activity activity) {
        MTOPApiOnceFetcher.OnceFetchCallback onceFetchCallbackRemove = callbackMap.remove(activity);
        if (onceFetchCallbackRemove != null) {
            MTOPApiOnceFetcher.INSTANCE.unregisterFetchTargetApiCallback(onceFetchCallbackRemove);
        }
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        String string;
        String string2;
        Logger.d$default(Logger.INSTANCE, "PageDetector", "onMessageReceived: " + data, null, 4, null);
        if (data == null) {
            return;
        }
        JSONObject object = JSON.parseObject(data);
        if ((!object.getBooleanValue("isForce") && ((string2 = object.getString("pageSessionId")) == null || string2.length() == 0 || pageSessionMap.get(string2) == null)) || (string = object.getString("bubbleText")) == null || string.length() == 0) {
            return;
        }
        String string3 = object.getString("url");
        String string4 = object.getString(MediationConstant.KEY_EXTRA_INFO);
        Intrinsics.checkNotNull(string);
        Intrinsics.checkNotNull(string3);
        showNotification(string, string3, string4);
    }

    public final void showNotification(String text, String url, String extraInfo) {
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 == null) {
            Logger.d$default(Logger.INSTANCE, "PageDetector", "onMessageReceived: no activity to show bubble", null, 4, null);
            return;
        }
        InnerNotification.INSTANCE.show(top2, text, (16 & 4) != 0 ? null : url + "&extraInfo=" + URLEncoder.encode(extraInfo, "UTF-8"), (16 & 8) != 0 ? 3000L : 5000L, (16 & 16) != 0 ? null : null);
    }
}
