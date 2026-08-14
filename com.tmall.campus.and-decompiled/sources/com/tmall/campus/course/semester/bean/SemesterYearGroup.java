package com.tmall.campus.course.semester.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterYearGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/course/semester/bean/SemesterYearGroup;", "", "startYear", "", "endYear", "semesters", "", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEndYear", "()Ljava/lang/String;", "getSemesters", "()Ljava/util/List;", "getStartYear", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SemesterYearGroup {

    @NotNull
    private final String endYear;

    @NotNull
    private final List<SemesterInfo> semesters;

    @NotNull
    private final String startYear;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SemesterYearGroup copy$default(SemesterYearGroup semesterYearGroup, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = semesterYearGroup.startYear;
        }
        if ((i & 2) != 0) {
            str2 = semesterYearGroup.endYear;
        }
        if ((i & 4) != 0) {
            list = semesterYearGroup.semesters;
        }
        return semesterYearGroup.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartYear() {
        return this.startYear;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndYear() {
        return this.endYear;
    }

    @NotNull
    public final List<SemesterInfo> component3() {
        return this.semesters;
    }

    @NotNull
    public final SemesterYearGroup copy(@NotNull String startYear, @NotNull String endYear, @NotNull List<SemesterInfo> semesters) {
        Intrinsics.checkNotNullParameter(startYear, "startYear");
        Intrinsics.checkNotNullParameter(endYear, "endYear");
        Intrinsics.checkNotNullParameter(semesters, "semesters");
        return new SemesterYearGroup(startYear, endYear, semesters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterYearGroup)) {
            return false;
        }
        SemesterYearGroup semesterYearGroup = (SemesterYearGroup) other;
        return Intrinsics.areEqual(this.startYear, semesterYearGroup.startYear) && Intrinsics.areEqual(this.endYear, semesterYearGroup.endYear) && Intrinsics.areEqual(this.semesters, semesterYearGroup.semesters);
    }

    public int hashCode() {
        return (((this.startYear.hashCode() * 31) + this.endYear.hashCode()) * 31) + this.semesters.hashCode();
    }

    @NotNull
    public String toString() {
        return "SemesterYearGroup(startYear=" + this.startYear + ", endYear=" + this.endYear + ", semesters=" + this.semesters + DinamicTokenizer.TokenRPR;
    }

    public SemesterYearGroup(@NotNull String startYear, @NotNull String endYear, @NotNull List<SemesterInfo> semesters) {
        Intrinsics.checkNotNullParameter(startYear, "startYear");
        Intrinsics.checkNotNullParameter(endYear, "endYear");
        Intrinsics.checkNotNullParameter(semesters, "semesters");
        this.startYear = startYear;
        this.endYear = endYear;
        this.semesters = semesters;
    }

    @NotNull
    public final String getStartYear() {
        return this.startYear;
    }

    @NotNull
    public final String getEndYear() {
        return this.endYear;
    }

    @NotNull
    public final List<SemesterInfo> getSemesters() {
        return this.semesters;
    }
}
