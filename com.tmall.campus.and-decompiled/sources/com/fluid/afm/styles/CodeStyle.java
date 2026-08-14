package com.fluid.afm.styles;

import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.fluid.afm.utils.Utils;
import com.taobao.android.dinamicx.widget.DXScrollerIndicator;

/* JADX INFO: loaded from: classes4.dex */
public class CodeStyle implements Parcelable {
    public static final Parcelable.Creator<CodeStyle> CREATOR = new Parcelable.Creator<CodeStyle>() { // from class: com.fluid.afm.styles.CodeStyle.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CodeStyle createFromParcel(Parcel parcel) {
            return new CodeStyle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CodeStyle[] newArray(int i) {
            return new CodeStyle[i];
        }
    };
    private int blockLeading;
    private int borderColor;
    private int borderWidth;
    private int codeBackgroundColor;
    private int codeBackgroundRadius;
    private int codeFontColor;
    private int codeFontSize;
    private Typeface codeTypeface;
    private boolean drawBorder;
    private int inlineBackgroundColor;
    private int inlineBackgroundRadius;
    private int inlineFontColor;
    private int inlineFontSize;
    private int inlinePaddingHorizontal;
    private int inlinePaddingVertical;
    private boolean lightIcon;
    private boolean showTitle;
    private int titleBackgroundColor;
    private int titleFontColor;
    private int titleFontSize;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CodeStyle() {
        this.inlineFontColor = -13421773;
        this.inlineFontSize = Utils.dpToPx(15.0f);
        this.inlineBackgroundColor = 505363299;
        this.inlineBackgroundRadius = Utils.dpToPx(4.0f);
        this.inlinePaddingVertical = Utils.dpToPx(1.5f);
        this.inlinePaddingHorizontal = Utils.dpToPx(4.0f);
        this.codeFontColor = -13421773;
        this.codeFontSize = Utils.dpToPx(13.0f);
        this.codeBackgroundColor = -1;
        this.codeBackgroundRadius = Utils.dpToPx(12.0f);
        this.titleFontColor = -6710887;
        this.titleBackgroundColor = -1183757;
        this.titleFontSize = Utils.dpToPx(13.0f);
        this.borderColor = DXScrollerIndicator.DEFAULT_INDICATOR_BG_COLOR;
        this.borderWidth = Utils.dpToPx(0.5f);
        this.lightIcon = true;
        this.drawBorder = true;
        this.codeTypeface = Typeface.MONOSPACE;
        this.blockLeading = Utils.dpToPx(8.0f);
        this.showTitle = true;
    }

    public CodeStyle(Parcel parcel) {
        this.inlineFontColor = -13421773;
        this.inlineFontSize = Utils.dpToPx(15.0f);
        this.inlineBackgroundColor = 505363299;
        this.inlineBackgroundRadius = Utils.dpToPx(4.0f);
        this.inlinePaddingVertical = Utils.dpToPx(1.5f);
        this.inlinePaddingHorizontal = Utils.dpToPx(4.0f);
        this.codeFontColor = -13421773;
        this.codeFontSize = Utils.dpToPx(13.0f);
        this.codeBackgroundColor = -1;
        this.codeBackgroundRadius = Utils.dpToPx(12.0f);
        this.titleFontColor = -6710887;
        this.titleBackgroundColor = -1183757;
        this.titleFontSize = Utils.dpToPx(13.0f);
        this.borderColor = DXScrollerIndicator.DEFAULT_INDICATOR_BG_COLOR;
        this.borderWidth = Utils.dpToPx(0.5f);
        this.lightIcon = true;
        this.drawBorder = true;
        this.codeTypeface = Typeface.MONOSPACE;
        this.blockLeading = Utils.dpToPx(8.0f);
        this.showTitle = true;
        this.inlineFontColor = parcel.readInt();
        this.inlineFontSize = parcel.readInt();
        this.inlineBackgroundColor = parcel.readInt();
        this.inlineBackgroundRadius = parcel.readInt();
        this.inlinePaddingVertical = parcel.readInt();
        this.inlinePaddingHorizontal = parcel.readInt();
        this.codeFontColor = parcel.readInt();
        this.codeFontSize = parcel.readInt();
        this.codeBackgroundColor = parcel.readInt();
        this.codeBackgroundRadius = parcel.readInt();
        this.titleFontColor = parcel.readInt();
        this.titleBackgroundColor = parcel.readInt();
        this.titleFontSize = parcel.readInt();
        this.borderColor = parcel.readInt();
        this.borderWidth = parcel.readInt();
        this.lightIcon = parcel.readByte() != 0;
        this.drawBorder = parcel.readByte() != 0;
        this.blockLeading = parcel.readInt();
    }

    public static CodeStyle create() {
        return new CodeStyle();
    }

    public int inlineBackgroundColor() {
        return this.inlineBackgroundColor;
    }

    public CodeStyle inlineCodeBackgroundColor(int i) {
        this.inlineBackgroundColor = i;
        return this;
    }

    public int inlineBackgroundRadius() {
        return this.inlineBackgroundRadius;
    }

    public CodeStyle inlineCodeBackgroundRadius(int i) {
        this.inlineBackgroundRadius = Math.max(0, i);
        return this;
    }

    public boolean isLightIcon() {
        return this.lightIcon;
    }

    public CodeStyle lightIcon(boolean z) {
        this.lightIcon = z;
        return this;
    }

    public CodeStyle inlineFontColor(int i) {
        this.inlineFontColor = i;
        return this;
    }

    public int inlineFontColor() {
        return this.inlineFontColor;
    }

    public CodeStyle inlinePaddingVertical(int i) {
        this.inlinePaddingVertical = Math.max(0, i);
        return this;
    }

    public int inlinePaddingVertical() {
        return this.inlinePaddingVertical;
    }

    public CodeStyle inlinePaddingHorizontal(int i) {
        this.inlinePaddingHorizontal = Math.max(0, i);
        return this;
    }

    public int inlinePaddingHorizontal() {
        return this.inlinePaddingHorizontal;
    }

    public CodeStyle codeFontColor(int i) {
        this.codeFontColor = i;
        return this;
    }

    public int codeFontColor() {
        return this.codeFontColor;
    }

    public CodeStyle codeFontSize(int i) {
        this.codeFontSize = Math.max(0, i);
        return this;
    }

    public int codeFontSize() {
        return this.codeFontSize;
    }

    public CodeStyle codeBackgroundColor(int i) {
        this.codeBackgroundColor = i;
        return this;
    }

    public int codeBackgroundColor() {
        return this.codeBackgroundColor;
    }

    public CodeStyle codeBackgroundRadius(int i) {
        this.codeBackgroundRadius = Math.max(0, i);
        return this;
    }

    public int codeBackgroundRadius() {
        return this.codeBackgroundRadius;
    }

    public CodeStyle titleFontColor(int i) {
        this.titleFontColor = i;
        return this;
    }

    public int titleFontColor() {
        return this.titleFontColor;
    }

    public CodeStyle titleFontSize(int i) {
        this.titleFontSize = Math.max(0, i);
        return this;
    }

    public int titleFontSize() {
        return this.titleFontSize;
    }

    public CodeStyle drawBorder(boolean z) {
        this.drawBorder = z;
        return this;
    }

    public boolean isDrawBorder() {
        return this.drawBorder;
    }

    public CodeStyle borderColor(int i) {
        this.borderColor = i;
        return this;
    }

    public int borderColor() {
        return this.borderColor;
    }

    public CodeStyle borderWidth(int i) {
        int iMax = Math.max(0, i);
        this.borderWidth = iMax;
        if (iMax == 1) {
            this.borderWidth = 2;
        }
        return this;
    }

    public int borderWidth() {
        return this.borderWidth;
    }

    public CodeStyle titleBackgroundColor(int i) {
        this.titleBackgroundColor = i;
        return this;
    }

    public int titleBackgroundColor() {
        return this.titleBackgroundColor;
    }

    public CodeStyle codeTypeface(Typeface typeface) {
        this.codeTypeface = typeface;
        return this;
    }

    public Typeface codeTypeface() {
        return this.codeTypeface;
    }

    public CodeStyle inlineFontSize(int i) {
        this.inlineFontSize = Math.max(0, i);
        return this;
    }

    public int inlineFontSize() {
        return this.inlineFontSize;
    }

    public CodeStyle blockLeading(int i) {
        this.blockLeading = Math.max(0, i);
        return this;
    }

    public int blockLeading() {
        return this.blockLeading;
    }

    public boolean isShowTitle() {
        return this.showTitle;
    }

    public void setShowTitle(boolean z) {
        this.showTitle = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.inlineFontColor);
        parcel.writeInt(this.inlineFontSize);
        parcel.writeInt(this.inlineBackgroundColor);
        parcel.writeInt(this.inlineBackgroundRadius);
        parcel.writeInt(this.inlinePaddingVertical);
        parcel.writeInt(this.inlinePaddingHorizontal);
        parcel.writeInt(this.codeFontColor);
        parcel.writeInt(this.codeFontSize);
        parcel.writeInt(this.codeBackgroundColor);
        parcel.writeInt(this.codeBackgroundRadius);
        parcel.writeInt(this.titleFontColor);
        parcel.writeInt(this.titleBackgroundColor);
        parcel.writeInt(this.titleFontSize);
        parcel.writeInt(this.borderColor);
        parcel.writeInt(this.borderWidth);
        parcel.writeByte(this.lightIcon ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.drawBorder ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.blockLeading);
    }
}
