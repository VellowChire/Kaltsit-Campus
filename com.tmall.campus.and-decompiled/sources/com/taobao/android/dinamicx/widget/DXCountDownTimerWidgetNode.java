package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.util.FontUtil;
import com.taobao.android.dinamicx.view.DXNativeCountDownTimerView;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXCountDownTimerWidgetNode extends DXWidgetNode {
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static final long DXCOUNTDOWNVIEW_FONT = 34149272427L;
    public static final int DXCOUNTDOWNVIEW_FONTSTYLE_BOLD = 1;
    public static final int DXCOUNTDOWNVIEW_FONTSTYLE_NONE = -1;
    public static final int DXCOUNTDOWNVIEW_FONTSTYLE_NORMAL = 0;
    public static final long DXCOUNTDOWNVIEW_SHOWHOURSECOND = -8830056631125429559L;
    public static final long DXCOUNTDOWNVIEW_SHOWMINUTESECOND = 4747633075395742623L;
    private int colonTextMarginBottom;
    private int colonTextMarginLeft;
    private int colonTextMarginRight;
    private int colonTextMarginTop;
    private double colonTextSize;
    private long currentTime;
    private String font;
    private long futureTime;
    private double seeMoreSize;
    private String seeMoreText;
    private int seeMoreTextMarginBottom;
    private int seeMoreTextMarginLeft;
    private int seeMoreTextMarginRight;
    private int seeMoreTextMarginTop;
    private int timerCornerRadius;
    private int timerTextMarginBottom;
    private int timerTextMarginLeft;
    private int timerTextMarginRight;
    private int timerTextMarginTop;
    private double timerTextSize;
    private String colonText = SymbolExpUtil.SYMBOL_COLON;
    private int colonTextColor = -16777216;
    private int seeMoreTextColor = -16777216;
    private int timerBackgroundColor = -16777216;
    private int timerTextColor = -1;
    private int timerTextHeight = 0;
    private int timerTextWidth = 0;
    private boolean showSeeMoreText = true;
    private boolean showHourSecond = true;
    private boolean showMinuteSecond = true;
    private boolean showMilliSecond = false;
    private int milliSecondDigitCount = 1;
    private String secondMillisecondSeparator = null;
    private boolean colonIncludeFontPadding = true;
    private boolean milliSecondTextSelfAdaption = false;
    private boolean useRemoteTime = false;
    private int fontStyle = -1;

    private int getNativeFontStyle(int i) {
        return i != 0 ? 1 : 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXCountDownTimerWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXCountDownTimerWidgetNode();
    }

    public DXCountDownTimerWidgetNode() {
        this.seeMoreSize = 12.0d;
        this.colonTextSize = 10.0d;
        this.timerTextSize = 12.0d;
        if (DinamicXEngine.getApplicationContext() != null) {
            this.colonTextSize = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 10.0f);
            this.timerTextSize = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 12.0f);
            this.seeMoreSize = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 12.0f);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXCountDownTimerWidgetNode) {
            DXCountDownTimerWidgetNode dXCountDownTimerWidgetNode = (DXCountDownTimerWidgetNode) dXWidgetNode;
            this.currentTime = dXCountDownTimerWidgetNode.currentTime;
            this.futureTime = dXCountDownTimerWidgetNode.futureTime;
            this.colonTextColor = dXCountDownTimerWidgetNode.colonTextColor;
            this.colonText = dXCountDownTimerWidgetNode.colonText;
            this.colonTextMarginBottom = dXCountDownTimerWidgetNode.colonTextMarginBottom;
            this.colonTextMarginLeft = dXCountDownTimerWidgetNode.colonTextMarginLeft;
            this.colonTextMarginRight = dXCountDownTimerWidgetNode.colonTextMarginRight;
            this.colonTextMarginTop = dXCountDownTimerWidgetNode.colonTextMarginTop;
            this.colonTextSize = dXCountDownTimerWidgetNode.colonTextSize;
            this.seeMoreText = dXCountDownTimerWidgetNode.seeMoreText;
            this.seeMoreSize = dXCountDownTimerWidgetNode.seeMoreSize;
            this.seeMoreTextColor = dXCountDownTimerWidgetNode.seeMoreTextColor;
            this.seeMoreTextMarginLeft = dXCountDownTimerWidgetNode.seeMoreTextMarginLeft;
            this.seeMoreTextMarginTop = dXCountDownTimerWidgetNode.seeMoreTextMarginTop;
            this.seeMoreTextMarginRight = dXCountDownTimerWidgetNode.seeMoreTextMarginRight;
            this.seeMoreTextMarginBottom = dXCountDownTimerWidgetNode.seeMoreTextMarginBottom;
            this.timerBackgroundColor = dXCountDownTimerWidgetNode.timerBackgroundColor;
            this.timerCornerRadius = dXCountDownTimerWidgetNode.timerCornerRadius;
            this.timerTextColor = dXCountDownTimerWidgetNode.timerTextColor;
            this.timerTextHeight = dXCountDownTimerWidgetNode.timerTextHeight;
            this.timerTextWidth = dXCountDownTimerWidgetNode.timerTextWidth;
            this.timerTextMarginBottom = dXCountDownTimerWidgetNode.timerTextMarginBottom;
            this.timerTextMarginLeft = dXCountDownTimerWidgetNode.timerTextMarginLeft;
            this.timerTextMarginTop = dXCountDownTimerWidgetNode.timerTextMarginTop;
            this.timerTextMarginRight = dXCountDownTimerWidgetNode.timerTextMarginRight;
            this.timerTextSize = dXCountDownTimerWidgetNode.timerTextSize;
            this.showSeeMoreText = dXCountDownTimerWidgetNode.showSeeMoreText;
            this.showHourSecond = dXCountDownTimerWidgetNode.showHourSecond;
            this.showMinuteSecond = dXCountDownTimerWidgetNode.showMinuteSecond;
            this.showMilliSecond = dXCountDownTimerWidgetNode.showMilliSecond;
            this.secondMillisecondSeparator = dXCountDownTimerWidgetNode.secondMillisecondSeparator;
            this.milliSecondDigitCount = dXCountDownTimerWidgetNode.milliSecondDigitCount;
            this.milliSecondTextSelfAdaption = dXCountDownTimerWidgetNode.milliSecondTextSelfAdaption;
            this.useRemoteTime = dXCountDownTimerWidgetNode.useRemoteTime;
            this.fontStyle = dXCountDownTimerWidgetNode.fontStyle;
            this.font = dXCountDownTimerWidgetNode.font;
            this.colonIncludeFontPadding = dXCountDownTimerWidgetNode.colonIncludeFontPadding;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        setMeasuredDimension(mode == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i) : 0, mode2 == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i2) : 0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null || !(view instanceof DXNativeCountDownTimerView)) {
            return;
        }
        DXNativeCountDownTimerView dXNativeCountDownTimerView = (DXNativeCountDownTimerView) view;
        if (getDXRuntimeContext() != null && getDXRuntimeContext().getEngineContext() != null) {
            long jFetchRemoteTimeSync = getDXRuntimeContext().getEngineContext().fetchRemoteTimeSync();
            if (this.useRemoteTime && jFetchRemoteTimeSync > 0) {
                this.currentTime = jFetchRemoteTimeSync;
            }
        }
        dXNativeCountDownTimerView.setShowMilliSecond(this.showMilliSecond);
        dXNativeCountDownTimerView.setMilliSecondDigitCount(this.milliSecondDigitCount);
        int iTryFetchDarkModeColor = tryFetchDarkModeColor("colonTextColor", 0, this.colonTextColor);
        int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("seeMoreTextColor", 0, this.seeMoreTextColor);
        int iTryFetchDarkModeColor3 = tryFetchDarkModeColor("timerBackgroundColor", 1, this.timerBackgroundColor);
        setTimerTextViewStyle(dXNativeCountDownTimerView, this.timerTextMarginLeft, this.timerTextMarginTop, this.timerTextMarginRight, this.timerTextMarginBottom, this.timerTextWidth, this.timerTextHeight, this.timerTextSize, tryFetchDarkModeColor("timerTextColor", 0, this.timerTextColor), iTryFetchDarkModeColor3, this.timerCornerRadius);
        setColonTextViewStyle(dXNativeCountDownTimerView, this.colonTextMarginLeft, this.colonTextMarginTop, this.colonTextMarginRight, this.colonTextMarginBottom, this.colonTextSize, iTryFetchDarkModeColor, this.colonText, this.secondMillisecondSeparator);
        setSeeMoreTextViewStyle(dXNativeCountDownTimerView, this.seeMoreText, this.seeMoreTextMarginLeft, this.seeMoreTextMarginTop, this.seeMoreTextMarginRight, this.seeMoreTextMarginBottom, this.seeMoreSize, iTryFetchDarkModeColor2);
        dXNativeCountDownTimerView.setShowSeeMoreText(this.showSeeMoreText);
        setFutureTime(dXNativeCountDownTimerView, this.futureTime, this.currentTime);
    }

    private Typeface getFontTypeface(int i) {
        return Typeface.defaultFromStyle(getNativeFontStyle(i));
    }

    public void setNativeTextFont(TextView textView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (DinamicXEngine.getApplicationContext() == null) {
                setNativeTextStyle(textView, i);
                return;
            }
            Typeface customTypeface = FontUtil.getInstance().getCustomTypeface(str, getNativeFontStyle(i));
            if (customTypeface != null) {
                textView.setTypeface(customTypeface);
            } else {
                setNativeTextStyle(textView, i);
            }
        } catch (Throwable th) {
            setNativeTextStyle(textView, i);
            DXExceptionUtil.printStack(th, false);
        }
    }

    public void setNativeTextStyle(TextView textView, int i) {
        textView.setTypeface(getFontTypeface(i));
    }

    private void setFutureTime(DXNativeCountDownTimerView dXNativeCountDownTimerView, long j, long j2) {
        dXNativeCountDownTimerView.setFutureTime(j);
        dXNativeCountDownTimerView.setCurrentTime(j2);
        if (dXNativeCountDownTimerView.getLastTime() > 0) {
            dXNativeCountDownTimerView.showCountDown();
            dXNativeCountDownTimerView.updateCountView();
            dXNativeCountDownTimerView.getTimer().start();
            dXNativeCountDownTimerView.setOnFinishListener(new DXNativeCountDownTimerView.OnFinishListener() { // from class: com.taobao.android.dinamicx.widget.DXCountDownTimerWidgetNode.1
                @Override // com.taobao.android.dinamicx.view.DXNativeCountDownTimerView.OnFinishListener
                public void onFinish() {
                    DXCountDownTimerWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_COUNTDOWNVIEW_ONCOUNTDOWNFINISH));
                }
            });
            return;
        }
        dXNativeCountDownTimerView.setOnFinishListener(null);
        dXNativeCountDownTimerView.hideCountDown();
        dXNativeCountDownTimerView.getTimer().stop();
        postEvent(new DXEvent(DXHashConstant.DX_COUNTDOWNVIEW_ONCOUNTDOWNFINISH));
    }

    private void setSeeMoreTextViewStyle(DXNativeCountDownTimerView dXNativeCountDownTimerView, String str, int i, int i2, int i3, int i4, double d, int i5) {
        TextView seeMoreView = dXNativeCountDownTimerView.getSeeMoreView();
        seeMoreView.setText(str);
        setTextViewStyle(seeMoreView, i, i2, i3, i4, 0, 0, d, i5);
        if (TextUtils.isEmpty(this.font)) {
            return;
        }
        setNativeTextFont(seeMoreView, this.font, this.fontStyle);
    }

    private void setTimerTextViewStyle(DXNativeCountDownTimerView dXNativeCountDownTimerView, int i, int i2, int i3, int i4, int i5, int i6, double d, int i7, int i8, int i9) {
        TextView textView;
        int i10;
        TextView textView2;
        TextView hour = dXNativeCountDownTimerView.getHour();
        TextView minute = dXNativeCountDownTimerView.getMinute();
        TextView second = dXNativeCountDownTimerView.getSecond();
        TextView milli = dXNativeCountDownTimerView.getMilli();
        if (this.showHourSecond) {
            textView = milli;
            i10 = 8;
            setTextViewStyle(hour, i, i2, i3, i4, i5, i6, d, i7);
        } else {
            textView = milli;
            i10 = 8;
            hour.setVisibility(8);
        }
        if (this.showMinuteSecond) {
            setTextViewStyle(minute, i, i2, i3, i4, i5, i6, d, i7);
        } else {
            minute.setVisibility(i10);
        }
        setTextViewStyle(second, i, i2, i3, i4, i5, i6, d, i7);
        if (this.showMilliSecond) {
            TextView textView3 = textView;
            textView3.setVisibility(0);
            setTextViewStyle(textView3, i, i2, i3, i4, (this.milliSecondDigitCount == 1 && this.milliSecondTextSelfAdaption && i5 > 0) ? i5 / 2 : i5, i6, d, i7);
            textView2 = textView3;
        } else {
            textView2 = textView;
            textView2.setVisibility(i10);
        }
        setTimerTextBackground(hour, minute, second, textView2, i8, i9);
        if (!TextUtils.isEmpty(this.font)) {
            setNativeTextFont(hour, this.font, this.fontStyle);
            setNativeTextFont(textView2, this.font, this.fontStyle);
            setNativeTextFont(minute, this.font, this.fontStyle);
            setNativeTextFont(second, this.font, this.fontStyle);
            return;
        }
        int i11 = this.fontStyle;
        if (i11 != -1) {
            Typeface fontTypeface = getFontTypeface(i11);
            hour.setTypeface(fontTypeface);
            textView2.setTypeface(fontTypeface);
            minute.setTypeface(fontTypeface);
            second.setTypeface(fontTypeface);
        }
    }

    private void setColonTextViewStyle(DXNativeCountDownTimerView dXNativeCountDownTimerView, int i, int i2, int i3, int i4, double d, int i5, String str, String str2) {
        TextView textView;
        int i6;
        int i7;
        boolean z;
        String str3;
        TextView colonFirst = dXNativeCountDownTimerView.getColonFirst();
        TextView colonSecond = dXNativeCountDownTimerView.getColonSecond();
        TextView colonThird = dXNativeCountDownTimerView.getColonThird();
        if (this.showHourSecond) {
            textView = colonThird;
            setTextViewStyle(colonFirst, i, i2, i3, i4, 0, 0, d, i5);
            i6 = 8;
        } else {
            textView = colonThird;
            i6 = 8;
            colonFirst.setVisibility(8);
        }
        if (this.showMinuteSecond) {
            i7 = i6;
            setTextViewStyle(colonSecond, i, i2, i3, i4, 0, 0, d, i5);
        } else {
            i7 = i6;
            colonSecond.setVisibility(i7);
        }
        if (this.showMilliSecond) {
            textView.setVisibility(0);
            setTextViewStyle(textView, i, i2, i3, i4, 0, 0, d, i5);
            str3 = str;
            z = false;
        } else {
            z = false;
            textView.setVisibility(i7);
            str3 = str;
        }
        colonFirst.setText(str3);
        colonSecond.setText(str3);
        TextView textView2 = textView;
        if (str2 != null) {
            textView2.setText(str2);
        } else {
            textView2.setText(str3);
        }
        if (!this.colonIncludeFontPadding) {
            colonFirst.setIncludeFontPadding(z);
            colonSecond.setIncludeFontPadding(z);
            textView2.setIncludeFontPadding(z);
        }
        if (!TextUtils.isEmpty(this.font)) {
            setNativeTextFont(colonFirst, this.font, this.fontStyle);
            setNativeTextFont(colonSecond, this.font, this.fontStyle);
            setNativeTextFont(textView2, this.font, this.fontStyle);
            return;
        }
        int i8 = this.fontStyle;
        if (i8 != -1) {
            Typeface fontTypeface = getFontTypeface(i8);
            colonFirst.setTypeface(fontTypeface);
            colonSecond.setTypeface(fontTypeface);
            textView2.setTypeface(fontTypeface);
        }
    }

    private void setTextViewStyle(TextView textView, int i, int i2, int i3, int i4, int i5, int i6, double d, int i7) {
        textView.setTextSize(0, (float) d);
        textView.setTextColor(i7);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        if (i5 != 0) {
            marginLayoutParams.width = i5;
        }
        if (i6 != 0) {
            marginLayoutParams.height = i6;
        }
        marginLayoutParams.setMargins(i, i2, i3, i4);
        textView.setLayoutParams(marginLayoutParams);
    }

    private void setTimerTextBackground(TextView textView, TextView textView2, TextView textView3, TextView textView4, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = i2;
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(i);
        textView.setBackgroundDrawable(gradientDrawable);
        textView2.setBackgroundDrawable(gradientDrawable);
        textView3.setBackgroundDrawable(gradientDrawable);
        if (this.showMilliSecond) {
            if (this.milliSecondDigitCount == 1 && this.milliSecondTextSelfAdaption) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(f);
                gradientDrawable2.setColor(i);
                textView4.setBackgroundDrawable(gradientDrawable2);
                return;
            }
            textView4.setBackgroundDrawable(gradientDrawable);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeCountDownTimerView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXT == j) {
            this.colonText = str;
            return;
        }
        if (DXHashConstant.DXCOUNTDOWNVIEW_SECONDMILLISECONDSEPARATOR == j) {
            this.secondMillisecondSeparator = str;
        } else if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXT == j) {
            this.seeMoreText = str;
        } else if (j == 34149272427L) {
            this.font = str;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTCOLOR || j == DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTCOLOR) {
            return -16777216;
        }
        if (j == DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTCOLOR) {
            return -1;
        }
        if (j == DXHashConstant.DX_COUNTDOWNVIEW_SHOWSEEMORETEXT || j == DXHashConstant.DX_COUNTDOWNVIEW_MILLI_SECOND_DIGIT_COUNT) {
            return 1;
        }
        if (j == DXHashConstant.DX_COUNTDOWNVIEW_MILLI_SECOND_TEXT_SELF_ADAPTION) {
            return 0;
        }
        if (j == DXCOUNTDOWNVIEW_SHOWHOURSECOND || j == DXCOUNTDOWNVIEW_SHOWMINUTESECOND || j == DXHashConstant.DXCOUNTDOWNVIEW_COLONINCLUDEFONTPADDING_ANDROID) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTCOLOR == j) {
            this.colonTextColor = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTMARGINBOTTOM == j) {
            this.colonTextMarginBottom = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTMARGINLEFT == j) {
            this.colonTextMarginLeft = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTMARGINRIGHT == j) {
            this.colonTextMarginRight = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTMARGINTOP == j) {
            this.colonTextMarginTop = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTCOLOR == j) {
            this.seeMoreTextColor = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTMARGINBOTTOM == j) {
            this.seeMoreTextMarginBottom = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTMARGINLEFT == j) {
            this.seeMoreTextMarginLeft = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTMARGINRIGHT == j) {
            this.seeMoreTextMarginRight = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTMARGINTOP == j) {
            this.seeMoreTextMarginTop = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERBACKGROUNDCOLOR == j) {
            this.timerBackgroundColor = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERCORNERRADIUS == j) {
            this.timerCornerRadius = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTCOLOR == j) {
            this.timerTextColor = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTHEIGHT == j) {
            this.timerTextHeight = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTWIDTH == j) {
            this.timerTextWidth = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTMARGINBOTTOM == j) {
            this.timerTextMarginBottom = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTMARGINLEFT == j) {
            this.timerTextMarginLeft = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTMARGINRIGHT == j) {
            this.timerTextMarginRight = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTMARGINTOP == j) {
            this.timerTextMarginTop = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SEEMORETEXTSIZE == j) {
            this.seeMoreSize = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_COLONTEXTSIZE == j) {
            this.colonTextSize = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_TIMERTEXTSIZE == j) {
            this.timerTextSize = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SHOWSEEMORETEXT == j) {
            this.showSeeMoreText = i != 0;
            return;
        }
        if (j == DXCOUNTDOWNVIEW_SHOWHOURSECOND) {
            this.showHourSecond = i != 0;
            return;
        }
        if (j == DXCOUNTDOWNVIEW_SHOWMINUTESECOND) {
            this.showMinuteSecond = i != 0;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_SHOW_MILLI_SECOND == j) {
            this.showMilliSecond = i != 0;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_MILLI_SECOND_DIGIT_COUNT == j) {
            this.milliSecondDigitCount = i;
            return;
        }
        if (DXHashConstant.DX_COUNTDOWNVIEW_MILLI_SECOND_TEXT_SELF_ADAPTION == j) {
            this.milliSecondTextSelfAdaption = i != 0;
            return;
        }
        if (DXHashConstant.DXCOUNTDOWNVIEW_USEREMOTETIME == j) {
            this.useRemoteTime = i != 0;
        } else if (j == DXHashConstant.DXCOUNTDOWNVIEW_FONTSTYLE) {
            this.fontStyle = i;
        } else if (j == DXHashConstant.DXCOUNTDOWNVIEW_COLONINCLUDEFONTPADDING_ANDROID) {
            this.colonIncludeFontPadding = i != 0;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetLongAttribute(long j, long j2) {
        if (DXHashConstant.DX_COUNTDOWNVIEW_CURRENTTIME == j) {
            this.currentTime = j2;
        } else if (DXHashConstant.DX_COUNTDOWNVIEW_FUTURETIME == j) {
            this.futureTime = j2;
        }
    }

    public String getColonText() {
        return this.colonText;
    }

    public String getSecondMillisecondSeparator() {
        return this.secondMillisecondSeparator;
    }

    public int getColonTextColor() {
        return this.colonTextColor;
    }

    public boolean isColonIncludeFontPadding() {
        return this.colonIncludeFontPadding;
    }

    public int getColonTextMarginBottom() {
        return this.colonTextMarginBottom;
    }

    public int getColonTextMarginLeft() {
        return this.colonTextMarginLeft;
    }

    public int getColonTextMarginRight() {
        return this.colonTextMarginRight;
    }

    public int getColonTextMarginTop() {
        return this.colonTextMarginTop;
    }

    public String getSeeMoreText() {
        return this.seeMoreText;
    }

    public int getSeeMoreTextColor() {
        return this.seeMoreTextColor;
    }

    public int getSeeMoreTextMarginBottom() {
        return this.seeMoreTextMarginBottom;
    }

    public int getSeeMoreTextMarginLeft() {
        return this.seeMoreTextMarginLeft;
    }

    public int getSeeMoreTextMarginRight() {
        return this.seeMoreTextMarginRight;
    }

    public int getSeeMoreTextMarginTop() {
        return this.seeMoreTextMarginTop;
    }

    public double getSeeMoreTextSize() {
        return this.seeMoreSize;
    }

    public int getTimerBackgroundColor() {
        return this.timerBackgroundColor;
    }

    public int getTimerCornerRadius() {
        return this.timerCornerRadius;
    }

    public int getTimerTextColor() {
        return this.timerTextColor;
    }

    public int getTimerTextHeight() {
        return this.timerTextHeight;
    }

    public int getTimerTextWidth() {
        return this.timerTextWidth;
    }

    public int getTimerTextMarginBottom() {
        return this.timerTextMarginBottom;
    }

    public int getTimerTextMarginLeft() {
        return this.timerTextMarginLeft;
    }

    public int getTimerTextMarginRight() {
        return this.timerTextMarginRight;
    }

    public int getTimerTextMarginTop() {
        return this.timerTextMarginTop;
    }

    public long getCurrentTime() {
        return this.currentTime;
    }

    public long getFutureTime() {
        return this.futureTime;
    }

    public double getColonTextSize() {
        return this.colonTextSize;
    }

    public double getTimerTextSize() {
        return this.timerTextSize;
    }

    public boolean isShowSeeMoreText() {
        return this.showSeeMoreText;
    }

    public boolean isShowMilliSecond() {
        return this.showMilliSecond;
    }

    public int getMilliSecondDigitCount() {
        return this.milliSecondDigitCount;
    }

    public boolean isMilliSecondTextSelfAdaption() {
        return this.milliSecondTextSelfAdaption;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXCountDownTimerWidgetNode.class;
    }
}
