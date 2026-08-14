package com.taobao.android.dinamicx.videoc.core;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.videoc.core.IDXVideoManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractDXVideoManager<VideoData, Video> implements IDXVideoManager<VideoData, Video> {
    private final IDXVideoFinder<VideoData, Video> mDxVideoFinder;
    private final boolean mIsLoop;
    private final boolean mIsReversePlay;
    private final Comparator<VideoData> mNodeItemSorter;
    private final Map<String, Pair<List<VideoData>, IKeyedQueue<Video>>> mVideoQueues = new HashMap();
    private final Map<String, Map<Video, IDXVideoManager.VideoExtraData<VideoData>>> mVideoExtraData = new HashMap();

    public abstract List<VideoData> onAppendVideo(List<VideoData> list, VideoData videodata);

    public abstract List<VideoData> onBatchAppendVideo(List<VideoData> list, List<VideoData> list2);

    @NonNull
    public abstract IKeyedQueue<Video> onCreateVideoQueue();

    public abstract List<VideoData> onDeleteVideo(List<VideoData> list, VideoData videodata);

    public abstract List<Video> onFindOldVideos(@NonNull VideoData videodata, @NonNull List<VideoData> list, @NonNull IKeyedQueue<Video> iKeyedQueue);

    public abstract int onGetVideoIndexInContainer(@NonNull VideoData videodata);

    public abstract boolean shouldRefreshItem(@NonNull List<VideoData> list, @NonNull List<VideoData> list2);

    public AbstractDXVideoManager(IDXVideoFinder<VideoData, Video> iDXVideoFinder, Comparator<VideoData> comparator, boolean z, boolean z2) {
        this.mDxVideoFinder = iDXVideoFinder;
        this.mNodeItemSorter = comparator;
        this.mIsReversePlay = z;
        this.mIsLoop = z2;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Collection<String> scenes() {
        return this.mDxVideoFinder.scenes();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Collection<Video> refreshQueue(@NonNull String str, @NonNull List<VideoData> list) {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXVideoManager", "start refreshQueue videoDataSize: " + list.size());
        }
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        List<VideoData> arrayList = pair != null ? (List) pair.first : new ArrayList<>();
        IKeyedQueue<Video> iKeyedQueue = pair != null ? (IKeyedQueue) pair.second : null;
        if (list.size() > 1) {
            Collections.sort(list, this.mNodeItemSorter);
        }
        if (!shouldRefreshItem(arrayList, list)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXVideoManager", "end refreshQueue(not changed)");
            }
            return null;
        }
        resetVideoExtraData(str);
        IKeyedQueue<Video> iKeyedQueueCreateVideoQueue = createVideoQueue(str, list, arrayList, iKeyedQueue);
        this.mVideoQueues.put(str, new Pair<>(list, iKeyedQueueCreateVideoQueue));
        iKeyedQueueCreateVideoQueue.reset();
        if (iKeyedQueue == null) {
            iKeyedQueueCreateVideoQueue.addCurrent(0);
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXVideoManager", "end refreshQueue(oldQueue empty)");
            }
            return Collections.emptyList();
        }
        List<Video> listPeek = iKeyedQueue.peek();
        if (listPeek.isEmpty() && !iKeyedQueue.isEmpty()) {
            iKeyedQueueCreateVideoQueue.addCurrent(Math.max(0, iKeyedQueueCreateVideoQueue.indexOf(iKeyedQueue.get(iKeyedQueue.size() - 1)) + 1));
            Iterator<Video> it = iKeyedQueue.peekShifted().iterator();
            while (it.hasNext()) {
                iKeyedQueueCreateVideoQueue.skip(it.next());
            }
        }
        Iterator<Video> it2 = listPeek.iterator();
        while (it2.hasNext()) {
            iKeyedQueueCreateVideoQueue.addCurrent(Math.max(0, iKeyedQueueCreateVideoQueue.indexOf(it2.next())));
        }
        if (listPeek.isEmpty()) {
            iKeyedQueueCreateVideoQueue.addCurrent(0);
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXVideoManager", "end refreshQueue");
        }
        return iKeyedQueue.toList();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Map<String, List<Video>> clearQueue() {
        HashMap map = new HashMap();
        for (Map.Entry<String, Pair<List<VideoData>, IKeyedQueue<Video>>> entry : this.mVideoQueues.entrySet()) {
            map.put(entry.getKey(), ((IKeyedQueue) entry.getValue().second).toList());
        }
        this.mVideoQueues.clear();
        return map;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public List<Video> clearQueue(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        Pair<List<VideoData>, IKeyedQueue<Video>> pairRemove = this.mVideoQueues.remove(str);
        if (pairRemove != null) {
            arrayList.addAll(((IKeyedQueue) pairRemove.second).toList());
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public List<Video> getVideos(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        if (pair != null) {
            arrayList.addAll(((IKeyedQueue) pair.second).toList());
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Collection<Video> appendVideoData(@NonNull String str, @NonNull VideoData videodata) {
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        return refreshQueue(str, onAppendVideo(pair != null ? (List) pair.first : new ArrayList<>(), videodata));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Collection<Video> batchAppendVideoData(@NonNull String str, @NonNull List<VideoData> list) {
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        return refreshQueue(str, onBatchAppendVideo(pair != null ? (List) pair.first : new ArrayList<>(), list));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Collection<Video> deleteVideoData(@NonNull String str, @NonNull VideoData videodata) {
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        return refreshQueue(str, onDeleteVideo(pair != null ? (List) pair.first : new ArrayList<>(), videodata));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    @Nullable
    public List<Video> currentVideo(@NonNull String str) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return null;
        }
        return videoQueue.peek();
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public void addToCurrent(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return;
        }
        videoQueue.addCurrent(videoQueue.indexOf(video));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public void removeFromCurrent(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return;
        }
        videoQueue.removeCurrent(videoQueue.indexOf(video));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Video nextVideo(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return null;
        }
        return tryReLoopToNextVideo(video, videoQueue.shift(video), videoQueue);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Video peekNextVideo(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return null;
        }
        return tryReLoopToNextVideo(video, videoQueue.addNext(video), videoQueue);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Video skipCurrentVideo(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return null;
        }
        return videoQueue.remove(video);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public boolean containsVideo(@NonNull String str, @NonNull Video video) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        return videoQueue != null && videoQueue.indexOf(video) > -1;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Video lastVideoInQueue(@NonNull String str) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null) {
            return null;
        }
        return videoQueue.last();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public int getVideoPositionInContainer(@NonNull String str, @NonNull Video video) {
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        if (pair == null) {
            return -1;
        }
        List list = (List) pair.first;
        int iIntValue = ((IKeyedQueue) pair.second).keyOf(video).intValue();
        if (iIntValue < 0 || iIntValue >= list.size()) {
            return -1;
        }
        return onGetVideoIndexInContainer(list.get(iIntValue));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public boolean isLoop() {
        return this.mIsLoop;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public Video reLoopToFirst(@NonNull String str) {
        IKeyedQueue<Video> videoQueue = getVideoQueue(str);
        if (videoQueue == null || videoQueue.isEmpty()) {
            return null;
        }
        videoQueue.reset();
        videoQueue.addCurrent(0);
        return videoQueue.get(0);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoManager
    public IDXVideoManager.VideoExtraData<VideoData> getVideoExtraData(@NonNull String str, @NonNull Video video) {
        Map<Video, IDXVideoManager.VideoExtraData<VideoData>> map;
        if (DXConfigCenter.isEnableVideoPlayValidate() && (map = this.mVideoExtraData.get(str)) != null) {
            return map.get(video);
        }
        return null;
    }

    public IKeyedQueue<Video> createVideoQueue(String str, List<VideoData> list, List<VideoData> list2, IKeyedQueue<Video> iKeyedQueue) {
        IKeyedQueue<Video> iKeyedQueueOnCreateVideoQueue = onCreateVideoQueue();
        for (int i = 0; i < list.size(); i++) {
            VideoData videodata = list.get(i);
            List<Video> listOnFindOldVideos = (iKeyedQueue == null || list2.isEmpty()) ? null : onFindOldVideos(videodata, list2, iKeyedQueue);
            if (listOnFindOldVideos == null || listOnFindOldVideos.isEmpty()) {
                listOnFindOldVideos = this.mDxVideoFinder.findVideos(videodata, str);
            }
            if (listOnFindOldVideos != null && !listOnFindOldVideos.isEmpty()) {
                if (this.mIsReversePlay) {
                    Collections.reverse(listOnFindOldVideos);
                }
                iKeyedQueueOnCreateVideoQueue.push(i, listOnFindOldVideos);
                Iterator<Video> it = listOnFindOldVideos.iterator();
                while (it.hasNext()) {
                    putVideoExtraData(str, it.next(), new IDXVideoManager.VideoExtraData<>(videodata));
                }
            }
        }
        return iKeyedQueueOnCreateVideoQueue;
    }

    private Video tryReLoopToNextVideo(Video video, Video video2, IKeyedQueue<Video> iKeyedQueue) {
        if (!iKeyedQueue.contains(video)) {
            return null;
        }
        if (!this.mIsLoop || video2 != null || iKeyedQueue.isEmpty()) {
            return video2;
        }
        iKeyedQueue.reLoop();
        iKeyedQueue.addCurrent(0);
        return iKeyedQueue.get(0);
    }

    private IKeyedQueue<Video> getVideoQueue(@NonNull String str) {
        Pair<List<VideoData>, IKeyedQueue<Video>> pair = this.mVideoQueues.get(str);
        if (pair == null) {
            return null;
        }
        return (IKeyedQueue) pair.second;
    }

    private void putVideoExtraData(@NonNull String str, @NonNull Video video, @NonNull IDXVideoManager.VideoExtraData<VideoData> videoExtraData) {
        if (DXConfigCenter.isEnableVideoPlayValidate()) {
            Map<Video, IDXVideoManager.VideoExtraData<VideoData>> map = this.mVideoExtraData.get(str);
            if (map == null) {
                map = new HashMap<>();
                this.mVideoExtraData.put(str, map);
            }
            map.put(video, videoExtraData);
        }
    }

    private void resetVideoExtraData(@NonNull String str) {
        Map<Video, IDXVideoManager.VideoExtraData<VideoData>> map;
        if (DXConfigCenter.isEnableVideoPlayValidate() && (map = this.mVideoExtraData.get(str)) != null) {
            map.clear();
        }
    }
}
