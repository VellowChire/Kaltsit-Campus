package com.tmall.campus.course.edit;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.home.AITaskStatusResult;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u00106J\"\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0017\u0010\tJ(\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0004\b\u001f\u0010 J*\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\"\u0010#J*\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0086@¢\u0006\u0004\b(\u0010)J*\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0086@¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\u00020.2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b/\u00100R\u001c\u00103\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m86443d2 = {"Lcom/tmall/campus/course/edit/CourseRepository;", "", "", "semesterId", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "loadCourseData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedCourseData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "", "saveCourseDataToCache", "(Ljava/lang/String;Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;)V", "clearCourseDataCache", "(Ljava/lang/String;)V", "ossKey", "", "fromOther", "Lcom/tmall/campus/course/edit/CourseApiService$AIImportResult;", "importCourseByAI", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "getAITaskStatus", "", "Lcom/tmall/campus/course/home/CourseInfo;", "courseList", "Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateResult;", "createCourse", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "courseId", "updateCourse", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/course/edit/CourseApiService$DeleteCourseResult;", "deleteCourse", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareHavanaId", "", "shareSemesterId", "Lcom/tmall/campus/course/edit/CourseApiService$CoursePreviewResponse;", "getCoursePreviewData", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseImportResult;", "importSharedCourseTable", "getUserSpecificCourseKey", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateRequest;", "convertToCreateRequest", "(Ljava/util/List;)Lcom/tmall/campus/course/edit/CourseApiService$CourseCreateRequest;", "Lcom/tmall/campus/course/edit/CourseApiService;", "kotlin.jvm.PlatformType", "courseApiService", "Lcom/tmall/campus/course/edit/CourseApiService;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCourseRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseRepository.kt\ncom/tmall/campus/course/edit/CourseRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,311:1\n1549#2:312\n1620#2,3:313\n*S KotlinDebug\n*F\n+ 1 CourseRepository.kt\ncom/tmall/campus/course/edit/CourseRepository\n*L\n207#1:312\n207#1:313,3\n*E\n"})
public final class CourseRepository {

    @NotNull
    public static final CourseRepository INSTANCE = new CourseRepository();
    public static final CourseApiService courseApiService = (CourseApiService) APICenter.get().create(CourseApiService.class);

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$getCachedCourseData$1 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository", m86453f = "CourseRepository.kt", m86454i = {0}, m86455l = {65}, m86456m = "getCachedCourseData", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220471(Continuation<? super C220471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CourseRepository.this.getCachedCourseData(this);
        }
    }

    public final String getUserSpecificCourseKey(String semesterId) {
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        if (uIDSync != null && uIDSync.length() != 0) {
            return "course_data_cache_" + semesterId + '_' + uIDSync;
        }
        return "course_data_cache_" + semesterId;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$loadCourseData$2 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseTabResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository$loadCourseData$2", m86453f = "CourseRepository.kt", m86454i = {}, m86455l = {49}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.CourseTabResponse>>, Object> {
        final /* synthetic */ String $semesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220512(String str, Continuation<? super C220512> continuation) {
            super(2, continuation);
            this.$semesterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220512(this.$semesterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.CourseTabResponse>> continuation) {
            return ((C220512) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            CourseApiService.CourseTabResponse courseTabResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<CourseApiService.CourseTabResponse> courseData = CourseRepository.courseApiService.getCourseData(this.$semesterId);
                if (courseData == null) {
                    baseResponse = null;
                    if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null && (courseTabResponse = (CourseApiService.CourseTabResponse) baseResponse.getData()) != null) {
                        CourseRepository.INSTANCE.saveCourseDataToCache(this.$semesterId, courseTabResponse);
                    }
                    return baseResponse;
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(courseData, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            if (baseResponse != null) {
                CourseRepository.INSTANCE.saveCourseDataToCache(this.$semesterId, courseTabResponse);
            }
            return baseResponse;
        }
    }

    @Nullable
    public final Object loadCourseData(@NotNull String str, @NotNull Continuation<? super BaseResponse<CourseApiService.CourseTabResponse>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220512(str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCachedCourseData(@NotNull Continuation<? super CourseApiService.CourseTabResponse> continuation) {
        C220471 c220471;
        CourseRepository courseRepository;
        String id;
        if (continuation instanceof C220471) {
            c220471 = (C220471) continuation;
            int i = c220471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220471.label = i - Integer.MIN_VALUE;
            } else {
                c220471 = new C220471(continuation);
            }
        }
        Object objLoadSemesterInfo$default = c220471.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220471.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLoadSemesterInfo$default);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                c220471.L$0 = this;
                c220471.label = 1;
                objLoadSemesterInfo$default = SemesterInfoManager.loadSemesterInfo$default(semesterInfoManager, false, c220471, 1, null);
                if (objLoadSemesterInfo$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                courseRepository = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                courseRepository = (CourseRepository) c220471.L$0;
                ResultKt.throwOnFailure(objLoadSemesterInfo$default);
            }
            SemesterInfo semesterInfo = (SemesterInfo) objLoadSemesterInfo$default;
            if (semesterInfo == null || (id = semesterInfo.getId()) == null) {
                throw new RuntimeException("加载课程数据失败：无法获取学期ID，请先初始化学期信息");
            }
            String str = (String) KVPreferences.INSTANCE.get(courseRepository.getUserSpecificCourseKey(id), "");
            if (str.length() > 0) {
                return (CourseApiService.CourseTabResponse) JSON.parseObject(str, CourseApiService.CourseTabResponse.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void saveCourseDataToCache(@NotNull String semesterId, @NotNull CourseApiService.CourseTabResponse data) {
        Intrinsics.checkNotNullParameter(semesterId, "semesterId");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            KVPreferences.INSTANCE.put(getUserSpecificCourseKey(semesterId), JSON.toJSONString(data));
        } catch (Exception unused) {
        }
    }

    public final void clearCourseDataCache(@Nullable String semesterId) {
        if (semesterId == null) {
            try {
                SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
                semesterId = currentSemesterInfo != null ? currentSemesterInfo.getId() : null;
            } catch (Exception unused) {
                return;
            }
        }
        if (semesterId != null && semesterId.length() != 0) {
            KVPreferences.INSTANCE.remove(getUserSpecificCourseKey(semesterId));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$importCourseByAI$2 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$AIImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository$importCourseByAI$2", m86453f = "CourseRepository.kt", m86454i = {}, m86455l = {Opcodes.IAND}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.AIImportResult>>, Object> {
        final /* synthetic */ boolean $fromOther;
        final /* synthetic */ String $ossKey;
        final /* synthetic */ String $semesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220492(String str, String str2, boolean z, Continuation<? super C220492> continuation) {
            super(2, continuation);
            this.$ossKey = str;
            this.$semesterId = str2;
            this.$fromOther = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220492(this.$ossKey, this.$semesterId, this.$fromOther, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.AIImportResult>> continuation) {
            return ((C220492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<CourseApiService.AIImportResult> aPICallImportCourseByAI = CourseRepository.courseApiService.importCourseByAI(this.$ossKey, this.$semesterId, this.$fromOther);
                if (aPICallImportCourseByAI == null) {
                    baseResponse = null;
                    if (baseResponse != null) {
                        baseResponse.getIsSuccessful();
                    }
                    return baseResponse;
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallImportCourseByAI, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            if (baseResponse != null) {
            }
            return baseResponse;
        }
    }

    @Nullable
    public final Object importCourseByAI(@NotNull String str, @NotNull String str2, boolean z, @NotNull Continuation<? super BaseResponse<CourseApiService.AIImportResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220492(str, str2, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$getAITaskStatus$2 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository$getAITaskStatus$2", m86453f = "CourseRepository.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<AITaskStatusResult>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C220462(Continuation<? super C220462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C220462 c220462 = new C220462(continuation);
            c220462.L$0 = obj;
            return c220462;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<AITaskStatusResult>> continuation) {
            return ((C220462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0047 A[Catch: Exception -> 0x004c, TRY_LEAVE, TryCatch #0 {Exception -> 0x004c, blocks: (B:5:0x000c, B:20:0x0041, B:23:0x0047, B:10:0x001f, B:12:0x0027, B:15:0x002e, B:17:0x0038), top: B:27:0x0008 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String id;
            BaseResponse baseResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
                    if (currentSemesterInfo != null && (id = currentSemesterInfo.getId()) != null) {
                        APICall<AITaskStatusResult> aITaskStatus = CourseRepository.courseApiService.getAITaskStatus(id);
                        if (aITaskStatus == null) {
                            baseResponse = null;
                            if (baseResponse != null) {
                                baseResponse.getIsSuccessful();
                            }
                            return baseResponse;
                        }
                        this.label = 1;
                        obj = MtopResponseExtensionsKt.executeImpl(aITaskStatus, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                baseResponse = (BaseResponse) obj;
                if (baseResponse != null) {
                }
                return baseResponse;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object getAITaskStatus(@NotNull Continuation<? super BaseResponse<AITaskStatusResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220462(null), continuation);
    }

    @Nullable
    public final Object createCourse(@NotNull List<CourseInfo> list, @NotNull Continuation<? super BaseResponse<CourseApiService.CourseCreateResult>> continuation) {
        String id;
        CourseApiService.CourseCreateRequest courseCreateRequestConvertToCreateRequest = convertToCreateRequest(list);
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
            return null;
        }
        CourseApiService courseApiService2 = courseApiService;
        int startYear = courseCreateRequestConvertToCreateRequest.getStartYear();
        int endYear = courseCreateRequestConvertToCreateRequest.getEndYear();
        int term = courseCreateRequestConvertToCreateRequest.getTerm();
        String jSONString = JSON.toJSONString(courseCreateRequestConvertToCreateRequest.getTimeSlots());
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        APICall<CourseApiService.CourseCreateResult> aPICallCreateCourse = courseApiService2.createCourse(startYear, endYear, term, id, jSONString);
        if (aPICallCreateCourse == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallCreateCourse, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    public final CourseApiService.CourseCreateRequest convertToCreateRequest(List<CourseInfo> courseList) {
        Calendar calendar = Calendar.getInstance();
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2) + 1;
        if (2 <= i3 && i3 < 8) {
            i = 2;
        }
        int i4 = i == 2 ? i2 : i2 + 1;
        List<CourseInfo> list = courseList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (CourseInfo courseInfo : list) {
            String name = courseInfo.getName();
            String str = name == null ? "" : name;
            int sectionStart = courseInfo.getSectionStart();
            int sectionEnd = courseInfo.getSectionEnd();
            int dayOfWeek = courseInfo.getDayOfWeek();
            String weeks = courseInfo.getWeeks();
            String str2 = weeks == null ? "" : weeks;
            String teacher = courseInfo.getTeacher();
            String str3 = teacher == null ? "" : teacher;
            String classroom = courseInfo.getClassroom();
            if (classroom == null) {
                classroom = "";
            }
            arrayList.add(new CourseApiService.TimeSlot(str, sectionStart, sectionEnd, dayOfWeek, str2, str3, classroom));
        }
        return new CourseApiService.CourseCreateRequest(i2, i4, i, arrayList);
    }

    @Nullable
    public final Object updateCourse(@NotNull String str, @NotNull List<CourseInfo> list, @NotNull Continuation<? super BaseResponse<CourseApiService.CourseCreateResult>> continuation) {
        String id;
        CourseApiService.CourseCreateRequest courseCreateRequestConvertToCreateRequest = convertToCreateRequest(list);
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
            return null;
        }
        CourseApiService courseApiService2 = courseApiService;
        long j = Long.parseLong(str);
        String jSONString = JSON.toJSONString(courseCreateRequestConvertToCreateRequest.getTimeSlots());
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        APICall<CourseApiService.CourseCreateResult> aPICallUpdateCourse = courseApiService2.updateCourse(j, id, jSONString);
        if (aPICallUpdateCourse == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallUpdateCourse, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object deleteCourse(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<CourseApiService.DeleteCourseResult>> continuation) {
        APICall<CourseApiService.DeleteCourseResult> aPICallDeleteCourse = courseApiService.deleteCourse(str, str2);
        if (aPICallDeleteCourse == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallDeleteCourse, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$getCoursePreviewData$2 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CoursePreviewResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository$getCoursePreviewData$2", m86453f = "CourseRepository.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220482 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.CoursePreviewResponse>>, Object> {
        final /* synthetic */ String $shareHavanaId;
        final /* synthetic */ long $shareSemesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220482(String str, long j, Continuation<? super C220482> continuation) {
            super(2, continuation);
            this.$shareHavanaId = str;
            this.$shareSemesterId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220482(this.$shareHavanaId, this.$shareSemesterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.CoursePreviewResponse>> continuation) {
            return ((C220482) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:5:0x000c, B:15:0x0032, B:18:0x0038, B:10:0x001b, B:12:0x0029), top: B:22:0x0008 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<CourseApiService.CoursePreviewResponse> coursePreviewData = CourseRepository.courseApiService.getCoursePreviewData(this.$shareHavanaId, this.$shareSemesterId);
                    if (coursePreviewData == null) {
                        baseResponse = null;
                        if (baseResponse != null) {
                            baseResponse.getIsSuccessful();
                        }
                        return baseResponse;
                    }
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImpl(coursePreviewData, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                baseResponse = (BaseResponse) obj;
                if (baseResponse != null) {
                }
                return baseResponse;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object getCoursePreviewData(@NotNull String str, long j, @NotNull Continuation<? super BaseResponse<CourseApiService.CoursePreviewResponse>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220482(str, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.edit.CourseRepository$importSharedCourseTable$2 */
    /* JADX INFO: compiled from: CourseRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.edit.CourseRepository$importSharedCourseTable$2", m86453f = "CourseRepository.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C220502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.CourseImportResult>>, Object> {
        final /* synthetic */ String $shareHavanaId;
        final /* synthetic */ long $shareSemesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C220502(String str, long j, Continuation<? super C220502> continuation) {
            super(2, continuation);
            this.$shareHavanaId = str;
            this.$shareSemesterId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220502(this.$shareHavanaId, this.$shareSemesterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.CourseImportResult>> continuation) {
            return ((C220502) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            CourseApiService.CourseImportResult courseImportResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<CourseApiService.CourseImportResult> aPICallImportSharedCourseTable = CourseRepository.courseApiService.importSharedCourseTable(this.$shareHavanaId, this.$shareSemesterId);
                    if (aPICallImportSharedCourseTable == null) {
                        baseResponse = null;
                        if (baseResponse != null && baseResponse.getIsSuccessful() && (courseImportResult = (CourseApiService.CourseImportResult) baseResponse.getData()) != null) {
                            courseImportResult.getResult();
                        }
                        return baseResponse;
                    }
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallImportSharedCourseTable, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                baseResponse = (BaseResponse) obj;
                if (baseResponse != null) {
                    courseImportResult.getResult();
                }
                return baseResponse;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object importSharedCourseTable(@NotNull String str, long j, @NotNull Continuation<? super BaseResponse<CourseApiService.CourseImportResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220502(str, j, null), continuation);
    }
}
