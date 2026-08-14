package com.taobao.android;

import com.taobao.android.AliImageStrategyConfigBuilderInterface;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.util.TaobaoImageUrlStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStrategyConfigBuilderAdapter implements AliImageStrategyConfigBuilderInterface {
    private final ImageStrategyConfig.Builder mBuilder;

    public ImageStrategyConfigBuilderAdapter(ImageStrategyConfig.Builder builder) {
        this.mBuilder = builder;
    }

    public ImageStrategyConfigBuilderAdapter skip(boolean skipped) {
        this.mBuilder.skip(skipped);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter setFinalWidth(int finalWidth) {
        this.mBuilder.setFinalWidth(finalWidth);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter setFinalHeight(int finalHeight) {
        this.mBuilder.setFinalHeight(finalHeight);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter setCutType(TaobaoImageUrlStrategy.CutType cutType) {
        this.mBuilder.setCutType(cutType);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter enableWebP(boolean enabledWebP) {
        this.mBuilder.enableWebP(enabledWebP);
        return this;
    }

    @Override // com.taobao.android.AliImageStrategyConfigBuilderInterface
    public ImageStrategyConfigBuilderAdapter setSizeLimitType(AliImageStrategyConfigBuilderInterface.AliSizeLimitType limitType) {
        this.mBuilder.setSizeLimitType(ImageStrategyConfig.SizeLimitType.valueOf(limitType.toString()));
        return this;
    }

    public ImageStrategyConfigBuilderAdapter forceWebPOn(boolean forced) {
        this.mBuilder.forceWebPOn(forced);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter enableQuality(boolean enabledQuality) {
        this.mBuilder.enableQuality(enabledQuality);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter enableSharpen(boolean enabledSharpen) {
        this.mBuilder.enableSharpen(enabledSharpen);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter enableMergeDomain(boolean enabledMergeDomain) {
        this.mBuilder.enableMergeDomain(enabledMergeDomain);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter enableLevelModel(boolean enabledLevelModel) {
        this.mBuilder.enableLevelModel(enabledLevelModel);
        return this;
    }

    public ImageStrategyConfigBuilderAdapter setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality imageQuality) {
        this.mBuilder.setFinalImageQuality(imageQuality);
        return this;
    }

    @Override // com.taobao.android.AliImageStrategyConfigBuilderInterface
    public Object build() {
        return this.mBuilder.build();
    }
}
