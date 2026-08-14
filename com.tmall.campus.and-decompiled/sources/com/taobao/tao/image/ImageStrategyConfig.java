package com.taobao.tao.image;

import com.taobao.tao.util.TaobaoImageUrlStrategy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStrategyConfig {
    public static boolean isUseOptimize;
    public static boolean isUseSpecialDomain;
    public static boolean isWebpDegrade;
    public int bizId;
    public String bizIdStr;
    public String bizName;
    public TaobaoImageUrlStrategy.CutType cutType;
    public Boolean enabledLevelModel;
    public Boolean enabledMergeDomain;
    public Boolean enabledQuality;
    public Boolean enabledSharpen;
    public Boolean enabledWebP;
    public int finalHeight;
    public TaobaoImageUrlStrategy.ImageQuality finalImageQuality;
    public int finalWidth;
    public boolean forceHighQualityAccess;
    public boolean forcedWebPOn;
    public boolean heightScale;
    public TaobaoImageUrlStrategy.ImageBlur imageBlur;
    public Map<String, String> openTraceContext;
    public String pTraceId;
    public Boolean shortScale;
    public SizeLimitType sizeLimitType;
    public boolean skipAvif;
    public boolean skipped;

    public enum SizeLimitType {
        WIDTH_LIMIT,
        HEIGHT_LIMIT,
        ALL_LIMIT
    }

    public static Builder newBuilderWithName(String str, int i) {
        return new Builder(str, i);
    }

    public static Builder newBuilderWithName(String str) {
        return new Builder(str, 0);
    }

    public static Builder newBuilderWithName(String str, String str2) {
        return new Builder(str, str2);
    }

    public ImageStrategyConfig(Builder builder) {
        this.bizName = builder.bizName;
        this.bizIdStr = builder.bizIdStr;
        this.bizId = builder.bizId;
        this.skipped = builder.skipped;
        this.finalWidth = builder.finalWidth;
        this.finalHeight = builder.finalHeight;
        this.cutType = builder.cutType;
        this.enabledWebP = builder.enabledWebP;
        this.skipAvif = builder.skipAvif;
        this.enabledQuality = builder.enabledQuality;
        this.enabledSharpen = builder.enabledSharpen;
        this.enabledMergeDomain = builder.enabledMergeDomain;
        this.enabledLevelModel = builder.enabledLevelModel;
        this.finalImageQuality = builder.finalImageQuality;
        this.shortScale = Boolean.valueOf(builder.shortScale);
        this.heightScale = builder.heightScale;
        this.forceHighQualityAccess = builder.forceHighQualityAccess;
        this.pTraceId = builder.pTraceId;
        this.openTraceContext = builder.openTraceContext;
        Boolean bool = builder.forcedWebPOn;
        if (bool != null) {
            this.forcedWebPOn = bool.booleanValue();
        }
        SizeLimitType sizeLimitType = builder.sizeLimitType;
        this.sizeLimitType = sizeLimitType;
        if (sizeLimitType == null) {
            this.sizeLimitType = SizeLimitType.ALL_LIMIT;
        } else if (sizeLimitType == SizeLimitType.WIDTH_LIMIT) {
            this.finalHeight = 10000;
            this.finalWidth = 0;
        } else if (sizeLimitType == SizeLimitType.HEIGHT_LIMIT) {
            this.finalHeight = 0;
            this.finalWidth = 10000;
        }
        this.imageBlur = builder.imageBlur;
    }

    public final String toString() {
        return String.valueOf(this.bizId);
    }

    public String report() {
        StringBuilder sb = new StringBuilder(300);
        sb.append("ImageStrategyConfig@");
        sb.append(hashCode());
        sb.append("\n");
        sb.append("bizName:");
        sb.append(this.bizName);
        sb.append("\n");
        sb.append("bizId:");
        sb.append(this.bizId);
        sb.append("\n");
        sb.append("skipped:");
        sb.append(this.skipped);
        sb.append("\n");
        sb.append("finalWidth:");
        sb.append(this.finalWidth);
        sb.append("\n");
        sb.append("finalHeight:");
        sb.append(this.finalHeight);
        sb.append("\n");
        sb.append("cutType:");
        sb.append(this.cutType);
        sb.append("\n");
        sb.append("enabledWebP:");
        sb.append(this.enabledWebP);
        sb.append("\n");
        sb.append("enabledQuality:");
        sb.append(this.enabledQuality);
        sb.append("\n");
        sb.append("enabledSharpen:");
        sb.append(this.enabledSharpen);
        sb.append("\n");
        sb.append("enabledMergeDomain:");
        sb.append(this.enabledMergeDomain);
        sb.append("\n");
        sb.append("enabledLevelModel:");
        sb.append(this.enabledLevelModel);
        sb.append("\n");
        sb.append("finalImageQuality:");
        sb.append(this.finalImageQuality);
        sb.append("\n");
        sb.append("forcedWebPOn:");
        sb.append(this.forcedWebPOn);
        sb.append("\n");
        sb.append("forceHighQualityAccess:");
        sb.append(this.forceHighQualityAccess);
        sb.append("\n");
        sb.append("heightScale:");
        sb.append(this.heightScale);
        sb.append("\n");
        sb.append("sizeLimitType:");
        sb.append(this.sizeLimitType);
        return sb.toString();
    }

    public boolean isSkipped() {
        return this.skipped;
    }

    public boolean isSkipAvif() {
        return this.skipAvif;
    }

    public void setSkipAvif(boolean z) {
        this.skipAvif = z;
    }

    public String getName() {
        return this.bizName;
    }

    public int getBizId() {
        return this.bizId;
    }

    public String getPtraceId() {
        return this.pTraceId;
    }

    public Map<String, String> getOpenTraceContext() {
        return this.openTraceContext;
    }

    public String getBizIdStr() {
        return this.bizIdStr;
    }

    public int getFinalWidth() {
        return this.finalWidth;
    }

    public int getFinalHeight() {
        return this.finalHeight;
    }

    public TaobaoImageUrlStrategy.CutType getCutType() {
        return this.cutType;
    }

    public Boolean isEnabledWebP() {
        return this.enabledWebP;
    }

    public boolean isForcedWebPOn() {
        return this.forcedWebPOn;
    }

    public boolean isForceHighQualityAccess() {
        return this.forceHighQualityAccess;
    }

    public Boolean isEnabledQuality() {
        return this.enabledQuality;
    }

    public Boolean isEnabledSharpen() {
        return this.enabledSharpen;
    }

    public Boolean isEnabledMergeDomain() {
        return this.enabledMergeDomain;
    }

    public Boolean isEnabledLevelModel() {
        return this.enabledLevelModel;
    }

    public Boolean isShortEdgeEnable() {
        return this.shortScale;
    }

    public boolean isHeightScale() {
        return this.heightScale;
    }

    public TaobaoImageUrlStrategy.ImageQuality getFinalImageQuality() {
        return this.finalImageQuality;
    }

    public SizeLimitType getSizeLimitType() {
        return this.sizeLimitType;
    }

    public TaobaoImageUrlStrategy.ImageBlur getImageBlur() {
        return this.imageBlur;
    }

    public static class Builder {
        public int bizId;
        public String bizIdStr;
        public String bizName;
        public TaobaoImageUrlStrategy.CutType cutType;
        public Boolean enabledLevelModel;
        public Boolean enabledMergeDomain;
        public Boolean enabledQuality;
        public Boolean enabledSharpen;
        public Boolean enabledWebP;
        public int finalHeight;
        public TaobaoImageUrlStrategy.ImageQuality finalImageQuality;
        public int finalWidth;
        public boolean forceHighQualityAccess;
        public Boolean forcedWebPOn;
        public boolean heightScale;
        public TaobaoImageUrlStrategy.ImageBlur imageBlur;
        public Map<String, String> openTraceContext;
        public String pTraceId;
        public boolean shortScale;
        public SizeLimitType sizeLimitType;
        public boolean skipAvif;
        public boolean skipped;

        public Builder(String str, int i) {
            this.finalWidth = -1;
            this.finalHeight = -1;
            this.bizName = str;
            this.bizIdStr = "";
            this.bizId = i;
        }

        public Builder(String str, String str2) {
            this.finalWidth = -1;
            this.finalHeight = -1;
            this.bizName = str;
            this.bizIdStr = str2;
            this.bizId = 0;
        }

        public Builder skip(boolean z) {
            this.skipped = z;
            return this;
        }

        public Builder setFinalWidth(int i) {
            this.finalWidth = i;
            return this;
        }

        public Builder setFinalHeight(int i) {
            this.finalHeight = i;
            return this;
        }

        public Builder setCutType(TaobaoImageUrlStrategy.CutType cutType) {
            this.cutType = cutType;
            return this;
        }

        public Builder enableWebP(boolean z) {
            this.enabledWebP = Boolean.valueOf(z);
            return this;
        }

        public Builder setSizeLimitType(SizeLimitType sizeLimitType) {
            this.sizeLimitType = sizeLimitType;
            return this;
        }

        public Builder forceWebPOn(boolean z) {
            this.forcedWebPOn = Boolean.valueOf(z);
            return this;
        }

        public Builder enableQuality(boolean z) {
            this.enabledQuality = Boolean.valueOf(z);
            return this;
        }

        public Builder enableSharpen(boolean z) {
            this.enabledSharpen = Boolean.valueOf(z);
            return this;
        }

        public Builder enableMergeDomain(boolean z) {
            this.enabledMergeDomain = Boolean.valueOf(z);
            return this;
        }

        public Builder enableLevelModel(boolean z) {
            this.enabledLevelModel = Boolean.valueOf(z);
            return this;
        }

        public Builder setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality imageQuality) {
            this.finalImageQuality = imageQuality;
            return this;
        }

        public Builder skipAvif(boolean z) {
            this.skipAvif = z;
            return this;
        }

        public Builder setImageBlur(TaobaoImageUrlStrategy.ImageBlur imageBlur) {
            this.imageBlur = imageBlur;
            return this;
        }

        public ImageStrategyConfig build() {
            return new ImageStrategyConfig(this);
        }
    }
}
