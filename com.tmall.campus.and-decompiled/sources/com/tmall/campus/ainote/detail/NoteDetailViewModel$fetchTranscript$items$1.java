package com.tmall.campus.ainote.detail;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.ainote.bean.TranscriptParagraph;
import com.tmall.campus.ainote.bean.TranscriptResponse;
import com.tmall.campus.ainote.bean.TranscriptWord;
import com.tmall.campus.ainote.bean.Transcription;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/ainote/detail/TranscriptItem;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchTranscript$items$1", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nNoteDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoteDetailViewModel.kt\ncom/tmall/campus/ainote/detail/NoteDetailViewModel$fetchTranscript$items$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1549#2:208\n1620#2,3:209\n*S KotlinDebug\n*F\n+ 1 NoteDetailViewModel.kt\ncom/tmall/campus/ainote/detail/NoteDetailViewModel$fetchTranscript$items$1\n*L\n118#1:208\n118#1:209,3\n*E\n"})
public final class NoteDetailViewModel$fetchTranscript$items$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TranscriptItem>>, Object> {
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NoteDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteDetailViewModel$fetchTranscript$items$1(String str, NoteDetailViewModel noteDetailViewModel, Continuation<? super NoteDetailViewModel$fetchTranscript$items$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = noteDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NoteDetailViewModel$fetchTranscript$items$1 noteDetailViewModel$fetchTranscript$items$1 = new NoteDetailViewModel$fetchTranscript$items$1(this.$url, this.this$0, continuation);
        noteDetailViewModel$fetchTranscript$items$1.L$0 = obj;
        return noteDetailViewModel$fetchTranscript$items$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TranscriptItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TranscriptItem>>) continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<TranscriptItem>> continuation) {
        return ((NoteDetailViewModel$fetchTranscript$items$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM87511constructorimpl;
        ArrayList arrayList;
        List listEmptyList;
        List<TranscriptParagraph> paragraphs;
        Long start;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        NoteDetailViewModel noteDetailViewModel = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            TranscriptResponse transcriptResponse = (TranscriptResponse) JSON.parseObject(new String(TextStreamsKt.readBytes(new URL(str)), Charsets.UTF_8), TranscriptResponse.class);
            if (transcriptResponse == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                Transcription transcription = transcriptResponse.getTranscription();
                if (transcription == null || (paragraphs = transcription.getParagraphs()) == null) {
                    arrayList = null;
                } else {
                    List<TranscriptParagraph> list = paragraphs;
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (TranscriptParagraph transcriptParagraph : list) {
                        List<TranscriptWord> words = transcriptParagraph.getWords();
                        if (words == null) {
                            words = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List listSplitWordsIntoSegments = noteDetailViewModel.splitWordsIntoSegments(words);
                        StringBuilder sb = new StringBuilder();
                        sb.append("发言人");
                        String speakerId = transcriptParagraph.getSpeakerId();
                        if (speakerId == null) {
                            speakerId = "";
                        }
                        sb.append(speakerId);
                        String string = sb.toString();
                        TranscriptWord transcriptWord = (TranscriptWord) CollectionsKt___CollectionsKt.firstOrNull((List) words);
                        arrayList.add(new TranscriptItem(string, (transcriptWord == null || (start = transcriptWord.getStart()) == null) ? 0L : start.longValue(), CollectionsKt___CollectionsKt.joinToString$default(words, "", null, null, 0, null, new Function1<TranscriptWord, CharSequence>() { // from class: com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchTranscript$items$1$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final CharSequence invoke(@NotNull TranscriptWord it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                String text = it.getText();
                                return text == null ? "" : text;
                            }
                        }, 30, null), listSplitWordsIntoSegments, false, 16, null));
                    }
                }
                listEmptyList = arrayList == null ? CollectionsKt__CollectionsKt.emptyList() : arrayList;
            }
            objM87511constructorimpl = Result.m87511constructorimpl(listEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m87517isFailureimpl(objM87511constructorimpl) ? CollectionsKt__CollectionsKt.emptyList() : objM87511constructorimpl;
    }
}
