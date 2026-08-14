package com.fluid.afm;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import androidx.annotation.Keep;
import androidx.appcompat.content.res.AppCompatResources;
import com.fluid.afm.BaseBlockTitleSpan;
import com.fluid.afm.span.CodeLanguageSpan;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.ext.tables.C24597R;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class CodeBlockTitleSpan extends BaseBlockTitleSpan {
    protected static final String TAG = "CodeBlockTitleSpan";
    private MarkwonTheme mMarkwonTheme;

    public CodeBlockTitleSpan(Context context, MarkwonTheme markwonTheme, int i, int i2) {
        super(context, i, i2);
        try {
            this.mMarkwonTheme = markwonTheme;
            this.magnifyIcon = AppCompatResources.getDrawable(context, C24597R.drawable.icon_table_magnify_light);
            this.copyIcon = AppCompatResources.getDrawable(context, C24597R.drawable.icon_table_copy_light);
            int iDpToPx = Utils.dpToPx(context, 22.0f);
            this.copyIcon.setBounds(0, 0, iDpToPx, iDpToPx);
            this.magnifyIcon.setBounds(0, 0, iDpToPx, iDpToPx);
        } catch (Throwable th) {
            MDLogger.m55712d(TAG, "CodeBlockHeaderSpan e:" + th);
        }
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBackgroundRadius() {
        MarkwonTheme markwonTheme = this.mMarkwonTheme;
        if (markwonTheme == null || markwonTheme.getCodeBackgroundRadius() < 0) {
            return 24;
        }
        return this.mMarkwonTheme.getCodeBackgroundRadius();
    }

    public CodeBlockTitleSpan(Context context, int i, int i2, int i3) {
        super(context, i, i2, i3);
        try {
            Drawable drawable = AppCompatResources.getDrawable(context, C24597R.drawable.icon_table_copy_light);
            this.copyIcon = drawable;
            if (drawable != null) {
                int iDpToPx = Utils.dpToPx(context, 22.0f);
                this.copyIcon.setBounds(0, 0, iDpToPx, iDpToPx);
            }
        } catch (Throwable th) {
            MDLogger.m55715e(TAG, th);
        }
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public boolean drawBorder() {
        return this.mMarkwonTheme.codeStyle().isDrawBorder();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public void applyBorderStyle(Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.mMarkwonTheme.codeStyle().borderColor());
        paint.setStrokeWidth(this.mMarkwonTheme.codeStyle().borderWidth());
    }

    public String getBlockContent(BaseBlockTitleSpan.ClickRectType clickRectType, Spanned spanned, int i) {
        StringBuilder sb = new StringBuilder();
        try {
            String strTrim = spanned.subSequence(i, spanned.getSpanEnd(this)).toString().trim();
            if (clickRectType == BaseBlockTitleSpan.ClickRectType.TYPE_MAGNIFY) {
                sb.append("```");
                sb.append(this.blockTitle);
                sb.append(strTrim.replace(" ", ""));
                sb.append("```");
            } else if (clickRectType == BaseBlockTitleSpan.ClickRectType.TYPE_COPY) {
                sb.append(strTrim.replace(" ", ""));
            }
        } catch (Exception e) {
            MDLogger.m55714e(TAG, "getBlockContent", e);
        }
        return sb.toString();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public boolean handleClickEvent(View view, Spanned spanned, int i, int i2) {
        BaseBlockTitleSpan.CodeSpanModel codeSpanModelWhoClicked = whoClicked(i, i2);
        if (codeSpanModelWhoClicked == null) {
            MDLogger.m55712d(TAG, "handleClickEvent nobody clicked");
            return false;
        }
        MDLogger.m55712d(TAG, "handleClickEvent:" + codeSpanModelWhoClicked);
        String blockContent = getBlockContent(codeSpanModelWhoClicked.clickRectType, spanned, codeSpanModelWhoClicked.spanStart);
        BaseBlockTitleSpan.ClickRectType clickRectType = codeSpanModelWhoClicked.clickRectType;
        if (clickRectType == BaseBlockTitleSpan.ClickRectType.TYPE_COPY) {
            onCopyClicked(view, blockContent);
            return true;
        }
        if (clickRectType != BaseBlockTitleSpan.ClickRectType.TYPE_MAGNIFY) {
            return true;
        }
        onMagnifyClicked(view, blockContent);
        return true;
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public String getBlockTitle(CharSequence charSequence, int i) {
        CodeLanguageSpan[] codeLanguageSpanArr;
        return (!(charSequence instanceof Spanned) || (codeLanguageSpanArr = (CodeLanguageSpan[]) ((Spanned) charSequence).getSpans(i, charSequence.length(), CodeLanguageSpan.class)) == null || codeLanguageSpanArr.length == 0) ? "" : codeLanguageSpanArr[codeLanguageSpanArr.length - 1].getLanguage();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getTextColor() {
        if (this.mMarkwonTheme.codeStyle().titleFontColor() != 0) {
            return this.mMarkwonTheme.codeStyle().titleFontColor();
        }
        return super.getTextColor();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public float getTextSize() {
        if (this.mMarkwonTheme.codeStyle().titleFontSize() > 0) {
            return this.mMarkwonTheme.codeStyle().titleFontSize();
        }
        return super.getTextSize();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBackgroundColor() {
        if (this.mMarkwonTheme.codeStyle().titleBackgroundColor() != 0) {
            return this.mMarkwonTheme.codeStyle().titleBackgroundColor();
        }
        return super.getBackgroundColor();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBorderColor() {
        if (this.mMarkwonTheme.codeStyle().borderColor() != 0) {
            return this.mMarkwonTheme.codeStyle().borderColor();
        }
        return super.getBorderColor();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBorderWidth() {
        return this.mMarkwonTheme.codeStyle().borderWidth();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public Bundle getPreviewBundle(String str) {
        Bundle previewBundle = super.getPreviewBundle(str);
        previewBundle.putParcelable("codeStyle", this.mMarkwonTheme.codeStyle());
        previewBundle.putBoolean("isCode", true);
        return previewBundle;
    }
}
