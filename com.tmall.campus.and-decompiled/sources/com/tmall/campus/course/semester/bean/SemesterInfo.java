package com.tmall.campus.course.semester.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\"\u001a\u00020\tHÆ\u0003J^\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010$J\t\u0010%\u001a\u00020&HÖ\u0001J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020&HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0019\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020&HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\r¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "Landroid/os/Parcelable;", "id", "", "startYear", "term", "endYear", "startDate", "hasCourse", "", "isSelected", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "getEndYear", "()Ljava/lang/String;", "getHasCourse", "()Ljava/lang/Boolean;", "setHasCourse", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getId", "()Z", "setSelected", "(Z)V", "getStartDate", "setStartDate", "(Ljava/lang/String;)V", "getStartYear", "getTerm", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "describeContents", "", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SemesterInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SemesterInfo> CREATOR = new Creator();

    @Nullable
    private final String endYear;

    @Nullable
    private Boolean hasCourse;

    @NotNull
    private final String id;
    private boolean isSelected;

    @Nullable
    private String startDate;

    @Nullable
    private final String startYear;

    @Nullable
    private final String term;

    /* JADX INFO: compiled from: SemesterInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<SemesterInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SemesterInfo createFromParcel(@NotNull Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new SemesterInfo(string, string2, string3, string4, string5, boolValueOf, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SemesterInfo[] newArray(int i) {
            return new SemesterInfo[i];
        }
    }

    public static /* synthetic */ SemesterInfo copy$default(SemesterInfo semesterInfo, String str, String str2, String str3, String str4, String str5, Boolean bool, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = semesterInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = semesterInfo.startYear;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = semesterInfo.term;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = semesterInfo.endYear;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = semesterInfo.startDate;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            bool = semesterInfo.hasCourse;
        }
        Boolean bool2 = bool;
        if ((i & 64) != 0) {
            z = semesterInfo.isSelected;
        }
        return semesterInfo.copy(str, str6, str7, str8, str9, bool2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartYear() {
        return this.startYear;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTerm() {
        return this.term;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndYear() {
        return this.endYear;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasCourse() {
        return this.hasCourse;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    public final SemesterInfo copy(@NotNull String id, @Nullable String startYear, @Nullable String term, @Nullable String endYear, @Nullable String startDate, @Nullable Boolean hasCourse, boolean isSelected) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new SemesterInfo(id, startYear, term, endYear, startDate, hasCourse, isSelected);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterInfo)) {
            return false;
        }
        SemesterInfo semesterInfo = (SemesterInfo) other;
        return Intrinsics.areEqual(this.id, semesterInfo.id) && Intrinsics.areEqual(this.startYear, semesterInfo.startYear) && Intrinsics.areEqual(this.term, semesterInfo.term) && Intrinsics.areEqual(this.endYear, semesterInfo.endYear) && Intrinsics.areEqual(this.startDate, semesterInfo.startDate) && Intrinsics.areEqual(this.hasCourse, semesterInfo.hasCourse) && this.isSelected == semesterInfo.isSelected;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.startYear;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.term;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endYear;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.startDate;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.hasCourse;
        return ((iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelected);
    }

    @NotNull
    public String toString() {
        return "SemesterInfo(id=" + this.id + ", startYear=" + this.startYear + ", term=" + this.term + ", endYear=" + this.endYear + ", startDate=" + this.startDate + ", hasCourse=" + this.hasCourse + ", isSelected=" + this.isSelected + DinamicTokenizer.TokenRPR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        ?? BooleanValue;
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.startYear);
        parcel.writeString(this.term);
        parcel.writeString(this.endYear);
        parcel.writeString(this.startDate);
        Boolean bool = this.hasCourse;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            parcel.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        parcel.writeInt(BooleanValue);
        parcel.writeInt(this.isSelected ? 1 : 0);
    }

    public SemesterInfo(@NotNull String id, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.startYear = str;
        this.term = str2;
        this.endYear = str3;
        this.startDate = str4;
        this.hasCourse = bool;
        this.isSelected = z;
    }

    public /* synthetic */ SemesterInfo(String str, String str2, String str3, String str4, String str5, Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, bool, (i & 64) != 0 ? false : z);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getStartYear() {
        return this.startYear;
    }

    @Nullable
    public final String getTerm() {
        return this.term;
    }

    @Nullable
    public final String getEndYear() {
        return this.endYear;
    }

    @Nullable
    public final String getStartDate() {
        return this.startDate;
    }

    public final void setStartDate(@Nullable String str) {
        this.startDate = str;
    }

    @Nullable
    public final Boolean getHasCourse() {
        return this.hasCourse;
    }

    public final void setHasCourse(@Nullable Boolean bool) {
        this.hasCourse = bool;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
