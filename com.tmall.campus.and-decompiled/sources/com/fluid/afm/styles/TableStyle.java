package com.fluid.afm.styles;

import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.ParseUtil;
import com.fluid.afm.utils.Utils;
import com.taobao.android.dinamicx.widget.DXScrollerIndicator;
import io.noties.markwon.utils.ColorUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TableStyle implements Parcelable {
    public static final Parcelable.Creator<TableStyle> CREATOR = new Parcelable.Creator<TableStyle>() { // from class: com.fluid.afm.styles.TableStyle.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TableStyle createFromParcel(Parcel parcel) {
            return new TableStyle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TableStyle[] newArray(int i) {
            return new TableStyle[i];
        }
    };
    public static final int DEFAULT_HEADER_TEXT_BACKGROUND_COLOR = -1183758;
    protected static final int TABLE_BORDER_DEF_ALPHA = 75;
    private TableCell body;
    private int borderColor;
    private int borderWidth;
    private int cellLeftRightPadding;
    private int cellTopBottomPadding;
    private float columnDefaultMaxWidth;
    private float columnFirstMaxWidth;
    private boolean drawBorder;
    private TableCell header;
    private int maxHeight;
    private int maxWidth;
    private int tableBlockRadius;
    private int textColor;
    private TableCell title;
    private int titleBackgroundRadius;
    private int titleBarHeight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TableStyle() {
        this.title = new TableCell();
        this.header = new TableCell();
        this.body = new TableCell();
        this.cellLeftRightPadding = Utils.dpToPx(12.0f);
        this.borderWidth = -1;
        this.tableBlockRadius = -1;
        this.titleBarHeight = Utils.dpToPx(40.0f);
        this.title.backgroundColor = -1;
        this.body.fontColor = -13421773;
        this.body.fontSize = 26.0f;
        this.header.fontColor = -6710887;
        this.header.fontSize = 26.0f;
    }

    public static TableStyle create() {
        return new TableStyle().tableBlockRadius(ParseUtil.parseDp("24rpx")).fontColor(-13421773).titleFontColor(-6710887).titleBackgroundColor(-1183757).titleFontSize(ParseUtil.parseDp("30rpx")).headerBackgroundColor(-591879).headerFontSize(ParseUtil.parseDp("26rpx")).titleBackgroundRadius(ParseUtil.parseDp("24rpx")).bodyBackgroundColor(-1).cellTopBottomPadding(ParseUtil.parseDp("6px")).bodyFontSize(ParseUtil.parseDp("26rpx")).drawBorder(true).borderColor(DXScrollerIndicator.DEFAULT_INDICATOR_BG_COLOR).borderWidth(ParseUtil.parseDp("1rpx"));
    }

    public TableStyle maxWidth(int i) {
        this.maxWidth = Math.max(0, i);
        return this;
    }

    public TableStyle maxHeight(int i) {
        this.maxHeight = Math.max(0, i);
        return this;
    }

    public TableStyle titleFontSize(float f) {
        this.title.fontSize = Math.max(0.0f, f);
        return this;
    }

    public TableStyle titleBackgroundColor(int i) {
        this.title.backgroundColor = i;
        return this;
    }

    public TableStyle headerFontSize(float f) {
        this.header.fontSize = Math.max(0.0f, f);
        return this;
    }

    public TableStyle headerBackgroundColor(int i) {
        this.header.backgroundColor = i;
        return this;
    }

    public TableStyle bodyFontSize(float f) {
        this.body.fontSize = Math.max(0.0f, f);
        return this;
    }

    public TableStyle bodyBackgroundColor(int i) {
        this.body.backgroundColor = i;
        return this;
    }

    public TableStyle cellTopBottomPadding(int i) {
        this.cellTopBottomPadding = Math.max(0, i);
        return this;
    }

    public TableStyle columnDefaultMaxWidth(float f) {
        this.columnDefaultMaxWidth = Math.max(0.0f, f);
        return this;
    }

    public TableStyle columnFirstMaxWidth(float f) {
        this.columnFirstMaxWidth = Math.max(0.0f, f);
        return this;
    }

    public TableStyle drawBorder(boolean z) {
        this.drawBorder = z;
        return this;
    }

    public TableStyle borderColor(int i) {
        this.borderColor = i;
        return this;
    }

    public TableStyle borderWidth(int i) {
        int iMax = Math.max(0, i);
        this.borderWidth = iMax;
        if (iMax == 1) {
            this.borderWidth = 2;
        }
        return this;
    }

    public TableStyle tableBlockRadius(int i) {
        this.tableBlockRadius = Math.max(0, i);
        return this;
    }

    public TableStyle fontColor(int i) {
        this.textColor = i;
        return this;
    }

    public TableStyle titleFontColor(int i) {
        this.title.fontColor = i;
        return this;
    }

    public int cellLeftRightPadding() {
        return this.cellLeftRightPadding;
    }

    public TableStyle cellLeftRightPadding(int i) {
        this.cellLeftRightPadding = Math.max(0, i);
        return this;
    }

    public TableStyle titleBackgroundRadius(int i) {
        this.titleBackgroundRadius = Math.max(0, i);
        return this;
    }

    public int maxWidth() {
        return this.maxWidth;
    }

    public int maxHeight() {
        return this.maxHeight;
    }

    public TableCell title() {
        return this.title;
    }

    public TableCell header() {
        return this.header;
    }

    public TableCell body() {
        return this.body;
    }

    public int cellTopBottomPadding() {
        return this.cellTopBottomPadding;
    }

    public int rowLeftRightPadding() {
        return this.cellLeftRightPadding;
    }

    public float columnDefaultMaxWidth() {
        return this.columnDefaultMaxWidth;
    }

    public float columnFirstMaxWidth() {
        return this.columnFirstMaxWidth;
    }

    public boolean drawBorder() {
        return this.drawBorder;
    }

    public int borderColor() {
        return this.borderColor;
    }

    public int borderWidth() {
        return this.borderWidth;
    }

    public int tableBlockRadius() {
        return this.tableBlockRadius;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public int titleBackgroundRadius() {
        return this.titleBackgroundRadius;
    }

    public int titleBarHeight() {
        return this.titleBarHeight;
    }

    public TableStyle titleBarHeight(int i) {
        this.titleBarHeight = Math.max(0, i);
        return this;
    }

    public void applyTableBorderStyle(@NonNull Paint paint) {
        int iApplyAlpha;
        if (borderColor() != 0) {
            iApplyAlpha = borderColor();
        } else {
            iApplyAlpha = ColorUtils.applyAlpha(paint.getColor(), 75);
        }
        if (borderWidth() > 0) {
            paint.setStrokeWidth(borderWidth());
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.STROKE);
    }

    public void applyTableEvenRowStyle(@NonNull Paint paint) {
        handleBodyStyle(paint);
    }

    public void applyTableTextStyle(@NonNull TextPaint textPaint, boolean z) {
        if (z) {
            textPaint.setFakeBoldText(true);
            textPaint.setTextSize(header().fontSize());
            textPaint.setColor(getTextColor());
        } else {
            textPaint.setTextSize(body().fontSize());
            textPaint.setColor(getTextColor());
        }
    }

    public void applyTableHeaderRowStyle(@NonNull Paint paint) {
        if (header().backgroundColor() != 0) {
            paint.setColor(header().backgroundColor());
        } else {
            paint.setColor(DEFAULT_HEADER_TEXT_BACKGROUND_COLOR);
        }
        if (header().fontSize() > 0.0f) {
            paint.setTextSize(header().fontSize());
        }
        paint.setStyle(Paint.Style.FILL);
    }

    public void applyTableOddRowStyle(@NonNull Paint paint) {
        handleBodyStyle(paint);
    }

    private void handleBodyStyle(@NonNull Paint paint) {
        paint.setColor(body().backgroundColor());
        if (borderWidth() >= 0) {
            paint.setStrokeWidth(borderWidth());
        }
        if (body().fontSize() > 0.0f) {
            paint.setTextSize(body().fontSize());
        }
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.maxWidth);
        parcel.writeInt(this.maxHeight);
        parcel.writeInt(this.cellTopBottomPadding);
        parcel.writeInt(this.cellLeftRightPadding);
        parcel.writeFloat(this.columnDefaultMaxWidth);
        parcel.writeFloat(this.columnFirstMaxWidth);
        parcel.writeInt(this.title.backgroundColor);
        parcel.writeFloat(this.title.fontSize);
        parcel.writeInt(this.header.backgroundColor);
        parcel.writeFloat(this.header.fontSize);
        parcel.writeInt(this.body.backgroundColor);
        parcel.writeFloat(this.body.fontSize);
        parcel.writeInt(this.drawBorder ? 1 : 0);
        parcel.writeInt(this.borderColor);
        parcel.writeInt(this.borderWidth);
        parcel.writeInt(this.tableBlockRadius);
        parcel.writeInt(this.textColor);
        parcel.writeInt(this.cellLeftRightPadding);
    }

    public TableStyle(Parcel parcel) {
        this.title = new TableCell();
        this.header = new TableCell();
        this.body = new TableCell();
        this.cellLeftRightPadding = Utils.dpToPx(12.0f);
        this.borderWidth = -1;
        this.tableBlockRadius = -1;
        this.titleBarHeight = Utils.dpToPx(40.0f);
        this.maxWidth = parcel.readInt();
        this.maxHeight = parcel.readInt();
        this.cellTopBottomPadding = parcel.readInt();
        this.cellLeftRightPadding = parcel.readInt();
        this.columnDefaultMaxWidth = parcel.readFloat();
        this.columnFirstMaxWidth = parcel.readFloat();
        TableCell tableCell = new TableCell();
        this.title = tableCell;
        tableCell.backgroundColor = parcel.readInt();
        this.title.fontSize = parcel.readFloat();
        TableCell tableCell2 = new TableCell();
        this.header = tableCell2;
        tableCell2.backgroundColor = parcel.readInt();
        this.header.fontSize = parcel.readFloat();
        TableCell tableCell3 = new TableCell();
        this.body = tableCell3;
        tableCell3.backgroundColor = parcel.readInt();
        this.body.fontSize = parcel.readFloat();
        this.drawBorder = parcel.readInt() == 1;
        this.borderColor = parcel.readInt();
        this.borderWidth = parcel.readInt();
        this.tableBlockRadius = parcel.readInt();
        this.textColor = parcel.readInt();
        this.cellLeftRightPadding = parcel.readInt();
    }

    public static class TableCell {
        private int backgroundColor;
        private int fontColor;
        private float fontSize;

        public TableCell() {
        }

        public int backgroundColor() {
            return this.backgroundColor;
        }

        public float fontSize() {
            return this.fontSize;
        }

        public int fontColor() {
            return this.fontColor;
        }

        public TableCell(int i, float f) {
            this.backgroundColor = i;
            this.fontSize = f;
        }
    }
}
