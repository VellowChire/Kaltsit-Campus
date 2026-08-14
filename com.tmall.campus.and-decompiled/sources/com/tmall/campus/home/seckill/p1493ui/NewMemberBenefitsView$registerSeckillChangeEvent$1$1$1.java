package com.tmall.campus.home.seckill.p1493ui;

import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillShowEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewMemberBenefitsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.home.seckill.ui.NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1", m86453f = "NewMemberBenefitsView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nNewMemberBenefitsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMemberBenefitsView.kt\ncom/tmall/campus/home/seckill/ui/NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SeckillShowEvent $it;
    int label;
    final /* synthetic */ NewMemberBenefitsView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1(SeckillShowEvent seckillShowEvent, NewMemberBenefitsView newMemberBenefitsView, Continuation<? super NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1> continuation) {
        super(2, continuation);
        this.$it = seckillShowEvent;
        this.this$0 = newMemberBenefitsView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$it.getVisibility() == 8) {
            MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList = this.this$0.data;
            if (memberBenefitsList != null) {
                this.this$0.setData(memberBenefitsList, false);
            }
        } else {
            MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList2 = this.this$0.data;
            if (memberBenefitsList2 != null) {
                this.this$0.setData(memberBenefitsList2, true);
            }
        }
        return Unit.INSTANCE;
    }
}
