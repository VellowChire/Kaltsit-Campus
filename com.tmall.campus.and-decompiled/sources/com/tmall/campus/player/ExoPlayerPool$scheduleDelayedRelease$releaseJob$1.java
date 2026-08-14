package com.tmall.campus.player;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.player.ExoPlayerPool;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExoPlayerPool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.player.ExoPlayerPool$scheduleDelayedRelease$releaseJob$1", m86453f = "ExoPlayerPool.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class ExoPlayerPool$scheduleDelayedRelease$releaseJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExoPlayerPool.PooledPlayer $pooledPlayer;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ ExoPlayerPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExoPlayerPool$scheduleDelayedRelease$releaseJob$1(ExoPlayerPool exoPlayerPool, String str, ExoPlayerPool.PooledPlayer pooledPlayer, Continuation<? super ExoPlayerPool$scheduleDelayedRelease$releaseJob$1> continuation) {
        super(2, continuation);
        this.this$0 = exoPlayerPool;
        this.$url = str;
        this.$pooledPlayer = pooledPlayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ExoPlayerPool$scheduleDelayedRelease$releaseJob$1(this.this$0, this.$url, this.$pooledPlayer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ExoPlayerPool$scheduleDelayedRelease$releaseJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (DelayKt.delay(0L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ExoPlayerPool exoPlayerPool = this.this$0;
            String str = this.$url;
            ExoPlayerPool.PooledPlayer pooledPlayer = this.$pooledPlayer;
            synchronized (exoPlayerPool) {
                try {
                    if (Intrinsics.areEqual((ExoPlayerPool.PooledPlayer) ExoPlayerPool.urlToPlayerMap.get(str), pooledPlayer)) {
                        ExoPlayerPool.urlToPlayerMap.remove(str);
                        pooledPlayer.getPlayer().release();
                        pooledPlayer.setUrl(null);
                        PlayerTracker.INSTANCE.m78663d("延迟释放播放器成功，URL: " + str);
                    } else {
                        PlayerTracker.INSTANCE.m78663d("播放器在延迟期间被重新使用，跳过释放，URL: " + str);
                    }
                    ExoPlayerPool.pendingReleaseJobs.remove(str);
                    PlayerTracker.INSTANCE.m78663d(ExoPlayerPool.INSTANCE.getPoolStatus());
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (CancellationException unused) {
            PlayerTracker.INSTANCE.m78663d("播放器延迟释放已取消，URL: " + this.$url);
        }
        return Unit.INSTANCE;
    }
}
