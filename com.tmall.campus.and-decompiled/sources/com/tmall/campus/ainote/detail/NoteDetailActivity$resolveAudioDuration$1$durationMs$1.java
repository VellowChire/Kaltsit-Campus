package com.tmall.campus.ainote.detail;

import android.media.MediaMetadataRetriever;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailActivity$resolveAudioDuration$1$durationMs$1", m86453f = "NoteDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class NoteDetailActivity$resolveAudioDuration$1$durationMs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteDetailActivity$resolveAudioDuration$1$durationMs$1(String str, Continuation<? super NoteDetailActivity$resolveAudioDuration$1$durationMs$1> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NoteDetailActivity$resolveAudioDuration$1$durationMs$1 noteDetailActivity$resolveAudioDuration$1$durationMs$1 = new NoteDetailActivity$resolveAudioDuration$1$durationMs$1(this.$url, continuation);
        noteDetailActivity$resolveAudioDuration$1$durationMs$1.L$0 = obj;
        return noteDetailActivity$resolveAudioDuration$1$durationMs$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Long> continuation) {
        return ((NoteDetailActivity$resolveAudioDuration$1$durationMs$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM87511constructorimpl;
        Long longOrNull;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(str, new HashMap());
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                long jLongValue = (strExtractMetadata == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strExtractMetadata)) == null) ? 0L : longOrNull.longValue();
                mediaMetadataRetriever.release();
                objM87511constructorimpl = Result.m87511constructorimpl(Boxing.boxLong(jLongValue));
            } catch (Throwable th) {
                mediaMetadataRetriever.release();
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th2));
        }
        return Result.m87517isFailureimpl(objM87511constructorimpl) ? Boxing.boxLong(0L) : objM87511constructorimpl;
    }
}
