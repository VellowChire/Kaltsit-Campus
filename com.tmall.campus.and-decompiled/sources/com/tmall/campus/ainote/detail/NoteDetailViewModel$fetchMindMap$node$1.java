package com.tmall.campus.ainote.detail;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.ainote.bean.MindMapNode;
import com.tmall.campus.ainote.bean.Summarization;
import com.tmall.campus.ainote.bean.SummarizationResponse;
import java.net.URL;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ainote/bean/MindMapNode;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchMindMap$node$1", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class NoteDetailViewModel$fetchMindMap$node$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MindMapNode>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteDetailViewModel$fetchMindMap$node$1(String str, Continuation<? super NoteDetailViewModel$fetchMindMap$node$1> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NoteDetailViewModel$fetchMindMap$node$1 noteDetailViewModel$fetchMindMap$node$1 = new NoteDetailViewModel$fetchMindMap$node$1(this.$url, continuation);
        noteDetailViewModel$fetchMindMap$node$1.L$0 = obj;
        return noteDetailViewModel$fetchMindMap$node$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super MindMapNode> continuation) {
        return ((NoteDetailViewModel$fetchMindMap$node$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM87511constructorimpl;
        Summarization summarization;
        List<MindMapNode> mindMapSummary;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        try {
            Result.Companion companion = Result.INSTANCE;
            SummarizationResponse summarizationResponse = (SummarizationResponse) JSON.parseObject(new String(TextStreamsKt.readBytes(new URL(str)), Charsets.UTF_8), SummarizationResponse.class);
            objM87511constructorimpl = Result.m87511constructorimpl((summarizationResponse == null || (summarization = summarizationResponse.getSummarization()) == null || (mindMapSummary = summarization.getMindMapSummary()) == null) ? null : (MindMapNode) CollectionsKt___CollectionsKt.firstOrNull((List) mindMapSummary));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m87517isFailureimpl(objM87511constructorimpl)) {
            return null;
        }
        return objM87511constructorimpl;
    }
}
