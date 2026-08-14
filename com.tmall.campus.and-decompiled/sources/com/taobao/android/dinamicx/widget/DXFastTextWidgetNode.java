package com.taobao.android.dinamicx.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXElderCenter;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.util.FontUtil;
import com.taobao.android.dinamicx.view.DXNativeFastText;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXFastTextWidgetNode extends DXWidgetNode {
    public static int DEFAULT_FONT_WEIGHT = -1;
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    public static final long DXFASTTEXTVIEW_ENABLEELLIPSIZEENDFIX_ANDROID = -7798689015804333677L;
    public static final long DXFASTTEXTVIEW_FIXBREAKMODE = 1123090172363955901L;
    public static final CharSequence ELLIPSIS_TEXT = "…";
    Layout.Alignment alignment;
    int beforeEllipsizeLineCount;
    TextUtils.TruncateAt ellipsize;
    private boolean enableEllipsizeEndFix_Android;
    int fontWeight;
    private boolean isItalic;
    int lineBreakMode;
    int maxLine;
    int maxWidth;
    int realPaddingBottom;
    int realPaddingTop;
    StaticLayout staticLayout;
    int textFlags;
    int textGravity;
    protected TextPaint textPaint;
    float textSize;
    int textStyle;
    float translateY;
    CharSequence showText = "";
    private boolean enableTextSizeStrategy = true;
    int lineHeight = -1;
    int lineSpacing = -1;
    boolean fixBreakMode = false;
    CharSequence text = "";
    int textColor = -16777216;

    private int getFontWeightValue(int i) {
        switch (i) {
            case 0:
            default:
                return 400;
            case 1:
                return 100;
            case 2:
                return 200;
            case 3:
                return 300;
            case 4:
                return 500;
            case 5:
                return 600;
            case 6:
                return 700;
            case 7:
                return 800;
            case 8:
                return 900;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 10;
    }

    public class DXTextStyle {
        public static final int MASK_BOLD_ITALIC = 3;
        public static final int TEXT_STYLE_BOLD = 1;
        public static final int TEXT_STYLE_ITALIC = 2;
        public static final int TEXT_STYLE_NORMAL = 0;

        public DXTextStyle() {
        }
    }

    public class DXTextGravity {
        public static final int CENTER = 1;
        public static final int LEFT = 0;
        public static final int RIGHT = 2;

        public DXTextGravity() {
        }
    }

    public class DXFontWeight {
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_BLACK = 8;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_BOLD = 6;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_HEAVY = 7;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_LIGHT = 3;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_MEDIUM = 4;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_REGULAR = 0;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_SEMIBOLD = 5;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_THIN = 2;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_ULTRALIGHT = 1;

        public DXFontWeight() {
        }
    }

    public class DXFontWeightValue {
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_BLACK_VALUE = 900;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_BOLD_VALUE = 700;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_HEAVY_VALUE = 800;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_LIGHT_VALUE = 300;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_MEDIUM_VALUE = 500;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_REGULAR_VALUE = 400;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_SEMIBOLD_VALUE = 600;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_THIN_VALUE = 200;
        public static final int DXFASTTEXTVIEW_FONTWEIGHT_ULTRALIGHT_VALUE = 100;

        public DXFontWeightValue() {
        }
    }

    public class DXTextLineBreakMode {
        public static final int ELLIPSIZE_END = 3;
        public static final int ELLIPSIZE_MIDDLE = 2;
        public static final int ELLIPSIZE_NONE = 0;
        public static final int ELLIPSIZE_START = 1;

        public DXTextLineBreakMode() {
        }
    }

    public DXFastTextWidgetNode() {
        if (DEFAULT_TEXT_SIZE == 0 && DinamicXEngine.getApplicationContext() != null) {
            DEFAULT_TEXT_SIZE = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = DEFAULT_MAX_LINE;
        this.maxWidth = Integer.MAX_VALUE;
        this.fontWeight = DEFAULT_FONT_WEIGHT;
        this.isItalic = false;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXFastTextWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXFastTextWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndParser() {
        DXRuntimeContext dXRuntimeContext;
        DXEngineConfig config;
        if (!this.enableTextSizeStrategy || (dXRuntimeContext = this.dXRuntimeContext) == null || (config = dXRuntimeContext.getEngineContext().getConfig()) == null || !config.isEnableTextSizeStrategy()) {
            return;
        }
        this.textSize = DXElderCenter.adjustedConvertTextSize(this.dXRuntimeContext, this.textSize);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        int iMin;
        this.showText = this.text;
        initText();
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            iMin = View.MeasureSpec.getSize(i);
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.showText);
        } else {
            iMin = Math.min(Math.min(((int) this.textPaint.measureText(this.text.toString())) + getPaddingLeft() + getPaddingRight(), View.MeasureSpec.getSize(i)), this.maxWidth);
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.text);
        }
        int i3 = this.maxLine;
        if (i3 > 0 && i3 < this.staticLayout.getLineCount()) {
            this.beforeEllipsizeLineCount = this.staticLayout.getLineCount();
            calculateEllipsizeText();
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.showText);
        } else {
            this.showText = this.text;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (TextUtils.isEmpty(this.text) && this.layoutHeight == -2) {
                size = 0;
            } else {
                int height = this.staticLayout.getHeight() + this.realPaddingBottom + this.realPaddingTop;
                int i4 = this.maxLine;
                if (i4 > 0 && i4 < this.staticLayout.getLineCount()) {
                    height = this.staticLayout.getLineTop(this.maxLine);
                }
                size = Math.min(height, size);
            }
        }
        setMeasuredDimension(iMin, size);
        this.translateY = calculateTranslateY(mode);
    }

    private void calculateEllipsizeText() {
        int i;
        int lineEnd = this.staticLayout.getLineEnd(this.maxLine - 1);
        try {
            if (lineEnd <= 0) {
                this.showText = "";
                return;
            }
            if (this.ellipsize != null && this.text.length() != 1) {
                TextPaint textPaint = this.textPaint;
                CharSequence charSequence = ELLIPSIS_TEXT;
                float width = this.staticLayout.getWidth() - textPaint.measureText(charSequence, 0, charSequence.length());
                int lineStart = this.staticLayout.getLineStart(this.maxLine - 1);
                TextUtils.TruncateAt truncateAt = this.ellipsize;
                if (truncateAt == TextUtils.TruncateAt.END) {
                    int i2 = lineEnd - 1;
                    if (isEnableEllipsizeEndFix()) {
                        i2 = lineEnd;
                    }
                    while (true) {
                        if (i2 < lineStart) {
                            i2 = 0;
                            break;
                        }
                        CharSequence charSequenceSubSequence = this.text.subSequence(lineStart, i2);
                        if (this.textPaint.measureText(charSequenceSubSequence, 0, charSequenceSubSequence.length()) < width) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                    this.showText = this.text.subSequence(0, i2).toString() + ((Object) ELLIPSIS_TEXT);
                    return;
                }
                if (truncateAt == TextUtils.TruncateAt.START && this.maxLine == 1) {
                    int length = this.text.length();
                    int i3 = length - 1;
                    while (true) {
                        if (i3 < 0) {
                            i = 0;
                            break;
                        } else {
                            if (this.textPaint.measureText(this.text, i3, length) > width) {
                                i = i3 + 1;
                                break;
                            }
                            i3--;
                        }
                    }
                    this.showText = ((Object) ELLIPSIS_TEXT) + this.text.subSequence(i, length).toString();
                    return;
                }
                if (truncateAt == TextUtils.TruncateAt.MIDDLE && this.maxLine == 1) {
                    int length2 = this.text.length();
                    float f = 0.0f;
                    int i4 = 0;
                    boolean z = true;
                    int i5 = length2;
                    float f2 = 0.0f;
                    for (int i6 = 0; i6 < length2; i6++) {
                        if (z) {
                            int i7 = i4 + 1;
                            float fMeasureText = this.textPaint.measureText(this.text, 0, i7);
                            if (fMeasureText + f2 > width) {
                                break;
                            }
                            i4 = i7;
                            f = fMeasureText;
                            z = false;
                        } else {
                            int i8 = i5 - 1;
                            float fMeasureText2 = this.textPaint.measureText(this.text, i8, length2);
                            if (f + fMeasureText2 > width) {
                                break;
                            }
                            i5 = i8;
                            f2 = fMeasureText2;
                            z = true;
                        }
                    }
                    this.showText = this.text.subSequence(0, i4).toString() + ((Object) ELLIPSIS_TEXT) + ((Object) this.text.subSequence(i5, length2));
                    return;
                }
                return;
            }
            this.showText = this.text.subSequence(0, lineEnd);
        } catch (Exception e) {
            this.showText = this.text.subSequence(0, lineEnd);
            if (getDXRuntimeContext() != null && !TextUtils.isEmpty(getDXRuntimeContext().getBizType())) {
                DXError dxError = getDXRuntimeContext().getDxError();
                dxError.dxTemplateItem = getDXRuntimeContext().getDxTemplateItem();
                dxError.dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_MEASURE, 80005));
            } else {
                DXError dXError = new DXError("dinamicx");
                dXError.dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_MEASURE, 80005));
                DXAppMonitor.trackerError(dXError);
            }
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
        }
    }

    public void initText() {
        if (this.textPaint == null) {
            this.textPaint = new TextPaint();
        }
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(this.textSize);
        this.textPaint.setColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
        if (this.fontWeight != DEFAULT_FONT_WEIGHT && Build.VERSION.SDK_INT >= 28) {
            this.textPaint.setTypeface(FontUtil.getInstance().getWeightTypeface(getFontWeightValue(this.fontWeight), this.isItalic));
        } else {
            this.textPaint.setTypeface(getTypeface(this.textStyle));
        }
        int i = this.textFlags;
        if (i > 0) {
            this.textPaint.setFlags(i);
        }
        this.ellipsize = getEllipsize(this.lineBreakMode);
        this.alignment = getAlignment(this.textGravity);
        if (getAccessibilityText() == null) {
            setAccessibilityText(this.text.toString());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindAccessibilityToView(View view, int i) {
        String accessibilityText = getAccessibilityText();
        if (accessibilityText != null) {
            view.setContentDescription(accessibilityText);
        }
        if (i == 3) {
            return;
        }
        if (i == 1 || i == -1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    public Typeface getTypeface(int i) {
        if (i == 0) {
            return Typeface.defaultFromStyle(0);
        }
        if (i == 1) {
            return Typeface.defaultFromStyle(1);
        }
        if (i == 2) {
            return Typeface.defaultFromStyle(2);
        }
        if (i == 3) {
            return Typeface.defaultFromStyle(3);
        }
        return Typeface.defaultFromStyle(0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXFastTextWidgetNode) {
            DXFastTextWidgetNode dXFastTextWidgetNode = (DXFastTextWidgetNode) dXWidgetNode;
            this.textStyle = dXFastTextWidgetNode.textStyle;
            this.fontWeight = dXFastTextWidgetNode.fontWeight;
            this.isItalic = dXFastTextWidgetNode.isItalic;
            this.textGravity = dXFastTextWidgetNode.textGravity;
            this.maxLine = dXFastTextWidgetNode.maxLine;
            this.lineBreakMode = dXFastTextWidgetNode.lineBreakMode;
            this.maxWidth = dXFastTextWidgetNode.maxWidth;
            this.text = dXFastTextWidgetNode.text;
            this.textColor = dXFastTextWidgetNode.textColor;
            this.textSize = dXFastTextWidgetNode.textSize;
            this.textFlags = dXFastTextWidgetNode.textFlags;
            this.showText = dXFastTextWidgetNode.showText;
            this.textPaint = dXFastTextWidgetNode.textPaint;
            this.staticLayout = dXFastTextWidgetNode.staticLayout;
            this.ellipsize = dXFastTextWidgetNode.ellipsize;
            this.translateY = dXFastTextWidgetNode.translateY;
            this.alignment = dXFastTextWidgetNode.alignment;
            this.lineHeight = dXFastTextWidgetNode.lineHeight;
            this.lineSpacing = dXFastTextWidgetNode.lineSpacing;
            this.realPaddingTop = dXFastTextWidgetNode.realPaddingTop;
            this.realPaddingBottom = dXFastTextWidgetNode.realPaddingBottom;
            this.beforeEllipsizeLineCount = dXFastTextWidgetNode.beforeEllipsizeLineCount;
            this.enableTextSizeStrategy = dXFastTextWidgetNode.enableTextSizeStrategy;
            this.enableEllipsizeEndFix_Android = dXFastTextWidgetNode.enableEllipsizeEndFix_Android;
            this.fixBreakMode = dXFastTextWidgetNode.fixBreakMode;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == 5737767606580872653L) {
            return -16777216;
        }
        if (j == 6751005219504497256L) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j == 4685059187929305417L) {
            return DEFAULT_MAX_LINE;
        }
        if (j == -2369181291898902408L || j == 6086495633913771275L) {
            return -1;
        }
        if (j == 4822617398935994384L) {
            return 1;
        }
        if (j == DXHashConstant.DXFASTTEXTVIEW_FONTWEIGHT) {
            return DEFAULT_FONT_WEIGHT;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public String getDefaultValueForStringAttr(long j) {
        if (j == 38178040921L) {
            return "";
        }
        return super.getDefaultValueForStringAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (5737767606580872653L == j) {
            this.textColor = i;
            return;
        }
        if (-1564827143683948874L == j) {
            this.textGravity = i;
            return;
        }
        if (4685059187929305417L == j) {
            if (i > 0) {
                this.maxLine = i;
                return;
            } else {
                this.maxLine = Integer.MAX_VALUE;
                return;
            }
        }
        if (4685059378591825230L == j) {
            if (i > 0) {
                this.maxWidth = i;
                return;
            } else {
                this.maxWidth = Integer.MAX_VALUE;
                return;
            }
        }
        if (1650157837879951391L == j) {
            this.lineBreakMode = i;
            return;
        }
        if (6751005219504497256L == j) {
            if (i > 0) {
                this.textSize = i;
                return;
            } else {
                this.textSize = DEFAULT_TEXT_SIZE;
                return;
            }
        }
        if (9423384817756195L == j) {
            int i2 = this.textStyle;
            this.textStyle = i > 0 ? i2 | 1 : i2 & (-2);
            return;
        }
        if (3527554185889034042L == j) {
            int i3 = this.textStyle;
            this.textStyle = i > 0 ? i3 | 2 : i3 & (-3);
            this.isItalic = true;
            return;
        }
        if (-1740854880214056386L == j) {
            int i4 = this.textFlags;
            this.textFlags = i > 0 ? i4 | 17 : i4 & (-18);
            return;
        }
        if (-8089424158689439347L == j) {
            int i5 = this.textFlags;
            this.textFlags = i > 0 ? i5 | 9 : i5 & (-10);
            return;
        }
        if (DXHashConstant.DXFASTTEXTVIEW_FONTWEIGHT == j) {
            if (i >= 0) {
                this.fontWeight = i;
                return;
            } else {
                this.fontWeight = DEFAULT_FONT_WEIGHT;
                return;
            }
        }
        if (6086495633913771275L == j) {
            this.lineHeight = i;
            return;
        }
        if (-2369181291898902408L == j) {
            this.lineSpacing = i;
            return;
        }
        if (4822617398935994384L == j) {
            this.enableTextSizeStrategy = i != 0;
            return;
        }
        if (j == -7798689015804333677L) {
            this.enableEllipsizeEndFix_Android = i != 0;
        } else if (j == DXFASTTEXTVIEW_FIXBREAKMODE) {
            this.fixBreakMode = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (38178040921L == j) {
            this.text = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeFastText dXNativeFastText = new DXNativeFastText(context);
        DXAppMonitor.setApmViewInvalid(dXNativeFastText);
        return dXNativeFastText;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null || !(view instanceof DXNativeFastText)) {
            return;
        }
        DXNativeFastText dXNativeFastText = (DXNativeFastText) view;
        StaticLayout staticLayout = this.staticLayout;
        if (staticLayout != null) {
            dXNativeFastText.setStaticLayout(staticLayout);
        }
        dXNativeFastText.setTranslateY(this.translateY + this.realPaddingTop);
        dXNativeFastText.setTranslateX(getPaddingLeft());
        DXAppMonitor.setApmViewValid(dXNativeFastText);
    }

    public float calculateTranslateY(int i) {
        if (this.staticLayout.getHeight() >= (getMeasuredHeight() - this.realPaddingTop) - this.realPaddingBottom || i != 1073741824) {
            return 0.0f;
        }
        return (r1 - r0) >> 1;
    }

    public TextUtils.TruncateAt getEllipsize(int i) {
        if (i == 1) {
            return TextUtils.TruncateAt.START;
        }
        if (i == 2) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (i != 3) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    public Layout.Alignment getAlignment(int i) {
        if (getDirection() == 1) {
            if (i == 0) {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            if (i == 1) {
                return Layout.Alignment.ALIGN_CENTER;
            }
            if (i == 2) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i == 0) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i == 2) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    @SuppressLint({"WrongConstant"})
    private StaticLayout makeNewLayout(int i, CharSequence charSequence) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.lineSpacing >= 0;
        float textSize = getTextSize();
        float fDescent = this.textPaint.descent() - this.textPaint.ascent();
        boolean z4 = ((float) this.lineHeight) >= fDescent;
        this.realPaddingTop = getPaddingTop();
        this.realPaddingBottom = getPaddingBottom();
        float fMax = 0.0f;
        if (z3 && !z4) {
            fMax = Math.max(this.lineSpacing - (fDescent - textSize), 0.0f);
            z2 = false;
        }
        if (z4) {
            float f = fDescent - textSize;
            int i2 = this.lineHeight;
            int i3 = (int) (((i2 - fDescent) - f) / 2.0f);
            int i4 = (int) (((i2 - fDescent) + f) / 2.0f);
            int iMax = Math.max(i3, 0);
            int iMax2 = Math.max(i4, 0);
            this.realPaddingTop = getPaddingTop() + iMax;
            this.realPaddingBottom = getPaddingBottom() + iMax2;
            fMax = z3 ? iMax + iMax2 + this.lineSpacing : iMax + iMax2;
            z = false;
        } else {
            z = z2;
        }
        float f2 = fMax;
        if (this.fixBreakMode) {
            return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.textPaint, i).setAlignment(this.alignment).setLineSpacing(f2, 1.0f).setIncludePad(z).setMaxLines(this.maxLine).setEllipsize(this.ellipsize).build();
        }
        return new StaticLayout(charSequence, this.textPaint, i, this.alignment, 1.0f, f2, z);
    }

    public int getTextColor() {
        return this.textColor;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public int getTextStyle() {
        return this.textStyle;
    }

    public int getFontWeight() {
        return this.fontWeight;
    }

    public int getTextGravity() {
        return this.textGravity;
    }

    public int getMaxLines() {
        return this.maxLine;
    }

    public int getLineBreakMode() {
        return this.lineBreakMode;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public CharSequence getText() {
        return this.text;
    }

    public void setTextColor(int i) {
        this.textColor = i;
    }

    public void setTextSize(float f) {
        if (f > 0.0f) {
            this.textSize = f;
        } else {
            this.textSize = DEFAULT_TEXT_SIZE;
        }
    }

    public void setTextStyle(int i) {
        this.textStyle = i;
    }

    public void setFontWeight(int i) {
        if (i >= 0) {
            this.fontWeight = i;
        } else {
            this.fontWeight = DEFAULT_FONT_WEIGHT;
        }
    }

    public void setTextGravity(int i) {
        this.textGravity = i;
    }

    public void setMaxLines(int i) {
        if (i > 0) {
            this.maxLine = i;
        } else {
            this.maxLine = Integer.MAX_VALUE;
        }
    }

    public void setLineBreakMode(int i) {
        this.lineBreakMode = i;
    }

    public void setMaxWidth(int i) {
        if (i > 0) {
            this.maxWidth = i;
        } else {
            this.maxWidth = Integer.MAX_VALUE;
        }
    }

    public StaticLayout getStaticLayout() {
        return this.staticLayout;
    }

    public int getBeforeEllipsizeLineCount() {
        return this.beforeEllipsizeLineCount;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXFastTextWidgetNode.class;
    }

    public boolean isEnableEllipsizeEndFix() {
        return this.enableEllipsizeEndFix_Android;
    }
}
