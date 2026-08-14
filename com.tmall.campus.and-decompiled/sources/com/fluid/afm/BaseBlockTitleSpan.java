package com.fluid.afm;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import android.widget.Toast;
import com.fluid.afm.p832ui.MarkDownPreviewActivity;
import com.fluid.afm.span.CodeLanguageSpan;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.ext.tables.C24597R;
import io.noties.markwon.utils.SpanUtils;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BaseBlockTitleSpan implements LeadingMarginSpan {
    protected static final String TAG = "BaseBlockTitleSpan";
    protected Drawable copyIcon;
    protected Drawable magnifyIcon;
    protected final int parentHeight;
    protected int tableIndex;
    protected final int textSize;
    protected final Rect rect = new Rect();
    protected String blockTitle = "";
    protected final HashMap<Rect, CodeSpanModel> copyRectMap = new HashMap<>();

    public enum ClickRectType {
        TYPE_COPY,
        TYPE_MAGNIFY
    }

    public void applyBorderStyle(Paint paint) {
    }

    public boolean drawBorder() {
        return false;
    }

    public boolean drawLine() {
        return true;
    }

    public int getBackgroundRadius() {
        return 24;
    }

    public int getBorderColor() {
        return -2893599;
    }

    public int getBorderWidth() {
        return 3;
    }

    public int getHeaderTextLeftPadding() {
        return 0;
    }

    public int getIconRightMargin() {
        return 0;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }

    public int getTextColor() {
        return -15527618;
    }

    public boolean handleClickEvent(View view, Spanned spanned, int i, int i2) {
        return false;
    }

    public BaseBlockTitleSpan(Context context, int i, int i2) {
        this.parentHeight = i;
        this.textSize = i2;
    }

    public BaseBlockTitleSpan(Context context, int i, int i2, int i3) {
        this.parentHeight = i;
        this.textSize = i2;
        this.tableIndex = i3;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (SpanUtils.isSelfStart(i6, charSequence, this)) {
            int iSave = canvas.save();
            try {
                float strokeWidth = paint.getStrokeWidth();
                int color = paint.getColor();
                Paint.Style style = paint.getStyle();
                float textSize = paint.getTextSize();
                drawBackground(canvas, paint, i3, layout.getWidth());
                drawBorder(canvas, paint, i3, layout.getWidth());
                drawHeaderText(canvas, paint, charSequence, i6, i3, i);
                drawCopyIcon(canvas, paint, i6, i7, i3, layout.getWidth(), this.magnifyIcon != null);
                drawMagnifyIcon(canvas, paint, i6, i7, i3, layout.getWidth());
                paint.setStrokeWidth(strokeWidth);
                paint.setColor(color);
                paint.setStyle(style);
                paint.setTextSize(textSize);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private void drawBorder(Canvas canvas, Paint paint, int i, int i2) {
        if (drawBorder()) {
            applyBorderStyle(paint);
            int iSave = canvas.save();
            float backgroundRadius = getBackgroundRadius();
            canvas.clipRect(0, 0, i2, i + this.rect.height());
            if (paint.getStrokeWidth() > 0.0f && paint.getStrokeWidth() <= 1.0f) {
                paint.setStrokeWidth(2.0f);
            }
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            Rect rect = this.rect;
            canvas.drawRoundRect(rect.left + strokeWidth, rect.top + strokeWidth, rect.right - strokeWidth, rect.bottom + backgroundRadius + paint.getStrokeWidth(), backgroundRadius, backgroundRadius, paint);
            canvas.restoreToCount(iSave);
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(1.0f);
        }
    }

    public int getBackgroundColor() {
        return Color.parseColor("#E7E7EC");
    }

    public void drawBackground(Canvas canvas, Paint paint, int i, int i2) {
        float f = this.parentHeight + i;
        float f2 = i2 + 0.0f;
        paint.setAlpha(1);
        paint.setStyle(Paint.Style.FILL);
        this.rect.set(0, i, (int) f2, (int) f);
        paint.setColor(getBackgroundColor());
        Rect rect = this.rect;
        drawRectWithTopRound(canvas, paint, rect.left, rect.top, rect.right, rect.bottom, getBackgroundRadius());
        if (drawLine()) {
            paint.setStrokeWidth(getBorderWidth());
            paint.setColor(getBorderColor());
            canvas.drawLine(0.0f, f, f2, f, paint);
        }
    }

    private void drawHeaderText(Canvas canvas, Paint paint, CharSequence charSequence, int i, int i2, int i3) {
        this.blockTitle = getBlockTitle(charSequence, i);
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i4 = fontMetricsInt.bottom;
        float f = ((this.parentHeight - (i4 - r5)) / 2.0f) - fontMetricsInt.top;
        paint.setColor(getTextColor());
        boolean zIsFakeBoldText = paint.isFakeBoldText();
        paint.setFakeBoldText(true);
        paint.setTextSize(getTextSize());
        canvas.drawText(this.blockTitle, i3 + getHeaderTextLeftPadding(), i2 + f, paint);
        paint.setFakeBoldText(zIsFakeBoldText);
    }

    public float getTextSize() {
        return this.textSize;
    }

    private void drawCopyIcon(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, boolean z) {
        Drawable drawable = this.copyIcon;
        if (drawable == null) {
            return;
        }
        float fWidth = drawable.getBounds().width();
        float f = i4 - (z ? ((fWidth / 4.0f) + fWidth) * 2.0f : (fWidth / 4.0f) + fWidth);
        CodeSpanModel codeSpanModel = new CodeSpanModel();
        codeSpanModel.spanStart = i;
        codeSpanModel.spanEnd = i2;
        codeSpanModel.clickRectType = ClickRectType.TYPE_COPY;
        this.copyRectMap.put(new Rect((int) f, i3, (int) (fWidth + f), this.parentHeight + i3), codeSpanModel);
        int iHeight = (this.parentHeight - this.copyIcon.getBounds().height()) / 2;
        canvas.save();
        canvas.translate(f, i3 + iHeight);
        this.copyIcon.draw(canvas);
        canvas.restore();
    }

    private void drawMagnifyIcon(Canvas canvas, Paint paint, int i, int i2, int i3, int i4) {
        if (this.magnifyIcon == null) {
            return;
        }
        int iconRightMargin = getIconRightMargin();
        float fWidth = this.magnifyIcon.getBounds().width();
        float f = ((i4 - fWidth) - (fWidth / 4.0f)) - iconRightMargin;
        CodeSpanModel codeSpanModel = new CodeSpanModel();
        codeSpanModel.spanStart = i;
        codeSpanModel.spanEnd = i2;
        codeSpanModel.clickRectType = ClickRectType.TYPE_MAGNIFY;
        this.copyRectMap.put(new Rect((int) f, i3, (int) (fWidth + f), this.parentHeight + i3), codeSpanModel);
        int iHeight = (this.parentHeight - this.magnifyIcon.getBounds().height()) / 2;
        canvas.save();
        canvas.translate(f, i3 + iHeight);
        this.magnifyIcon.draw(canvas);
        canvas.restore();
    }

    private void drawRectWithTopRound(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        Path path = new Path();
        float f6 = f2 + f5;
        path.moveTo(f, f6);
        float f7 = 2.0f * f5;
        float f8 = f2 + f7;
        path.arcTo(new RectF(f, f2, f + f7, f8), 180.0f, 90.0f);
        path.lineTo(f3 - f5, f2);
        path.arcTo(new RectF(f3 - f7, f2, f3, f8), 270.0f, 90.0f);
        path.lineTo(f3, f4);
        path.lineTo(f, f4);
        path.lineTo(f, f6);
        path.close();
        canvas.drawPath(path, paint);
    }

    public String getBlockTitle(CharSequence charSequence, int i) {
        CodeLanguageSpan[] codeLanguageSpanArr;
        return (!(charSequence instanceof Spanned) || (codeLanguageSpanArr = (CodeLanguageSpan[]) ((Spanned) charSequence).getSpans(i, charSequence.length(), CodeLanguageSpan.class)) == null || codeLanguageSpanArr.length == 0) ? "Code" : codeLanguageSpanArr[codeLanguageSpanArr.length - 1].getLanguage();
    }

    public CodeSpanModel whoClicked(int i, int i2) {
        for (Map.Entry<Rect, CodeSpanModel> entry : this.copyRectMap.entrySet()) {
            Rect key = entry.getKey();
            CodeSpanModel value = entry.getValue();
            if (i >= key.left && i <= key.right && i2 >= key.top && i2 <= key.bottom) {
                return value;
            }
        }
        return null;
    }

    public void onCopyClicked(View view, String str) {
        if (TextUtils.isEmpty(str)) {
            MDLogger.m55713e(TAG, "onCopyClicked...code is null");
            Toast.makeText(view.getContext(), C24597R.string.copy_failed, 0).show();
        } else {
            MDLogger.m55712d(TAG, "onCopyClicked...");
            ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", str));
            Toast.makeText(view.getContext(), C24597R.string.copied, 0).show();
        }
    }

    public void onMagnifyClicked(View view, String str) {
        try {
            Context context = view.getContext();
            String str2 = MarkDownPreviewActivity.TAG;
            Intent intent = new Intent(context, (Class<?>) MarkDownPreviewActivity.class);
            intent.putExtras(getPreviewBundle(str));
            view.getContext().startActivity(intent);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public Bundle getPreviewBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        return bundle;
    }

    public static class CodeSpanModel {
        public ClickRectType clickRectType;
        public int spanEnd;
        public int spanStart;

        public String toString() {
            return this.spanStart + SymbolExpUtil.SYMBOL_COMMA + this.spanEnd + ",clickRectType:" + this.clickRectType;
        }
    }
}
