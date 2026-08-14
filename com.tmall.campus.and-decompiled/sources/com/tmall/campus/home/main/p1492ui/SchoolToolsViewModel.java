package com.tmall.campus.home.main.p1492ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.home.api.SchoolToolsRepository;
import com.tmall.campus.p1499ui.bean.SchoolToolsResourceCode;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R!\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/SchoolToolsViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "schoolToolsInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode;", "getSchoolToolsInfo", "()Landroidx/lifecycle/MutableLiveData;", "hasCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSchoolToolsPageCache", "", "loadSchoolToolsPageInfo", "pageId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SchoolToolsViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<BaseResponse<SchoolToolsResourceCode>> schoolToolsInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.SchoolToolsViewModel$loadSchoolToolsPageInfo$1 */
    /* JADX INFO: compiled from: SchoolToolsViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.SchoolToolsViewModel", m86453f = "SchoolToolsViewModel.kt", m86454i = {0, 1, 1}, m86455l = {46, 52}, m86456m = "loadSchoolToolsPageInfo", m86457n = {"this", "this", "response"}, m86458s = {"L$0", "L$0", "L$1"})
    public static final class C223101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C223101(Continuation<? super C223101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SchoolToolsViewModel.this.loadSchoolToolsPageInfo(null, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<SchoolToolsResourceCode>> getSchoolToolsInfo() {
        return this.schoolToolsInfo;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.SchoolToolsViewModel$hasCache$2 */
    /* JADX INFO: compiled from: SchoolToolsViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.SchoolToolsViewModel$hasCache$2", m86453f = "SchoolToolsViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        public C223082(Continuation<? super C223082> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223082(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C223082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((CharSequence) KVPreferences.INSTANCE.get("school_tools_page", "")).length() > 0);
        }
    }

    @Nullable
    public final Object hasCache(@NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C223082(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.main.ui.SchoolToolsViewModel$loadSchoolToolsPageCache$2 */
    /* JADX INFO: compiled from: SchoolToolsViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.main.ui.SchoolToolsViewModel$loadSchoolToolsPageCache$2", m86453f = "SchoolToolsViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223092(Continuation<? super C223092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SchoolToolsViewModel.this.new C223092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("school_tools_page", "");
            if (str.length() > 0) {
                try {
                    SchoolToolsResourceCode schoolToolsResourceCode = (SchoolToolsResourceCode) JSON.parseObject(str, SchoolToolsResourceCode.class);
                    BaseResponse<SchoolToolsResourceCode> value = SchoolToolsViewModel.this.getSchoolToolsInfo().getValue();
                    if (!Intrinsics.areEqual(schoolToolsResourceCode, value != null ? value.getData() : null)) {
                        SchoolToolsViewModel.this.getSchoolToolsInfo().postValue(new BaseResponse<>(ErrorCode.f71445OK, null, schoolToolsResourceCode, false, 8, null));
                    }
                } catch (Exception unused) {
                    SchoolToolsViewModel.this.getSchoolToolsInfo().postValue(null);
                }
            } else {
                SchoolToolsViewModel.this.getSchoolToolsInfo().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object loadSchoolToolsPageCache(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C223092(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object loadSchoolToolsPageInfo$default(SchoolToolsViewModel schoolToolsViewModel, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "889007";
        }
        return schoolToolsViewModel.loadSchoolToolsPageInfo(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadSchoolToolsPageInfo(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C223101 c223101;
        SchoolToolsViewModel schoolToolsViewModel;
        BaseResponse<SchoolToolsResourceCode> baseResponse;
        SchoolToolsViewModel schoolToolsViewModel2;
        BaseResponse<SchoolToolsResourceCode> baseResponse2;
        if (continuation instanceof C223101) {
            c223101 = (C223101) continuation;
            int i = c223101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223101.label = i - Integer.MIN_VALUE;
            } else {
                c223101 = new C223101(continuation);
            }
        }
        Object schoolToolsResourceCode = c223101.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223101.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(schoolToolsResourceCode);
            SchoolToolsRepository schoolToolsRepository = SchoolToolsRepository.INSTANCE;
            c223101.L$0 = this;
            c223101.label = 1;
            schoolToolsResourceCode = schoolToolsRepository.getSchoolToolsResourceCode(str, c223101);
            if (schoolToolsResourceCode == coroutine_suspended) {
                return coroutine_suspended;
            }
            schoolToolsViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseResponse2 = (BaseResponse) c223101.L$1;
                schoolToolsViewModel2 = (SchoolToolsViewModel) c223101.L$0;
                ResultKt.throwOnFailure(schoolToolsResourceCode);
                baseResponse = baseResponse2;
                schoolToolsViewModel = schoolToolsViewModel2;
                schoolToolsViewModel.schoolToolsInfo.postValue(baseResponse);
                return Unit.INSTANCE;
            }
            schoolToolsViewModel = (SchoolToolsViewModel) c223101.L$0;
            ResultKt.throwOnFailure(schoolToolsResourceCode);
        }
        baseResponse = (BaseResponse) schoolToolsResourceCode;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            if (baseResponse.getData() != null) {
                SchoolToolsResourceCode data = baseResponse.getData();
                BaseResponse<SchoolToolsResourceCode> value = schoolToolsViewModel.schoolToolsInfo.getValue();
                if (!Intrinsics.areEqual(data, value != null ? value.getData() : null)) {
                    KVPreferences.INSTANCE.put("school_tools_page", JSON.toJSONString(baseResponse.getData()));
                }
            }
            schoolToolsViewModel.schoolToolsInfo.postValue(baseResponse);
            return Unit.INSTANCE;
        }
        c223101.L$0 = schoolToolsViewModel;
        c223101.L$1 = baseResponse;
        c223101.label = 2;
        if (schoolToolsViewModel.loadSchoolToolsPageCache(c223101) == coroutine_suspended) {
            return coroutine_suspended;
        }
        schoolToolsViewModel2 = schoolToolsViewModel;
        baseResponse2 = baseResponse;
        baseResponse = baseResponse2;
        schoolToolsViewModel = schoolToolsViewModel2;
        schoolToolsViewModel.schoolToolsInfo.postValue(baseResponse);
        return Unit.INSTANCE;
    }
}
