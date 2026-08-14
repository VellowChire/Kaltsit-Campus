package com.tmall.campus.course.home;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.and.share.cipher.ShareCipherInfo;
import com.tmall.campus.and.share.cipher.ShareCipherService;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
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
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.course.home.CourseViewModel$shareCourseSchedule$1$result$1", m86453f = "CourseViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class CourseViewModel$shareCourseSchedule$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShareCipherInfo>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public CourseViewModel$shareCourseSchedule$1$result$1(Continuation<? super CourseViewModel$shareCourseSchedule$1$result$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CourseViewModel$shareCourseSchedule$1$result$1 courseViewModel$shareCourseSchedule$1$result$1 = new CourseViewModel$shareCourseSchedule$1$result$1(continuation);
        courseViewModel$shareCourseSchedule$1$result$1.L$0 = obj;
        return courseViewModel$shareCourseSchedule$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ShareCipherInfo> continuation) {
        return ((CourseViewModel$shareCourseSchedule$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String id;
        APIResponse<ShareCipherInfo> aPIResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
        if (currentSemesterInfo == null || (id = currentSemesterInfo.getId()) == null) {
            return null;
        }
        APICall<ShareCipherInfo> aPICallCipherCreate = ((ShareCipherService) APICenter.get().create(ShareCipherService.class)).cipherCreate("COURSE_SHARE", "tmallcampus://course/preview", JSON.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("semesterId", id))));
        if (aPICallCipherCreate == null || (aPIResponseExecute = aPICallCipherCreate.execute()) == null) {
            return null;
        }
        return aPIResponseExecute.body();
    }
}
