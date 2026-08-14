package com.tmall.campus.assistant;

import com.fluid.afm.AFMInitializer;
import com.tmall.campus.apicenter.MTopApiTimeOutConfig;
import com.tmall.campus.asr.token.TokenRefresher;
import com.tmall.campus.assistant.feel.AIPageDetector;
import com.tmall.campus.assistant.guide.GuideShortcut;
import com.tmall.campus.assistant.settings.AISettingsProvider;
import com.tmall.campus.assistant.settings.AITopicsProvider;
import com.tmall.campus.utils.AppInfo;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssistantInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "ai_assistant", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/assistant/AssistantInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AssistantInitJob implements Runnable {

    /* JADX INFO: renamed from: com.tmall.campus.assistant.AssistantInitJob$run$1 */
    /* JADX INFO: compiled from: AssistantInitJob.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.AssistantInitJob$run$1", m86453f = "AssistantInitJob.kt", m86454i = {}, m86455l = {18, 19, 20}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213441(Continuation<? super C213441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213441(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            TokenRefresher tokenRefresher;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AISettingsProvider aISettingsProvider = AISettingsProvider.INSTANCE;
                this.label = 1;
                if (aISettingsProvider.init(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        AIPageDetector.INSTANCE.start(AppInfo.INSTANCE.getApplication());
                        GuideShortcut.INSTANCE.init();
                        AFMInitializer.init(AppInfo.getAppContext(), null, null, null);
                        MTopApiTimeOutConfig.INSTANCE.add("mtop.tmall.campus.ai.agent.assistant.chat", 30000, 90000);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    tokenRefresher = TokenRefresher.INSTANCE;
                    this.label = 3;
                    if (tokenRefresher.initToken(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AIPageDetector.INSTANCE.start(AppInfo.INSTANCE.getApplication());
                    GuideShortcut.INSTANCE.init();
                    AFMInitializer.init(AppInfo.getAppContext(), null, null, null);
                    MTopApiTimeOutConfig.INSTANCE.add("mtop.tmall.campus.ai.agent.assistant.chat", 30000, 90000);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AITopicsProvider aITopicsProvider = AITopicsProvider.INSTANCE;
            this.label = 2;
            if (aITopicsProvider.init(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            tokenRefresher = TokenRefresher.INSTANCE;
            this.label = 3;
            if (tokenRefresher.initToken(this) == coroutine_suspended) {
            }
            AIPageDetector.INSTANCE.start(AppInfo.INSTANCE.getApplication());
            GuideShortcut.INSTANCE.init();
            AFMInitializer.init(AppInfo.getAppContext(), null, null, null);
            MTopApiTimeOutConfig.INSTANCE.add("mtop.tmall.campus.ai.agent.assistant.chat", 30000, 90000);
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        BuildersKt__BuildersKt.runBlocking$default(null, new C213441(null), 1, null);
    }
}
