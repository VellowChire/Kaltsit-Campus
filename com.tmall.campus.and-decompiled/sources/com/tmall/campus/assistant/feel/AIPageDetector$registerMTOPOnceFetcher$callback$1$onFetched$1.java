package com.tmall.campus.assistant.feel;

import com.tmall.campus.baseapi.mtop.MTOPApiOnceFetcher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPageDetector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.assistant.feel.AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1", m86453f = "AIPageDetector.kt", m86454i = {}, m86455l = {86}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MTOPApiOnceFetcher.MTOPDetailInfo $info;
    final /* synthetic */ String $pageName;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1(String str, MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo, Continuation<? super AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1> continuation) {
        super(2, continuation);
        this.$pageName = str;
        this.$info = mTOPDetailInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1(this.$pageName, this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AIPageDetector$registerMTOPOnceFetcher$callback$1$onFetched$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            MTOPApiOnceFetcher.MTOPDetailInfo mTOPDetailInfo = this.$info;
            this.label = 1;
            if (aIPageDetector.reportToAIAgent(str, mTOPDetailInfo, this) == coroutine_suspended) {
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
