package com.tmall.campus.course.home;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u0015\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0013J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00109\u001a\u00020\nHÆ\u0003J\t\u0010:\u001a\u00020\nHÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J§\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010>\u001a\u00020\nHÖ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020\nHÖ\u0001J\t\u0010D\u001a\u00020\u0006HÖ\u0001J\u0019\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\nHÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u0019R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.¨\u0006J"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseInfo;", "Landroid/os/Parcelable;", "id", "", "gmtCreate", "startYear", "", "endYear", "semester", "dayOfWeek", "", "sectionStart", "sectionEnd", "classroom", "weeks", "name", "teacher", "term", "semesterId", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClassroom", "()Ljava/lang/String;", "getDayOfWeek", "()I", "setDayOfWeek", "(I)V", "getEndYear", "getGmtCreate", "()J", "getId", "getName", "getSectionEnd", "setSectionEnd", "getSectionStart", "setSectionStart", "getSemester", "getSemesterId", "getStartYear", "getTeacher", "getTerm", "weekArray", "", "getWeekArray", "()[I", "getWeeks", "setWeeks", "(Ljava/lang/String;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCourseInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseInfo.kt\ncom/tmall/campus/course/home/CourseInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1603#2,9:30\n1855#2:39\n1856#2:41\n1612#2:42\n1#3:40\n*S KotlinDebug\n*F\n+ 1 CourseInfo.kt\ncom/tmall/campus/course/home/CourseInfo\n*L\n26#1:30,9\n26#1:39\n26#1:41\n26#1:42\n26#1:40\n*E\n"})
public final /* data */ class CourseInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CourseInfo> CREATOR = new Creator();

    @Nullable
    private final String classroom;
    private int dayOfWeek;

    @Nullable
    private final String endYear;
    private final long gmtCreate;
    private final long id;

    @Nullable
    private final String name;
    private int sectionEnd;
    private int sectionStart;

    @Nullable
    private final String semester;

    @Nullable
    private final String semesterId;

    @Nullable
    private final String startYear;

    @Nullable
    private final String teacher;

    @Nullable
    private final String term;

    @Nullable
    private String weeks;

    /* JADX INFO: compiled from: CourseInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<CourseInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CourseInfo(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseInfo[] newArray(int i) {
            return new CourseInfo[i];
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getWeeks() {
        return this.weeks;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTeacher() {
        return this.teacher;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTerm() {
        return this.term;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSemesterId() {
        return this.semesterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartYear() {
        return this.startYear;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndYear() {
        return this.endYear;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSemester() {
        return this.semester;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSectionStart() {
        return this.sectionStart;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSectionEnd() {
        return this.sectionEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClassroom() {
        return this.classroom;
    }

    @NotNull
    public final CourseInfo copy(long id, long gmtCreate, @Nullable String startYear, @Nullable String endYear, @Nullable String semester, int dayOfWeek, int sectionStart, int sectionEnd, @Nullable String classroom, @Nullable String weeks, @Nullable String name, @Nullable String teacher, @Nullable String term, @Nullable String semesterId) {
        return new CourseInfo(id, gmtCreate, startYear, endYear, semester, dayOfWeek, sectionStart, sectionEnd, classroom, weeks, name, teacher, term, semesterId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseInfo)) {
            return false;
        }
        CourseInfo courseInfo = (CourseInfo) other;
        return this.id == courseInfo.id && this.gmtCreate == courseInfo.gmtCreate && Intrinsics.areEqual(this.startYear, courseInfo.startYear) && Intrinsics.areEqual(this.endYear, courseInfo.endYear) && Intrinsics.areEqual(this.semester, courseInfo.semester) && this.dayOfWeek == courseInfo.dayOfWeek && this.sectionStart == courseInfo.sectionStart && this.sectionEnd == courseInfo.sectionEnd && Intrinsics.areEqual(this.classroom, courseInfo.classroom) && Intrinsics.areEqual(this.weeks, courseInfo.weeks) && Intrinsics.areEqual(this.name, courseInfo.name) && Intrinsics.areEqual(this.teacher, courseInfo.teacher) && Intrinsics.areEqual(this.term, courseInfo.term) && Intrinsics.areEqual(this.semesterId, courseInfo.semesterId);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + Long.hashCode(this.gmtCreate)) * 31;
        String str = this.startYear;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endYear;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.semester;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.dayOfWeek)) * 31) + Integer.hashCode(this.sectionStart)) * 31) + Integer.hashCode(this.sectionEnd)) * 31;
        String str4 = this.classroom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.weeks;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.teacher;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.term;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.semesterId;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CourseInfo(id=" + this.id + ", gmtCreate=" + this.gmtCreate + ", startYear=" + this.startYear + ", endYear=" + this.endYear + ", semester=" + this.semester + ", dayOfWeek=" + this.dayOfWeek + ", sectionStart=" + this.sectionStart + ", sectionEnd=" + this.sectionEnd + ", classroom=" + this.classroom + ", weeks=" + this.weeks + ", name=" + this.name + ", teacher=" + this.teacher + ", term=" + this.term + ", semesterId=" + this.semesterId + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeLong(this.id);
        parcel.writeLong(this.gmtCreate);
        parcel.writeString(this.startYear);
        parcel.writeString(this.endYear);
        parcel.writeString(this.semester);
        parcel.writeInt(this.dayOfWeek);
        parcel.writeInt(this.sectionStart);
        parcel.writeInt(this.sectionEnd);
        parcel.writeString(this.classroom);
        parcel.writeString(this.weeks);
        parcel.writeString(this.name);
        parcel.writeString(this.teacher);
        parcel.writeString(this.term);
        parcel.writeString(this.semesterId);
    }

    public CourseInfo(long j, long j2, @Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.id = j;
        this.gmtCreate = j2;
        this.startYear = str;
        this.endYear = str2;
        this.semester = str3;
        this.dayOfWeek = i;
        this.sectionStart = i2;
        this.sectionEnd = i3;
        this.classroom = str4;
        this.weeks = str5;
        this.name = str6;
        this.teacher = str7;
        this.term = str8;
        this.semesterId = str9;
    }

    public /* synthetic */ CourseInfo(long j, long j2, String str, String str2, String str3, int i, int i2, int i3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, str, str2, str3, i, i2, i3, str4, str5, str6, str7, (i4 & 4096) != 0 ? null : str8, (i4 & 8192) != 0 ? null : str9);
    }

    public final long getId() {
        return this.id;
    }

    public final long getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    public final String getStartYear() {
        return this.startYear;
    }

    @Nullable
    public final String getEndYear() {
        return this.endYear;
    }

    @Nullable
    public final String getSemester() {
        return this.semester;
    }

    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final void setDayOfWeek(int i) {
        this.dayOfWeek = i;
    }

    public final int getSectionStart() {
        return this.sectionStart;
    }

    public final void setSectionStart(int i) {
        this.sectionStart = i;
    }

    public final int getSectionEnd() {
        return this.sectionEnd;
    }

    public final void setSectionEnd(int i) {
        this.sectionEnd = i;
    }

    @Nullable
    public final String getClassroom() {
        return this.classroom;
    }

    @Nullable
    public final String getWeeks() {
        return this.weeks;
    }

    public final void setWeeks(@Nullable String str) {
        this.weeks = str;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getTeacher() {
        return this.teacher;
    }

    @Nullable
    public final String getTerm() {
        return this.term;
    }

    @Nullable
    public final String getSemesterId() {
        return this.semesterId;
    }

    @NotNull
    public final int[] getWeekArray() {
        List listSplit$default;
        int[] intArray;
        String str = this.weeks;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{TextNode.PADDING_TEXT}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
            if (listSorted != null && (intArray = CollectionsKt___CollectionsKt.toIntArray(listSorted)) != null) {
                return intArray;
            }
        }
        return new int[0];
    }
}
