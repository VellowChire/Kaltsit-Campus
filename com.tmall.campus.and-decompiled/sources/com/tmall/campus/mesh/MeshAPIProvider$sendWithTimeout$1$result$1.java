package com.tmall.campus.mesh;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.mesh.constant.MeshError;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshAPIProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.mesh.MeshAPIProvider$sendWithTimeout$1$result$1", m86453f = "MeshAPIProvider.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nMeshAPIProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshAPIProvider.kt\ncom/tmall/campus/mesh/MeshAPIProvider$sendWithTimeout$1$result$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,387:1\n314#2,11:388\n*S KotlinDebug\n*F\n+ 1 MeshAPIProvider.kt\ncom/tmall/campus/mesh/MeshAPIProvider$sendWithTimeout$1$result$1\n*L\n209#1:388,11\n*E\n"})
public final class MeshAPIProvider$sendWithTimeout$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    final /* synthetic */ Function1<MessageCallback, Unit> $send;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeshAPIProvider$sendWithTimeout$1$result$1(Function1<? super MessageCallback, Unit> function1, Continuation<? super MeshAPIProvider$sendWithTimeout$1$result$1> continuation) {
        super(2, continuation);
        this.$send = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MeshAPIProvider$sendWithTimeout$1$result$1(this.$send, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<String>>) continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<String>> continuation) {
        return ((MeshAPIProvider$sendWithTimeout$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<MessageCallback, Unit> function1 = this.$send;
            this.L$0 = function1;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            function1.invoke(new MessageCallback() { // from class: com.tmall.campus.mesh.MeshAPIProvider$sendWithTimeout$1$result$1$1$1
                @Override // com.tmall.campus.mesh.MessageCallback
                public void onSuccess(@Nullable String response) {
                    if (cancellableContinuationImpl.isActive()) {
                        cancellableContinuationImpl.resumeWith(Result.m87511constructorimpl(Result.m87510boximpl(Result.m87511constructorimpl(response))));
                    }
                }

                @Override // com.tmall.campus.mesh.MessageCallback
                public void onFailed(@NotNull MeshError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Result<String>> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m87511constructorimpl(Result.m87510boximpl(Result.m87511constructorimpl(ResultKt.createFailure(new Exception(error.name()))))));
                    }
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
