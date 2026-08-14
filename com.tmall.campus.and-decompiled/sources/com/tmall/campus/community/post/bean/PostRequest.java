package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.UUIDGenerator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001d¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostRequest;", "", "()V", "audioFile", "Lcom/tmall/campus/photoselector/MediaFile;", "getAudioFile", "()Lcom/tmall/campus/photoselector/MediaFile;", "setAudioFile", "(Lcom/tmall/campus/photoselector/MediaFile;)V", "audioMediaItem", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;", "getAudioMediaItem", "()Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;", "setAudioMediaItem", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioMediaItem;)V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "idempotentId", "getIdempotentId", "setIdempotentId", "mediaFiles", "", "getMediaFiles", "()Ljava/util/List;", "setMediaFiles", "(Ljava/util/List;)V", "mediaList", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItem;", "getMediaList", "setMediaList", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class PostRequest {

    @Nullable
    private MediaFile audioFile;

    @Nullable
    private CustomPostLocalRequest.AudioMediaItem audioMediaItem;

    @Nullable
    private String id;

    @NotNull
    private String idempotentId = UUIDGenerator.INSTANCE.newOne();

    @Nullable
    private List<MediaFile> mediaFiles;

    @Nullable
    private List<CustomPostLocalRequest.MediaItem> mediaList;

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    @NotNull
    public final String getIdempotentId() {
        return this.idempotentId;
    }

    public final void setIdempotentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idempotentId = str;
    }

    @Nullable
    public final List<CustomPostLocalRequest.MediaItem> getMediaList() {
        return this.mediaList;
    }

    public final void setMediaList(@Nullable List<CustomPostLocalRequest.MediaItem> list) {
        this.mediaList = list;
    }

    @Nullable
    public final CustomPostLocalRequest.AudioMediaItem getAudioMediaItem() {
        return this.audioMediaItem;
    }

    public final void setAudioMediaItem(@Nullable CustomPostLocalRequest.AudioMediaItem audioMediaItem) {
        this.audioMediaItem = audioMediaItem;
    }

    @Nullable
    public final List<MediaFile> getMediaFiles() {
        return this.mediaFiles;
    }

    public final void setMediaFiles(@Nullable List<MediaFile> list) {
        this.mediaFiles = list;
    }

    @Nullable
    public final MediaFile getAudioFile() {
        return this.audioFile;
    }

    public final void setAudioFile(@Nullable MediaFile mediaFile) {
        this.audioFile = mediaFile;
    }
}
