package com.taobao.android.dinamicx.videoc.core.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.IDXApmManager;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.IDXVideoManager;
import com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoContainerListener;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoController<VideoData, Video> implements IDXVideoController<VideoData, Video>, IDXApmManager.IDXApmEventListener {
    public static final int PLAY_CONTROL_MAX_FINDING_COUNT = 3;
    protected final boolean enableAutoSkipReplay;

    @NonNull
    protected final DXVideoControlConfig<VideoData> mConfig;

    @NonNull
    protected final WeakReference<RecyclerView> mContainer;
    private int mFindingCount = 0;
    private Handler mMainHandler;

    @NonNull
    protected final IDXVideoManager<VideoData, Video> mVideoManager;

    @NonNull
    protected final IDXVideoNotifier<Video> mVideoNotifier;

    @Nullable
    private final VideoPlayValidator<VideoData, Video> mVideoPlayValidator;

    public interface VideoPlayValidator<VideoData, Video> {
        boolean onValidateVideoPlay(@NonNull Video video, @Nullable IDXVideoManager.VideoExtraData<VideoData> videoExtraData);
    }

    public DXVideoController(@NonNull RecyclerView recyclerView, @NonNull IDXVideoManager<VideoData, Video> iDXVideoManager, @NonNull IDXVideoNotifier<Video> iDXVideoNotifier, @NonNull DXVideoControlConfig<VideoData> dXVideoControlConfig, @Nullable VideoPlayValidator<VideoData, Video> videoPlayValidator) {
        this.mContainer = new WeakReference<>(recyclerView);
        this.mVideoManager = iDXVideoManager;
        this.mVideoNotifier = iDXVideoNotifier;
        this.mConfig = dXVideoControlConfig;
        this.mVideoPlayValidator = videoPlayValidator;
        this.enableAutoSkipReplay = dXVideoControlConfig.isEnableAutoSkipReplay();
        if (dXVideoControlConfig.isEnableAutoClearVideo()) {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    DXVideoController.this.clearVideos();
                }
            });
        }
        if (dXVideoControlConfig.isAutoHandleApplicationEvent()) {
            DinamicXEngine.registerApmEventListener(this);
        }
    }

    @Override // com.taobao.android.dinamicx.IDXApmManager.IDXApmEventListener
    public void onEvent(int i) {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXVideoController", "receive apm event: " + i + "; at thread " + Thread.currentThread().getName());
        }
        if (i == 2) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<String> it = DXVideoController.this.mVideoManager.scenes().iterator();
                    while (it.hasNext()) {
                        DXVideoController.this.tryReplay(null, it.next());
                    }
                }
            });
        } else if (i == 1) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.3
                @Override // java.lang.Runnable
                public void run() {
                    String next;
                    List<Video> listCurrentVideo;
                    Iterator<String> it = DXVideoController.this.mVideoManager.scenes().iterator();
                    while (it.hasNext() && (listCurrentVideo = DXVideoController.this.mVideoManager.currentVideo((next = it.next()))) != null && !listCurrentVideo.isEmpty()) {
                        for (Video video : listCurrentVideo) {
                            if (DXVideoController.this.mVideoNotifier.isVideoPlaying(video)) {
                                DXVideoController dXVideoController = DXVideoController.this;
                                dXVideoController.mVideoNotifier.notifyVideoStop(dXVideoController, video, next);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public Collection<String> scenes() {
        return this.mVideoManager.scenes();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public List<Video> getVideos(@NonNull String str) {
        return this.mVideoManager.getVideos(str);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void clearVideos() {
        try {
            if (!isMainThread()) {
                postClearVideo();
                return;
            }
            for (Map.Entry<String, List<Video>> entry : this.mVideoManager.clearQueue().entrySet()) {
                Iterator<Video> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    this.mVideoNotifier.notifyVideoStop(this, it.next(), entry.getKey());
                }
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void clearVideos(@NonNull String str) {
        try {
            if (!isMainThread()) {
                postClearVideo(str);
                return;
            }
            Iterator<Video> it = this.mVideoManager.clearQueue(str).iterator();
            while (it.hasNext()) {
                this.mVideoNotifier.notifyVideoStop(this, it.next(), str);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void appendVideo(@NonNull VideoData videodata, @NonNull String str) {
        List<Video> videos;
        Video next;
        List<Video> listCurrentVideo;
        try {
            if (!isMainThread()) {
                postAppendVideo(videodata, str);
                return;
            }
            Collection<Video> collectionAppendVideoData = this.mVideoManager.appendVideoData(str, videodata);
            if (this.mConfig.getPlayControlOrder() == 2 && (videos = this.mVideoManager.getVideos(str)) != null) {
                Iterator<Video> it = videos.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    IDXVideoManager.VideoExtraData<VideoData> videoExtraData = this.mVideoManager.getVideoExtraData(str, next);
                    if (videoExtraData != null && videoExtraData.getVideoData() == videodata) {
                        break;
                    }
                }
                if (next != null) {
                    if (this.mVideoNotifier.remainingVideoCount() == 0 && (listCurrentVideo = this.mVideoManager.currentVideo(str)) != null && !listCurrentVideo.isEmpty()) {
                        Iterator<Video> it2 = listCurrentVideo.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Video next2 = it2.next();
                            if (this.mVideoNotifier.isVideoPlaying(next2)) {
                                this.mVideoManager.removeFromCurrent(str, next2);
                                this.mVideoNotifier.notifyVideoStop(this, next2, str);
                                break;
                            }
                        }
                    }
                    if (this.mVideoNotifier.remainingVideoCount() > 0) {
                        this.mVideoManager.addToCurrent(str, next);
                        this.mVideoNotifier.notifyVideoPlay(this, next, str);
                        return;
                    }
                    return;
                }
            }
            resetFindingCount();
            tryReplay(collectionAppendVideoData, str);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void batchAppendVideo(@NonNull List<VideoData> list, @NonNull String str) {
        try {
            if (!isMainThread()) {
                postBatchAppendVideo(list, str);
                return;
            }
            if (list.isEmpty()) {
                return;
            }
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXVideoController", "start batchAppendVideo data size: " + list.size());
            }
            Collection<Video> collectionBatchAppendVideoData = this.mVideoManager.batchAppendVideoData(str, list);
            if (this.mConfig.getPlayControlOrder() == 2) {
                playNewestVideo(str);
            } else {
                resetFindingCount();
                tryReplay(collectionBatchAppendVideoData, str);
            }
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXVideoController", "end batchAppendVideo");
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void deleteVideo(@NonNull VideoData videodata, @NonNull String str) {
        deleteVideo(videodata, str, true);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void deleteVideo(@NonNull VideoData videodata, @NonNull String str, boolean z) {
        try {
            if (!isMainThread()) {
                postDeleteVideo(videodata, str);
                return;
            }
            Collection<Video> collectionDeleteVideoData = this.mVideoManager.deleteVideoData(str, videodata);
            if (collectionDeleteVideoData == null && this.enableAutoSkipReplay) {
                return;
            }
            tryReplay(collectionDeleteVideoData, str, z);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void playNextVideo(@NonNull Video video, @NonNull String str) {
        playNextVideo(video, str, false);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoController
    public void skipToNextVideo(@NonNull Video video, @NonNull String str) {
        try {
            if (!isMainThread()) {
                postSkipToNextVideo(video, str);
                return;
            }
            this.mVideoNotifier.removePlayingVideo(video);
            Video nextPlayVideo = getNextPlayVideo(video, str);
            this.mVideoManager.skipCurrentVideo(str, video);
            if (nextPlayVideo == null || nextPlayVideo == video) {
                return;
            }
            notifyVideoPlay(str, nextPlayVideo);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private void playNextVideo(@NonNull Video video, @NonNull String str, boolean z) {
        Video nextPlayVideo;
        try {
            if (!isMainThread()) {
                postPlayNextVideo(video, str);
                return;
            }
            if (z && this.mVideoNotifier.isVideoPlaying(video)) {
                this.mVideoNotifier.notifyVideoStop(this, video, str);
            } else {
                this.mVideoNotifier.removePlayingVideo(video);
            }
            ViewParent viewParent = (RecyclerView) this.mContainer.get();
            if ((viewParent instanceof IDXVideoContainerListener) && this.mVideoManager.lastVideoInQueue(str) == video) {
                ((IDXVideoContainerListener) viewParent).onDidFinishPlayingLastItem(this.mVideoManager.getVideoPositionInContainer(str, video), this.mVideoManager.isLoop(), str, new HashMap());
            }
            if (this.mConfig.getPlayControlOrder() == 3) {
                nextPlayVideo = this.mVideoManager.reLoopToFirst(str);
            } else {
                nextPlayVideo = getNextPlayVideo(video, str);
            }
            if (nextPlayVideo == null) {
                resetFindingCount();
            } else {
                notifyVideoPlay(str, nextPlayVideo);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private Video getNextPlayVideo(@NonNull Video video, @NonNull String str) {
        Video videoNextVideo = this.mVideoManager.nextVideo(str, video);
        if (videoNextVideo == null) {
            return null;
        }
        while (videoNextVideo != null && this.mVideoNotifier.isVideoPlaying(videoNextVideo)) {
            Video videoPeekNextVideo = this.mVideoManager.peekNextVideo(str, videoNextVideo);
            if (videoPeekNextVideo != null && videoPeekNextVideo == videoNextVideo) {
                break;
            }
            videoNextVideo = videoPeekNextVideo;
        }
        return videoNextVideo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryReplay(Collection<Video> collection, String str) {
        tryReplay(collection, str, true);
    }

    private void tryReplay(Collection<Video> collection, String str, boolean z) {
        List<Video> listCurrentVideo;
        if (collection != null) {
            for (Video video : collection) {
                if (this.mVideoNotifier.isVideoPlaying(video) && !this.mVideoManager.containsVideo(str, video)) {
                    this.mVideoNotifier.notifyVideoStop(this, video, str);
                }
            }
        }
        if (z && (listCurrentVideo = this.mVideoManager.currentVideo(str)) != null) {
            Iterator<Video> it = listCurrentVideo.iterator();
            while (it.hasNext()) {
                Video next = it.next();
                notifyVideoPlay(str, next);
                while (this.mVideoNotifier.remainingVideoCount() > 0 && (next = this.mVideoManager.peekNextVideo(str, next)) != null && !this.mVideoNotifier.isVideoPlaying(next) && !isMaxFindingCount()) {
                    notifyVideoPlay(str, next);
                }
            }
        }
    }

    public void playNewestVideo(@NonNull String str) {
        Video videoLastVideoInQueue;
        List<Video> listCurrentVideo;
        if (this.mVideoManager.getVideos(str) == null || (videoLastVideoInQueue = this.mVideoManager.lastVideoInQueue(str)) == null) {
            return;
        }
        if (this.mVideoNotifier.remainingVideoCount() == 0 && (listCurrentVideo = this.mVideoManager.currentVideo(str)) != null && !listCurrentVideo.isEmpty()) {
            Iterator<Video> it = listCurrentVideo.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Video next = it.next();
                if (this.mVideoNotifier.isVideoPlaying(next) && next != videoLastVideoInQueue) {
                    this.mVideoManager.removeFromCurrent(str, next);
                    this.mVideoNotifier.notifyVideoStop(this, next, str);
                    break;
                }
            }
        }
        if (this.mVideoNotifier.remainingVideoCount() > 0) {
            this.mVideoManager.addToCurrent(str, videoLastVideoInQueue);
            this.mVideoNotifier.notifyVideoPlay(this, videoLastVideoInQueue, str);
        }
    }

    private void notifyVideoPlay(@NonNull String str, @NonNull Video video) {
        if (DXConfigCenter.isEnableVideoPlayValidate()) {
            increaseFindingCount();
            if (!onValidateVideoPlay(str, video)) {
                if (isMaxFindingCount()) {
                    return;
                }
                playNextVideo(video, str, true);
                return;
            } else {
                this.mVideoNotifier.notifyVideoPlay(this, video, str);
                resetFindingCount();
                return;
            }
        }
        this.mVideoNotifier.notifyVideoPlay(this, video, str);
    }

    public boolean onValidateVideoPlay(@NonNull String str, @NonNull Video video) {
        RecyclerView recyclerView = this.mContainer.get();
        if (this.mVideoPlayValidator == null || recyclerView == null || recyclerView.getScrollState() != 0) {
            return true;
        }
        return this.mVideoPlayValidator.onValidateVideoPlay(video, this.mVideoManager.getVideoExtraData(str, video));
    }

    public void increaseFindingCount() {
        if (DXConfigCenter.isEnableVideoPlayValidate()) {
            this.mFindingCount++;
        }
    }

    public void resetFindingCount() {
        if (DXConfigCenter.isEnableVideoPlayValidate()) {
            this.mFindingCount = 0;
        }
    }

    public boolean isMaxFindingCount() {
        return DXConfigCenter.isEnableVideoPlayValidate() && this.mFindingCount >= 3;
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private Handler getMainHandler() {
        if (this.mMainHandler == null) {
            this.mMainHandler = new Handler(Looper.getMainLooper());
        }
        return this.mMainHandler;
    }

    private void postClearVideo() {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.4
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.clearVideos();
            }
        });
    }

    private void postClearVideo(@NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.5
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.clearVideos(str);
            }
        });
    }

    private void postAppendVideo(@NonNull final VideoData videodata, @NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.appendVideo(videodata, str);
            }
        });
    }

    private void postBatchAppendVideo(@NonNull final List<VideoData> list, @NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.7
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.batchAppendVideo(list, str);
            }
        });
    }

    private void postDeleteVideo(@NonNull final VideoData videodata, @NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.deleteVideo(videodata, str);
            }
        });
    }

    private void postPlayNextVideo(@NonNull final Video video, @NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.playNextVideo(video, str);
            }
        });
    }

    private void postSkipToNextVideo(@NonNull final Video video, @NonNull final String str) {
        getMainHandler().post(new Runnable() { // from class: com.taobao.android.dinamicx.videoc.core.impl.DXVideoController.10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                DXVideoController.this.skipToNextVideo(video, str);
            }
        });
    }
}
