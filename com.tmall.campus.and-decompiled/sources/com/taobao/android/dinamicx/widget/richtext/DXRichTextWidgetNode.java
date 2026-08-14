package com.taobao.android.dinamicx.widget.richtext;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXElderCenter;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextLinkEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextPressEvent;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.richtext.DXNativeRichText;
import com.taobao.android.dinamicx.view.richtext.RichTextRender;
import com.taobao.android.dinamicx.view.richtext.node.ImageNode;
import com.taobao.android.dinamicx.view.richtext.node.RichText;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXRichTextWidgetNode extends DXLayout {
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    public static final long DXRICHTEXT_BASELINE = 1445754069157927243L;
    public static final int DXRICHTEXT_BASELINE_BOTTOM = 0;
    public static final int DXRICHTEXT_BASELINE_DESCENT = 3;
    public static final int DXRICHTEXT_BASELINE_MIDDLE = 1;
    public static final int DXRICHTEXT_BASELINE_TOP = 2;
    public static final long DXRICHTEXT_ENABLECUSTOMTRUNCATION = -7904255114002670305L;
    public static final long DXRICHTEXT_ENABLEELLIPSIZEENDFIX_ANDROID = -7798689015804333677L;
    public static final long DXRICHTEXT_ENABLELINEBREAKMODECHAR = -3815747705576429330L;
    public static final long DXRICHTEXT_ENABLETEXTSIZESTRATEGY = 4822617398935994384L;
    public static final long DXRICHTEXT_EXPANDED = 2355535793353806417L;
    public static final long DXRICHTEXT_EXPANDLINES = 8720999726396813958L;
    public static final long DXRICHTEXT_FIRSTLINEHEADINDENT = 4761283217210504855L;
    public static final long DXRICHTEXT_FIRSTLINEHEADINDENTAP = 2302980643468677162L;
    public static final long DXRICHTEXT_FONT = 34149272427L;
    public static final long DXRICHTEXT_FORCEORIGINAL = -6490331624039946159L;
    public static final long DXRICHTEXT_IGNOREUNTRUNCATEDTAP = 867831422994583882L;
    public static final long DXRICHTEXT_ISBOLD = 9423384817756195L;
    public static final long DXRICHTEXT_ISITALIC = 3527554185889034042L;
    public static final int DXRICHTEXT_LABEL_TRUNCATION_BE_REMOVED = 2;
    public static final int DXRICHTEXT_LABEL_TRUNCATION_COMPLETE_DISPLAY = 1;
    public static final int DXRICHTEXT_LABEL_TRUNCATION_NO_TRIGGER = 0;
    public static final long DXRICHTEXT_LINEBREAKMODE = 1650157837879951391L;
    public static final int DXRICHTEXT_LINEBREAKMODE_CHAR = 4;
    public static final int DXRICHTEXT_LINEBREAKMODE_END = 3;
    public static final int DXRICHTEXT_LINEBREAKMODE_MIDDLE = 2;
    public static final int DXRICHTEXT_LINEBREAKMODE_NONE = 0;
    public static final int DXRICHTEXT_LINEBREAKMODE_START = 1;
    public static final long DXRICHTEXT_LINEHEIGHT = 6086495633913771275L;
    public static final long DXRICHTEXT_LINESPACING = -2369181291898902408L;
    public static final long DXRICHTEXT_LINK = 35873943762L;
    public static final long DXRICHTEXT_MAXHEIGHT = -2628143228636041048L;
    public static final long DXRICHTEXT_MAXLINES = 4685059187929305417L;
    public static final long DXRICHTEXT_MAXWIDTH = 4685059378591825230L;
    public static final long DXRICHTEXT_ONLINK = 9859228430928305L;
    public static final long DXRICHTEXT_ONPRESS = 5176476879387311985L;
    public static final long DXRICHTEXT_PRESS = 19050239308914L;
    public static final long DXRICHTEXT_RICHTEXT = -3256835378505648333L;
    public static final long DXRICHTEXT_SHADOWCOLOR = -7272671779511765872L;
    public static final long DXRICHTEXT_SHADOWOFFSET = -946588628814454279L;
    public static final long DXRICHTEXT_SHADOWRADIUS = -946376925464026374L;
    public static final long DXRICHTEXT_SHRINKLINES = 5091055928078111125L;
    public static final long DXRICHTEXT_STRIKETHROUGHCOLOR = -5920401438808043356L;
    public static final long DXRICHTEXT_STRIKETHROUGHSTYLE = -5902081368050436426L;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_DOUBLE = 3;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_NONE = 0;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_SINGLE = 1;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_THICK = 2;
    public static final long DXRICHTEXT_TEXTCOLOR = 5737767606580872653L;
    public static final long DXRICHTEXT_TEXTGRAVITY = -1564827143683948874L;
    public static final int DXRICHTEXT_TEXTGRAVITY_CENTER = 1;
    public static final int DXRICHTEXT_TEXTGRAVITY_LEFT = 0;
    public static final int DXRICHTEXT_TEXTGRAVITY_RIGHT = 2;
    public static final long DXRICHTEXT_TEXTSIZE = 6751005219504497256L;
    public static final long DXRICHTEXT_UNDERLINECOLOR = 2436253123551448787L;
    public static final long DXRICHTEXT_UNDERLINESTYLE = 2437398193491227877L;
    public static final int DXRICHTEXT_UNDERLINESTYLE_DOUBLE = 3;
    public static final int DXRICHTEXT_UNDERLINESTYLE_NONE = 0;
    public static final int DXRICHTEXT_UNDERLINESTYLE_SINGLE = 1;
    public static final int DXRICHTEXT_UNDERLINESTYLE_THICK = 2;
    public static final long DXRICHTEXT_WORDKERN = 7645877425838446932L;
    public static final CharSequence ELLIPSIS_TEXT = "…";
    private static short MASK_enableEllipsizeEndFix_Android = 64;
    private static short MASK_enableLineBreakModeChar = 32;
    private static short MASK_enableTextSizeStrategy = 4;
    private static short MASK_forceOriginal = 16;
    private static short MASK_ignoreUntruncatedTap = 8;
    private static short MASK_isBold = 1;
    private static short MASK_isItalic = 2;
    short boolFlag;
    private int expandLines;
    private boolean expanded;
    private int lineBreakMode;
    private String press;
    private RichTextRender richTextRender;
    RichTextStyle richTextStyle;
    private int shrinkLines;
    private int textGravity;
    private int textSize;
    private int baseline = 0;
    boolean hasDeepCloneRichTextStyle = false;
    private int labelTruncation = 0;
    private Integer textColor = -16777216;

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public boolean isDisableFlatten() {
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 50;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXRichTextWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXRichTextWidgetNode();
    }

    public DXRichTextWidgetNode() {
        this.lineBreakMode = 0;
        this.textGravity = 0;
        if (DEFAULT_TEXT_SIZE == 0 && DinamicXEngine.getApplicationContext() != null) {
            DEFAULT_TEXT_SIZE = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        setBoolFlag(MASK_enableTextSizeStrategy);
        setBoolFlag(MASK_forceOriginal);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXRichTextWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXRichTextWidgetNode dXRichTextWidgetNode = (DXRichTextWidgetNode) dXWidgetNode;
        this.richTextStyle = dXRichTextWidgetNode.richTextStyle;
        this.baseline = dXRichTextWidgetNode.baseline;
        this.lineBreakMode = dXRichTextWidgetNode.lineBreakMode;
        this.press = dXRichTextWidgetNode.press;
        this.textColor = dXRichTextWidgetNode.textColor;
        this.textGravity = dXRichTextWidgetNode.textGravity;
        this.textSize = dXRichTextWidgetNode.textSize;
        this.expanded = dXRichTextWidgetNode.expanded;
        this.expandLines = dXRichTextWidgetNode.expandLines;
        this.shrinkLines = dXRichTextWidgetNode.shrinkLines;
        this.richTextRender = dXRichTextWidgetNode.richTextRender;
        this.boolFlag = dXRichTextWidgetNode.boolFlag;
        this.labelTruncation = dXRichTextWidgetNode.labelTruncation;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeRichText dXNativeRichText = new DXNativeRichText(context);
        DXAppMonitor.setApmViewInvalid(dXNativeRichText);
        return dXNativeRichText;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view instanceof DXNativeRichText) {
            DXNativeRichText dXNativeRichText = (DXNativeRichText) view;
            dXNativeRichText.setRichTextRender(this.richTextRender);
            bindChildEvent();
            DXAppMonitor.setApmViewValid(dXNativeRichText);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        if (j == 9859228430928305L && !TextUtils.isEmpty(getLink())) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    DXRichTextWidgetNode.this.onLink();
                }
            });
            return;
        }
        if (j != 5176476879387311985L || TextUtils.isEmpty(this.press)) {
            if (j == DXHashConstant.DX_VIEWEVENT_ONTAP) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        DXRichTextWidgetNode.this.onTap();
                    }
                });
            } else if (j == DXHashConstant.DX_VIEWEVENT_ONLONGTAP) {
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode.6
                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view2) {
                        DXRichTextWidgetNode.this.onLongTap();
                        return true;
                    }
                });
            } else {
                super.onBindEvent(context, view, j);
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode$1 */
    public class ViewOnClickListenerC199781 implements View.OnClickListener {
        public ViewOnClickListenerC199781() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DXRichTextWidgetNode.this.onLink();
            DXRichTextWidgetNode.this.onTap();
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode$3 */
    public class ViewOnLongClickListenerC199803 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC199803() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            DXRichTextWidgetNode.this.onLongPress();
            DXRichTextWidgetNode.this.onLongTap();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode$5 */
    public class ViewOnClickListenerC199825 implements View.OnClickListener {
        public ViewOnClickListenerC199825() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DXRichTextWidgetNode.this.onLink();
            DXRichTextWidgetNode.this.onTap();
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.richtext.DXRichTextWidgetNode$7 */
    public class ViewOnLongClickListenerC199847 implements View.OnLongClickListener {
        public ViewOnLongClickListenerC199847() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            DXRichTextWidgetNode.this.onLongPress();
            DXRichTextWidgetNode.this.onLongTap();
            return true;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndParser() {
        DXEngineConfig config;
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        List<DXWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
        boolean zIsEnableTextSizeStrategy = isEnableTextSizeStrategy();
        for (int i = 0; i < flattenSpanWidgetNodes.size(); i++) {
            DXWidgetNode dXWidgetNode = flattenSpanWidgetNodes.get(i);
            if (dXWidgetNode.getVisibility() != 2 && (dXWidgetNode instanceof DXTextSpanWidgetNode)) {
                DXTextSpanWidgetNode dXTextSpanWidgetNode = (DXTextSpanWidgetNode) dXWidgetNode;
                if (zIsEnableTextSizeStrategy && dXTextSpanWidgetNode.isEnableTextSizeStrategy() && dXTextSpanWidgetNode.getTextSize() > 0) {
                    dXTextSpanWidgetNode.setTextSize((int) DXElderCenter.adjustedConvertTextSize(dXRuntimeContext, dXTextSpanWidgetNode.getTextSize()));
                }
                dXTextSpanWidgetNode.setEnableTextSizeStrategy(zIsEnableTextSizeStrategy && dXTextSpanWidgetNode.isEnableTextSizeStrategy());
            }
        }
        if (!zIsEnableTextSizeStrategy || dXRuntimeContext == null || (config = dXRuntimeContext.getEngineContext().getConfig()) == null || !config.isEnableTextSizeStrategy()) {
            return;
        }
        this.textSize = (int) DXElderCenter.adjustedConvertTextSize(dXRuntimeContext, this.textSize);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        refreshRender();
        RichTextRender.MeasureResult measureResultMeasure = this.richTextRender.measure(i, i2);
        this.labelTruncation = this.richTextRender.getLabelStatus();
        if (measureResultMeasure == null) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(measureResultMeasure.getWidth(), measureResultMeasure.getHeight());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (j == -946588628814454279L) {
            setShadowOffset(jSONArray);
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == 34149272427L) {
            setFont(str);
            return;
        }
        if (j == 35873943762L) {
            setLink(str);
        } else if (j == 19050239308914L) {
            this.press = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (j == DXRICHTEXT_FIRSTLINEHEADINDENT) {
            setFirstLineHeadIndent(d);
            return;
        }
        if (j == 6086495633913771275L) {
            setLineHeight(d);
            return;
        }
        if (j == -2369181291898902408L) {
            setLineSpacing(d);
            return;
        }
        if (j == -946376925464026374L) {
            setShadowRadius(d);
        } else if (j == DXRICHTEXT_WORDKERN) {
            setWordKern(d);
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXRICHTEXT_BASELINE) {
            this.baseline = i;
            return;
        }
        if (j == DXRICHTEXT_EXPANDLINES) {
            this.expandLines = i;
            return;
        }
        if (j == DXRICHTEXT_EXPANDED) {
            this.expanded = i != 0;
            return;
        }
        if (j == DXRICHTEXT_SHRINKLINES) {
            this.shrinkLines = i;
            return;
        }
        if (j == 9423384817756195L) {
            setBold(i != 0);
            return;
        }
        if (j == 3527554185889034042L) {
            setItalic(i != 0);
            return;
        }
        if (j == 1650157837879951391L) {
            this.lineBreakMode = i;
            return;
        }
        if (j == DXRICHTEXT_MAXHEIGHT) {
            setMaxHeight(i);
            return;
        }
        if (j == 4685059378591825230L) {
            setMaxWidth(i);
            return;
        }
        if (j == -7272671779511765872L) {
            setShadowColor(i);
            return;
        }
        if (j == -5920401438808043356L) {
            setStrikethroughColor(i);
            return;
        }
        if (j == -5902081368050436426L) {
            setStrikethroughStyle(i);
            return;
        }
        if (j == 5737767606580872653L) {
            this.textColor = Integer.valueOf(i);
            return;
        }
        if (j == -1564827143683948874L) {
            this.textGravity = i;
            return;
        }
        if (j == 6751005219504497256L) {
            this.textSize = i;
            return;
        }
        if (j == 2436253123551448787L) {
            setUnderlineColor(Integer.valueOf(i));
            return;
        }
        if (j == 2437398193491227877L) {
            setUnderlineStyle(i);
            return;
        }
        if (j == 4822617398935994384L) {
            setEnableTextSizeStrategy(i != 0);
            return;
        }
        if (j == DXRICHTEXT_IGNOREUNTRUNCATEDTAP) {
            setIgnoreUntruncatedTap(i != 0);
            return;
        }
        if (j == -6490331624039946159L) {
            setForceOriginal(i != 0);
            return;
        }
        if (j == DXRICHTEXT_FIRSTLINEHEADINDENTAP) {
            setFirstLineHeadIndentAP(i);
            return;
        }
        if (j == DXRICHTEXT_ENABLELINEBREAKMODECHAR) {
            setEnableLineBreakModeChar(i != 0);
        } else if (j == -7798689015804333677L) {
            setEnableEllipsizeEndFix_Android(i != 0);
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public double getDefaultValueForDoubleAttr(long j) {
        if (j == 6086495633913771275L || j == -2369181291898902408L) {
            return -1.0d;
        }
        return super.getDefaultValueForDoubleAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXRICHTEXT_BASELINE || j == DXRICHTEXT_ENABLECUSTOMTRUNCATION || j == 1650157837879951391L || j == -5902081368050436426L || j == 2437398193491227877L) {
            return 0;
        }
        if (j == 5737767606580872653L) {
            return -16777216;
        }
        if (j == 4822617398935994384L) {
            return 1;
        }
        if (j == 6751005219504497256L) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j == -6490331624039946159L) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    private void refreshRender() {
        RichTextRender richTextRender = new RichTextRender();
        this.richTextRender = richTextRender;
        int i = this.expanded ? this.expandLines : this.shrinkLines;
        if (i <= 0) {
            i = Integer.MAX_VALUE;
        }
        richTextRender.setBorderColor(getBorderColor());
        this.richTextRender.setBorderWidth(Math.max(getBorderWidth(), 0));
        this.richTextRender.setContext(getDXRuntimeContext().getContext());
        this.richTextRender.setCornerRadius(getCornerRadius());
        this.richTextRender.setFirstLineHeadIndent(getFirstLineHeadIndentAP() > 0 ? getFirstLineHeadIndentAP() : (int) getFirstLineHeadIndent());
        this.richTextRender.setFont(getFont());
        this.richTextRender.setIsBold(isBold());
        this.richTextRender.setIsItalic(isItalic());
        this.richTextRender.setLayoutDirection(getDirection());
        this.richTextRender.setLetterSpacing((float) getWordKern());
        this.richTextRender.setLineBreakMode(getResolvedLineBreakMode());
        this.richTextRender.setMaxLines(i);
        this.richTextRender.setMaxWidth(getMaxWidth());
        this.richTextRender.setMaxHeight(getMaxHeight());
        this.richTextRender.setUnderlineColor(getUnderlineColor());
        this.richTextRender.setUnderlineStyle(getNativeUnderlineStyle());
        this.richTextRender.setStrikeThroughColor(getStrikethroughColor());
        this.richTextRender.setStrikeThroughStyle(getNativeStrikethroughStyle());
        this.richTextRender.setPaddingLeft(getPaddingLeft());
        this.richTextRender.setPaddingRight(getPaddingRight());
        this.richTextRender.setPaddingBottom(getPaddingBottom());
        this.richTextRender.setPaddingTop(getPaddingTop());
        this.richTextRender.setTextGravity(getNativeTextGravity());
        this.richTextRender.setBaseLine(getNativeBaseLine());
        this.richTextRender.setLineHeight((float) getLineHeight());
        this.richTextRender.setLineSpacing((float) getLineSpacing());
        this.richTextRender.setEnableEllipsizeEndFix(isEnableEllipsizeEndFix_Android());
        int i2 = this.textSize;
        if (i2 > 0) {
            this.richTextRender.setTextSize(i2);
        }
        Integer num = this.textColor;
        if (num != null) {
            this.richTextRender.setTextColor(tryFetchDarkModeColor("textColor", 0, num.intValue()));
        }
        JSONArray shadowOffset = getShadowOffset();
        if (shadowOffset != null) {
            if (shadowOffset.size() >= 1) {
                this.richTextRender.setShadowOffsetX(shadowOffset.getFloat(0).floatValue());
            }
            if (shadowOffset.size() >= 2) {
                this.richTextRender.setShadowOffsetY(shadowOffset.getFloat(1).floatValue());
            }
        }
        this.richTextRender.setLabelStatus(this.labelTruncation);
        this.richTextRender.setExpanded(this.expanded);
        this.richTextRender.setShrinkLines(this.shrinkLines);
        this.richTextRender.setShadowRadius((float) getShadowRadius());
        this.richTextRender.setShadowColor(getShadowColor());
        this.richTextRender.setText(generateRichText());
    }

    private RichText generateRichText() {
        DXImageSpanWidgetNode dXImageSpanWidgetNode;
        ImageNode imageNodeGenerateImageNode;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        List<DXWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
        for (int i = 0; i < flattenSpanWidgetNodes.size(); i++) {
            DXWidgetNode dXWidgetNode = flattenSpanWidgetNodes.get(i);
            if (dXWidgetNode.getVisibility() != 2) {
                if (dXWidgetNode instanceof DXTextSpanWidgetNode) {
                    DXTextSpanWidgetNode dXTextSpanWidgetNode = (DXTextSpanWidgetNode) dXWidgetNode;
                    TextNode textNodeGenerateRichTextNode = dXTextSpanWidgetNode.generateRichTextNode();
                    if (textNodeGenerateRichTextNode != null) {
                        if (dXTextSpanWidgetNode.isTruncated()) {
                            if (!this.expanded) {
                                RichText richText = new RichText();
                                richText.add(textNodeGenerateRichTextNode);
                                this.richTextRender.setEllipsisText(richText.renderText());
                                this.lineBreakMode = 3;
                                this.richTextRender.setLineBreakMode(3);
                            }
                        } else {
                            if (dXTextSpanWidgetNode.getTruncateStrategy() == 1 && this.lineBreakMode == 3 && !this.richTextRender.getHasLabel()) {
                                this.richTextRender.setHasLabel(true);
                                RichText richText2 = new RichText();
                                richText2.addAll(arrayList);
                                this.richTextRender.setNoLabelRichText(richText2);
                            }
                            arrayList.add(textNodeGenerateRichTextNode);
                        }
                        sb.append(textNodeGenerateRichTextNode.getText());
                    }
                } else if ((dXWidgetNode instanceof DXImageSpanWidgetNode) && (imageNodeGenerateImageNode = (dXImageSpanWidgetNode = (DXImageSpanWidgetNode) dXWidgetNode).generateImageNode(true, isForceOriginal())) != null) {
                    if (dXImageSpanWidgetNode.isTruncated()) {
                        if (!this.expanded) {
                            RichText richText3 = new RichText();
                            richText3.add(imageNodeGenerateImageNode);
                            this.richTextRender.setEllipsisText(richText3.renderText());
                            this.lineBreakMode = 3;
                            this.richTextRender.setLineBreakMode(3);
                        }
                    } else {
                        arrayList.add(imageNodeGenerateImageNode);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        RichText richText4 = new RichText();
        richText4.addAll(arrayList);
        if (getAccessibilityText() == null) {
            setAccessibilityText(sb.toString());
        }
        return richText4;
    }

    @NonNull
    private List<DXWidgetNode> getFlattenSpanWidgetNodes(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> children;
        ArrayList arrayList = new ArrayList();
        if (dXWidgetNode != null && (children = dXWidgetNode.getChildren()) != null && !children.isEmpty()) {
            for (DXWidgetNode dXWidgetNode2 : children) {
                if (dXWidgetNode2.getVisibility() != 2) {
                    if (dXWidgetNode2 instanceof DXGroupSpanWidgetNode) {
                        arrayList.addAll(getFlattenSpanWidgetNodes(dXWidgetNode2));
                    } else {
                        arrayList.add(dXWidgetNode2);
                    }
                }
            }
        }
        return arrayList;
    }

    private void bindChildEvent() {
        if (DXConfigCenter.isRichTextBindChildEvent()) {
            try {
                List<DXWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
                if (flattenSpanWidgetNodes.isEmpty()) {
                    return;
                }
                for (int i = 0; i < flattenSpanWidgetNodes.size(); i++) {
                    DXWidgetNode dXWidgetNode = flattenSpanWidgetNodes.get(i);
                    if (((dXWidgetNode instanceof DXTextSpanWidgetNode) || (dXWidgetNode instanceof DXImageSpanWidgetNode)) && DXConfigCenter.isEnableWidgetViewCreateNull(dXWidgetNode)) {
                        DXWidgetNode referenceNode = !dXWidgetNode.isFlatten() ? dXWidgetNode.getReferenceNode() : dXWidgetNode;
                        if (referenceNode != null) {
                            referenceNode.bindEvent(dXWidgetNode.getDXRuntimeContext().getContext());
                        }
                    }
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
    }

    private int getNativeBaseLine() {
        int i = this.baseline;
        if (i == 0) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        return i == 3 ? 3 : 0;
    }

    private int getNativeUnderlineStyle() {
        int underlineStyle = getUnderlineStyle();
        if (underlineStyle == 1) {
            return 1;
        }
        if (underlineStyle == 3) {
            return 3;
        }
        return underlineStyle == 2 ? 2 : 0;
    }

    private int getNativeStrikethroughStyle() {
        int strikethroughStyle = getStrikethroughStyle();
        if (strikethroughStyle == 1) {
            return 1;
        }
        if (strikethroughStyle == 3) {
            return 3;
        }
        return strikethroughStyle == 2 ? 2 : 0;
    }

    private int getNativeTextGravity() {
        int i = this.textGravity;
        if (i == 1) {
            return 1;
        }
        return i == 2 ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTap() {
        if (!isIgnoreUntruncatedTap() || this.richTextRender.isApplyCustomEllipsis()) {
            postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLink() {
        DXRichTextLinkEvent dXRichTextLinkEvent = new DXRichTextLinkEvent(9859228430928305L);
        dXRichTextLinkEvent.setLink(getLink());
        postEvent(dXRichTextLinkEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLongTap() {
        postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONLONGTAP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLongPress() {
        DXRichTextPressEvent dXRichTextPressEvent = new DXRichTextPressEvent(5176476879387311985L);
        dXRichTextPressEvent.setData(this.press);
        postEvent(dXRichTextPressEvent);
    }

    public int getBaseline() {
        return this.baseline;
    }

    public void setBaseline(int i) {
        this.baseline = i;
    }

    public double getFirstLineHeadIndent() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0.0d;
        }
        return richTextStyle.firstLineHeadIndent;
    }

    public void setFirstLineHeadIndent(double d) {
        setRichStyleBeforeCheck();
        this.richTextStyle.firstLineHeadIndent = d;
    }

    public String getFont() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return null;
        }
        return richTextStyle.font;
    }

    public void setFont(String str) {
        setRichStyleBeforeCheck();
        this.richTextStyle.font = str;
    }

    public boolean isBold() {
        short s = this.boolFlag;
        short s2 = MASK_isBold;
        return (s & s2) == s2;
    }

    public void setBold(boolean z) {
        if (z) {
            this.boolFlag = (short) (this.boolFlag | MASK_isBold);
        } else {
            this.boolFlag = (short) (this.boolFlag & (~MASK_isBold));
        }
    }

    public boolean isItalic() {
        short s = this.boolFlag;
        short s2 = MASK_isItalic;
        return (s & s2) == s2;
    }

    public void setItalic(boolean z) {
        if (z) {
            this.boolFlag = (short) (this.boolFlag | MASK_isItalic);
        } else {
            this.boolFlag = (short) (this.boolFlag & (~MASK_isItalic));
        }
    }

    public int getLineBreakMode() {
        return this.lineBreakMode;
    }

    public void setLineBreakMode(int i) {
        this.lineBreakMode = i;
    }

    public double getLineHeight() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return -1.0d;
        }
        return richTextStyle.lineHeight;
    }

    public void setLineHeight(double d) {
        setRichStyleBeforeCheck();
        this.richTextStyle.lineHeight = d;
    }

    public double getLineSpacing() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return -1.0d;
        }
        return richTextStyle.lineSpacing;
    }

    public void setLineSpacing(double d) {
        setRichStyleBeforeCheck();
        this.richTextStyle.lineSpacing = d;
    }

    public String getLink() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return null;
        }
        return richTextStyle.link;
    }

    public void setLink(String str) {
        setRichStyleBeforeCheck();
        this.richTextStyle.link = str;
    }

    public int getMaxHeight() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return Integer.MAX_VALUE;
        }
        return richTextStyle.maxHeight;
    }

    public void setMaxHeight(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.maxHeight = i;
    }

    public int getMaxWidth() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return Integer.MAX_VALUE;
        }
        return richTextStyle.maxWidth;
    }

    public void setMaxWidth(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.maxWidth = i;
    }

    public String getPress() {
        return this.press;
    }

    public void setPress(String str) {
        this.press = str;
    }

    public int getFirstLineHeadIndentAP() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0;
        }
        return richTextStyle.firstLineHeadIndentAP;
    }

    public void setFirstLineHeadIndentAP(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.firstLineHeadIndentAP = i;
    }

    public int getShadowColor() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0;
        }
        return richTextStyle.shadowColor;
    }

    public void setShadowColor(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.shadowColor = i;
    }

    public JSONArray getShadowOffset() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return null;
        }
        return richTextStyle.shadowOffset;
    }

    public void setShadowOffset(JSONArray jSONArray) {
        setRichStyleBeforeCheck();
        this.richTextStyle.shadowOffset = jSONArray;
    }

    public void setRichStyleBeforeCheck() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            this.richTextStyle = new RichTextStyle();
            this.hasDeepCloneRichTextStyle = true;
        } else {
            if (this.hasDeepCloneRichTextStyle) {
                return;
            }
            this.richTextStyle = richTextStyle.deepClone();
            this.hasDeepCloneRichTextStyle = true;
        }
    }

    public double getShadowRadius() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0.0d;
        }
        return richTextStyle.shadowRadius;
    }

    public void setShadowRadius(double d) {
        setRichStyleBeforeCheck();
        this.richTextStyle.shadowRadius = d;
    }

    public int getStrikethroughColor() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0;
        }
        return richTextStyle.strikethroughColor;
    }

    public void setStrikethroughColor(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.strikethroughColor = i;
    }

    public int getStrikethroughStyle() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0;
        }
        return richTextStyle.strikethroughStyle;
    }

    public void setStrikethroughStyle(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.strikethroughStyle = i;
    }

    public Integer getTextColor() {
        return this.textColor;
    }

    public void setTextColor(Integer num) {
        this.textColor = num;
    }

    public int getTextGravity() {
        return this.textGravity;
    }

    public void setTextGravity(int i) {
        this.textGravity = i;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public Integer getUnderlineColor() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return null;
        }
        return richTextStyle.underlineColor;
    }

    public void setUnderlineColor(Integer num) {
        setRichStyleBeforeCheck();
        this.richTextStyle.underlineColor = num;
    }

    public int getUnderlineStyle() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0;
        }
        return richTextStyle.underlineStyle;
    }

    public void setUnderlineStyle(int i) {
        setRichStyleBeforeCheck();
        this.richTextStyle.underlineStyle = i;
    }

    public double getWordKern() {
        RichTextStyle richTextStyle = this.richTextStyle;
        if (richTextStyle == null) {
            return 0.0d;
        }
        return richTextStyle.wordKern;
    }

    public void setWordKern(double d) {
        setRichStyleBeforeCheck();
        this.richTextStyle.wordKern = d;
    }

    public RichTextRender getRichTextRender() {
        return this.richTextRender;
    }

    public void setRichTextRender(RichTextRender richTextRender) {
        this.richTextRender = richTextRender;
    }

    public int getCalculatedLineCount() {
        RichTextRender richTextRender = this.richTextRender;
        if (richTextRender == null) {
            return 0;
        }
        return richTextRender.getCalculatedLineCount();
    }

    public boolean setExpanded(boolean z) {
        int i = this.shrinkLines;
        boolean z2 = (z || i != getCalculatedLineCount()) ? i != this.expandLines : false;
        if (z2) {
            this.expanded = z;
        }
        return z2;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public int getExpandLines() {
        return this.expandLines;
    }

    public void setExpandLines(int i) {
        this.expandLines = i;
    }

    public int getShrinkLines() {
        return this.shrinkLines;
    }

    public void setShrinkLines(int i) {
        this.shrinkLines = i;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXRichTextWidgetNode.class;
    }

    public int getResolvedLineBreakMode() {
        if (isEnableLineBreakModeChar() || this.lineBreakMode != 4) {
            return this.lineBreakMode;
        }
        return 0;
    }

    public boolean isEnableTextSizeStrategy() {
        return getBoolFlags(MASK_enableTextSizeStrategy);
    }

    public void setEnableTextSizeStrategy(boolean z) {
        if (z) {
            setBoolFlag(MASK_enableTextSizeStrategy);
        } else {
            unsetBoolFlag(MASK_enableTextSizeStrategy);
        }
    }

    public boolean isIgnoreUntruncatedTap() {
        return getBoolFlags(MASK_ignoreUntruncatedTap);
    }

    public void setIgnoreUntruncatedTap(boolean z) {
        if (z) {
            setBoolFlag(MASK_ignoreUntruncatedTap);
        } else {
            unsetBoolFlag(MASK_ignoreUntruncatedTap);
        }
    }

    public boolean isForceOriginal() {
        return getBoolFlags(MASK_forceOriginal);
    }

    public void setForceOriginal(boolean z) {
        if (z) {
            setBoolFlag(MASK_forceOriginal);
        } else {
            unsetBoolFlag(MASK_forceOriginal);
        }
    }

    public boolean isEnableLineBreakModeChar() {
        return getBoolFlags(MASK_enableLineBreakModeChar);
    }

    public void setEnableLineBreakModeChar(boolean z) {
        if (z) {
            setBoolFlag(MASK_enableLineBreakModeChar);
        } else {
            unsetBoolFlag(MASK_enableLineBreakModeChar);
        }
    }

    public boolean isEnableEllipsizeEndFix_Android() {
        return getBoolFlags(MASK_enableEllipsizeEndFix_Android);
    }

    public void setEnableEllipsizeEndFix_Android(boolean z) {
        if (z) {
            setBoolFlag(MASK_enableEllipsizeEndFix_Android);
        } else {
            unsetBoolFlag(MASK_enableEllipsizeEndFix_Android);
        }
    }

    public int getLabelTruncation() {
        return this.labelTruncation;
    }

    public void setBoolFlag(short s) {
        this.boolFlag = (short) (s | this.boolFlag);
    }

    public void unsetBoolFlag(short s) {
        this.boolFlag = (short) ((~s) & this.boolFlag);
    }

    public boolean getBoolFlags(int i) {
        return (this.boolFlag & i) == i;
    }

    public class RichTextStyle {
        double firstLineHeadIndent;
        int firstLineHeadIndentAP;
        String font;
        String link;
        int shadowColor;
        JSONArray shadowOffset;
        double shadowRadius;
        int strikethroughColor;
        Integer underlineColor;
        double wordKern;
        double lineHeight = -1.0d;
        double lineSpacing = -1.0d;
        int maxHeight = Integer.MAX_VALUE;
        int maxWidth = Integer.MAX_VALUE;
        int strikethroughStyle = 0;
        int underlineStyle = 0;

        public RichTextStyle() {
        }

        public RichTextStyle deepClone() {
            RichTextStyle richTextStyle = DXRichTextWidgetNode.this.new RichTextStyle();
            richTextStyle.firstLineHeadIndent = this.firstLineHeadIndent;
            richTextStyle.firstLineHeadIndentAP = this.firstLineHeadIndentAP;
            richTextStyle.font = this.font;
            richTextStyle.lineHeight = this.lineHeight;
            richTextStyle.lineSpacing = this.lineSpacing;
            richTextStyle.link = this.link;
            richTextStyle.maxHeight = this.maxHeight;
            richTextStyle.maxWidth = this.maxWidth;
            richTextStyle.shadowColor = this.shadowColor;
            richTextStyle.shadowOffset = this.shadowOffset;
            richTextStyle.shadowRadius = this.shadowRadius;
            richTextStyle.strikethroughColor = this.strikethroughColor;
            richTextStyle.strikethroughStyle = this.strikethroughStyle;
            richTextStyle.underlineColor = this.underlineColor;
            richTextStyle.underlineStyle = this.underlineStyle;
            richTextStyle.wordKern = this.wordKern;
            return richTextStyle;
        }
    }
}
