package com.tmall.campus.course.edit;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.course.home.AITaskStatusResult;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.timetable.CourseTimeTableWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\r789:;<=>?@ABCJ\u0019\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJK\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0006H'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0006H'¢\u0006\u0004\b\u0015\u0010\nJ\u0019\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0002H'¢\u0006\u0004\b\u0017\u0010\u0005J7\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u0019H'¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\u001f\u0010\nJ7\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00022\b\b\u0001\u0010!\u001a\u00020 2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0006H'¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010\u00022\b\b\u0001\u0010!\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b%\u0010&J-\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\u00022\b\b\u0001\u0010'\u001a\u00020\u00062\b\b\u0001\u0010(\u001a\u00020 H'¢\u0006\u0004\b*\u0010+J-\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010\u00022\b\b\u0001\u0010'\u001a\u00020\u00062\b\b\u0001\u0010(\u001a\u00020 H'¢\u0006\u0004\b-\u0010+JK\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u00010\u00022\b\b\u0001\u0010.\u001a\u00020\u00192\b\b\u0001\u0010/\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u00100\u001a\u00020\u00062\b\b\u0001\u00101\u001a\u00020\u0006H'¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010\u0002H'¢\u0006\u0004\b6\u0010\u0005¨\u0006D"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService;", "", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "initSemester", "()Lcom/tmall/campus/apicenter/APICall;", "", "semesterId", "Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "getCourseData", "(Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "", "startYear", "endYear", "term", "timeSlots", "Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateResult;", "createCourse", "(IIILjava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "timeTable", "Lcom/tmall/campus/course/edit/CourseApiService$TimeTableSetResult;", "setTimeTable", "Lcom/tmall/campus/course/edit/CourseApiService$TimeTableQueryResult;", "queryTimeTable", "ossKey", "", "fromOther", "Lcom/tmall/campus/course/edit/CourseApiService$AIImportResult;", "importCourseByAI", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "getAITaskStatus", "", "courseId", "updateCourse", "(JLjava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/edit/CourseApiService$DeleteCourseResult;", "deleteCourse", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "shareHavanaId", "shareSemesterId", "Lcom/tmall/campus/course/edit/CourseApiService$CoursePreviewResponse;", "getCoursePreviewData", "(Ljava/lang/String;J)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseImportResult;", "importSharedCourseTable", "reminderEnabled", "reminderId", "type", "time", "Lcom/tmall/campus/course/edit/CourseApiService$CourseReminderResult;", "setCourseReminder", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseReminderStatus;", "getCourseReminderStatus", "AIImportResult", "CourseCreateRequest", "CourseCreateResult", "CourseImportResult", "CourseOperationResult", "CoursePreviewResponse", "CourseReminderResult", "CourseReminderStatus", "CourseTabResponse", "DeleteCourseResult", "TimeSlot", "TimeTableQueryResult", "TimeTableSetResult", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface CourseApiService {
    @API(value = "mtop.tmall.campus.content.user.course.add", version = "1.0")
    @Nullable
    APICall<CourseCreateResult> createCourse(@Field("startYear") int startYear, @Field("endYear") int endYear, @Field("term") int term, @Field("semesterId") @NotNull String semesterId, @Field("timeSlots") @NotNull String timeSlots);

    @API(value = "mtop.tmall.campus.content.user.course.delete", version = "1.0")
    @Nullable
    APICall<DeleteCourseResult> deleteCourse(@Field("courseId") @NotNull String courseId, @Field("semesterId") @NotNull String semesterId);

    @API(value = "mtop.tmall.campus.content.user.course.pop.get", version = "1.0")
    @Nullable
    APICall<AITaskStatusResult> getAITaskStatus(@Field("semesterId") @NotNull String semesterId);

    @API(value = "mtop.tmall.campus.content.user.course.tab.get", version = "1.0")
    @Nullable
    APICall<CourseTabResponse> getCourseData(@Field("semesterId") @NotNull String semesterId);

    @API(value = "mtop.tmall.campus.content.user.course.cipher.get", version = "1.0")
    @Nullable
    APICall<CoursePreviewResponse> getCoursePreviewData(@Field("shareHavanaId") @NotNull String shareHavanaId, @Field("shareSemesterId") long shareSemesterId);

    @API(value = "mtop.tmall.campus.content.user.course.semester.reminder.query", version = "1.0")
    @Nullable
    APICall<CourseReminderStatus> getCourseReminderStatus();

    @API(value = "mtop.tmall.campus.content.user.course.ai.import", version = "1.0")
    @Nullable
    APICall<AIImportResult> importCourseByAI(@Field("ossKey") @NotNull String ossKey, @Field("semesterId") @NotNull String semesterId, @Field("fromOther") boolean fromOther);

    @API(value = "mtop.tmall.campus.content.user.course.cipher.import", version = "1.0")
    @Nullable
    APICall<CourseImportResult> importSharedCourseTable(@Field("shareHavanaId") @NotNull String shareHavanaId, @Field("shareSemesterId") long shareSemesterId);

    @API(value = "mtop.tmall.campus.content.user.course.semester.init", version = "1.0")
    @Nullable
    APICall<SemesterInfo> initSemester();

    @API(value = "mtop.tmall.campus.content.user.course.time.table.query", version = "1.0")
    @Nullable
    APICall<TimeTableQueryResult> queryTimeTable();

    @API(method = "POST", value = "mtop.tmall.campus.content.user.course.semester.reminder.set", version = "1.0")
    @Nullable
    APICall<CourseReminderResult> setCourseReminder(@Field("reminderEnabled") boolean reminderEnabled, @Field("reminderId") @NotNull String reminderId, @Field("semesterId") @NotNull String semesterId, @Field("type") @NotNull String type, @Field("time") @NotNull String time);

    @API(value = "mtop.tmall.campus.content.user.course.time.table.set", version = "1.0")
    @Nullable
    APICall<TimeTableSetResult> setTimeTable(@Field("timeTable") @NotNull String timeTable);

    @API(method = "POST", value = "mtop.tmall.campus.content.user.course.edit", version = "1.0")
    @Nullable
    APICall<CourseCreateResult> updateCourse(@Field("courseId") long courseId, @Field("semesterId") @NotNull String semesterId, @Field("timeSlots") @NotNull String timeSlots);

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$TimeTableSetResult;", "", "success", "", "message", "", "(ZLjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TimeTableSetResult {

        @Nullable
        private final String message;
        private final boolean success;

        public static /* synthetic */ TimeTableSetResult copy$default(TimeTableSetResult timeTableSetResult, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = timeTableSetResult.success;
            }
            if ((i & 2) != 0) {
                str = timeTableSetResult.message;
            }
            return timeTableSetResult.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final TimeTableSetResult copy(boolean success, @Nullable String message) {
            return new TimeTableSetResult(success, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeTableSetResult)) {
                return false;
            }
            TimeTableSetResult timeTableSetResult = (TimeTableSetResult) other;
            return this.success == timeTableSetResult.success && Intrinsics.areEqual(this.message, timeTableSetResult.message);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TimeTableSetResult(success=" + this.success + ", message=" + this.message + DinamicTokenizer.TokenRPR;
        }

        public TimeTableSetResult(boolean z, @Nullable String str) {
            this.success = z;
            this.message = str;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$TimeTableQueryResult;", "", "timeTable", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "createTime", "", "(Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;Ljava/lang/String;)V", "getCreateTime", "()Ljava/lang/String;", "getTimeTable", "()Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TimeTableQueryResult {

        @Nullable
        private final String createTime;

        @Nullable
        private final CourseTimeTableWrapper timeTable;

        public static /* synthetic */ TimeTableQueryResult copy$default(TimeTableQueryResult timeTableQueryResult, CourseTimeTableWrapper courseTimeTableWrapper, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                courseTimeTableWrapper = timeTableQueryResult.timeTable;
            }
            if ((i & 2) != 0) {
                str = timeTableQueryResult.createTime;
            }
            return timeTableQueryResult.copy(courseTimeTableWrapper, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        @NotNull
        public final TimeTableQueryResult copy(@Nullable CourseTimeTableWrapper timeTable, @Nullable String createTime) {
            return new TimeTableQueryResult(timeTable, createTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeTableQueryResult)) {
                return false;
            }
            TimeTableQueryResult timeTableQueryResult = (TimeTableQueryResult) other;
            return Intrinsics.areEqual(this.timeTable, timeTableQueryResult.timeTable) && Intrinsics.areEqual(this.createTime, timeTableQueryResult.createTime);
        }

        public int hashCode() {
            CourseTimeTableWrapper courseTimeTableWrapper = this.timeTable;
            int iHashCode = (courseTimeTableWrapper == null ? 0 : courseTimeTableWrapper.hashCode()) * 31;
            String str = this.createTime;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TimeTableQueryResult(timeTable=" + this.timeTable + ", createTime=" + this.createTime + DinamicTokenizer.TokenRPR;
        }

        public TimeTableQueryResult(@Nullable CourseTimeTableWrapper courseTimeTableWrapper, @Nullable String str) {
            this.timeTable = courseTimeTableWrapper;
            this.createTime = str;
        }

        @Nullable
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }

        @Nullable
        public final String getCreateTime() {
            return this.createTime;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$AIImportResult;", "", "result", "", "(Z)V", "getResult", "()Z", "component1", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIImportResult {
        private final boolean result;

        public static /* synthetic */ AIImportResult copy$default(AIImportResult aIImportResult, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = aIImportResult.result;
            }
            return aIImportResult.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getResult() {
            return this.result;
        }

        @NotNull
        public final AIImportResult copy(boolean result) {
            return new AIImportResult(result);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AIImportResult) && this.result == ((AIImportResult) other).result;
        }

        public int hashCode() {
            return Boolean.hashCode(this.result);
        }

        @NotNull
        public String toString() {
            return "AIImportResult(result=" + this.result + DinamicTokenizer.TokenRPR;
        }

        public AIImportResult(boolean z) {
            this.result = z;
        }

        public final boolean getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseImportResult;", "", "result", "", "(Z)V", "getResult", "()Z", "component1", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseImportResult {
        private final boolean result;

        public static /* synthetic */ CourseImportResult copy$default(CourseImportResult courseImportResult, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = courseImportResult.result;
            }
            return courseImportResult.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getResult() {
            return this.result;
        }

        @NotNull
        public final CourseImportResult copy(boolean result) {
            return new CourseImportResult(result);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CourseImportResult) && this.result == ((CourseImportResult) other).result;
        }

        public int hashCode() {
            return Boolean.hashCode(this.result);
        }

        @NotNull
        public String toString() {
            return "CourseImportResult(result=" + this.result + DinamicTokenizer.TokenRPR;
        }

        public CourseImportResult(boolean z) {
            this.result = z;
        }

        public final boolean getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseReminderResult;", "", "success", "", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseReminderResult {
        private final boolean success;

        public static /* synthetic */ CourseReminderResult copy$default(CourseReminderResult courseReminderResult, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = courseReminderResult.success;
            }
            return courseReminderResult.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final CourseReminderResult copy(boolean success) {
            return new CourseReminderResult(success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CourseReminderResult) && this.success == ((CourseReminderResult) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        @NotNull
        public String toString() {
            return "CourseReminderResult(success=" + this.success + DinamicTokenizer.TokenRPR;
        }

        public CourseReminderResult(boolean z) {
            this.success = z;
        }

        public final boolean getSuccess() {
            return this.success;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseReminderStatus;", "", "reminderEnabled", "", "reminderId", "", "(ZLjava/lang/String;)V", "getReminderEnabled", "()Z", "getReminderId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseReminderStatus {
        private final boolean reminderEnabled;

        @NotNull
        private final String reminderId;

        public static /* synthetic */ CourseReminderStatus copy$default(CourseReminderStatus courseReminderStatus, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = courseReminderStatus.reminderEnabled;
            }
            if ((i & 2) != 0) {
                str = courseReminderStatus.reminderId;
            }
            return courseReminderStatus.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getReminderEnabled() {
            return this.reminderEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReminderId() {
            return this.reminderId;
        }

        @NotNull
        public final CourseReminderStatus copy(boolean reminderEnabled, @NotNull String reminderId) {
            Intrinsics.checkNotNullParameter(reminderId, "reminderId");
            return new CourseReminderStatus(reminderEnabled, reminderId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseReminderStatus)) {
                return false;
            }
            CourseReminderStatus courseReminderStatus = (CourseReminderStatus) other;
            return this.reminderEnabled == courseReminderStatus.reminderEnabled && Intrinsics.areEqual(this.reminderId, courseReminderStatus.reminderId);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.reminderEnabled) * 31) + this.reminderId.hashCode();
        }

        @NotNull
        public String toString() {
            return "CourseReminderStatus(reminderEnabled=" + this.reminderEnabled + ", reminderId=" + this.reminderId + DinamicTokenizer.TokenRPR;
        }

        public CourseReminderStatus(boolean z, @NotNull String reminderId) {
            Intrinsics.checkNotNullParameter(reminderId, "reminderId");
            this.reminderEnabled = z;
            this.reminderId = reminderId;
        }

        public final boolean getReminderEnabled() {
            return this.reminderEnabled;
        }

        @NotNull
        public final String getReminderId() {
            return this.reminderId;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jt\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CoursePreviewResponse;", "", "semesterId", "", "beginYear", "term", "endYear", "firstDay", "maxCount", "", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "timeTable", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)V", "getBeginYear", "()Ljava/lang/String;", "getCourseList", "()Ljava/util/List;", "getEndYear", "getFirstDay", "getMaxCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSemesterId", "getTerm", "getTimeTable", "()Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)Lcom/tmall/campus/course/edit/CourseApiService$CoursePreviewResponse;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CoursePreviewResponse {

        @Nullable
        private final String beginYear;

        @Nullable
        private final List<CourseInfo> courseList;

        @Nullable
        private final String endYear;

        @Nullable
        private final String firstDay;

        @Nullable
        private final Integer maxCount;

        @Nullable
        private final String semesterId;

        @Nullable
        private final String term;

        @Nullable
        private final CourseTimeTableWrapper timeTable;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSemesterId() {
            return this.semesterId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBeginYear() {
            return this.beginYear;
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
        public final String getFirstDay() {
            return this.firstDay;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getMaxCount() {
            return this.maxCount;
        }

        @Nullable
        public final List<CourseInfo> component7() {
            return this.courseList;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }

        @NotNull
        public final CoursePreviewResponse copy(@Nullable String semesterId, @Nullable String beginYear, @Nullable String term, @Nullable String endYear, @Nullable String firstDay, @Nullable Integer maxCount, @Nullable List<CourseInfo> courseList, @Nullable CourseTimeTableWrapper timeTable) {
            return new CoursePreviewResponse(semesterId, beginYear, term, endYear, firstDay, maxCount, courseList, timeTable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoursePreviewResponse)) {
                return false;
            }
            CoursePreviewResponse coursePreviewResponse = (CoursePreviewResponse) other;
            return Intrinsics.areEqual(this.semesterId, coursePreviewResponse.semesterId) && Intrinsics.areEqual(this.beginYear, coursePreviewResponse.beginYear) && Intrinsics.areEqual(this.term, coursePreviewResponse.term) && Intrinsics.areEqual(this.endYear, coursePreviewResponse.endYear) && Intrinsics.areEqual(this.firstDay, coursePreviewResponse.firstDay) && Intrinsics.areEqual(this.maxCount, coursePreviewResponse.maxCount) && Intrinsics.areEqual(this.courseList, coursePreviewResponse.courseList) && Intrinsics.areEqual(this.timeTable, coursePreviewResponse.timeTable);
        }

        public int hashCode() {
            String str = this.semesterId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.beginYear;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.term;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.endYear;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.firstDay;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num = this.maxCount;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            List<CourseInfo> list = this.courseList;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            CourseTimeTableWrapper courseTimeTableWrapper = this.timeTable;
            return iHashCode7 + (courseTimeTableWrapper != null ? courseTimeTableWrapper.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CoursePreviewResponse(semesterId=" + this.semesterId + ", beginYear=" + this.beginYear + ", term=" + this.term + ", endYear=" + this.endYear + ", firstDay=" + this.firstDay + ", maxCount=" + this.maxCount + ", courseList=" + this.courseList + ", timeTable=" + this.timeTable + DinamicTokenizer.TokenRPR;
        }

        public CoursePreviewResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable List<CourseInfo> list, @Nullable CourseTimeTableWrapper courseTimeTableWrapper) {
            this.semesterId = str;
            this.beginYear = str2;
            this.term = str3;
            this.endYear = str4;
            this.firstDay = str5;
            this.maxCount = num;
            this.courseList = list;
            this.timeTable = courseTimeTableWrapper;
        }

        @Nullable
        public final String getSemesterId() {
            return this.semesterId;
        }

        @Nullable
        public final String getBeginYear() {
            return this.beginYear;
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
        public final String getFirstDay() {
            return this.firstDay;
        }

        @Nullable
        public final Integer getMaxCount() {
            return this.maxCount;
        }

        @Nullable
        public final List<CourseInfo> getCourseList() {
            return this.courseList;
        }

        @Nullable
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateResult;", "", "success", "", "courses", "", "Lcom/tmall/campus/course/home/CourseInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getCourses", "()Ljava/util/List;", "getSuccess", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseCreateResult {

        @Nullable
        private final List<CourseInfo> courses;

        @NotNull
        private final String success;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CourseCreateResult copy$default(CourseCreateResult courseCreateResult, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = courseCreateResult.success;
            }
            if ((i & 2) != 0) {
                list = courseCreateResult.courses;
            }
            return courseCreateResult.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSuccess() {
            return this.success;
        }

        @Nullable
        public final List<CourseInfo> component2() {
            return this.courses;
        }

        @NotNull
        public final CourseCreateResult copy(@NotNull String success, @Nullable List<CourseInfo> courses) {
            Intrinsics.checkNotNullParameter(success, "success");
            return new CourseCreateResult(success, courses);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseCreateResult)) {
                return false;
            }
            CourseCreateResult courseCreateResult = (CourseCreateResult) other;
            return Intrinsics.areEqual(this.success, courseCreateResult.success) && Intrinsics.areEqual(this.courses, courseCreateResult.courses);
        }

        public int hashCode() {
            int iHashCode = this.success.hashCode() * 31;
            List<CourseInfo> list = this.courses;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "CourseCreateResult(success=" + this.success + ", courses=" + this.courses + DinamicTokenizer.TokenRPR;
        }

        public CourseCreateResult(@NotNull String success, @Nullable List<CourseInfo> list) {
            Intrinsics.checkNotNullParameter(success, "success");
            this.success = success;
            this.courses = list;
        }

        @NotNull
        public final String getSuccess() {
            return this.success;
        }

        @Nullable
        public final List<CourseInfo> getCourses() {
            return this.courses;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseOperationResult;", "", "success", "", "message", "", "(ZLjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseOperationResult {

        @Nullable
        private final String message;
        private final boolean success;

        public static /* synthetic */ CourseOperationResult copy$default(CourseOperationResult courseOperationResult, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = courseOperationResult.success;
            }
            if ((i & 2) != 0) {
                str = courseOperationResult.message;
            }
            return courseOperationResult.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final CourseOperationResult copy(boolean success, @Nullable String message) {
            return new CourseOperationResult(success, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseOperationResult)) {
                return false;
            }
            CourseOperationResult courseOperationResult = (CourseOperationResult) other;
            return this.success == courseOperationResult.success && Intrinsics.areEqual(this.message, courseOperationResult.message);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CourseOperationResult(success=" + this.success + ", message=" + this.message + DinamicTokenizer.TokenRPR;
        }

        public CourseOperationResult(boolean z, @Nullable String str) {
            this.success = z;
            this.message = str;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$DeleteCourseResult;", "", "success", "", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class DeleteCourseResult {
        private final boolean success;

        public static /* synthetic */ DeleteCourseResult copy$default(DeleteCourseResult deleteCourseResult, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = deleteCourseResult.success;
            }
            return deleteCourseResult.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final DeleteCourseResult copy(boolean success) {
            return new DeleteCourseResult(success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteCourseResult) && this.success == ((DeleteCourseResult) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        @NotNull
        public String toString() {
            return "DeleteCourseResult(success=" + this.success + DinamicTokenizer.TokenRPR;
        }

        public DeleteCourseResult(boolean z) {
            this.success = z;
        }

        public final boolean getSuccess() {
            return this.success;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003J\\\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010 J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0019\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "Landroid/os/Parcelable;", "term", "", "startYear", "", "endYear", "firstDay", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "timeTable", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)V", "getCourseList", "()Ljava/util/List;", "getEndYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFirstDay", "()Ljava/lang/String;", "getStartYear", "getTerm", "getTimeTable", "()Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;)Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseTabResponse implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<CourseTabResponse> CREATOR = new Creator();

        @Nullable
        private final List<CourseInfo> courseList;

        @Nullable
        private final Integer endYear;

        @Nullable
        private final String firstDay;

        @Nullable
        private final Integer startYear;

        @Nullable
        private final String term;

        @Nullable
        private final CourseTimeTableWrapper timeTable;

        /* JADX INFO: compiled from: CourseApiService.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<CourseTabResponse> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final CourseTabResponse createFromParcel(@NotNull Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList.add(CourseInfo.CREATOR.createFromParcel(parcel));
                    }
                }
                return new CourseTabResponse(string, numValueOf, numValueOf2, string2, arrayList, parcel.readInt() != 0 ? CourseTimeTableWrapper.CREATOR.createFromParcel(parcel) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final CourseTabResponse[] newArray(int i) {
                return new CourseTabResponse[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CourseTabResponse copy$default(CourseTabResponse courseTabResponse, String str, Integer num, Integer num2, String str2, List list, CourseTimeTableWrapper courseTimeTableWrapper, int i, Object obj) {
            if ((i & 1) != 0) {
                str = courseTabResponse.term;
            }
            if ((i & 2) != 0) {
                num = courseTabResponse.startYear;
            }
            Integer num3 = num;
            if ((i & 4) != 0) {
                num2 = courseTabResponse.endYear;
            }
            Integer num4 = num2;
            if ((i & 8) != 0) {
                str2 = courseTabResponse.firstDay;
            }
            String str3 = str2;
            if ((i & 16) != 0) {
                list = courseTabResponse.courseList;
            }
            List list2 = list;
            if ((i & 32) != 0) {
                courseTimeTableWrapper = courseTabResponse.timeTable;
            }
            return courseTabResponse.copy(str, num3, num4, str3, list2, courseTimeTableWrapper);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTerm() {
            return this.term;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getStartYear() {
            return this.startYear;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getEndYear() {
            return this.endYear;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFirstDay() {
            return this.firstDay;
        }

        @Nullable
        public final List<CourseInfo> component5() {
            return this.courseList;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }

        @NotNull
        public final CourseTabResponse copy(@Nullable String term, @Nullable Integer startYear, @Nullable Integer endYear, @Nullable String firstDay, @Nullable List<CourseInfo> courseList, @Nullable CourseTimeTableWrapper timeTable) {
            return new CourseTabResponse(term, startYear, endYear, firstDay, courseList, timeTable);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseTabResponse)) {
                return false;
            }
            CourseTabResponse courseTabResponse = (CourseTabResponse) other;
            return Intrinsics.areEqual(this.term, courseTabResponse.term) && Intrinsics.areEqual(this.startYear, courseTabResponse.startYear) && Intrinsics.areEqual(this.endYear, courseTabResponse.endYear) && Intrinsics.areEqual(this.firstDay, courseTabResponse.firstDay) && Intrinsics.areEqual(this.courseList, courseTabResponse.courseList) && Intrinsics.areEqual(this.timeTable, courseTabResponse.timeTable);
        }

        public int hashCode() {
            String str = this.term;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.startYear;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.endYear;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.firstDay;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<CourseInfo> list = this.courseList;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            CourseTimeTableWrapper courseTimeTableWrapper = this.timeTable;
            return iHashCode5 + (courseTimeTableWrapper != null ? courseTimeTableWrapper.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CourseTabResponse(term=" + this.term + ", startYear=" + this.startYear + ", endYear=" + this.endYear + ", firstDay=" + this.firstDay + ", courseList=" + this.courseList + ", timeTable=" + this.timeTable + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.term);
            Integer num = this.startYear;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Integer num2 = this.endYear;
            if (num2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            }
            parcel.writeString(this.firstDay);
            List<CourseInfo> list = this.courseList;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator<CourseInfo> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(parcel, flags);
                }
            }
            CourseTimeTableWrapper courseTimeTableWrapper = this.timeTable;
            if (courseTimeTableWrapper == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                courseTimeTableWrapper.writeToParcel(parcel, flags);
            }
        }

        public CourseTabResponse(@Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable List<CourseInfo> list, @Nullable CourseTimeTableWrapper courseTimeTableWrapper) {
            this.term = str;
            this.startYear = num;
            this.endYear = num2;
            this.firstDay = str2;
            this.courseList = list;
            this.timeTable = courseTimeTableWrapper;
        }

        @Nullable
        public final String getTerm() {
            return this.term;
        }

        @Nullable
        public final Integer getStartYear() {
            return this.startYear;
        }

        @Nullable
        public final Integer getEndYear() {
            return this.endYear;
        }

        @Nullable
        public final String getFirstDay() {
            return this.firstDay;
        }

        @Nullable
        public final List<CourseInfo> getCourseList() {
            return this.courseList;
        }

        @Nullable
        public final CourseTimeTableWrapper getTimeTable() {
            return this.timeTable;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateRequest;", "", "startYear", "", "endYear", "term", "timeSlots", "", "Lcom/tmall/campus/course/edit/CourseApiService$TimeSlot;", "(IIILjava/util/List;)V", "getEndYear", "()I", "getStartYear", "getTerm", "getTimeSlots", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseCreateRequest {
        private final int endYear;
        private final int startYear;
        private final int term;

        @NotNull
        private final List<TimeSlot> timeSlots;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CourseCreateRequest copy$default(CourseCreateRequest courseCreateRequest, int i, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = courseCreateRequest.startYear;
            }
            if ((i4 & 2) != 0) {
                i2 = courseCreateRequest.endYear;
            }
            if ((i4 & 4) != 0) {
                i3 = courseCreateRequest.term;
            }
            if ((i4 & 8) != 0) {
                list = courseCreateRequest.timeSlots;
            }
            return courseCreateRequest.copy(i, i2, i3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStartYear() {
            return this.startYear;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEndYear() {
            return this.endYear;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTerm() {
            return this.term;
        }

        @NotNull
        public final List<TimeSlot> component4() {
            return this.timeSlots;
        }

        @NotNull
        public final CourseCreateRequest copy(int startYear, int endYear, int term, @NotNull List<TimeSlot> timeSlots) {
            Intrinsics.checkNotNullParameter(timeSlots, "timeSlots");
            return new CourseCreateRequest(startYear, endYear, term, timeSlots);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseCreateRequest)) {
                return false;
            }
            CourseCreateRequest courseCreateRequest = (CourseCreateRequest) other;
            return this.startYear == courseCreateRequest.startYear && this.endYear == courseCreateRequest.endYear && this.term == courseCreateRequest.term && Intrinsics.areEqual(this.timeSlots, courseCreateRequest.timeSlots);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.startYear) * 31) + Integer.hashCode(this.endYear)) * 31) + Integer.hashCode(this.term)) * 31) + this.timeSlots.hashCode();
        }

        @NotNull
        public String toString() {
            return "CourseCreateRequest(startYear=" + this.startYear + ", endYear=" + this.endYear + ", term=" + this.term + ", timeSlots=" + this.timeSlots + DinamicTokenizer.TokenRPR;
        }

        public CourseCreateRequest(int i, int i2, int i3, @NotNull List<TimeSlot> timeSlots) {
            Intrinsics.checkNotNullParameter(timeSlots, "timeSlots");
            this.startYear = i;
            this.endYear = i2;
            this.term = i3;
            this.timeSlots = timeSlots;
        }

        public final int getStartYear() {
            return this.startYear;
        }

        public final int getEndYear() {
            return this.endYear;
        }

        public final int getTerm() {
            return this.term;
        }

        @NotNull
        public final List<TimeSlot> getTimeSlots() {
            return this.timeSlots;
        }
    }

    /* JADX INFO: compiled from: CourseApiService.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseApiService$TimeSlot;", "", "name", "", "sectionStart", "", "sectionEnd", "dayOfWeek", "weeks", "teacher", "classroom", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClassroom", "()Ljava/lang/String;", "getDayOfWeek", "()I", "getName", "getSectionEnd", "getSectionStart", "getTeacher", "getWeeks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TimeSlot {

        @NotNull
        private final String classroom;
        private final int dayOfWeek;

        @NotNull
        private final String name;
        private final int sectionEnd;
        private final int sectionStart;

        @NotNull
        private final String teacher;

        @NotNull
        private final String weeks;

        public static /* synthetic */ TimeSlot copy$default(TimeSlot timeSlot, String str, int i, int i2, int i3, String str2, String str3, String str4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = timeSlot.name;
            }
            if ((i4 & 2) != 0) {
                i = timeSlot.sectionStart;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = timeSlot.sectionEnd;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                i3 = timeSlot.dayOfWeek;
            }
            int i7 = i3;
            if ((i4 & 16) != 0) {
                str2 = timeSlot.weeks;
            }
            String str5 = str2;
            if ((i4 & 32) != 0) {
                str3 = timeSlot.teacher;
            }
            String str6 = str3;
            if ((i4 & 64) != 0) {
                str4 = timeSlot.classroom;
            }
            return timeSlot.copy(str, i5, i6, i7, str5, str6, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSectionStart() {
            return this.sectionStart;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSectionEnd() {
            return this.sectionEnd;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDayOfWeek() {
            return this.dayOfWeek;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getWeeks() {
            return this.weeks;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTeacher() {
            return this.teacher;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getClassroom() {
            return this.classroom;
        }

        @NotNull
        public final TimeSlot copy(@NotNull String name, int sectionStart, int sectionEnd, int dayOfWeek, @NotNull String weeks, @NotNull String teacher, @NotNull String classroom) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(weeks, "weeks");
            Intrinsics.checkNotNullParameter(teacher, "teacher");
            Intrinsics.checkNotNullParameter(classroom, "classroom");
            return new TimeSlot(name, sectionStart, sectionEnd, dayOfWeek, weeks, teacher, classroom);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeSlot)) {
                return false;
            }
            TimeSlot timeSlot = (TimeSlot) other;
            return Intrinsics.areEqual(this.name, timeSlot.name) && this.sectionStart == timeSlot.sectionStart && this.sectionEnd == timeSlot.sectionEnd && this.dayOfWeek == timeSlot.dayOfWeek && Intrinsics.areEqual(this.weeks, timeSlot.weeks) && Intrinsics.areEqual(this.teacher, timeSlot.teacher) && Intrinsics.areEqual(this.classroom, timeSlot.classroom);
        }

        public int hashCode() {
            return (((((((((((this.name.hashCode() * 31) + Integer.hashCode(this.sectionStart)) * 31) + Integer.hashCode(this.sectionEnd)) * 31) + Integer.hashCode(this.dayOfWeek)) * 31) + this.weeks.hashCode()) * 31) + this.teacher.hashCode()) * 31) + this.classroom.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimeSlot(name=" + this.name + ", sectionStart=" + this.sectionStart + ", sectionEnd=" + this.sectionEnd + ", dayOfWeek=" + this.dayOfWeek + ", weeks=" + this.weeks + ", teacher=" + this.teacher + ", classroom=" + this.classroom + DinamicTokenizer.TokenRPR;
        }

        public TimeSlot(@NotNull String name, int i, int i2, int i3, @NotNull String weeks, @NotNull String teacher, @NotNull String classroom) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(weeks, "weeks");
            Intrinsics.checkNotNullParameter(teacher, "teacher");
            Intrinsics.checkNotNullParameter(classroom, "classroom");
            this.name = name;
            this.sectionStart = i;
            this.sectionEnd = i2;
            this.dayOfWeek = i3;
            this.weeks = weeks;
            this.teacher = teacher;
            this.classroom = classroom;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getSectionStart() {
            return this.sectionStart;
        }

        public final int getSectionEnd() {
            return this.sectionEnd;
        }

        public final int getDayOfWeek() {
            return this.dayOfWeek;
        }

        @NotNull
        public final String getWeeks() {
            return this.weeks;
        }

        @NotNull
        public final String getTeacher() {
            return this.teacher;
        }

        @NotNull
        public final String getClassroom() {
            return this.classroom;
        }
    }
}
