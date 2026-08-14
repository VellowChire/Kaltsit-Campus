package com.tmall.campus.course.timetable;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0015\u001a\u00020\u0007J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u001f\u001a\u00020\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableInfo;", "", "id", "", "name", "createTime", "isDefault", "", "isUsing", "timeTableData", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)V", "getCreateTime", "()Ljava/lang/String;", "getId", "()Z", "getName", "getTimeTableData", "()Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "canDelete", "canEdit", "canUse", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "getFormattedCreateTime", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TimeTableInfo {

    @NotNull
    private final String createTime;

    @NotNull
    private final String id;
    private final boolean isDefault;
    private final boolean isUsing;

    @NotNull
    private final String name;

    @Nullable
    private final CourseTimeTableWrapper timeTableData;

    public static /* synthetic */ TimeTableInfo copy$default(TimeTableInfo timeTableInfo, String str, String str2, String str3, boolean z, boolean z2, CourseTimeTableWrapper courseTimeTableWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeTableInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = timeTableInfo.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = timeTableInfo.createTime;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = timeTableInfo.isDefault;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = timeTableInfo.isUsing;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            courseTimeTableWrapper = timeTableInfo.timeTableData;
        }
        return timeTableInfo.copy(str, str4, str5, z3, z4, courseTimeTableWrapper);
    }

    public final boolean canEdit() {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsUsing() {
        return this.isUsing;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CourseTimeTableWrapper getTimeTableData() {
        return this.timeTableData;
    }

    @NotNull
    public final TimeTableInfo copy(@NotNull String id, @NotNull String name, @NotNull String createTime, boolean isDefault, boolean isUsing, @Nullable CourseTimeTableWrapper timeTableData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        return new TimeTableInfo(id, name, createTime, isDefault, isUsing, timeTableData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeTableInfo)) {
            return false;
        }
        TimeTableInfo timeTableInfo = (TimeTableInfo) other;
        return Intrinsics.areEqual(this.id, timeTableInfo.id) && Intrinsics.areEqual(this.name, timeTableInfo.name) && Intrinsics.areEqual(this.createTime, timeTableInfo.createTime) && this.isDefault == timeTableInfo.isDefault && this.isUsing == timeTableInfo.isUsing && Intrinsics.areEqual(this.timeTableData, timeTableInfo.timeTableData);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.createTime.hashCode()) * 31) + Boolean.hashCode(this.isDefault)) * 31) + Boolean.hashCode(this.isUsing)) * 31;
        CourseTimeTableWrapper courseTimeTableWrapper = this.timeTableData;
        return iHashCode + (courseTimeTableWrapper == null ? 0 : courseTimeTableWrapper.hashCode());
    }

    @NotNull
    public String toString() {
        return "TimeTableInfo(id=" + this.id + ", name=" + this.name + ", createTime=" + this.createTime + ", isDefault=" + this.isDefault + ", isUsing=" + this.isUsing + ", timeTableData=" + this.timeTableData + DinamicTokenizer.TokenRPR;
    }

    public TimeTableInfo(@NotNull String id, @NotNull String name, @NotNull String createTime, boolean z, boolean z2, @Nullable CourseTimeTableWrapper courseTimeTableWrapper) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        this.id = id;
        this.name = name;
        this.createTime = createTime;
        this.isDefault = z;
        this.isUsing = z2;
        this.timeTableData = courseTimeTableWrapper;
    }

    public /* synthetic */ TimeTableInfo(String str, String str2, String str3, boolean z, boolean z2, CourseTimeTableWrapper courseTimeTableWrapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : courseTimeTableWrapper);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getCreateTime() {
        return this.createTime;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean isUsing() {
        return this.isUsing;
    }

    @Nullable
    public final CourseTimeTableWrapper getTimeTableData() {
        return this.timeTableData;
    }

    @NotNull
    public final String getFormattedCreateTime() {
        try {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.createTime);
            if (longOrNull == null) {
                return this.createTime;
            }
            String str = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault()).format(new Date(longOrNull.longValue()));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return this.createTime;
        }
    }

    public final boolean canUse() {
        return !this.isUsing;
    }

    public final boolean canDelete() {
        return (this.isDefault || this.isUsing) ? false : true;
    }
}
