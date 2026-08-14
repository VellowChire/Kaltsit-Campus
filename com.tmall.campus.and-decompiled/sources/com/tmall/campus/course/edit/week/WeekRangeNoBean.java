package com.tmall.campus.course.edit.week;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeekRangeNoBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeNoBean;", "", "number", "", "isNowWeek", "", "isSelect", "(IZZ)V", "()Z", "setSelect", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class WeekRangeNoBean {
    private final boolean isNowWeek;
    private boolean isSelect;

    @JvmField
    public final int number;

    public static /* synthetic */ WeekRangeNoBean copy$default(WeekRangeNoBean weekRangeNoBean, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = weekRangeNoBean.number;
        }
        if ((i2 & 2) != 0) {
            z = weekRangeNoBean.isNowWeek;
        }
        if ((i2 & 4) != 0) {
            z2 = weekRangeNoBean.isSelect;
        }
        return weekRangeNoBean.copy(i, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNowWeek() {
        return this.isNowWeek;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final WeekRangeNoBean copy(int number, boolean isNowWeek, boolean isSelect) {
        return new WeekRangeNoBean(number, isNowWeek, isSelect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeekRangeNoBean)) {
            return false;
        }
        WeekRangeNoBean weekRangeNoBean = (WeekRangeNoBean) other;
        return this.number == weekRangeNoBean.number && this.isNowWeek == weekRangeNoBean.isNowWeek && this.isSelect == weekRangeNoBean.isSelect;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.number) * 31) + Boolean.hashCode(this.isNowWeek)) * 31) + Boolean.hashCode(this.isSelect);
    }

    @NotNull
    public String toString() {
        return "WeekRangeNoBean(number=" + this.number + ", isNowWeek=" + this.isNowWeek + ", isSelect=" + this.isSelect + DinamicTokenizer.TokenRPR;
    }

    public WeekRangeNoBean(int i, boolean z, boolean z2) {
        this.number = i;
        this.isNowWeek = z;
        this.isSelect = z2;
    }

    public /* synthetic */ WeekRangeNoBean(int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, (i2 & 4) != 0 ? false : z2);
    }

    public final boolean isNowWeek() {
        return this.isNowWeek;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }
}
