package com.taobao.android.dinamicx.videoc.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXVideoManager<VideoData, Video> {
    void addToCurrent(@NonNull String str, @NonNull Video video);

    Collection<Video> appendVideoData(@NonNull String str, @NonNull VideoData videodata);

    Collection<Video> batchAppendVideoData(@NonNull String str, @NonNull List<VideoData> list);

    List<Video> clearQueue(@NonNull String str);

    Map<String, List<Video>> clearQueue();

    boolean containsVideo(@NonNull String str, @NonNull Video video);

    @Nullable
    List<Video> currentVideo(@NonNull String str);

    Collection<Video> deleteVideoData(@NonNull String str, @NonNull VideoData videodata);

    VideoExtraData<VideoData> getVideoExtraData(@NonNull String str, @NonNull Video video);

    int getVideoPositionInContainer(@NonNull String str, @NonNull Video video);

    List<Video> getVideos(@NonNull String str);

    boolean isLoop();

    Video lastVideoInQueue(@NonNull String str);

    Video nextVideo(@NonNull String str, @NonNull Video video);

    Video peekNextVideo(@NonNull String str, @NonNull Video video);

    Video reLoopToFirst(@NonNull String str);

    Collection<Video> refreshQueue(@NonNull String str, @NonNull List<VideoData> list);

    void removeFromCurrent(@NonNull String str, @NonNull Video video);

    Collection<String> scenes();

    Video skipCurrentVideo(@NonNull String str, @NonNull Video video);

    public static class VideoExtraData<VideoData> {

        @NonNull
        private final VideoData videoData;

        public VideoExtraData(@NonNull VideoData videodata) {
            this.videoData = videodata;
        }

        @NonNull
        public VideoData getVideoData() {
            return this.videoData;
        }
    }
}
