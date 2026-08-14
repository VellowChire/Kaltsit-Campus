package com.tmall.campus.course.edit;

import androidx.annotation.Keep;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.anythink.core.common.p119f.C4576a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.event.CourseDataChangeEvent;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseEditViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001uB\u0007¢\u0006\u0004\bt\u0010+J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\fJ-\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010 \u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010$J!\u0010'\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u0018H\u0002¢\u0006\u0004\b'\u0010\u001eJ\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010$J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010$J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020.2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020.2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0002¢\u0006\u0004\b1\u00100J\u001f\u00104\u001a\u00020.2\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010+J\u001d\u00108\u001a\u00020\u00042\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0002¢\u0006\u0004\b8\u00109JA\u0010=\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010,2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b=\u0010>J/\u0010?\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0004¢\u0006\u0004\bA\u0010+J\u0015\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010!2\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00042\b\u0010H\u001a\u0004\u0018\u00010!2\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bI\u0010GJ\u001f\u0010K\u001a\u00020\u00042\b\u0010J\u001a\u0004\u0018\u00010!2\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bK\u0010GJ\u001f\u0010M\u001a\u00020\u00042\b\u0010L\u001a\u0004\u0018\u00010!2\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bM\u0010GJ-\u0010P\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0007¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020.H\u0086@¢\u0006\u0004\bT\u0010SJ\r\u0010U\u001a\u00020\u0004¢\u0006\u0004\bU\u0010+R#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160V8\u0006¢\u0006\f\n\u0004\b-\u0010W\u001a\u0004\bX\u0010YR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020!0V8\u0006¢\u0006\f\n\u0004\bZ\u0010W\u001a\u0004\b[\u0010YR%\u0010]\u001a\u0010\u0012\f\u0012\n \\*\u0004\u0018\u00010.0.0V8\u0006¢\u0006\f\n\u0004\b]\u0010W\u001a\u0004\b^\u0010YR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020_0V8\u0006¢\u0006\f\n\u0004\b`\u0010W\u001a\u0004\ba\u0010YR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020_0V8\u0006¢\u0006\f\n\u0004\bb\u0010W\u001a\u0004\bc\u0010YR0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR#\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020,0V8\u0006¢\u0006\f\n\u0004\bk\u0010W\u001a\u0004\bl\u0010YR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020m0V8\u0006¢\u0006\f\n\u0004\bn\u0010W\u001a\u0004\bo\u0010YR\u0016\u0010p\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010<\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010r¨\u0006v"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseEditViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/tmall/campus/course/home/CourseInfo;", "courseInfo", "", "setupEditMode", "(Lcom/tmall/campus/course/home/CourseInfo;)V", "", "addWeek", "addStart", "addEnd", "setupCreateMode", "(III)V", C4576a.a.f11999k, "startTime", "endTime", "addNewCourseTimeWithParams", "dayOfWeek", "sectionStart", "sectionEnd", "createDefaultCourseInfo", "(III)Lcom/tmall/campus/course/home/CourseInfo;", "", "currentList", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateResult;", "handleCourseCreation", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "handleSaveResult", "(Lcom/tmall/campus/apicenter/bean/BaseResponse;)V", "handleEditResult", "handleCreateResult", "", "message", "postSaveSuccess", "(Ljava/lang/String;)V", "postSaveError", "Lcom/tmall/campus/course/edit/CourseApiService$DeleteCourseResult;", "handleDeleteResult", "postDeleteSuccess", "postDeleteError", "loadCurrentSemester", "()V", "", "courseList", "", "validateCourseData", "(Ljava/util/List;)Z", "hasTimeConflict", "course1", "course2", "isTimeSlotConflict", "(Lcom/tmall/campus/course/home/CourseInfo;Lcom/tmall/campus/course/home/CourseInfo;)Z", "updateCourseEditFlag", "apiCourses", "updateGlobalCourseData", "(Ljava/util/List;)V", "Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;", "action", "courseId", "sendCourseDataChangeEvent", "(Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "initializeData", "(Lcom/tmall/campus/course/home/CourseInfo;III)V", "addNewCourseTime", "position", "removeCourseTime", "(I)V", "name", "updateCourseName", "(Ljava/lang/String;I)V", "classroom", "updateCourseLocation", "teacher", "updateCourseTeacher", "weeks", "updateCourseWeeks", "startLesson", "endLesson", "updateCourseSchedule", "(IIII)V", "saveCourse", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceSaveCourse", "deleteCourse", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "getCourseList", "()Landroidx/lifecycle/MutableLiveData;", "pageTitle", "getPageTitle", "kotlin.jvm.PlatformType", "deleteButtonVisible", "getDeleteButtonVisible", "Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult;", "saveResult", "getSaveResult", "deleteResult", "getDeleteResult", "Lkotlin/Function1;", "onCourseDeletedCallback", "Lkotlin/jvm/functions/Function1;", "getOnCourseDeletedCallback", "()Lkotlin/jvm/functions/Function1;", "setOnCourseDeletedCallback", "(Lkotlin/jvm/functions/Function1;)V", "courseConflict", "getCourseConflict", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "semesterInfo", "getSemesterInfo", "isEditMode", "Z", "Ljava/lang/String;", "semesterId", "<init>", "SaveResult", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCourseEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseEditViewModel.kt\ncom/tmall/campus/course/edit/CourseEditViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,393:1\n169#1,4:395\n169#1,4:399\n169#1,4:403\n169#1,4:407\n169#1,4:411\n1#2:394\n1747#3,3:415\n1747#3,3:418\n1747#3,2:421\n1747#3,3:423\n1749#3:426\n12504#4,2:427\n*S KotlinDebug\n*F\n+ 1 CourseEditViewModel.kt\ncom/tmall/campus/course/edit/CourseEditViewModel\n*L\n148#1:395,4\n151#1:399,4\n154#1:403,4\n157#1:407,4\n162#1:411,4\n323#1:415,3\n328#1:418,3\n345#1:421,2\n346#1:423,3\n345#1:426\n364#1:427,2\n*E\n"})
public final class CourseEditViewModel extends ViewModel {

    @Nullable
    public String courseId;
    public boolean isEditMode;

    @Nullable
    public Function1<? super String, Unit> onCourseDeletedCallback;

    @Nullable
    public String semesterId;

    @NotNull
    public final MutableLiveData<List<CourseInfo>> courseList = new MutableLiveData<>(new ArrayList());

    @NotNull
    public final MutableLiveData<String> pageTitle = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> deleteButtonVisible = new MutableLiveData<>(Boolean.FALSE);

    @NotNull
    public final MutableLiveData<SaveResult> saveResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<SaveResult> deleteResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CourseInfo>> courseConflict = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<SemesterInfo> semesterInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditViewModel$handleCourseCreation$1 */
    /* JADX INFO: compiled from: CourseEditViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditViewModel", m86453f = "CourseEditViewModel.kt", m86454i = {0}, m86455l = {199}, m86456m = "handleCourseCreation", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220441(Continuation<? super C220441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseEditViewModel.this.handleCourseCreation(null, this);
        }
    }

    public final void updateCourseEditFlag() {
    }

    @NotNull
    public final MutableLiveData<List<CourseInfo>> getCourseList() {
        return this.courseList;
    }

    @NotNull
    public final MutableLiveData<String> getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final MutableLiveData<Boolean> getDeleteButtonVisible() {
        return this.deleteButtonVisible;
    }

    @NotNull
    public final MutableLiveData<SaveResult> getSaveResult() {
        return this.saveResult;
    }

    @NotNull
    public final MutableLiveData<SaveResult> getDeleteResult() {
        return this.deleteResult;
    }

    public final void setOnCourseDeletedCallback(@Nullable Function1<? super String, Unit> function1) {
        this.onCourseDeletedCallback = function1;
    }

    @NotNull
    public final MutableLiveData<List<CourseInfo>> getCourseConflict() {
        return this.courseConflict;
    }

    @NotNull
    public final MutableLiveData<SemesterInfo> getSemesterInfo() {
        return this.semesterInfo;
    }

    /* JADX INFO: compiled from: CourseEditViewModel.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult;", "", "status", "Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult$Status;", "message", "", "data", "(Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult$Status;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "getMessage", "getStatus", "()Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult$Status;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Status", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SaveResult {

        @Nullable
        private final String data;

        @Nullable
        private final String message;

        @NotNull
        private final Status status;

        public static /* synthetic */ SaveResult copy$default(SaveResult saveResult, Status status, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                status = saveResult.status;
            }
            if ((i & 2) != 0) {
                str = saveResult.message;
            }
            if ((i & 4) != 0) {
                str2 = saveResult.data;
            }
            return saveResult.copy(status, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getData() {
            return this.data;
        }

        @NotNull
        public final SaveResult copy(@NotNull Status status, @Nullable String message, @Nullable String data) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new SaveResult(status, message, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SaveResult)) {
                return false;
            }
            SaveResult saveResult = (SaveResult) other;
            return this.status == saveResult.status && Intrinsics.areEqual(this.message, saveResult.message) && Intrinsics.areEqual(this.data, saveResult.data);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.data;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SaveResult(status=" + this.status + ", message=" + this.message + ", data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public SaveResult(@NotNull Status status, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.message = str;
            this.data = str2;
        }

        public /* synthetic */ SaveResult(Status status, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(status, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }

        @NotNull
        public final Status getStatus() {
            return this.status;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getData() {
            return this.data;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: CourseEditViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseEditViewModel$SaveResult$Status;", "", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Status {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Status[] $VALUES;
            public static final Status LOADING = new Status("LOADING", 0);
            public static final Status SUCCESS = new Status("SUCCESS", 1);
            public static final Status ERROR = new Status("ERROR", 2);

            private static final /* synthetic */ Status[] $values() {
                return new Status[]{LOADING, SUCCESS, ERROR};
            }

            @NotNull
            public static EnumEntries<Status> getEntries() {
                return $ENTRIES;
            }

            public static Status valueOf(String str) {
                return (Status) Enum.valueOf(Status.class, str);
            }

            public static Status[] values() {
                return (Status[]) $VALUES.clone();
            }

            static {
                Status[] statusArr$values = $values();
                $VALUES = statusArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
            }

            private Status(String str, int i) {
            }
        }
    }

    public final void initializeData(@Nullable CourseInfo courseInfo, int addWeek, int addStart, int addEnd) {
        this.courseId = courseInfo != null ? Long.valueOf(courseInfo.getId()).toString() : null;
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        this.semesterId = currentSemesterInfo != null ? currentSemesterInfo.getId() : null;
        boolean z = courseInfo != null;
        this.isEditMode = z;
        if (z) {
            setupEditMode(courseInfo);
        } else {
            setupCreateMode(addWeek, addStart, addEnd);
        }
        loadCurrentSemester();
    }

    public final void setupEditMode(CourseInfo courseInfo) {
        this.pageTitle.postValue(Resource.getString(R$string.edit_course_title));
        this.deleteButtonVisible.postValue(Boolean.TRUE);
        if (courseInfo != null) {
            this.courseList.postValue(CollectionsKt__CollectionsKt.mutableListOf(courseInfo));
        }
    }

    public final void setupCreateMode(int addWeek, int addStart, int addEnd) {
        this.pageTitle.postValue(Resource.getString(R$string.add_course_title));
        this.deleteButtonVisible.postValue(Boolean.FALSE);
        if (addWeek > 0 && addStart > 0 && addEnd > 0) {
            addNewCourseTimeWithParams(addWeek, addStart, addEnd);
        } else {
            addNewCourseTime();
        }
    }

    public final void addNewCourseTime() {
        CourseInfo courseInfoCreateDefaultCourseInfo$default;
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        List<CourseInfo> list = value;
        if (!list.isEmpty()) {
            CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.first((List) list);
            courseInfoCreateDefaultCourseInfo$default = courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null);
            courseInfoCreateDefaultCourseInfo$default.setSectionStart(0);
            courseInfoCreateDefaultCourseInfo$default.setSectionEnd(0);
        } else {
            courseInfoCreateDefaultCourseInfo$default = createDefaultCourseInfo$default(this, 0, 0, 0, 7, null);
        }
        list.add(courseInfoCreateDefaultCourseInfo$default);
        this.courseList.postValue(list);
    }

    public final void addNewCourseTimeWithParams(int day, int startTime, int endTime) {
        CourseInfo courseInfoCreateDefaultCourseInfo;
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (!value.isEmpty()) {
            CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.first((List) value);
            courseInfoCreateDefaultCourseInfo = courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : day, (16383 & 64) != 0 ? courseInfo.sectionStart : startTime, (16383 & 128) != 0 ? courseInfo.sectionEnd : endTime, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null);
        } else {
            courseInfoCreateDefaultCourseInfo = createDefaultCourseInfo(day, startTime, endTime);
        }
        value.add(courseInfoCreateDefaultCourseInfo);
        this.courseList.postValue(value);
    }

    public static /* synthetic */ CourseInfo createDefaultCourseInfo$default(CourseEditViewModel courseEditViewModel, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 1;
        }
        if ((i4 & 2) != 0) {
            i2 = 1;
        }
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        return courseEditViewModel.createDefaultCourseInfo(i, i2, i3);
    }

    public final CourseInfo createDefaultCourseInfo(int dayOfWeek, int sectionStart, int sectionEnd) {
        return new CourseInfo(0L, System.currentTimeMillis(), "", "", "", dayOfWeek, sectionStart, sectionEnd, "", "", "", "", null, null, 12288, null);
    }

    public final void removeCourseTime(int position) {
        List<CourseInfo> mutableList;
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null || mutableList.isEmpty() || position < 0 || position >= mutableList.size()) {
            return;
        }
        mutableList.remove(position);
        this.courseList.postValue(mutableList);
    }

    public final void updateCourseLocation(@Nullable String classroom, int position) {
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null) {
            return;
        }
        Intrinsics.checkNotNull(value);
        if (position < 0 || position >= value.size()) {
            return;
        }
        CourseInfo courseInfo = value.get(position);
        value.set(position, courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : classroom, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
    }

    public final void updateCourseName(@Nullable String name, int position) {
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null) {
            return;
        }
        Intrinsics.checkNotNull(value);
        if (position < 0 || position >= value.size()) {
            return;
        }
        CourseInfo courseInfo = value.get(position);
        value.set(position, courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : name, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
    }

    public final void updateCourseSchedule(int dayOfWeek, int startLesson, int endLesson, int position) {
        List<CourseInfo> value = this.courseList.getValue();
        if (value != null) {
            Intrinsics.checkNotNull(value);
            if (position >= 0 && position < value.size()) {
                CourseInfo courseInfo = value.get(position);
                value.set(position, courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : dayOfWeek, (16383 & 64) != 0 ? courseInfo.sectionStart : startLesson, (16383 & 128) != 0 ? courseInfo.sectionEnd : endLesson, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
            }
        }
        MutableLiveData<List<CourseInfo>> mutableLiveData = this.courseList;
        mutableLiveData.postValue(mutableLiveData.getValue());
    }

    public final void updateCourseTeacher(@Nullable String teacher, int position) {
        List<CourseInfo> value = this.courseList.getValue();
        if (value == null) {
            return;
        }
        Intrinsics.checkNotNull(value);
        if (position < 0 || position >= value.size()) {
            return;
        }
        CourseInfo courseInfo = value.get(position);
        value.set(position, courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : null, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : teacher, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
    }

    public final void updateCourseWeeks(@Nullable String weeks, int position) {
        List<CourseInfo> value = this.courseList.getValue();
        if (value != null) {
            Intrinsics.checkNotNull(value);
            if (position >= 0 && position < value.size()) {
                CourseInfo courseInfo = value.get(position);
                value.set(position, courseInfo.copy((16383 & 1) != 0 ? courseInfo.id : 0L, (16383 & 2) != 0 ? courseInfo.gmtCreate : 0L, (16383 & 4) != 0 ? courseInfo.startYear : null, (16383 & 8) != 0 ? courseInfo.endYear : null, (16383 & 16) != 0 ? courseInfo.semester : null, (16383 & 32) != 0 ? courseInfo.dayOfWeek : 0, (16383 & 64) != 0 ? courseInfo.sectionStart : 0, (16383 & 128) != 0 ? courseInfo.sectionEnd : 0, (16383 & 256) != 0 ? courseInfo.classroom : null, (16383 & 512) != 0 ? courseInfo.weeks : weeks, (16383 & 1024) != 0 ? courseInfo.name : null, (16383 & 2048) != 0 ? courseInfo.teacher : null, (16383 & 4096) != 0 ? courseInfo.term : null, (16383 & 8192) != 0 ? courseInfo.semesterId : null));
            }
        }
        MutableLiveData<List<CourseInfo>> mutableLiveData = this.courseList;
        mutableLiveData.postValue(mutableLiveData.getValue());
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditViewModel$saveCourse$2 */
    /* JADX INFO: compiled from: CourseEditViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditViewModel$saveCourse$2", m86453f = "CourseEditViewModel.kt", m86454i = {}, m86455l = {188, 189}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220452 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220452(Continuation<? super C220452> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseEditViewModel.this.new C220452(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220452) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<CourseInfo> value = CourseEditViewModel.this.getCourseList().getValue();
                    List<CourseInfo> list = value;
                    if (list == null || list.isEmpty()) {
                        CourseEditViewModel.this.postSaveError(Resource.getString(R$string.course_list_empty_error));
                        return Unit.INSTANCE;
                    }
                    if (!CourseEditViewModel.this.validateCourseData(value)) {
                        return Unit.INSTANCE;
                    }
                    CourseEditViewModel.this.getSaveResult().postValue(new SaveResult(SaveResult.Status.LOADING, null, null, 6, null));
                    String str = CourseEditViewModel.this.courseId;
                    if (str == null) {
                        str = "";
                    }
                    if (CourseEditViewModel.this.isEditMode) {
                        CourseRepository courseRepository = CourseRepository.INSTANCE;
                        this.label = 1;
                        obj = courseRepository.updateCourse(str, value, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        baseResponse = (BaseResponse) obj;
                    } else {
                        CourseEditViewModel courseEditViewModel = CourseEditViewModel.this;
                        this.label = 2;
                        obj = courseEditViewModel.handleCourseCreation(value, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        baseResponse = (BaseResponse) obj;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    baseResponse = (BaseResponse) obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    baseResponse = (BaseResponse) obj;
                }
            } catch (Exception e) {
                CourseEditViewModel courseEditViewModel2 = CourseEditViewModel.this;
                int i2 = R$string.save_error_prefix;
                String message = e.getMessage();
                courseEditViewModel2.postSaveError(Resource.getString(i2, message != null ? message : ""));
            }
            if (baseResponse != null) {
                CourseEditViewModel.this.handleSaveResult(baseResponse);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object saveCourse(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C220452(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleCourseCreation(List<CourseInfo> list, Continuation<? super BaseResponse<CourseApiService.CourseCreateResult>> continuation) {
        C220441 c220441;
        CourseEditViewModel courseEditViewModel;
        if (continuation instanceof C220441) {
            c220441 = (C220441) continuation;
            int i = c220441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220441.label = i - Integer.MIN_VALUE;
            } else {
                c220441 = new C220441(continuation);
            }
        }
        Object objCreateCourse = c220441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateCourse);
            CourseRepository courseRepository = CourseRepository.INSTANCE;
            c220441.L$0 = this;
            c220441.label = 1;
            objCreateCourse = courseRepository.createCourse(list, c220441);
            if (objCreateCourse == coroutine_suspended) {
                return coroutine_suspended;
            }
            courseEditViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            courseEditViewModel = (CourseEditViewModel) c220441.L$0;
            ResultKt.throwOnFailure(objCreateCourse);
        }
        BaseResponse baseResponse = (BaseResponse) objCreateCourse;
        if (baseResponse == null) {
            return null;
        }
        if (baseResponse.getIsSuccessful()) {
            return baseResponse;
        }
        String message = baseResponse.getMessage();
        if (message == null) {
            message = "";
        }
        courseEditViewModel.postSaveError(message);
        return null;
    }

    public final void handleSaveResult(BaseResponse<CourseApiService.CourseCreateResult> result) {
        if (!this.isEditMode || this.courseId == null) {
            handleCreateResult(result);
        } else {
            handleEditResult(result);
        }
    }

    public final void handleEditResult(BaseResponse<CourseApiService.CourseCreateResult> result) {
        String string;
        List<CourseInfo> courses;
        if (result == null || !result.getIsSuccessful()) {
            if (result == null || (string = result.getMessage()) == null) {
                string = Resource.getString(R$string.network_error_message);
            }
            postSaveError(string);
            return;
        }
        CourseApiService.CourseCreateResult data = result.getData();
        if (data != null && (courses = data.getCourses()) != null && (!courses.isEmpty())) {
            updateGlobalCourseData(data.getCourses());
            sendCourseDataChangeEvent$default(this, CourseDataChangeEvent.CourseAction.UPDATE, data.getCourses(), Resource.getString(R$string.course_update_success_message), null, 8, null);
            postSaveSuccess(Resource.getString(R$string.save_success_message));
            updateCourseEditFlag();
            return;
        }
        String message = result.getMessage();
        if (message == null) {
            message = Resource.getString(R$string.save_failed_message);
        }
        postSaveError(message);
    }

    public final void handleCreateResult(BaseResponse<CourseApiService.CourseCreateResult> result) {
        String string;
        List<CourseInfo> courses;
        if (result == null || !result.getIsSuccessful()) {
            if (result == null || (string = result.getMessage()) == null) {
                string = Resource.getString(R$string.network_error_message);
            }
            postSaveError(string);
            return;
        }
        CourseApiService.CourseCreateResult data = result.getData();
        if (data != null && (courses = data.getCourses()) != null && (!courses.isEmpty())) {
            updateGlobalCourseData(data.getCourses());
            sendCourseDataChangeEvent$default(this, CourseDataChangeEvent.CourseAction.CREATE, data.getCourses(), Resource.getString(R$string.course_create_success_message), null, 8, null);
            postSaveSuccess(Resource.getString(R$string.save_success_message));
            updateCourseEditFlag();
            return;
        }
        String message = result.getMessage();
        if (message == null) {
            message = Resource.getString(R$string.save_failed_message);
        }
        postSaveError(message);
    }

    public final void postSaveSuccess(String message) {
        this.saveResult.postValue(new SaveResult(SaveResult.Status.SUCCESS, null, message, 2, null));
    }

    public final void postSaveError(String message) {
        this.saveResult.postValue(new SaveResult(SaveResult.Status.ERROR, message, null, 4, null));
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditViewModel$forceSaveCourse$2 */
    /* JADX INFO: compiled from: CourseEditViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditViewModel$forceSaveCourse$2", m86453f = "CourseEditViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C220432(Continuation<? super C220432> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseEditViewModel.this.new C220432(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C220432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseEditViewModel courseEditViewModel = CourseEditViewModel.this;
                this.label = 1;
                if (courseEditViewModel.saveCourse(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Nullable
    public final Object forceSaveCourse(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220432(null), continuation);
    }

    public final void deleteCourse() {
        if (this.courseId != null && this.semesterId != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C220421(null), 3, null);
        } else {
            postSaveError(Resource.getString(R$string.course_id_empty_error));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseEditViewModel$deleteCourse$1 */
    /* JADX INFO: compiled from: CourseEditViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseEditViewModel$deleteCourse$1", m86453f = "CourseEditViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220421(Continuation<? super C220421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseEditViewModel.this.new C220421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = CourseEditViewModel.this.semesterId;
                    if (str == null) {
                        str = "";
                    }
                    CourseRepository courseRepository = CourseRepository.INSTANCE;
                    String strValueOf = String.valueOf(CourseEditViewModel.this.courseId);
                    this.label = 1;
                    obj = courseRepository.deleteCourse(strValueOf, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CourseEditViewModel.this.handleDeleteResult((BaseResponse) obj);
            } catch (Exception e) {
                CourseEditViewModel courseEditViewModel = CourseEditViewModel.this;
                String message = e.getMessage();
                courseEditViewModel.postDeleteError(message != null ? message : "");
            }
            return Unit.INSTANCE;
        }
    }

    public final void handleDeleteResult(BaseResponse<CourseApiService.DeleteCourseResult> result) {
        String string;
        Function1<? super String, Unit> function1;
        if (result == null || !result.getIsSuccessful()) {
            if (result == null || (string = result.getMessage()) == null) {
                string = Resource.getString(R$string.network_error_message);
            }
            postDeleteError(string);
            return;
        }
        CourseApiService.DeleteCourseResult data = result.getData();
        if (data != null && data.getSuccess()) {
            sendCourseDataChangeEvent(CourseDataChangeEvent.CourseAction.DELETE, null, Resource.getString(R$string.course_delete_success_message), this.courseId);
            postDeleteSuccess(Resource.getString(R$string.delete_success_message));
            updateCourseEditFlag();
            String str = this.courseId;
            if (str == null || (function1 = this.onCourseDeletedCallback) == null) {
                return;
            }
            function1.invoke(str);
            return;
        }
        String message = result.getMessage();
        if (message == null) {
            message = Resource.getString(R$string.delete_failed_message);
        }
        postDeleteError(message);
    }

    public final void postDeleteSuccess(String message) {
        this.deleteResult.postValue(new SaveResult(SaveResult.Status.SUCCESS, null, message, 2, null));
    }

    public final void postDeleteError(String message) {
        this.deleteResult.postValue(new SaveResult(SaveResult.Status.ERROR, message, null, 4, null));
    }

    public final void loadCurrentSemester() {
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        if (currentSemesterInfo != null) {
            this.semesterInfo.postValue(currentSemesterInfo);
        }
    }

    public final boolean validateCourseData(List<CourseInfo> courseList) {
        String name = ((CourseInfo) CollectionsKt___CollectionsKt.first((List) courseList)).getName();
        if (name == null || StringsKt__StringsJVMKt.isBlank(name)) {
            postSaveError(Resource.getString(R$string.course_name_empty_error));
            return false;
        }
        List<CourseInfo> list = courseList;
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String weeks = ((CourseInfo) it.next()).getWeeks();
                if (weeks == null || StringsKt__StringsJVMKt.isBlank(weeks)) {
                    postSaveError(Resource.getString(R$string.course_weeks_empty_error));
                    return false;
                }
            }
        }
        if (!z || !list.isEmpty()) {
            for (CourseInfo courseInfo : list) {
                if (courseInfo.getSectionStart() == 0 || courseInfo.getSectionEnd() == 0) {
                    postSaveError(Resource.getString(R$string.course_sections_empty_error));
                    return false;
                }
            }
        }
        if (!hasTimeConflict(courseList)) {
            return true;
        }
        postSaveError(Resource.getString(R$string.course_time_conflict_error));
        return false;
    }

    public final boolean hasTimeConflict(List<CourseInfo> courseList) {
        if (courseList.size() <= 1) {
            return false;
        }
        Iterable indices = CollectionsKt__CollectionsKt.getIndices(courseList);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            return false;
        }
        Iterator it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            Iterable iterableUntil = RangesKt___RangesKt.until(iNextInt + 1, courseList.size());
            if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                Iterator it2 = iterableUntil.iterator();
                while (it2.hasNext()) {
                    if (isTimeSlotConflict(courseList.get(iNextInt), courseList.get(((IntIterator) it2).nextInt()))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isTimeSlotConflict(CourseInfo course1, CourseInfo course2) {
        if (course1.getDayOfWeek() != course2.getDayOfWeek() || course1.getSectionEnd() < course2.getSectionStart() || course2.getSectionEnd() < course1.getSectionStart()) {
            return false;
        }
        int[] weekArray = course1.getWeekArray();
        int[] weekArray2 = course2.getWeekArray();
        if (weekArray.length == 0 || weekArray2.length == 0) {
            return false;
        }
        for (int i : weekArray) {
            if (ArraysKt___ArraysKt.contains(weekArray2, i)) {
                return true;
            }
        }
        return false;
    }

    public final void updateGlobalCourseData(List<CourseInfo> apiCourses) {
        sendCourseDataChangeEvent$default(this, CourseDataChangeEvent.CourseAction.REFRESH, apiCourses, Resource.getString(R$string.course_data_updated_notification), null, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCourseDataChangeEvent$default(CourseEditViewModel courseEditViewModel, CourseDataChangeEvent.CourseAction courseAction, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        courseEditViewModel.sendCourseDataChangeEvent(courseAction, list, str, str2);
    }

    public final void sendCourseDataChangeEvent(CourseDataChangeEvent.CourseAction action, List<CourseInfo> courseList, String message, String courseId) {
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new CourseDataChangeEvent(action, courseList, courseId, message), false, false, 4, null);
    }
}
