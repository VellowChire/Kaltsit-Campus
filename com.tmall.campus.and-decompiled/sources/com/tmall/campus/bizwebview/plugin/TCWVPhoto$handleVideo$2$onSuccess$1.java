package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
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

/* JADX INFO: compiled from: TCWVPhoto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto$handleVideo$2$onSuccess$1", m86453f = "TCWVPhoto.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class TCWVPhoto$handleVideo$2$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WVCallBackContext $callback;
    final /* synthetic */ String $coverCDNUrl;
    final /* synthetic */ Integer $duration;
    final /* synthetic */ String $newFilePath;
    int label;
    final /* synthetic */ TCWVPhoto this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TCWVPhoto$handleVideo$2$onSuccess$1(TCWVPhoto tCWVPhoto, String str, String str2, Integer num, WVCallBackContext wVCallBackContext, Continuation<? super TCWVPhoto$handleVideo$2$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = tCWVPhoto;
        this.$newFilePath = str;
        this.$coverCDNUrl = str2;
        this.$duration = num;
        this.$callback = wVCallBackContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new TCWVPhoto$handleVideo$2$onSuccess$1(this.this$0, this.$newFilePath, this.$coverCDNUrl, this.$duration, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((TCWVPhoto$handleVideo$2$onSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TCWVPhoto tCWVPhoto = this.this$0;
            String str = this.$newFilePath;
            String str2 = this.$coverCDNUrl;
            Integer num = this.$duration;
            WVCallBackContext wVCallBackContext = this.$callback;
            this.label = 1;
            if (tCWVPhoto.doUpload(str, str2, num, "video", wVCallBackContext, this) == coroutine_suspended) {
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
