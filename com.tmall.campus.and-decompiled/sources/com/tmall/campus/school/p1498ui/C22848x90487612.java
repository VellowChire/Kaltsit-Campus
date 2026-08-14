package com.tmall.campus.school.p1498ui;

import com.tmall.campus.map.bean.LatLon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.tmall.campus.school.ui.ChooseCampusActivity$registerEditTextChangeListener$1$afterTextChanged$1 */
/* JADX INFO: compiled from: ChooseCampusActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.school.ui.ChooseCampusActivity$registerEditTextChangeListener$1$afterTextChanged$1", m86453f = "ChooseCampusActivity.kt", m86454i = {}, m86455l = {198, 202, 206, 209}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class C22848x90487612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: $s */
    final /* synthetic */ String f71518$s;
    int label;
    final /* synthetic */ ChooseCampusActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22848x90487612(String str, ChooseCampusActivity chooseCampusActivity, Continuation<? super C22848x90487612> continuation) {
        super(2, continuation);
        this.f71518$s = str;
        this.this$0 = chooseCampusActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C22848x90487612(this.f71518$s, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((C22848x90487612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f71518$s;
        if (str == null || str.length() <= 0) {
            this.this$0.showSearchedUI(false);
            LatLon latLon = this.this$0.currentLocation;
            if (latLon != null) {
                ChooseCampusActivity chooseCampusActivity = this.this$0;
                this.label = 3;
                if (chooseCampusActivity.requestLocationNearBy(latLon, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            ChooseCampusActivity chooseCampusActivity2 = this.this$0;
            this.label = 4;
            if (chooseCampusActivity2.requestMyLocation(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            this.this$0.keyword = this.f71518$s;
            this.this$0.showSearchedUI(true);
            ChooseCampusActivity chooseCampusActivity3 = this.this$0;
            String str2 = this.f71518$s;
            this.label = 2;
            if (chooseCampusActivity3.requestLocationListByKeyword(str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
