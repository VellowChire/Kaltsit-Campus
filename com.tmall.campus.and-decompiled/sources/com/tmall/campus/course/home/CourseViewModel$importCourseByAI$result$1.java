package com.tmall.campus.course.home;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.edit.CourseRepository;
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

/* JADX INFO: compiled from: CourseViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/course/edit/CourseApiService$AIImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$importCourseByAI$result$1", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CourseViewModel$importCourseByAI$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse<CourseApiService.AIImportResult>>, Object> {
    final /* synthetic */ boolean $fromOther;
    final /* synthetic */ String $ossKey;
    final /* synthetic */ String $semesterId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CourseViewModel$importCourseByAI$result$1(String str, String str2, boolean z, Continuation<? super CourseViewModel$importCourseByAI$result$1> continuation) {
        super(2, continuation);
        this.$ossKey = str;
        this.$semesterId = str2;
        this.$fromOther = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CourseViewModel$importCourseByAI$result$1(this.$ossKey, this.$semesterId, this.$fromOther, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseResponse<CourseApiService.AIImportResult>> continuation) {
        return ((CourseViewModel$importCourseByAI$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CourseRepository courseRepository = CourseRepository.INSTANCE;
            String str = this.$ossKey;
            String str2 = this.$semesterId;
            boolean z = this.$fromOther;
            this.label = 1;
            obj = courseRepository.importCourseByAI(str, str2, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
