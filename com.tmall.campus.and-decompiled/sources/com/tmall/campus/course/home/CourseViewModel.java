package com.tmall.campus.course.home;

import androidx.annotation.Keep;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.share.cipher.ShareCipherInfo;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.beautify.CourseColor;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.edit.CourseRepository;
import com.tmall.campus.course.event.CourseDataChangeEvent;
import com.tmall.campus.course.home.AITaskStatusResult;
import com.tmall.campus.course.home.CoursePushProcessor;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.timetable.CourseTimeTableItem;
import com.tmall.campus.course.timetable.CourseTimeTableWrapper;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.route.share.ShareType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 w2\u00020\u00012\u00020\u0002:\u0002wxB\u0007¢\u0006\u0004\bv\u0010\u0019J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0010\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00112\b\b\u0002\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J)\u0010$\u001a\u00020\u00052\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!H\u0002¢\u0006\u0004\b(\u0010)J/\u0010+\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!H\u0002¢\u0006\u0004\b-\u0010.J#\u00100\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020&0!H\u0002¢\u0006\u0004\b0\u0010.J9\u00106\u001a\b\u0012\u0004\u0012\u00020&0!2\u0006\u00101\u001a\u00020&2\f\u00102\u001a\b\u0012\u0004\u0012\u00020&0!2\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020\n2\u0006\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020&H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0005H\u0002¢\u0006\u0004\b<\u0010\u0019J\u0017\u0010=\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b=\u0010\u0007J\u000f\u0010>\u001a\u00020\u0005H\u0014¢\u0006\u0004\b>\u0010\u0019J \u0010@\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b@\u0010\rJ\r\u0010A\u001a\u00020\u0005¢\u0006\u0004\bA\u0010\u0019J\r\u0010B\u001a\u00020\u0005¢\u0006\u0004\bB\u0010\u0019J\r\u0010C\u001a\u00020\u0005¢\u0006\u0004\bC\u0010\u0019J\r\u0010D\u001a\u00020\u0005¢\u0006\u0004\bD\u0010\u0019J\u0010\u0010E\u001a\u00020\u0005H\u0086@¢\u0006\u0004\bE\u0010\u001cJ\u0015\u0010G\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\b¢\u0006\u0004\bG\u0010HJ%\u0010J\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!2\b\b\u0002\u0010I\u001a\u00020\n¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0005¢\u0006\u0004\bN\u0010\u0019J\r\u0010O\u001a\u00020\u0005¢\u0006\u0004\bO\u0010\u0019R\"\u0010P\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\n0V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R(\u0010^\u001a\b\u0012\u0004\u0012\u00020&0!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010)R\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020c0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010_R.\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010%R/\u0010j\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001f0V8\u0006¢\u0006\f\n\u0004\bj\u0010X\u001a\u0004\bk\u0010ZR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00030V8\u0006¢\u0006\f\n\u0004\bo\u0010X\u001a\u0004\bp\u0010ZR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020q0V8\u0006¢\u0006\f\n\u0004\br\u0010X\u001a\u0004\bs\u0010ZR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020\b0V8\u0006¢\u0006\f\n\u0004\bt\u0010X\u001a\u0004\bu\u0010Z¨\u0006y"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/tmall/campus/course/home/CoursePushProcessor$AITaskStatusObserver;", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "taskResult", "", "handlePushTaskStatusResult", "(Lcom/tmall/campus/course/home/AITaskStatusResult;)V", "", "ossKey", "", "fromOther", "importCourseByAI", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", AtomString.ATOM_EXT_context, "isPolling", "fetchAITaskStatus", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "result", "processAITaskStatusResult", "(Lcom/tmall/campus/apicenter/bean/BaseResponse;Z)Lcom/tmall/campus/course/home/AITaskStatusResult;", "taskStatusResult", "handlePollingTaskStatus", "(Lcom/tmall/campus/course/home/AITaskStatusResult;)Z", "stopAITaskPolling", "()V", "reinitializeData", "initializeSemester", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCourseData", "groupCourseData", "", "", "", "Lcom/tmall/campus/course/home/CourseGroup;", "weeklyData", "refreshWeeklyGroupedCourseData", "(Ljava/util/Map;)V", "Lcom/tmall/campus/course/home/CourseInfo;", "courses", "processCourseDataAndNotifyCalendar", "(Ljava/util/List;)V", "groupedCourses", "buildWeeklyGroupedCourseData", "(Ljava/util/List;)Ljava/util/Map;", "processCoursesGrouping", "(Ljava/util/List;)Ljava/util/List;", "dailyCourses", "processDailyCourseGrouping", "targetCourse", "allCourses", "", "", "processedCourses", "findOverlappingCourses", "(Lcom/tmall/campus/course/home/CourseInfo;Ljava/util/List;Ljava/util/Set;)Ljava/util/List;", "course1", "course2", "hasTimeOverlap", "(Lcom/tmall/campus/course/home/CourseInfo;Lcom/tmall/campus/course/home/CourseInfo;)Z", "processSectionTime", "onAITaskStatusReceived", "onCleared", "imagePath", "uploadCourseImage", "startAITaskPolling", "clearAITaskStatusResult", "shareCourseSchedule", "initializeData", "loadCourseData", "courseId", "removeCourseById", "(Ljava/lang/String;)V", "isDelete", "updateCourses", "(Ljava/util/List;Z)V", "getCurrentSemesterId", "()Ljava/lang/String;", "markGuideDidShow", "clearGuideDidShow", "guideDidShow", "Z", "getGuideDidShow", "()Z", "setGuideDidShow", "(Z)V", "Landroidx/lifecycle/MutableLiveData;", "courseDataLoading", "Landroidx/lifecycle/MutableLiveData;", "getCourseDataLoading", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "courseResponse", "Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "courseData", "Ljava/util/List;", "getCourseData", "()Ljava/util/List;", "setCourseData", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "sectionTime", "sectionTimeMap", "Ljava/util/Map;", "getSectionTimeMap", "()Ljava/util/Map;", "setSectionTimeMap", "weeklyGroupedCourseData", "getWeeklyGroupedCourseData", "Lkotlinx/coroutines/Job;", "aiPollingJob", "Lkotlinx/coroutines/Job;", "aiTaskStatusResult", "getAiTaskStatusResult", "Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult;", "courseShareResult", "getCourseShareResult", "toastMessage", "getToastMessage", "<init>", "Companion", "CourseShareResult", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCourseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseViewModel.kt\ncom/tmall/campus/course/home/CourseViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,889:1\n1#2:890\n1549#3:891\n1620#3,3:892\n1855#3:895\n350#3,7:896\n1856#3:903\n766#3:904\n857#3,2:905\n1477#3:907\n1502#3,3:908\n1505#3,3:918\n766#3:921\n857#3,2:922\n2333#3,14:924\n1045#3:938\n1855#3,2:939\n1179#3,2:941\n1253#3,4:943\n372#4,7:911\n*S KotlinDebug\n*F\n+ 1 CourseViewModel.kt\ncom/tmall/campus/course/home/CourseViewModel\n*L\n606#1:891\n606#1:892,3\n610#1:895\n611#1:896,7\n610#1:903\n699#1:904\n699#1:905,2\n748#1:907\n748#1:908,3\n748#1:918,3\n788#1:921\n788#1:922,2\n789#1:924,14\n797#1:938\n805#1:939,2\n872#1:941,2\n872#1:943,4\n748#1:911,7\n*E\n"})
public final class CourseViewModel extends ViewModel implements CoursePushProcessor.AITaskStatusObserver {

    @NotNull
    public static final Set<String> processedTaskIds = new LinkedHashSet();

    @Nullable
    public Job aiPollingJob;

    @Nullable
    public CourseApiService.CourseTabResponse courseResponse;
    public boolean guideDidShow;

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

    @NotNull
    public final MutableLiveData<AITaskStatusResult> aiTaskStatusResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<CourseShareResult> courseShareResult = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$fetchAITaskStatus$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel", m86453f = "CourseViewModel.kt", m86454i = {0, 0}, m86455l = {204}, m86456m = "fetchAITaskStatus", m86457n = {"this", "isPolling"}, m86458s = {"L$0", "Z$0"})
    public static final class C220801 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C220801(Continuation<? super C220801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseViewModel.this.fetchAITaskStatus(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$importCourseByAI$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel", m86453f = "CourseViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT}, m86456m = "importCourseByAI", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220821(Continuation<? super C220821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseViewModel.this.importCourseByAI(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$initializeSemester$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {524}, m86456m = "initializeSemester", m86457n = {}, m86458s = {})
    public static final class C220841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C220841(Continuation<? super C220841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseViewModel.this.initializeSemester(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$loadCourseData$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel", m86453f = "CourseViewModel.kt", m86454i = {0}, m86455l = {487}, m86456m = "loadCourseData", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220851 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220851(Continuation<? super C220851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseViewModel.this.loadCourseData(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$uploadCourseImage$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel", m86453f = "CourseViewModel.kt", m86454i = {0, 0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK, 156}, m86456m = "uploadCourseImage", m86457n = {"this", "fromOther", "this"}, m86458s = {"L$0", "Z$0", "L$0"})
    public static final class C220911 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C220911(Continuation<? super C220911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseViewModel.this.uploadCourseImage(null, false, this);
        }
    }

    public CourseViewModel() {
        CoursePushProcessor coursePushProcessor = CoursePushProcessor.INSTANCE;
        coursePushProcessor.init();
        coursePushProcessor.registerObserver(this);
    }

    public final boolean getGuideDidShow() {
        return this.guideDidShow;
    }

    public final void setGuideDidShow(boolean z) {
        this.guideDidShow = z;
    }

    @NotNull
    public final MutableLiveData<Boolean> getCourseDataLoading() {
        return this.courseDataLoading;
    }

    @NotNull
    public final List<CourseInfo> getCourseData() {
        return this.courseData;
    }

    public final void setCourseData(@NotNull List<CourseInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.courseData = list;
    }

    @NotNull
    public final Map<String, String> getSectionTimeMap() {
        return this.sectionTimeMap;
    }

    @NotNull
    public final MutableLiveData<Map<Integer, List<CourseGroup>>> getWeeklyGroupedCourseData() {
        return this.weeklyGroupedCourseData;
    }

    @NotNull
    public final MutableLiveData<AITaskStatusResult> getAiTaskStatusResult() {
        return this.aiTaskStatusResult;
    }

    @NotNull
    public final MutableLiveData<CourseShareResult> getCourseShareResult() {
        return this.courseShareResult;
    }

    @NotNull
    public final MutableLiveData<String> getToastMessage() {
        return this.toastMessage;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$handlePushTaskStatusResult$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$handlePushTaskStatusResult$1", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AITaskStatusResult $taskResult;
        int label;
        final /* synthetic */ CourseViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220811(AITaskStatusResult aITaskStatusResult, CourseViewModel courseViewModel, Continuation<? super C220811> continuation) {
            super(2, continuation);
            this.$taskResult = aITaskStatusResult;
            this.this$0 = courseViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220811(this.$taskResult, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CourseViewModel.processAITaskStatusResult$default(this.this$0, new BaseResponse(null, null, this.$taskResult, true), false, 2, null);
            return Unit.INSTANCE;
        }
    }

    public final void handlePushTaskStatusResult(AITaskStatusResult taskResult) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C220811(taskResult, this, null), 2, null);
    }

    @Override // com.tmall.campus.course.home.CoursePushProcessor.AITaskStatusObserver
    public void onAITaskStatusReceived(@NotNull AITaskStatusResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        handlePushTaskStatusResult(result);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        CoursePushProcessor.INSTANCE.unregisterObserver(this);
    }

    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult;", "", "status", "Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult$Status;", "message", "", "shareInfo", "Lcom/tmall/campus/route/share/ShareInfo;", "(Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult$Status;Ljava/lang/String;Lcom/tmall/campus/route/share/ShareInfo;)V", "getMessage", "()Ljava/lang/String;", "getShareInfo", "()Lcom/tmall/campus/route/share/ShareInfo;", "getStatus", "()Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult$Status;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Status", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CourseShareResult {

        @Nullable
        private final String message;

        @Nullable
        private final ShareInfo shareInfo;

        @NotNull
        private final Status status;

        public static /* synthetic */ CourseShareResult copy$default(CourseShareResult courseShareResult, Status status, String str, ShareInfo shareInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                status = courseShareResult.status;
            }
            if ((i & 2) != 0) {
                str = courseShareResult.message;
            }
            if ((i & 4) != 0) {
                shareInfo = courseShareResult.shareInfo;
            }
            return courseShareResult.copy(status, str, shareInfo);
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
        public final ShareInfo getShareInfo() {
            return this.shareInfo;
        }

        @NotNull
        public final CourseShareResult copy(@NotNull Status status, @Nullable String message, @Nullable ShareInfo shareInfo) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new CourseShareResult(status, message, shareInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CourseShareResult)) {
                return false;
            }
            CourseShareResult courseShareResult = (CourseShareResult) other;
            return this.status == courseShareResult.status && Intrinsics.areEqual(this.message, courseShareResult.message) && Intrinsics.areEqual(this.shareInfo, courseShareResult.shareInfo);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ShareInfo shareInfo = this.shareInfo;
            return iHashCode2 + (shareInfo != null ? shareInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CourseShareResult(status=" + this.status + ", message=" + this.message + ", shareInfo=" + this.shareInfo + DinamicTokenizer.TokenRPR;
        }

        public CourseShareResult(@NotNull Status status, @Nullable String str, @Nullable ShareInfo shareInfo) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.message = str;
            this.shareInfo = shareInfo;
        }

        public /* synthetic */ CourseShareResult(Status status, String str, ShareInfo shareInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(status, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : shareInfo);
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
        public final ShareInfo getShareInfo() {
            return this.shareInfo;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: CourseViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/course/home/CourseViewModel$CourseShareResult$Status;", "", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Status {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Status[] $VALUES;
            public static final Status SUCCESS = new Status("SUCCESS", 0);
            public static final Status ERROR = new Status("ERROR", 1);

            private static final /* synthetic */ Status[] $values() {
                return new Status[]{SUCCESS, ERROR};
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

            private Status(String str, int i) {
            }

            static {
                Status[] statusArr$values = $values();
                $VALUES = statusArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadCourseImage(@NotNull String str, boolean z, @NotNull Continuation<? super Unit> continuation) {
        C220911 c220911;
        CourseViewModel courseViewModel;
        String objectKey;
        if (continuation instanceof C220911) {
            c220911 = (C220911) continuation;
            int i = c220911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220911.label = i - Integer.MIN_VALUE;
            } else {
                c220911 = new C220911(continuation);
            }
        }
        Object objWithContext = c220911.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220911.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            try {
                this.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.processing());
                CoroutineDispatcher io2 = Dispatchers.getIO();
                CourseViewModel$uploadCourseImage$result$1 courseViewModel$uploadCourseImage$result$1 = new CourseViewModel$uploadCourseImage$result$1(str, null);
                c220911.L$0 = this;
                c220911.Z$0 = z;
                c220911.label = 1;
                objWithContext = BuildersKt.withContext(io2, courseViewModel$uploadCourseImage$result$1, c220911);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                courseViewModel = this;
            } catch (Exception unused) {
                str = this;
                str.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Unit.INSTANCE;
            }
            z = c220911.Z$0;
            courseViewModel = (CourseViewModel) c220911.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        OssResult ossResult = (OssResult) objWithContext;
        if (ossResult != null && (objectKey = ossResult.getObjectKey()) != null && objectKey.length() != 0) {
            String objectKey2 = ossResult.getObjectKey();
            if (objectKey2 != null) {
                c220911.L$0 = courseViewModel;
                c220911.label = 2;
                if (courseViewModel.importCourseByAI(objectKey2, z, c220911) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            courseViewModel.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object importCourseByAI(String str, boolean z, Continuation<? super Unit> continuation) {
        C220821 c220821;
        CourseViewModel courseViewModel;
        String id;
        BaseResponse baseResponse;
        CourseApiService.AIImportResult aIImportResult;
        if (continuation instanceof C220821) {
            c220821 = (C220821) continuation;
            int i = c220821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220821.label = i - Integer.MIN_VALUE;
            } else {
                c220821 = new C220821(continuation);
            }
        }
        Object objWithContext = c220821.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220821.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            try {
                SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
                if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
                    id = "";
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                CourseViewModel$importCourseByAI$result$1 courseViewModel$importCourseByAI$result$1 = new CourseViewModel$importCourseByAI$result$1(str, id, z, null);
                c220821.L$0 = this;
                c220821.label = 1;
                objWithContext = BuildersKt.withContext(io2, courseViewModel$importCourseByAI$result$1, c220821);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                courseViewModel = this;
                baseResponse = (BaseResponse) objWithContext;
                if (baseResponse == null) {
                    if (baseResponse != null) {
                        String message = "AI导入失败";
                        courseViewModel.toastMessage.postValue(message);
                        courseViewModel.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
                    }
                }
            } catch (Exception unused) {
                courseViewModel = this;
                courseViewModel.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            courseViewModel = (CourseViewModel) c220821.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
                baseResponse = (BaseResponse) objWithContext;
                if (baseResponse == null && baseResponse.getIsSuccessful() && (aIImportResult = (CourseApiService.AIImportResult) baseResponse.getData()) != null && aIImportResult.getResult()) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new CourseDataChangeEvent(CourseDataChangeEvent.CourseAction.AI_IMPORT, null, null, "AI导入成功", 6, null), false, false, 4, null);
                } else {
                    if (baseResponse != null || (message = baseResponse.getMessage()) == null) {
                        String message2 = "AI导入失败";
                    }
                    courseViewModel.toastMessage.postValue(message2);
                    courseViewModel.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
                }
            } catch (Exception unused2) {
                courseViewModel.aiTaskStatusResult.postValue(AITaskStatusResult.INSTANCE.failed());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchAITaskStatus(String str, boolean z, Continuation<? super AITaskStatusResult> continuation) {
        C220801 c220801;
        CourseViewModel courseViewModel;
        if (continuation instanceof C220801) {
            c220801 = (C220801) continuation;
            int i = c220801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220801.label = i - Integer.MIN_VALUE;
            } else {
                c220801 = new C220801(continuation);
            }
        }
        Object objWithContext = c220801.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220801.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                CourseViewModel$fetchAITaskStatus$result$1 courseViewModel$fetchAITaskStatus$result$1 = new CourseViewModel$fetchAITaskStatus$result$1(null);
                c220801.L$0 = this;
                c220801.Z$0 = z;
                c220801.label = 1;
                objWithContext = BuildersKt.withContext(io2, courseViewModel$fetchAITaskStatus$result$1, c220801);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                courseViewModel = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c220801.Z$0;
                courseViewModel = (CourseViewModel) c220801.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            return courseViewModel.processAITaskStatusResult((BaseResponse) objWithContext, z);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ AITaskStatusResult processAITaskStatusResult$default(CourseViewModel courseViewModel, BaseResponse baseResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return courseViewModel.processAITaskStatusResult(baseResponse, z);
    }

    public final AITaskStatusResult processAITaskStatusResult(BaseResponse<AITaskStatusResult> result, boolean isPolling) {
        if (result == null || !result.getIsSuccessful() || result.getData() == null) {
            return null;
        }
        AITaskStatusResult data = result.getData();
        Intrinsics.checkNotNull(data);
        AITaskStatusResult aITaskStatusResult = data;
        String taskId = aITaskStatusResult.getTaskId();
        if (taskId != null && !aITaskStatusResult.isPop() && processedTaskIds.contains(taskId)) {
            return aITaskStatusResult;
        }
        this.aiTaskStatusResult.postValue(aITaskStatusResult);
        String taskStatus = aITaskStatusResult.getTaskStatus();
        if ((Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.SUCCESS.getCode()) || Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.FAILED.getCode())) && taskId != null) {
            processedTaskIds.add(taskId);
        }
        if (!isPolling) {
            return aITaskStatusResult;
        }
        handlePollingTaskStatus(aITaskStatusResult);
        return aITaskStatusResult;
    }

    public final boolean handlePollingTaskStatus(AITaskStatusResult taskStatusResult) {
        if (!taskStatusResult.isPop()) {
            return false;
        }
        String taskStatus = taskStatusResult.getTaskStatus();
        if (Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.SUCCESS.getCode())) {
            refreshCourseData();
        } else if (!Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.FAILED.getCode())) {
            if (Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.PROCESSING.getCode())) {
                return false;
            }
            Intrinsics.areEqual(taskStatus, AITaskStatusResult.AITaskStatus.INIT.getCode());
            return false;
        }
        return true;
    }

    public final void startAITaskPolling() {
        stopAITaskPolling();
        this.aiPollingJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C220891(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$startAITaskPolling$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$startAITaskPolling$1", m86453f = "CourseViewModel.kt", m86454i = {0, 1, 2}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT, 311, 313}, m86456m = "invokeSuspend", m86457n = {"$this$launch", "$this$launch", "$this$launch"}, m86458s = {"L$0", "L$0", "L$0"})
    public static final class C220891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C220891(Continuation<? super C220891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C220891 c220891 = CourseViewModel.this.new C220891(continuation);
            c220891.L$0 = obj;
            return c220891;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[Catch: Exception -> 0x00b9, PHI: r1
  0x006e: PHI (r1v5 kotlinx.coroutines.CoroutineScope) = 
  (r1v3 kotlinx.coroutines.CoroutineScope)
  (r1v3 kotlinx.coroutines.CoroutineScope)
  (r1v6 kotlinx.coroutines.CoroutineScope)
  (r1v6 kotlinx.coroutines.CoroutineScope)
 binds: [B:23:0x004c, B:28:0x0069, B:40:0x0093, B:48:0x00b7] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00b9, blocks: (B:8:0x0015, B:39:0x0091, B:31:0x006e, B:33:0x0074, B:36:0x0081, B:41:0x0095, B:44:0x009c, B:47:0x00ad, B:13:0x0026, B:16:0x002e, B:22:0x004a, B:24:0x004e, B:29:0x006b, B:27:0x005f, B:19:0x003a), top: B:52:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0095 A[Catch: Exception -> 0x00b9, TryCatch #0 {Exception -> 0x00b9, blocks: (B:8:0x0015, B:39:0x0091, B:31:0x006e, B:33:0x0074, B:36:0x0081, B:41:0x0095, B:44:0x009c, B:47:0x00ad, B:13:0x0026, B:16:0x002e, B:22:0x004a, B:24:0x004e, B:29:0x006b, B:27:0x005f, B:19:0x003a), top: B:52:0x0009 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008e -> B:39:0x0091). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lb9
                goto L91
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L22:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lb9
                goto L81
            L2a:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lb9
                goto L4a
            L32:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                com.tmall.campus.course.home.CourseViewModel r8 = com.tmall.campus.course.home.CourseViewModel.this     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = "轮询-初始"
                r7.L$0 = r1     // Catch: java.lang.Exception -> Lb9
                r7.label = r4     // Catch: java.lang.Exception -> Lb9
                java.lang.Object r8 = com.tmall.campus.course.home.CourseViewModel.access$fetchAITaskStatus(r8, r5, r4, r7)     // Catch: java.lang.Exception -> Lb9
                if (r8 != r0) goto L4a
                return r0
            L4a:
                com.tmall.campus.course.home.AITaskStatusResult r8 = (com.tmall.campus.course.home.AITaskStatusResult) r8     // Catch: java.lang.Exception -> Lb9
                if (r8 == 0) goto L6e
                java.lang.String r8 = r8.getTaskStatus()     // Catch: java.lang.Exception -> Lb9
                com.tmall.campus.course.home.AITaskStatusResult$AITaskStatus r5 = com.tmall.campus.course.home.AITaskStatusResult.AITaskStatus.SUCCESS     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = r5.getCode()     // Catch: java.lang.Exception -> Lb9
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)     // Catch: java.lang.Exception -> Lb9
                if (r5 == 0) goto L5f
                goto L6b
            L5f:
                com.tmall.campus.course.home.AITaskStatusResult$AITaskStatus r5 = com.tmall.campus.course.home.AITaskStatusResult.AITaskStatus.FAILED     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = r5.getCode()     // Catch: java.lang.Exception -> Lb9
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)     // Catch: java.lang.Exception -> Lb9
                if (r8 == 0) goto L6e
            L6b:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> Lb9
                return r8
            L6e:
                boolean r8 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)     // Catch: java.lang.Exception -> Lb9
                if (r8 == 0) goto Lb9
                r7.L$0 = r1     // Catch: java.lang.Exception -> Lb9
                r7.label = r3     // Catch: java.lang.Exception -> Lb9
                r5 = 10000(0x2710, double:4.9407E-320)
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)     // Catch: java.lang.Exception -> Lb9
                if (r8 != r0) goto L81
                return r0
            L81:
                com.tmall.campus.course.home.CourseViewModel r8 = com.tmall.campus.course.home.CourseViewModel.this     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = "轮询"
                r7.L$0 = r1     // Catch: java.lang.Exception -> Lb9
                r7.label = r2     // Catch: java.lang.Exception -> Lb9
                java.lang.Object r8 = com.tmall.campus.course.home.CourseViewModel.access$fetchAITaskStatus(r8, r5, r4, r7)     // Catch: java.lang.Exception -> Lb9
                if (r8 != r0) goto L91
                return r0
            L91:
                com.tmall.campus.course.home.AITaskStatusResult r8 = (com.tmall.campus.course.home.AITaskStatusResult) r8     // Catch: java.lang.Exception -> Lb9
                if (r8 == 0) goto L6e
                boolean r5 = r8.isPop()     // Catch: java.lang.Exception -> Lb9
                if (r5 != 0) goto L9c
                goto Lb9
            L9c:
                java.lang.String r8 = r8.getTaskStatus()     // Catch: java.lang.Exception -> Lb9
                com.tmall.campus.course.home.AITaskStatusResult$AITaskStatus r5 = com.tmall.campus.course.home.AITaskStatusResult.AITaskStatus.SUCCESS     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = r5.getCode()     // Catch: java.lang.Exception -> Lb9
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)     // Catch: java.lang.Exception -> Lb9
                if (r5 == 0) goto Lad
                goto Lb9
            Lad:
                com.tmall.campus.course.home.AITaskStatusResult$AITaskStatus r5 = com.tmall.campus.course.home.AITaskStatusResult.AITaskStatus.FAILED     // Catch: java.lang.Exception -> Lb9
                java.lang.String r5 = r5.getCode()     // Catch: java.lang.Exception -> Lb9
                boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)     // Catch: java.lang.Exception -> Lb9
                if (r8 == 0) goto L6e
            Lb9:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tmall.campus.course.home.CourseViewModel.C220891.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void stopAITaskPolling() {
        Job job = this.aiPollingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.aiPollingJob = null;
    }

    public final void clearAITaskStatusResult() {
        this.aiTaskStatusResult.postValue(null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$shareCourseSchedule$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$shareCourseSchedule$1", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220881(Continuation<? super C220881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseViewModel.this.new C220881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objWithContext;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CourseViewModel$shareCourseSchedule$1$result$1 courseViewModel$shareCourseSchedule$1$result$1 = new CourseViewModel$shareCourseSchedule$1$result$1(null);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(io2, courseViewModel$shareCourseSchedule$1$result$1, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                ShareCipherInfo shareCipherInfo = (ShareCipherInfo) objWithContext;
                if (shareCipherInfo != null) {
                    String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync());
                    if (strEncryptUserId == null) {
                        strEncryptUserId = "";
                    }
                    String currentSemesterId = CourseViewModel.this.getCurrentSemesterId();
                    if (currentSemesterId == null) {
                        currentSemesterId = "";
                    }
                    String str = "tmallcampus://course/preview?shareHavanaId=" + strEncryptUserId + "&shareSemesterId=" + currentSemesterId;
                    String shareLinkTitle = shareCipherInfo.getShareLinkTitle();
                    if (shareLinkTitle == null) {
                        shareLinkTitle = Resource.getString(R$string.my_course_schedule);
                    }
                    String str2 = shareLinkTitle;
                    String shareLinkDesc = shareCipherInfo.getShareLinkDesc();
                    if (shareLinkDesc == null) {
                        shareLinkDesc = Resource.getString(R$string.check_my_course_arrangement);
                    }
                    CourseViewModel.this.getCourseShareResult().postValue(new CourseShareResult(CourseShareResult.Status.SUCCESS, Resource.getString(R$string.share_cipher_generate_success), new ShareInfo("panel", new ShareData(str2, shareLinkDesc, shareCipherInfo.getShareLinkImage(), shareCipherInfo.getShareLinkUrl(), shareCipherInfo.getCipher(), ShareType.LINK.getType(), null, shareCipherInfo.getShareLinkImage(), str), "{\"source\":\"course_schedule_share\"}", true)));
                } else {
                    CourseViewModel.this.getCourseShareResult().postValue(new CourseShareResult(CourseShareResult.Status.ERROR, Resource.getString(R$string.share_cipher_generate_failed), null, 4, null));
                }
            } catch (Exception e) {
                MutableLiveData<CourseShareResult> courseShareResult = CourseViewModel.this.getCourseShareResult();
                CourseShareResult.Status status = CourseShareResult.Status.ERROR;
                int i2 = R$string.share_exception_prefix;
                String message = e.getMessage();
                courseShareResult.postValue(new CourseShareResult(status, Resource.getString(i2, message != null ? message : ""), null, 4, null));
            }
            return Unit.INSTANCE;
        }
    }

    public final void shareCourseSchedule() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C220881(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.home.CourseViewModel$initializeData$1 */
    /* JADX INFO: compiled from: CourseViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$initializeData$1", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {446, 448, 467}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCourseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseViewModel.kt\ncom/tmall/campus/course/home/CourseViewModel$initializeData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,889:1\n1#2:890\n*E\n"})
    public static final class C220831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C220831(Continuation<? super C220831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CourseViewModel.this.new C220831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C220831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: Exception -> 0x00fa, TryCatch #0 {Exception -> 0x00fa, blocks: (B:7:0x0012, B:42:0x00f4, B:11:0x001f, B:21:0x0064, B:23:0x0068, B:25:0x0078, B:27:0x0082, B:28:0x008b, B:30:0x0095, B:31:0x009e, B:33:0x00a8, B:34:0x00b1, B:36:0x00c1, B:38:0x00ca, B:39:0x00e9, B:12:0x0023, B:18:0x004c, B:15:0x002a), top: B:47:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00f3 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            CourseApiService.CourseTabResponse courseTabResponse;
            CourseViewModel courseViewModel;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception unused) {
                CourseViewModel.this.getCourseDataLoading().postValue(Boxing.boxBoolean(false));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CourseViewModel.this.setGuideDidShow(((Boolean) KVPreferences.INSTANCE.get("course_guide_showed", Boxing.boxBoolean(false))).booleanValue());
                CourseViewModel courseViewModel2 = CourseViewModel.this;
                this.label = 1;
                if (courseViewModel2.initializeSemester(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        CourseViewModel.this.startAITaskPolling();
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    courseTabResponse = (CourseApiService.CourseTabResponse) obj;
                    if (courseTabResponse != null) {
                        CourseViewModel.this.courseResponse = courseTabResponse;
                        ArrayList arrayList = new ArrayList();
                        if (courseTabResponse.getTimeTable() != null) {
                            List<CourseTimeTableItem> morningList = courseTabResponse.getTimeTable().getMorningList();
                            if (morningList != null) {
                                Boxing.boxBoolean(arrayList.addAll(morningList));
                            }
                            List<CourseTimeTableItem> afternoonList = courseTabResponse.getTimeTable().getAfternoonList();
                            if (afternoonList != null) {
                                Boxing.boxBoolean(arrayList.addAll(afternoonList));
                            }
                            List<CourseTimeTableItem> eveningList = courseTabResponse.getTimeTable().getEveningList();
                            if (eveningList != null) {
                                Boxing.boxBoolean(arrayList.addAll(eveningList));
                            }
                        }
                        CourseViewModel.this.sectionTime = arrayList;
                        CourseViewModel.this.processSectionTime();
                        if (courseTabResponse.getCourseList() != null && (!r1.isEmpty())) {
                            CourseViewModel.this.setCourseData(courseTabResponse.getCourseList());
                            CourseViewModel courseViewModel3 = CourseViewModel.this;
                            courseViewModel3.processCourseDataAndNotifyCalendar(courseViewModel3.getCourseData());
                            CourseViewModel.this.getCourseDataLoading().postValue(Boxing.boxBoolean(false));
                        }
                    }
                    courseViewModel = CourseViewModel.this;
                    this.label = 3;
                    if (courseViewModel.loadCourseData(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CourseViewModel.this.startAITaskPolling();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            CourseViewModel.this.getCourseDataLoading().postValue(Boxing.boxBoolean(true));
            CourseRepository courseRepository = CourseRepository.INSTANCE;
            this.label = 2;
            obj = courseRepository.getCachedCourseData(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            courseTabResponse = (CourseApiService.CourseTabResponse) obj;
            if (courseTabResponse != null) {
            }
            courseViewModel = CourseViewModel.this;
            this.label = 3;
            if (courseViewModel.loadCourseData(this) == coroutine_suspended) {
            }
            CourseViewModel.this.startAITaskPolling();
            return Unit.INSTANCE;
        }
    }

    public final void initializeData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C220831(null), 2, null);
    }

    public final void reinitializeData() {
        SemesterInfoManager.INSTANCE.clearSemesterCache();
        initializeData();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadCourseData(@NotNull Continuation<? super Unit> continuation) {
        C220851 c220851;
        String id;
        CourseViewModel courseViewModel;
        String string;
        ErrorCode code;
        String value;
        List<CourseInfo> listEmptyList;
        if (continuation instanceof C220851) {
            c220851 = (C220851) continuation;
            int i = c220851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220851.label = i - Integer.MIN_VALUE;
            } else {
                c220851 = new C220851(continuation);
            }
        }
        Object objLoadCourseData = c220851.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220851.label;
        String str = "";
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLoadCourseData);
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
                id = "";
            }
            CourseRepository courseRepository = CourseRepository.INSTANCE;
            c220851.L$0 = this;
            c220851.label = 1;
            objLoadCourseData = courseRepository.loadCourseData(id, c220851);
            if (objLoadCourseData == coroutine_suspended) {
                return coroutine_suspended;
            }
            courseViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            courseViewModel = (CourseViewModel) c220851.L$0;
            ResultKt.throwOnFailure(objLoadCourseData);
        }
        BaseResponse baseResponse = (BaseResponse) objLoadCourseData;
        if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            courseViewModel.courseResponse = (CourseApiService.CourseTabResponse) baseResponse.getData();
            CourseApiService.CourseTabResponse courseTabResponse = (CourseApiService.CourseTabResponse) baseResponse.getData();
            if (courseTabResponse == null || (listEmptyList = courseTabResponse.getCourseList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CourseApiService.CourseTabResponse courseTabResponse2 = (CourseApiService.CourseTabResponse) baseResponse.getData();
            CourseTimeTableWrapper timeTable = courseTabResponse2 != null ? courseTabResponse2.getTimeTable() : null;
            if (timeTable != null) {
                ArrayList arrayList = new ArrayList();
                List<CourseTimeTableItem> morningList = timeTable.getMorningList();
                if (morningList != null) {
                    Boxing.boxBoolean(arrayList.addAll(morningList));
                }
                List<CourseTimeTableItem> afternoonList = timeTable.getAfternoonList();
                if (afternoonList != null) {
                    Boxing.boxBoolean(arrayList.addAll(afternoonList));
                }
                List<CourseTimeTableItem> eveningList = timeTable.getEveningList();
                if (eveningList != null) {
                    Boxing.boxBoolean(arrayList.addAll(eveningList));
                }
                courseViewModel.sectionTime = arrayList;
            } else {
                courseViewModel.sectionTime = CollectionsKt__CollectionsKt.emptyList();
            }
            courseViewModel.processSectionTime();
            courseViewModel.courseData = listEmptyList;
            courseViewModel.processCourseDataAndNotifyCalendar(listEmptyList);
            courseViewModel.courseDataLoading.postValue(Boxing.boxBoolean(false));
        } else {
            courseViewModel.courseDataLoading.postValue(Boxing.boxBoolean(false));
            if (baseResponse == null || (string = baseResponse.getMessage()) == null) {
                string = Resource.getString(R$string.load_course_data_failed);
            }
            courseViewModel.toastMessage.postValue(string);
            if (baseResponse != null && (code = baseResponse.getCode()) != null && (value = code.getValue()) != null) {
                str = value;
            }
            if (Intrinsics.areEqual(str, "FAIL_SERV_COURSE_SEMESTER_NOT_EXIST")) {
                courseViewModel.reinitializeData();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initializeSemester(Continuation<? super Unit> continuation) {
        C220841 c220841;
        if (continuation instanceof C220841) {
            c220841 = (C220841) continuation;
            int i = c220841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220841.label = i - Integer.MIN_VALUE;
            } else {
                c220841 = new C220841(continuation);
            }
        }
        Object obj = c220841.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220841.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                c220841.label = 1;
                if (SemesterInfoManager.loadSemesterInfo$default(semesterInfoManager, false, c220841, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public final void refreshCourseData() {
        try {
            refreshWeeklyGroupedCourseData(buildWeeklyGroupedCourseData(processCoursesGrouping(this.courseData)));
            this.courseDataLoading.postValue(Boolean.FALSE);
        } catch (Exception unused) {
            this.courseDataLoading.postValue(Boolean.FALSE);
        }
    }

    public final void removeCourseById(@NotNull String courseId) {
        Intrinsics.checkNotNullParameter(courseId, "courseId");
        List<CourseInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.courseData);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(courseId);
        if (longOrNull != null) {
            final long jLongValue = longOrNull.longValue();
            if (CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new Function1<CourseInfo, Boolean>() { // from class: com.tmall.campus.course.home.CourseViewModel$removeCourseById$removed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull CourseInfo it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it.getId() == jLongValue);
                }
            })) {
                this.courseData = mutableList;
                groupCourseData();
                processCourseDataAndNotifyCalendar(this.courseData);
                CourseApiService.CourseTabResponse courseTabResponse = this.courseResponse;
                CourseApiService.CourseTabResponse courseTabResponseCopy$default = courseTabResponse != null ? CourseApiService.CourseTabResponse.copy$default(courseTabResponse, null, null, null, null, this.courseData, null, 47, null) : null;
                SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
                String id = currentSemesterInfo != null ? currentSemesterInfo.getId() : null;
                if (id == null || courseTabResponseCopy$default == null) {
                    return;
                }
                CourseRepository.INSTANCE.saveCourseDataToCache(id, courseTabResponseCopy$default);
            }
        }
    }

    public static /* synthetic */ void updateCourses$default(CourseViewModel courseViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        courseViewModel.updateCourses(list, z);
    }

    public final void updateCourses(@NotNull List<CourseInfo> courses, boolean isDelete) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        List<CourseInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.courseData);
        if (isDelete) {
            List<CourseInfo> list = courses;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((CourseInfo) it.next()).getId()));
            }
            final Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
            CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new Function1<CourseInfo, Boolean>() { // from class: com.tmall.campus.course.home.CourseViewModel.updateCourses.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull CourseInfo it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return Boolean.valueOf(set.contains(Long.valueOf(it2.getId())));
                }
            });
        } else {
            for (CourseInfo courseInfo : courses) {
                Iterator<CourseInfo> it2 = mutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    } else if (it2.next().getId() == courseInfo.getId()) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    mutableList.set(i, courseInfo);
                } else {
                    mutableList.add(courseInfo);
                }
            }
        }
        this.courseData = mutableList;
        groupCourseData();
        processCourseDataAndNotifyCalendar(mutableList);
        CourseApiService.CourseTabResponse courseTabResponse = this.courseResponse;
        CourseApiService.CourseTabResponse courseTabResponseCopy$default = courseTabResponse != null ? CourseApiService.CourseTabResponse.copy$default(courseTabResponse, null, null, null, null, this.courseData, null, 47, null) : null;
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        String id = currentSemesterInfo != null ? currentSemesterInfo.getId() : null;
        if (id == null || courseTabResponseCopy$default == null) {
            return;
        }
        CourseRepository.INSTANCE.saveCourseDataToCache(id, courseTabResponseCopy$default);
    }

    public final void groupCourseData() {
        refreshWeeklyGroupedCourseData(buildWeeklyGroupedCourseData(processCoursesGrouping(this.courseData)));
    }

    public final void refreshWeeklyGroupedCourseData(Map<Integer, ? extends List<CourseGroup>> weeklyData) {
        this.weeklyGroupedCourseData.postValue(weeklyData);
    }

    @Nullable
    public final String getCurrentSemesterId() {
        try {
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            if (currentSemesterInfo != null) {
                return currentSemesterInfo.getId();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void processCourseDataAndNotifyCalendar(List<CourseInfo> courses) {
        refreshWeeklyGroupedCourseData(buildWeeklyGroupedCourseData(processCoursesGrouping(courses)));
    }

    public final Map<Integer, List<CourseGroup>> buildWeeklyGroupedCourseData(List<CourseGroup> groupedCourses) {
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

    public final List<CourseGroup> processCoursesGrouping(List<CourseInfo> courses) {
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
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, ComparisonsKt__ComparisonsKt.compareBy(new Function1<CourseGroup, Comparable<?>>() { // from class: com.tmall.campus.course.home.CourseViewModel.processCoursesGrouping.1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Comparable<?> invoke(@NotNull CourseGroup it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.getDayOfWeek());
            }
        }, new Function1<CourseGroup, Comparable<?>>() { // from class: com.tmall.campus.course.home.CourseViewModel.processCoursesGrouping.2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Comparable<?> invoke(@NotNull CourseGroup it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Integer.valueOf(it.getSectionStart());
            }
        }));
    }

    public final List<CourseGroup> processDailyCourseGrouping(List<CourseInfo> dailyCourses) {
        int i;
        int i2;
        Object obj;
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        final Comparator comparator = new Comparator() { // from class: com.tmall.campus.course.home.CourseViewModel$processDailyCourseGrouping$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CourseInfo) t).getSectionStart()), Integer.valueOf(((CourseInfo) t2).getSectionStart()));
            }
        };
        List<CourseInfo> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(dailyCourses, new Comparator() { // from class: com.tmall.campus.course.home.CourseViewModel$processDailyCourseGrouping$$inlined$thenBy$1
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
                    if (it2.hasNext()) {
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
                        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: com.tmall.campus.course.home.CourseViewModel$processDailyCourseGrouping$$inlined$sortedBy$1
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
                        throw new NoSuchElementException();
                    }
                } else {
                    continue;
                }
            }
        }
        return arrayList;
    }

    public final List<CourseInfo> findOverlappingCourses(CourseInfo targetCourse, List<CourseInfo> allCourses, Set<Long> processedCourses) {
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

    public final boolean hasTimeOverlap(CourseInfo course1, CourseInfo course2) {
        return course1.getDayOfWeek() == course2.getDayOfWeek() && Math.max(course1.getSectionStart(), course2.getSectionStart()) <= Math.min(course1.getSectionEnd(), course2.getSectionEnd());
    }

    public final void processSectionTime() {
        List<CourseTimeTableItem> list = this.sectionTime;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (CourseTimeTableItem courseTimeTableItem : list) {
            Pair pairM86450to = TuplesKt.m86450to(String.valueOf(courseTimeTableItem.getSectionNO()), courseTimeTableItem.getStartTime() + '\n' + courseTimeTableItem.getEndTime());
            linkedHashMap.put(pairM86450to.getFirst(), pairM86450to.getSecond());
        }
        this.sectionTimeMap = linkedHashMap;
    }

    public final void markGuideDidShow() {
        this.guideDidShow = true;
        KVPreferences.INSTANCE.put("course_guide_showed", Boolean.TRUE);
    }

    public final void clearGuideDidShow() {
        this.guideDidShow = false;
        KVPreferences.INSTANCE.remove("course_guide_showed");
    }
}
