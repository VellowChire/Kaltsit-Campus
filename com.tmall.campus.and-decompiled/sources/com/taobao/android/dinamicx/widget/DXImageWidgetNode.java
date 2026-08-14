package com.taobao.android.dinamicx.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamic.DinamicTagKey;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXNeedBindViewOption;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.PrefetchListener;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.DXCrashUtil;
import com.taobao.android.dinamicx.util.ImageFilterUtil;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXImageWidgetNode extends DXWidgetNode implements PrefetchListener {
    static final int DEFAULT_BLUR_RADIUS = 0;
    static final int DEFAULT_BLUR_SCALE_SAMPLE = 2;
    public static final long DXIMAGEVIEW_BLURRADIUS = 3773218142309533223L;
    public static final long DXIMAGEVIEW_BLURSCALE_ANDROID = -5900380239321505554L;
    public static final long DXIMAGEVIEW_ENABLESIZEINLAYOUTPARAMS = 8957926395486892723L;
    public static final long DXIMAGEVIEW_FUZZYMATCHCACHE = 4548676248953404440L;
    public static final long DXIMAGEVIEW_IMAGEBIZID = 2897469727848826591L;
    public static final long DXIMAGEVIEW_IMAGEBIZTYPE = -5713278466016543530L;
    public static final long DXIMAGEVIEW_LOADIMGWHENNULLCLEARIMG_ANDROID = -4509123988113507795L;
    public static final long DXIMAGEVIEW_ONIMAGELOADCOMPLETE = -7905855993384945268L;
    public static final long DXIMAGEVIEW_PROGRESSIVELOADING = -8827546786785133943L;
    public static final long DXIMAGEVIEW_STRICTMATCHCACHE_ANDROID = -776111975077593198L;
    public static final long DXIMAGEVIEW_ZOOMENABLED = -435531425157341573L;
    public static final int DX_IMAGEVIEW_FILTERTYPE_GRAY = 1;
    public static final int DX_IMAGEVIEW_FILTERTYPE_NONE = 0;
    public static final String HEIGHT_LIMIT = "heightLimit";
    private static final int IMAGE_VIEW_SCALE_TYPE_CENTER_CROP = 2;
    private static final int IMAGE_VIEW_SCALE_TYPE_FIT_CENTER = 0;
    private static final int IMAGE_VIEW_SCALE_TYPE_FIT_XY = 1;
    static final int MAX_BLUR_RADIUS = 25;
    public static final int OPT_TYPE_DEFAULT = 0;
    public static final int OPT_TYPE_ORIGINAL = 1;
    public static final int OPT_TYPE_WEBP = 2;
    public static final String TAG = "DXImageWidgetNode";
    public static final String WIDTH_LIMIT = "widthLimit";
    static LruCache<String, Double> imageRatioCache = new LruCache<>(1024);
    static LruCache<String, Integer> resCache = new LruCache<>(100);
    boolean animated;
    String decidedUrl;
    private DXImageNodeProperty dxImageNodeProperty;
    private boolean hasAspectRatioAttribute;
    private boolean imagePropertyDeepCloneFlag;
    String imageUrl;
    Drawable localImageDrawable;
    boolean mFadeIn;
    boolean progressiveLoading;
    int scaleType;
    private double aspectRatio = -1.0d;
    boolean forceOriginal = false;
    private int downloadType = 0;
    int filterType = 0;
    private boolean zoomEnabled = false;

    public interface AnimatedListener {
        void onLopped(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DOWNLOAD_TYPE {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FILTER_TYPE {
    }

    public interface ImageLoadListener {
        boolean onHappen(ImageResult imageResult);
    }

    public static class ImageResult {
        public Drawable drawable;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 10;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXImageWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXImageWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXHashConstant.DX_IMAGEVIEW_DARK_MODE_IMAGEURL) {
            setDarkImageUrl(str);
            return;
        }
        if (DXHashConstant.DX_IMAGEVIEW_IMAGEURL == j) {
            this.decidedUrl = null;
            this.imageUrl = str;
        } else {
            if (DXHashConstant.DX_IMAGEVIEW_IMAGENAME == j) {
                setImageName(str);
                return;
            }
            if (DXHashConstant.DX_IMAGEVIEW_PLACEHOLDERNAME == j) {
                setPlaceHolderName(str);
            } else if (j == DXIMAGEVIEW_IMAGEBIZTYPE) {
                setImageBiztype(str);
            } else {
                super.onSetStringAttribute(j, str);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (1015096712691932083L == j) {
            this.scaleType = i;
            return;
        }
        if (DXHashConstant.DX_IMAGEVIEW_ANIMATED == j) {
            this.animated = i == 1;
            return;
        }
        if (DXHashConstant.DX_IMAGEVIEW_AUTORELEASE == j) {
            setAutoRelease(i == 1);
            return;
        }
        if (-273786109416499313L == j) {
            setAsyncImageLoad(i == 1);
            return;
        }
        if (j == -6490331624039946159L) {
            this.forceOriginal = i != 0;
            return;
        }
        if (j == DXHashConstant.DX_IMAGEVIEW_DOWNLOAD_TYPE) {
            this.downloadType = i;
            return;
        }
        if (j == DXHashConstant.DX_IMAGEVIEW_EXPECTEDIMAGEHEIGHT) {
            setExpectedImageHeight(i);
            return;
        }
        if (j == DXHashConstant.DX_IMAGEVIEW_EXPECTEDIMAGEWIDTH) {
            setExpectedImageWidth(i);
            return;
        }
        if (j == DXHashConstant.DX_IMAGEVIEW_NEED_DARK_MODE_OVERLAY) {
            setNeedDarkModeOverlay(i != 0);
            return;
        }
        if (j == DXIMAGEVIEW_ENABLESIZEINLAYOUTPARAMS) {
            setEnableSizeInLayoutParams(i);
            return;
        }
        if (j == DXHashConstant.DX_IMAGEVIEW_FILTERTYPE) {
            this.filterType = i;
            return;
        }
        if (j == DXIMAGEVIEW_IMAGEBIZID) {
            setImageBizId(i);
            return;
        }
        if (j == DXIMAGEVIEW_PROGRESSIVELOADING) {
            this.progressiveLoading = i == 1;
            return;
        }
        if (j == DXIMAGEVIEW_BLURRADIUS) {
            setBlurRadius(i);
            return;
        }
        if (j == DXIMAGEVIEW_BLURSCALE_ANDROID) {
            setBlurScale_android(i);
            return;
        }
        if (j == DXIMAGEVIEW_LOADIMGWHENNULLCLEARIMG_ANDROID) {
            setLoadImgWhenNullClearImg_Android(i != 0);
            return;
        }
        if (j == DXIMAGEVIEW_FUZZYMATCHCACHE) {
            setFuzzyMatchCache(i != 0);
            return;
        }
        if (j == DXIMAGEVIEW_STRICTMATCHCACHE_ANDROID) {
            setStrictMatchCache(i != 0);
        } else if (j == DXIMAGEVIEW_ZOOMENABLED) {
            this.zoomEnabled = i == 1;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void setLoadImgWhenNullClearImg_Android(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.loadImgWhenNullClearImg_Android = z;
    }

    public boolean isLoadImgWhenNullClearImg_Android() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return true;
        }
        return dXImageNodeProperty.loadImgWhenNullClearImg_Android;
    }

    public String getDarkImageUrl() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return null;
        }
        return dXImageNodeProperty.darkImageUrl;
    }

    public void setDarkImageUrl(String str) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.darkImageUrl = str;
    }

    public void setFuzzyMatchCache(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.fuzzyMatchCache = z;
    }

    public boolean isFuzzyMatchCache() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return false;
        }
        return dXImageNodeProperty.fuzzyMatchCache;
    }

    public void setStrictMatchCache(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.strictMatchCache = z;
    }

    public boolean isStrictMatchCache() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return false;
        }
        return dXImageNodeProperty.strictMatchCache;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (DXHashConstant.DX_IMAGEVIEW_AUTORELEASE == j || -273786109416499313L == j) {
            return 1;
        }
        if (DXHashConstant.DX_IMAGEVIEW_DOWNLOAD_TYPE == j || DXIMAGEVIEW_BLURRADIUS == j) {
            return 0;
        }
        if (DXIMAGEVIEW_BLURSCALE_ANDROID == j) {
            return 2;
        }
        if (DXIMAGEVIEW_ENABLESIZEINLAYOUTPARAMS == j) {
            return DXConfigCenter.isImageEnableSizeInLayoutParams() ? 1 : -1;
        }
        if (j == DXIMAGEVIEW_LOADIMGWHENNULLCLEARIMG_ANDROID) {
            return 1;
        }
        if (DXHashConstant.DX_IMAGEVIEW_FILTERTYPE == j) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (7594222789952419722L == j) {
            this.aspectRatio = d;
            this.hasAspectRatioAttribute = true;
        } else if (j == DXHashConstant.DX_IMAGEVIEW_DARK_MODE_OVERLAYOPACITY) {
            setDarkModeOverlayOpacity(d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        if (DXHashConstant.DX_IMAGEVIEW_IMAGE == j) {
            if (obj instanceof Drawable) {
                this.localImageDrawable = (Drawable) obj;
            }
        } else if (5980555813819279758L == j && (obj instanceof Drawable)) {
            setPlaceHolder((Drawable) obj);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int size;
        int iMax;
        int size2;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (z || z2) {
            double dDoubleValue = this.aspectRatio;
            if (dDoubleValue <= 0.0d) {
                if (!TextUtils.isEmpty(this.imageUrl)) {
                    Double d = imageRatioCache.get(this.imageUrl);
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    }
                } else {
                    Drawable drawable = this.localImageDrawable;
                    if (drawable != null) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = this.localImageDrawable.getIntrinsicHeight();
                        if (intrinsicHeight > 0) {
                            dDoubleValue = ((double) intrinsicWidth) / ((double) intrinsicHeight);
                        }
                    }
                }
            }
            if (z && !z2) {
                size = View.MeasureSpec.getSize(i2);
                if (dDoubleValue > 0.0d) {
                    i = (int) (((double) size) * dDoubleValue);
                }
            } else if (z || !z2) {
                size = 0;
            } else {
                int size3 = View.MeasureSpec.getSize(i);
                i = size3;
                size = dDoubleValue > 0.0d ? (int) (((double) size3) / dDoubleValue) : 0;
            }
            int iMax2 = Math.max(i, getSuggestedMinimumWidth());
            iMax = Math.max(size, getSuggestedMinimumHeight());
            size2 = iMax2;
        } else {
            size2 = DXWidgetNode.DXMeasureSpec.getSize(i);
            iMax = DXWidgetNode.DXMeasureSpec.getSize(i2);
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(size2, i), DXWidgetNode.resolveSize(iMax, i2));
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        ImageView imageViewBuildView;
        IDXWebImageInterface dxWebImageInterface = DXGlobalCenter.getDxWebImageInterface(getDXRuntimeContext());
        if (dxWebImageInterface == null) {
            imageViewBuildView = new ImageView(context);
        } else {
            imageViewBuildView = dxWebImageInterface.buildView(context, isZoomEnabled());
        }
        imageViewBuildView.setTag(C19660R.id.dx_imageview_createview_timestamp_key, Long.valueOf(System.currentTimeMillis()));
        return imageViewBuildView;
    }

    public void setImageScaleType(ImageView imageView, int i) {
        if (i == 0) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return;
        }
        if (i == 1) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if (i == 2) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXImageWidgetNode) {
            DXImageWidgetNode dXImageWidgetNode = (DXImageWidgetNode) dXWidgetNode;
            this.dxImageNodeProperty = dXImageWidgetNode.dxImageNodeProperty;
            this.aspectRatio = dXImageWidgetNode.aspectRatio;
            this.imageUrl = dXImageWidgetNode.imageUrl;
            this.scaleType = dXImageWidgetNode.scaleType;
            this.localImageDrawable = dXImageWidgetNode.localImageDrawable;
            this.animated = dXImageWidgetNode.animated;
            this.forceOriginal = dXImageWidgetNode.forceOriginal;
            this.downloadType = dXImageWidgetNode.downloadType;
            this.filterType = dXImageWidgetNode.filterType;
            this.progressiveLoading = dXImageWidgetNode.progressiveLoading;
            this.mFadeIn = dXImageWidgetNode.mFadeIn;
            this.zoomEnabled = dXImageWidgetNode.zoomEnabled;
        }
    }

    @Override // com.taobao.android.dinamicx.PrefetchListener
    public void onPrefetchSuccess() {
        if (DXConfigCenter.isOpenImageDecideUrl()) {
            decidedUrlWithExpectedSize(true);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        boolean zIsEnableImageAutoRelease;
        int[] iArr;
        DXTraceUtil.beginSection(" build option ");
        ImageView imageView = (ImageView) view;
        ImageOption imageOptionDecidedUrlWithExpectedSize = (needDecideWithExpectedSize() && this.decidedUrl == null) ? decidedUrlWithExpectedSize(false) : null;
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
            if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0) {
                imageOptionDecidedUrlWithExpectedSize.listener = new ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXImageWidgetNode.1
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(ImageResult imageResult) {
                        Drawable drawable = imageResult.drawable;
                        if (drawable != null) {
                            int intrinsicWidth = drawable.getIntrinsicWidth();
                            int intrinsicHeight = drawable.getIntrinsicHeight();
                            if (intrinsicHeight > 0) {
                                DXImageWidgetNode.imageRatioCache.put(darkImageUrl, Double.valueOf(((double) intrinsicWidth) / ((double) intrinsicHeight)));
                            }
                        }
                        DXWidgetNode widgetNode = DXImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
                        if (widgetNode == null) {
                            return false;
                        }
                        if (widgetNode instanceof DXImageWidgetNode) {
                            ((DXImageWidgetNode) widgetNode).postImageLoadCompleteEvent();
                        }
                        widgetNode.setNeedLayout();
                        return false;
                    }
                };
            } else if (DXABGlobalManager.isDxScrollHitchRateDinamicX() && getEventHandlersExprNode() != null && getEventHandlersExprNode().indexOfKey(DXIMAGEVIEW_ONIMAGELOADCOMPLETE) >= 0) {
                imageOptionDecidedUrlWithExpectedSize.listener = new ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXImageWidgetNode.2
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(ImageResult imageResult) {
                        DXWidgetNode widgetNode = DXImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
                        if (!(widgetNode instanceof DXImageWidgetNode)) {
                            return false;
                        }
                        ((DXImageWidgetNode) widgetNode).postImageLoadCompleteEvent();
                        return false;
                    }
                };
            } else {
                imageOptionDecidedUrlWithExpectedSize.listener = new ImageLoadListener() { // from class: com.taobao.android.dinamicx.widget.DXImageWidgetNode.3
                    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.ImageLoadListener
                    public boolean onHappen(ImageResult imageResult) {
                        DXWidgetNode widgetNode = DXImageWidgetNode.this.getDXRuntimeContext().getWidgetNode();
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
            int drawableId = getDrawableId(context, getPlaceHolderName());
            imageOptionDecidedUrlWithExpectedSize.placeHolderResId = drawableId;
            if (drawableId == 0) {
                imageOptionDecidedUrlWithExpectedSize.placeHolder = getPlaceHolder();
            }
        }
        if (this.needSetBackground) {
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
                DXLog.m78474e(TAG, "setImagePerformanceOption", th2);
                DXExceptionUtil.printStack(th2);
            }
        }
        DXTraceUtil.beginSection("uikit setImage ");
        imageOptionDecidedUrlWithExpectedSize.mWhenNullClearImg = isLoadImgWhenNullClearImg_Android();
        imageOptionDecidedUrlWithExpectedSize.mFadeIn = getFadeIn();
        imageOptionDecidedUrlWithExpectedSize.fuzzyMatchCache = isFuzzyMatchCache();
        imageOptionDecidedUrlWithExpectedSize.strictMatchCache = isStrictMatchCache();
        if (getDXRuntimeContext().getEngine() != null && getDXRuntimeContext().getEngine().getConfig() != null) {
            imageOptionDecidedUrlWithExpectedSize.imageRenderStrategy = getDXRuntimeContext().getEngine().getConfig().getImageRenderStrategy();
        }
        if (imageOptionDecidedUrlWithExpectedSize.imageRenderStrategy <= 0 && getDXRuntimeContext() != null && getDXRuntimeContext().getEngineContext() != null && !getDXRuntimeContext().getEngineContext().isInImageBlackList()) {
            if (!DXABGlobalManager.isDxScrollHitchRateImagePost()) {
                if (DXABGlobalManager.isDxScrollHitchRateImage()) {
                    imageOptionDecidedUrlWithExpectedSize.imageRenderStrategy = 2;
                }
            } else {
                imageOptionDecidedUrlWithExpectedSize.imageRenderStrategy = 1;
            }
        }
        if (isZoomEnabled()) {
            imageOptionDecidedUrlWithExpectedSize.autoRelease = false;
        }
        dxWebImageInterface.setImage(imageView, darkImageUrl, imageOptionDecidedUrlWithExpectedSize);
        DXTraceUtil.endSection();
        DXTraceUtil.beginSection("uikit setFilterToImageView ");
        ImageFilterUtil.setFilterToImageView(imageView, this.filterType);
        DXTraceUtil.endSection();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean extraHandleDark() {
        return !TextUtils.isEmpty(getDarkImageUrl()) || isNeedDarkModeOverlay();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        if (this.needSetBackground) {
            view.setBackgroundColor(tryFetchDarkModeColor("backGroundColor", 1, getBackGroundColor()));
        }
    }

    public void postImageLoadCompleteEvent() {
        postEvent(new ImageLoadCompleteEvent(this.imageUrl, getDarkImageUrl()));
    }

    public ImageOption decidedUrlWithExpectedSize(boolean z) {
        String darkImageUrl;
        String str;
        long jNanoTime = System.nanoTime();
        ImageOption imageOptionBuildSimpleImageOption = null;
        try {
            IDXWebImageUrlInterface dxWebImageUrlInterface = DXGlobalCenter.getDxWebImageUrlInterface();
            if (dxWebImageUrlInterface != null) {
                if (!this.animated && !this.forceOriginal && this.downloadType != 1) {
                    if (needHandleDark(getDXRuntimeContext()) && !TextUtils.isEmpty(getDarkImageUrl())) {
                        darkImageUrl = getDarkImageUrl();
                    } else {
                        darkImageUrl = this.imageUrl;
                    }
                    if (!TextUtils.isEmpty(darkImageUrl)) {
                        imageOptionBuildSimpleImageOption = buildSimpleImageOption();
                        this.decidedUrl = dxWebImageUrlInterface.decideUrl(darkImageUrl, needDecideWithExpectedSize() ? getExpectedImageWidth() : getMeasuredWidth(), needDecideWithExpectedSize() ? getExpectedImageHeight() : getMeasuredHeight(), imageOptionBuildSimpleImageOption);
                        if (DinamicXEngine.isDebug()) {
                            String[] strArr = new String[1];
                            if (z) {
                                str = "执行了异步时测量阶段decideUrl";
                            } else {
                                str = "预先decideUrl by expectedSize " + getExpectedImageWidth() + " x " + getExpectedImageHeight();
                            }
                            strArr[0] = str;
                            DXLog.m78478i("PrefetchImageUrl", strArr);
                            DXLog.m78478i("PrefetchImageUrl", "realImageUrl=" + darkImageUrl + ", \n decidedUrl=" + this.decidedUrl);
                        }
                    }
                } else {
                    this.decidedUrl = null;
                }
            }
        } catch (Throwable th) {
            DXError dXError = new DXError(getDXRuntimeContext().getBizType());
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DX_SIMPLE_PREFETCH_LISTENER_CRASH);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78478i("PrefetchImageUrl", "cost " + ((System.nanoTime() - jNanoTime) / 1000000.0f) + "ms");
        }
        return imageOptionBuildSimpleImageOption;
    }

    public boolean needDecideWithExpectedSize() {
        return getExpectedImageWidth() > 0 && getExpectedImageHeight() > 0;
    }

    public ImageOption buildSimpleImageOption() {
        ImageOption imageOption = new ImageOption();
        DXEngineConfig config = getDXRuntimeContext().getConfig();
        if (TextUtils.isEmpty(getImageBiztype()) && config != null) {
            imageOption.module = config.getImageBizType();
            imageOption.setImageQuality(config.getImageQuality());
        } else {
            imageOption.setImageQuality(null);
            imageOption.module = getImageBiztype();
        }
        if (getImageBizId() == 0 && config != null) {
            imageOption.moduleId = getDXRuntimeContext().getConfig().getImageBizId();
        } else {
            imageOption.moduleId = getImageBizId();
        }
        if (config != null && config.getPriorityModuleName() != null) {
            imageOption.priorityModuleName = config.getPriorityModuleName();
        }
        if (!this.animated && getBlurRadius() > 0) {
            imageOption.blurRadius = Math.min(getBlurRadius(), 25);
            imageOption.blurSampling = Math.max(1, getBlurScale_android());
        }
        imageOption.downloadType = this.downloadType;
        int i = this.layoutWidth;
        if (i == -2 && this.layoutHeight != -2) {
            imageOption.sizeType = "heightLimit";
            imageOption.isNeedLimitSize = true;
        } else if (i != -2 && this.layoutHeight == -2) {
            imageOption.sizeType = "widthLimit";
            imageOption.isNeedLimitSize = true;
        }
        return imageOption;
    }

    public void setLocalImage(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
    }

    public void setLocalRes(ImageView imageView, String str) {
        if (str == null) {
            imageView.setImageDrawable(null);
            imageView.setTag(DinamicTagKey.TAG_IMAGE_NAME, null);
            return;
        }
        int i = DinamicTagKey.TAG_IMAGE_NAME;
        if (str.equals((String) imageView.getTag(i))) {
            return;
        }
        LoadDrawableTask loadDrawableTask = new LoadDrawableTask(imageView, str);
        if (isAsyncImageLoad()) {
            imageView.setTag(DinamicTagKey.TAG_CURRENT_IMAGE_NAME, str);
            DXRunnableManager.scheduledAsyncTask(loadDrawableTask, new Void[0]);
        } else {
            imageView.setImageDrawable(loadDrawableTask.getDrawable());
            imageView.setTag(i, str);
        }
    }

    public static class LoadDrawableTask extends AsyncTask<Void, Void, Drawable> {
        private Context context;
        private WeakReference<ImageView> imageViewWeakReference;
        private String localImageName;

        public LoadDrawableTask(ImageView imageView, String str) {
            this.imageViewWeakReference = new WeakReference<>(imageView);
            this.localImageName = str;
            this.context = imageView.getContext().getApplicationContext();
        }

        @Override // android.os.AsyncTask
        public Drawable doInBackground(Void... voidArr) {
            return getDrawable();
        }

        @Nullable
        public Drawable getDrawable() {
            int drawableId = DXImageWidgetNode.getDrawableId(this.context, this.localImageName);
            if (drawableId == 0) {
                return null;
            }
            try {
                return this.context.getDrawable(drawableId);
            } catch (Exception e) {
                Log.e(DXImageWidgetNode.TAG, "Get layout parser exception", e);
                return null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0165 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0166  */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onPostExecute(Drawable drawable) {
            ImageView imageView;
            String str;
            Throwable th;
            View rootView;
            DXTemplateItem dxTemplateItem = null;
            try {
                imageView = this.imageViewWeakReference.get();
                if (imageView == null) {
                    return;
                }
                try {
                    if (this.localImageName.equals((String) imageView.getTag(DinamicTagKey.TAG_CURRENT_IMAGE_NAME))) {
                        imageView.setImageDrawable(drawable);
                        imageView.setTag(DinamicTagKey.TAG_IMAGE_NAME, this.localImageName);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Context context = imageView.getContext();
                        if (context instanceof Activity) {
                            rootView = ((Activity) context).getWindow().getDecorView();
                        } else {
                            rootView = imageView.getRootView();
                        }
                        ViewParent parent = rootView.getParent();
                        Field declaredField = parent.getClass().getDeclaredField("mLocation");
                        declaredField.setAccessible(true);
                        th = (Throwable) declaredField.get(parent);
                        try {
                            Field declaredField2 = parent.getClass().getDeclaredField("mThread");
                            declaredField2.setAccessible(true);
                            Thread thread = (Thread) declaredField2.get(parent);
                            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(imageView);
                            StringBuilder sb = new StringBuilder();
                            sb.append(" currentThreadName: ");
                            sb.append(Thread.currentThread().getName());
                            sb.append(" Activity Name: ");
                            sb.append(imageView.getContext().getClass().getName());
                            sb.append(" viewRootThreadName: ");
                            sb.append(thread.getName());
                            sb.append(" currentStack: ");
                            sb.append(DXExceptionUtil.getStackTrace(th));
                            sb.append(" imageName: ");
                            sb.append(this.localImageName);
                            String string = sb.toString();
                            try {
                                sb.append(" viewRootBuildStack: ");
                                sb.append(DXExceptionUtil.getStackTrace(th));
                                DXError dXError = new DXError(nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getBizType());
                                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_NATIVE_CRASH_17);
                                dXErrorInfo.reason = sb.toString();
                                dxTemplateItem = nodeFromTagWidgetNodeOnView.getDXRuntimeContext().getDxTemplateItem();
                                dXError.dxTemplateItem = dxTemplateItem;
                                dXError.dxErrorInfoList.add(dXErrorInfo);
                                DXAppMonitor.trackerError(dXError);
                            } catch (Throwable th3) {
                                str = string;
                                th = th3;
                                DXError dXError2 = new DXError(DXCrashUtil.bizType);
                                DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_NATIVE_CRASH_18);
                                dXErrorInfo2.reason = DXCrashUtil.getInfo() + "_trace: " + DXExceptionUtil.getStackTrace(th);
                                dXError2.dxErrorInfoList.add(dXErrorInfo2);
                                DXAppMonitor.trackerError(dXError2);
                                string = str;
                                if (dxTemplateItem != null) {
                                    string = "templateInfo: " + dxTemplateItem.getIdentifier() + string;
                                }
                                if (!DXConfigCenter.isThrowException()) {
                                    throw new RuntimeException(string, th);
                                }
                                return;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = null;
                        th = null;
                    }
                    if (dxTemplateItem != null) {
                    }
                    if (!DXConfigCenter.isThrowException()) {
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                imageView = null;
            }
        }
    }

    public static int getDrawableId(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        Integer numValueOf = resCache.get(str);
        if (numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, "drawable", context.getPackageName()));
                resCache.put(str, numValueOf);
            } catch (Exception unused) {
                return 0;
            }
        }
        return numValueOf.intValue();
    }

    public static class ImageOption {
        public boolean animated;
        int blurRadius;
        int blurSampling;
        public int borderColor;
        public int borderWidth;
        public int[] cornerRadii;
        public double darkModeOverlayOpacity;
        private int downloadType;
        public boolean enableSizeInLayoutParams;
        private Map<String, String> extendParams;
        public boolean forceOriginal;
        public boolean forceSkipAutoSize;
        private int imageRenderStrategy;
        public boolean isNeedBorderColor;
        public boolean isNeedBorderWidth;
        public boolean isNeedClipRadius;
        private boolean isNeedLimitSize;
        public boolean isNeedSetImageUrl;
        public ImageLoadListener listener;
        public AnimatedListener mAnimatedListener;
        public boolean mFadeIn;
        public DXEngineConfig.ImageQuality mImageQuality;
        public int maxPlayCount;
        public String module;
        public int moduleId;
        public boolean needDarkModeOverlay;
        private Map<String, String> openTraceContext;
        public Drawable placeHolder;
        public int placeHolderResId;
        public String priorityModuleName;
        boolean progressiveLoading;
        public String sizeType;
        public boolean autoRelease = true;
        public boolean mWhenNullClearImg = true;
        public boolean loadImgWhenNullClearImg_Android = true;
        public boolean fuzzyMatchCache = false;
        public boolean strictMatchCache = false;
        public boolean isAsyncPost = false;

        public int getImageRenderStrategy() {
            return this.imageRenderStrategy;
        }

        public int getDownloadType() {
            return this.downloadType;
        }

        public boolean isNeedSetImageUrl() {
            return this.isNeedSetImageUrl;
        }

        public boolean isNeedClipRadius() {
            return this.isNeedClipRadius;
        }

        public boolean isNeedLimitSize() {
            return this.isNeedLimitSize;
        }

        public boolean isNeedBorderColor() {
            return this.isNeedBorderColor;
        }

        public boolean isNeedBorderWidth() {
            return this.isNeedBorderWidth;
        }

        public boolean isForceOriginal() {
            return this.forceOriginal;
        }

        public boolean isNeedDarkModeOverlay() {
            return this.needDarkModeOverlay;
        }

        public boolean isAnimated() {
            return this.animated;
        }

        public boolean isAutoRelease() {
            return this.autoRelease;
        }

        public double getDarkModeOverlayOpacity() {
            return this.darkModeOverlayOpacity;
        }

        public int[] getCornerRadii() {
            return this.cornerRadii;
        }

        public String getModule() {
            return this.module;
        }

        public String getPriorityModuleName() {
            return this.priorityModuleName;
        }

        public int getPlaceHolderResId() {
            return this.placeHolderResId;
        }

        public Drawable getPlaceHolder() {
            return this.placeHolder;
        }

        public String getSizeType() {
            return this.sizeType;
        }

        public ImageLoadListener getListener() {
            return this.listener;
        }

        public int getBorderColor() {
            return this.borderColor;
        }

        public int getBorderWidth() {
            return this.borderWidth;
        }

        public int getMaxPlayCount() {
            return this.maxPlayCount;
        }

        public AnimatedListener getAnimatedListener() {
            return this.mAnimatedListener;
        }

        public void setAnimatedListener(AnimatedListener animatedListener) {
            this.mAnimatedListener = animatedListener;
        }

        public Map<String, String> getExtendParams() {
            return this.extendParams;
        }

        public Object getExtendParam(String str) {
            Map<String, String> map = this.extendParams;
            if (map != null) {
                return map.get(str);
            }
            return null;
        }

        public Map<String, String> getOpenTraceContext() {
            return this.openTraceContext;
        }

        public void setOpenTraceContext(Map<String, String> map) {
            this.openTraceContext = map;
        }

        public void putExtendParams(String str, String str2) {
            if (this.extendParams == null) {
                this.extendParams = new ConcurrentHashMap();
            }
            this.extendParams.put(str, str2);
        }

        public boolean isProgressiveLoading() {
            return this.progressiveLoading;
        }

        public void setProgressiveLoading(boolean z) {
            this.progressiveLoading = z;
        }

        public boolean isEnableSizeInLayoutParams() {
            return this.enableSizeInLayoutParams;
        }

        public int getBlurRadius() {
            return this.blurRadius;
        }

        public int getBlurSampling() {
            return this.blurSampling;
        }

        public DXEngineConfig.ImageQuality getImageQuality() {
            return this.mImageQuality;
        }

        public void setImageQuality(DXEngineConfig.ImageQuality imageQuality) {
            this.mImageQuality = imageQuality;
        }

        public boolean isLoadImgWhenNullClearImg_Android() {
            return this.loadImgWhenNullClearImg_Android;
        }

        public boolean ismFadeIn() {
            return this.mFadeIn;
        }

        public boolean isFuzzyMatchCache() {
            return this.fuzzyMatchCache;
        }

        public void setFuzzyMatchCache(boolean z) {
            this.fuzzyMatchCache = z;
        }
    }

    public static class ImageLoadCompleteEvent extends DXEvent {
        private final String darkImageUrl;
        private final String imageUrl;

        public ImageLoadCompleteEvent(String str, String str2) {
            super(DXImageWidgetNode.DXIMAGEVIEW_ONIMAGELOADCOMPLETE);
            this.imageUrl = str;
            this.darkImageUrl = str2;
            HashMap map = new HashMap();
            map.put(XQRichTextView.IMAGE_URL, str == null ? DXExprVar.ofNull() : DXExprVar.ofString(str));
            map.put("darkImageUrl", str2 == null ? DXExprVar.ofNull() : DXExprVar.ofString(str2));
            setArgs(map);
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getDarkImageUrl() {
            return this.darkImageUrl;
        }
    }

    public void setImageUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.decidedUrl = null;
        }
        this.imageUrl = str;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setScaleType(int i) {
        this.scaleType = i;
    }

    public int getScaleType() {
        return this.scaleType;
    }

    public void setLocalImageDrawable(Drawable drawable) {
        this.localImageDrawable = drawable;
    }

    public Drawable getLocalImageDrawable() {
        return this.localImageDrawable;
    }

    public void setAspectRatio(double d) {
        this.aspectRatio = d;
    }

    public double getAspectRatio() {
        return this.aspectRatio;
    }

    public void setImageName(String str) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.imageName = str;
    }

    public String getImageName() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return null;
        }
        return dXImageNodeProperty.imageName;
    }

    public void setDxImageNodePropertyBeforeCheck() {
        if (this.dxImageNodeProperty == null) {
            this.dxImageNodeProperty = new DXImageNodeProperty();
            this.imagePropertyDeepCloneFlag = true;
        }
        if (this.imagePropertyDeepCloneFlag) {
            return;
        }
        this.dxImageNodeProperty = this.dxImageNodeProperty.deepClone();
        this.imagePropertyDeepCloneFlag = true;
    }

    public boolean isAnimated() {
        return this.animated;
    }

    public void setAnimated(boolean z) {
        this.animated = z;
    }

    public boolean isAsyncImageLoad() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return true;
        }
        return dXImageNodeProperty.asyncImageLoad;
    }

    public void setAsyncImageLoad(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.asyncImageLoad = z;
    }

    public boolean isAutoRelease() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return true;
        }
        return dXImageNodeProperty.autoRelease;
    }

    public void setAutoRelease(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.autoRelease = z;
    }

    public void setPlaceHolderName(String str) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.placeHolderName = str;
    }

    public void setPlaceHolder(Drawable drawable) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.placeHolder = drawable;
    }

    public String getPlaceHolderName() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return null;
        }
        return dXImageNodeProperty.placeHolderName;
    }

    public Drawable getPlaceHolder() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return null;
        }
        return dXImageNodeProperty.placeHolder;
    }

    public void setImagePerformanceOption(ImageView imageView, ImageOption imageOption) {
        if (imageOption == null || imageView == null) {
            return;
        }
        boolean z = imageView.getTag(C19660R.id.dx_imageview_renderview_timestamp_key) != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        imageView.setTag(C19660R.id.dx_imageview_renderview_timestamp_key, Long.valueOf(jCurrentTimeMillis));
        imageOption.putExtendParams("DXImageViewOnCreateTimestampKey", String.valueOf(imageView.getTag(C19660R.id.dx_imageview_createview_timestamp_key)));
        imageOption.putExtendParams("DXImageViewOnRenderTimestampKey", String.valueOf(jCurrentTimeMillis));
        imageOption.putExtendParams("DXImageViewIsReuseKey", String.valueOf(z));
        imageOption.putExtendParams("DXImageViewRenderTypeKey", String.valueOf(getDXRuntimeContext().getRenderType()));
        imageOption.putExtendParams("DXImageViewIsMainKey", String.valueOf(Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()));
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXImageWidgetNode.class;
    }

    public String getImageBiztype() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return null;
        }
        return dXImageNodeProperty.imageBiztype;
    }

    public void setImageBiztype(String str) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.imageBiztype = str;
    }

    public int getExpectedImageHeight() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 0;
        }
        return dXImageNodeProperty.expectedImageHeight;
    }

    public void setExpectedImageHeight(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.expectedImageHeight = i;
    }

    public int getExpectedImageWidth() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 0;
        }
        return dXImageNodeProperty.expectedImageWidth;
    }

    public void setExpectedImageWidth(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.expectedImageWidth = i;
    }

    public boolean isNeedDarkModeOverlay() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return false;
        }
        return dXImageNodeProperty.needDarkModeOverlay;
    }

    public void setNeedDarkModeOverlay(boolean z) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.needDarkModeOverlay = z;
    }

    public int getEnableSizeInLayoutParams() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return DXConfigCenter.isImageEnableSizeInLayoutParams() ? 1 : -1;
        }
        return dXImageNodeProperty.enableSizeInLayoutParams;
    }

    public void setEnableSizeInLayoutParams(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.enableSizeInLayoutParams = i;
    }

    public int getImageBizId() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 0;
        }
        return dXImageNodeProperty.imageBizId;
    }

    public void setImageBizId(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.imageBizId = i;
    }

    public int getBlurRadius() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 0;
        }
        return dXImageNodeProperty.blurRadius;
    }

    public void setBlurRadius(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.blurRadius = i;
    }

    public int getBlurScale_android() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 2;
        }
        return dXImageNodeProperty.blurScale_android;
    }

    public void setBlurScale_android(int i) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.blurScale_android = i;
    }

    public double getDarkModeOverlayOpacity() {
        DXImageNodeProperty dXImageNodeProperty = this.dxImageNodeProperty;
        if (dXImageNodeProperty == null) {
            return 0.5d;
        }
        return dXImageNodeProperty.darkModeOverlayOpacity;
    }

    public void setDarkModeOverlayOpacity(double d) {
        setDxImageNodePropertyBeforeCheck();
        this.dxImageNodeProperty.darkModeOverlayOpacity = d;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindRenderOptions(DXRenderOptions dXRenderOptions) {
        DXNeedBindViewOption.DXNeedBindImageOption imageOption;
        if (dXRenderOptions == null || dXRenderOptions.getNeedBindViewOption() == null || (imageOption = dXRenderOptions.getNeedBindViewOption().getImageOption()) == null) {
            return;
        }
        setFadeIn(imageOption.ismFadeIn());
        setLoadImgWhenNullClearImg_Android(imageOption.ismWhenNullClearImg());
        setAutoRelease(imageOption.isAutoRelease());
    }

    public boolean hasAspectRatioAttribute() {
        return this.hasAspectRatioAttribute;
    }

    public void setFadeIn(boolean z) {
        this.mFadeIn = z;
    }

    public boolean getFadeIn() {
        return this.mFadeIn;
    }

    public boolean isZoomEnabled() {
        return this.zoomEnabled && DXConfigCenter.isZoomableImageViewControl();
    }
}
