package com.taobao.android;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.uikit.extend.feature.features.PhenixOptions;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import com.taobao.uikit.feature.features.ImageShapeFeature;
import com.taobao.uikit.feature.features.RatioFeature;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliUrlImageView extends TUrlImageView implements AliUrlImageViewInterface {
    private boolean enableReusableImageFeature;
    private ImageShapeFeature mImageShapeFeature;
    private RatioFeature mRatioFeature;

    private ImageShapeFeature getImageShapeFeature() {
        throw null;
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setDarkModeOverlay(boolean needOverlay, int alpha) {
    }

    public AliUrlImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        setEnableLayoutOptimize(true);
    }

    public AliUrlImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setEnableLayoutOptimize(true);
    }

    public AliUrlImageView(Context context) {
        super(context);
        setEnableLayoutOptimize(true);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName, int bizId) {
        return new ImageStrategyConfigBuilderAdapter(ImageStrategyConfig.newBuilderWithName(bizName, bizId));
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName) {
        return new ImageStrategyConfigBuilderAdapter(ImageStrategyConfig.newBuilderWithName(bizName));
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName, String bizIdStr) {
        return new ImageStrategyConfigBuilderAdapter(ImageStrategyConfig.newBuilderWithName(bizName, bizIdStr));
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setImageUrl(String url, AliImageOptions options) {
        PhenixOptions phenixOptions = new PhenixOptions();
        if (options != null) {
            AliBitmapProcessor[] aliBitmapProcessorArr = options.bitmapProcessors;
            if (aliBitmapProcessorArr != null) {
                phenixOptions.bitmapProcessors(PhenixCreatorAdapter.genBitmapProcessors(aliBitmapProcessorArr));
            }
            Map<String, String> map = options.mLoaderExtras;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    phenixOptions.addLoaderExtra(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> map2 = options.openTraceContext;
            if (map2 != null) {
                phenixOptions.setOpenTraceContext(map2);
            }
        }
        super.setImageUrl(url, phenixOptions);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setImageUrl(String url) {
        super.setImageUrl(url);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setStrategyConfig(Object config) {
        super.setStrategyConfig(config);
    }

    private RatioFeature getRatioFeature() {
        if (this.mRatioFeature == null) {
            RatioFeature ratioFeature = new RatioFeature();
            this.mRatioFeature = ratioFeature;
            addFeature(ratioFeature);
        }
        return this.mRatioFeature;
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setRatio(float ratio) {
        getRatioFeature().setRatio(ratio);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setOrientation(int orientation) {
        getRatioFeature().setOrientation(orientation);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setShape(int shapeType) {
        getImageShapeFeature().setShape(shapeType);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setCornerRadius(float leftTop, float rightTop, float leftBottom, float rightBottom) {
        getImageShapeFeature().setCornerRadius(leftTop, rightTop, leftBottom, rightBottom);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setStrokeColor(int strokeColor) {
        getImageShapeFeature().setStrokeEnable(true);
        getImageShapeFeature().setStrokeColor(strokeColor);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setStrokeWidth(float strokeWidth) {
        getImageShapeFeature().setStrokeEnable(true);
        getImageShapeFeature().setStrokeWidth(strokeWidth);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setSkipAutoSize(boolean b) {
        super.setSkipAutoSize(b);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void succListener(AliImageListener<AliImageSuccEvent> listener) {
        if (listener == null) {
            super.succListener((IPhenixListener<SuccPhenixEvent>) null);
        } else {
            super.succListener(new AliImageSuccListenerAdapter(listener));
        }
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void failListener(AliImageListener<AliImageFailEvent> listener) {
        if (listener == null) {
            super.failListener((IPhenixListener<FailPhenixEvent>) null);
        } else {
            super.failListener(new AliImageFailListenerAdapter(listener));
        }
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setAutoRelease(boolean enabled) {
        super.setAutoRelease(enabled);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setPlaceHoldImageResId(int id) {
        super.setPlaceHoldImageResId(id);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setPlaceHoldForeground(Drawable d) {
        super.setPlaceHoldForeground(d);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setErrorImageResId(int id) {
        super.setErrorImageResId(id);
    }

    @Override // com.taobao.uikit.extend.feature.view.TUrlImageView, com.taobao.android.AliUrlImageViewInterface
    public void setPriorityModuleName(String name) {
        super.setPriorityModuleName(name);
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setReusableImageShape(boolean enabled) {
        this.enableReusableImageFeature = enabled;
    }

    @Override // com.taobao.android.AliUrlImageViewInterface
    public void setEnableSizeInLayoutParams(boolean enabled) {
        super.enableSizeInLayoutParams(enabled);
    }
}
