package com.tmall.campus.ainote.api;

import com.tmall.campus.ainote.bean.AINoteItem;
import com.tmall.campus.ainote.bean.AINoteListResponse;
import com.tmall.campus.ainote.bean.CollectResponse;
import com.tmall.campus.ainote.bean.DeleteResponse;
import com.tmall.campus.ainote.bean.NoteCourseResponse;
import com.tmall.campus.ainote.bean.NoteTransTask;
import com.tmall.campus.ainote.bean.TaskEndResponse;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00032\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\nH'J\u001c\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J4\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\nH'J2\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\nH'J<\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00152\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0017\u001a\u00020\u0015H'J(\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00032\b\b\u0001\u0010\u001a\u001a\u00020\n2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\nH'J\u001c\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u001c\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ainote/api/AINoteApiService;", "", "collectNote", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/ainote/bean/CollectResponse;", "noteId", "", "createNoteTransTask", "Lcom/tmall/campus/ainote/bean/NoteTransTask;", "groupName", "", "deleteNote", "Lcom/tmall/campus/ainote/bean/DeleteResponse;", "editNoteTitleInfo", "title", "endAudioTransTask", "Lcom/tmall/campus/ainote/bean/TaskEndResponse;", "audioDurationMs", "getAINoteList", "Lcom/tmall/campus/ainote/bean/AINoteListResponse;", "tab", "", "pageNum", "pageSize", "getAllNoteCourses", "Lcom/tmall/campus/ainote/bean/NoteCourseResponse;", "scene", "homepageHavanaId", "getNoteDetail", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "unCollectNote", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface AINoteApiService {
    @API(value = "mtop.tmall.campus.content.note.collect", version = "1.0")
    @Nullable
    APICall<CollectResponse> collectNote(@Field("noteId") long noteId);

    @API(value = "mtop.tmall.campus.content.note.create", version = "1.0")
    @Nullable
    APICall<NoteTransTask> createNoteTransTask(@Field("groupName") @Nullable String groupName);

    @API(value = "mtop.tmall.campus.content.note.delete", version = "1.0")
    @Nullable
    APICall<DeleteResponse> deleteNote(@Field("noteId") long noteId);

    @API(value = "mtop.tmall.campus.content.note.edit", version = "1.0")
    @Nullable
    APICall<DeleteResponse> editNoteTitleInfo(@Field("noteId") long noteId, @Field("title") @Nullable String title, @Field("groupName") @Nullable String groupName);

    @API(value = "mtop.tmall.campus.content.note.end", version = "1.0")
    @Nullable
    APICall<TaskEndResponse> endAudioTransTask(@Field("noteId") long noteId, @Field("audioDurationMs") long audioDurationMs, @Field("groupName") @Nullable String groupName);

    @API(value = "mtop.tmall.campus.content.note.list", version = "1.0")
    @Nullable
    APICall<AINoteListResponse> getAINoteList(@Field("tab") int tab, @Field("groupName") @Nullable String groupName, @Field("pageNo") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.note.courses", version = "1.0")
    @Nullable
    APICall<NoteCourseResponse> getAllNoteCourses(@Field("scene") @NotNull String scene, @Field("homepageHavanaId") @Nullable String homepageHavanaId);

    @API(value = "mtop.tmall.campus.content.note.detail", version = "1.0")
    @Nullable
    APICall<AINoteItem> getNoteDetail(@Field("noteId") long noteId);

    @API(value = "mtop.tmall.campus.content.note.uncollect", version = "1.0")
    @Nullable
    APICall<DeleteResponse> unCollectNote(@Field("id") long noteId);
}
