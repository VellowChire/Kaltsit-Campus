package com.taobao.android.dinamicx.videoc;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoControlConfig<VideoData> {
    public static final int DEFAULT_MAX_PLAYING_VIDEO = 1;
    public static final long DEFAULT_PLAY_DELAY = 300;
    public static final String DEFAULT_SCENE_NAME = "video";
    public static final float DEFAULT_VIEW_AREA_PERCENT = 0.8f;
    public static final int PLAY_ORDER_POSITIVE = 0;
    public static final int PLAY_ORDER_REVERSE = 1;
    private boolean autoHandleApplicationEvent;
    private boolean disableAttachStateChangeExpose;
    private boolean disableScrollListen;
    private boolean enableAutoClearVideo;
    private boolean enableAutoSkipReplay;
    private boolean enableScrollBatchExpose;
    private boolean enableScrollExpose;
    private boolean isRefreshVideoPlayControl;
    private int maxPlayingVideo;
    private long playDelay;
    private int playOrder;
    private Comparator<VideoData> videoSorter;
    private float viewAreaPercent;
    private final Map<String, List<Class<? extends DXWidgetNode>>> sceneClasses = new HashMap();
    private boolean isLoop = false;
    private int playControlOrder = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayOrder {
    }

    private DXVideoControlConfig() {
    }

    public static <VideoData> DXVideoControlConfig<VideoData> defaultConfigWithoutSorter() {
        return new DXVideoControlConfig().configViewAreaPercent(0.8f).configMaxPlayingVideo(1).configPlayDelay(300L).configPositiveTraverse(true);
    }

    public static DXVideoControlConfig<ViewExposeData> defaultConfig() {
        return defaultConfigWithoutSorter();
    }

    public DXVideoControlConfig<VideoData> configViewAreaPercent(float f) {
        if (f > 1.0f || f < 0.0f) {
            f = 0.8f;
        }
        this.viewAreaPercent = f;
        return this;
    }

    public DXVideoControlConfig<VideoData> configPlayDelay(long j) {
        this.playDelay = Math.max(j, 0L);
        return this;
    }

    public DXVideoControlConfig<VideoData> configRefreshVideoControl(boolean z) {
        this.isRefreshVideoPlayControl = z;
        return this;
    }

    @SafeVarargs
    public final DXVideoControlConfig<VideoData> configTypes(@NonNull String str, Class<? extends DXWidgetNode>... clsArr) {
        List<Class<? extends DXWidgetNode>> arrayList = this.sceneClasses.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.addAll(Arrays.asList(clsArr));
        this.sceneClasses.put(str, arrayList);
        return this;
    }

    @SafeVarargs
    public final DXVideoControlConfig<VideoData> configTypes(Class<? extends DXWidgetNode>... clsArr) {
        return configTypes("video", clsArr);
    }

    public DXVideoControlConfig<VideoData> configVideoSorter(@NonNull Comparator<VideoData> comparator) {
        this.videoSorter = comparator;
        return this;
    }

    @Deprecated
    public DXVideoControlConfig<VideoData> configPlayOrder(int i) {
        this.playOrder = i;
        return this;
    }

    public DXVideoControlConfig<VideoData> configPositiveTraverse(boolean z) {
        return configPlayOrder(!z ? 1 : 0);
    }

    public DXVideoControlConfig<VideoData> configMaxPlayingVideo(int i) {
        this.maxPlayingVideo = Math.max(1, i);
        return this;
    }

    public DXVideoControlConfig<VideoData> configPlayControlOrder(int i) {
        this.playControlOrder = i;
        return this;
    }

    public DXVideoControlConfig<VideoData> configLoopPlay(boolean z) {
        this.isLoop = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configDisableScrollListen(boolean z) {
        this.disableScrollListen = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configDisableAttachStateChangeExpose(boolean z) {
        this.disableAttachStateChangeExpose = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configScrollIdleExpose(boolean z) {
        this.enableScrollExpose = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configScrollIdleBatchExpose(boolean z) {
        this.enableScrollBatchExpose = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configEnableAutoClearVideo(boolean z) {
        this.enableAutoClearVideo = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configAutoHandleApplicationEvent(boolean z) {
        this.autoHandleApplicationEvent = z;
        return this;
    }

    public DXVideoControlConfig<VideoData> configAutoSkipReplay(boolean z) {
        this.enableAutoSkipReplay = z;
        return this;
    }

    public float getViewAreaPercent() {
        return this.viewAreaPercent;
    }

    public long getPlayDelay() {
        return this.playDelay;
    }

    public boolean getIsRefreshVideoPlayControl() {
        return this.isRefreshVideoPlayControl;
    }

    @NonNull
    public Map<String, List<Class<? extends DXWidgetNode>>> getSceneClasses() {
        return this.sceneClasses;
    }

    public DXVideoControlConfig<VideoData> resetAllClassesSceneName(@NonNull String str) {
        HashSet hashSet = new HashSet();
        Iterator<List<Class<? extends DXWidgetNode>>> it = this.sceneClasses.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next());
        }
        this.sceneClasses.clear();
        this.sceneClasses.put(str, new ArrayList(hashSet));
        return this;
    }

    @Nullable
    public Comparator<VideoData> getVideoSorter() {
        return this.videoSorter;
    }

    public int getPlayOrder() {
        return this.playOrder;
    }

    public int getPlayControlOrder() {
        return this.playControlOrder;
    }

    public int getMaxPlayingVideo() {
        return this.maxPlayingVideo;
    }

    public boolean isLoop() {
        return this.isLoop;
    }

    public boolean isDisableScrollListen() {
        return this.disableScrollListen;
    }

    public boolean isDisableAttachStateChangeExpose() {
        return this.disableAttachStateChangeExpose;
    }

    public boolean isScrollIdleExpose() {
        return this.enableScrollExpose;
    }

    public boolean isScrollIdleBatchExpose() {
        return this.enableScrollBatchExpose;
    }

    public boolean isEnableAutoClearVideo() {
        return this.enableAutoClearVideo;
    }

    public boolean isAutoHandleApplicationEvent() {
        return this.autoHandleApplicationEvent;
    }

    public boolean isEnableAutoSkipReplay() {
        return this.enableAutoSkipReplay;
    }
}
