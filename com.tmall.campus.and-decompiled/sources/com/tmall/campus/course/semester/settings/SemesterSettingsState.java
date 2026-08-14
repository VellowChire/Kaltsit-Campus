package com.tmall.campus.course.semester.settings;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterSettingsState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b¢\u0006\u0002\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J³\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\bHÆ\u0001J\u0013\u00109\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\fHÖ\u0001J\t\u0010<\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\"R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/course/semester/settings/SemesterSettingsState;", "", "isLoading", "", "currentSemester", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "yearData", "", "", "monthData", "dayData", "yearPosition", "", "monthPosition", "dayPosition", "weekDisplayText", "isConfirmButtonEnabled", "confirmButtonText", "confirmButtonBackgroundRes", "confirmButtonTextColor", ErrorMessageInfo.KEY, "successMessage", "(ZLcom/tmall/campus/course/semester/bean/SemesterInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIILjava/lang/String;ZLjava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getConfirmButtonBackgroundRes", "()I", "getConfirmButtonText", "()Ljava/lang/String;", "getConfirmButtonTextColor", "getCurrentSemester", "()Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "getDayData", "()Ljava/util/List;", "getDayPosition", "getErrorMessage", "()Z", "getMonthData", "getMonthPosition", "getSuccessMessage", "getWeekDisplayText", "getYearData", "getYearPosition", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SemesterSettingsState {
    private final int confirmButtonBackgroundRes;

    @NotNull
    private final String confirmButtonText;
    private final int confirmButtonTextColor;

    @Nullable
    private final SemesterInfo currentSemester;

    @NotNull
    private final List<String> dayData;
    private final int dayPosition;

    @NotNull
    private final String errorMessage;
    private final boolean isConfirmButtonEnabled;
    private final boolean isLoading;

    @NotNull
    private final List<String> monthData;
    private final int monthPosition;

    @NotNull
    private final String successMessage;

    @NotNull
    private final String weekDisplayText;

    @NotNull
    private final List<String> yearData;
    private final int yearPosition;

    public SemesterSettingsState() {
        this(false, null, null, null, null, 0, 0, 0, null, false, null, 0, 0, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsConfirmButtonEnabled() {
        return this.isConfirmButtonEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getConfirmButtonBackgroundRes() {
        return this.confirmButtonBackgroundRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getConfirmButtonTextColor() {
        return this.confirmButtonTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SemesterInfo getCurrentSemester() {
        return this.currentSemester;
    }

    @NotNull
    public final List<String> component3() {
        return this.yearData;
    }

    @NotNull
    public final List<String> component4() {
        return this.monthData;
    }

    @NotNull
    public final List<String> component5() {
        return this.dayData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getYearPosition() {
        return this.yearPosition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMonthPosition() {
        return this.monthPosition;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDayPosition() {
        return this.dayPosition;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWeekDisplayText() {
        return this.weekDisplayText;
    }

    @NotNull
    public final SemesterSettingsState copy(boolean isLoading, @Nullable SemesterInfo currentSemester, @NotNull List<String> yearData, @NotNull List<String> monthData, @NotNull List<String> dayData, int yearPosition, int monthPosition, int dayPosition, @NotNull String weekDisplayText, boolean isConfirmButtonEnabled, @NotNull String confirmButtonText, int confirmButtonBackgroundRes, int confirmButtonTextColor, @NotNull String errorMessage, @NotNull String successMessage) {
        Intrinsics.checkNotNullParameter(yearData, "yearData");
        Intrinsics.checkNotNullParameter(monthData, "monthData");
        Intrinsics.checkNotNullParameter(dayData, "dayData");
        Intrinsics.checkNotNullParameter(weekDisplayText, "weekDisplayText");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        return new SemesterSettingsState(isLoading, currentSemester, yearData, monthData, dayData, yearPosition, monthPosition, dayPosition, weekDisplayText, isConfirmButtonEnabled, confirmButtonText, confirmButtonBackgroundRes, confirmButtonTextColor, errorMessage, successMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterSettingsState)) {
            return false;
        }
        SemesterSettingsState semesterSettingsState = (SemesterSettingsState) other;
        return this.isLoading == semesterSettingsState.isLoading && Intrinsics.areEqual(this.currentSemester, semesterSettingsState.currentSemester) && Intrinsics.areEqual(this.yearData, semesterSettingsState.yearData) && Intrinsics.areEqual(this.monthData, semesterSettingsState.monthData) && Intrinsics.areEqual(this.dayData, semesterSettingsState.dayData) && this.yearPosition == semesterSettingsState.yearPosition && this.monthPosition == semesterSettingsState.monthPosition && this.dayPosition == semesterSettingsState.dayPosition && Intrinsics.areEqual(this.weekDisplayText, semesterSettingsState.weekDisplayText) && this.isConfirmButtonEnabled == semesterSettingsState.isConfirmButtonEnabled && Intrinsics.areEqual(this.confirmButtonText, semesterSettingsState.confirmButtonText) && this.confirmButtonBackgroundRes == semesterSettingsState.confirmButtonBackgroundRes && this.confirmButtonTextColor == semesterSettingsState.confirmButtonTextColor && Intrinsics.areEqual(this.errorMessage, semesterSettingsState.errorMessage) && Intrinsics.areEqual(this.successMessage, semesterSettingsState.successMessage);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        SemesterInfo semesterInfo = this.currentSemester;
        return ((((((((((((((((((((((((((iHashCode + (semesterInfo == null ? 0 : semesterInfo.hashCode())) * 31) + this.yearData.hashCode()) * 31) + this.monthData.hashCode()) * 31) + this.dayData.hashCode()) * 31) + Integer.hashCode(this.yearPosition)) * 31) + Integer.hashCode(this.monthPosition)) * 31) + Integer.hashCode(this.dayPosition)) * 31) + this.weekDisplayText.hashCode()) * 31) + Boolean.hashCode(this.isConfirmButtonEnabled)) * 31) + this.confirmButtonText.hashCode()) * 31) + Integer.hashCode(this.confirmButtonBackgroundRes)) * 31) + Integer.hashCode(this.confirmButtonTextColor)) * 31) + this.errorMessage.hashCode()) * 31) + this.successMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "SemesterSettingsState(isLoading=" + this.isLoading + ", currentSemester=" + this.currentSemester + ", yearData=" + this.yearData + ", monthData=" + this.monthData + ", dayData=" + this.dayData + ", yearPosition=" + this.yearPosition + ", monthPosition=" + this.monthPosition + ", dayPosition=" + this.dayPosition + ", weekDisplayText=" + this.weekDisplayText + ", isConfirmButtonEnabled=" + this.isConfirmButtonEnabled + ", confirmButtonText=" + this.confirmButtonText + ", confirmButtonBackgroundRes=" + this.confirmButtonBackgroundRes + ", confirmButtonTextColor=" + this.confirmButtonTextColor + ", errorMessage=" + this.errorMessage + ", successMessage=" + this.successMessage + DinamicTokenizer.TokenRPR;
    }

    public SemesterSettingsState(boolean z, @Nullable SemesterInfo semesterInfo, @NotNull List<String> yearData, @NotNull List<String> monthData, @NotNull List<String> dayData, int i, int i2, int i3, @NotNull String weekDisplayText, boolean z2, @NotNull String confirmButtonText, int i4, int i5, @NotNull String errorMessage, @NotNull String successMessage) {
        Intrinsics.checkNotNullParameter(yearData, "yearData");
        Intrinsics.checkNotNullParameter(monthData, "monthData");
        Intrinsics.checkNotNullParameter(dayData, "dayData");
        Intrinsics.checkNotNullParameter(weekDisplayText, "weekDisplayText");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        this.isLoading = z;
        this.currentSemester = semesterInfo;
        this.yearData = yearData;
        this.monthData = monthData;
        this.dayData = dayData;
        this.yearPosition = i;
        this.monthPosition = i2;
        this.dayPosition = i3;
        this.weekDisplayText = weekDisplayText;
        this.isConfirmButtonEnabled = z2;
        this.confirmButtonText = confirmButtonText;
        this.confirmButtonBackgroundRes = i4;
        this.confirmButtonTextColor = i5;
        this.errorMessage = errorMessage;
        this.successMessage = successMessage;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @Nullable
    public final SemesterInfo getCurrentSemester() {
        return this.currentSemester;
    }

    public /* synthetic */ SemesterSettingsState(boolean z, SemesterInfo semesterInfo, List list, List list2, List list3, int i, int i2, int i3, String str, boolean z2, String str2, int i4, int i5, String str3, String str4, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z, (i6 & 2) != 0 ? null : semesterInfo, (i6 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i6 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i6 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3, (i6 & 32) != 0 ? 0 : i, (i6 & 64) != 0 ? 0 : i2, (i6 & 128) != 0 ? 0 : i3, (i6 & 256) != 0 ? "" : str, (i6 & 512) != 0 ? true : z2, (i6 & 1024) != 0 ? "确认" : str2, (i6 & 2048) != 0 ? 0 : i4, (i6 & 4096) == 0 ? i5 : 0, (i6 & 8192) != 0 ? "" : str3, (i6 & 16384) == 0 ? str4 : "");
    }

    @NotNull
    public final List<String> getYearData() {
        return this.yearData;
    }

    @NotNull
    public final List<String> getMonthData() {
        return this.monthData;
    }

    @NotNull
    public final List<String> getDayData() {
        return this.dayData;
    }

    public final int getYearPosition() {
        return this.yearPosition;
    }

    public final int getMonthPosition() {
        return this.monthPosition;
    }

    public final int getDayPosition() {
        return this.dayPosition;
    }

    @NotNull
    public final String getWeekDisplayText() {
        return this.weekDisplayText;
    }

    public final boolean isConfirmButtonEnabled() {
        return this.isConfirmButtonEnabled;
    }

    @NotNull
    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final int getConfirmButtonBackgroundRes() {
        return this.confirmButtonBackgroundRes;
    }

    public final int getConfirmButtonTextColor() {
        return this.confirmButtonTextColor;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getSuccessMessage() {
        return this.successMessage;
    }
}
