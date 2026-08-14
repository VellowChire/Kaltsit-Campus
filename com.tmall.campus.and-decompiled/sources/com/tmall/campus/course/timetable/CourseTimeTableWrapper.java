package com.tmall.campus.course.timetable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseTimeTableWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000eJ\\\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000e¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "Landroid/os/Parcelable;", "morningList", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "afternoonList", "eveningList", "sectionDuration", "", "breakDuration", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAfternoonList", "()Ljava/util/List;", "getBreakDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEveningList", "getMorningList", "getSectionDuration", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseTimeTableWrapper implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CourseTimeTableWrapper> CREATOR = new Creator();

    @Nullable
    private final List<CourseTimeTableItem> afternoonList;

    @Nullable
    private final Integer breakDuration;

    @Nullable
    private final List<CourseTimeTableItem> eveningList;

    @Nullable
    private final List<CourseTimeTableItem> morningList;

    @Nullable
    private final Integer sectionDuration;

    /* JADX INFO: compiled from: CourseTimeTableWrapper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<CourseTimeTableWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseTimeTableWrapper createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList4.add(CourseTimeTableItem.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList4;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList5.add(CourseTimeTableItem.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList5;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i5 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList6.add(CourseTimeTableItem.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList6;
            }
            return new CourseTimeTableWrapper(arrayList, arrayList2, arrayList3, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseTimeTableWrapper[] newArray(int i) {
            return new CourseTimeTableWrapper[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CourseTimeTableWrapper copy$default(CourseTimeTableWrapper courseTimeTableWrapper, List list, List list2, List list3, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = courseTimeTableWrapper.morningList;
        }
        if ((i & 2) != 0) {
            list2 = courseTimeTableWrapper.afternoonList;
        }
        List list4 = list2;
        if ((i & 4) != 0) {
            list3 = courseTimeTableWrapper.eveningList;
        }
        List list5 = list3;
        if ((i & 8) != 0) {
            num = courseTimeTableWrapper.sectionDuration;
        }
        Integer num3 = num;
        if ((i & 16) != 0) {
            num2 = courseTimeTableWrapper.breakDuration;
        }
        return courseTimeTableWrapper.copy(list, list4, list5, num3, num2);
    }

    @Nullable
    public final List<CourseTimeTableItem> component1() {
        return this.morningList;
    }

    @Nullable
    public final List<CourseTimeTableItem> component2() {
        return this.afternoonList;
    }

    @Nullable
    public final List<CourseTimeTableItem> component3() {
        return this.eveningList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSectionDuration() {
        return this.sectionDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBreakDuration() {
        return this.breakDuration;
    }

    @NotNull
    public final CourseTimeTableWrapper copy(@Nullable List<CourseTimeTableItem> morningList, @Nullable List<CourseTimeTableItem> afternoonList, @Nullable List<CourseTimeTableItem> eveningList, @Nullable Integer sectionDuration, @Nullable Integer breakDuration) {
        return new CourseTimeTableWrapper(morningList, afternoonList, eveningList, sectionDuration, breakDuration);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseTimeTableWrapper)) {
            return false;
        }
        CourseTimeTableWrapper courseTimeTableWrapper = (CourseTimeTableWrapper) other;
        return Intrinsics.areEqual(this.morningList, courseTimeTableWrapper.morningList) && Intrinsics.areEqual(this.afternoonList, courseTimeTableWrapper.afternoonList) && Intrinsics.areEqual(this.eveningList, courseTimeTableWrapper.eveningList) && Intrinsics.areEqual(this.sectionDuration, courseTimeTableWrapper.sectionDuration) && Intrinsics.areEqual(this.breakDuration, courseTimeTableWrapper.breakDuration);
    }

    public int hashCode() {
        List<CourseTimeTableItem> list = this.morningList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<CourseTimeTableItem> list2 = this.afternoonList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CourseTimeTableItem> list3 = this.eveningList;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.sectionDuration;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.breakDuration;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CourseTimeTableWrapper(morningList=" + this.morningList + ", afternoonList=" + this.afternoonList + ", eveningList=" + this.eveningList + ", sectionDuration=" + this.sectionDuration + ", breakDuration=" + this.breakDuration + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<CourseTimeTableItem> list = this.morningList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<CourseTimeTableItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        List<CourseTimeTableItem> list2 = this.afternoonList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<CourseTimeTableItem> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(parcel, flags);
            }
        }
        List<CourseTimeTableItem> list3 = this.eveningList;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            Iterator<CourseTimeTableItem> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(parcel, flags);
            }
        }
        Integer num = this.sectionDuration;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.breakDuration;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
    }

    public CourseTimeTableWrapper(@Nullable List<CourseTimeTableItem> list, @Nullable List<CourseTimeTableItem> list2, @Nullable List<CourseTimeTableItem> list3, @Nullable Integer num, @Nullable Integer num2) {
        this.morningList = list;
        this.afternoonList = list2;
        this.eveningList = list3;
        this.sectionDuration = num;
        this.breakDuration = num2;
    }

    @Nullable
    public final List<CourseTimeTableItem> getMorningList() {
        return this.morningList;
    }

    @Nullable
    public final List<CourseTimeTableItem> getAfternoonList() {
        return this.afternoonList;
    }

    @Nullable
    public final List<CourseTimeTableItem> getEveningList() {
        return this.eveningList;
    }

    @Nullable
    public final Integer getSectionDuration() {
        return this.sectionDuration;
    }

    @Nullable
    public final Integer getBreakDuration() {
        return this.breakDuration;
    }
}
