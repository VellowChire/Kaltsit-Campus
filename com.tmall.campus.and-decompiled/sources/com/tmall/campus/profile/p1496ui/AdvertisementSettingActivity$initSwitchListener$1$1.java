package com.tmall.campus.profile.p1496ui;

import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.BlockEnum;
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

/* JADX INFO: compiled from: AdvertisementSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.profile.ui.AdvertisementSettingActivity$initSwitchListener$1$1", m86453f = "AdvertisementSettingActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nAdvertisementSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvertisementSettingActivity.kt\ncom/tmall/campus/profile/ui/AdvertisementSettingActivity$initSwitchListener$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class AdvertisementSettingActivity$initSwitchListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isChecked;
    int label;
    final /* synthetic */ AdvertisementSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvertisementSettingActivity$initSwitchListener$1$1(boolean z, AdvertisementSettingActivity advertisementSettingActivity, Continuation<? super AdvertisementSettingActivity$initSwitchListener$1$1> continuation) {
        super(2, continuation);
        this.$isChecked = z;
        this.this$0 = advertisementSettingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdvertisementSettingActivity$initSwitchListener$1$1(this.$isChecked, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AdvertisementSettingActivity$initSwitchListener$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$isChecked) {
            Logger.viewClick$default(Logger.INSTANCE, "page_advertisesetting", BlockEnum.MYSPACE_ADS_MANAGEMENT_OPEN.getBlock(), null, 4, null);
            String str = this.this$0.profileId;
            if (str != null) {
                this.this$0.getSettingViewModel().updateCommonStatus(str, "openProfileAdvertisement", true);
            }
        }
        this.this$0.registerSwitchListener(null);
        return Unit.INSTANCE;
    }
}
