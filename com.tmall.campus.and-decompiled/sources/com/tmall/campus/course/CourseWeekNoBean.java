package com.tmall.campus.course;

import androidx.annotation.Keep;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseWeekNoBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0006HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/course/CourseWeekNoBean;", "", "week", "", C4576a.a.f11999k, "isChoose", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseWeekNoBean {

    @JvmField
    @NotNull
    public final String day;

    @JvmField
    public final boolean isChoose;

    @JvmField
    @NotNull
    public final String week;

    public static /* synthetic */ CourseWeekNoBean copy$default(CourseWeekNoBean courseWeekNoBean, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = courseWeekNoBean.week;
        }
        if ((i & 2) != 0) {
            str2 = courseWeekNoBean.day;
        }
        if ((i & 4) != 0) {
            z = courseWeekNoBean.isChoose;
        }
        return courseWeekNoBean.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWeek() {
        return this.week;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsChoose() {
        return this.isChoose;
    }

    @NotNull
    public final CourseWeekNoBean copy(@NotNull String week, @NotNull String day, boolean isChoose) {
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(day, "day");
        return new CourseWeekNoBean(week, day, isChoose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseWeekNoBean)) {
            return false;
        }
        CourseWeekNoBean courseWeekNoBean = (CourseWeekNoBean) other;
        return Intrinsics.areEqual(this.week, courseWeekNoBean.week) && Intrinsics.areEqual(this.day, courseWeekNoBean.day) && this.isChoose == courseWeekNoBean.isChoose;
    }

    public int hashCode() {
        return (((this.week.hashCode() * 31) + this.day.hashCode()) * 31) + Boolean.hashCode(this.isChoose);
    }

    @NotNull
    public String toString() {
        return "CourseWeekNoBean(week=" + this.week + ", day=" + this.day + ", isChoose=" + this.isChoose + DinamicTokenizer.TokenRPR;
    }

    public CourseWeekNoBean(@NotNull String week, @NotNull String day, boolean z) {
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(day, "day");
        this.week = week;
        this.day = day;
        this.isChoose = z;
    }
}
