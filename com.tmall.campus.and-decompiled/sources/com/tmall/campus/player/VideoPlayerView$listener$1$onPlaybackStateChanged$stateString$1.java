package com.tmall.campus.player;

import com.google.android.exoplayer2.ExoPlayer;
import com.luck.picture.lib.interfaces.OnPlayerListener;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VideoPlayerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.player.VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1", m86453f = "VideoPlayerView.kt", m86454i = {}, m86455l = {51}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nVideoPlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerView.kt\ncom/tmall/campus/player/VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1855#2,2:254\n*S KotlinDebug\n*F\n+ 1 VideoPlayerView.kt\ncom/tmall/campus/player/VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1\n*L\n55#1:254,2\n*E\n"})
public final class VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VideoPlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1(VideoPlayerView videoPlayerView, Continuation<? super VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1> continuation) {
        super(2, continuation);
        this.this$0 = videoPlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ExoPlayer exoPlayer = this.this$0.exoPlayer;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            return Unit.INSTANCE;
        }
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((OnPlayerListener) it.next()).onPlayerLoading();
        }
        return Unit.INSTANCE;
    }
}
