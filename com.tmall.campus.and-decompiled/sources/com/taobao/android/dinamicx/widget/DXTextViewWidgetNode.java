package com.taobao.android.dinamicx.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXElderCenter;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXLayoutParamAttribute;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.FontUtil;
import com.taobao.android.dinamicx.util.OSUtils;
import com.taobao.android.dinamicx.view.DXMeasuredTextView;
import com.taobao.android.dinamicx.view.DXNativeTextView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXTextViewWidgetNode extends DXWidgetNode {
    static final int CUSTOM = 2;
    static final int DEFAULT_FROM_STYLE = 0;
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    static final int TYPEFACE_FINAL = 1;
    private DXLayoutParamAttribute beforeMeasureAttribute;
    boolean hasDeepCloneTextUnCommonUseProperty;
    int lineBreakMode;
    int maxLine;
    int maxWidth;
    CharSequence text = "";
    int textColor = -16777216;
    int textFlags;
    int textGravity;
    float textSize;
    int textStyle;
    DXTextViewUnCommonUseProperty textViewUnCommonUseProperty;
    private DXMeasuredTextView textViewUtilForMeasure;
    private static ThreadLocal<DXLayoutParamAttribute> attributeThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<HashMap<Class, DXMeasuredTextView>> measuredTextViewHashMapThreadLocal = new ThreadLocal<>();
    private static int DEFAULT_FLAGS = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public int getFontStyle(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 10;
    }

    public class DXTextViewUnCommonUseProperty {
        boolean includeFontPadding_Android = true;
        boolean autoSize = false;
        int autoSizeMaxTextSize = 32767;
        int autoSizeMinTextSize = 1;
        boolean enableTextSizeStrategy = true;
        String font = "";

        public DXTextViewUnCommonUseProperty() {
        }

        public DXTextViewUnCommonUseProperty deepClone() {
            DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = DXTextViewWidgetNode.this.new DXTextViewUnCommonUseProperty();
            dXTextViewUnCommonUseProperty.includeFontPadding_Android = this.includeFontPadding_Android;
            dXTextViewUnCommonUseProperty.autoSize = this.autoSize;
            dXTextViewUnCommonUseProperty.autoSizeMaxTextSize = this.autoSizeMaxTextSize;
            dXTextViewUnCommonUseProperty.enableTextSizeStrategy = this.enableTextSizeStrategy;
            dXTextViewUnCommonUseProperty.autoSizeMinTextSize = this.autoSizeMinTextSize;
            dXTextViewUnCommonUseProperty.font = this.font;
            return dXTextViewUnCommonUseProperty;
        }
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

    public class DXTextLineBreakMode {
        public static final int ELLIPSIZE_END = 3;
        public static final int ELLIPSIZE_MIDDLE = 2;
        public static final int ELLIPSIZE_NONE = 0;
        public static final int ELLIPSIZE_START = 1;

        public DXTextLineBreakMode() {
        }
    }

    public DXTextViewWidgetNode() {
        if (DEFAULT_TEXT_SIZE == 0 && DinamicXEngine.getApplicationContext() != null) {
            DEFAULT_TEXT_SIZE = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 12.0f);
        }
        HashMap<Class, DXMeasuredTextView> map = measuredTextViewHashMapThreadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            measuredTextViewHashMapThreadLocal.set(map);
        }
        DXMeasuredTextView dXMeasuredTextView = map.get(getClass());
        this.textViewUtilForMeasure = dXMeasuredTextView;
        if (dXMeasuredTextView == null) {
            if (DinamicXEngine.getApplicationContext() != null) {
                DXMeasuredTextView dXMeasuredTextView2 = new DXMeasuredTextView(DinamicXEngine.getApplicationContext());
                this.textViewUtilForMeasure = dXMeasuredTextView2;
                DEFAULT_FLAGS = dXMeasuredTextView2.getPaintFlags();
                map.put(getClass(), this.textViewUtilForMeasure);
            } else {
                DXRemoteLog.remoteLoge("DXTextViewWidgetNode create textViewUtilForMeasure 时 context是空");
            }
        }
        DXLayoutParamAttribute dXLayoutParamAttribute = attributeThreadLocal.get();
        this.beforeMeasureAttribute = dXLayoutParamAttribute;
        if (dXLayoutParamAttribute == null) {
            DXLayoutParamAttribute dXLayoutParamAttribute2 = new DXLayoutParamAttribute();
            this.beforeMeasureAttribute = dXLayoutParamAttribute2;
            attributeThreadLocal.set(dXLayoutParamAttribute2);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = 1;
        this.maxWidth = -1;
    }

    public DXTextViewWidgetNode(Context context) {
        if (DEFAULT_TEXT_SIZE == 0 && context != null) {
            DEFAULT_TEXT_SIZE = DXScreenTool.dip2px(context, 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = 1;
        this.maxWidth = -1;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXTextViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXTextViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndParser() {
        DXRuntimeContext dXRuntimeContext;
        DXEngineConfig config;
        if (!isEnableTextSizeStrategy() || (dXRuntimeContext = this.dXRuntimeContext) == null || (config = dXRuntimeContext.getEngineContext().getConfig()) == null || !config.isEnableTextSizeStrategy()) {
            return;
        }
        this.textSize = DXElderCenter.adjustedConvertTextSize(this.dXRuntimeContext, this.textSize);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        DXMeasuredTextView dXMeasuredTextView;
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        if (DXConfigCenter.isOpenRecyclerLayoutPrefetch() && ((dXMeasuredTextView = this.textViewUtilForMeasure) == null || dXMeasuredTextView.getInitThreadId() != Thread.currentThread().getId())) {
            HashMap<Class, DXMeasuredTextView> map = measuredTextViewHashMapThreadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                measuredTextViewHashMapThreadLocal.set(map);
            }
            DXMeasuredTextView dXMeasuredTextView2 = map.get(getClass());
            this.textViewUtilForMeasure = dXMeasuredTextView2;
            if (dXMeasuredTextView2 == null) {
                DXMeasuredTextView dXMeasuredTextView3 = new DXMeasuredTextView(DinamicXEngine.getApplicationContext());
                this.textViewUtilForMeasure = dXMeasuredTextView3;
                DEFAULT_FLAGS = dXMeasuredTextView3.getPaintFlags();
                map.put(getClass(), this.textViewUtilForMeasure);
            }
        }
        onBeforeMeasure(this.textViewUtilForMeasure);
        this.textViewUtilForMeasure.onMeasure(i, i2);
        if (TextUtils.isEmpty(this.text) && this.layoutHeight == -2) {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), 0);
        } else {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), this.textViewUtilForMeasure.getMeasuredHeightAndState());
        }
        checkTextViewMeasure(i, i2, getMeasuredWidthAndState(), getMeasuredHeightAndState());
        if (DXConfigCenter.clearTextViewLeakCache()) {
            this.textViewUtilForMeasure.setText((CharSequence) null);
        }
    }

    public void onBeforeMeasure(TextView textView) {
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        int layoutGravity = getLayoutGravity();
        resetMeasuredView(textView);
        DXLayoutParamAttribute dXLayoutParamAttribute = this.beforeMeasureAttribute;
        dXLayoutParamAttribute.widthAttr = this.layoutWidth;
        dXLayoutParamAttribute.heightAttr = this.layoutHeight;
        dXLayoutParamAttribute.weightAttr = getWeight();
        DXLayoutParamAttribute dXLayoutParamAttribute2 = this.beforeMeasureAttribute;
        if (layoutGravity != dXLayoutParamAttribute2.oldGravity) {
            dXLayoutParamAttribute2.layoutGravityAttr = DXUtils.transformToNativeGravity(DXWidgetNode.getAbsoluteGravity(layoutGravity, getDirection()));
            this.beforeMeasureAttribute.oldGravity = layoutGravity;
        }
        DXLayout dXLayout = (DXLayout) this.parentWidget;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = dXLayout.generateLayoutParams(this.beforeMeasureAttribute);
        } else {
            layoutParamsGenerateLayoutParams = dXLayout.generateLayoutParams(this.beforeMeasureAttribute, layoutParams);
        }
        textView.setLayoutParams(layoutParamsGenerateLayoutParams);
    }

    public void resetMeasuredView(TextView textView) {
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            setNativeText(textView, this.text);
        }
        float textSize = textView.getTextSize();
        float f = this.textSize;
        if (textSize != f) {
            textView.setTextSize(0, f);
        }
        if (!TextUtils.isEmpty(getFont())) {
            setNativeTextFont(textView, getFont(), this.textStyle);
        } else {
            setNativeTextStyle(textView, this.textStyle);
        }
        setNativeMaxLines(textView, this.maxLine);
        setNativeEllipsize(textView, this.lineBreakMode);
        setNativeMaxWidth(textView, this.maxWidth);
        setNativeTextFlags(textView, this.textFlags);
        setNativeTextIncludeFontPadding(textView, isIncludeFontPadding_Android());
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            setNativeText(textView, this.text);
        }
    }

    public void setNativeTextStyle(TextView textView, int i) {
        if (DXConfigCenter.isUseTypefaceFinal()) {
            setTypefaceFinalNativeTextStyle(textView, i);
        } else {
            setDefaultFromStyleNativeTextStyle(textView, i);
        }
    }

    public void setDefaultFromStyleNativeTextStyle(TextView textView, int i) {
        textView.setTag(C19660R.id.dx_textview_font_tag, 0);
        textView.setTypeface(Typeface.defaultFromStyle(getFontStyle(i)));
    }

    public void setTypefaceFinalNativeTextStyle(TextView textView, int i) {
        textView.setTag(C19660R.id.dx_textview_font_tag, 1);
        textView.setTypeface(getFont(i));
    }

    public void setNativeTextFlags(TextView textView, int i) {
        if (i != textView.getPaintFlags()) {
            if (i == 0) {
                i = DEFAULT_FLAGS;
            }
            textView.getPaint().setFlags(i);
        }
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(TextView textView, int i, int i2) {
        if (!isAutoSize() || i2 <= 0 || i <= 0) {
            return;
        }
        try {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, 1, 0);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public void setNativeText(TextView textView, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            textView.setText("");
        } else {
            textView.setText(charSequence);
        }
    }

    public void setNativeMaxLines(TextView textView, int i) {
        if (i > 0) {
            textView.setMaxLines(i);
        } else {
            textView.setMaxLines(Integer.MAX_VALUE);
        }
    }

    public void setNativeMaxWidth(TextView textView, int i) {
        if (i > 0) {
            textView.setMaxWidth(i);
        } else {
            textView.setMaxWidth(Integer.MAX_VALUE);
        }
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
            Typeface customTypeface = FontUtil.getInstance().getCustomTypeface(str, getFontStyle(i));
            if (customTypeface != null) {
                textView.setTypeface(customTypeface);
                textView.setTag(C19660R.id.dx_textview_font_tag, 2);
            } else {
                setNativeTextStyle(textView, i);
            }
        } catch (Throwable th) {
            setNativeTextStyle(textView, i);
            DXExceptionUtil.printStack(th, false);
        }
    }

    public void setNativeTextIncludeFontPadding(TextView textView, boolean z) {
        if (DXConfigCenter.isEnableTextViewFontPadding()) {
            textView.setIncludeFontPadding(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Typeface getFont(int i) {
        Typeface typeface = Typeface.DEFAULT;
        if (i == 0) {
            return typeface;
        }
        if (i == 1) {
            return Typeface.DEFAULT_BOLD;
        }
        if (i != 2) {
            return i != 3 ? typeface : Typeface.defaultFromStyle(3);
        }
        return Typeface.defaultFromStyle(2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXTextViewWidgetNode) {
            DXTextViewWidgetNode dXTextViewWidgetNode = (DXTextViewWidgetNode) dXWidgetNode;
            this.textStyle = dXTextViewWidgetNode.textStyle;
            this.textGravity = dXTextViewWidgetNode.textGravity;
            this.maxLine = dXTextViewWidgetNode.maxLine;
            this.lineBreakMode = dXTextViewWidgetNode.lineBreakMode;
            this.maxWidth = dXTextViewWidgetNode.maxWidth;
            this.text = dXTextViewWidgetNode.text;
            this.textColor = dXTextViewWidgetNode.textColor;
            this.textSize = dXTextViewWidgetNode.textSize;
            this.textFlags = dXTextViewWidgetNode.textFlags;
            this.textViewUnCommonUseProperty = dXTextViewWidgetNode.textViewUnCommonUseProperty;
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
        if (j == 4822617398935994384L) {
            return 1;
        }
        if (j == DXHashConstant.DXTEXTVIEW_AUTOSIZE) {
            return 0;
        }
        if (j == DXHashConstant.DXTEXTVIEW_AUTOSIZEMAXTEXTSIZE) {
            return 32767;
        }
        if (j == DXHashConstant.DXTEXTVIEW_AUTOSIZEMINTEXTSIZE) {
            return 1;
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
        if (4822617398935994384L == j) {
            setEnableTextSizeStrategy(i != 0);
            return;
        }
        if (DXHashConstant.DXTEXTVIEW_AUTOSIZE == j) {
            setAutoSize(i != 0);
            return;
        }
        if (DXHashConstant.DXTEXTVIEW_AUTOSIZEMAXTEXTSIZE == j) {
            if (i > 0) {
                setAutoSizeMaxTextSize(i);
                return;
            } else {
                setAutoSizeMaxTextSize(32767);
                return;
            }
        }
        if (DXHashConstant.DXTEXTVIEW_AUTOSIZEMINTEXTSIZE == j) {
            if (i > 0) {
                setAutoSizeMinTextSize(i);
                return;
            } else {
                setAutoSizeMinTextSize(1);
                return;
            }
        }
        if (j == DXHashConstant.DXTEXTVIEW_INCLUDEFONTPADDING_ANDROID) {
            setIncludeFontPadding_Android(i != 0);
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public boolean isIncludeFontPadding_Android() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return true;
        }
        return dXTextViewUnCommonUseProperty.includeFontPadding_Android;
    }

    public void setIncludeFontPadding_Android(boolean z) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.includeFontPadding_Android = z;
    }

    public String getFont() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return "";
        }
        return dXTextViewUnCommonUseProperty.font;
    }

    public void setFont(String str) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.font = str;
    }

    public int isAutoSizeMinTextSize() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return 1;
        }
        return dXTextViewUnCommonUseProperty.autoSizeMinTextSize;
    }

    public void setAutoSizeMinTextSize(int i) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.autoSizeMinTextSize = i;
    }

    public int isAutoSizeMaxTextSize() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return 32767;
        }
        return dXTextViewUnCommonUseProperty.autoSizeMaxTextSize;
    }

    public void setAutoSizeMaxTextSize(int i) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.autoSizeMaxTextSize = i;
    }

    public boolean isAutoSize() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return false;
        }
        return dXTextViewUnCommonUseProperty.autoSize;
    }

    public void setAutoSize(boolean z) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.autoSize = z;
    }

    public boolean isEnableTextSizeStrategy() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            return true;
        }
        return dXTextViewUnCommonUseProperty.enableTextSizeStrategy;
    }

    public void setEnableTextSizeStrategy(boolean z) {
        setTextPropertyBeforeCheck();
        this.textViewUnCommonUseProperty.enableTextSizeStrategy = z;
    }

    public void setTextPropertyBeforeCheck() {
        DXTextViewUnCommonUseProperty dXTextViewUnCommonUseProperty = this.textViewUnCommonUseProperty;
        if (dXTextViewUnCommonUseProperty == null) {
            this.textViewUnCommonUseProperty = new DXTextViewUnCommonUseProperty();
            this.hasDeepCloneTextUnCommonUseProperty = true;
        } else {
            if (this.hasDeepCloneTextUnCommonUseProperty) {
                return;
            }
            this.textViewUnCommonUseProperty = dXTextViewUnCommonUseProperty.deepClone();
            this.hasDeepCloneTextUnCommonUseProperty = true;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (38178040921L == j) {
            this.text = str;
        } else if (j == 34149272427L) {
            setFont(str);
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeTextView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null || !(view instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) view;
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            setNativeText(textView, this.text);
        }
        textView.setTextColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
        textView.setTextSize(0, this.textSize);
        if (!TextUtils.isEmpty(getFont())) {
            setNativeTextFont(textView, getFont(), this.textStyle);
        } else {
            int i = this.textStyle;
            if (i != -1) {
                setNativeTextStyle(textView, i);
            }
        }
        setNativeMaxLines(textView, this.maxLine);
        setNativeTextGravity(textView, this.textGravity);
        int i2 = this.lineBreakMode;
        if (i2 != -1) {
            setNativeEllipsize(textView, i2);
        }
        int i3 = this.maxWidth;
        if (i3 != -1) {
            setNativeMaxWidth(textView, i3);
        }
        setNativeTextFlags(textView, this.textFlags);
        setAutoSizeTextTypeUniformWithConfiguration(textView, isAutoSizeMinTextSize(), isAutoSizeMaxTextSize());
        setNativeTextIncludeFontPadding(this.textViewUtilForMeasure, isIncludeFontPadding_Android());
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            setNativeText(textView, this.text);
        }
    }

    public void setNativeTextGravity(TextView textView, int i) {
        if (getDirection() == 1) {
            if (i == 0) {
                textView.setGravity(21);
                return;
            }
            if (i == 1) {
                textView.setGravity(17);
                return;
            } else if (i == 2) {
                textView.setGravity(19);
                return;
            } else {
                textView.setGravity(16);
                return;
            }
        }
        if (i == 0) {
            textView.setGravity(19);
            return;
        }
        if (i == 1) {
            textView.setGravity(17);
        } else if (i == 2) {
            textView.setGravity(21);
        } else {
            textView.setGravity(16);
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

    public void setNativeEllipsize(TextView textView, int i) {
        if (i == 0) {
            textView.setEllipsize(null);
            return;
        }
        if (i == 1) {
            textView.setEllipsize(TextUtils.TruncateAt.START);
        } else if (i == 2) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else {
            if (i != 3) {
                return;
            }
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public CharSequence getText() {
        return this.text;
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

    public int getTextGravity() {
        return this.textGravity;
    }

    public int getTextFlags() {
        return this.textFlags;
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

    public static void clearStaticField() {
        measuredTextViewHashMapThreadLocal = new ThreadLocal<>();
        DEFAULT_TEXT_SIZE = 0;
    }

    @SuppressLint({"WrongCall"})
    private void checkTextViewMeasure(final int i, final int i2, final int i3, final int i4) {
        if (DXConfigCenter.isTextviewFontUTSwitch()) {
            try {
                DXRunnableManager.runOnFontThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXTextViewWidgetNode.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            DXMeasuredTextView dXMeasuredTextView = new DXMeasuredTextView(DinamicXEngine.getApplicationContext());
                            DXTextViewWidgetNode.this.onBeforeMeasure(dXMeasuredTextView);
                            if (dXMeasuredTextView.getTag(C19660R.id.dx_textview_font_tag) == null) {
                                return;
                            }
                            int iIntValue = ((Integer) dXMeasuredTextView.getTag(C19660R.id.dx_textview_font_tag)).intValue();
                            if (iIntValue == 0) {
                                DXTextViewWidgetNode dXTextViewWidgetNode = DXTextViewWidgetNode.this;
                                dXMeasuredTextView.setTypeface(dXTextViewWidgetNode.getFont(dXTextViewWidgetNode.textStyle));
                                dXMeasuredTextView.onMeasure(i, i2);
                            } else if (iIntValue == 1) {
                                DXTextViewWidgetNode dXTextViewWidgetNode2 = DXTextViewWidgetNode.this;
                                dXMeasuredTextView.setTypeface(Typeface.defaultFromStyle(dXTextViewWidgetNode2.getFontStyle(dXTextViewWidgetNode2.textStyle)));
                                dXMeasuredTextView.onMeasure(i, i2);
                            }
                            int measuredWidthAndState = dXMeasuredTextView.getMeasuredWidthAndState();
                            int measuredHeightAndState = (TextUtils.isEmpty(DXTextViewWidgetNode.this.text) && DXTextViewWidgetNode.this.layoutHeight == -2) ? 0 : dXMeasuredTextView.getMeasuredHeightAndState();
                            if (measuredWidthAndState == i3 && measuredHeightAndState == i4) {
                                return;
                            }
                            DXAppMonitor.trackerError(DXTextViewWidgetNode.this.getDXRuntimeContext(), DXMonitorConstant.DX_TRXTVIEW_FONT, DXMonitorConstant.DX_TRXTVIEW_FONT_MEASURE_ERROR, DXError.DX_TEXTVIEW_FONT_MEASURE_ERROR, String.format("text view 宽高计算不一致[width=%s height=%s measuredWidth=%s measuredHeight=%s  manufacturer=%s romName=%s romverName=%s systemModel=%s brand=%s fontStyle=%s  useTypeface=%s]", Integer.valueOf(measuredWidthAndState), Integer.valueOf(measuredHeightAndState), Integer.valueOf(i3), Integer.valueOf(i4), OSUtils.getManufacturer(), OSUtils.getRomName(), OSUtils.getRomVersionName(), OSUtils.getSystemModel(), Build.BRAND, iIntValue + "", DXConfigCenter.isUseTypefaceFinal() + ""));
                        } catch (Throwable th) {
                            DXExceptionUtil.printStack(th);
                        }
                    }
                });
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXTextViewWidgetNode.class;
    }
}
