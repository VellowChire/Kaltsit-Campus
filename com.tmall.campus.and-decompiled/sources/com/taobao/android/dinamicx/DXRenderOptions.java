package com.taobao.android.dinamicx;

import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRenderOptions {
    public static final int NORMAL = 0;
    public static final int PRE_FETCH = 1;
    public static final int PRE_RENDER = 2;
    public static final int PRE_RENDER_X = 4;
    public static final int SIMPLE = 3;
    private boolean enableSmoothButter;
    private int fromStage;
    private int heightSpec;
    private boolean isCanceled;
    private boolean isControlEvent;
    private boolean mFadeIn;
    private boolean mWhenNullClearImg;
    private DXNeedBindViewOption needBindViewOption;
    private boolean needScheduleOnPrefetch;

    @Deprecated
    private Object objectUserContext;
    private Map<String, String> openTraceContext;
    private int renderType;
    private int toStage;
    private boolean usePipelineCache;
    private boolean usePreRenderXCache;
    private DXUserContext userContext;
    private int widthSpec;
    public static final DXRenderOptions DEFAULT_RENDER_OPTIONS = new Builder().build();
    public static final DXRenderOptions DEFAULT_PRERENDER_OPTIONS = new Builder().withPreType(2).withToStage(9).build();
    public static final DXRenderOptions DEFAULT_PRERENDER_X_OPTIONS = new Builder().withPreType(4).withToStage(9).build();

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXRenderType {
    }

    public boolean isEnableSmoothButter() {
        return this.enableSmoothButter;
    }

    public int getWidthSpec() {
        int i = this.widthSpec;
        return i == 0 ? DXScreenTool.getDefaultWidthSpec() : i;
    }

    public int getHeightSpec() {
        int i = this.heightSpec;
        return i == 0 ? DXScreenTool.getDefaultHeightSpec() : i;
    }

    public DXUserContext getUserContext() {
        return this.userContext;
    }

    public Object getObjectUserContext() {
        return this.objectUserContext;
    }

    public boolean isControlEvent() {
        return this.isControlEvent;
    }

    public boolean isCanceled() {
        return this.isCanceled;
    }

    public void setCanceled(boolean z) {
        this.isCanceled = z;
    }

    public int getRenderType() {
        return this.renderType;
    }

    public int getFromStage() {
        return this.fromStage;
    }

    public int getToStage() {
        return this.toStage;
    }

    public Map<String, String> getOpenTraceContext() {
        return this.openTraceContext;
    }

    public boolean isUsePipelineCache() {
        return this.usePipelineCache;
    }

    public boolean isUsePreRenderXCache() {
        return this.usePreRenderXCache;
    }

    private DXRenderOptions(Builder builder) {
        this.needScheduleOnPrefetch = true;
        this.usePipelineCache = true;
        this.usePreRenderXCache = true;
        this.mWhenNullClearImg = true;
        this.widthSpec = builder.widthSpec;
        this.heightSpec = builder.heightSpec;
        this.userContext = builder.userContext;
        this.objectUserContext = builder.objectUserContext;
        this.isControlEvent = builder.isControlEvent;
        this.isCanceled = builder.isCanceled;
        this.fromStage = builder.fromStage;
        this.toStage = builder.toStage;
        this.renderType = builder.renderType;
        this.openTraceContext = builder.openTraceContext;
        this.usePipelineCache = builder.usePipelineCache;
        this.usePreRenderXCache = builder.usePreRenderXCache;
        this.needScheduleOnPrefetch = builder.needScheduleOnPrefetch;
        this.mFadeIn = builder.mFadeIn;
        this.mWhenNullClearImg = builder.mWhenNullClearImg;
        this.enableSmoothButter = builder.enableSmoothButter;
        this.needBindViewOption = builder.needBindViewOption;
    }

    public boolean ismWhenNullClearImg() {
        return this.mWhenNullClearImg;
    }

    public boolean ismFadeIn() {
        return this.mFadeIn;
    }

    public static final class Builder {
        private boolean isCanceled;
        private boolean isControlEvent;
        protected boolean mFadeIn;
        private DXNeedBindViewOption needBindViewOption;
        private Object objectUserContext;
        private Map<String, String> openTraceContext;
        private int renderType;
        private DXUserContext userContext;
        private boolean usePipelineCache = true;
        private boolean usePreRenderXCache = true;
        private boolean needScheduleOnPrefetch = true;
        private boolean mWhenNullClearImg = true;
        private boolean enableSmoothButter = false;
        private int widthSpec = DXScreenTool.getDefaultWidthSpec();
        private int heightSpec = DXScreenTool.getDefaultHeightSpec();
        private int fromStage = 0;
        private int toStage = 9;

        public Builder withWidthSpec(int i) {
            this.widthSpec = i;
            return this;
        }

        public Builder withHeightSpec(int i) {
            this.heightSpec = i;
            return this;
        }

        public Builder withUserContext(DXUserContext dXUserContext) {
            this.userContext = dXUserContext;
            return this;
        }

        public Builder withObjectUserContext(Object obj) {
            this.objectUserContext = obj;
            return this;
        }

        public Builder withIsControlEvent(boolean z) {
            this.isControlEvent = z;
            return this;
        }

        public Builder withIsCanceled(boolean z) {
            this.isCanceled = z;
            return this;
        }

        public Builder withPreType(int i) {
            this.renderType = i;
            return this;
        }

        public Builder withFromStage(int i) {
            this.fromStage = i;
            return this;
        }

        public Builder withToStage(int i) {
            this.toStage = i;
            return this;
        }

        public Builder withOpenTraceContext(Map<String, String> map) {
            this.openTraceContext = map;
            return this;
        }

        public Builder withUsePipelineCache(boolean z) {
            this.usePipelineCache = z;
            return this;
        }

        public Builder withUsePreRenderXCache(boolean z) {
            this.usePreRenderXCache = z;
            return this;
        }

        public Builder withNeedScheduleOnPrefetch(boolean z) {
            this.needScheduleOnPrefetch = z;
            return this;
        }

        @Deprecated
        public Builder withWhenNullClearImg(boolean z) {
            this.mWhenNullClearImg = z;
            return this;
        }

        @Deprecated
        public Builder withFadeIn(boolean z) {
            this.mFadeIn = z;
            return this;
        }

        public Builder withNeedBindViewOption(DXNeedBindViewOption dXNeedBindViewOption) {
            this.needBindViewOption = dXNeedBindViewOption;
            return this;
        }

        public Builder withEnableSmoothButter(boolean z) {
            this.enableSmoothButter = z;
            return this;
        }

        public DXRenderOptions build() {
            return new DXRenderOptions(this);
        }
    }

    public DXNeedBindViewOption getNeedBindViewOption() {
        return this.needBindViewOption;
    }

    public boolean isNeedScheduleOnPrefetch() {
        return this.needScheduleOnPrefetch;
    }
}
