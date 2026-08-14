package com.tmall.campus.community.portrait.p1488ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.apicenter.bean.ErrorCode;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.AIPhotoTasks;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoListViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tJ,\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIPhotoListViewModel;", "Landroidx/lifecycle/ViewModel;", "", "loadFirstTasksPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextTasksPage", "", "taskId", "regenerateAiPhoto", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageNum", "pageSize", "", "showFail", "getTasks", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;", "data", "checkLoadState", "(Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;)V", "myTasksCache", "()Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "aiPhotoTasks", "Landroidx/lifecycle/MutableLiveData;", "getAiPhotoTasks", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource;", "regenerateAIPhotoTask", "getRegenerateAIPhotoTask", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "curPage", "I", "getCurPage", "()I", "setCurPage", "(I)V", "<init>", "()V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIPhotoListViewModel extends ViewModel {
    public int curPage;

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoTasks>> aiPhotoTasks = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoDetailResource>> regenerateAIPhotoTask = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$getTasks$1 */
    /* JADX INFO: compiled from: AIPhotoListViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListViewModel", m86453f = "AIPhotoListViewModel.kt", m86454i = {0, 0, 0}, m86455l = {33}, m86456m = "getTasks", m86457n = {"this", "pageNum", "showFail"}, m86458s = {"L$0", "I$0", "Z$0"})
    public static final class C216951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C216951(Continuation<? super C216951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIPhotoListViewModel.this.getTasks(0, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$regenerateAiPhoto$1 */
    /* JADX INFO: compiled from: AIPhotoListViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListViewModel", m86453f = "AIPhotoListViewModel.kt", m86454i = {0}, m86455l = {96}, m86456m = "regenerateAiPhoto", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C216971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C216971(Continuation<? super C216971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIPhotoListViewModel.this.regenerateAiPhoto(0, this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoTasks>> getAiPhotoTasks() {
        return this.aiPhotoTasks;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<AIPhotoDetailResource>> getRegenerateAIPhotoTask() {
        return this.regenerateAIPhotoTask;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    public final int getCurPage() {
        return this.curPage;
    }

    public static /* synthetic */ Object getTasks$default(AIPhotoListViewModel aIPhotoListViewModel, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 20;
        }
        if ((i3 & 4) != 0) {
            z = true;
        }
        return aIPhotoListViewModel.getTasks(i, i2, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTasks(int i, int i2, boolean z, Continuation<? super Unit> continuation) {
        C216951 c216951;
        boolean z2;
        AIPhotoListViewModel aIPhotoListViewModel;
        int i3 = i;
        if (continuation instanceof C216951) {
            c216951 = (C216951) continuation;
            int i4 = c216951.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c216951.label = i4 - Integer.MIN_VALUE;
            } else {
                c216951 = new C216951(continuation);
            }
        }
        Object aiPhotoTasks = c216951.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c216951.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(aiPhotoTasks);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c216951.L$0 = this;
            c216951.I$0 = i3;
            z2 = z;
            c216951.Z$0 = z2;
            c216951.label = 1;
            aiPhotoTasks = communityRepository.getAiPhotoTasks(i3, i2, c216951);
            if (aiPhotoTasks == coroutine_suspended) {
                return coroutine_suspended;
            }
            aIPhotoListViewModel = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c216951.Z$0;
            int i6 = c216951.I$0;
            aIPhotoListViewModel = (AIPhotoListViewModel) c216951.L$0;
            ResultKt.throwOnFailure(aiPhotoTasks);
            z2 = z3;
            i3 = i6;
        }
        BaseResponse<AIPhotoTasks> baseResponse = (BaseResponse) aiPhotoTasks;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            if (!z2) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(aIPhotoListViewModel), Dispatchers.getMain(), null, new C216962(baseResponse, null), 2, null);
            } else {
                aIPhotoListViewModel.aiPhotoTasks.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
            }
            if (i3 > 1) {
                aIPhotoListViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            }
            return Unit.INSTANCE;
        }
        aIPhotoListViewModel.curPage = i3;
        aIPhotoListViewModel.aiPhotoTasks.postValue(baseResponse);
        aIPhotoListViewModel.checkLoadState(baseResponse.getData());
        if (aIPhotoListViewModel.curPage == 1) {
            KVPreferences.INSTANCE.put("ai_photo_tasks_cache", JSON.toJSONString(baseResponse.getData()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$getTasks$2 */
    /* JADX INFO: compiled from: AIPhotoListViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$getTasks$2", m86453f = "AIPhotoListViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIPhotoListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoListViewModel.kt\ncom/tmall/campus/community/portrait/ui/AIPhotoListViewModel$getTasks$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
    public static final class C216962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResponse<AIPhotoTasks> $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216962(BaseResponse<AIPhotoTasks> baseResponse, Continuation<? super C216962> continuation) {
            super(2, continuation);
            this.$response = baseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216962(this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse<AIPhotoTasks> baseResponse = this.$response;
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkLoadState(AIPhotoTasks data) {
        List<AIPhotoDetailResource.AIPhotoDetailInfo> myTasks;
        if (data != null && (myTasks = data.getMyTasks()) != null && myTasks.size() >= 20) {
            this.loadState.postValue(new LoadState.NotLoading(false));
        } else {
            this.loadState.postValue(new LoadState.NotLoading(true));
        }
    }

    public final AIPhotoTasks myTasksCache() {
        try {
            String str = (String) KVPreferences.INSTANCE.get("ai_photo_tasks_cache", "");
            if (StringsKt__StringsJVMKt.isBlank(str)) {
                return null;
            }
            return (AIPhotoTasks) JSON.parseObject(str, AIPhotoTasks.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Object loadFirstTasksPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        AIPhotoTasks aIPhotoTasksMyTasksCache = myTasksCache();
        if (aIPhotoTasksMyTasksCache == null) {
            Object tasks$default = getTasks$default(this, 1, 0, false, continuation, 6, null);
            return tasks$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tasks$default : Unit.INSTANCE;
        }
        this.curPage = 1;
        this.aiPhotoTasks.postValue(new BaseResponse<>(ErrorCode.f71445OK, null, aIPhotoTasksMyTasksCache, false, 8, null));
        checkLoadState(aIPhotoTasksMyTasksCache);
        Object tasks$default2 = getTasks$default(this, 1, 0, false, continuation, 2, null);
        return tasks$default2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tasks$default2 : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextTasksPage(@NotNull Continuation<? super Unit> continuation) {
        Object tasks$default = getTasks$default(this, this.curPage + 1, 0, false, continuation, 6, null);
        return tasks$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? tasks$default : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object regenerateAiPhoto(int i, @NotNull Continuation<? super Unit> continuation) {
        C216971 c216971;
        AIPhotoListViewModel aIPhotoListViewModel;
        if (continuation instanceof C216971) {
            c216971 = (C216971) continuation;
            int i2 = c216971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c216971.label = i2 - Integer.MIN_VALUE;
            } else {
                c216971 = new C216971(continuation);
            }
        }
        Object objRegenerateAiPhoto = c216971.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c216971.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRegenerateAiPhoto);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c216971.L$0 = this;
            c216971.label = 1;
            objRegenerateAiPhoto = communityRepository.regenerateAiPhoto(i, c216971);
            if (objRegenerateAiPhoto == coroutine_suspended) {
                return coroutine_suspended;
            }
            aIPhotoListViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aIPhotoListViewModel = (AIPhotoListViewModel) c216971.L$0;
            ResultKt.throwOnFailure(objRegenerateAiPhoto);
        }
        BaseResponse<AIPhotoDetailResource> baseResponse = (BaseResponse) objRegenerateAiPhoto;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(aIPhotoListViewModel), Dispatchers.getMain(), null, new C216982(baseResponse, null), 2, null);
        } else {
            aIPhotoListViewModel.regenerateAIPhotoTask.postValue(baseResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$regenerateAiPhoto$2 */
    /* JADX INFO: compiled from: AIPhotoListViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIPhotoListViewModel$regenerateAiPhoto$2", m86453f = "AIPhotoListViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIPhotoListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoListViewModel.kt\ncom/tmall/campus/community/portrait/ui/AIPhotoListViewModel$regenerateAiPhoto$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
    public static final class C216982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResponse<AIPhotoDetailResource> $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216982(BaseResponse<AIPhotoDetailResource> baseResponse, Continuation<? super C216982> continuation) {
            super(2, continuation);
            this.$response = baseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216982(this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse<AIPhotoDetailResource> baseResponse = this.$response;
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }
}
