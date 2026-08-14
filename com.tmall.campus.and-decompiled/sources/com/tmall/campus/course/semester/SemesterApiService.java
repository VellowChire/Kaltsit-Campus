package com.tmall.campus.course.semester;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.course.semester.bean.SemesterDeleteInfo;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.semester.bean.SemesterQueryInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0006H'¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00022\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0014\u001a\u00020\rH'¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterApiService;", "", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/semester/bean/SemesterQueryInfo;", "querySemesters", "()Lcom/tmall/campus/apicenter/APICall;", "", "startYear", "endYear", "term", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "createSemester", "(III)Lcom/tmall/campus/apicenter/APICall;", "", "semesterId", "", "isDeleteSemester", "Lcom/tmall/campus/course/semester/bean/SemesterDeleteInfo;", "deleteSemester", "(Ljava/lang/String;Z)Lcom/tmall/campus/apicenter/APICall;", "startDate", "updateSemester", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface SemesterApiService {
    @API(value = "mtop.tmall.campus.content.user.course.semester.create", version = "1.0")
    @Nullable
    APICall<SemesterInfo> createSemester(@Field("startYear") int startYear, @Field("endYear") int endYear, @Field("term") int term);

    @API(value = "mtop.tmall.campus.content.user.course.semester.delete", version = "1.0")
    @Nullable
    APICall<SemesterDeleteInfo> deleteSemester(@Field("semesterId") @NotNull String semesterId, @Field("isDeleteSemester") boolean isDeleteSemester);

    @API(value = "mtop.tmall.campus.content.user.course.semester.query", version = "1.0")
    @Nullable
    APICall<SemesterQueryInfo> querySemesters();

    @API(value = "mtop.tmall.campus.content.user.course.semester.update", version = "1.0")
    @Nullable
    APICall<SemesterInfo> updateSemester(@Field("semesterId") @NotNull String semesterId, @Field("startDate") @NotNull String startDate);
}
