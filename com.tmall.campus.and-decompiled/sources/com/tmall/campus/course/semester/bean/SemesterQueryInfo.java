package com.tmall.campus.course.semester.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterQueryInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/course/semester/bean/SemesterQueryInfo;", "", "userSemesterList", "", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "(Ljava/util/List;)V", "getUserSemesterList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SemesterQueryInfo {

    @Nullable
    private final List<SemesterInfo> userSemesterList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SemesterQueryInfo copy$default(SemesterQueryInfo semesterQueryInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = semesterQueryInfo.userSemesterList;
        }
        return semesterQueryInfo.copy(list);
    }

    @Nullable
    public final List<SemesterInfo> component1() {
        return this.userSemesterList;
    }

    @NotNull
    public final SemesterQueryInfo copy(@Nullable List<SemesterInfo> userSemesterList) {
        return new SemesterQueryInfo(userSemesterList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SemesterQueryInfo) && Intrinsics.areEqual(this.userSemesterList, ((SemesterQueryInfo) other).userSemesterList);
    }

    public int hashCode() {
        List<SemesterInfo> list = this.userSemesterList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SemesterQueryInfo(userSemesterList=" + this.userSemesterList + DinamicTokenizer.TokenRPR;
    }

    public SemesterQueryInfo(@Nullable List<SemesterInfo> list) {
        this.userSemesterList = list;
    }

    @Nullable
    public final List<SemesterInfo> getUserSemesterList() {
        return this.userSemesterList;
    }
}
