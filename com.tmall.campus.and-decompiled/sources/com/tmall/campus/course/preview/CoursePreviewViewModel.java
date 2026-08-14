package com.tmall.campus.course.preview;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.amap.api.services.core.AMapException;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.beautify.CourseColor;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.edit.CourseRepository;
import com.tmall.campus.course.event.CourseDataChangeEvent;
import com.tmall.campus.course.home.CourseGroup;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.timetable.CourseTimeTableItem;
import com.tmall.campus.course.timetable.CourseTimeTableWrapper;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoursePreviewViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 P2\u00020\u0001:\u0001PB\u001b\u0012\b\u00102\u001a\u0004\u0018\u00010\n\u0012\b\u00104\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bN\u0010OJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004JA\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00022\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ9\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001f\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0002¢\u0006\u0004\b+\u0010\u0004J\u0010\u0010,\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0002¢\u0006\u0004\b1\u0010\u0004R\u0016\u00102\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u0010058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020(058\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b:\u00109R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\n058\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020(058\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u00109R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\n058\u0006¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b@\u00109R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020(058\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR.\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0014R/\u0010L\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u000f058\u0006¢\u0006\f\n\u0004\bL\u00107\u001a\u0004\bM\u00109¨\u0006Q"}, m86443d2 = {"Lcom/tmall/campus/course/preview/CoursePreviewViewModel;", "Landroidx/lifecycle/ViewModel;", "", "processSectionTime", "()V", "Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;", "action", "", "Lcom/tmall/campus/course/home/CourseInfo;", "courseList", "", "message", "courseId", "sendCourseDataChangeEvent", "(Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "", "", "Lcom/tmall/campus/course/home/CourseGroup;", "weeklyData", "refreshWeeklyGroupedCourseData", "(Ljava/util/Map;)V", "courses", "processCourseDataAndNotifyCalendar", "(Ljava/util/List;)V", "groupedCourses", "buildWeeklyGroupedCourseData", "(Ljava/util/List;)Ljava/util/Map;", "processCoursesGrouping", "(Ljava/util/List;)Ljava/util/List;", "dailyCourses", "processDailyCourseGrouping", "targetCourse", "allCourses", "", "", "processedCourses", "findOverlappingCourses", "(Lcom/tmall/campus/course/home/CourseInfo;Ljava/util/List;Ljava/util/Set;)Ljava/util/List;", "course1", "course2", "", "hasTimeOverlap", "(Lcom/tmall/campus/course/home/CourseInfo;Lcom/tmall/campus/course/home/CourseInfo;)Z", "initializeData", "loadCourseData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "weekNo", "onWeekChanged", "(I)V", "onApplyClicked", "havanaId", "Ljava/lang/String;", "semesterId", "Landroidx/lifecycle/MutableLiveData;", "currentWeekNo", "Landroidx/lifecycle/MutableLiveData;", "getCurrentWeekNo", "()Landroidx/lifecycle/MutableLiveData;", "isApplyEnabled", "semesterTitle", "getSemesterTitle", "applyResult", "getApplyResult", ErrorMessageInfo.KEY, "getErrorMessage", "courseDataLoading", "getCourseDataLoading", "courseData", "Ljava/util/List;", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "sectionTime", "sectionTimeMap", "Ljava/util/Map;", "getSectionTimeMap", "()Ljava/util/Map;", "setSectionTimeMap", "weeklyGroupedCourseData", "getWeeklyGroupedCourseData", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCoursePreviewViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoursePreviewViewModel.kt\ncom/tmall/campus/course/preview/CoursePreviewViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,409:1\n1#2:410\n1179#3,2:411\n1253#3,4:413\n766#3:417\n857#3,2:418\n1477#3:420\n1502#3,3:421\n1505#3,3:431\n766#3:434\n857#3,2:435\n2333#3,14:437\n1045#3:451\n1855#3,2:452\n372#4,7:424\n*S KotlinDebug\n*F\n+ 1 CoursePreviewViewModel.kt\ncom/tmall/campus/course/preview/CoursePreviewViewModel\n*L\n125#1:411,2\n125#1:413,4\n206#1:417\n206#1:418,2\n255#1:420\n255#1:421,3\n255#1:431,3\n295#1:434\n295#1:435,2\n296#1:437,14\n304#1:451\n312#1:452,2\n255#1:424,7\n*E\n"})
public final class CoursePreviewViewModel extends ViewModel {

    @Nullable
    public final String havanaId;

    @Nullable
    public final String semesterId;

    @NotNull
    public final MutableLiveData<Integer> currentWeekNo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> isApplyEnabled = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> semesterTitle = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> applyResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> courseDataLoading = new MutableLiveData<>();

    @NotNull
    public List<CourseInfo> courseData = CollectionsKt__CollectionsKt.emptyList();

    @NotNull
    public List<CourseTimeTableItem> sectionTime = CollectionsKt__CollectionsKt.emptyList();

    @NotNull
    public Map<String, String> sectionTimeMap = MapsKt__MapsKt.emptyMap();

    @NotNull
    public final MutableLiveData<Map<Integer, List<CourseGroup>>> weeklyGroupedCourseData = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.course.preview.CoursePreviewViewModel$loadCourseData$1 */
    /* JADX INFO: compiled from: CoursePreviewViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.preview.CoursePreviewViewModel", m86453f = "CoursePreviewViewModel.kt", m86454i = {0}, m86455l = {79}, m86456m = "loadCourseData", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220991(Continuation<? super C220991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CoursePreviewViewModel.this.loadCourseData(this);
        }
    }

    public CoursePreviewViewModel(@Nullable String str, @Nullable String str2) {
        this.havanaId = str;
        this.semesterId = str2;
    }

    @NotNull
    public final MutableLiveData<Integer> getCurrentWeekNo() {
        return this.currentWeekNo;
    }

    @NotNull
    public final MutableLiveData<Boolean> isApplyEnabled() {
        return this.isApplyEnabled;
    }

    @NotNull
    public final MutableLiveData<String> getSemesterTitle() {
        return this.semesterTitle;
    }

    @NotNull
    public final MutableLiveData<Boolean> getApplyResult() {
        return this.applyResult;
    }

    @NotNull
    public final MutableLiveData<String> getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final MutableLiveData<Boolean> getCourseDataLoading() {
        return this.courseDataLoading;
    }

    @NotNull
    public final Map<String, String> getSectionTimeMap() {
        return this.sectionTimeMap;
    }

    @NotNull
    public final MutableLiveData<Map<Integer, List<CourseGroup>>> getWeeklyGroupedCourseData() {
        return this.weeklyGroupedCourseData;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.preview.CoursePreviewViewModel$initializeData$1 */
    /* JADX INFO: compiled from: CoursePreviewViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.preview.CoursePreviewViewModel$initializeData$1", m86453f = "CoursePreviewViewModel.kt", m86454i = {}, m86455l = {61}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220981(Continuation<? super C220981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoursePreviewViewModel.this.new C220981(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoursePreviewViewModel.this.isApplyEnabled().postValue(Boxing.boxBoolean(false));
                    CoursePreviewViewModel.this.getCourseDataLoading().postValue(Boxing.boxBoolean(true));
                    CoursePreviewViewModel coursePreviewViewModel = CoursePreviewViewModel.this;
                    this.label = 1;
                    if (coursePreviewViewModel.loadCourseData(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception unused) {
                CoursePreviewViewModel.this.getCourseDataLoading().postValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }

    public final void initializeData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C220981(null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCourseData(@NotNull Continuation<? super Unit> continuation) {
        C220991 c220991;
        CoursePreviewViewModel coursePreviewViewModel;
        String str;
        CourseTimeTableWrapper timeTable;
        List<CourseTimeTableItem> eveningList;
        CourseTimeTableWrapper timeTable2;
        List<CourseTimeTableItem> afternoonList;
        CourseTimeTableWrapper timeTable3;
        List<CourseTimeTableItem> morningList;
        CourseApiService.CoursePreviewResponse coursePreviewResponse;
        CourseApiService.CoursePreviewResponse coursePreviewResponse2;
        CourseApiService.CoursePreviewResponse coursePreviewResponse3;
        CourseApiService.CoursePreviewResponse coursePreviewResponse4;
        CourseApiService.CoursePreviewResponse coursePreviewResponse5;
        if (continuation instanceof C220991) {
            c220991 = (C220991) continuation;
            int i = c220991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220991.label = i - Integer.MIN_VALUE;
            } else {
                c220991 = new C220991(continuation);
            }
        }
        Object coursePreviewData = c220991.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220991.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(coursePreviewData);
            try {
                String str2 = this.havanaId;
                if (str2 != null && (str = this.semesterId) != null) {
                    CourseRepository courseRepository = CourseRepository.INSTANCE;
                    long j = Long.parseLong(str);
                    c220991.L$0 = this;
                    c220991.label = 1;
                    coursePreviewData = courseRepository.getCoursePreviewData(str2, j, c220991);
                    if (coursePreviewData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coursePreviewViewModel = this;
                }
                this.errorMessage.postValue("缺少havanaId或semesterId");
                this.courseDataLoading.postValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            } catch (Exception unused) {
                coursePreviewViewModel = this;
                coursePreviewViewModel.courseDataLoading.postValue(Boxing.boxBoolean(false));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coursePreviewViewModel = (CoursePreviewViewModel) c220991.L$0;
            try {
                ResultKt.throwOnFailure(coursePreviewData);
            } catch (Exception unused2) {
                coursePreviewViewModel.courseDataLoading.postValue(Boxing.boxBoolean(false));
            }
        }
        BaseResponse baseResponse = (BaseResponse) coursePreviewData;
        coursePreviewViewModel.currentWeekNo.postValue(Boxing.boxInt(0));
        CourseTimeTableWrapper timeTable4 = null;
        String beginYear = (baseResponse == null || (coursePreviewResponse5 = (CourseApiService.CoursePreviewResponse) baseResponse.getData()) == null) ? null : coursePreviewResponse5.getBeginYear();
        String endYear = (baseResponse == null || (coursePreviewResponse4 = (CourseApiService.CoursePreviewResponse) baseResponse.getData()) == null) ? null : coursePreviewResponse4.getEndYear();
        String term = (baseResponse == null || (coursePreviewResponse3 = (CourseApiService.CoursePreviewResponse) baseResponse.getData()) == null) ? null : coursePreviewResponse3.getTerm();
        if (beginYear != null && beginYear.length() != 0 && endYear != null && endYear.length() != 0 && term != null && term.length() != 0) {
            String str3 = coursePreviewViewModel.semesterId;
            CourseApiService.CoursePreviewResponse coursePreviewResponse6 = (CourseApiService.CoursePreviewResponse) baseResponse.getData();
            coursePreviewViewModel.semesterTitle.postValue(SemesterInfoManager.INSTANCE.getSemesterDisplayText(new SemesterInfo(str3, beginYear, term, endYear, coursePreviewResponse6 != null ? coursePreviewResponse6.getFirstDay() : null, Boxing.boxBoolean(true), false, 64, null)));
        }
        List<CourseInfo> courseList = (baseResponse == null || (coursePreviewResponse2 = (CourseApiService.CoursePreviewResponse) baseResponse.getData()) == null) ? null : coursePreviewResponse2.getCourseList();
        if (courseList == null) {
            courseList = CollectionsKt__CollectionsKt.emptyList();
        }
        coursePreviewViewModel.courseData = courseList;
        ArrayList arrayList = new ArrayList();
        if (baseResponse != null && (coursePreviewResponse = (CourseApiService.CoursePreviewResponse) baseResponse.getData()) != null) {
            timeTable4 = coursePreviewResponse.getTimeTable();
        }
        if (timeTable4 != null) {
            CourseApiService.CoursePreviewResponse coursePreviewResponse7 = (CourseApiService.CoursePreviewResponse) baseResponse.getData();
            if (coursePreviewResponse7 != null && (timeTable3 = coursePreviewResponse7.getTimeTable()) != null && (morningList = timeTable3.getMorningList()) != null) {
                Boxing.boxBoolean(arrayList.addAll(morningList));
            }
            CourseApiService.CoursePreviewResponse coursePreviewResponse8 = (CourseApiService.CoursePreviewResponse) baseResponse.getData();
            if (coursePreviewResponse8 != null && (timeTable2 = coursePreviewResponse8.getTimeTable()) != null && (afternoonList = timeTable2.getAfternoonList()) != null) {
                Boxing.boxBoolean(arrayList.addAll(afternoonList));
            }
            CourseApiService.CoursePreviewResponse coursePreviewResponse9 = (CourseApiService.CoursePreviewResponse) baseResponse.getData();
            if (coursePreviewResponse9 != null && (timeTable = coursePreviewResponse9.getTimeTable()) != null && (eveningList = timeTable.getEveningList()) != null) {
                Boxing.boxBoolean(arrayList.addAll(eveningList));
            }
        }
        coursePreviewViewModel.sectionTime = arrayList;
        coursePreviewViewModel.processSectionTime();
        coursePreviewViewModel.processCourseDataAndNotifyCalendar(coursePreviewViewModel.courseData);
        coursePreviewViewModel.courseDataLoading.postValue(Boxing.boxBoolean(false));
        coursePreviewViewModel.isApplyEnabled.postValue(Boxing.boxBoolean(!coursePreviewViewModel.courseData.isEmpty()));
        return Unit.INSTANCE;
    }

    private final void processSectionTime() {
        List<CourseTimeTableItem> list = this.sectionTime;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (CourseTimeTableItem courseTimeTableItem : list) {
            Pair pairM86450to = TuplesKt.m86450to(String.valueOf(courseTimeTableItem.getSectionNO()), courseTimeTableItem.getStartTime() + '\n' + courseTimeTableItem.getEndTime());
            linkedHashMap.put(pairM86450to.getFirst(), pairM86450to.getSecond());
        }
        this.sectionTimeMap = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCourseDataChangeEvent$default(CoursePreviewViewModel coursePreviewViewModel, CourseDataChangeEvent.CourseAction courseAction, List list, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        coursePreviewViewModel.sendCourseDataChangeEvent(courseAction, list, str, str2);
    }

    private final void sendCourseDataChangeEvent(CourseDataChangeEvent.CourseAction action, List<CourseInfo> courseList, String message, String courseId) {
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new CourseDataChangeEvent(action, courseList, courseId, message), false, false, 4, null);
    }

    private final void refreshWeeklyGroupedCourseData(Map<Integer, ? extends List<CourseGroup>> weeklyData) {
        this.weeklyGroupedCourseData.postValue(weeklyData);
    }

    private final void processCourseDataAndNotifyCalendar(List<CourseInfo> courses) {
        refreshWeeklyGroupedCourseData(buildWeeklyGroupedCourseData(processCoursesGrouping(courses)));
        sendCourseDataChangeEvent$default(this, CourseDataChangeEvent.CourseAction.REFRESH, null, null, null, 14, null);
    }

    private final Map<Integer, List<CourseGroup>> buildWeeklyGroupedCourseData(List<CourseGroup> groupedCourses) {
        CourseColor color;
        String str;
        int sectionStart;
        int sectionEnd;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 1; i < 26; i++) {
            ArrayList arrayList = new ArrayList();
            for (CourseGroup courseGroup : groupedCourses) {
                CourseColor.Companion companion = CourseColor.INSTANCE;
                CourseColor default_gray = companion.getDEFAULT_GRAY();
                String name = courseGroup.getDisplayCourse().getName();
                if (name == null) {
                    name = "";
                }
                int sectionStart2 = courseGroup.getSectionStart();
                int sectionEnd2 = courseGroup.getSectionEnd();
                if (ArraysKt___ArraysKt.contains(courseGroup.getDisplayCourse().getWeekArray(), i)) {
                    String name2 = courseGroup.getDisplayCourse().getName();
                    z = true;
                    color = companion.getColor(name2 != null ? name2.hashCode() : 0);
                    str = name;
                    sectionStart = sectionStart2;
                    sectionEnd = sectionEnd2;
                } else {
                    List<CourseInfo> allCourses = courseGroup.getAllCourses();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : allCourses) {
                        if (ArraysKt___ArraysKt.contains(((CourseInfo) obj).getWeekArray(), i)) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        CourseInfo courseInfo = (CourseInfo) CollectionsKt___CollectionsKt.first((List) arrayList2);
                        CourseColor.Companion companion2 = CourseColor.INSTANCE;
                        String name3 = courseInfo.getName();
                        CourseColor color2 = companion2.getColor(name3 != null ? name3.hashCode() : 0);
                        String name4 = courseInfo.getName();
                        String str2 = name4 != null ? name4 : "";
                        sectionStart = courseInfo.getSectionStart();
                        z = true;
                        color = color2;
                        str = str2;
                        sectionEnd = courseInfo.getSectionEnd();
                    } else {
                        color = default_gray;
                        str = name;
                        sectionStart = sectionStart2;
                        sectionEnd = sectionEnd2;
                        z = false;
                    }
                }
                arrayList.add(courseGroup.copy((25 & 1) != 0 ? courseGroup.dayOfWeek : 0, (25 & 2) != 0 ? courseGroup.sectionStart : sectionStart, (25 & 4) != 0 ? courseGroup.sectionEnd : sectionEnd, (25 & 8) != 0 ? courseGroup.displayCourse : null, (25 & 16) != 0 ? courseGroup.allCourses : null, (25 & 32) != 0 ? courseGroup.color : color, (25 & 64) != 0 ? courseGroup.displayName : str, (25 & 128) != 0 ? courseGroup.isCurrentWeek : z));
            }
            if (!arrayList.isEmpty()) {
                linkedHashMap.put(Integer.valueOf(i), arrayList);
            }
        }
        if (true ^ groupedCourses.isEmpty()) {
            linkedHashMap.put(-1, groupedCourses);
        }
        return linkedHashMap;
    }

    private final List<CourseGroup> processCoursesGrouping(List<CourseInfo> courses) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : courses) {
            Integer numValueOf = Integer.valueOf(((CourseInfo) obj).getDayOfWeek());
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (int i = 1; i < 8; i++) {
            List<CourseInfo> list = (List) linkedHashMap.get(Integer.valueOf(i));
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(processDailyCourseGrouping(list));
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, ComparisonsKt__ComparisonsKt.compareBy(new Function1<CourseGroup, Comparable<?>>() { // from class: com.tmall.campus.course.preview.CoursePreviewViewModel.processCoursesGrouping.1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Comparable<?> invoke(@NotNull CourseGroup it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.getDayOfWeek());
            }
        }, new Function1<CourseGroup, Comparable<?>>() { // from class: com.tmall.campus.course.preview.CoursePreviewViewModel.processCoursesGrouping.2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Comparable<?> invoke(@NotNull CourseGroup it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.getSectionStart());
            }
        }));
    }

    private final List<CourseGroup> processDailyCourseGrouping(List<CourseInfo> dailyCourses) {
        int i;
        int i2;
        Object obj;
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        final Comparator comparator = new Comparator() { // from class: com.tmall.campus.course.preview.CoursePreviewViewModel$processDailyCourseGrouping$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CourseInfo) t).getSectionStart()), Integer.valueOf(((CourseInfo) t2).getSectionStart()));
            }
        };
        List<CourseInfo> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(dailyCourses, new Comparator() { // from class: com.tmall.campus.course.preview.CoursePreviewViewModel$processDailyCourseGrouping$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CourseInfo) t).getGmtCreate()), Long.valueOf(((CourseInfo) t2).getGmtCreate()));
            }
        });
        for (CourseInfo courseInfo : listSortedWith) {
            if (!linkedHashSet.contains(Long.valueOf(courseInfo.getId()))) {
                List<CourseInfo> listFindOverlappingCourses = findOverlappingCourses(courseInfo, listSortedWith, linkedHashSet);
                if (!listFindOverlappingCourses.isEmpty()) {
                    List<CourseInfo> list = listFindOverlappingCourses;
                    Iterator<T> it = list.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int sectionStart = ((CourseInfo) it.next()).getSectionStart();
                    while (true) {
                        i = sectionStart;
                        while (it.hasNext()) {
                            sectionStart = ((CourseInfo) it.next()).getSectionStart();
                            if (i > sectionStart) {
                                break;
                            }
                        }
                    }
                    Iterator<T> it2 = list.iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int sectionEnd = ((CourseInfo) it2.next()).getSectionEnd();
                    while (true) {
                        i2 = sectionEnd;
                        while (it2.hasNext()) {
                            sectionEnd = ((CourseInfo) it2.next()).getSectionEnd();
                            if (i2 < sectionEnd) {
                                break;
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (((CourseInfo) obj2).getSectionStart() == i) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    if (it3.hasNext()) {
                        Object next = it3.next();
                        if (it3.hasNext()) {
                            long gmtCreate = ((CourseInfo) next).getGmtCreate();
                            do {
                                Object next2 = it3.next();
                                long gmtCreate2 = ((CourseInfo) next2).getGmtCreate();
                                if (gmtCreate > gmtCreate2) {
                                    next = next2;
                                    gmtCreate = gmtCreate2;
                                }
                            } while (it3.hasNext());
                        }
                        obj = next;
                    } else {
                        obj = null;
                    }
                    CourseInfo courseInfo2 = (CourseInfo) obj;
                    CourseInfo courseInfo3 = courseInfo2 == null ? (CourseInfo) CollectionsKt___CollectionsKt.first((List) listFindOverlappingCourses) : courseInfo2;
                    int dayOfWeek = courseInfo.getDayOfWeek();
                    List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: com.tmall.campus.course.preview.CoursePreviewViewModel$processDailyCourseGrouping$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CourseInfo) t).getGmtCreate()), Long.valueOf(((CourseInfo) t2).getGmtCreate()));
                        }
                    });
                    CourseColor default_gray = CourseColor.INSTANCE.getDEFAULT_GRAY();
                    String name = courseInfo3.getName();
                    if (name == null) {
                        name = "";
                    }
                    arrayList.add(new CourseGroup(dayOfWeek, i, i2, courseInfo3, listSortedWith2, default_gray, name, false, 128, null));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        linkedHashSet.add(Long.valueOf(((CourseInfo) it4.next()).getId()));
                    }
                } else {
                    continue;
                }
            }
        }
        return arrayList;
    }

    private final List<CourseInfo> findOverlappingCourses(CourseInfo targetCourse, List<CourseInfo> allCourses, Set<Long> processedCourses) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        arrayList2.add(targetCourse);
        while (!arrayList2.isEmpty()) {
            CourseInfo courseInfo = (CourseInfo) arrayList2.remove(0);
            if (!linkedHashSet.contains(Long.valueOf(courseInfo.getId())) && !processedCourses.contains(Long.valueOf(courseInfo.getId()))) {
                arrayList.add(courseInfo);
                linkedHashSet.add(Long.valueOf(courseInfo.getId()));
                for (CourseInfo courseInfo2 : allCourses) {
                    if (!linkedHashSet.contains(Long.valueOf(courseInfo2.getId())) && !processedCourses.contains(Long.valueOf(courseInfo2.getId())) && hasTimeOverlap(courseInfo, courseInfo2)) {
                        arrayList2.add(courseInfo2);
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean hasTimeOverlap(CourseInfo course1, CourseInfo course2) {
        return course1.getDayOfWeek() == course2.getDayOfWeek() && Math.max(course1.getSectionStart(), course2.getSectionStart()) <= Math.min(course1.getSectionEnd(), course2.getSectionEnd());
    }

    public final void onWeekChanged(int weekNo) {
        this.currentWeekNo.postValue(Integer.valueOf(weekNo));
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.preview.CoursePreviewViewModel$onApplyClicked$1 */
    /* JADX INFO: compiled from: CoursePreviewViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.preview.CoursePreviewViewModel$onApplyClicked$1", m86453f = "CoursePreviewViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221001(Continuation<? super C221001> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoursePreviewViewModel.this.new C221001(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            CourseApiService.CourseImportResult courseImportResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CoursePreviewViewModel$onApplyClicked$1$response$1 coursePreviewViewModel$onApplyClicked$1$response$1 = new CoursePreviewViewModel$onApplyClicked$1$response$1(CoursePreviewViewModel.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, coursePreviewViewModel$onApplyClicked$1$response$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse != null && baseResponse.getIsSuccessful() && (courseImportResult = (CourseApiService.CourseImportResult) baseResponse.getData()) != null && courseImportResult.getResult()) {
                    CoursePreviewViewModel.this.getApplyResult().postValue(Boxing.boxBoolean(true));
                } else {
                    CoursePreviewViewModel.this.getApplyResult().postValue(Boxing.boxBoolean(false));
                    MutableLiveData<String> errorMessage = CoursePreviewViewModel.this.getErrorMessage();
                    if (baseResponse == null || (message = baseResponse.getMessage()) == null) {
                        message = AMapException.AMAP_CLIENT_UNKNOWN_ERROR;
                    }
                    errorMessage.postValue(message);
                }
            } catch (Exception e) {
                CoursePreviewViewModel.this.getApplyResult().postValue(Boxing.boxBoolean(false));
                CoursePreviewViewModel.this.getErrorMessage().postValue(e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    public final void onApplyClicked() {
        if (this.havanaId != null && this.semesterId != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C221001(null), 3, null);
        } else {
            this.applyResult.postValue(Boolean.FALSE);
            this.errorMessage.postValue("缺少必要参数，无法导入课程表");
        }
    }
}
