package com.tmall.campus.community.portrait.p1488ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.portrait.AIPhotoManager;
import com.tmall.campus.community.portrait.AIPhotoUtils;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.community.portrait.bean.ResidualTimes;
import com.tmall.campus.community.post.bean.RecognizeResult;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PortraitViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J&\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0011R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/PortraitViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "curAITaskInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "getCurAITaskInfo", "()Landroidx/lifecycle/MutableLiveData;", "myTaskList", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "getMyTaskList", "residualTime", "Lcom/tmall/campus/community/portrait/bean/ResidualTimes;", "getResidualTime", "doUpload", "", "filePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastQueryTime", "", "getMyTaskListCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResidualTimes", "styleId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCurTaskStatus", "recognizeFace", "Lkotlin/Pair;", "Lcom/tmall/campus/community/post/bean/RecognizeResult;", "ossKey", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PortraitViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<MyAITaskList> myTaskList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<AIPhotoDetailResource.AIPhotoDetailInfo> curAITaskInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<ResidualTimes> residualTime = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.PortraitViewModel$doUpload$1 */
    /* JADX INFO: compiled from: PortraitViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.PortraitViewModel", m86453f = "PortraitViewModel.kt", m86454i = {}, m86455l = {24}, m86456m = "doUpload", m86457n = {}, m86458s = {})
    public static final class C217181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C217181(Continuation<? super C217181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PortraitViewModel.this.doUpload(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.PortraitViewModel$getMyTaskListCount$1 */
    /* JADX INFO: compiled from: PortraitViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.PortraitViewModel", m86453f = "PortraitViewModel.kt", m86454i = {0}, m86455l = {38}, m86456m = "getMyTaskListCount", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C217191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217191(Continuation<? super C217191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PortraitViewModel.this.getMyTaskListCount(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.PortraitViewModel$getResidualTimes$1 */
    /* JADX INFO: compiled from: PortraitViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.PortraitViewModel", m86453f = "PortraitViewModel.kt", m86454i = {0}, m86455l = {59}, m86456m = "getResidualTimes", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C217201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217201(Continuation<? super C217201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PortraitViewModel.this.getResidualTimes(0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.PortraitViewModel$queryCurTaskStatus$1 */
    /* JADX INFO: compiled from: PortraitViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.PortraitViewModel", m86453f = "PortraitViewModel.kt", m86454i = {0}, m86455l = {49}, m86456m = "queryCurTaskStatus", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C217211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217211(Continuation<? super C217211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PortraitViewModel.this.queryCurTaskStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.PortraitViewModel$recognizeFace$1 */
    /* JADX INFO: compiled from: PortraitViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.PortraitViewModel", m86453f = "PortraitViewModel.kt", m86454i = {}, m86455l = {28}, m86456m = "recognizeFace", m86457n = {}, m86458s = {})
    public static final class C217221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C217221(Continuation<? super C217221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PortraitViewModel.this.recognizeFace(null, this);
        }
    }

    @NotNull
    public final MutableLiveData<MyAITaskList> getMyTaskList() {
        return this.myTaskList;
    }

    @NotNull
    public final MutableLiveData<AIPhotoDetailResource.AIPhotoDetailInfo> getCurAITaskInfo() {
        return this.curAITaskInfo;
    }

    @NotNull
    public final MutableLiveData<ResidualTimes> getResidualTime() {
        return this.residualTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doUpload(@Nullable String str, @NotNull Continuation<? super String> continuation) {
        C217181 c217181;
        if (continuation instanceof C217181) {
            c217181 = (C217181) continuation;
            int i = c217181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217181.label = i - Integer.MIN_VALUE;
            } else {
                c217181 = new C217181(continuation);
            }
        }
        C217181 c2171812 = c217181;
        Object objUpload$default = c2171812.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2171812.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpload$default);
            if (str == null) {
                return null;
            }
            FileUploader fileUploader = FileUploader.INSTANCE;
            c2171812.label = 1;
            objUpload$default = FileUploader.upload$default(fileUploader, str, false, false, null, c2171812, 8, null);
            if (objUpload$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objUpload$default);
        }
        OssResult ossResult = (OssResult) objUpload$default;
        if (ossResult != null) {
            return ossResult.getObjectKey();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object recognizeFace(@NotNull String str, @NotNull Continuation<? super Pair<String, RecognizeResult>> continuation) {
        C217221 c217221;
        RecognizeResult recognizeResult;
        if (continuation instanceof C217221) {
            c217221 = (C217221) continuation;
            int i = c217221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217221.label = i - Integer.MIN_VALUE;
            } else {
                c217221 = new C217221(continuation);
            }
        }
        Object objRecognizeFace = c217221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRecognizeFace);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217221.label = 1;
            objRecognizeFace = communityRepository.recognizeFace(str, c217221);
            if (objRecognizeFace == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRecognizeFace);
        }
        BaseResponse baseResponse = (BaseResponse) objRecognizeFace;
        if (baseResponse != null && baseResponse.getIsSuccessful() && (recognizeResult = (RecognizeResult) baseResponse.getData()) != null && Intrinsics.areEqual(recognizeResult.getSuccess(), Boxing.boxBoolean(true))) {
            return new Pair(null, baseResponse.getData());
        }
        return new Pair(baseResponse != null ? baseResponse.getMessage() : null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getMyTaskListCount(@NotNull Continuation<? super Unit> continuation) {
        C217191 c217191;
        PortraitViewModel portraitViewModel;
        if (continuation instanceof C217191) {
            c217191 = (C217191) continuation;
            int i = c217191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217191.label = i - Integer.MIN_VALUE;
            } else {
                c217191 = new C217191(continuation);
            }
        }
        Object myAITasks = c217191.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217191.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(myAITasks);
            if (!CommunityUtils.INSTANCE.enableAISwitchOpen()) {
                return Unit.INSTANCE;
            }
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217191.L$0 = this;
            c217191.label = 1;
            myAITasks = communityRepository.getMyAITasks(c217191);
            if (myAITasks == coroutine_suspended) {
                return coroutine_suspended;
            }
            portraitViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            portraitViewModel = (PortraitViewModel) c217191.L$0;
            ResultKt.throwOnFailure(myAITasks);
        }
        BaseResponse baseResponse = (BaseResponse) myAITasks;
        if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            portraitViewModel.myTaskList.postValue((MyAITaskList) baseResponse.getData());
        } else {
            portraitViewModel.myTaskList.postValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object queryCurTaskStatus(@NotNull Continuation<? super Unit> continuation) {
        C217211 c217211;
        Integer intOrNull;
        PortraitViewModel portraitViewModel;
        if (continuation instanceof C217211) {
            c217211 = (C217211) continuation;
            int i = c217211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217211.label = i - Integer.MIN_VALUE;
            } else {
                c217211 = new C217211(continuation);
            }
        }
        Object objQueryTaskStatus = c217211.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQueryTaskStatus);
            if (!CommunityUtils.INSTANCE.enableAISwitchOpen()) {
                return Unit.INSTANCE;
            }
            String currentAITaskId = AIPhotoManager.INSTANCE.getCurrentAITaskId();
            if (currentAITaskId == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(currentAITaskId)) == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = intOrNull.intValue();
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217211.L$0 = this;
            c217211.label = 1;
            objQueryTaskStatus = communityRepository.queryTaskStatus(iIntValue, c217211);
            if (objQueryTaskStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            portraitViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            portraitViewModel = (PortraitViewModel) c217211.L$0;
            ResultKt.throwOnFailure(objQueryTaskStatus);
        }
        BaseResponse baseResponse = (BaseResponse) objQueryTaskStatus;
        KVPreferences.INSTANCE.put("last_query_task_time", Boxing.boxLong(System.currentTimeMillis()));
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            AIPhotoDetailResource aIPhotoDetailResource = (AIPhotoDetailResource) baseResponse.getData();
            if ((aIPhotoDetailResource != null ? aIPhotoDetailResource.getMyTask() : null) != null) {
                MutableLiveData<AIPhotoDetailResource.AIPhotoDetailInfo> mutableLiveData = portraitViewModel.curAITaskInfo;
                AIPhotoDetailResource aIPhotoDetailResource2 = (AIPhotoDetailResource) baseResponse.getData();
                mutableLiveData.postValue(aIPhotoDetailResource2 != null ? aIPhotoDetailResource2.getMyTask() : null);
            }
        }
        return Unit.INSTANCE;
    }

    public final long getLastQueryTime() {
        return AIPhotoUtils.INSTANCE.getLastQueryTime();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getResidualTimes(int i, @NotNull Continuation<? super Unit> continuation) {
        C217201 c217201;
        PortraitViewModel portraitViewModel;
        if (continuation instanceof C217201) {
            c217201 = (C217201) continuation;
            int i2 = c217201.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c217201.label = i2 - Integer.MIN_VALUE;
            } else {
                c217201 = new C217201(continuation);
            }
        }
        Object residualTimes = c217201.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c217201.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(residualTimes);
            CommunityRepository communityRepository = CommunityRepository.INSTANCE;
            c217201.L$0 = this;
            c217201.label = 1;
            residualTimes = communityRepository.getResidualTimes(i, c217201);
            if (residualTimes == coroutine_suspended) {
                return coroutine_suspended;
            }
            portraitViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            portraitViewModel = (PortraitViewModel) c217201.L$0;
            ResultKt.throwOnFailure(residualTimes);
        }
        BaseResponse baseResponse = (BaseResponse) residualTimes;
        if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            portraitViewModel.residualTime.postValue((ResidualTimes) baseResponse.getData());
        }
        return Unit.INSTANCE;
    }
}
