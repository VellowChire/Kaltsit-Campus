package com.tmall.campus.ainote.detail;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.ChapterItem;
import com.tmall.campus.ainote.bean.CollectResponse;
import com.tmall.campus.ainote.bean.CustomPromptItem;
import com.tmall.campus.ainote.bean.CustomPromptResponse;
import com.tmall.campus.ainote.bean.DeleteResponse;
import com.tmall.campus.ainote.bean.MindMapNode;
import com.tmall.campus.ainote.bean.TranscriptWord;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 :2\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010%\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010&J*\u0010(\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010+J\u0018\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010/J\u0018\u00100\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010/J\u0018\u00101\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010/J\u0018\u00102\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010/J\u0016\u00103\u001a\u00020-2\u0006\u0010%\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010&J\u001c\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u0005H\u0002J\u0016\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010&R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u001f\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\b¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "chapterItems", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tmall/campus/ainote/bean/ChapterItem;", "getChapterItems", "()Landroidx/lifecycle/MutableLiveData;", "isInitialStatusDone", "", "()Z", "setInitialStatusDone", "(Z)V", "mindMapContent", "Lcom/tmall/campus/ainote/bean/MindMapNode;", "getMindMapContent", "noteBgTheme", "", "getNoteBgTheme", "noteDetailInfo", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "getNoteDetailInfo", "playbackPositionMs", "", "kotlin.jvm.PlatformType", "getPlaybackPositionMs", "smartNoteContent", "getSmartNoteContent", "transcriptItems", "Lcom/tmall/campus/ainote/detail/TranscriptItem;", "getTranscriptItems", "buildSmartNoteMarkdown", "response", "Lcom/tmall/campus/ainote/bean/CustomPromptResponse;", "collectNote", "noteId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteNote", "editNoteTitleInfo", "title", "courseName", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchChapters", "", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMindMap", "fetchSmartNote", "fetchTranscript", "getAINoteDetail", "splitWordsIntoSegments", "Lcom/tmall/campus/ainote/detail/TranscriptSubSegment;", "words", "Lcom/tmall/campus/ainote/bean/TranscriptWord;", "unCollectNote", "collectedNoteId", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNoteDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoteDetailViewModel.kt\ncom/tmall/campus/ainote/detail/NoteDetailViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1194#2,2:208\n1222#2,4:210\n1#3:214\n*S KotlinDebug\n*F\n+ 1 NoteDetailViewModel.kt\ncom/tmall/campus/ainote/detail/NoteDetailViewModel\n*L\n92#1:208,2\n92#1:210,4\n*E\n"})
public final class NoteDetailViewModel extends ViewModel {
    public boolean isInitialStatusDone;

    @NotNull
    public final MutableLiveData<BaseResponse<AINoteItem>> noteDetailInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<TranscriptItem>> transcriptItems = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> smartNoteContent = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<MindMapNode> mindMapContent = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<ChapterItem>> chapterItems = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> noteBgTheme = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Long> playbackPositionMs = new MutableLiveData<>(-1L);

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$collectNote$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {65}, m86456m = "collectNote", m86457n = {}, m86458s = {})
    public static final class C212341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212341(Continuation<? super C212341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.collectNote(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$deleteNote$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {62}, m86456m = "deleteNote", m86457n = {}, m86458s = {})
    public static final class C212351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212351(Continuation<? super C212351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.deleteNote(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$editNoteTitleInfo$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {168}, m86456m = "editNoteTitleInfo", m86457n = {}, m86458s = {})
    public static final class C212361 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212361(Continuation<? super C212361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.editNoteTitleInfo(0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchChapters$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m86456m = "fetchChapters", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C212371 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212371(Continuation<? super C212371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.fetchChapters(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchMindMap$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {0}, m86455l = {156}, m86456m = "fetchMindMap", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C212381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212381(Continuation<? super C212381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.fetchMindMap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchSmartNote$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {0}, m86455l = {78}, m86456m = "fetchSmartNote", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C212391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212391(Continuation<? super C212391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.fetchSmartNote(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$fetchTranscript$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {0}, m86455l = {113}, m86456m = "fetchTranscript", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C212401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212401(Continuation<? super C212401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.fetchTranscript(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$getAINoteDetail$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {0}, m86455l = {58}, m86456m = "getAINoteDetail", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C212411 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212411(Continuation<? super C212411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.getAINoteDetail(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.detail.NoteDetailViewModel$unCollectNote$1 */
    /* JADX INFO: compiled from: NoteDetailViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.detail.NoteDetailViewModel", m86453f = "NoteDetailViewModel.kt", m86454i = {}, m86455l = {70}, m86456m = "unCollectNote", m86457n = {}, m86458s = {})
    public static final class C212441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212441(Continuation<? super C212441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoteDetailViewModel.this.unCollectNote(0L, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<AINoteItem>> getNoteDetailInfo() {
        return this.noteDetailInfo;
    }

    @NotNull
    public final MutableLiveData<List<TranscriptItem>> getTranscriptItems() {
        return this.transcriptItems;
    }

    @NotNull
    public final MutableLiveData<String> getSmartNoteContent() {
        return this.smartNoteContent;
    }

    @NotNull
    public final MutableLiveData<MindMapNode> getMindMapContent() {
        return this.mindMapContent;
    }

    @NotNull
    public final MutableLiveData<List<ChapterItem>> getChapterItems() {
        return this.chapterItems;
    }

    @NotNull
    public final MutableLiveData<String> getNoteBgTheme() {
        return this.noteBgTheme;
    }

    @NotNull
    public final MutableLiveData<Long> getPlaybackPositionMs() {
        return this.playbackPositionMs;
    }

    /* JADX INFO: renamed from: isInitialStatusDone, reason: from getter */
    public final boolean getIsInitialStatusDone() {
        return this.isInitialStatusDone;
    }

    public final void setInitialStatusDone(boolean z) {
        this.isInitialStatusDone = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAINoteDetail(long j, @NotNull Continuation<? super Unit> continuation) {
        C212411 c212411;
        NoteDetailViewModel noteDetailViewModel;
        if (continuation instanceof C212411) {
            c212411 = (C212411) continuation;
            int i = c212411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212411.label = i - Integer.MIN_VALUE;
            } else {
                c212411 = new C212411(continuation);
            }
        }
        Object noteDetail = c212411.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212411.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(noteDetail);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c212411.L$0 = this;
            c212411.label = 1;
            noteDetail = aINoteRepository.getNoteDetail(j, c212411);
            if (noteDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
            noteDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noteDetailViewModel = (NoteDetailViewModel) c212411.L$0;
            ResultKt.throwOnFailure(noteDetail);
        }
        BaseResponse baseResponse = (BaseResponse) noteDetail;
        noteDetailViewModel.noteDetailInfo.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, baseResponse != null ? (AINoteItem) baseResponse.getData() : null, false, 8, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteNote(long j, @NotNull Continuation<? super Boolean> continuation) {
        C212351 c212351;
        DeleteResponse deleteResponse;
        if (continuation instanceof C212351) {
            c212351 = (C212351) continuation;
            int i = c212351.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212351.label = i - Integer.MIN_VALUE;
            } else {
                c212351 = new C212351(continuation);
            }
        }
        Object objDeleteNote = c212351.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212351.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDeleteNote);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c212351.label = 1;
            objDeleteNote = aINoteRepository.deleteNote(j, c212351);
            if (objDeleteNote == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDeleteNote);
        }
        BaseResponse baseResponse = (BaseResponse) objDeleteNote;
        return Boxing.boxBoolean((baseResponse == null || (deleteResponse = (DeleteResponse) baseResponse.getData()) == null) ? false : Intrinsics.areEqual(deleteResponse.getSuccess(), Boxing.boxBoolean(true)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collectNote(long j, @NotNull Continuation<? super Long> continuation) {
        C212341 c212341;
        CollectResponse collectResponse;
        if (continuation instanceof C212341) {
            c212341 = (C212341) continuation;
            int i = c212341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212341.label = i - Integer.MIN_VALUE;
            } else {
                c212341 = new C212341(continuation);
            }
        }
        Object objCollectNote = c212341.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212341.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCollectNote);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c212341.label = 1;
            objCollectNote = aINoteRepository.collectNote(j, c212341);
            if (objCollectNote == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCollectNote);
        }
        BaseResponse baseResponse = (BaseResponse) objCollectNote;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || (collectResponse = (CollectResponse) baseResponse.getData()) == null) {
            return null;
        }
        return collectResponse.getId();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object unCollectNote(long j, @NotNull Continuation<? super Boolean> continuation) {
        C212441 c212441;
        if (continuation instanceof C212441) {
            c212441 = (C212441) continuation;
            int i = c212441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212441.label = i - Integer.MIN_VALUE;
            } else {
                c212441 = new C212441(continuation);
            }
        }
        Object objUnCollectNote = c212441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUnCollectNote);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c212441.label = 1;
            objUnCollectNote = aINoteRepository.unCollectNote(j, c212441);
            if (objUnCollectNote == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objUnCollectNote);
        }
        BaseResponse baseResponse = (BaseResponse) objUnCollectNote;
        return Boxing.boxBoolean(baseResponse != null && baseResponse.getIsSuccessful());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchSmartNote(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C212391 c212391;
        NoteDetailViewModel noteDetailViewModel;
        if (continuation instanceof C212391) {
            c212391 = (C212391) continuation;
            int i = c212391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212391.label = i - Integer.MIN_VALUE;
            } else {
                c212391 = new C212391(continuation);
            }
        }
        Object objWithContext = c212391.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                if (this.isInitialStatusDone) {
                    this.smartNoteContent.postValue("");
                }
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            NoteDetailViewModel$fetchSmartNote$markdown$1 noteDetailViewModel$fetchSmartNote$markdown$1 = new NoteDetailViewModel$fetchSmartNote$markdown$1(str, this, null);
            c212391.L$0 = this;
            c212391.label = 1;
            objWithContext = BuildersKt.withContext(io2, noteDetailViewModel$fetchSmartNote$markdown$1, c212391);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            noteDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noteDetailViewModel = (NoteDetailViewModel) c212391.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        noteDetailViewModel.smartNoteContent.postValue((String) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String buildSmartNoteMarkdown(CustomPromptResponse response) {
        String string;
        String result;
        String result2;
        List<CustomPromptItem> customPrompt = response.getCustomPrompt();
        if (customPrompt == null) {
            customPrompt = CollectionsKt__CollectionsKt.emptyList();
        }
        List<CustomPromptItem> list = customPrompt;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((CustomPromptItem) obj).getName(), obj);
        }
        StringBuilder sb = new StringBuilder();
        CustomPromptItem customPromptItem = (CustomPromptItem) linkedHashMap.get(CustomPromptItem.TITLE_SUMMARY);
        if (customPromptItem == null || (string = customPromptItem.getResult()) == null) {
            string = Resource.getString(R$string.note_detail_summary_title);
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(string))) {
                string = null;
            }
            if (string == null) {
            }
        }
        CustomPromptItem customPromptItem2 = (CustomPromptItem) linkedHashMap.get(CustomPromptItem.TEXT_SUMMARY);
        if (customPromptItem2 != null && (result2 = customPromptItem2.getResult()) != null) {
            sb.append("## ");
            sb.append(string);
            sb.append("\n\n");
            sb.append(result2);
            sb.append("\n\n");
        }
        CustomPromptItem customPromptItem3 = (CustomPromptItem) linkedHashMap.get(CustomPromptItem.MIND_NOTE);
        if (customPromptItem3 != null && (result = customPromptItem3.getResult()) != null) {
            sb.append(result);
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchTranscript(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C212401 c212401;
        NoteDetailViewModel noteDetailViewModel;
        if (continuation instanceof C212401) {
            c212401 = (C212401) continuation;
            int i = c212401.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212401.label = i - Integer.MIN_VALUE;
            } else {
                c212401 = new C212401(continuation);
            }
        }
        Object objWithContext = c212401.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212401.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                if (this.isInitialStatusDone) {
                    this.transcriptItems.postValue(CollectionsKt__CollectionsKt.emptyList());
                }
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            NoteDetailViewModel$fetchTranscript$items$1 noteDetailViewModel$fetchTranscript$items$1 = new NoteDetailViewModel$fetchTranscript$items$1(str, this, null);
            c212401.L$0 = this;
            c212401.label = 1;
            objWithContext = BuildersKt.withContext(io2, noteDetailViewModel$fetchTranscript$items$1, c212401);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            noteDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noteDetailViewModel = (NoteDetailViewModel) c212401.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        noteDetailViewModel.transcriptItems.postValue((List) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchChapters(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C212371 c212371;
        NoteDetailViewModel noteDetailViewModel;
        if (continuation instanceof C212371) {
            c212371 = (C212371) continuation;
            int i = c212371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212371.label = i - Integer.MIN_VALUE;
            } else {
                c212371 = new C212371(continuation);
            }
        }
        Object objWithContext = c212371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                if (this.isInitialStatusDone) {
                    this.chapterItems.postValue(CollectionsKt__CollectionsKt.emptyList());
                }
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            NoteDetailViewModel$fetchChapters$chapters$1 noteDetailViewModel$fetchChapters$chapters$1 = new NoteDetailViewModel$fetchChapters$chapters$1(str, null);
            c212371.L$0 = this;
            c212371.label = 1;
            objWithContext = BuildersKt.withContext(io2, noteDetailViewModel$fetchChapters$chapters$1, c212371);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            noteDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noteDetailViewModel = (NoteDetailViewModel) c212371.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        noteDetailViewModel.chapterItems.postValue((List) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchMindMap(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C212381 c212381;
        NoteDetailViewModel noteDetailViewModel;
        if (continuation instanceof C212381) {
            c212381 = (C212381) continuation;
            int i = c212381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212381.label = i - Integer.MIN_VALUE;
            } else {
                c212381 = new C212381(continuation);
            }
        }
        Object objWithContext = c212381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                if (this.isInitialStatusDone) {
                    this.mindMapContent.postValue(null);
                }
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            NoteDetailViewModel$fetchMindMap$node$1 noteDetailViewModel$fetchMindMap$node$1 = new NoteDetailViewModel$fetchMindMap$node$1(str, null);
            c212381.L$0 = this;
            c212381.label = 1;
            objWithContext = BuildersKt.withContext(io2, noteDetailViewModel$fetchMindMap$node$1, c212381);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            noteDetailViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noteDetailViewModel = (NoteDetailViewModel) c212381.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        noteDetailViewModel.mindMapContent.postValue((MindMapNode) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object editNoteTitleInfo(long j, @Nullable String str, @Nullable String str2, @NotNull Continuation<? super Boolean> continuation) {
        C212361 c212361;
        if (continuation instanceof C212361) {
            c212361 = (C212361) continuation;
            int i = c212361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212361.label = i - Integer.MIN_VALUE;
            } else {
                c212361 = new C212361(continuation);
            }
        }
        C212361 c2123612 = c212361;
        Object objEditNoteTitleInfo = c2123612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2123612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objEditNoteTitleInfo);
            AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
            c2123612.label = 1;
            objEditNoteTitleInfo = aINoteRepository.editNoteTitleInfo(j, str, str2, c2123612);
            if (objEditNoteTitleInfo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEditNoteTitleInfo);
        }
        BaseResponse baseResponse = (BaseResponse) objEditNoteTitleInfo;
        return Boxing.boxBoolean(baseResponse != null && baseResponse.getIsSuccessful());
    }

    public final List<TranscriptSubSegment> splitWordsIntoSegments(List<TranscriptWord> words) {
        char[] cArr = {12290, 65292, 65281, 65311, 65307, 12289, 65306, DinamicTokenizer.TokenCMA, '!', '?', DinamicTokenizer.TokenSEM, ':'};
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<TranscriptWord> it = words.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TranscriptWord next = it.next();
            arrayList2.add(next);
            String text = next.getText();
            if (text == null) {
                text = "";
            }
            if (text.length() > 0 && ArraysKt___ArraysKt.contains(cArr, StringsKt___StringsKt.last(text))) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1<TranscriptWord, CharSequence>() { // from class: com.tmall.campus.ainote.detail.NoteDetailViewModel.splitWordsIntoSegments.1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final CharSequence invoke(@NotNull TranscriptWord it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        String text2 = it2.getText();
                        return text2 == null ? "" : text2;
                    }
                }, 30, null);
                Long start = ((TranscriptWord) CollectionsKt___CollectionsKt.first((List) arrayList2)).getStart();
                long jLongValue = start != null ? start.longValue() : 0L;
                Long end = ((TranscriptWord) CollectionsKt___CollectionsKt.last((List) arrayList2)).getEnd();
                arrayList.add(new TranscriptSubSegment(strJoinToString$default, jLongValue, end != null ? end.longValue() : 0L, CollectionsKt___CollectionsKt.toList(arrayList2)));
                arrayList2.clear();
            }
        }
        if (!arrayList2.isEmpty()) {
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1<TranscriptWord, CharSequence>() { // from class: com.tmall.campus.ainote.detail.NoteDetailViewModel.splitWordsIntoSegments.2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull TranscriptWord it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    String text2 = it2.getText();
                    return text2 == null ? "" : text2;
                }
            }, 30, null);
            Long start2 = ((TranscriptWord) CollectionsKt___CollectionsKt.first((List) arrayList2)).getStart();
            long jLongValue2 = start2 != null ? start2.longValue() : 0L;
            Long end2 = ((TranscriptWord) CollectionsKt___CollectionsKt.last((List) arrayList2)).getEnd();
            arrayList.add(new TranscriptSubSegment(strJoinToString$default2, jLongValue2, end2 != null ? end2.longValue() : 0L, CollectionsKt___CollectionsKt.toList(arrayList2)));
        }
        return arrayList;
    }
}
