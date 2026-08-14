package com.tmall.campus.course.semester;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.semester.bean.SemesterDeleteInfo;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.tmall.campus.course.semester.bean.SemesterQueryInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ0\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0018J(\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SwitchSemesterRepository;", "", "()V", "clearSemesterCourse", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterDeleteInfo;", "semesterId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSemester", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "startYear", "", "endYear", "term", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSemester", "getCurrentSemester", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSemesterList", "Lcom/tmall/campus/course/semester/bean/SemesterQueryInfo;", "switchToSemester", "", "semester", "(Lcom/tmall/campus/course/semester/bean/SemesterInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSemesterStartDate", "startDate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SwitchSemesterRepository {

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$getSemesterList$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterQueryInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$getSemesterList$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {19}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<SemesterQueryInfo>>, Object> {
        int label;

        public C221632(Continuation<? super C221632> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221632(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<SemesterQueryInfo>> continuation) {
            return ((C221632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<SemesterQueryInfo> aPICallQuerySemesters = ((SemesterApiService) APICenter.get().create(SemesterApiService.class)).querySemesters();
                if (aPICallQuerySemesters == null) {
                    return null;
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallQuerySemesters, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (BaseResponse) obj;
        }
    }

    @Nullable
    public final Object getSemesterList(@NotNull Continuation<? super BaseResponse<SemesterQueryInfo>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221632(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$getCurrentSemester$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$getCurrentSemester$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SemesterInfo>, Object> {
        int label;

        public C221622(Continuation<? super C221622> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221622(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SemesterInfo> continuation) {
            return ((C221622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        }
    }

    @Nullable
    public final Object getCurrentSemester(@NotNull Continuation<? super SemesterInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221622(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$switchToSemester$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$switchToSemester$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SemesterInfo $semester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221642(SemesterInfo semesterInfo, Continuation<? super C221642> continuation) {
            super(2, continuation);
            this.$semester = semesterInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221642(this.$semester, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SemesterInfoManager.INSTANCE.switchToSemester(this.$semester);
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object switchToSemester(@NotNull SemesterInfo semesterInfo, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C221642(semesterInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$createSemester$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$createSemester$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {33}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<SemesterInfo>>, Object> {
        final /* synthetic */ int $endYear;
        final /* synthetic */ int $startYear;
        final /* synthetic */ int $term;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221602(int i, int i2, int i3, Continuation<? super C221602> continuation) {
            super(2, continuation);
            this.$startYear = i;
            this.$endYear = i2;
            this.$term = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221602(this.$startYear, this.$endYear, this.$term, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<SemesterInfo>> continuation) {
            return ((C221602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<SemesterInfo> aPICallCreateSemester = ((SemesterApiService) APICenter.get().create(SemesterApiService.class)).createSemester(this.$startYear, this.$endYear, this.$term);
                    if (aPICallCreateSemester == null) {
                        return null;
                    }
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallCreateSemester, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (BaseResponse) obj;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object createSemester(int i, int i2, int i3, @NotNull Continuation<? super BaseResponse<SemesterInfo>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221602(i, i2, i3, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$deleteSemester$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterDeleteInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$deleteSemester$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {41}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<SemesterDeleteInfo>>, Object> {
        final /* synthetic */ String $semesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221612(String str, Continuation<? super C221612> continuation) {
            super(2, continuation);
            this.$semesterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221612(this.$semesterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<SemesterDeleteInfo>> continuation) {
            return ((C221612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<SemesterDeleteInfo> aPICallDeleteSemester = ((SemesterApiService) APICenter.get().create(SemesterApiService.class)).deleteSemester(this.$semesterId, true);
                    if (aPICallDeleteSemester == null) {
                        return null;
                    }
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallDeleteSemester, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (BaseResponse) obj;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object deleteSemester(@NotNull String str, @NotNull Continuation<? super BaseResponse<SemesterDeleteInfo>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221612(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$updateSemesterStartDate$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$updateSemesterStartDate$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {48}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<SemesterInfo>>, Object> {
        final /* synthetic */ String $semesterId;
        final /* synthetic */ String $startDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221652(String str, String str2, Continuation<? super C221652> continuation) {
            super(2, continuation);
            this.$semesterId = str;
            this.$startDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221652(this.$semesterId, this.$startDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<SemesterInfo>> continuation) {
            return ((C221652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<SemesterInfo> aPICallUpdateSemester = ((SemesterApiService) APICenter.get().create(SemesterApiService.class)).updateSemester(this.$semesterId, this.$startDate);
                if (aPICallUpdateSemester == null) {
                    return null;
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallUpdateSemester, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (BaseResponse) obj;
        }
    }

    @Nullable
    public final Object updateSemesterStartDate(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<SemesterInfo>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221652(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.semester.SwitchSemesterRepository$clearSemesterCourse$2 */
    /* JADX INFO: compiled from: SemesterRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/semester/bean/SemesterDeleteInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.semester.SwitchSemesterRepository$clearSemesterCourse$2", m86453f = "SemesterRepository.kt", m86454i = {}, m86455l = {53}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<SemesterDeleteInfo>>, Object> {
        final /* synthetic */ String $semesterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C221592(String str, Continuation<? super C221592> continuation) {
            super(2, continuation);
            this.$semesterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C221592(this.$semesterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<SemesterDeleteInfo>> continuation) {
            return ((C221592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    APICall<SemesterDeleteInfo> aPICallDeleteSemester = ((SemesterApiService) APICenter.get().create(SemesterApiService.class)).deleteSemester(this.$semesterId, false);
                    if (aPICallDeleteSemester == null) {
                        return null;
                    }
                    this.label = 1;
                    obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallDeleteSemester, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (BaseResponse) obj;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Nullable
    public final Object clearSemesterCourse(@NotNull String str, @NotNull Continuation<? super BaseResponse<SemesterDeleteInfo>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C221592(str, null), continuation);
    }
}
