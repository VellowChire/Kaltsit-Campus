package com.tmall.campus.course.semester;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.edit.CourseRepository;
import com.tmall.campus.course.event.SemesterChangeEvent;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterInfoManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b;\u0010\u0011J\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010!\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010\u0014R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060*8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b/\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120*8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u00106\u001a\n 5*\u0004\u0018\u000104048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterInfoManager;", "", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "getCurrentSemesterInfo", "()Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "semesterInfo", "", "notifyChange", "", "updateSemesterInfo", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceRefresh", "loadSemesterInfo", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "switchToSemester", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;)V", "clearSemesterCache", "()V", "", "getSemesterDisplayText", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;)Ljava/lang/String;", "semester", "clearSemesterCourses", "getUserSpecificSemesterKey", "()Ljava/lang/String;", "loadSemesterFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSemesterToCache", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newSemester", "Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;", "action", "message", "notifyAllSemesterChange", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;Ljava/lang/String;)V", "buildSemesterDisplayText", "Lkotlinx/coroutines/CoroutineScope;", "managerScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/sync/Mutex;", "networkMutex", "Lkotlinx/coroutines/sync/Mutex;", "Landroidx/lifecycle/MutableLiveData;", "currentSemester", "Landroidx/lifecycle/MutableLiveData;", "getCurrentSemester", "()Landroidx/lifecycle/MutableLiveData;", "isLoading", ErrorMessageInfo.KEY, "getErrorMessage", "isSaving", "Z", "Lcom/tmall/campus/course/edit/CourseApiService;", "kotlin.jvm.PlatformType", "courseApiService", "Lcom/tmall/campus/course/edit/CourseApiService;", "Lcom/tmall/campus/course/edit/CourseRepository;", "courseRepository", "Lcom/tmall/campus/course/edit/CourseRepository;", "<init>", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSemesterInfoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterInfoManager.kt\ncom/tmall/campus/course/semester/SemesterInfoManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,356:1\n107#2,10:357\n*S KotlinDebug\n*F\n+ 1 SemesterInfoManager.kt\ncom/tmall/campus/course/semester/SemesterInfoManager\n*L\n144#1:357,10\n*E\n"})
public final class SemesterInfoManager {
    public static boolean isSaving;

    @NotNull
    public static final SemesterInfoManager INSTANCE = new SemesterInfoManager();

    @NotNull
    public static final CoroutineScope managerScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO()));

    @NotNull
    public static final Mutex networkMutex = MutexKt.Mutex$default(false, 1, null);

    @NotNull
    public static final MutableLiveData<SemesterInfo> currentSemester = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(Boolean.FALSE);

    @NotNull
    public static final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    public static final CourseApiService courseApiService = (CourseApiService) APICenter.get().create(CourseApiService.class);

    @NotNull
    public static final CourseRepository courseRepository = CourseRepository.INSTANCE;

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$loadSemesterInfo$1 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager", m86453f = "SemesterInfoManager.kt", m86454i = {0, 0, 1, 2, 3, 3}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, Opcodes.FCMPL, 153, 158}, m86456m = "loadSemesterInfo", m86457n = {"$this$withLock_u24default$iv", "forceRefresh", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "semesterInfo"}, m86458s = {"L$0", "Z$0", "L$0", "L$0", "L$0", "L$1"})
    public static final class C221291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C221291(Continuation<? super C221291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemesterInfoManager.this.loadSemesterInfo(false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$updateSemesterInfo$1 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager", m86453f = "SemesterInfoManager.kt", m86454i = {0, 0, 0}, m86455l = {118}, m86456m = "updateSemesterInfo", m86457n = {"this", "semesterInfo", "notifyChange"}, m86458s = {"L$0", "L$1", "Z$0"})
    public static final class C221321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C221321(Continuation<? super C221321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemesterInfoManager.this.updateSemesterInfo(null, false, this);
        }
    }

    @NotNull
    public final MutableLiveData<SemesterInfo> getCurrentSemester() {
        return currentSemester;
    }

    @NotNull
    public final MutableLiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public final String getUserSpecificSemesterKey() {
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        if (uIDSync != null && uIDSync.length() != 0) {
            return "current_semester_info_" + uIDSync;
        }
        return "current_semester_info";
    }

    @Nullable
    public final SemesterInfo getCurrentSemesterInfo() {
        return currentSemester.getValue();
    }

    public static /* synthetic */ Object updateSemesterInfo$default(SemesterInfoManager semesterInfoManager, SemesterInfo semesterInfo, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return semesterInfoManager.updateSemesterInfo(semesterInfo, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateSemesterInfo(@NotNull SemesterInfo semesterInfo, boolean z, @NotNull Continuation<? super Unit> continuation) {
        C221321 c221321;
        SemesterInfoManager semesterInfoManager;
        if (continuation instanceof C221321) {
            c221321 = (C221321) continuation;
            int i = c221321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c221321.label = i - Integer.MIN_VALUE;
            } else {
                c221321 = new C221321(continuation);
            }
        }
        Object obj = c221321.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c221321.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (isSaving) {
                        return Unit.INSTANCE;
                    }
                    isSaving = true;
                    c221321.L$0 = this;
                    c221321.L$1 = semesterInfo;
                    c221321.Z$0 = z;
                    c221321.label = 1;
                    if (saveSemesterToCache(semesterInfo, c221321) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    semesterInfoManager = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c221321.Z$0;
                    semesterInfo = (SemesterInfo) c221321.L$1;
                    semesterInfoManager = (SemesterInfoManager) c221321.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                currentSemester.postValue(semesterInfo);
                if (z) {
                    semesterInfoManager.notifyAllSemesterChange(semesterInfo, SemesterChangeEvent.SemesterAction.UPDATE, Resource.getString(R$string.semester_info_updated));
                }
            } catch (Exception e) {
                MutableLiveData<String> mutableLiveData = errorMessage;
                int i3 = R$string.save_semester_info_failed;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                mutableLiveData.postValue(Resource.getString(i3, message));
            }
            return Unit.INSTANCE;
        } finally {
            isSaving = false;
        }
    }

    public static /* synthetic */ Object loadSemesterInfo$default(SemesterInfoManager semesterInfoManager, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return semesterInfoManager.loadSemesterInfo(z, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:99)|(1:(1:(1:(1:(9:15|97|16|65|69|70|71|89|90)(2:22|23))(10:24|25|52|(1:67)(2:59|(2:61|(1:63)(7:64|65|69|70|71|89|90)))|68|69|70|71|89|90))(4:31|32|45|(2:47|(6:49|(1:51)|52|(6:55|67|68|69|70|71)(0)|89|90)(4:53|(0)(0)|89|90))(5:74|95|75|89|90)))(1:34))(2:35|(1:37))|101|38|(2:40|(0)(0))(2:41|(1:43)(3:44|45|(0)(0)))|89|90|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0124, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0127, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0128, code lost:
    
        r0 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7 A[Catch: all -> 0x0056, Exception -> 0x005b, TryCatch #7 {Exception -> 0x005b, all -> 0x0056, blocks: (B:25:0x0051, B:52:0x00ba, B:55:0x00c0, B:57:0x00c6, B:59:0x00cc, B:61:0x00d4, B:67:0x00ef, B:32:0x0064, B:45:0x00a3, B:47:0x00a7, B:49:0x00af, B:74:0x0111), top: B:99:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0 A[Catch: all -> 0x0056, Exception -> 0x005b, TryCatch #7 {Exception -> 0x005b, all -> 0x0056, blocks: (B:25:0x0051, B:52:0x00ba, B:55:0x00c0, B:57:0x00c6, B:59:0x00cc, B:61:0x00d4, B:67:0x00ef, B:32:0x0064, B:45:0x00a3, B:47:0x00a7, B:49:0x00af, B:74:0x0111), top: B:99:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef A[Catch: all -> 0x0056, Exception -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x005b, all -> 0x0056, blocks: (B:25:0x0051, B:52:0x00ba, B:55:0x00c0, B:57:0x00c6, B:59:0x00cc, B:61:0x00d4, B:67:0x00ef, B:32:0x0064, B:45:0x00a3, B:47:0x00a7, B:49:0x00af, B:74:0x0111), top: B:99:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0111 A[Catch: all -> 0x0056, Exception -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x005b, all -> 0x0056, blocks: (B:25:0x0051, B:52:0x00ba, B:55:0x00c0, B:57:0x00c6, B:59:0x00cc, B:61:0x00d4, B:67:0x00ef, B:32:0x0064, B:45:0x00a3, B:47:0x00a7, B:49:0x00af, B:74:0x0111), top: B:99:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadSemesterInfo(boolean z, @NotNull Continuation<? super SemesterInfo> continuation) throws Throwable {
        C221291 c221291;
        Throwable th;
        ?? r0;
        Exception e;
        ?? r12;
        SemesterInfo value;
        Mutex mutex;
        ?? r122;
        Mutex mutex2;
        Mutex mutex3;
        BaseResponse baseResponse;
        Mutex mutex4;
        ?? r02;
        SemesterInfo semesterInfo;
        Mutex mutex5;
        if (continuation instanceof C221291) {
            c221291 = (C221291) continuation;
            int i = c221291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c221291.label = i - Integer.MIN_VALUE;
            } else {
                c221291 = new C221291(continuation);
            }
        }
        C221291 c2212912 = c221291;
        Object objExecuteImpl = c2212912.result;
        ?? coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2212912.label;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            r0 = z;
            e = e2;
        } catch (Throwable th3) {
            th = th3;
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteImpl);
            mutex = networkMutex;
            c2212912.L$0 = mutex;
            c2212912.Z$0 = z;
            c2212912.label = 1;
            r122 = z;
            if (mutex.lock(null, c2212912) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Mutex mutex6 = (Mutex) c2212912.L$0;
                    ResultKt.throwOnFailure(objExecuteImpl);
                    mutex2 = mutex6;
                    value = (SemesterInfo) objExecuteImpl;
                    mutex3 = mutex2;
                    if (value != null) {
                        currentSemester.postValue(value);
                        try {
                            isLoading.postValue(Boxing.boxBoolean(false));
                            r12 = mutex3;
                            r12.unlock(null);
                            return value;
                        } catch (Throwable th4) {
                            coroutine_suspended = mutex3;
                            th = th4;
                            coroutine_suspended.unlock(null);
                            throw th;
                        }
                    }
                    APICall<SemesterInfo> aPICallInitSemester = courseApiService.initSemester();
                    if (aPICallInitSemester == null) {
                        baseResponse = null;
                        mutex4 = mutex3;
                        if (baseResponse == null) {
                        }
                        r12.unlock(null);
                        return value;
                    }
                    c2212912.L$0 = mutex3;
                    c2212912.label = 3;
                    objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallInitSemester, c2212912);
                    mutex5 = mutex3;
                    if (objExecuteImpl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    baseResponse = (BaseResponse) objExecuteImpl;
                    mutex4 = mutex5;
                    if (baseResponse == null) {
                        errorMessage.postValue(Resource.getString(R$string.get_semester_info_failed));
                        r0 = mutex4;
                        value = currentSemester.getValue();
                        isLoading.postValue(Boxing.boxBoolean(false));
                        r12 = r0;
                    }
                    r12.unlock(null);
                    return value;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    semesterInfo = (SemesterInfo) c2212912.L$1;
                    r0 = (Mutex) c2212912.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(objExecuteImpl);
                            r02 = r0;
                            currentSemester.postValue(semesterInfo);
                            r0 = r02;
                            value = currentSemester.getValue();
                            isLoading.postValue(Boxing.boxBoolean(false));
                            r12 = r0;
                        } catch (Exception e3) {
                            e = e3;
                            MutableLiveData<String> mutableLiveData = errorMessage;
                            int i3 = R$string.load_semester_info_failed;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            mutableLiveData.postValue(Resource.getString(i3, message));
                            currentSemester.postValue(null);
                            isLoading.postValue(Boxing.boxBoolean(false));
                            r12 = r0;
                            value = null;
                        }
                        r12.unlock(null);
                        return value;
                    } catch (Throwable th5) {
                        th = th5;
                        isLoading.postValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                }
                Mutex mutex7 = (Mutex) c2212912.L$0;
                ResultKt.throwOnFailure(objExecuteImpl);
                mutex5 = mutex7;
                baseResponse = (BaseResponse) objExecuteImpl;
                mutex4 = mutex5;
                if (baseResponse == null || !baseResponse.getIsSuccessful() || baseResponse.getData() == null) {
                    errorMessage.postValue(Resource.getString(R$string.get_semester_info_failed));
                } else {
                    SemesterInfo semesterInfo2 = (SemesterInfo) baseResponse.getData();
                    if (semesterInfo2 != null) {
                        SemesterInfoManager semesterInfoManager = INSTANCE;
                        c2212912.L$0 = mutex4;
                        c2212912.L$1 = semesterInfo2;
                        c2212912.label = 4;
                        if (updateSemesterInfo$default(semesterInfoManager, semesterInfo2, false, c2212912, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r02 = mutex4;
                        semesterInfo = semesterInfo2;
                        currentSemester.postValue(semesterInfo);
                        r0 = r02;
                        value = currentSemester.getValue();
                        isLoading.postValue(Boxing.boxBoolean(false));
                        r12 = r0;
                        r12.unlock(null);
                        return value;
                    }
                }
                r0 = mutex4;
                value = currentSemester.getValue();
                isLoading.postValue(Boxing.boxBoolean(false));
                r12 = r0;
                r12.unlock(null);
                return value;
            }
            boolean z2 = c2212912.Z$0;
            Mutex mutex8 = (Mutex) c2212912.L$0;
            ResultKt.throwOnFailure(objExecuteImpl);
            mutex = mutex8;
            r122 = z2;
        }
        isLoading.postValue(Boxing.boxBoolean(true));
        if (r122 != 0) {
            mutex3 = mutex;
            value = null;
            if (value != null) {
            }
        } else {
            SemesterInfoManager semesterInfoManager2 = INSTANCE;
            c2212912.L$0 = mutex;
            c2212912.label = 2;
            Object objLoadSemesterFromCache = semesterInfoManager2.loadSemesterFromCache(c2212912);
            if (objLoadSemesterFromCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex9 = mutex;
            objExecuteImpl = objLoadSemesterFromCache;
            mutex2 = mutex9;
            value = (SemesterInfo) objExecuteImpl;
            mutex3 = mutex2;
            if (value != null) {
            }
        }
        r12.unlock(null);
        return value;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$switchToSemester$1 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager$switchToSemester$1", m86453f = "SemesterInfoManager.kt", m86454i = {}, m86455l = {199}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semesterInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221311(SemesterInfo semesterInfo, Continuation<? super C221311> continuation) {
            super(2, continuation);
            this.$semesterInfo = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221311(this.$semesterInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                    SemesterInfo value = semesterInfoManager.getCurrentSemester().getValue();
                    if (Intrinsics.areEqual(value != null ? value.getId() : null, this.$semesterInfo.getId())) {
                        return Unit.INSTANCE;
                    }
                    SemesterInfo semesterInfo = this.$semesterInfo;
                    this.label = 1;
                    if (semesterInfoManager.saveSemesterToCache(semesterInfo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SemesterInfoManager semesterInfoManager2 = SemesterInfoManager.INSTANCE;
                semesterInfoManager2.getCurrentSemester().postValue(this.$semesterInfo);
                semesterInfoManager2.notifyAllSemesterChange(this.$semesterInfo, SemesterChangeEvent.SemesterAction.SWITCH, Resource.getString(R$string.switch_semester_success));
            } catch (Exception e) {
                MutableLiveData<String> errorMessage = SemesterInfoManager.INSTANCE.getErrorMessage();
                int i2 = R$string.switch_semester_failed;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                errorMessage.postValue(Resource.getString(i2, message));
            }
            return Unit.INSTANCE;
        }
    }

    public final void switchToSemester(@NotNull SemesterInfo semesterInfo) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        BuildersKt__Builders_commonKt.launch$default(managerScope, null, null, new C221311(semesterInfo, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$clearSemesterCache$1 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager$clearSemesterCache$1", m86453f = "SemesterInfoManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221271(Continuation<? super C221271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                KVPreferences.INSTANCE.remove(semesterInfoManager.getUserSpecificSemesterKey());
                semesterInfoManager.getCurrentSemester().postValue(null);
                semesterInfoManager.notifyAllSemesterChange(null, SemesterChangeEvent.SemesterAction.REFRESH, Resource.getString(R$string.semester_cache_cleared));
            } catch (Exception e) {
                MutableLiveData<String> errorMessage = SemesterInfoManager.INSTANCE.getErrorMessage();
                int i = R$string.clear_semester_cache_failed;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                errorMessage.postValue(Resource.getString(i, message));
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearSemesterCache() {
        BuildersKt__Builders_commonKt.launch$default(managerScope, null, null, new C221271(null), 3, null);
    }

    @NotNull
    public final String getSemesterDisplayText(@Nullable SemesterInfo semesterInfo) {
        if (semesterInfo == null) {
            semesterInfo = currentSemester.getValue();
        }
        if (semesterInfo != null) {
            return buildSemesterDisplayText(semesterInfo);
        }
        return Resource.getString(R$string.semester_not_selected);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$loadSemesterFromCache$2 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager$loadSemesterFromCache$2", m86453f = "SemesterInfoManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SemesterInfo>, Object> {
        int label;

        public C221282(Continuation<? super C221282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221282(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SemesterInfo> continuation) {
            return ((C221282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    String str = (String) KVPreferences.INSTANCE.get(SemesterInfoManager.INSTANCE.getUserSpecificSemesterKey(), "");
                    if (str.length() > 0) {
                        return (SemesterInfo) JSON.parseObject(str, SemesterInfo.class);
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object loadSemesterFromCache(Continuation<? super SemesterInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221282(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SemesterInfoManager$saveSemesterToCache$2 */
    /* JADX INFO: compiled from: SemesterInfoManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SemesterInfoManager$saveSemesterToCache$2", m86453f = "SemesterInfoManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semesterInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221302(SemesterInfo semesterInfo, Continuation<? super C221302> continuation) {
            super(2, continuation);
            this.$semesterInfo = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221302(this.$semesterInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                KVPreferences.INSTANCE.put(SemesterInfoManager.INSTANCE.getUserSpecificSemesterKey(), JSON.toJSONString(this.$semesterInfo));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object saveSemesterToCache(SemesterInfo semesterInfo, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221302(semesterInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void notifyAllSemesterChange(SemesterInfo newSemester, SemesterChangeEvent.SemesterAction action, String message) {
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new SemesterChangeEvent(action, newSemester, message), false, false, 4, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String buildSemesterDisplayText(SemesterInfo semesterInfo) {
        String string;
        String startYear = semesterInfo.getStartYear();
        if (startYear == null) {
            startYear = "";
        }
        String endYear = semesterInfo.getEndYear();
        if (endYear == null) {
            endYear = "";
        }
        String term = semesterInfo.getTerm();
        String str = term != null ? term : "";
        if (startYear.length() <= 0 || endYear.length() <= 0 || str.length() <= 0) {
            return (startYear.length() <= 0 || endYear.length() <= 0) ? Resource.getString(R$string.current_semester_default) : Resource.getString(R$string.semester_year_format, startYear, endYear);
        }
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    string = Resource.getString(R$string.first_semester);
                } else {
                    string = Resource.getString(R$string.semester_number_format, str);
                }
                break;
            case 50:
                if (str.equals("2")) {
                    string = Resource.getString(R$string.second_semester);
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    string = Resource.getString(R$string.third_semester);
                    break;
                }
                break;
        }
        return Resource.getString(R$string.semester_full_format, startYear, endYear, string);
    }

    public final void clearSemesterCourses(@NotNull SemesterInfo semester) {
        Intrinsics.checkNotNullParameter(semester, "semester");
        courseRepository.clearCourseDataCache(semester.getId());
        notifyAllSemesterChange(semester, SemesterChangeEvent.SemesterAction.CLEAR, Resource.getString(R$string.semester_courses_cleared));
    }
}
