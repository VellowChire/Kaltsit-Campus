package com.fluid.afm;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.fluid.afm.BaseBlockTitleSpan;
import com.fluid.afm.p832ui.MarkDownPreviewActivity;
import com.fluid.afm.styles.TableStyle;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.ext.tables.C24597R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.ext.gfm.tables.TableBlock;

/* JADX INFO: loaded from: classes4.dex */
public class TableBlockTitleBlockSpan extends BaseBlockTitleSpan {
    private static final String TAG = "TableBlockTitleBlockSpan";
    private static TableBlock sCurrentTableBlock;
    private int columnCount;
    private boolean countIndex;
    private final TableStyle mStyle;
    private TableBlock mTableBlock;
    private final int textLeftPadding;

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public boolean drawLine() {
        return false;
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getIconRightMargin() {
        return 16;
    }

    public static void setCurrentTableBlock(TableBlock tableBlock) {
        sCurrentTableBlock = tableBlock;
    }

    public static TableBlock getCurrentTableBlock() {
        return sCurrentTableBlock;
    }

    public TableBlockTitleBlockSpan(Context context, int i, TableStyle tableStyle, int i2, int i3, boolean z, TableBlock tableBlock) {
        super(context, i, (int) tableStyle.title().fontSize(), i2);
        this.countIndex = z;
        try {
            this.magnifyIcon = AppCompatResources.getDrawable(context, C24597R.drawable.icon_table_magnify_light);
            int iDpToPx = Utils.dpToPx(context, 20.0f);
            this.magnifyIcon.setBounds(0, 0, iDpToPx, iDpToPx);
            this.columnCount = i3;
        } catch (Throwable th) {
            MDLogger.m55715e(TAG, th);
        }
        this.mStyle = tableStyle;
        this.textLeftPadding = tableStyle.cellLeftRightPadding();
        this.mTableBlock = tableBlock;
    }

    public void setTableBlock(TableBlock tableBlock) {
        this.mTableBlock = tableBlock;
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBackgroundColor() {
        return this.mStyle.title().backgroundColor();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public float getTextSize() {
        return this.mStyle.title().fontSize();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2) {
        super.drawBackground(canvas, paint, i, i2);
        if (this.mStyle.drawBorder()) {
            this.mStyle.applyTableBorderStyle(paint);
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

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public boolean drawBorder() {
        return this.mStyle.drawBorder();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public void applyBorderStyle(Paint paint) {
        this.mStyle.applyTableBorderStyle(paint);
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBorderColor() {
        return this.mStyle.borderColor();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getBackgroundRadius() {
        return this.mStyle.titleBackgroundRadius();
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getHeaderTextLeftPadding() {
        return this.textLeftPadding;
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public String getBlockTitle(CharSequence charSequence, int i) {
        if (ContextHolder.getContext() != null) {
            return ContextHolder.getContext().getResources().getString(C24597R.string.table);
        }
        return "Table";
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public int getTextColor() {
        return this.mStyle.title().fontColor();
    }

    public String getBlockContent(View view) {
        return getTableMarkdown(view);
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public boolean handleClickEvent(View view, Spanned spanned, int i, int i2) {
        BaseBlockTitleSpan.CodeSpanModel codeSpanModelWhoClicked = whoClicked(i, i2);
        if (codeSpanModelWhoClicked == null) {
            MDLogger.m55712d(TAG, "handleClickEvent nobody clicked");
            return false;
        }
        MDLogger.m55712d(TAG, "handleClickEvent:" + codeSpanModelWhoClicked);
        String blockContent = getBlockContent(view);
        BaseBlockTitleSpan.ClickRectType clickRectType = codeSpanModelWhoClicked.clickRectType;
        if (clickRectType == BaseBlockTitleSpan.ClickRectType.TYPE_COPY) {
            onCopyClicked(view, blockContent);
            return true;
        }
        if (clickRectType != BaseBlockTitleSpan.ClickRectType.TYPE_MAGNIFY) {
            return true;
        }
        onMagnifyClicked(view, "");
        return true;
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public void onMagnifyClicked(View view, String str) {
        try {
            Context context = view.getContext();
            String str2 = MarkDownPreviewActivity.TAG;
            Intent intent = new Intent(context, (Class<?>) MarkDownPreviewActivity.class);
            Bundle bundle = new Bundle();
            TableBlock tableBlock = this.mTableBlock;
            if (tableBlock != null) {
                sCurrentTableBlock = tableBlock;
            }
            if (this.mStyle != null) {
                bundle.putBoolean("hasTableStyle", true);
                bundle.putParcelable("tableStyle", this.mStyle);
            } else {
                bundle.putBoolean("hasTableStyle", false);
            }
            bundle.putInt("columnCount", this.columnCount);
            bundle.putBoolean("isTable", true);
            intent.putExtras(bundle);
            view.getContext().startActivity(intent);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.fluid.afm.BaseBlockTitleSpan
    public Bundle getPreviewBundle(String str) {
        Bundle previewBundle = super.getPreviewBundle(str);
        previewBundle.putParcelable("tableStyle", this.mStyle);
        previewBundle.putInt("columnCount", this.columnCount);
        previewBundle.putBoolean("isTable", true);
        return previewBundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getTableMarkdown(View view) {
        String strGroup = null;
        if (!(view instanceof TextView)) {
            return null;
        }
        String originText = view instanceof IMarkdownLayer ? ((IMarkdownLayer) view).getOriginText() : null;
        if (TextUtils.isEmpty(originText)) {
            return "";
        }
        Matcher matcher = Pattern.compile("\\|[^\\n]*\\|(\\n\\|[:\\s\\-\\|]*\\|)+\\n(\\|[^\\n]*\\|\\n?)*", 32).matcher(originText);
        if (this.countIndex) {
            for (int i = this.tableIndex; i >= 0 && matcher.find(); i--) {
                strGroup = matcher.group();
            }
        } else if (matcher.find()) {
            strGroup = matcher.group();
        }
        MDLogger.m55712d(TAG, "getTableMarkdown get table markdown: " + strGroup);
        return strGroup;
    }
}
