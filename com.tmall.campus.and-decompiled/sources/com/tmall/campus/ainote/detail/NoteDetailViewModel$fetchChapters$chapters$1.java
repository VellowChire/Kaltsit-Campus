package com.tmall.campus.ainote.detail;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.ainote.bean.AutoChaptersResponse;
import com.tmall.campus.ainote.bean.ChapterItem;
import java.net.URL;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p1590io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/ainote/bean/ChapterItem;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchChapters$chapters$1", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class NoteDetailViewModel$fetchChapters$chapters$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ChapterItem>>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteDetailViewModel$fetchChapters$chapters$1(String str, Continuation<? super NoteDetailViewModel$fetchChapters$chapters$1> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NoteDetailViewModel$fetchChapters$chapters$1 noteDetailViewModel$fetchChapters$chapters$1 = new NoteDetailViewModel$fetchChapters$chapters$1(this.$url, continuation);
        noteDetailViewModel$fetchChapters$chapters$1.L$0 = obj;
        return noteDetailViewModel$fetchChapters$chapters$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ChapterItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ChapterItem>>) continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<ChapterItem>> continuation) {
        return ((NoteDetailViewModel$fetchChapters$chapters$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM87511constructorimpl;
        List<ChapterItem> autoChapters;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        try {
            Result.Companion companion = Result.INSTANCE;
            AutoChaptersResponse autoChaptersResponse = (AutoChaptersResponse) JSON.parseObject(new String(TextStreamsKt.readBytes(new URL(str)), Charsets.UTF_8), AutoChaptersResponse.class);
            if (autoChaptersResponse == null || (autoChapters = autoChaptersResponse.getAutoChapters()) == null) {
                autoChapters = CollectionsKt__CollectionsKt.emptyList();
            }
            objM87511constructorimpl = Result.m87511constructorimpl(autoChapters);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m87517isFailureimpl(objM87511constructorimpl) ? CollectionsKt__CollectionsKt.emptyList() : objM87511constructorimpl;
    }
}
