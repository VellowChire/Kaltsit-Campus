package com.tmall.campus.p1499ui.widget.banner;

import com.ali.user.mobile.app.constant.UTConstant;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BannerConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u001e\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b7\u00108J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u0016\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\"\u0010\u0019\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010&\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\"\u0010)\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\"\u0010,\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0007\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR\"\u0010/\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u0010\t\"\u0004\b1\u0010\u000bR\"\u00102\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001e\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001a\u00105\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u0010\t¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/BannerConfig;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "indicatorSize", "I", "getIndicatorSize", "()I", "setIndicatorSize", "(I)V", "", "normalColor", "J", "getNormalColor", "()J", "setNormalColor", "(J)V", "selectedColor", "getSelectedColor", "setSelectedColor", "normalStrokeColor", "getNormalStrokeColor", "setNormalStrokeColor", "selectedStrokeColor", "getSelectedStrokeColor", "setSelectedStrokeColor", "", "indicatorWidth", UTConstant.Args.UT_SUCCESS_F, "getIndicatorWidth", "()F", "setIndicatorWidth", "(F)V", "indicatorHeight", "getIndicatorHeight", "setIndicatorHeight", "indicatorRadius", "getIndicatorRadius", "setIndicatorRadius", "indicatorSpan", "getIndicatorSpan", "setIndicatorSpan", "currentPosition", CommandID.getCurrentPosition, "setCurrentPosition", "bottomMargin", "getBottomMargin", "setBottomMargin", "cornerRadius", "getCornerRadius", "setCornerRadius", "gravity", "getGravity", "<init>", "()V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class BannerConfig {
    public int bottomMargin;
    public float cornerRadius;
    public int currentPosition;
    public float indicatorHeight;
    public int indicatorSize;
    public float indicatorSpan;
    public float indicatorWidth;
    public long normalStrokeColor;
    public long selectedStrokeColor;
    public long normalColor = 4290479868L;
    public long selectedColor = 4284612846L;
    public float indicatorRadius = 4.0f;
    public final int gravity = 81;

    public final int getIndicatorSize() {
        return this.indicatorSize;
    }

    public final void setIndicatorSize(int i) {
        this.indicatorSize = i;
    }

    public final long getNormalColor() {
        return this.normalColor;
    }

    public final void setNormalColor(long j) {
        this.normalColor = j;
    }

    public final long getSelectedColor() {
        return this.selectedColor;
    }

    public final void setSelectedColor(long j) {
        this.selectedColor = j;
    }

    public final long getNormalStrokeColor() {
        return this.normalStrokeColor;
    }

    public final void setNormalStrokeColor(long j) {
        this.normalStrokeColor = j;
    }

    public final long getSelectedStrokeColor() {
        return this.selectedStrokeColor;
    }

    public final void setSelectedStrokeColor(long j) {
        this.selectedStrokeColor = j;
    }

    public final void setIndicatorWidth(float f) {
        this.indicatorWidth = f;
    }

    public final void setIndicatorHeight(float f) {
        this.indicatorHeight = f;
    }

    public final float getIndicatorRadius() {
        return this.indicatorRadius;
    }

    public final void setIndicatorRadius(float f) {
        this.indicatorRadius = f;
    }

    public final float getIndicatorSpan() {
        return this.indicatorSpan;
    }

    public final void setIndicatorSpan(float f) {
        this.indicatorSpan = f;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final void setBottomMargin(int i) {
        this.bottomMargin = i;
    }

    public final void setCornerRadius(float f) {
        this.cornerRadius = f;
    }

    @NotNull
    public String toString() {
        return "indicatorSize: " + this.indicatorSize + " \rindicatorSpan: " + this.indicatorSpan + " \rindicatorRadius: " + this.indicatorRadius + " \rindicatorNormalColor: " + this.normalColor + " \rindicatorSelectColor: " + this.selectedColor + " \rnormalStrokeColor: " + this.normalStrokeColor + " \rselectedStrokeColor: " + this.selectedStrokeColor + " \rbottomMargin: " + this.bottomMargin + " \rcornerRadius: " + this.cornerRadius;
    }
}
