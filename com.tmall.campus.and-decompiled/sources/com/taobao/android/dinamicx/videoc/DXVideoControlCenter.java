package com.taobao.android.dinamicx.videoc;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.videoc.adapter.DXRecyclerViewExposeCallback;
import com.taobao.android.dinamicx.videoc.adapter.DXVideoExposureLifecycle;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoController;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoFinder;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoItemPositionSorter;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoItemTimeSorter;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoListenerNotifier;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoManager;
import com.taobao.android.dinamicx.videoc.core.impl.DXVideoPlayValidator;
import com.taobao.android.dinamicx.videoc.expose.RecyclerViewExposureEngine;
import com.taobao.android.dinamicx.videoc.expose.core.IExposureEngine;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoControlCenter implements IDXVideoControlCenter {
    private final String mBizType;
    private final DXVideoControlConfig<ViewExposeData> mDefaultConfig;
    private final Map<RecyclerView, Pair<IExposureEngine<Integer, ?>, IDXVideoController<?, ?>>> mExposureEngines;

    public DXVideoControlCenter(String str) {
        this(DXVideoControlConfig.defaultConfig(), str);
    }

    public DXVideoControlCenter(@NonNull DXVideoControlConfig<ViewExposeData> dXVideoControlConfig, String str) {
        this.mExposureEngines = new WeakHashMap();
        this.mDefaultConfig = dXVideoControlConfig;
        this.mBizType = str;
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void makeVideoControl(@NonNull RecyclerView recyclerView) {
        makeVideoControl(recyclerView, this.mDefaultConfig);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void makeVideoControl(@NonNull RecyclerView recyclerView, @NonNull DXVideoControlConfig<ViewExposeData> dXVideoControlConfig) {
        makeVideoControl(recyclerView, dXVideoControlConfig, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void makeVideoControl(@NonNull RecyclerView recyclerView, @NonNull DXVideoControlConfig<ViewExposeData> dXVideoControlConfig, @Nullable String str) {
        if (this.mExposureEngines.containsKey(recyclerView)) {
            return;
        }
        if (str != null) {
            if (dXVideoControlConfig == this.mDefaultConfig) {
                dXVideoControlConfig = DXVideoControlConfig.defaultConfig();
            }
            dXVideoControlConfig.resetAllClassesSceneName(str);
        }
        initEngine(recyclerView, dXVideoControlConfig);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void start(@NonNull RecyclerView recyclerView) {
        start(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void start(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        exposureEngine.start(str);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void stop(@NonNull RecyclerView recyclerView) {
        stop(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void stop(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        exposureEngine.stop(str);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void startAtOnce(@NonNull RecyclerView recyclerView) {
        startAtOnce(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void startAtOnce(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        if (str == null) {
            exposureEngine.runZone();
        } else {
            exposureEngine.runZone(str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void stopAtOnce(@NonNull RecyclerView recyclerView) {
        stop(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void stopAtOnce(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        if (str == null) {
            exposureEngine.stopZone();
        } else {
            exposureEngine.stopZone(str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void triggerPlayControl(@NonNull RecyclerView recyclerView) {
        triggerPlayControl(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void triggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        if (str == null) {
            exposureEngine.triggerExpose();
        } else {
            exposureEngine.triggerExpose(str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void forceTriggerPlayControl(@NonNull RecyclerView recyclerView) {
        forceTriggerPlayControl(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void forceTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        if (str == null) {
            exposureEngine.triggerReExpose();
        } else {
            exposureEngine.triggerReExpose(str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public int triggerPlayControlAtOnce(@NonNull RecyclerView recyclerView) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        IDXVideoController<?, ?> videoController = getVideoController(recyclerView);
        int size = -1;
        if (exposureEngine != null && videoController != null) {
            exposureEngine.triggerExposeAtOnce();
            if (videoController.scenes() == null) {
                return -1;
            }
            Iterator<String> it = videoController.scenes().iterator();
            size = 0;
            while (it.hasNext()) {
                size += videoController.getVideos(it.next()).size();
            }
        }
        return size;
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public int triggerPlayControlAtOnce(@NonNull RecyclerView recyclerView, @NonNull String str) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        IDXVideoController<?, ?> videoController = getVideoController(recyclerView);
        if (exposureEngine == null || videoController == null) {
            return -1;
        }
        exposureEngine.triggerExposeAtOnce(str);
        return videoController.getVideos(str).size();
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void batchTriggerPlayControl(@NonNull RecyclerView recyclerView) {
        batchTriggerPlayControl(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void batchTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str) {
        batchTriggerPlayControl(recyclerView, str, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void batchTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str, @Nullable List<Integer> list) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine == null) {
            return;
        }
        exposureEngine.batchTriggerPlayControl(str, list);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void clearVideoQueue(@NonNull RecyclerView recyclerView) {
        clearVideoQueue(recyclerView, null);
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void clearVideoQueue(@NonNull RecyclerView recyclerView, @Nullable String str) {
        IDXVideoController<?, ?> videoController = getVideoController(recyclerView);
        if (videoController == null) {
            return;
        }
        if (str == null) {
            videoController.clearVideos();
        } else {
            videoController.clearVideos(str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void destroy() {
        Iterator<Pair<IExposureEngine<Integer, ?>, IDXVideoController<?, ?>>> it = this.mExposureEngines.values().iterator();
        while (it.hasNext()) {
            ((IExposureEngine) it.next().first).stop();
        }
        this.mExposureEngines.clear();
    }

    @Override // com.taobao.android.dinamicx.videoc.IDXVideoControlCenter
    public void destroy(@NonNull RecyclerView recyclerView) {
        IExposureEngine<Integer, ?> exposureEngine = getExposureEngine(recyclerView);
        if (exposureEngine != null) {
            exposureEngine.stop();
        }
        this.mExposureEngines.remove(recyclerView);
    }

    private IExposureEngine<Integer, ?> getExposureEngine(@NonNull RecyclerView recyclerView) {
        Pair<IExposureEngine<Integer, ?>, IDXVideoController<?, ?>> pair = this.mExposureEngines.get(recyclerView);
        if (pair == null) {
            return null;
        }
        return (IExposureEngine) pair.first;
    }

    private IDXVideoController<?, ?> getVideoController(@NonNull RecyclerView recyclerView) {
        Pair<IExposureEngine<Integer, ?>, IDXVideoController<?, ?>> pair = this.mExposureEngines.get(recyclerView);
        if (pair == null) {
            return null;
        }
        return (IDXVideoController) pair.second;
    }

    private void initEngine(RecyclerView recyclerView, DXVideoControlConfig<ViewExposeData> dXVideoControlConfig) {
        DXVideoFinder dXVideoFinder = new DXVideoFinder(dXVideoControlConfig.getSceneClasses());
        Comparator<ViewExposeData> videoSorter = dXVideoControlConfig.getVideoSorter();
        if (videoSorter == null) {
            boolean z = dXVideoControlConfig.isScrollIdleBatchExpose() && dXVideoControlConfig.getPlayControlOrder() == 2;
            if (dXVideoControlConfig.getPlayControlOrder() == 1 || z) {
                videoSorter = new DXVideoItemTimeSorter();
            } else {
                videoSorter = new DXVideoItemPositionSorter();
            }
        }
        DXVideoManager dXVideoManager = new DXVideoManager(dXVideoFinder, videoSorter, dXVideoControlConfig.getPlayOrder() == 1, dXVideoControlConfig.isLoop());
        if (dXVideoControlConfig.getPlayControlOrder() == 3 && dXVideoControlConfig.getMaxPlayingVideo() != 1) {
            throw new RuntimeException("使用了 DXPlayControlOrder.LOOP_* 策略，maxPlayingVideo 必须设置为 1; 当前 maxPlayingVideo: " + dXVideoControlConfig.getMaxPlayingVideo());
        }
        DXVideoController dXVideoController = new DXVideoController(recyclerView, dXVideoManager, new DXVideoListenerNotifier(dXVideoControlConfig.getMaxPlayingVideo()), dXVideoControlConfig, DXConfigCenter.isEnableVideoPlayValidate() ? new DXVideoPlayValidator(dXVideoControlConfig.getViewAreaPercent()) : null);
        RecyclerViewExposureEngine.Builder builder = new RecyclerViewExposureEngine.Builder(recyclerView, new DXRecyclerViewExposeCallback(dXVideoController, dXVideoControlConfig.isDisableScrollListen(), dXVideoControlConfig.isDisableAttachStateChangeExpose(), dXVideoControlConfig.isScrollIdleExpose(), dXVideoControlConfig.isScrollIdleBatchExpose(), this.mBizType));
        Iterator<String> it = dXVideoController.scenes().iterator();
        while (it.hasNext()) {
            builder.withExposure(new DXVideoExposureLifecycle(dXVideoController, dXVideoControlConfig.getViewAreaPercent(), dXVideoControlConfig.isScrollIdleExpose()), dXVideoControlConfig.getPlayDelay(), it.next());
        }
        this.mExposureEngines.put(recyclerView, new Pair<>(builder.build(), dXVideoController));
    }
}
