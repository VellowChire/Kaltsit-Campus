package com.tmall.campus.ainote.api;

import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.AINoteListResponse;
import com.tmall.campus.ainote.bean.CollectResponse;
import com.tmall.campus.ainote.bean.DeleteResponse;
import com.tmall.campus.ainote.bean.NoteCourseResponse;
import com.tmall.campus.ainote.bean.TaskEndResponse;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(JB\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001c\u0010\u001aJ\"\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001e\u0010\u001aJ\"\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001f\u0010\u001aJ6\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b!\u0010\"R\u001c\u0010%\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/ainote/api/AINoteRepository;", "", "", "tab", "", "courseName", "pageNum", "pageSize", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ainote/bean/AINoteListResponse;", "getAINoteList", "(ILjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scene", "homepageHavanaId", "Lcom/tmall/campus/ainote/bean/NoteCourseResponse;", "getAllNoteCourses", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "noteId", "audioDurationMs", "groupName", "Lcom/tmall/campus/ainote/bean/TaskEndResponse;", "endAudioTransTask", "(JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "getNoteDetail", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/ainote/bean/DeleteResponse;", "deleteNote", "Lcom/tmall/campus/ainote/bean/CollectResponse;", "collectNote", "unCollectNote", "title", "editNoteTitleInfo", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/ainote/api/AINoteApiService;", "kotlin.jvm.PlatformType", "aiNoteApiService", "Lcom/tmall/campus/ainote/api/AINoteApiService;", "<init>", "()V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AINoteRepository {

    @NotNull
    public static final AINoteRepository INSTANCE = new AINoteRepository();
    public static final AINoteApiService aiNoteApiService = (AINoteApiService) APICenter.get().create(AINoteApiService.class);

    @Nullable
    public final Object getAINoteList(int i, @Nullable String str, int i2, int i3, @NotNull Continuation<? super BaseResponse<AINoteListResponse>> continuation) {
        APICall<AINoteListResponse> aINoteList = aiNoteApiService.getAINoteList(i, str, i2, i3);
        if (aINoteList == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aINoteList, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getAllNoteCourses(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super BaseResponse<NoteCourseResponse>> continuation) {
        APICall<NoteCourseResponse> allNoteCourses = aiNoteApiService.getAllNoteCourses(str, str2);
        if (allNoteCourses == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(allNoteCourses, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object endAudioTransTask(long j, long j2, @Nullable String str, @NotNull Continuation<? super BaseResponse<TaskEndResponse>> continuation) {
        APICall<TaskEndResponse> aPICallEndAudioTransTask = aiNoteApiService.endAudioTransTask(j, j2, str);
        if (aPICallEndAudioTransTask == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallEndAudioTransTask, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getNoteDetail(long j, @NotNull Continuation<? super BaseResponse<AINoteItem>> continuation) {
        APICall<AINoteItem> noteDetail = aiNoteApiService.getNoteDetail(j);
        if (noteDetail == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(noteDetail, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object deleteNote(long j, @NotNull Continuation<? super BaseResponse<DeleteResponse>> continuation) {
        APICall<DeleteResponse> aPICallDeleteNote = aiNoteApiService.deleteNote(j);
        if (aPICallDeleteNote == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallDeleteNote, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object collectNote(long j, @NotNull Continuation<? super BaseResponse<CollectResponse>> continuation) {
        APICall<CollectResponse> aPICallCollectNote = aiNoteApiService.collectNote(j);
        if (aPICallCollectNote == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallCollectNote, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object unCollectNote(long j, @NotNull Continuation<? super BaseResponse<DeleteResponse>> continuation) {
        APICall<DeleteResponse> aPICallUnCollectNote = aiNoteApiService.unCollectNote(j);
        if (aPICallUnCollectNote == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallUnCollectNote, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object editNoteTitleInfo(long j, @Nullable String str, @Nullable String str2, @NotNull Continuation<? super BaseResponse<DeleteResponse>> continuation) {
        APICall<DeleteResponse> aPICallEditNoteTitleInfo = aiNoteApiService.editNoteTitleInfo(j, str, str2);
        if (aPICallEditNoteTitleInfo == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallEditNoteTitleInfo, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
