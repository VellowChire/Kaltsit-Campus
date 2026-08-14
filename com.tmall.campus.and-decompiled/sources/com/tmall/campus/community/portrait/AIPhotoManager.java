package com.tmall.campus.community.portrait;

import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.AIPhotoMakingState;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aJ\u0006\u0010\"\u001a\u00020\u001fJ\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+R*\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/AIPhotoManager;", "", "()V", "value", "", "currentAITaskId", "getCurrentAITaskId", "()Ljava/lang/String;", "setCurrentAITaskId", "(Ljava/lang/String;)V", "currentGender", "", "getCurrentGender", "()Ljava/lang/Integer;", "setCurrentGender", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "currentPicOssKey", "getCurrentPicOssKey", "setCurrentPicOssKey", "currentStyleId", "getCurrentStyleId", "setCurrentStyleId", "portraitMakingListener", "Lcom/tmall/campus/community/portrait/OnAIPhotoMakeListener;", "taskProcessListener", "Lcom/tmall/campus/community/portrait/OnTaskStateListener;", "totalUseTimes", "getTotalUseTimes", "setTotalUseTimes", "addPortraitListener", "", "listener", "addTaskListener", "clearPortraitMakingData", "createTask", "removePortraitListener", "removeTaskListener", "updatePortraitState", "state", "Lcom/tmall/campus/community/portrait/bean/AIPhotoMakingState;", "updateTaskState", "taskInfo", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIPhotoManager {

    @NotNull
    public static final AIPhotoManager INSTANCE = new AIPhotoManager();

    @Nullable
    public static String currentAITaskId;

    @Nullable
    public static Integer currentGender;

    @Nullable
    public static String currentPicOssKey;

    @Nullable
    public static String currentStyleId;

    @Nullable
    public static OnAIPhotoMakeListener portraitMakingListener;

    @Nullable
    public static OnTaskStateListener taskProcessListener;

    @Nullable
    public static Integer totalUseTimes;

    @Nullable
    public final String getCurrentStyleId() {
        return currentStyleId;
    }

    public final void setCurrentStyleId(@Nullable String str) {
        currentStyleId = str;
    }

    @Nullable
    public final String getCurrentPicOssKey() {
        return currentPicOssKey;
    }

    public final void setCurrentPicOssKey(@Nullable String str) {
        currentPicOssKey = str;
    }

    @Nullable
    public final Integer getCurrentGender() {
        return currentGender;
    }

    public final void setCurrentGender(@Nullable Integer num) {
        currentGender = num;
    }

    @Nullable
    public final Integer getTotalUseTimes() {
        return totalUseTimes;
    }

    public final void setTotalUseTimes(@Nullable Integer num) {
        totalUseTimes = num;
    }

    public final void setCurrentAITaskId(@Nullable String str) {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        if (str == null) {
            str = "";
        }
        kVPreferences.put("current_ai_task_id", str);
    }

    @Nullable
    public final String getCurrentAITaskId() {
        String str = currentAITaskId;
        if (str != null) {
            return str;
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        if (((CharSequence) kVPreferences.get("current_ai_task_id", "")).length() > 0) {
            return (String) kVPreferences.get("current_ai_task_id", "");
        }
        return null;
    }

    public final void addPortraitListener(@NotNull OnAIPhotoMakeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        portraitMakingListener = listener;
    }

    public final void removePortraitListener() {
        portraitMakingListener = null;
    }

    public final void addTaskListener(@NotNull OnTaskStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        taskProcessListener = listener;
    }

    public final void removeTaskListener() {
        taskProcessListener = null;
    }

    public final void updatePortraitState(@NotNull AIPhotoMakingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        OnAIPhotoMakeListener onAIPhotoMakeListener = portraitMakingListener;
        if (onAIPhotoMakeListener != null) {
            onAIPhotoMakeListener.onProcessChanged(state);
        }
    }

    public final void updateTaskState(@NotNull AIPhotoDetailResource.AIPhotoDetailInfo taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        OnTaskStateListener onTaskStateListener = taskProcessListener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onTaskStateChanged(taskInfo);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.AIPhotoManager$createTask$1 */
    /* JADX INFO: compiled from: AIPhotoManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.AIPhotoManager$createTask$1", m86453f = "AIPhotoManager.kt", m86454i = {}, m86455l = {73}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIPhotoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoManager.kt\ncom/tmall/campus/community/portrait/AIPhotoManager$createTask$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
    public static final class C216851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C216851(Continuation<? super C216851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216851(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String currentPicOssKey;
            AIPhotoDetailResource.AIPhotoDetailInfo myTask;
            AIPhotoDetailResource.AIPhotoDetailInfo myTask2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String id = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AIPhotoManager aIPhotoManager = AIPhotoManager.INSTANCE;
                    String currentStyleId = aIPhotoManager.getCurrentStyleId();
                    if ((currentStyleId != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(currentStyleId) : null) == null || (currentPicOssKey = aIPhotoManager.getCurrentPicOssKey()) == null || StringsKt__StringsJVMKt.isBlank(currentPicOssKey) || aIPhotoManager.getCurrentGender() == null) {
                        return Unit.INSTANCE;
                    }
                    Integer totalUseTimes = aIPhotoManager.getTotalUseTimes();
                    if (totalUseTimes != null) {
                        KVPreferences.INSTANCE.put("residual_generate_times", Boxing.boxInt(totalUseTimes.intValue() - 1));
                    }
                    CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                    String currentStyleId2 = aIPhotoManager.getCurrentStyleId();
                    Intrinsics.checkNotNull(currentStyleId2);
                    int i2 = Integer.parseInt(currentStyleId2);
                    String currentPicOssKey2 = aIPhotoManager.getCurrentPicOssKey();
                    Intrinsics.checkNotNull(currentPicOssKey2);
                    Integer currentGender = aIPhotoManager.getCurrentGender();
                    Intrinsics.checkNotNull(currentGender);
                    int iIntValue = currentGender.intValue();
                    this.label = 1;
                    obj = communityRepository.createAITask(i2, currentPicOssKey2, iIntValue, this);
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
                Logger.d$default(Logger.INSTANCE, "PortraitManager", "createTask: " + baseResponse, null, 4, null);
                if (baseResponse != null && baseResponse.getIsSuccessful()) {
                    AIPhotoDetailResource aIPhotoDetailResource = (AIPhotoDetailResource) baseResponse.getData();
                    String id2 = (aIPhotoDetailResource == null || (myTask2 = aIPhotoDetailResource.getMyTask()) == null) ? null : myTask2.getId();
                    if (id2 != null && !StringsKt__StringsJVMKt.isBlank(id2)) {
                        AIPhotoManager aIPhotoManager2 = AIPhotoManager.INSTANCE;
                        AIPhotoDetailResource aIPhotoDetailResource2 = (AIPhotoDetailResource) baseResponse.getData();
                        if (aIPhotoDetailResource2 != null && (myTask = aIPhotoDetailResource2.getMyTask()) != null) {
                            id = myTask.getId();
                        }
                        aIPhotoManager2.setCurrentAITaskId(id);
                        KVPreferences.INSTANCE.put("already_generate_photo", Boxing.boxBoolean(true));
                    }
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void createTask() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C216851(null), 2, null);
    }

    public final void clearPortraitMakingData() {
        currentGender = null;
        currentPicOssKey = null;
    }
}
