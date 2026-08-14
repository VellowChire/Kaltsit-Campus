package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.util.ImageFilterUtil;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterImageWidgetNode extends DXImageWidgetNode {
    private boolean hasMeasure = false;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        super.measureWithButter(i, i2);
        getNativeView().measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        this.hasMeasure = true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        getNativeView().layout(i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        boolean zIsEnableImageAutoRelease;
        int[] iArr;
        DXTraceUtil.beginSection(" build option ");
        ImageView imageView = (ImageView) view;
        DXImageWidgetNode.ImageOption imageOptionDecidedUrlWithExpectedSize = (needDecideWithExpectedSize() && this.decidedUrl == null) ? decidedUrlWithExpectedSize(false) : null;
        if (imageOptionDecidedUrlWithExpectedSize == null) {
            imageOptionDecidedUrlWithExpectedSize = buildSimpleImageOption();
        }
        imageOptionDecidedUrlWithExpectedSize.forceSkipAutoSize = this.decidedUrl != null;
        setImageScaleType(imageView, this.scaleType);
        final String darkImageUrl = this.decidedUrl;
        if (darkImageUrl == null) {
            if (needHandleDark(getDXRuntimeContext()) && !TextUtils.isEmpty(getDarkImageUrl())) {
                darkImageUrl = getDarkImageUrl();
            } else {
                darkImageUrl = this.imageUrl;
            }
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && getDXRuntimeContext().getOpenTracerSpan() != null) {
                imageOptionDecidedUrlWithExpectedSize.setOpenTraceContext(falcoTracer.injectContextToMap(getDXRuntimeContext().getOpenTracerSpan().context()));
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        if (!TextUtils.isEmpty(darkImageUrl)) {
            imageOptionDecidedUrlWithExpectedSize.isNeedSetImageUrl = true;
            int layoutWidth = getLayoutWidth();
            int layoutHeight = getLayoutHeight();
            boolean z = layoutWidth == -2 && !hasAspectRatioAttribute();
            boolean z2 = layoutHeight == -2 && !hasAspectRatioAttribute();
            if (z || z2) {
                this.hasMeasure = false;
                imageOptionDecidedUrlWithExpectedSize.listener = new DXImageWidgetNode.ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXButterImageWidgetNode.1
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(DXImageWidgetNode.ImageResult imageResult) {
                        Drawable drawable;
                        if (!DXButterImageWidgetNode.this.hasMeasure || (DXButterImageWidgetNode.this.getMeasuredHeight() != 0 && DXButterImageWidgetNode.this.getMeasuredWidth() != 0)) {
                            if (!DXButterImageWidgetNode.this.hasMeasure && (drawable = imageResult.drawable) != null) {
                                int intrinsicWidth = drawable.getIntrinsicWidth();
                                int intrinsicHeight = drawable.getIntrinsicHeight();
                                if (intrinsicHeight > 0) {
                                    DXImageWidgetNode.imageRatioCache.put(darkImageUrl, Double.valueOf(((double) intrinsicWidth) / ((double) intrinsicHeight)));
                                }
                            }
                        } else {
                            Drawable drawable2 = imageResult.drawable;
                            if (drawable2 != null) {
                                int intrinsicWidth2 = drawable2.getIntrinsicWidth();
                                int intrinsicHeight2 = drawable2.getIntrinsicHeight();
                                if (intrinsicHeight2 > 0) {
                                    DXImageWidgetNode.imageRatioCache.put(darkImageUrl, Double.valueOf(((double) intrinsicWidth2) / ((double) intrinsicHeight2)));
                                }
                            }
                            DXButterImageWidgetNode.this.getDXRuntimeContext().getNativeView().requestLayout();
                            DXButterImageWidgetNode.this.getDXRuntimeContext().getNativeView().invalidate();
                        }
                        DXWidgetNode widgetNode = DXButterImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
                        if (widgetNode == null || !(widgetNode instanceof DXImageWidgetNode)) {
                            return false;
                        }
                        ((DXImageWidgetNode) widgetNode).postImageLoadCompleteEvent();
                        return false;
                    }
                };
            } else if (DXABGlobalManager.isDxScrollHitchRateDinamicX() && getEventHandlersExprNode() != null && getEventHandlersExprNode().indexOfKey(DXImageWidgetNode.DXIMAGEVIEW_ONIMAGELOADCOMPLETE) >= 0) {
                imageOptionDecidedUrlWithExpectedSize.listener = new DXImageWidgetNode.ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXButterImageWidgetNode.2
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(DXImageWidgetNode.ImageResult imageResult) {
                        DXWidgetNode widgetNode = DXButterImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
                        if (!(widgetNode instanceof DXImageWidgetNode)) {
                            return false;
                        }
                        ((DXImageWidgetNode) widgetNode).postImageLoadCompleteEvent();
                        return false;
                    }
                };
            } else {
                imageOptionDecidedUrlWithExpectedSize.listener = new DXImageWidgetNode.ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXButterImageWidgetNode.3
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(DXImageWidgetNode.ImageResult imageResult) {
                        DXWidgetNode widgetNode = DXButterImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
                        if (!(widgetNode instanceof DXImageWidgetNode)) {
                            return false;
                        }
                        ((DXImageWidgetNode) widgetNode).postImageLoadCompleteEvent();
                        return false;
                    }
                };
            }
        } else {
            Drawable drawable = this.localImageDrawable;
            if (drawable != null) {
                setLocalImage(imageView, drawable);
            } else if (!TextUtils.isEmpty(getImageName())) {
                setLocalRes(imageView, getImageName());
            } else {
                imageView.setImageDrawable(null);
                imageOptionDecidedUrlWithExpectedSize.isNeedSetImageUrl = true;
            }
        }
        if (imageOptionDecidedUrlWithExpectedSize.isNeedSetImageUrl) {
            int drawableId = DXImageWidgetNode.getDrawableId(context, getPlaceHolderName());
            imageOptionDecidedUrlWithExpectedSize.placeHolderResId = drawableId;
            if (drawableId == 0) {
                imageOptionDecidedUrlWithExpectedSize.placeHolder = getPlaceHolder();
            }
        }
        if (isNeedSetBackground()) {
            setBorderColor(tryFetchDarkModeColor("borderColor", 2, getBorderColor()));
            if (getBorderColor() != 0) {
                imageOptionDecidedUrlWithExpectedSize.borderColor = getBorderColor();
                imageOptionDecidedUrlWithExpectedSize.isNeedBorderColor = true;
            }
            if (getBorderWidth() > 0) {
                imageOptionDecidedUrlWithExpectedSize.borderWidth = getBorderWidth();
                imageOptionDecidedUrlWithExpectedSize.isNeedBorderWidth = true;
            }
            int cornerRadius = getCornerRadius();
            int cornerRadiusLeftTop = getCornerRadiusLeftTop();
            int cornerRadiusRightTop = getCornerRadiusRightTop();
            int cornerRadiusLeftBottom = getCornerRadiusLeftBottom();
            int cornerRadiusRightBottom = getCornerRadiusRightBottom();
            if (cornerRadius > 0) {
                iArr = new int[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius};
            } else {
                iArr = (cornerRadiusLeftTop > 0 || cornerRadiusRightTop > 0 || cornerRadiusLeftBottom > 0 || cornerRadiusRightBottom > 0 || imageOptionDecidedUrlWithExpectedSize.isNeedBorderColor || imageOptionDecidedUrlWithExpectedSize.isNeedBorderWidth) ? new int[]{cornerRadiusLeftTop, cornerRadiusRightTop, cornerRadiusRightBottom, cornerRadiusLeftBottom} : null;
            }
            if (iArr != null) {
                imageOptionDecidedUrlWithExpectedSize.cornerRadii = iArr;
                imageOptionDecidedUrlWithExpectedSize.isNeedClipRadius = true;
            }
        }
        imageOptionDecidedUrlWithExpectedSize.animated = this.animated;
        imageOptionDecidedUrlWithExpectedSize.setProgressiveLoading(this.progressiveLoading);
        if (getDXRuntimeContext().getEngineContext() != null) {
            DXEngineConfig config = getDXRuntimeContext().getEngineContext().getConfig();
            if (config != null) {
                zIsEnableImageAutoRelease = config.isEnableImageAutoRelease();
                imageOptionDecidedUrlWithExpectedSize.setImageQuality(config.getImageQuality());
                imageOptionDecidedUrlWithExpectedSize.setProgressiveLoading(this.progressiveLoading && !config.isDisableImageProgressLoading());
            } else {
                zIsEnableImageAutoRelease = true;
            }
            imageOptionDecidedUrlWithExpectedSize.autoRelease = isAutoRelease() && zIsEnableImageAutoRelease;
        } else {
            imageOptionDecidedUrlWithExpectedSize.autoRelease = isAutoRelease();
            imageOptionDecidedUrlWithExpectedSize.setImageQuality(null);
        }
        imageOptionDecidedUrlWithExpectedSize.forceOriginal = this.forceOriginal;
        imageOptionDecidedUrlWithExpectedSize.darkModeOverlayOpacity = getDarkModeOverlayOpacity();
        imageOptionDecidedUrlWithExpectedSize.needDarkModeOverlay = isNeedDarkModeOverlay();
        imageOptionDecidedUrlWithExpectedSize.loadImgWhenNullClearImg_Android = isLoadImgWhenNullClearImg_Android();
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            imageOptionDecidedUrlWithExpectedSize.enableSizeInLayoutParams = true;
        } else if (getEnableSizeInLayoutParams() >= 0) {
            imageOptionDecidedUrlWithExpectedSize.enableSizeInLayoutParams = getEnableSizeInLayoutParams() == 1;
        } else if (getDXRuntimeContext().getEngineContext() != null && getDXRuntimeContext().getEngineContext().getConfig() != null) {
            imageOptionDecidedUrlWithExpectedSize.enableSizeInLayoutParams = getDXRuntimeContext().getEngineContext().getConfig().isEnableSizeInLayoutParams();
        }
        DXTraceUtil.endSection();
        IDXWebImageInterface dxWebImageInterface = DXGlobalCenter.getDxWebImageInterface(getDXRuntimeContext());
        if (dxWebImageInterface == null) {
            return;
        }
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            try {
                setImagePerformanceOption(imageView, imageOptionDecidedUrlWithExpectedSize);
            } catch (Throwable th2) {
                DXLog.m78474e(DXImageWidgetNode.TAG, "setImagePerformanceOption", th2);
                DXExceptionUtil.printStack(th2);
            }
        }
        DXTraceUtil.beginSection("uikit setImage ");
        imageOptionDecidedUrlWithExpectedSize.mWhenNullClearImg = isLoadImgWhenNullClearImg_Android();
        imageOptionDecidedUrlWithExpectedSize.mFadeIn = getFadeIn();
        imageOptionDecidedUrlWithExpectedSize.fuzzyMatchCache = isFuzzyMatchCache();
        imageOptionDecidedUrlWithExpectedSize.isAsyncPost = true;
        if (isZoomEnabled()) {
            imageOptionDecidedUrlWithExpectedSize.autoRelease = false;
        }
        dxWebImageInterface.setImage(imageView, darkImageUrl, imageOptionDecidedUrlWithExpectedSize);
        DXTraceUtil.endSection();
        DXTraceUtil.beginSection("uikit setFilterToImageView ");
        ImageFilterUtil.setFilterToImageView(imageView, this.filterType);
        DXTraceUtil.endSection();
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXButterImageWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXButterImageWidgetNode();
    }
}
