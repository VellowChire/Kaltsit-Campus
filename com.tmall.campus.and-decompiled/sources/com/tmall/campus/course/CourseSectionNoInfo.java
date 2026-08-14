package com.tmall.campus.course;

import androidx.annotation.Keep;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseSectionNoInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/course/CourseSectionNoInfo;", "", BQCCameraParam.VALUE_NO, "", "time", "", "(ILjava/lang/String;)V", "getNo", "()I", AtomString.ATOM_EXT_getTime, "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseSectionNoInfo {
    private final int no;

    @NotNull
    private final String time;

    public static /* synthetic */ CourseSectionNoInfo copy$default(CourseSectionNoInfo courseSectionNoInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = courseSectionNoInfo.no;
        }
        if ((i2 & 2) != 0) {
            str = courseSectionNoInfo.time;
        }
        return courseSectionNoInfo.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNo() {
        return this.no;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final CourseSectionNoInfo copy(int no, @NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return new CourseSectionNoInfo(no, time);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseSectionNoInfo)) {
            return false;
        }
        CourseSectionNoInfo courseSectionNoInfo = (CourseSectionNoInfo) other;
        return this.no == courseSectionNoInfo.no && Intrinsics.areEqual(this.time, courseSectionNoInfo.time);
    }

    public int hashCode() {
        return (Integer.hashCode(this.no) * 31) + this.time.hashCode();
    }

    @NotNull
    public String toString() {
        return "CourseSectionNoInfo(no=" + this.no + ", time=" + this.time + DinamicTokenizer.TokenRPR;
    }

    public CourseSectionNoInfo(int i, @NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.no = i;
        this.time = time;
    }

    public final int getNo() {
        return this.no;
    }

    public /* synthetic */ CourseSectionNoInfo(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }
}
