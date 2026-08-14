package com.tmall.campus.course.remind;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseRemindViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$CourseReminderResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.course.remind.CourseRemindViewModel$syncReminderToServer$response$1", m86453f = "CourseRemindViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CourseRemindViewModel$syncReminderToServer$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.CourseReminderResult>>, Object> {
    final /* synthetic */ boolean $reminderEnabled;
    final /* synthetic */ String $time;
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ CourseRemindViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CourseRemindViewModel$syncReminderToServer$response$1(CourseRemindViewModel courseRemindViewModel, boolean z, String str, String str2, Continuation<? super CourseRemindViewModel$syncReminderToServer$response$1> continuation) {
        super(2, continuation);
        this.this$0 = courseRemindViewModel;
        this.$reminderEnabled = z;
        this.$type = str;
        this.$time = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CourseRemindViewModel$syncReminderToServer$response$1(this.this$0, this.$reminderEnabled, this.$type, this.$time, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.CourseReminderResult>> continuation) {
        return ((CourseRemindViewModel$syncReminderToServer$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String id;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
                id = "";
            }
            APICall<CourseApiService.CourseReminderResult> courseReminder = this.this$0.getCourseApiService().setCourseReminder(this.$reminderEnabled, "", id, this.$type, this.$time);
            if (courseReminder == null) {
                return null;
            }
            this.label = 1;
            obj = MtopResponseExtensionsKt.executeImpl(courseReminder, this);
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
