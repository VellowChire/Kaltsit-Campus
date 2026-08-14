package com.tmall.campus.home.seckill.timer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p549nr.BaseConstants;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CountDownView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001FB'\b\u0007\u0012\u0006\u0010@\u001a\u00020?\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A\u0012\b\b\u0002\u0010C\u001a\u00020\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\rJ\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0011R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u00105R\u0011\u00108\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010:\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b9\u00107R\u0011\u0010<\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b;\u00107R\u0011\u0010>\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b=\u00107¨\u0006G"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/CountDownView;", "Landroid/view/View;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "", "millisecond", "start", "(J)V", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "allShowZero", "Lcom/tmall/campus/home/seckill/timer/CountDownView$OnCountdownEndListener;", "onCountdownEndListener", "setOnCountdownEndListener", "(Lcom/tmall/campus/home/seckill/timer/CountDownView$OnCountdownEndListener;)V", "ms", "updateShow", "Lcom/tmall/campus/home/seckill/timer/DynamicConfig;", "dynamicConfig", "dynamicShow", "(Lcom/tmall/campus/home/seckill/timer/DynamicConfig;)V", "specType", "contentSize", "measureSpec", "measureSize", "(III)I", "reLayout", "reSetTime", "Lcom/tmall/campus/home/seckill/timer/BaseCountdown;", "mCountdown", "Lcom/tmall/campus/home/seckill/timer/BaseCountdown;", "Lcom/tmall/campus/home/seckill/timer/CustomCountDownTimer;", "mCustomCountDownTimer", "Lcom/tmall/campus/home/seckill/timer/CustomCountDownTimer;", "mOnCountdownEndListener", "Lcom/tmall/campus/home/seckill/timer/CountDownView$OnCountdownEndListener;", "", "isHideTimeBackground", "Z", "mPreviousIntervalCallbackTime", "J", "<set-?>", "remainTime", "getRemainTime", "()J", AtomString.ATOM_EXT_getDay, "()I", C4576a.a.f11999k, "getHour", C4576a.a.f12000l, "getMinute", "minute", "getSecond", "second", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "OnCountdownEndListener", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CountDownView extends View {
    public final boolean isHideTimeBackground;

    @NotNull
    public final BaseCountdown mCountdown;

    @Nullable
    public CustomCountDownTimer mCustomCountDownTimer;

    @Nullable
    public OnCountdownEndListener mOnCountdownEndListener;
    public long mPreviousIntervalCallbackTime;
    public long remainTime;

    /* JADX INFO: compiled from: CountDownView.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/CountDownView$OnCountdownEndListener;", "", "onEnd", "", "cv", "Lcom/tmall/campus/home/seckill/timer/CountDownView;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnCountdownEndListener {
        void onEnd(@Nullable CountDownView cv);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CountDownView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CountDownView_isHideTimeBackground, true);
        this.isHideTimeBackground = z;
        BaseCountdown baseCountdown = z ? new BaseCountdown() : new BackgroundCountdown();
        this.mCountdown = baseCountdown;
        baseCountdown.initStyleAttr(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        baseCountdown.initialize();
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final long getRemainTime() {
        return this.remainTime;
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int allContentWidth = this.mCountdown.getAllContentWidth();
        int allContentHeight = this.mCountdown.getAllContentHeight();
        int iMeasureSize = measureSize(1, allContentWidth, widthMeasureSpec);
        int iMeasureSize2 = measureSize(2, allContentHeight, heightMeasureSpec);
        setMeasuredDimension(iMeasureSize, iMeasureSize2);
        this.mCountdown.onMeasure(this, iMeasureSize, iMeasureSize2, allContentWidth, allContentHeight);
    }

    public final int measureSize(int specType, int contentSize, int measureSpec) {
        int paddingTop;
        int paddingBottom;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return RangesKt___RangesKt.coerceAtLeast(contentSize, size);
        }
        if (specType == 1) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        return paddingTop + paddingBottom + contentSize;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.mCountdown.onDraw(canvas);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }

    public final void reLayout() {
        this.mCountdown.reLayout();
        requestLayout();
    }

    public final void start(long millisecond) {
        long j;
        if (millisecond <= 0) {
            return;
        }
        this.mPreviousIntervalCallbackTime = 0L;
        CustomCountDownTimer customCountDownTimer = this.mCustomCountDownTimer;
        if (customCountDownTimer != null) {
            Intrinsics.checkNotNull(customCountDownTimer);
            customCountDownTimer.stop();
            this.mCustomCountDownTimer = null;
        }
        if (this.mCountdown.getIsShowMillisecond()) {
            updateShow(millisecond);
            j = 10;
        } else {
            j = 1000;
        }
        CustomCountDownTimer customCountDownTimer2 = new CustomCountDownTimer(millisecond, j) { // from class: com.tmall.campus.home.seckill.timer.CountDownView.start.1
            @Override // com.tmall.campus.home.seckill.timer.CustomCountDownTimer
            public void onTick(long millisUntilFinished) {
                this.updateShow(millisUntilFinished);
            }

            @Override // com.tmall.campus.home.seckill.timer.CustomCountDownTimer
            public void onFinish() {
                this.allShowZero();
                if (this.mOnCountdownEndListener != null) {
                    OnCountdownEndListener onCountdownEndListener = this.mOnCountdownEndListener;
                    Intrinsics.checkNotNull(onCountdownEndListener);
                    onCountdownEndListener.onEnd(this);
                }
            }
        };
        this.mCustomCountDownTimer = customCountDownTimer2;
        customCountDownTimer2.start();
    }

    public final void stop() {
        CustomCountDownTimer customCountDownTimer = this.mCustomCountDownTimer;
        if (customCountDownTimer != null) {
            Intrinsics.checkNotNull(customCountDownTimer);
            customCountDownTimer.stop();
        }
    }

    public final void allShowZero() {
        this.mCountdown.setTimes(0, 0, 0, 0, 0);
        invalidate();
    }

    public final void setOnCountdownEndListener(@Nullable OnCountdownEndListener onCountdownEndListener) {
        this.mOnCountdownEndListener = onCountdownEndListener;
    }

    public final int getDay() {
        return this.mCountdown.getMDay();
    }

    public final int getHour() {
        return this.mCountdown.getMHour();
    }

    public final int getMinute() {
        return this.mCountdown.getMMinute();
    }

    public final int getSecond() {
        return this.mCountdown.getMSecond();
    }

    public final void updateShow(long ms2) {
        this.remainTime = ms2;
        reSetTime(ms2);
        if (this.mCountdown.handlerAutoShowTime() || this.mCountdown.handlerDayLargeNinetyNine()) {
            reLayout();
        } else {
            invalidate();
        }
    }

    public final void reSetTime(long ms2) {
        int i;
        int i2;
        if (!this.mCountdown.getIsConvertDaysToHours()) {
            long j = 86400000;
            i2 = (int) (ms2 / j);
            i = (int) ((ms2 % j) / ((long) BaseConstants.Time.HOUR));
        } else {
            i = (int) (ms2 / ((long) BaseConstants.Time.HOUR));
            i2 = 0;
        }
        int i3 = i2;
        int i4 = i;
        long j2 = 60000;
        int i5 = (int) ((ms2 % ((long) BaseConstants.Time.HOUR)) / j2);
        long j3 = ms2 % j2;
        long j4 = 1000;
        this.mCountdown.setTimes(i3, i4, i5, (int) (j3 / j4), (int) (ms2 % j4));
    }

    public final void dynamicShow(@Nullable DynamicConfig dynamicConfig) {
        if (dynamicConfig == null) {
            return;
        }
        Float timeTextSize = dynamicConfig.getTimeTextSize();
        if (timeTextSize != null) {
            this.mCountdown.setTimeTextSize(timeTextSize.floatValue());
        }
        Float suffixTextSize = dynamicConfig.getSuffixTextSize();
        if (suffixTextSize != null) {
            this.mCountdown.setSuffixTextSize(suffixTextSize.floatValue());
        }
        Integer timeTextColor = dynamicConfig.getTimeTextColor();
        if (timeTextColor != null) {
            this.mCountdown.setTimeTextColor(timeTextColor.intValue());
        }
        Integer suffixTextColor = dynamicConfig.getSuffixTextColor();
        if (suffixTextColor != null) {
            this.mCountdown.setSuffixTextColor(suffixTextColor.intValue());
        }
        Boolean boolIsTimeTextBold = dynamicConfig.isTimeTextBold();
        if (boolIsTimeTextBold != null) {
            this.mCountdown.setTimeTextBold(boolIsTimeTextBold.booleanValue());
        }
        Boolean boolIsSuffixTimeTextBold = dynamicConfig.isSuffixTimeTextBold();
        if (boolIsSuffixTimeTextBold != null) {
            this.mCountdown.setSuffixTextBold(boolIsSuffixTimeTextBold.booleanValue());
        }
        String suffix = dynamicConfig.getSuffix();
        if (!TextUtils.isEmpty(suffix)) {
            this.mCountdown.setSuffix(suffix);
        }
        this.mCountdown.setSuffix(dynamicConfig.getSuffixDay(), dynamicConfig.getSuffixHour(), dynamicConfig.getSuffixMinute(), dynamicConfig.getSuffixSecond(), dynamicConfig.getSuffixMillisecond());
        this.mCountdown.setSuffixLRMargin(dynamicConfig.getSuffixLRMargin());
        this.mCountdown.setSuffixMargin(dynamicConfig.getSuffixDayLeftMargin(), dynamicConfig.getSuffixDayRightMargin(), dynamicConfig.getSuffixHourLeftMargin(), dynamicConfig.getSuffixHourRightMargin(), dynamicConfig.getSuffixMinuteLeftMargin(), dynamicConfig.getSuffixMinuteRightMargin(), dynamicConfig.getSuffixSecondLeftMargin(), dynamicConfig.getSuffixSecondRightMargin(), dynamicConfig.getSuffixMillisecondLeftMargin());
        Integer suffixGravity = dynamicConfig.getSuffixGravity();
        if (suffixGravity != null) {
            this.mCountdown.setSuffixGravity(suffixGravity.intValue());
        }
        Boolean boolIsShowDay = dynamicConfig.isShowDay();
        Boolean boolIsShowHour = dynamicConfig.isShowHour();
        Boolean boolIsShowMinute = dynamicConfig.isShowMinute();
        Boolean boolIsShowSecond = dynamicConfig.isShowSecond();
        Boolean boolIsShowMillisecond = dynamicConfig.isShowMillisecond();
        if (boolIsShowDay != null || boolIsShowHour != null || boolIsShowMinute != null || boolIsShowSecond != null || boolIsShowMillisecond != null) {
            boolean isShowDay = this.mCountdown.getIsShowDay();
            if (boolIsShowDay != null) {
                isShowDay = boolIsShowDay.booleanValue();
                this.mCountdown.setMHasSetIsShowDay(true);
            } else {
                this.mCountdown.setMHasSetIsShowDay(false);
            }
            boolean z = isShowDay;
            boolean isShowHour = this.mCountdown.getIsShowHour();
            if (boolIsShowHour != null) {
                isShowHour = boolIsShowHour.booleanValue();
                this.mCountdown.setMHasSetIsShowHour(true);
            } else {
                this.mCountdown.setMHasSetIsShowHour(false);
            }
            if (this.mCountdown.refTimeShow(z, isShowHour, boolIsShowMinute != null ? boolIsShowMinute.booleanValue() : this.mCountdown.getIsShowMinute(), boolIsShowSecond != null ? boolIsShowSecond.booleanValue() : this.mCountdown.getIsShowSecond(), boolIsShowMillisecond != null ? boolIsShowMillisecond.booleanValue() : this.mCountdown.getIsShowMillisecond())) {
                start(this.remainTime);
            }
        }
        dynamicConfig.getBackgroundInfo();
        if (this.mCountdown.setConvertDaysToHours(dynamicConfig.isConvertDaysToHours())) {
            reSetTime(this.remainTime);
        }
        reLayout();
    }
}
