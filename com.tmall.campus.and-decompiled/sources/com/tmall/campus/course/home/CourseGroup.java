package com.tmall.campus.course.home;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.beautify.CourseColor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\rHÖ\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseGroup;", "", "dayOfWeek", "", "sectionStart", "sectionEnd", "displayCourse", "Lcom/tmall/campus/course/home/CourseInfo;", "allCourses", "", "color", "Lcom/tmall/campus/course/beautify/CourseColor;", "displayName", "", "isCurrentWeek", "", "(IIILcom/tmall/campus/course/home/CourseInfo;Ljava/util/List;Lcom/tmall/campus/course/beautify/CourseColor;Ljava/lang/String;Z)V", "getAllCourses", "()Ljava/util/List;", "getColor", "()Lcom/tmall/campus/course/beautify/CourseColor;", "getDayOfWeek", "()I", "getDisplayCourse", "()Lcom/tmall/campus/course/home/CourseInfo;", "getDisplayName", "()Ljava/lang/String;", "()Z", "getSectionEnd", "getSectionStart", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseGroup {

    @NotNull
    private final List<CourseInfo> allCourses;

    @NotNull
    private final CourseColor color;
    private final int dayOfWeek;

    @NotNull
    private final CourseInfo displayCourse;

    @NotNull
    private final String displayName;
    private final boolean isCurrentWeek;
    private final int sectionEnd;
    private final int sectionStart;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSectionStart() {
        return this.sectionStart;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSectionEnd() {
        return this.sectionEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CourseInfo getDisplayCourse() {
        return this.displayCourse;
    }

    @NotNull
    public final List<CourseInfo> component5() {
        return this.allCourses;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CourseColor getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCurrentWeek() {
        return this.isCurrentWeek;
    }

    @NotNull
    public final CourseGroup copy(int dayOfWeek, int sectionStart, int sectionEnd, @NotNull CourseInfo displayCourse, @NotNull List<CourseInfo> allCourses, @NotNull CourseColor color, @NotNull String displayName, boolean isCurrentWeek) {
        Intrinsics.checkNotNullParameter(displayCourse, "displayCourse");
        Intrinsics.checkNotNullParameter(allCourses, "allCourses");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new CourseGroup(dayOfWeek, sectionStart, sectionEnd, displayCourse, allCourses, color, displayName, isCurrentWeek);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseGroup)) {
            return false;
        }
        CourseGroup courseGroup = (CourseGroup) other;
        return this.dayOfWeek == courseGroup.dayOfWeek && this.sectionStart == courseGroup.sectionStart && this.sectionEnd == courseGroup.sectionEnd && Intrinsics.areEqual(this.displayCourse, courseGroup.displayCourse) && Intrinsics.areEqual(this.allCourses, courseGroup.allCourses) && Intrinsics.areEqual(this.color, courseGroup.color) && Intrinsics.areEqual(this.displayName, courseGroup.displayName) && this.isCurrentWeek == courseGroup.isCurrentWeek;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.dayOfWeek) * 31) + Integer.hashCode(this.sectionStart)) * 31) + Integer.hashCode(this.sectionEnd)) * 31) + this.displayCourse.hashCode()) * 31) + this.allCourses.hashCode()) * 31) + this.color.hashCode()) * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.isCurrentWeek);
    }

    @NotNull
    public String toString() {
        return "CourseGroup(dayOfWeek=" + this.dayOfWeek + ", sectionStart=" + this.sectionStart + ", sectionEnd=" + this.sectionEnd + ", displayCourse=" + this.displayCourse + ", allCourses=" + this.allCourses + ", color=" + this.color + ", displayName=" + this.displayName + ", isCurrentWeek=" + this.isCurrentWeek + DinamicTokenizer.TokenRPR;
    }

    public CourseGroup(int i, int i2, int i3, @NotNull CourseInfo displayCourse, @NotNull List<CourseInfo> allCourses, @NotNull CourseColor color, @NotNull String displayName, boolean z) {
        Intrinsics.checkNotNullParameter(displayCourse, "displayCourse");
        Intrinsics.checkNotNullParameter(allCourses, "allCourses");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.dayOfWeek = i;
        this.sectionStart = i2;
        this.sectionEnd = i3;
        this.displayCourse = displayCourse;
        this.allCourses = allCourses;
        this.color = color;
        this.displayName = displayName;
        this.isCurrentWeek = z;
    }

    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final int getSectionStart() {
        return this.sectionStart;
    }

    public final int getSectionEnd() {
        return this.sectionEnd;
    }

    @NotNull
    public final CourseInfo getDisplayCourse() {
        return this.displayCourse;
    }

    @NotNull
    public final List<CourseInfo> getAllCourses() {
        return this.allCourses;
    }

    public /* synthetic */ CourseGroup(int i, int i2, int i3, CourseInfo courseInfo, List list, CourseColor courseColor, String str, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, courseInfo, list, (i4 & 32) != 0 ? CourseColor.INSTANCE.getDEFAULT_GRAY() : courseColor, (i4 & 64) != 0 ? "" : str, (i4 & 128) != 0 ? false : z);
    }

    @NotNull
    public final CourseColor getColor() {
        return this.color;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean isCurrentWeek() {
        return this.isCurrentWeek;
    }
}
