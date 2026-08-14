package com.tmall.campus.p1499ui.widget.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.anythink.core.common.p117d.C4559i;
import com.mobile.auth.gatewayauth.Constant;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$styleable;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.p1499ui.util.BannerUtil;
import com.tmall.campus.p1499ui.widget.banner.indicator.BaseIndicator;
import com.tmall.campus.p1499ui.widget.banner.indicator.CircleIndicator;
import com.tmall.campus.p1499ui.widget.banner.indicator.IndicatorType;
import com.tmall.campus.p1499ui.widget.banner.indicator.RectIndicator;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Banner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\b\u0014\u0018\u0000 \u007f*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003:\u0004~\u007f\u0080\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CJ\u000e\u0010D\u001a\u00020A2\u0006\u0010E\u001a\u00020FJ\b\u0010G\u001a\u00020AH\u0002J\u0010\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0014J\u0010\u0010K\u001a\u00020\u001b2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010O\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010P\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010Q\u001a\u00020A2\u0006\u0010I\u001a\u00020JH\u0002J\b\u0010R\u001a\u00020\u000bH\u0002J\b\u0010S\u001a\u00020\u000bH\u0002J\b\u0010T\u001a\u00020\u000bH\u0002J\u0010\u0010U\u001a\u00020A2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010V\u001a\u00020A2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010W\u001a\u00020AH\u0002J\u001a\u0010X\u001a\u00020A2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010Y\u001a\u00020AH\u0002J\b\u0010Z\u001a\u00020AH\u0014J\u0010\u0010[\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010\\\u001a\u00020AH\u0014J\u0010\u0010]\u001a\u00020\u001b2\u0006\u0010^\u001a\u00020MH\u0016J\u0010\u0010_\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010`\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010a\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\u0017\u0010b\u001a\u00020A2\b\u0010c\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010dJ\u0006\u0010e\u001a\u00020AJ\u0014\u0010f\u001a\u00020A2\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000%J\u000e\u0010h\u001a\u00020A2\u0006\u0010i\u001a\u00020\u001bJ\u000e\u0010j\u001a\u00020A2\u0006\u0010c\u001a\u00020\u000bJ\u0014\u0010k\u001a\u00020A2\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000mJ\u000e\u0010n\u001a\u00020A2\u0006\u0010o\u001a\u00020\u000bJ\u000e\u0010p\u001a\u00020A2\u0006\u0010q\u001a\u00020\u000bJ\u0014\u0010r\u001a\u00020A2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u000008J\u0014\u0010t\u001a\u00020A2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000:J\u000e\u0010u\u001a\u00020A2\u0006\u0010v\u001a\u00020\u000bJ\u000e\u0010w\u001a\u00020A2\u0006\u0010c\u001a\u00020\u000bJ\u000e\u0010x\u001a\u00020A2\u0006\u0010y\u001a\u00020\u000bJ\u000e\u0010z\u001a\u00020A2\u0006\u0010{\u001a\u00020\u001bJ\b\u0010|\u001a\u00020AH\u0002J\b\u0010}\u001a\u00020AH\u0002R\u001a\u0010\r\u001a\u000e\u0018\u00010\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\"\u001a\f0#R\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u000e\u00100\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u0012\u00103\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u00104\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u0012\u00106\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u0016\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00109\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010>\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u0012\u0010?\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010/¨\u0006\u0081\u0001"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/Banner;", "T", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/DefaultLifecycleObserver;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttrStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bannerOnPageChangeCallback", "Lcom/tmall/campus/ui/widget/banner/Banner$BannerOnPageChangeCallback;", "bottomMargin", "", "compositePageTransformer", "Landroidx/viewpager2/widget/CompositePageTransformer;", "cornerRadius", "indicatorHeight", "indicatorRadius", "indicatorSpan", "indicatorType", "Lcom/tmall/campus/ui/widget/banner/indicator/IndicatorType;", "indicatorWidth", "isAutoLoop", "", "isDragging", "isInfiniteLoop", "isScrolled", "Ljava/lang/Boolean;", "loopGapTime", "", "loopTask", "Lcom/tmall/campus/ui/widget/banner/Banner$LoopTask;", "mAdapter", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "mCornerPaint", "Landroid/graphics/Paint;", "mImagePaint", "mIndicator", "Lcom/tmall/campus/ui/widget/banner/indicator/BaseIndicator;", "mStartPosition", "mStartX", "mStartY", "mTempPosition", "Ljava/lang/Integer;", "mTouchSlop", "mViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "needIndicator", "needRoundCorner", "normalColor", "normalStrokeColor", "onBackgroundChangeCallback", "Lcom/tmall/campus/ui/widget/banner/OnBackgroundChangeCallback;", "onPullRefreshColorChangeCallback", "Lcom/tmall/campus/ui/widget/banner/OnPullRefreshColorCallback;", "pageResList", "", "pagerScrollDuration", "selectedColor", "selectedStrokeColor", "addLifeCycleObserver", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "addPageTransformer", "pageTransformer", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "destroy", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "drawBottomLeft", "drawBottomRight", "drawTopLeft", "drawTopRight", "getCurrentItem", "getItemCount", "getRealCount", "init", "initIndicator", "initIndicatorAttr", "initTypedArray", "initViewPagerScrollProxy", "onAttachedToWindow", MessageID.onDestroy, "onDetachedFromWindow", "onInterceptTouchEvent", "event", "onResume", "onStart", MessageID.onStop, "recoverToNormal", "position", "(Ljava/lang/Integer;)V", "removeIndicator", "setAdapter", "adapter", "setAutoLoop", "autoLoop", "setCurrentItem", "setData", "data", "", "setLoopInterval", "interval", "setOffscreenPageLimit", "offscreenPageLimit", "setOnBackgroundChangeListener", "listener", "setOnPullRefreshColorChangeListener", "setOrientation", Constant.PROTOCOL_WEB_VIEW_ORIENTATION, "setPosition", "setScrollDuration", "duration", "setUserInputEnabled", "enable", "start", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "BannerOnPageChangeCallback", "Companion", "LoopTask", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Banner.kt\ncom/tmall/campus/ui/widget/banner/Banner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
public final class Banner<T> extends FrameLayout implements DefaultLifecycleObserver {

    @Nullable
    public Banner<T>.BannerOnPageChangeCallback bannerOnPageChangeCallback;
    public float bottomMargin;

    @Nullable
    public CompositePageTransformer compositePageTransformer;
    public float cornerRadius;
    public float indicatorHeight;
    public float indicatorRadius;
    public float indicatorSpan;

    @NotNull
    public IndicatorType indicatorType;
    public float indicatorWidth;
    public boolean isAutoLoop;
    public boolean isDragging;
    public boolean isInfiniteLoop;

    @Nullable
    public Boolean isScrolled;
    public long loopGapTime;
    public Banner<T>.LoopTask loopTask;

    @Nullable
    public BaseRecyclerAdapter<T> mAdapter;
    public Paint mCornerPaint;
    public Paint mImagePaint;

    @Nullable
    public BaseIndicator mIndicator;
    public int mStartPosition;
    public float mStartX;
    public float mStartY;

    @Nullable
    public Integer mTempPosition;
    public int mTouchSlop;
    public ViewPager2 mViewPager;

    @Nullable
    public Boolean needIndicator;
    public boolean needRoundCorner;

    @Nullable
    public Integer normalColor;

    @Nullable
    public Integer normalStrokeColor;

    @Nullable
    public OnBackgroundChangeCallback<T> onBackgroundChangeCallback;

    @Nullable
    public OnPullRefreshColorCallback<T> onPullRefreshColorChangeCallback;

    @NotNull
    public List<T> pageResList;
    public int pagerScrollDuration;

    @Nullable
    public Integer selectedColor;

    @Nullable
    public Integer selectedStrokeColor;

    /* JADX INFO: compiled from: Banner.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IndicatorType.values().length];
            try {
                iArr[IndicatorType.RECTANGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.indicatorType = IndicatorType.CIRCLE;
        this.pageResList = new ArrayList();
        this.mStartPosition = 1;
        this.pagerScrollDuration = 250;
        this.loopGapTime = 3500L;
        this.isInfiniteLoop = true;
        this.isAutoLoop = true;
        this.needRoundCorner = true;
        this.indicatorWidth = 5.0f;
        this.indicatorHeight = 3.0f;
        this.indicatorRadius = 4.0f;
        this.indicatorSpan = 5.0f;
        this.bottomMargin = 10.0f;
        this.cornerRadius = 16.0f;
        init(context);
        initTypedArray(context, attributeSet);
    }

    private final void init(Context context) {
        Log.d(C4559i.o.f11462c, "init: " + this);
        Paint paint = new Paint();
        Paint paint2 = null;
        paint.setXfermode(null);
        this.mImagePaint = paint;
        Paint paint3 = new Paint();
        this.mCornerPaint = paint3;
        paint3.setColor(-1);
        Paint paint4 = this.mCornerPaint;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint4 = null;
        }
        paint4.setAntiAlias(true);
        Paint paint5 = this.mCornerPaint;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint5 = null;
        }
        paint5.setStyle(Paint.Style.FILL);
        Paint paint6 = this.mCornerPaint;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
        } else {
            paint2 = paint6;
        }
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.bannerOnPageChangeCallback = new BannerOnPageChangeCallback();
        ViewPager2 viewPager2 = new ViewPager2(context);
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        viewPager2.setOffscreenPageLimit(2);
        Banner<T>.BannerOnPageChangeCallback bannerOnPageChangeCallback = this.bannerOnPageChangeCallback;
        Intrinsics.checkNotNull(bannerOnPageChangeCallback);
        viewPager2.registerOnPageChangeCallback(bannerOnPageChangeCallback);
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        this.compositePageTransformer = compositePageTransformer;
        viewPager2.setPageTransformer(compositePageTransformer);
        this.mViewPager = viewPager2;
        addView(viewPager2);
        this.loopTask = new LoopTask(this, this);
    }

    private final void initTypedArray(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Banner);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.isInfiniteLoop = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Banner_isInfiniteLoop, true);
            this.isAutoLoop = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Banner_isAutoLoop, true);
            this.loopGapTime = typedArrayObtainStyledAttributes.getInt(R$styleable.Banner_loopGapTime, 3500);
            this.indicatorType = IndicatorType.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.Banner_indicatorType, 0)];
            this.indicatorWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_indicator_width, UnitExtensionsKt.getCorrectDp(5.0f));
            this.indicatorHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_indicator_height, UnitExtensionsKt.getCorrectDp(3.0f));
            this.indicatorRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_indicator_radius, UnitExtensionsKt.getCorrectDp(4.0f));
            this.indicatorSpan = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_indicator_span, UnitExtensionsKt.getCorrectDp(5.0f));
            this.bottomMargin = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_indicator_bottom_margin, UnitExtensionsKt.getCorrectDp(10.0f));
            this.normalColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.Banner_indicator_normal_color, -4487428));
            this.selectedColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.Banner_indicator_selected_color, -10354450));
            this.normalStrokeColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.Banner_indicator_normal_stroke_color, 0));
            this.selectedStrokeColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.Banner_indicator_selected_stroke_color, 0));
            this.needIndicator = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.Banner_need_indicator, true));
            this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.Banner_banner_cornerRadius, 16.0f);
            this.needRoundCorner = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Banner_need_round_corner, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mStartPosition = this.isInfiniteLoop ? 1 : 0;
    }

    private final void initIndicator(Context context) {
        BaseIndicator circleIndicator;
        if (Intrinsics.areEqual(this.needIndicator, Boolean.FALSE)) {
            return;
        }
        removeIndicator();
        if (WhenMappings.$EnumSwitchMapping$0[this.indicatorType.ordinal()] == 1) {
            circleIndicator = new RectIndicator(context);
        } else {
            circleIndicator = new CircleIndicator(context);
        }
        this.mIndicator = circleIndicator;
        initIndicatorAttr();
        BaseIndicator baseIndicator = this.mIndicator;
        addView(baseIndicator != null ? baseIndicator.getIndicatorView() : null);
    }

    private final void initIndicatorAttr() {
        BannerConfig config;
        BaseIndicator baseIndicator = this.mIndicator;
        if (baseIndicator != null && (config = baseIndicator.getConfig()) != null) {
            config.setIndicatorWidth(this.indicatorWidth);
            config.setIndicatorHeight(this.indicatorHeight);
            config.setIndicatorRadius(this.indicatorRadius);
            config.setIndicatorSpan(this.indicatorSpan);
            config.setBottomMargin((int) this.bottomMargin);
            config.setCornerRadius(this.cornerRadius);
            Intrinsics.checkNotNull(this.normalColor);
            config.setNormalColor(r1.intValue());
            Intrinsics.checkNotNull(this.selectedColor);
            config.setSelectedColor(r1.intValue());
            Intrinsics.checkNotNull(this.normalStrokeColor);
            config.setNormalStrokeColor(r1.intValue());
            Intrinsics.checkNotNull(this.selectedStrokeColor);
            config.setSelectedStrokeColor(r1.intValue());
        }
        BaseIndicator baseIndicator2 = this.mIndicator;
        if (baseIndicator2 != null) {
            baseIndicator2.onPageChange(getRealCount());
        }
        BaseIndicator baseIndicator3 = this.mIndicator;
        if (baseIndicator3 != null) {
            baseIndicator3.requestLayout();
        }
    }

    public final void initViewPagerScrollProxy() {
        try {
            ViewPager2 viewPager2 = this.mViewPager;
            ViewPager2 viewPager22 = null;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                viewPager2 = null;
            }
            View childAt = viewPager2.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) childAt;
            recyclerView.setOverScrollMode(2);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int i = this.pagerScrollDuration;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ProxyLayoutManager proxyLayoutManager = new ProxyLayoutManager(i, context, linearLayoutManager);
            recyclerView.setLayoutManager(proxyLayoutManager);
            Field declaredField = RecyclerView.LayoutManager.class.getDeclaredField("mRecyclerView");
            declaredField.setAccessible(true);
            declaredField.set(linearLayoutManager, recyclerView);
            Field declaredField2 = ViewPager2.class.getDeclaredField("mLayoutManager");
            declaredField2.setAccessible(true);
            ViewPager2 viewPager23 = this.mViewPager;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                viewPager23 = null;
            }
            declaredField2.set(viewPager23, proxyLayoutManager);
            Field declaredField3 = ViewPager2.class.getDeclaredField("mPageTransformerAdapter");
            declaredField3.setAccessible(true);
            ViewPager2 viewPager24 = this.mViewPager;
            if (viewPager24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                viewPager24 = null;
            }
            Object obj = declaredField3.get(viewPager24);
            if (obj != null) {
                Field declaredField4 = obj.getClass().getDeclaredField("mLayoutManager");
                declaredField4.setAccessible(true);
                declaredField4.set(obj, proxyLayoutManager);
            }
            Field declaredField5 = ViewPager2.class.getDeclaredField("mScrollEventAdapter");
            declaredField5.setAccessible(true);
            ViewPager2 viewPager25 = this.mViewPager;
            if (viewPager25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            } else {
                viewPager22 = viewPager25;
            }
            Object obj2 = declaredField5.get(viewPager22);
            Field declaredField6 = obj2.getClass().getDeclaredField("mLayoutManager");
            declaredField6.setAccessible(true);
            declaredField6.set(obj2, proxyLayoutManager);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }

    public final void setOffscreenPageLimit(int offscreenPageLimit) {
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setOffscreenPageLimit(offscreenPageLimit);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setData(@NotNull List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initIndicator(context);
        this.pageResList.clear();
        this.pageResList.addAll(data);
        BaseRecyclerAdapter<T> baseRecyclerAdapter = this.mAdapter;
        if (baseRecyclerAdapter != null) {
            baseRecyclerAdapter.setData((List<? extends T>) this.pageResList);
        }
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(this.mStartPosition, false);
        BaseIndicator baseIndicator = this.mIndicator;
        if (baseIndicator != null) {
            baseIndicator.onPageChange(getRealCount());
        }
        start();
    }

    public final void setOrientation(int orientation) {
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setOrientation(orientation);
    }

    public final void setScrollDuration(int duration) {
        this.pagerScrollDuration = duration;
        initViewPagerScrollProxy();
    }

    public final void setAdapter(@NotNull BaseRecyclerAdapter<T> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Log.d(C4559i.o.f11462c, "setAdapter: " + adapter);
        this.mAdapter = adapter;
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setAdapter(this.mAdapter);
    }

    public final void setLoopInterval(int interval) {
        if (interval < 1000) {
            this.loopGapTime = 1000L;
        } else {
            this.loopGapTime = interval;
        }
    }

    public final void setAutoLoop(boolean autoLoop) {
        this.isAutoLoop = autoLoop;
    }

    public final void addPageTransformer(@NotNull ViewPager2.PageTransformer pageTransformer) {
        Intrinsics.checkNotNullParameter(pageTransformer, "pageTransformer");
        CompositePageTransformer compositePageTransformer = this.compositePageTransformer;
        if (compositePageTransformer != null) {
            compositePageTransformer.addTransformer(pageTransformer);
        }
    }

    public final void setUserInputEnabled(boolean enable) {
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(enable);
    }

    public final void setOnBackgroundChangeListener(@NotNull OnBackgroundChangeCallback<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onBackgroundChangeCallback = listener;
    }

    public final void setOnPullRefreshColorChangeListener(@NotNull OnPullRefreshColorCallback<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPullRefreshColorChangeCallback = listener;
    }

    public final void addLifeCycleObserver(@Nullable LifecycleOwner owner) {
        if (owner != null) {
            owner.getLifecycle().addObserver(this);
        }
    }

    private final void start() {
        if (this.isAutoLoop) {
            stop();
            Banner<T>.LoopTask loopTask = this.loopTask;
            if (loopTask == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loopTask");
                loopTask = null;
            }
            postDelayed(loopTask, this.loopGapTime);
        }
    }

    private final void stop() {
        if (this.isAutoLoop) {
            Banner<T>.LoopTask loopTask = this.loopTask;
            if (loopTask == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loopTask");
                loopTask = null;
            }
            removeCallbacks(loopTask);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        if (!viewPager2.isUserInputEnabled()) {
            return super.dispatchTouchEvent(ev);
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            stop();
        } else if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            start();
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean z = true;
        if (action == 0) {
            this.mStartX = event.getX();
            this.mStartY = event.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            float x = event.getX();
            float y = event.getY();
            float fAbs = Math.abs(x - this.mStartX);
            float fAbs2 = Math.abs(y - this.mStartY);
            ViewPager2 viewPager2 = this.mViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                viewPager2 = null;
            }
            if (viewPager2.getOrientation() != 0 ? fAbs2 <= this.mTouchSlop || fAbs2 <= fAbs : fAbs <= this.mTouchSlop || fAbs <= fAbs2) {
                z = false;
            }
            this.isDragging = z;
            getParent().requestDisallowInterceptTouchEvent(this.isDragging);
        } else if (action == 3) {
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.needRoundCorner && this.cornerRadius > 0.0f) {
            RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            Paint paint = this.mImagePaint;
            if (paint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImagePaint");
                paint = null;
            }
            canvas.saveLayer(rectF, paint, 31);
            super.dispatchDraw(canvas);
            drawTopLeft(canvas);
            drawTopRight(canvas);
            drawBottomLeft(canvas);
            drawBottomRight(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    public final void drawTopLeft(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, this.cornerRadius);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(this.cornerRadius, 0.0f);
        float f = this.cornerRadius;
        float f2 = 2;
        path.arcTo(new RectF(0.0f, 0.0f, f * f2, f * f2), -90.0f, -90.0f);
        path.close();
        Paint paint = this.mCornerPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint = null;
        }
        canvas.drawPath(path, paint);
    }

    public final void drawTopRight(Canvas canvas) {
        int width = getWidth();
        Path path = new Path();
        float f = width;
        path.moveTo(f - this.cornerRadius, 0.0f);
        path.lineTo(f, 0.0f);
        path.lineTo(f, this.cornerRadius);
        float f2 = 2;
        float f3 = this.cornerRadius;
        path.arcTo(new RectF(f - (f2 * f3), 0.0f, f, f3 * f2), 0.0f, -90.0f);
        path.close();
        Paint paint = this.mCornerPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint = null;
        }
        canvas.drawPath(path, paint);
    }

    public final void drawBottomLeft(Canvas canvas) {
        int height = getHeight();
        Path path = new Path();
        float f = height;
        path.moveTo(0.0f, f - this.cornerRadius);
        path.lineTo(0.0f, f);
        path.lineTo(this.cornerRadius, f);
        float f2 = 2;
        float f3 = this.cornerRadius;
        path.arcTo(new RectF(0.0f, f - (f2 * f3), f3 * f2, f), 90.0f, 90.0f);
        path.close();
        Paint paint = this.mCornerPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint = null;
        }
        canvas.drawPath(path, paint);
    }

    public final void drawBottomRight(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        Path path = new Path();
        float f = width;
        float f2 = height;
        path.moveTo(f - this.cornerRadius, f2);
        path.lineTo(f, f2);
        path.lineTo(f, f2 - this.cornerRadius);
        float f3 = 2;
        float f4 = this.cornerRadius;
        path.arcTo(new RectF(f - (f3 * f4), f2 - (f3 * f4), f, f2), 0.0f, 90.0f);
        path.close();
        Paint paint = this.mCornerPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCornerPaint");
            paint = null;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getItemCount() {
        BaseRecyclerAdapter<T> baseRecyclerAdapter = this.mAdapter;
        if (baseRecyclerAdapter != null) {
            return baseRecyclerAdapter.getItemCount();
        }
        return 0;
    }

    private final int getRealCount() {
        BaseRecyclerAdapter<T> baseRecyclerAdapter = this.mAdapter;
        if (baseRecyclerAdapter != null) {
            return baseRecyclerAdapter.getRealCount();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentItem() {
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        return viewPager2.getCurrentItem();
    }

    public final void setCurrentItem(int position) {
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(position);
    }

    public final void removeIndicator() {
        BaseIndicator baseIndicator = this.mIndicator;
        if ((baseIndicator != null ? baseIndicator.getIndicatorView() : null) != null) {
            BaseIndicator baseIndicator2 = this.mIndicator;
            removeView(baseIndicator2 != null ? baseIndicator2.getIndicatorView() : null);
        }
    }

    public final void setPosition(int position) {
        stop();
        ViewPager2 viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(position + 1);
        start();
    }

    /* JADX INFO: compiled from: Banner.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/Banner$LoopTask;", "Ljava/lang/Runnable;", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "(Lcom/tmall/campus/ui/widget/banner/Banner;Lcom/tmall/campus/ui/widget/banner/Banner;)V", "reference", "Ljava/lang/ref/WeakReference;", "run", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class LoopTask implements Runnable {

        @NotNull
        public WeakReference<Banner<T>> reference;
        public final /* synthetic */ Banner<T> this$0;

        public LoopTask(@NotNull Banner banner, Banner<T> banner2) {
            Intrinsics.checkNotNullParameter(banner2, "banner");
            this.this$0 = banner;
            this.reference = new WeakReference<>(banner2);
        }

        @Override // java.lang.Runnable
        public void run() {
            int itemCount;
            Banner<T> banner = this.reference.get();
            if (banner == null || !banner.isAutoLoop || (itemCount = banner.getItemCount()) == 0) {
                return;
            }
            banner.setCurrentItem((banner.getCurrentItem() + 1) % itemCount);
            LoopTask loopTask = banner.loopTask;
            if (loopTask == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loopTask");
                loopTask = null;
            }
            banner.postDelayed(loopTask, banner.loopGapTime);
        }
    }

    /* JADX INFO: compiled from: Banner.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/Banner$BannerOnPageChangeCallback;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "(Lcom/tmall/campus/ui/widget/banner/Banner;)V", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class BannerOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        public BannerOnPageChangeCallback() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            if (state != 1 && state != 2) {
                if (state == 0 && Banner.this.isInfiniteLoop) {
                    try {
                        Integer num = Banner.this.mTempPosition;
                        ViewPager2 viewPager2 = null;
                        if (num != null && num.intValue() == 0 && Banner.this.mAdapter != null) {
                            ViewPager2 viewPager22 = Banner.this.mViewPager;
                            if (viewPager22 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                            } else {
                                viewPager2 = viewPager22;
                            }
                            BaseRecyclerAdapter baseRecyclerAdapter = Banner.this.mAdapter;
                            Intrinsics.checkNotNull(baseRecyclerAdapter);
                            viewPager2.setCurrentItem(baseRecyclerAdapter.getRealCount(), false);
                        } else {
                            Integer num2 = Banner.this.mTempPosition;
                            BaseRecyclerAdapter baseRecyclerAdapter2 = Banner.this.mAdapter;
                            Intrinsics.checkNotNull(baseRecyclerAdapter2);
                            int itemCount = baseRecyclerAdapter2.getItemCount() - 1;
                            if (num2 != null && num2.intValue() == itemCount) {
                                ViewPager2 viewPager23 = Banner.this.mViewPager;
                                if (viewPager23 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                                } else {
                                    viewPager2 = viewPager23;
                                }
                                viewPager2.setCurrentItem(1, false);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    OnBackgroundChangeCallback onBackgroundChangeCallback = Banner.this.onBackgroundChangeCallback;
                    if (onBackgroundChangeCallback != null) {
                        onBackgroundChangeCallback.onPageScrolledFinish();
                        return;
                    }
                    return;
                }
                return;
            }
            Banner.this.isScrolled = Boolean.TRUE;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            BannerUtil bannerUtil = BannerUtil.INSTANCE;
            boolean z = Banner.this.isInfiniteLoop;
            BaseRecyclerAdapter baseRecyclerAdapter = Banner.this.mAdapter;
            int realPosition = bannerUtil.getRealPosition(z, position, baseRecyclerAdapter != null ? baseRecyclerAdapter.getRealCount() : 0);
            BaseIndicator baseIndicator = Banner.this.mIndicator;
            if (baseIndicator != null) {
                baseIndicator.onPageScrolled(realPosition, positionOffset, positionOffsetPixels);
            }
            OnBackgroundChangeCallback onBackgroundChangeCallback = Banner.this.onBackgroundChangeCallback;
            if (onBackgroundChangeCallback != null) {
                onBackgroundChangeCallback.onPageScrolled(realPosition, positionOffset, positionOffsetPixels);
            }
            OnPullRefreshColorCallback onPullRefreshColorCallback = Banner.this.onPullRefreshColorChangeCallback;
            if (onPullRefreshColorCallback != null) {
                onPullRefreshColorCallback.onPageScrolled(realPosition, Banner.this.pageResList);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            Banner.this.mTempPosition = Integer.valueOf(position);
            BannerUtil bannerUtil = BannerUtil.INSTANCE;
            boolean z = Banner.this.isInfiniteLoop;
            BaseRecyclerAdapter baseRecyclerAdapter = Banner.this.mAdapter;
            int realPosition = bannerUtil.getRealPosition(z, position, baseRecyclerAdapter != null ? baseRecyclerAdapter.getRealCount() : 0);
            BaseIndicator baseIndicator = Banner.this.mIndicator;
            if (baseIndicator != null) {
                baseIndicator.onPageSelected(realPosition);
            }
            OnBackgroundChangeCallback onBackgroundChangeCallback = Banner.this.onBackgroundChangeCallback;
            if (onBackgroundChangeCallback != null) {
                onBackgroundChangeCallback.onPageSelected(realPosition, Banner.this.pageResList);
            }
        }
    }

    public final void recoverToNormal(Integer position) {
        ViewPager2 viewPager2 = this.mViewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        if (viewPager2.getScrollState() == 2) {
            if (position != null) {
                int iIntValue = position.intValue();
                ViewPager2 viewPager23 = this.mViewPager;
                if (viewPager23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                } else {
                    viewPager22 = viewPager23;
                }
                viewPager22.setCurrentItem(iIntValue, false);
            }
            start();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        recoverToNormal(this.mTempPosition);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStart(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        start();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        stop();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        destroy();
    }

    private final void destroy() {
        Banner<T>.BannerOnPageChangeCallback bannerOnPageChangeCallback = this.bannerOnPageChangeCallback;
        if (bannerOnPageChangeCallback != null) {
            ViewPager2 viewPager2 = this.mViewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                viewPager2 = null;
            }
            viewPager2.unregisterOnPageChangeCallback(bannerOnPageChangeCallback);
        }
        this.bannerOnPageChangeCallback = null;
        stop();
    }
}
