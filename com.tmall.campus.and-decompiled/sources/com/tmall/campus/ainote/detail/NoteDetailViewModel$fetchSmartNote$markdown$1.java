package com.tmall.campus.ainote.detail;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.ainote.bean.CustomPromptResponse;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchSmartNote$markdown$1", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class NoteDetailViewModel$fetchSmartNote$markdown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NoteDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteDetailViewModel$fetchSmartNote$markdown$1(String str, NoteDetailViewModel noteDetailViewModel, Continuation<? super NoteDetailViewModel$fetchSmartNote$markdown$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = noteDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NoteDetailViewModel$fetchSmartNote$markdown$1 noteDetailViewModel$fetchSmartNote$markdown$1 = new NoteDetailViewModel$fetchSmartNote$markdown$1(this.$url, this.this$0, continuation);
        noteDetailViewModel$fetchSmartNote$markdown$1.L$0 = obj;
        return noteDetailViewModel$fetchSmartNote$markdown$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
        return ((NoteDetailViewModel$fetchSmartNote$markdown$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM87511constructorimpl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        NoteDetailViewModel noteDetailViewModel = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            CustomPromptResponse customPromptResponse = (CustomPromptResponse) JSON.parseObject(new String(TextStreamsKt.readBytes(new URL(str)), Charsets.UTF_8), CustomPromptResponse.class);
            objM87511constructorimpl = Result.m87511constructorimpl(customPromptResponse == null ? "" : noteDetailViewModel.buildSmartNoteMarkdown(customPromptResponse));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m87517isFailureimpl(objM87511constructorimpl) ? "" : objM87511constructorimpl;
    }
}
