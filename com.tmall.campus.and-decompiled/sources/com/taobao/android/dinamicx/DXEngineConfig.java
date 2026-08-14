package com.taobao.android.dinamicx;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.notification.DXSignalProduce;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.widget.pagersnap.SnapHelperProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class DXEngineConfig {
    private static final int DEFAULT_IMAGE_BIZID = -1;
    public static final int DEFAULT_MAX_CACHE_COUNT = 100;
    public static final int DEFAULT_PERIOD_TIME = DXSignalProduce.PERIOD_TIME * 20;
    private static final long DEFAULT_TICK_INTERVAL = 100;
    public static final int DOWN_GRADE_ONCE = 2;
    public static final int DOWN_GRADE_TO_PRESET = 1;
    public static final String DX_DEFAULT_BIZTYPE = "default_bizType";
    public static final String DX_DEFAULT_SUB_BIZTYPE = "default_sub_bizType";
    public static final int IMAGE_RENDER_STRATEGY_ASYNC = 2;
    public static final int IMAGE_RENDER_STRATEGY_NORMAL = 0;
    public static final int IMAGE_RENDER_STRATEGY_POST_RUNNABLE = 1;
    public static final int NOTIFICATION_TYPE_EVERY_ONE = 1;
    public static final int NOTIFICATION_TYPE_ONLY_ONE = 2;
    public static final int VIEW_RECYCLE_STRATEGY_ALL = 2;
    public static final int VIEW_RECYCLE_STRATEGY_DEFINE_NODE = 1;
    public static final int VIEW_RECYCLE_STRATEGY_NO = 0;
    private AKAbilityEngine abilityEngine;
    String bizType;
    private String butterWhiteListStr;
    private boolean clearPrefetchTaskWhenDone;
    private boolean disableImageProgressLoading;
    boolean disabledDownGrade;
    boolean disabledFlatten;
    int downgradeType;
    private DXContainerBaseConfig dxContainerBaseConfig;
    private DXElderStrategy dxElderStrategy;
    private boolean enableFullTrace;
    private boolean enableImageAutoRelease;
    private boolean enableListenWindowResize;
    private boolean enableSizeInLayoutParams;
    private boolean enableSmoothButter;
    private boolean enableTextSizeStrategy;
    private boolean enableVideoControl;
    long engineId;
    private int imageBizId;
    private String imageBizType;
    private int imageRenderStrategy;
    private ImageQuality mImageQuality;
    private final DXScreenConfig mScreenConfig;
    private SnapHelperProvider mSnapHelperProvider;
    private boolean openNewFastReturnLogic;
    int periodTime;
    int pipelineCacheMaxCount;
    private String priorityModuleName;
    private int remoteTemplateDownloadNotificationType;
    private String subBizType;
    long tickInterval;
    boolean usePipelineCache;
    private boolean useSysMeasureSpec;
    private DXVideoControlConfig<ViewExposeData> videoControlConfig;
    private int viewRecycleStrategy;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXImageRenderStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXViewRecycleStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownGradeType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RemoteTemplateDownloadNotificationType {
    }

    public DXEngineConfig(@NonNull String str) {
        this(str, new Builder(str));
    }

    private DXEngineConfig(@NonNull String str, Builder builder) {
        this.downgradeType = 1;
        this.enableImageAutoRelease = true;
        this.remoteTemplateDownloadNotificationType = 1;
        this.enableFullTrace = true;
        this.enableListenWindowResize = false;
        this.viewRecycleStrategy = 0;
        this.subBizType = DX_DEFAULT_SUB_BIZTYPE;
        this.disableImageProgressLoading = false;
        this.imageRenderStrategy = 0;
        this.bizType = str;
        this.periodTime = builder.periodTime;
        this.engineId = builder.engineId;
        this.downgradeType = builder.downgradeType;
        this.disabledDownGrade = builder.disabledDownGrade;
        this.pipelineCacheMaxCount = builder.pipelineCacheMaxCount;
        this.usePipelineCache = builder.usePipelineCache;
        this.disabledFlatten = builder.disabledFlatten;
        this.tickInterval = Math.max(builder.tickInterval, 100L);
        if (TextUtils.isEmpty(str)) {
            this.bizType = DX_DEFAULT_BIZTYPE;
        }
        this.imageBizId = builder.imageBizId;
        this.imageBizType = builder.imageBizType;
        this.priorityModuleName = builder.priorityModuleName;
        this.abilityEngine = builder.abilityEngine;
        this.dxContainerBaseConfig = builder.dxContainerBaseConfig;
        this.openNewFastReturnLogic = builder.openNewFastReturnLogic;
        if (builder.dxElderTextSizeStrategy != null) {
            this.dxElderStrategy = new DXElderStrategy(builder.dxElderTextSizeStrategy);
        } else {
            this.dxElderStrategy = DXElderCenter.globalElderTextSizeStrategy;
        }
        this.enableTextSizeStrategy = builder.enableTextSizeStrategy;
        this.enableImageAutoRelease = builder.enableImageAutoRelease;
        this.videoControlConfig = builder.videoControlConfig;
        this.enableVideoControl = builder.enableVideoControl;
        this.remoteTemplateDownloadNotificationType = builder.remoteTemplateDownloadNotificationType;
        this.enableFullTrace = builder.enableFullTrace;
        this.clearPrefetchTaskWhenDone = builder.clearPrefetchTaskWhenDone;
        this.enableSizeInLayoutParams = builder.enableSizeInLayoutParams;
        if (DXABGlobalManager.isDXScrollHitchRateViewReuse() && builder.viewRecycleStrategy == 0) {
            this.viewRecycleStrategy = 1;
        } else {
            this.viewRecycleStrategy = builder.viewRecycleStrategy;
        }
        this.subBizType = builder.subBizType;
        this.mImageQuality = builder.mImageQuality;
        this.mScreenConfig = builder.mScreenConfig;
        this.enableListenWindowResize = builder.enableListenWindowResize;
        this.disableImageProgressLoading = builder.disableImageProgressLoading;
        if (!DXConfigCenter.isEnableButter()) {
            this.enableSmoothButter = false;
        } else {
            boolean z = builder.enableSmoothButter;
            this.enableSmoothButter = z;
            if (!z) {
                this.enableSmoothButter = DXABButterManager.isEnableButter(str);
            } else if (!TextUtils.isEmpty(builder.butterWhiteListStr)) {
                String str2 = builder.butterWhiteListStr;
                this.butterWhiteListStr = str2;
                DXABButterManager.putWhiteList(str, str2);
            }
        }
        this.mSnapHelperProvider = builder.mSnapHelperProvider;
        this.imageRenderStrategy = builder.imageRenderStrategy;
        this.useSysMeasureSpec = builder.useSysMeasureSpec;
    }

    public int getPeriodTime() {
        return this.periodTime;
    }

    public boolean isUseSysMeasureSpec() {
        return this.useSysMeasureSpec;
    }

    public long getEngineId() {
        return this.engineId;
    }

    public boolean isDisabledDownGrade() {
        return this.disabledDownGrade;
    }

    public String getBizType() {
        return this.bizType;
    }

    public int getDowngradeType() {
        return this.downgradeType;
    }

    public int getPipelineCacheMaxCount() {
        return this.pipelineCacheMaxCount;
    }

    public boolean isUsePipelineCache() {
        return this.usePipelineCache;
    }

    public boolean isDisabledFlatten() {
        return this.disabledFlatten;
    }

    public long getTickInterval() {
        return this.tickInterval;
    }

    public String getImageBizType() {
        return this.imageBizType;
    }

    public int getImageBizId() {
        return this.imageBizId;
    }

    public String getPriorityModuleName() {
        return this.priorityModuleName;
    }

    public AKAbilityEngine getAbilityEngine() {
        return this.abilityEngine;
    }

    public DXContainerBaseConfig getDxContainerBaseConfig() {
        return this.dxContainerBaseConfig;
    }

    public boolean isOpenNewFastReturnLogic() {
        return this.openNewFastReturnLogic;
    }

    public DXElderStrategy getDxElderStrategy() {
        return this.dxElderStrategy;
    }

    public boolean isEnableTextSizeStrategy() {
        return this.enableTextSizeStrategy;
    }

    public boolean isEnableImageAutoRelease() {
        return this.enableImageAutoRelease;
    }

    public DXVideoControlConfig<ViewExposeData> getVideoControlConfig() {
        return this.videoControlConfig;
    }

    public boolean isEnableVideoControl() {
        return this.enableVideoControl;
    }

    public int getRemoteTemplateDownloadNotificationType() {
        return this.remoteTemplateDownloadNotificationType;
    }

    public boolean isBusinessEnableDesignScale() {
        return this.mScreenConfig.isEnableLandscapeScaleScale();
    }

    public int getWindowWidth() {
        return this.mScreenConfig.getWindowWidth();
    }

    public void enableBusinessEnableDesignScale(boolean z) {
        enableBusinessEnableDesignScale(z, false);
    }

    public void setWindowWidth(int i) {
        this.mScreenConfig.setWindowWidth(i);
    }

    public void enableBusinessEnableDesignScale(boolean z, boolean z2) {
        this.mScreenConfig.setEnableLandscapeScale(z);
        this.mScreenConfig.setEnablePortraitScale(z2);
    }

    public void setCustomerScale(IDXCustomScale iDXCustomScale) {
        this.mScreenConfig.setCustomScale(iDXCustomScale);
    }

    public DXScreenConfig getScreenConfig() {
        return this.mScreenConfig;
    }

    public SnapHelperProvider getSnapHelpProvider() {
        return this.mSnapHelperProvider;
    }

    public boolean isEnableFullTrace() {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseOpenTrace()) {
            return false;
        }
        return this.enableFullTrace;
    }

    public boolean isEnableSmoothButter() {
        return this.enableSmoothButter;
    }

    public ImageQuality getImageQuality() {
        return this.mImageQuality;
    }

    public boolean isDisableImageProgressLoading() {
        return this.disableImageProgressLoading;
    }

    public boolean isClearPrefetchTaskWhenDone() {
        return this.clearPrefetchTaskWhenDone;
    }

    public boolean isEnableSizeInLayoutParams() {
        return this.enableSizeInLayoutParams;
    }

    public int getViewRecycleStrategy() {
        return this.viewRecycleStrategy;
    }

    public boolean isEnableListenWindowResize() {
        return this.enableListenWindowResize;
    }

    public String getSubBizType() {
        if (TextUtils.isEmpty(this.subBizType)) {
            this.subBizType = DX_DEFAULT_SUB_BIZTYPE;
        }
        return this.subBizType;
    }

    public static final class Builder {
        private AKAbilityEngine abilityEngine;
        private String bizType;
        public String butterWhiteListStr;
        private boolean clearPrefetchTaskWhenDone;
        private boolean disabledDownGrade;
        boolean disabledFlatten;
        private int downgradeType;
        private DXContainerBaseConfig dxContainerBaseConfig;
        private IDXElderTextSizeStrategy dxElderTextSizeStrategy;
        private boolean enableListenWindowResize;
        private boolean enableSizeInLayoutParams;
        private boolean enableSmoothButter;
        private boolean enableTextSizeStrategy;
        private long engineId;
        private int imageBizId;
        private String imageBizType;
        private ImageQuality mImageQuality;
        private SnapHelperProvider mSnapHelperProvider;
        private boolean openNewFastReturnLogic;
        private int periodTime;
        private int pipelineCacheMaxCount;
        private String priorityModuleName;
        private int remoteTemplateDownloadNotificationType;
        private long tickInterval;
        private boolean usePipelineCache;
        public boolean useSysMeasureSpec;
        private DXVideoControlConfig<ViewExposeData> videoControlConfig;
        private int viewRecycleStrategy;
        private boolean enableImageAutoRelease = true;
        private boolean enableVideoControl = false;
        private boolean enableFullTrace = true;
        private String subBizType = DXEngineConfig.DX_DEFAULT_SUB_BIZTYPE;
        private final DXScreenConfig mScreenConfig = new DXScreenConfig();
        private boolean disableImageProgressLoading = false;
        private int imageRenderStrategy = 0;

        public Builder(String str) {
            this.viewRecycleStrategy = 0;
            this.bizType = str;
            if (!TextUtils.isEmpty(str)) {
                this.bizType = str;
            } else {
                this.bizType = DXEngineConfig.DX_DEFAULT_BIZTYPE;
            }
            this.engineId = System.currentTimeMillis();
            this.downgradeType = 1;
            this.disabledDownGrade = false;
            this.pipelineCacheMaxCount = 100;
            this.usePipelineCache = true;
            this.periodTime = DXEngineConfig.DEFAULT_PERIOD_TIME;
            this.disabledFlatten = false;
            this.tickInterval = 100L;
            this.imageBizId = -1;
            this.imageBizType = "";
            this.priorityModuleName = null;
            this.dxContainerBaseConfig = null;
            this.remoteTemplateDownloadNotificationType = 1;
            this.enableSizeInLayoutParams = false;
            this.viewRecycleStrategy = 0;
            this.mImageQuality = null;
            this.enableSmoothButter = false;
            this.butterWhiteListStr = "";
            this.mSnapHelperProvider = new SnapHelperProvider();
            this.useSysMeasureSpec = false;
        }

        public Builder withPeriodTime(int i) {
            this.periodTime = i;
            return this;
        }

        public Builder withUseSysMeasureSpec(boolean z) {
            this.useSysMeasureSpec = z;
            return this;
        }

        public Builder withDowngradeType(int i) {
            this.downgradeType = i;
            return this;
        }

        public Builder withCustomerScale(IDXCustomScale iDXCustomScale) {
            this.mScreenConfig.setCustomScale(iDXCustomScale);
            return this;
        }

        public Builder withDisabledDownGrade(boolean z) {
            this.disabledDownGrade = z;
            return this;
        }

        public Builder withPipelineCacheMaxCount(int i) {
            this.pipelineCacheMaxCount = i;
            return this;
        }

        public Builder enableListenWindowResize(boolean z) {
            this.enableListenWindowResize = z;
            return this;
        }

        public Builder withUsePipelineCache(boolean z) {
            this.usePipelineCache = z;
            return this;
        }

        public Builder withButterWhiteListStr(String str) {
            this.butterWhiteListStr = str;
            return this;
        }

        public Builder withImageQuality(ImageQuality imageQuality) {
            this.mImageQuality = imageQuality;
            return this;
        }

        public Builder withDisabledFlatten(boolean z) {
            this.disabledFlatten = z;
            return this;
        }

        public Builder withTickInterval(long j) {
            this.tickInterval = j;
            return this;
        }

        public Builder withImageBizId(int i) {
            this.imageBizId = i;
            return this;
        }

        public Builder withImageBizType(String str) {
            this.imageBizType = str;
            return this;
        }

        public Builder withPriorityModuleName(String str) {
            this.priorityModuleName = str;
            return this;
        }

        public Builder withDisableImageProgressLoading(boolean z) {
            this.disableImageProgressLoading = z;
            return this;
        }

        public Builder withAbilityEngine(AKAbilityEngine aKAbilityEngine) {
            this.abilityEngine = aKAbilityEngine;
            return this;
        }

        public Builder withDXContainerBaseConfig(DXContainerBaseConfig dXContainerBaseConfig) {
            this.dxContainerBaseConfig = dXContainerBaseConfig;
            return this;
        }

        public Builder withCustomSnapHelperProvider(SnapHelperProvider snapHelperProvider) {
            this.mSnapHelperProvider = snapHelperProvider;
            return this;
        }

        public Builder enableBusinessEnableDesignScale(boolean z) {
            enableBusinessEnableDesignScale(z, false);
            return this;
        }

        public Builder enableBusinessEnableDesignScale(boolean z, boolean z2) {
            this.mScreenConfig.setEnableLandscapeScale(z);
            this.mScreenConfig.setEnablePortraitScale(z2);
            return this;
        }

        public Builder withWindowWidth(int i) {
            this.mScreenConfig.setWindowWidth(i);
            return this;
        }

        public Builder withOpenNewFastReturnLogic(boolean z) {
            this.openNewFastReturnLogic = z;
            return this;
        }

        public Builder withDXElderTextSizeStratege(IDXElderTextSizeStrategy iDXElderTextSizeStrategy) {
            this.dxElderTextSizeStrategy = iDXElderTextSizeStrategy;
            return this;
        }

        public Builder withEnableTextSizeStrategy(boolean z) {
            this.enableTextSizeStrategy = z;
            return this;
        }

        public Builder withEnableImageAutoRelease(boolean z) {
            this.enableImageAutoRelease = z;
            return this;
        }

        public Builder withVideoControlConfig(DXVideoControlConfig<ViewExposeData> dXVideoControlConfig) {
            this.videoControlConfig = dXVideoControlConfig;
            return this;
        }

        public Builder withEnableVideoControl(boolean z) {
            this.enableVideoControl = z;
            return this;
        }

        public Builder withRemoteTemplateDownloadNotificationType(int i) {
            this.remoteTemplateDownloadNotificationType = i;
            return this;
        }

        public Builder withEnableFullTrace(boolean z) {
            this.enableFullTrace = z;
            return this;
        }

        public Builder withClearPrefetchTaskWhenDone(boolean z) {
            this.clearPrefetchTaskWhenDone = z;
            return this;
        }

        public Builder withEnableSizeInLayoutParams(boolean z) {
            this.enableSizeInLayoutParams = z;
            return this;
        }

        public Builder withViewRecycleStrategy(int i) {
            this.viewRecycleStrategy = i;
            return this;
        }

        public Builder withEnableSmoothButter(boolean z) {
            this.enableSmoothButter = z;
            return this;
        }

        public Builder withSubBizType(String str) {
            this.subBizType = str;
            return this;
        }

        public Builder withImageRenderStrategy(int i) {
            this.imageRenderStrategy = i;
            return this;
        }

        public DXEngineConfig build() {
            return new DXEngineConfig(this.bizType, this);
        }
    }

    public enum ImageQuality {
        q90("q90", "90q"),
        q75("q75", "75q"),
        q60("q60", "60q"),
        q50("q50", "50q"),
        q30("q30", "30q"),
        non("", "");

        String ossQ;
        String tfsQ;

        ImageQuality(String str, String str2) {
            this.tfsQ = str;
            this.ossQ = str2;
        }

        public String getImageQuality() {
            return this.tfsQ;
        }

        public String getOssQuality() {
            return this.ossQ;
        }
    }

    public int getImageRenderStrategy() {
        return this.imageRenderStrategy;
    }
}
