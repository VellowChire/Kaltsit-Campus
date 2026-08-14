package com.tmall.campus.community.post;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.fragment.app.FragmentActivity;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.CommunityUserUtils;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {IPublisher.class})
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/PublishService;", "Lcom/tmall/campus/community/post/IPublisher;", "()V", "openPublisher", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishService implements IPublisher {
    @Override // com.tmall.campus.community.post.IPublisher
    public void openPublisher(@NotNull Context context, @Nullable PublishConfig publishConfig, @Nullable WVCallBackContext callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null) {
            CoroutineExtensionsKt.launch$default(fragmentActivity, Dispatchers.getMain(), (CoroutineStart) null, new C217401(publishConfig, fragmentActivity, callback, context, null), 2, (Object) null);
        } else if (callback != null) {
            WindVaneExtensionsKt.safeError(callback, "invalid context");
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PublishService$openPublisher$1 */
    /* JADX INFO: compiled from: PublishService.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PublishService$openPublisher$1", m86453f = "PublishService.kt", m86454i = {}, m86455l = {30, 35}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ PublishConfig $publishConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217401(PublishConfig publishConfig, FragmentActivity fragmentActivity, WVCallBackContext wVCallBackContext, Context context, Continuation<? super C217401> continuation) {
            super(2, continuation);
            this.$publishConfig = publishConfig;
            this.$activity = fragmentActivity;
            this.$callback = wVCallBackContext;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217401(this.$publishConfig, this.$activity, this.$callback, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final PublishConfig publishConfig = this.$publishConfig;
                if (publishConfig != null) {
                    FragmentActivity fragmentActivity = this.$activity;
                    final WVCallBackContext wVCallBackContext = this.$callback;
                    final Context context = this.$context;
                    CommunityUserUtils communityUserUtils = CommunityUserUtils.INSTANCE;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.PublishService$openPublisher$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            WVCallbackManager.INSTANCE.openUriForResult(context, "/publish/post", wVCallBackContext, TuplesKt.m86450to("publish_config", publishConfig));
                        }
                    };
                    this.label = 1;
                    if (communityUserUtils.checkUserStatus(fragmentActivity, wVCallBackContext, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    unit = null;
                    if (unit == null) {
                        CommunityUserUtils communityUserUtils2 = CommunityUserUtils.INSTANCE;
                        FragmentActivity fragmentActivity2 = this.$activity;
                        final WVCallBackContext wVCallBackContext2 = this.$callback;
                        final Context context2 = this.$context;
                        Function0<Unit> function02 = new Function0<Unit>() { // from class: com.tmall.campus.community.post.PublishService.openPublisher.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                WVCallbackManager.INSTANCE.openUriForResult(context2, "/publish/post", wVCallBackContext2, new Pair[0]);
                            }
                        };
                        this.label = 2;
                        if (communityUserUtils2.checkUserStatus(fragmentActivity2, wVCallBackContext2, function02, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            unit = Unit.INSTANCE;
            if (unit == null) {
            }
            return Unit.INSTANCE;
        }
    }
}
