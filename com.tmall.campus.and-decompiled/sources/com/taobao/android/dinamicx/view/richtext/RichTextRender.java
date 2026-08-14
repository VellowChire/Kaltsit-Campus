package com.taobao.android.dinamicx.view.richtext;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.view.richtext.node.ImageNode;
import com.taobao.android.dinamicx.view.richtext.node.RichText;
import com.taobao.android.dinamicx.view.richtext.node.RichTextNode;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.view.richtext.span.VerticalCenterSpan;
import com.taobao.android.dinamicx.view.richtext.span.VerticalDescentSpan;
import com.taobao.android.dinamicx.view.richtext.span.VerticalTopSpan;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class RichTextRender {
    public static final CharSequence DEFAULT_ELLIPSIS_TEXT = "…";
    private boolean enableEllipsizeEndFix;
    private boolean expanded;
    private Layout.Alignment mAlignment;
    private List<BorderDrawer> mBackgroundAndBorderDrawers;
    private int mBaseLine;
    private int mBeforeEllipsizeLineCount;
    private Paint mBgPaint;
    private Context mContext;
    private int mCornerRadius;
    private TextUtils.TruncateAt mEllipsize;
    private int mFirstLineHeadIndent;
    private String mFont;
    private Layout mLayout;
    private int mLayoutDirection;
    private float mLetterSpacing;
    private int mLineBreakMode;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private int mRealPaddingBottom;
    private int mRealPaddingTop;
    private RichText mRichText;
    private float mShadowOffsetX;
    private float mShadowOffsetY;
    private float mShadowRadius;
    private CharSequence mShowText;
    private int mStrikeThroughColor;
    private int mStrikeThroughStyle;
    private CharSequence mText;
    private int mTextGravity;
    private TextPaint mTextPaint;
    private float mTranslateX;
    private float mTranslateY;
    private Integer mUnderlineColor;
    private int mUnderlineStyle;
    private RichText noLabelRichText;
    private int shrinkLines;
    private float mLineSpacing = -1.0f;
    private int mTextSize = 32;
    private int mTextColor = -16777216;
    private boolean mIsBold = false;
    private boolean mIsItalic = false;
    private int mBackgroundColor = 0;
    private int mBorderColor = 0;
    private int mBorderWidth = 0;
    private int mShadowColor = 0;
    private int mMaxWidth = Integer.MAX_VALUE;
    private int mMaxHeight = Integer.MAX_VALUE;
    private int mMaxLines = 1;
    private float mLineHeight = -1.0f;
    private CharSequence mEllipsisText = DEFAULT_ELLIPSIS_TEXT;
    private float mRealSpacing = 0.0f;
    private boolean mIncludePad = true;
    private boolean mNeedEllipsis = false;
    private boolean hasLabel = false;
    private int LabelStatus = 0;
    private int mCalculatedLineCount = 0;

    public static class DXRichTextBaseLine {
        public static final int BOTTOM = 0;
        public static final int CENTER = 1;
        public static final int DESCENT = 3;
        public static final int TOP = 2;
    }

    public static class DXRichTextGravity {
        public static final int CENTER = 1;
        public static final int LEFT = 0;
        public static final int RIGHT = 2;
    }

    public static class DXRichTextLabelStatus {
        public static final int DXRICHTEXT_LABEL_TRUNCATION_BE_REMOVED = 2;
        public static final int DXRICHTEXT_LABEL_TRUNCATION_COMPLETE_DISPLAY = 1;
        public static final int DXRICHTEXT_LABEL_TRUNCATION_NO_TRIGGER = 0;
    }

    public static class DXRichTextLineBreakMode {
        public static final int ELLIPSIZE_CHAR = 4;
        public static final int ELLIPSIZE_END = 3;
        public static final int ELLIPSIZE_MIDDLE = 2;
        public static final int ELLIPSIZE_NONE = 0;
        public static final int ELLIPSIZE_START = 1;
    }

    public static class DXStrikeThroughStyle {
        public static final int DOUBLE = 3;
        public static final int NONE = 0;
        public static final int SINGLE = 1;
        public static final int THICK = 2;
    }

    public static class DXUnderLineStyle {
        public static final int DOUBLE = 3;
        public static final int NONE = 0;
        public static final int SINGLE = 1;
        public static final int THICK = 2;
    }

    private boolean isHasEmoji(char c) {
        return c >= 9728 && c <= 10239;
    }

    public MeasureResult measure(int i, int i2) {
        int size;
        RichText richText;
        RichText richText2;
        initText();
        CharSequence charSequenceValueOf = this.mText;
        int iMin = 0;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            size = View.MeasureSpec.getSize(i);
        } else {
            size = View.MeasureSpec.getSize(i);
            if (charSequenceValueOf != null) {
                size = Math.min(Math.min(((int) Math.ceil(Layout.getDesiredWidth(charSequenceValueOf, 0, charSequenceValueOf.length(), this.mTextPaint))) + getPaddingLeft() + getPaddingRight() + (this.mBorderWidth * 2), size), this.mMaxWidth);
            }
        }
        if (size != 0 && this.mLineBreakMode == 4 && !TextUtils.isEmpty(charSequenceValueOf)) {
            handleTextEllipsisByChar(size, charSequenceValueOf);
        } else if (size != 0 && !TextUtils.isEmpty(charSequenceValueOf)) {
            int paddingLeft = ((size - getPaddingLeft()) - getPaddingRight()) - (this.mBorderWidth * 2);
            boolean z = (this.mShowText == null || this.mRichText.renderText().equals(charSequenceValueOf)) ? false : true;
            Layout layout = this.mLayout;
            if (layout != null) {
                if (layout.getWidth() > paddingLeft || z || this.mNeedEllipsis) {
                    this.mLayout = makeNewLayout(paddingLeft, charSequenceValueOf, true);
                    this.mNeedEllipsis = false;
                } else if (this.mLayout.getWidth() < paddingLeft) {
                    this.mLayout.increaseWidthTo(size);
                }
            } else {
                this.mLayout = makeNewLayout(paddingLeft, charSequenceValueOf, true);
            }
            this.mCalculatedLineCount = this.mLayout.getLineCount();
            if (this.mLayout.getLineCount() > this.mMaxLines || (this.expanded && this.mLayout.getLineCount() > this.shrinkLines)) {
                if (this.hasLabel && (richText = this.noLabelRichText) != null) {
                    int length = richText.originText().length();
                    setLabelStatus(2);
                    if ((this.expanded && this.mLayout.getLineCount() > this.shrinkLines) || this.mLayout.getLineEnd(this.mMaxLines - 1) >= length) {
                        charSequenceValueOf = this.mText.subSequence(0, length);
                        this.mLayout = makeNewLayout(paddingLeft, charSequenceValueOf, false);
                    }
                }
                if (this.mLayout.getLineCount() > this.mMaxLines) {
                    charSequenceValueOf = SpannableStringBuilder.valueOf(calculateEllipsisCharSequence(charSequenceValueOf));
                    this.mLayout = makeNewLayout(paddingLeft, charSequenceValueOf, false);
                }
            } else {
                CharSequence charSequence = this.mShowText;
                if (charSequence != null) {
                    charSequenceValueOf = charSequence;
                }
                if (this.hasLabel && (richText2 = this.noLabelRichText) != null) {
                    if (this.mLayout.getLineForOffset(richText2.originText().length()) != this.mLayout.getLineForOffset(this.mRichText.originText().length())) {
                        charSequenceValueOf = this.mText.subSequence(0, this.noLabelRichText.originText().length());
                        this.mLayout = makeNewLayout(paddingLeft, charSequenceValueOf, false);
                        setLabelStatus(2);
                    } else {
                        setLabelStatus(1);
                    }
                }
            }
        }
        if (this.mLayout == null || charSequenceValueOf == null) {
            return new MeasureResult(size, 0);
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            iMin = size2;
        } else if (!TextUtils.isEmpty(charSequenceValueOf)) {
            iMin = Math.min(Math.min(this.mLayout.getHeight() + this.mRealPaddingBottom + this.mRealPaddingTop + (this.mBorderWidth * 2), size2), this.mMaxHeight);
        }
        this.mTranslateY = calculateTranslateY(iMin, mode);
        CharSequence charSequenceApplyVerticalBaseline = applyVerticalBaseline(charSequenceValueOf, size);
        if (charSequenceApplyVerticalBaseline != null) {
            charSequenceValueOf = charSequenceApplyVerticalBaseline;
        }
        this.mShowText = charSequenceValueOf;
        return new MeasureResult(size, iMin);
    }

    private void handleTextEllipsisByChar(int i, CharSequence charSequence) {
        float fMeasureText = this.mTextPaint.measureText(DEFAULT_ELLIPSIS_TEXT.toString());
        int paddingLeft = ((i - getPaddingLeft()) - getPaddingRight()) - (this.mBorderWidth * 2);
        float f = paddingLeft;
        float f2 = fMeasureText + f;
        int i2 = 0;
        final int[] iArr = {0};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i3 = 0;
        int i4 = 0;
        int length = 0;
        while (true) {
            if (i3 >= this.mMaxLines) {
                break;
            }
            int i5 = i3 + 1;
            iArr[0] = 0;
            final CharSequence charSequenceSubSequence = charSequence.subSequence(length, charSequence.length());
            Spanned spanned = (Spanned) TextUtils.ellipsize(charSequenceSubSequence, this.mTextPaint, f2, TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.taobao.android.dinamicx.view.richtext.RichTextRender.1
                @Override // android.text.TextUtils.EllipsizeCallback
                public void ellipsized(int i6, int i7) {
                    if (i6 == i7 && i6 == 0) {
                        iArr[0] = charSequenceSubSequence.length();
                    } else {
                        iArr[0] = i6;
                    }
                }
            }).subSequence(0, iArr[0]);
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) spanned.toString());
            copySpansFrom(spanned, 0, spanned.length(), Object.class, spannableStringBuilder, length2);
            spannableStringBuilder.append((CharSequence) "\n");
            length += spanned.length();
            if (length == charSequence.length()) {
                i4 = length2;
                break;
            } else {
                i3 = i5;
                i4 = length2;
            }
        }
        SpannableStringBuilder spannableStringBuilderDelete = spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        float desiredWidth = Layout.getDesiredWidth(spannableStringBuilderDelete, i4, spannableStringBuilderDelete.length(), this.mTextPaint);
        while (desiredWidth > f) {
            i2++;
            desiredWidth = Layout.getDesiredWidth(spannableStringBuilderDelete, i4, spannableStringBuilderDelete.length() - i2, this.mTextPaint);
        }
        if (i2 > 0) {
            spannableStringBuilderDelete = spannableStringBuilderDelete.delete(spannableStringBuilderDelete.length() - i2, spannableStringBuilderDelete.length());
        }
        this.mLayout = makeNewLayout(paddingLeft, spannableStringBuilderDelete, true);
    }

    private CharSequence calculateEllipsisCharSequence(CharSequence charSequence) {
        int i;
        float fMeasureText;
        int i2;
        int i3;
        boolean z;
        int i4;
        int lineEnd = this.mLayout.getLineEnd(this.mMaxLines - 1);
        try {
            TextUtils.TruncateAt truncateAt = this.mEllipsize;
            if (truncateAt != null) {
                try {
                    if (truncateAt == TextUtils.TruncateAt.END && charSequence.length() != 1) {
                        CharSequence charSequence2 = this.mEllipsisText;
                        if (charSequence2 instanceof Spannable) {
                            fMeasureText = Layout.getDesiredWidth(charSequence2, 0, charSequence2.length(), this.mTextPaint);
                        } else {
                            fMeasureText = this.mTextPaint.measureText(charSequence2, 0, charSequence2.length());
                        }
                        float width = this.mLayout.getWidth() - fMeasureText;
                        int lineStart = this.mLayout.getLineStart(this.mMaxLines - 1);
                        Iterator<RichTextNode> itDescendingIterator = this.mRichText.descendingIterator();
                        int length = this.mRichText.originText().length();
                        TextPaint textPaint = new TextPaint();
                        textPaint.setLetterSpacing(this.mTextPaint.getLetterSpacing());
                        float fMin = Math.min(Math.max(0.0f, this.mLayout.getLineWidth(this.mMaxLines - 1)), this.mLayout.getWidth());
                        TextNode textNode = null;
                        int length2 = 0;
                        while (itDescendingIterator.hasNext()) {
                            RichTextNode next = itDescendingIterator.next();
                            int iMax = Math.max(length - next.getText().length(), lineStart);
                            if (length > lineEnd) {
                                int lineForOffset = this.mLayout.getLineForOffset(length);
                                int lineForOffset2 = this.mLayout.getLineForOffset(length - next.getText().length());
                                if (lineForOffset > this.mMaxLines - 1 && itDescendingIterator.hasNext() && lineForOffset2 > this.mMaxLines - 1) {
                                    length -= next.getText().length();
                                } else if (!(next instanceof ImageNode)) {
                                    i3 = lineEnd;
                                }
                            } else {
                                i3 = length;
                            }
                            if (iMax < lineStart) {
                                break;
                            }
                            if (next instanceof TextNode) {
                                textNode = (TextNode) next;
                                textPaint.setTextSize(textNode.getTextSize() == 0 ? this.mTextSize : textNode.getTextSize());
                                int i5 = i3 - 1;
                                boolean z2 = charSequence.charAt(i5) == ' ';
                                while (true) {
                                    if (i5 < iMax) {
                                        i2 = lineStart;
                                        break;
                                    }
                                    i2 = lineStart;
                                    if (charSequence.charAt(i5) != ' ' || !z2) {
                                        break;
                                    }
                                    i5--;
                                    lineStart = i2;
                                }
                                int i6 = i5 + 1;
                                if (isEnableEllipsizeEndFix()) {
                                    i5++;
                                }
                                float fMeasureText2 = fMin;
                                while (true) {
                                    if (i5 < iMax) {
                                        z = false;
                                        break;
                                    }
                                    fMeasureText2 = fMin - textPaint.measureText(charSequence, i5, i6);
                                    if (fMeasureText2 < width) {
                                        if (!isHasEmoji(charSequence.charAt(i5)) && i5 - 1 >= iMax && isHasEmoji(charSequence.subSequence(i4, i5 + 1).toString())) {
                                            i5--;
                                        }
                                        length2 = i5;
                                        z = true;
                                    } else {
                                        i5--;
                                    }
                                }
                                if (z) {
                                    break;
                                }
                                fMin = fMeasureText2;
                                length -= next.getText().length();
                                lineStart = i2;
                            } else {
                                i2 = lineStart;
                                if (next instanceof ImageNode) {
                                    ImageNode imageNode = (ImageNode) next;
                                    fMin -= imageNode.getWidth();
                                    if (fMin < width) {
                                        length2 = i3 - imageNode.getText().length();
                                        break;
                                    }
                                }
                                length -= next.getText().length();
                                lineStart = i2;
                            }
                        }
                        i2 = lineStart;
                        int i7 = length2 == 0 ? i2 : length2;
                        CharSequence charSequence3 = this.mEllipsisText;
                        if (!(charSequence3 instanceof Spannable) && textNode != null && textNode.getTextColor() != null) {
                            SpannableString spannableString = new SpannableString(charSequence3);
                            spannableString.setSpan(new ForegroundColorSpan(textNode.getTextColor().intValue()), 0, charSequence3.length(), 33);
                            charSequence3 = spannableString;
                        }
                        return TextUtils.concat(charSequence.subSequence(0, i7), charSequence3);
                    }
                    i = 0;
                    try {
                        return charSequence.subSequence(0, lineEnd);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
            } else {
                i = 0;
                return charSequence.subSequence(0, lineEnd);
            }
        } catch (Exception e3) {
            e = e3;
            i = 0;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, lineEnd);
        e.printStackTrace();
        return charSequenceSubSequence;
    }

    public static void copySpansFrom(Spanned spanned, int i, int i2, Class cls, Spannable spannable, int i3) {
        if (cls == null) {
            cls = Object.class;
        }
        Object[] spans = spanned.getSpans(i, i2, cls);
        for (int i4 = 0; i4 < spans.length; i4++) {
            int spanStart = spanned.getSpanStart(spans[i4]);
            int spanEnd = spanned.getSpanEnd(spans[i4]);
            int spanFlags = spanned.getSpanFlags(spans[i4]);
            if (spanStart < i) {
                spanStart = i;
            }
            if (spanEnd > i2) {
                spanEnd = i2;
            }
            int spanStart2 = spannable.getSpanStart(spans[i4]);
            int spanEnd2 = spannable.getSpanEnd(spans[i4]);
            int iMin = (spanStart - i) + i3;
            int iMax = (spanEnd - i) + i3;
            if (spanStart2 >= 0) {
                iMin = Math.min(spanStart2, iMin);
            }
            if (spanEnd2 >= 0) {
                iMax = Math.max(spanEnd2, iMax);
            }
            spannable.setSpan(spans[i4], iMin, iMax, spanFlags);
        }
    }

    public void draw(Canvas canvas) {
        this.mTranslateX = getPaddingLeft();
        canvas.save();
        float f = this.mTranslateX;
        int i = this.mBorderWidth;
        canvas.translate(f + i, this.mTranslateY + this.mRealPaddingTop + i);
        Layout layout = this.mLayout;
        if (layout != null) {
            layout.draw(canvas);
        }
        canvas.restore();
    }

    public int getTextIndex(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        Layout layout = this.mLayout;
        if (layout == null) {
            return -1;
        }
        int i3 = i - this.mPaddingLeft;
        int lineForVertical = layout.getLineForVertical(i2 - this.mRealPaddingTop);
        int offsetForHorizontal = this.mLayout.getOffsetForHorizontal(lineForVertical, i3);
        int i4 = this.mLayout.getPrimaryHorizontal(offsetForHorizontal) < f ? offsetForHorizontal + 1 : offsetForHorizontal - 1;
        int lineStart = this.mLayout.getLineStart(lineForVertical);
        int lineEnd = this.mLayout.getLineEnd(lineForVertical);
        return i4 < lineStart ? lineStart : i4 > lineEnd ? lineEnd : i4;
    }

    @Nullable
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        CharSequence charSequence;
        Layout layout;
        if (this.mRichText == null) {
            return null;
        }
        if ((this.mEllipsisText instanceof Spannable) && (charSequence = this.mShowText) != null && this.mLineBreakMode == 3) {
            int length = charSequence.length() - this.mEllipsisText.length();
            int length2 = this.mShowText.length();
            if (i >= length && i2 <= length2 && (layout = this.mLayout) != null && this.mCalculatedLineCount > layout.getLineCount()) {
                CharSequence charSequence2 = this.mEllipsisText;
                return (T[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), cls);
            }
        }
        CharSequence charSequenceRenderText = this.mRichText.renderText();
        if (charSequenceRenderText instanceof Spannable) {
            return (T[]) ((Spannable) charSequenceRenderText).getSpans(i, i2, cls);
        }
        return null;
    }

    private void initText() {
        Context applicationContext;
        int i;
        RichText richText = this.mRichText;
        if (richText != null) {
            CharSequence charSequenceRenderText = richText.renderText();
            if (!charSequenceRenderText.equals(this.mText)) {
                this.mText = charSequenceRenderText;
            }
        }
        if (this.mText == null) {
            return;
        }
        if (this.mTextPaint == null) {
            this.mTextPaint = new TextPaint();
        }
        if (this.mBgPaint == null) {
            this.mBgPaint = new Paint();
        }
        this.mTextPaint.setAntiAlias(true);
        int i2 = this.mTextSize;
        if (i2 >= 0) {
            this.mTextPaint.setTextSize(i2);
        }
        this.mTextPaint.setColor(this.mTextColor);
        this.mTextPaint.setTypeface(getTypeface());
        this.mEllipsize = getEllipsize(this.mLineBreakMode);
        this.mAlignment = getAlignment(this.mTextGravity);
        TextPaint textPaint = this.mTextPaint;
        textPaint.bgColor = this.mBackgroundColor;
        float f = this.mShadowRadius;
        if (f != 0.0f && (i = this.mShadowColor) != 0) {
            textPaint.setShadowLayer(f, this.mShadowOffsetX, this.mShadowOffsetY, i);
        }
        if (this.mLetterSpacing >= 0.0f && (applicationContext = DinamicXEngine.getApplicationContext()) != null) {
            TextPaint textPaint2 = this.mTextPaint;
            textPaint2.setLetterSpacing(this.mLetterSpacing / DXScreenTool.px2sp(applicationContext, textPaint2.getTextSize()));
        }
        if (this.mFirstLineHeadIndent > 0) {
            SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(this.mText);
            spannableStringBuilderValueOf.setSpan(new LeadingMarginSpan.Standard(this.mFirstLineHeadIndent, 0), 0, spannableStringBuilderValueOf.length(), 33);
            this.mText = spannableStringBuilderValueOf;
        }
        if (this.mUnderlineStyle == 1) {
            this.mTextPaint.setUnderlineText(true);
        }
        if (this.mStrikeThroughStyle == 1) {
            this.mTextPaint.setStrikeThruText(true);
        }
    }

    private Typeface getTypeface() {
        if (this.mFont != null) {
            return Typeface.createFromAsset(getContext().getAssets(), this.mFont);
        }
        boolean z = this.mIsBold;
        if (z && this.mIsItalic) {
            return Typeface.defaultFromStyle(3);
        }
        if (z) {
            return Typeface.defaultFromStyle(1);
        }
        if (this.mIsItalic) {
            return Typeface.defaultFromStyle(2);
        }
        return Typeface.defaultFromStyle(0);
    }

    private TextUtils.TruncateAt getEllipsize(int i) {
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

    @RequiresApi(api = 17)
    public Layout.Alignment getAlignment(int i) {
        if (getLayoutDirection() == 1) {
            if (i == 1) {
                return Layout.Alignment.ALIGN_CENTER;
            }
            if (i == 2) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i == 2) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private Layout makeNewLayout(int i, CharSequence charSequence, boolean z) {
        int i2 = i < 0 ? 0 : i;
        boolean z2 = this.mLineSpacing >= 0.0f;
        float f = this.mTextSize;
        float fDescent = this.mTextPaint.descent() - this.mTextPaint.ascent();
        boolean z3 = this.mLineHeight >= fDescent;
        this.mRealPaddingTop = getPaddingTop();
        this.mRealPaddingBottom = getPaddingBottom();
        if (z) {
            if (z2 && !z3) {
                float f2 = this.mLineSpacing - (fDescent - f);
                this.mRealSpacing = f2;
                this.mRealSpacing = Math.max(f2, 0.0f);
                this.mIncludePad = false;
            }
            if (z3) {
                float f3 = fDescent - f;
                float f4 = this.mLineHeight;
                int i3 = (int) (((f4 - fDescent) - f3) / 2.0f);
                int i4 = (int) (((f4 - fDescent) + f3) / 2.0f);
                int iMax = Math.max(i3, 0);
                int iMax2 = Math.max(i4, 0);
                this.mRealPaddingTop = getPaddingTop() + iMax;
                this.mRealPaddingBottom = getPaddingBottom() + iMax2;
                if (z2) {
                    this.mRealSpacing = iMax + iMax2 + this.mLineSpacing;
                } else {
                    this.mRealSpacing = iMax + iMax2;
                }
                this.mIncludePad = false;
            }
        }
        return new StaticLayout(charSequence, this.mTextPaint, i2, this.mAlignment, 1.0f, this.mRealSpacing, this.mIncludePad);
    }

    private CharSequence applyVerticalBaseline(CharSequence charSequence, int i) {
        int spacingAdd;
        boolean z = this.mBaseLine == 0;
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
        boolean z2 = spannableStringBuilderValueOf.length() < this.mText.length() && this.mEllipsize == TextUtils.TruncateAt.END;
        int length = spannableStringBuilderValueOf.length() - (z2 ? this.mEllipsisText.length() : 0);
        int i2 = 0;
        int length2 = 0;
        while (true) {
            int i3 = 3;
            int i4 = 33;
            if (i2 >= this.mRichText.size()) {
                break;
            }
            int lineForOffset = this.mLayout.getLineForOffset(length2);
            RichTextNode richTextNode = this.mRichText.get(i2);
            if ((richTextNode instanceof TextNode) && !z) {
                if (length2 >= length) {
                    break;
                }
                int iMin = Math.min(richTextNode.getText().length() + length2, length);
                int lineForOffset2 = this.mLayout.getLineForOffset(iMin - 1);
                int i5 = lineForOffset;
                while (i5 <= lineForOffset2) {
                    if (this.mBaseLine == i3) {
                        spannableStringBuilderValueOf.setSpan(new VerticalDescentSpan(), Math.max(length2, this.mLayout.getLineStart(i5)), Math.min(iMin, this.mLayout.getLineEnd(i5)), i4);
                    } else {
                        int lineTop = this.mLayout.getLineTop(i5) - this.mLayout.getLineBaseline(i5);
                        int lineBottom = this.mLayout.getLineBottom(i5) - this.mLayout.getLineBaseline(i5);
                        if (i5 == this.mLayout.getLineCount() - 1) {
                            lineBottom = (int) (lineBottom + this.mLayout.getSpacingAdd());
                        }
                        spannableStringBuilderValueOf.setSpan(this.mBaseLine == 1 ? new VerticalCenterSpan(lineTop, lineBottom, ((int) this.mLayout.getSpacingAdd()) / 2) : new VerticalTopSpan(lineTop, lineBottom), Math.max(length2, this.mLayout.getLineStart(i5)), Math.min(iMin, this.mLayout.getLineEnd(i5)), 33);
                    }
                    i5++;
                    i3 = 3;
                    i4 = 33;
                }
            }
            if (richTextNode instanceof ImageNode) {
                ImageNode imageNode = (ImageNode) richTextNode;
                int lineBottom2 = this.mLayout.getLineBottom(lineForOffset) - this.mLayout.getLineTop(lineForOffset);
                if (this.mBaseLine == 1) {
                    int height = ((lineBottom2 - imageNode.getHeight()) >> 1) + ((int) (this.mLayout.getSpacingAdd() / 2.0f));
                    spacingAdd = lineForOffset == this.mLayout.getLineCount() - 1 ? (int) (height - (this.mLayout.getSpacingAdd() / 2.0f)) : height;
                } else {
                    spacingAdd = 0;
                }
                if (this.mBaseLine == 2) {
                    spacingAdd = lineBottom2 - imageNode.getHeight();
                }
                int i6 = this.mBaseLine;
                if (i6 == 0 || i6 == 3) {
                    spacingAdd = (int) this.mLayout.getSpacingAdd();
                }
                imageNode.setAppendTransY(-spacingAdd);
            }
            length2 += richTextNode.getText().length();
            i2++;
        }
        if (z2 && !z) {
            if (this.mBaseLine == 3) {
                spannableStringBuilderValueOf.setSpan(new VerticalDescentSpan(), Math.max(spannableStringBuilderValueOf.length() - this.mEllipsisText.length(), 0), spannableStringBuilderValueOf.length(), 33);
            } else {
                int lineCount = this.mLayout.getLineCount() - 1;
                int lineTop2 = this.mLayout.getLineTop(lineCount) - this.mLayout.getLineBaseline(lineCount);
                int lineBottom3 = (this.mLayout.getLineBottom(lineCount) - this.mLayout.getLineBaseline(lineCount)) + ((int) this.mLayout.getSpacingAdd());
                spannableStringBuilderValueOf.setSpan(this.mBaseLine == 1 ? new VerticalCenterSpan(lineTop2, lineBottom3, ((int) this.mLayout.getSpacingAdd()) / 2) : new VerticalTopSpan(lineTop2, lineBottom3), Math.max(spannableStringBuilderValueOf.length() - this.mEllipsisText.length(), 0), spannableStringBuilderValueOf.length(), 33);
            }
        }
        if (charSequence instanceof SpannableStringBuilder) {
            return null;
        }
        this.mLayout = makeNewLayout(((i - getPaddingLeft()) - getPaddingRight()) - (this.mBorderWidth * 2), spannableStringBuilderValueOf, false);
        return spannableStringBuilderValueOf;
    }

    private float calculateTranslateY(int i, int i2) {
        Layout layout = this.mLayout;
        int height = layout != null ? layout.getHeight() : 0;
        int i3 = ((i - this.mRealPaddingTop) - this.mRealPaddingBottom) - (this.mBorderWidth * 2);
        if (height <= 0 || i3 <= 0 || height >= i3 || i2 != 1073741824) {
            return 0.0f;
        }
        return (i3 - height) >> 1;
    }

    private boolean isHasEmoji(String str) {
        return Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]").matcher(str).find();
    }

    public class BorderDrawer {
        private RectF mBounds;
        private int mColor;
        private float mRadiusX;
        private float mRadiusY;
        private float mStokeWidth;
        private Paint.Style mStyle;

        public BorderDrawer(RectF rectF, int i, float f, float f2, Paint.Style style, float f3) {
            this.mColor = i;
            this.mBounds = rectF;
            this.mRadiusX = f;
            this.mRadiusY = f2;
            this.mStyle = style;
            this.mStokeWidth = f3;
        }

        public void draw(Canvas canvas) {
            RichTextRender.this.mBgPaint.setColor(this.mColor);
            RichTextRender.this.mBgPaint.setStyle(this.mStyle);
            RichTextRender.this.mBgPaint.setStrokeWidth(this.mStokeWidth);
            canvas.drawRoundRect(this.mBounds, this.mRadiusX, this.mRadiusY, RichTextRender.this.mBgPaint);
        }
    }

    public void setLayout(Layout layout) {
        this.mLayout = layout;
    }

    public Layout getLayout() {
        return this.mLayout;
    }

    public void setTranslateX(float f) {
        this.mTranslateX = f;
    }

    public float getTranslateX() {
        return this.mTranslateX;
    }

    public void setTranslateY(float f) {
        this.mTranslateY = f;
    }

    public float getTranslateY() {
        return this.mTranslateY;
    }

    public int getBeforeEllipsizeLineCount() {
        return this.mBeforeEllipsizeLineCount;
    }

    public void setText(RichText richText) {
        this.mText = null;
        this.mRichText = richText;
    }

    public static class MeasureResult {
        private int mHeight;
        private int mWidth;

        public MeasureResult(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getHeight() {
            return this.mHeight;
        }
    }

    public CharSequence getText() {
        return this.mText;
    }

    public RichText getRichText() {
        return this.mRichText;
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public void setIsBold(boolean z) {
        this.mIsBold = z;
    }

    public boolean isBold() {
        return this.mIsBold;
    }

    public void setIsItalic(boolean z) {
        this.mIsItalic = z;
    }

    public boolean isItalic() {
        return this.mIsItalic;
    }

    public void setFont(String str) {
        this.mFont = str;
    }

    public String getFont() {
        return this.mFont;
    }

    public void setTextBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public int getTextBackgroundColor() {
        return this.mBackgroundColor;
    }

    public void setBorderColor(int i) {
        this.mBorderColor = i;
    }

    public int getBorderColor() {
        return this.mBorderColor;
    }

    public void setBorderWidth(int i) {
        this.mBorderWidth = Math.max(i, 0);
    }

    public int getBorderWidth() {
        return this.mBorderWidth;
    }

    public void setCornerRadius(int i) {
        this.mCornerRadius = i;
    }

    public int getCornerRadius() {
        return this.mCornerRadius;
    }

    public void setUnderlineStyle(int i) {
        this.mUnderlineStyle = i;
    }

    public int getUnderlineStyle() {
        return this.mUnderlineStyle;
    }

    public void setUnderlineColor(Integer num) {
        this.mUnderlineColor = num;
    }

    public int getUnderlineColor() {
        return this.mUnderlineColor.intValue();
    }

    public void setStrikeThroughStyle(int i) {
        this.mStrikeThroughStyle = i;
    }

    public int getStrikeThroughStyle() {
        return this.mStrikeThroughStyle;
    }

    public void setStrikeThroughColor(int i) {
        this.mStrikeThroughColor = i;
    }

    public int getStrikeThroughColor() {
        return this.mStrikeThroughColor;
    }

    public void setShadowColor(int i) {
        this.mShadowColor = i;
    }

    public int getShadowColor() {
        return this.mShadowColor;
    }

    public void setShadowOffsetX(float f) {
        this.mShadowOffsetX = f;
    }

    public float getShadowOffsetX() {
        return this.mShadowOffsetX;
    }

    public void setShadowOffsetY(float f) {
        this.mShadowOffsetY = f;
    }

    public float getShadowOffsetY() {
        return this.mShadowOffsetY;
    }

    public void setShadowRadius(float f) {
        this.mShadowRadius = f;
    }

    public float getShadowRadius() {
        return this.mShadowRadius;
    }

    public void setMaxWidth(int i) {
        this.mMaxWidth = i;
        this.mNeedEllipsis = true;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public void setMaxHeight(int i) {
        this.mMaxHeight = i;
        this.mNeedEllipsis = true;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public void setMaxLines(int i) {
        this.mMaxLines = i;
        this.mNeedEllipsis = true;
    }

    public int getMaxLines() {
        return this.mMaxLines;
    }

    public void setLineBreakMode(int i) {
        this.mLineBreakMode = i;
    }

    public int getLineBreakMode() {
        return this.mLineBreakMode;
    }

    public void setFirstLineHeadIndent(int i) {
        this.mFirstLineHeadIndent = i;
    }

    public int getFirstLineHeadIndent() {
        return this.mFirstLineHeadIndent;
    }

    public void setTextGravity(int i) {
        this.mTextGravity = i;
    }

    public int getTextGravity() {
        return this.mTextGravity;
    }

    public void setBaseLine(int i) {
        this.mBaseLine = i;
    }

    public int getBaseLine() {
        return this.mBaseLine;
    }

    public void setLineHeight(float f) {
        this.mLineHeight = f;
    }

    public float getLineHeight() {
        return this.mLineHeight;
    }

    public void setLetterSpacing(float f) {
        this.mLetterSpacing = f;
        this.mNeedEllipsis = true;
    }

    public float getLetterSpacing() {
        return this.mLetterSpacing;
    }

    public void setEllipsisText(CharSequence charSequence) {
        this.mEllipsisText = charSequence;
        this.mNeedEllipsis = true;
    }

    public TextUtils.TruncateAt getEllipsize() {
        return this.mEllipsize;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public void setPaddingLeft(int i) {
        this.mPaddingLeft = i;
        this.mNeedEllipsis = true;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public void setPaddingRight(int i) {
        this.mPaddingRight = i;
        this.mNeedEllipsis = true;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public void setPaddingTop(int i) {
        this.mPaddingTop = i;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public void setPaddingBottom(int i) {
        this.mPaddingBottom = i;
    }

    public int getLayoutDirection() {
        return this.mLayoutDirection;
    }

    public void setLayoutDirection(int i) {
        this.mLayoutDirection = i;
    }

    public void setLineSpacing(float f) {
        this.mLineSpacing = f;
    }

    public float getLineSpacing() {
        return this.mLineSpacing;
    }

    public int getCalculatedLineCount() {
        return this.mCalculatedLineCount;
    }

    public boolean isApplyCustomEllipsis() {
        Layout layout;
        return (this.mEllipsisText.equals(DEFAULT_ELLIPSIS_TEXT) || (layout = this.mLayout) == null || this.mCalculatedLineCount <= layout.getLineCount()) ? false : true;
    }

    public void setEnableEllipsizeEndFix(boolean z) {
        this.enableEllipsizeEndFix = z;
    }

    public boolean isEnableEllipsizeEndFix() {
        return this.enableEllipsizeEndFix;
    }

    public boolean getHasLabel() {
        return this.hasLabel;
    }

    public void setHasLabel(boolean z) {
        this.hasLabel = z;
    }

    public int getLabelStatus() {
        return this.LabelStatus;
    }

    public void setLabelStatus(int i) {
        this.LabelStatus = i;
    }

    public void setNoLabelRichText(RichText richText) {
        this.noLabelRichText = richText;
    }

    public void setExpanded(boolean z) {
        this.expanded = z;
    }

    public void setShrinkLines(int i) {
        this.shrinkLines = i;
    }
}
