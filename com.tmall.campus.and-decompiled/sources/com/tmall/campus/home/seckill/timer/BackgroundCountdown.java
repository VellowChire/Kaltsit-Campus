package com.tmall.campus.home.seckill.timer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$styleable;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BackgroundCountdown.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u0000 S2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\bR\u0010\nJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\nJ7\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00106\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00101R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0018\u0010;\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010<\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00103R\u0016\u0010=\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0018\u0010>\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010?R\u0018\u0010E\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?R\u0018\u0010F\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010?R\u0018\u0010G\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010?R\u0018\u0010H\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010?R\u0016\u0010I\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00103R\u0016\u0010J\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00103R\u0016\u0010K\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010.R\u0016\u0010L\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00103R\u0016\u0010M\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00103R\u0016\u0010N\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00101R\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010\u0012\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010P¨\u0006T"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/BackgroundCountdown;", "Lcom/tmall/campus/home/seckill/timer/BaseCountdown;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/res/TypedArray;", "typedArray", "", "initStyleAttr", "(Landroid/content/Context;Landroid/content/res/TypedArray;)V", "initPaint", "()V", "initTimeTextBaseInfo", "Landroid/view/View;", "v", "", "viewWidth", "viewHeight", "allContentWidth", "allContentHeight", "onMeasure", "(Landroid/view/View;IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "initTimeBgBorderPaint", "initTimeTextBgDivisionLinePaint", "", "topPaddingSize", "initTimeBgRect", "(F)V", "", "suffixText", "getSuffixTextBaseLine", "(Ljava/lang/String;F)F", "Landroid/graphics/RectF;", "rectF", "initHasBackgroundTextBaseY", "(Landroid/graphics/RectF;)V", "viewPaddingTop", "viewPaddingBottom", "contentAllHeight", "initTimeTextBaselineAndTimeBgTopPadding", "(IIII)F", "", "isDrawBg", "Z", "isShowTimeBgDivisionLine", "mTimeBgDivisionLineColor", "I", "mTimeBgDivisionLineSize", UTConstant.Args.UT_SUCCESS_F, "mTimeBgRadius", "mTimeBgSize", "mTimeBgColor", "Landroid/graphics/Paint;", "mTimeBgPaint", "Landroid/graphics/Paint;", "mTimeBgBorderPaint", "mTimeBgDivisionLinePaint", "mDefSetTimeBgSize", "mDayTimeBgWidth", "mDayBgRectF", "Landroid/graphics/RectF;", "mHourBgRectF", "mMinuteBgRectF", "mSecondBgRectF", "mMillisecondBgRectF", "mDayBgBorderRectF", "mHourBgBorderRectF", "mMinuteBgBorderRectF", "mSecondBgBorderRectF", "mMillisecondBgBorderRectF", "mTimeBgDivisionLineYPos", "mTimeTextBaseY", "isShowTimeBgBorder", "mTimeBgBorderSize", "mTimeBgBorderRadius", "mTimeBgBorderColor", "getAllContentWidth", "()I", "getAllContentHeight", "<init>", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBackgroundCountdown.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundCountdown.kt\ncom/tmall/campus/home/seckill/timer/BackgroundCountdown\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
public final class BackgroundCountdown extends BaseCountdown {
    public boolean isDrawBg;
    public boolean isShowTimeBgBorder;
    public boolean isShowTimeBgDivisionLine;

    @Nullable
    public RectF mDayBgBorderRectF;

    @Nullable
    public RectF mDayBgRectF;
    public float mDayTimeBgWidth;
    public float mDefSetTimeBgSize;

    @Nullable
    public RectF mHourBgBorderRectF;

    @Nullable
    public RectF mHourBgRectF;

    @Nullable
    public RectF mMillisecondBgBorderRectF;

    @Nullable
    public RectF mMillisecondBgRectF;

    @Nullable
    public RectF mMinuteBgBorderRectF;

    @Nullable
    public RectF mMinuteBgRectF;

    @Nullable
    public RectF mSecondBgBorderRectF;

    @Nullable
    public RectF mSecondBgRectF;
    public int mTimeBgBorderColor;

    @Nullable
    public Paint mTimeBgBorderPaint;
    public float mTimeBgBorderRadius;
    public float mTimeBgBorderSize;
    public int mTimeBgColor;
    public int mTimeBgDivisionLineColor;

    @Nullable
    public Paint mTimeBgDivisionLinePaint;
    public float mTimeBgDivisionLineSize;
    public float mTimeBgDivisionLineYPos;

    @Nullable
    public Paint mTimeBgPaint;
    public float mTimeBgRadius;
    public float mTimeBgSize;
    public float mTimeTextBaseY;

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public void initStyleAttr(@Nullable Context context, @NotNull TypedArray typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        super.initStyleAttr(context, typedArray);
        this.mTimeBgColor = typedArray.getColor(R$styleable.CountDownView_timeBgColor, -12303292);
        this.mTimeBgRadius = typedArray.getDimension(R$styleable.CountDownView_timeBgRadius, 0.0f);
        Log.d("BackgroundCountdown", "initStyleAttr: " + UnitExtensionsKt.getCorrectDp(4));
        boolean z = true;
        this.isShowTimeBgDivisionLine = typedArray.getBoolean(R$styleable.CountDownView_isShowTimeBgDivisionLine, true);
        this.mTimeBgDivisionLineColor = typedArray.getColor(R$styleable.CountDownView_timeBgDivisionLineColor, Color.parseColor("#30FFFFFF"));
        this.mTimeBgDivisionLineSize = typedArray.getDimension(R$styleable.CountDownView_timeBgDivisionLineSize, UnitExtensionsKt.getCorrectDp(0.5f));
        float dimension = typedArray.getDimension(R$styleable.CountDownView_timeBgSize, 0.0f);
        this.mTimeBgSize = dimension;
        this.mDefSetTimeBgSize = dimension;
        this.mTimeBgBorderSize = typedArray.getDimension(R$styleable.CountDownView_timeBgBorderSize, 0.0f);
        this.mTimeBgBorderRadius = typedArray.getDimension(R$styleable.CountDownView_timeBgBorderRadius, 0.0f);
        this.mTimeBgBorderColor = typedArray.getColor(R$styleable.CountDownView_timeBgBorderColor, -16777216);
        this.isShowTimeBgBorder = typedArray.getBoolean(R$styleable.CountDownView_isShowTimeBgBorder, false);
        if (!typedArray.hasValue(R$styleable.CountDownView_timeBgColor) && this.isShowTimeBgBorder) {
            z = false;
        }
        this.isDrawBg = z;
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public void initPaint() {
        super.initPaint();
        Paint paint = new Paint(1);
        this.mTimeBgPaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.mTimeBgPaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(this.mTimeBgColor);
        if (this.isShowTimeBgBorder) {
            initTimeBgBorderPaint();
        }
        if (this.isShowTimeBgDivisionLine) {
            initTimeTextBgDivisionLinePaint();
        }
    }

    public final void initTimeBgBorderPaint() {
        if (this.mTimeBgBorderPaint != null) {
            return;
        }
        Paint paint = new Paint(1);
        this.mTimeBgBorderPaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mTimeBgBorderColor);
        if (this.isDrawBg) {
            return;
        }
        Paint paint2 = this.mTimeBgBorderPaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setStrokeWidth(this.mTimeBgBorderSize);
        Paint paint3 = this.mTimeBgBorderPaint;
        Intrinsics.checkNotNull(paint3);
        paint3.setStyle(Paint.Style.STROKE);
    }

    public final void initTimeTextBgDivisionLinePaint() {
        if (this.mTimeBgDivisionLinePaint != null) {
            return;
        }
        Paint paint = new Paint(1);
        this.mTimeBgDivisionLinePaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mTimeBgDivisionLineColor);
        Paint paint2 = this.mTimeBgDivisionLinePaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setStrokeWidth(this.mTimeBgDivisionLineSize);
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public void initTimeTextBaseInfo() {
        super.initTimeTextBaseInfo();
        if (this.mDefSetTimeBgSize != 0.0f && this.mTimeBgSize >= getMTimeTextWidth()) {
            return;
        }
        this.mTimeBgSize = getMTimeTextWidth() + UnitExtensionsKt.getCorrectDp(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0173 A[PHI: r0
  0x0173: PHI (r0v4 float) = (r0v3 float), (r0v17 float) binds: [B:34:0x010e, B:44:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initTimeBgRect(float topPaddingSize) {
        float mLeftPaddingSize;
        boolean z = true;
        boolean z2 = false;
        if (getIsShowDay()) {
            if (this.isShowTimeBgBorder) {
                float mLeftPaddingSize2 = getMLeftPaddingSize();
                float mLeftPaddingSize3 = getMLeftPaddingSize() + this.mDayTimeBgWidth;
                float f = this.mTimeBgBorderSize;
                float f2 = 2;
                this.mDayBgBorderRectF = new RectF(mLeftPaddingSize2, topPaddingSize, mLeftPaddingSize3 + (f * f2), this.mTimeBgSize + topPaddingSize + (f * f2));
                float mLeftPaddingSize4 = getMLeftPaddingSize();
                float f3 = this.mTimeBgBorderSize;
                float mLeftPaddingSize5 = getMLeftPaddingSize() + this.mDayTimeBgWidth;
                float f4 = this.mTimeBgBorderSize;
                this.mDayBgRectF = new RectF(mLeftPaddingSize4 + f3, f3 + topPaddingSize, mLeftPaddingSize5 + f4, this.mTimeBgSize + topPaddingSize + f4);
            } else {
                this.mDayBgRectF = new RectF(getMLeftPaddingSize(), topPaddingSize, getMLeftPaddingSize() + this.mDayTimeBgWidth, this.mTimeBgSize + topPaddingSize);
            }
            float mLeftPaddingSize6 = getMLeftPaddingSize() + this.mDayTimeBgWidth;
            Float mSuffixDayTextWidth = getMSuffixDayTextWidth();
            mLeftPaddingSize = mLeftPaddingSize6 + (mSuffixDayTextWidth != null ? mSuffixDayTextWidth.floatValue() : 0.0f) + getMSuffixDayLeftMargin() + getMSuffixDayRightMargin() + (this.mTimeBgBorderSize * 2);
            if (!getIsShowHour() && !getIsShowMinute() && !getIsShowSecond()) {
                RectF rectF = this.mDayBgRectF;
                Intrinsics.checkNotNull(rectF);
                initHasBackgroundTextBaseY(rectF);
                z2 = true;
            }
        } else {
            mLeftPaddingSize = getMLeftPaddingSize();
        }
        if (getIsShowHour()) {
            if (this.isShowTimeBgBorder) {
                float f5 = this.mTimeBgSize;
                float f6 = this.mTimeBgBorderSize;
                float f7 = 2;
                this.mHourBgBorderRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f5 + (f6 * f7), f5 + topPaddingSize + (f6 * f7));
                float f8 = this.mTimeBgBorderSize;
                float f9 = this.mTimeBgSize;
                this.mHourBgRectF = new RectF(mLeftPaddingSize + f8, topPaddingSize + f8, mLeftPaddingSize + f9 + f8, f9 + topPaddingSize + f8);
            } else {
                float f10 = this.mTimeBgSize;
                this.mHourBgRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f10, f10 + topPaddingSize);
            }
            float f11 = mLeftPaddingSize + this.mTimeBgSize;
            Float mSuffixHourTextWidth = getMSuffixHourTextWidth();
            mLeftPaddingSize = f11 + (mSuffixHourTextWidth != null ? mSuffixHourTextWidth.floatValue() : 0.0f) + getMSuffixHourLeftMargin() + getMSuffixHourRightMargin() + (this.mTimeBgBorderSize * 2);
            if (!z2) {
                RectF rectF2 = this.mHourBgRectF;
                Intrinsics.checkNotNull(rectF2);
                initHasBackgroundTextBaseY(rectF2);
                z2 = true;
            }
        }
        if (getIsShowMinute()) {
            if (this.isShowTimeBgBorder) {
                float f12 = this.mTimeBgSize;
                float f13 = this.mTimeBgBorderSize;
                float f14 = 2;
                this.mMinuteBgBorderRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f12 + (f13 * f14), f12 + topPaddingSize + (f13 * f14));
                float f15 = this.mTimeBgBorderSize;
                float f16 = this.mTimeBgSize;
                this.mMinuteBgRectF = new RectF(mLeftPaddingSize + f15, topPaddingSize + f15, mLeftPaddingSize + f16 + f15, f16 + topPaddingSize + f15);
            } else {
                float f17 = this.mTimeBgSize;
                this.mMinuteBgRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f17, f17 + topPaddingSize);
            }
            float f18 = mLeftPaddingSize + this.mTimeBgSize;
            Float mSuffixMinuteTextWidth = getMSuffixMinuteTextWidth();
            mLeftPaddingSize = f18 + (mSuffixMinuteTextWidth != null ? mSuffixMinuteTextWidth.floatValue() : 0.0f) + getMSuffixMinuteLeftMargin() + getMSuffixMinuteRightMargin() + (this.mTimeBgBorderSize * 2);
            if (!z2) {
                RectF rectF3 = this.mMinuteBgRectF;
                Intrinsics.checkNotNull(rectF3);
                initHasBackgroundTextBaseY(rectF3);
            }
        } else {
            z = z2;
        }
        if (getIsShowSecond()) {
            if (this.isShowTimeBgBorder) {
                float f19 = this.mTimeBgSize;
                float f20 = this.mTimeBgBorderSize;
                float f21 = 2;
                this.mSecondBgBorderRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f19 + (f20 * f21), f19 + topPaddingSize + (f20 * f21));
                float f22 = this.mTimeBgBorderSize;
                float f23 = this.mTimeBgSize;
                this.mSecondBgRectF = new RectF(mLeftPaddingSize + f22, topPaddingSize + f22, mLeftPaddingSize + f23 + f22, f23 + topPaddingSize + f22);
            } else {
                float f24 = this.mTimeBgSize;
                this.mSecondBgRectF = new RectF(mLeftPaddingSize, topPaddingSize, mLeftPaddingSize + f24, f24 + topPaddingSize);
            }
            if (getIsShowMillisecond()) {
                float f25 = mLeftPaddingSize + this.mTimeBgSize;
                Float mSuffixSecondTextWidth = getMSuffixSecondTextWidth();
                float f26 = 2;
                float fFloatValue = f25 + (mSuffixSecondTextWidth != null ? mSuffixSecondTextWidth.floatValue() : 0.0f) + getMSuffixSecondLeftMargin() + getMSuffixSecondRightMargin() + (this.mTimeBgBorderSize * f26);
                if (this.isShowTimeBgBorder) {
                    float f27 = this.mTimeBgSize;
                    float f28 = this.mTimeBgBorderSize;
                    this.mMillisecondBgBorderRectF = new RectF(fFloatValue, topPaddingSize, fFloatValue + f27 + (f28 * f26), f27 + topPaddingSize + (f28 * f26));
                    float f29 = this.mTimeBgBorderSize;
                    float f30 = this.mTimeBgSize;
                    this.mMillisecondBgRectF = new RectF(fFloatValue + f29, topPaddingSize + f29, fFloatValue + f30 + f29, topPaddingSize + f30 + f29);
                } else {
                    float f31 = this.mTimeBgSize;
                    this.mMillisecondBgRectF = new RectF(fFloatValue, topPaddingSize, fFloatValue + f31, f31 + topPaddingSize);
                }
            }
            if (z) {
                return;
            }
            RectF rectF4 = this.mSecondBgRectF;
            Intrinsics.checkNotNull(rectF4);
            initHasBackgroundTextBaseY(rectF4);
        }
    }

    public final float getSuffixTextBaseLine(String suffixText, float topPaddingSize) {
        float fHeight;
        float f;
        Rect rect = new Rect();
        Paint mSuffixTextPaint = getMSuffixTextPaint();
        if (mSuffixTextPaint != null) {
            mSuffixTextPaint.getTextBounds(suffixText, 0, suffixText.length(), rect);
        }
        int mSuffixGravity = getMSuffixGravity();
        if (mSuffixGravity == 0) {
            return topPaddingSize - rect.top;
        }
        if (mSuffixGravity == 1) {
            float f2 = this.mTimeBgSize;
            fHeight = ((topPaddingSize + f2) - (f2 / 2)) + (rect.height() / 2);
            f = this.mTimeBgBorderSize;
        } else if (mSuffixGravity == 2) {
            fHeight = (topPaddingSize + this.mTimeBgSize) - rect.bottom;
            f = this.mTimeBgBorderSize * 2;
        } else {
            float f3 = this.mTimeBgSize;
            fHeight = ((topPaddingSize + f3) - (f3 / 2)) + (rect.height() / 2);
            f = this.mTimeBgBorderSize;
        }
        return fHeight + f;
    }

    public final void initHasBackgroundTextBaseY(RectF rectF) {
        Paint mTimeTextPaint = getMTimeTextPaint();
        Paint.FontMetrics fontMetrics = mTimeTextPaint != null ? mTimeTextPaint.getFontMetrics() : null;
        float f = rectF.top;
        float f2 = 2;
        this.mTimeTextBaseY = ((f + ((((rectF.bottom - f) - (fontMetrics != null ? fontMetrics.bottom : 0.0f)) + (fontMetrics != null ? fontMetrics.top : 0.0f)) / f2)) - (fontMetrics != null ? fontMetrics.top : 0.0f)) - getMTimeTextBottom();
        this.mTimeBgDivisionLineYPos = rectF.centerY() + (this.mTimeBgDivisionLineSize == UnitExtensionsKt.getCorrectDp(0.5f) ? this.mTimeBgDivisionLineSize : this.mTimeBgDivisionLineSize / f2);
    }

    public final float initTimeTextBaselineAndTimeBgTopPadding(int viewHeight, int viewPaddingTop, int viewPaddingBottom, int contentAllHeight) {
        float f = viewPaddingTop == viewPaddingBottom ? (viewHeight - contentAllHeight) / 2 : viewPaddingTop;
        if (getIsShowDay()) {
            Float mSuffixDayTextWidth = getMSuffixDayTextWidth();
            if (((int) (mSuffixDayTextWidth != null ? mSuffixDayTextWidth.floatValue() : 0.0f)) > 0) {
                String mSuffixDay = getMSuffixDay();
                setMSuffixDayTextBaseline(mSuffixDay != null ? Float.valueOf(getSuffixTextBaseLine(mSuffixDay, f)) : null);
            }
        }
        if (getIsShowHour()) {
            Float mSuffixHourTextWidth = getMSuffixHourTextWidth();
            if (((int) (mSuffixHourTextWidth != null ? mSuffixHourTextWidth.floatValue() : 0.0f)) > 0) {
                String mSuffixHour = getMSuffixHour();
                setMSuffixHourTextBaseline(mSuffixHour != null ? Float.valueOf(getSuffixTextBaseLine(mSuffixHour, f)) : null);
            }
        }
        if (getIsShowMinute()) {
            Float mSuffixMinuteTextWidth = getMSuffixMinuteTextWidth();
            if (((int) (mSuffixMinuteTextWidth != null ? mSuffixMinuteTextWidth.floatValue() : 0.0f)) > 0) {
                String mSuffixMinute = getMSuffixMinute();
                setMSuffixMinuteTextBaseline(mSuffixMinute != null ? Float.valueOf(getSuffixTextBaseLine(mSuffixMinute, f)) : null);
            }
        }
        Float mSuffixSecondTextWidth = getMSuffixSecondTextWidth();
        if (((int) (mSuffixSecondTextWidth != null ? mSuffixSecondTextWidth.floatValue() : 0.0f)) > 0) {
            String mSuffixSecond = getMSuffixSecond();
            setMSuffixSecondTextBaseline(mSuffixSecond != null ? Float.valueOf(getSuffixTextBaseLine(mSuffixSecond, f)) : null);
        }
        if (getIsShowMillisecond()) {
            Float mSuffixMillisecondTextWidth = getMSuffixMillisecondTextWidth();
            if (((int) (mSuffixMillisecondTextWidth != null ? mSuffixMillisecondTextWidth.floatValue() : 0.0f)) > 0) {
                String mSuffixMillisecond = getMSuffixMillisecond();
                setMSuffixMillisecondTextBaseline(mSuffixMillisecond != null ? Float.valueOf(getSuffixTextBaseLine(mSuffixMillisecond, f)) : null);
            }
        }
        return f;
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public int getAllContentWidth() {
        float fWidth;
        float f = 2;
        float allContentWidthBase = getAllContentWidthBase(this.mTimeBgSize + (this.mTimeBgBorderSize * f));
        if (getIsShowDay()) {
            if (getIsDayLargeNinetyNine()) {
                Rect rect = new Rect();
                String strValueOf = String.valueOf(getMDay());
                Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
                Paint mTimeTextPaint = getMTimeTextPaint();
                if (mTimeTextPaint != null) {
                    mTimeTextPaint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
                }
                fWidth = rect.width() + (UnitExtensionsKt.getCorrectDp(2) * 4);
                this.mDayTimeBgWidth = fWidth;
            } else {
                fWidth = this.mTimeBgSize;
                this.mDayTimeBgWidth = fWidth;
            }
            allContentWidthBase = allContentWidthBase + fWidth + (this.mTimeBgBorderSize * f);
        }
        return (int) Math.ceil(allContentWidthBase);
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public int getAllContentHeight() {
        return (int) (this.mTimeBgSize + (this.mTimeBgBorderSize * 2));
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public void onMeasure(@NotNull View v, int viewWidth, int viewHeight, int allContentWidth, int allContentHeight) {
        Intrinsics.checkNotNullParameter(v, "v");
        float fInitTimeTextBaselineAndTimeBgTopPadding = initTimeTextBaselineAndTimeBgTopPadding(viewHeight, v.getPaddingTop(), v.getPaddingBottom(), allContentHeight);
        setMLeftPaddingSize(v.getPaddingLeft() == v.getPaddingRight() ? (viewWidth - allContentWidth) / 2.0f : v.getPaddingLeft());
        initTimeBgRect(fInitTimeTextBaselineAndTimeBgTopPadding);
    }

    @Override // com.tmall.campus.home.seckill.timer.BaseCountdown
    public void onDraw(@NotNull Canvas canvas) {
        float mLeftPaddingSize;
        String mSuffixMillisecond;
        Paint mSuffixTextPaint;
        String mSuffixSecond;
        Paint mSuffixTextPaint2;
        String mSuffixMinute;
        Paint mSuffixTextPaint3;
        Paint mSuffixTextPaint4;
        String mSuffixDay;
        Paint mSuffixTextPaint5;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Log.d("Countdown", "onDraw: is backgound");
        if (getIsShowDay()) {
            if (this.isShowTimeBgBorder) {
                RectF rectF = this.mDayBgBorderRectF;
                Intrinsics.checkNotNull(rectF);
                float f = this.mTimeBgBorderRadius;
                Paint paint = this.mTimeBgBorderPaint;
                Intrinsics.checkNotNull(paint);
                canvas.drawRoundRect(rectF, f, f, paint);
            }
            if (this.isDrawBg) {
                RectF rectF2 = this.mDayBgRectF;
                Intrinsics.checkNotNull(rectF2);
                float f2 = this.mTimeBgRadius;
                Paint paint2 = this.mTimeBgPaint;
                Intrinsics.checkNotNull(paint2);
                canvas.drawRoundRect(rectF2, f2, f2, paint2);
                if (this.isShowTimeBgDivisionLine) {
                    float mLeftPaddingSize2 = getMLeftPaddingSize() + this.mTimeBgBorderSize;
                    float f3 = this.mTimeBgDivisionLineYPos;
                    float mLeftPaddingSize3 = getMLeftPaddingSize() + this.mDayTimeBgWidth + this.mTimeBgBorderSize;
                    float f4 = this.mTimeBgDivisionLineYPos;
                    Paint paint3 = this.mTimeBgDivisionLinePaint;
                    Intrinsics.checkNotNull(paint3);
                    canvas.drawLine(mLeftPaddingSize2, f3, mLeftPaddingSize3, f4, paint3);
                }
            }
            Paint mTimeTextPaint = getMTimeTextPaint();
            if (mTimeTextPaint != null) {
                String num = TimerUtils.INSTANCE.formatNum(getMDay());
                RectF rectF3 = this.mDayBgRectF;
                Intrinsics.checkNotNull(rectF3);
                canvas.drawText(num, rectF3.centerX(), this.mTimeTextBaseY, mTimeTextPaint);
            }
            Float mSuffixDayTextWidth = getMSuffixDayTextWidth();
            if (((int) (mSuffixDayTextWidth != null ? mSuffixDayTextWidth.floatValue() : 0.0f)) > 0 && (mSuffixDay = getMSuffixDay()) != null && (mSuffixTextPaint5 = getMSuffixTextPaint()) != null) {
                float mLeftPaddingSize4 = getMLeftPaddingSize() + this.mDayTimeBgWidth + getMSuffixDayLeftMargin() + (this.mTimeBgBorderSize * 2);
                Float mSuffixDayTextBaseline = getMSuffixDayTextBaseline();
                canvas.drawText(mSuffixDay, mLeftPaddingSize4, mSuffixDayTextBaseline != null ? mSuffixDayTextBaseline.floatValue() : 0.0f, mSuffixTextPaint5);
            }
            float mLeftPaddingSize5 = getMLeftPaddingSize() + this.mDayTimeBgWidth;
            Float mSuffixDayTextWidth2 = getMSuffixDayTextWidth();
            mLeftPaddingSize = mLeftPaddingSize5 + (mSuffixDayTextWidth2 != null ? mSuffixDayTextWidth2.floatValue() : 0.0f) + getMSuffixDayLeftMargin() + getMSuffixDayRightMargin() + (this.mTimeBgBorderSize * 2);
        } else {
            mLeftPaddingSize = getMLeftPaddingSize();
        }
        if (getIsShowHour()) {
            if (this.isShowTimeBgBorder) {
                RectF rectF4 = this.mHourBgBorderRectF;
                Intrinsics.checkNotNull(rectF4);
                float f5 = this.mTimeBgBorderRadius;
                Paint paint4 = this.mTimeBgBorderPaint;
                Intrinsics.checkNotNull(paint4);
                canvas.drawRoundRect(rectF4, f5, f5, paint4);
            }
            if (this.isDrawBg) {
                RectF rectF5 = this.mHourBgRectF;
                Intrinsics.checkNotNull(rectF5);
                float f6 = this.mTimeBgRadius;
                Paint paint5 = this.mTimeBgPaint;
                Intrinsics.checkNotNull(paint5);
                canvas.drawRoundRect(rectF5, f6, f6, paint5);
                if (this.isShowTimeBgDivisionLine) {
                    float f7 = this.mTimeBgBorderSize;
                    float f8 = this.mTimeBgDivisionLineYPos;
                    float f9 = this.mTimeBgSize + mLeftPaddingSize + f7;
                    Paint paint6 = this.mTimeBgDivisionLinePaint;
                    Intrinsics.checkNotNull(paint6);
                    canvas.drawLine(mLeftPaddingSize + f7, f8, f9, f8, paint6);
                }
            }
            Paint mTimeTextPaint2 = getMTimeTextPaint();
            if (mTimeTextPaint2 != null) {
                String num2 = TimerUtils.INSTANCE.formatNum(getMHour());
                RectF rectF6 = this.mHourBgRectF;
                Intrinsics.checkNotNull(rectF6);
                canvas.drawText(num2, rectF6.centerX(), this.mTimeTextBaseY, mTimeTextPaint2);
            }
            Float mSuffixHourTextWidth = getMSuffixHourTextWidth();
            if (((int) (mSuffixHourTextWidth != null ? mSuffixHourTextWidth.floatValue() : 0.0f)) > 0 && getMSuffixHour() != null && (mSuffixTextPaint4 = getMSuffixTextPaint()) != null) {
                String mSuffixHour = getMSuffixHour();
                Intrinsics.checkNotNull(mSuffixHour);
                float mSuffixHourLeftMargin = this.mTimeBgSize + mLeftPaddingSize + getMSuffixHourLeftMargin() + (this.mTimeBgBorderSize * 2);
                Float mSuffixHourTextBaseline = getMSuffixHourTextBaseline();
                canvas.drawText(mSuffixHour, mSuffixHourLeftMargin, mSuffixHourTextBaseline != null ? mSuffixHourTextBaseline.floatValue() : 0.0f, mSuffixTextPaint4);
            }
            float f10 = mLeftPaddingSize + this.mTimeBgSize;
            Float mSuffixHourTextWidth2 = getMSuffixHourTextWidth();
            mLeftPaddingSize = f10 + (mSuffixHourTextWidth2 != null ? mSuffixHourTextWidth2.floatValue() : 0.0f) + getMSuffixHourLeftMargin() + getMSuffixHourRightMargin() + (this.mTimeBgBorderSize * 2);
        }
        if (getIsShowMinute()) {
            if (this.isShowTimeBgBorder) {
                RectF rectF7 = this.mMinuteBgBorderRectF;
                Intrinsics.checkNotNull(rectF7);
                float f11 = this.mTimeBgBorderRadius;
                Paint paint7 = this.mTimeBgBorderPaint;
                Intrinsics.checkNotNull(paint7);
                canvas.drawRoundRect(rectF7, f11, f11, paint7);
            }
            if (this.isDrawBg) {
                RectF rectF8 = this.mMinuteBgRectF;
                Intrinsics.checkNotNull(rectF8);
                float f12 = this.mTimeBgRadius;
                Paint paint8 = this.mTimeBgPaint;
                Intrinsics.checkNotNull(paint8);
                canvas.drawRoundRect(rectF8, f12, f12, paint8);
                if (this.isShowTimeBgDivisionLine) {
                    float f13 = this.mTimeBgBorderSize;
                    float f14 = this.mTimeBgDivisionLineYPos;
                    float f15 = this.mTimeBgSize + mLeftPaddingSize + f13;
                    Paint paint9 = this.mTimeBgDivisionLinePaint;
                    Intrinsics.checkNotNull(paint9);
                    canvas.drawLine(mLeftPaddingSize + f13, f14, f15, f14, paint9);
                }
            }
            Paint mTimeTextPaint3 = getMTimeTextPaint();
            if (mTimeTextPaint3 != null) {
                String num3 = TimerUtils.INSTANCE.formatNum(getMMinute());
                RectF rectF9 = this.mMinuteBgRectF;
                Intrinsics.checkNotNull(rectF9);
                canvas.drawText(num3, rectF9.centerX(), this.mTimeTextBaseY, mTimeTextPaint3);
            }
            Float mSuffixMinuteTextWidth = getMSuffixMinuteTextWidth();
            if (((int) (mSuffixMinuteTextWidth != null ? mSuffixMinuteTextWidth.floatValue() : 0.0f)) > 0 && (mSuffixMinute = getMSuffixMinute()) != null && (mSuffixTextPaint3 = getMSuffixTextPaint()) != null) {
                float mSuffixMinuteLeftMargin = this.mTimeBgSize + mLeftPaddingSize + getMSuffixMinuteLeftMargin() + (this.mTimeBgBorderSize * 2);
                Float mSuffixMinuteTextBaseline = getMSuffixMinuteTextBaseline();
                canvas.drawText(mSuffixMinute, mSuffixMinuteLeftMargin, mSuffixMinuteTextBaseline != null ? mSuffixMinuteTextBaseline.floatValue() : 0.0f, mSuffixTextPaint3);
            }
            float f16 = mLeftPaddingSize + this.mTimeBgSize;
            Float mSuffixMinuteTextWidth2 = getMSuffixMinuteTextWidth();
            mLeftPaddingSize = f16 + (mSuffixMinuteTextWidth2 != null ? mSuffixMinuteTextWidth2.floatValue() : 0.0f) + getMSuffixMinuteLeftMargin() + getMSuffixMinuteRightMargin() + (this.mTimeBgBorderSize * 2);
        }
        if (getIsShowSecond()) {
            if (this.isShowTimeBgBorder) {
                RectF rectF10 = this.mSecondBgBorderRectF;
                Intrinsics.checkNotNull(rectF10);
                float f17 = this.mTimeBgBorderRadius;
                Paint paint10 = this.mTimeBgBorderPaint;
                Intrinsics.checkNotNull(paint10);
                canvas.drawRoundRect(rectF10, f17, f17, paint10);
            }
            if (this.isDrawBg) {
                RectF rectF11 = this.mSecondBgRectF;
                Intrinsics.checkNotNull(rectF11);
                float f18 = this.mTimeBgRadius;
                Paint paint11 = this.mTimeBgPaint;
                Intrinsics.checkNotNull(paint11);
                canvas.drawRoundRect(rectF11, f18, f18, paint11);
                if (this.isShowTimeBgDivisionLine) {
                    float f19 = this.mTimeBgBorderSize;
                    float f20 = this.mTimeBgDivisionLineYPos;
                    float f21 = this.mTimeBgSize + mLeftPaddingSize + f19;
                    Paint paint12 = this.mTimeBgDivisionLinePaint;
                    Intrinsics.checkNotNull(paint12);
                    canvas.drawLine(mLeftPaddingSize + f19, f20, f21, f20, paint12);
                }
            }
            Paint mTimeTextPaint4 = getMTimeTextPaint();
            if (mTimeTextPaint4 != null) {
                String num4 = TimerUtils.INSTANCE.formatNum(getMSecond());
                RectF rectF12 = this.mSecondBgRectF;
                Intrinsics.checkNotNull(rectF12);
                canvas.drawText(num4, rectF12.centerX(), this.mTimeTextBaseY, mTimeTextPaint4);
            }
            Float mSuffixSecondTextWidth = getMSuffixSecondTextWidth();
            if (((int) (mSuffixSecondTextWidth != null ? mSuffixSecondTextWidth.floatValue() : 0.0f)) > 0 && (mSuffixSecond = getMSuffixSecond()) != null && (mSuffixTextPaint2 = getMSuffixTextPaint()) != null) {
                float mSuffixSecondLeftMargin = this.mTimeBgSize + mLeftPaddingSize + getMSuffixSecondLeftMargin() + (this.mTimeBgBorderSize * 2);
                Float mSuffixSecondTextBaseline = getMSuffixSecondTextBaseline();
                canvas.drawText(mSuffixSecond, mSuffixSecondLeftMargin, mSuffixSecondTextBaseline != null ? mSuffixSecondTextBaseline.floatValue() : 0.0f, mSuffixTextPaint2);
            }
            if (getIsShowMillisecond()) {
                if (this.isShowTimeBgBorder) {
                    RectF rectF13 = this.mMillisecondBgBorderRectF;
                    Intrinsics.checkNotNull(rectF13);
                    float f22 = this.mTimeBgBorderRadius;
                    Paint paint13 = this.mTimeBgBorderPaint;
                    Intrinsics.checkNotNull(paint13);
                    canvas.drawRoundRect(rectF13, f22, f22, paint13);
                }
                float f23 = mLeftPaddingSize + this.mTimeBgSize;
                Float mSuffixSecondTextWidth2 = getMSuffixSecondTextWidth();
                float f24 = 2;
                float fFloatValue = f23 + (mSuffixSecondTextWidth2 != null ? mSuffixSecondTextWidth2.floatValue() : 0.0f) + getMSuffixSecondLeftMargin() + getMSuffixSecondRightMargin() + (this.mTimeBgBorderSize * f24);
                if (this.isDrawBg) {
                    RectF rectF14 = this.mMillisecondBgRectF;
                    Intrinsics.checkNotNull(rectF14);
                    float f25 = this.mTimeBgRadius;
                    Paint paint14 = this.mTimeBgPaint;
                    Intrinsics.checkNotNull(paint14);
                    canvas.drawRoundRect(rectF14, f25, f25, paint14);
                    if (this.isShowTimeBgDivisionLine) {
                        float f26 = this.mTimeBgBorderSize;
                        float f27 = this.mTimeBgDivisionLineYPos;
                        float f28 = this.mTimeBgSize + fFloatValue + f26;
                        Paint paint15 = this.mTimeBgDivisionLinePaint;
                        Intrinsics.checkNotNull(paint15);
                        canvas.drawLine(fFloatValue + f26, f27, f28, f27, paint15);
                    }
                }
                Paint mTimeTextPaint5 = getMTimeTextPaint();
                if (mTimeTextPaint5 != null) {
                    String millisecond = TimerUtils.INSTANCE.formatMillisecond(getMMillisecond());
                    RectF rectF15 = this.mMillisecondBgRectF;
                    Intrinsics.checkNotNull(rectF15);
                    canvas.drawText(millisecond, rectF15.centerX(), this.mTimeTextBaseY, mTimeTextPaint5);
                }
                Float mSuffixMillisecondTextWidth = getMSuffixMillisecondTextWidth();
                if ((mSuffixMillisecondTextWidth != null ? mSuffixMillisecondTextWidth.floatValue() : 0.0f) <= 0.0f || (mSuffixMillisecond = getMSuffixMillisecond()) == null || (mSuffixTextPaint = getMSuffixTextPaint()) == null) {
                    return;
                }
                float mSuffixMillisecondLeftMargin = fFloatValue + this.mTimeBgSize + getMSuffixMillisecondLeftMargin() + (this.mTimeBgBorderSize * f24);
                Float mSuffixMillisecondTextBaseline = getMSuffixMillisecondTextBaseline();
                canvas.drawText(mSuffixMillisecond, mSuffixMillisecondLeftMargin, mSuffixMillisecondTextBaseline != null ? mSuffixMillisecondTextBaseline.floatValue() : 0.0f, mSuffixTextPaint);
            }
        }
    }
}
