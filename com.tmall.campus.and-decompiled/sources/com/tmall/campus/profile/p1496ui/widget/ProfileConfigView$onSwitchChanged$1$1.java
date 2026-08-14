package com.tmall.campus.profile.p1496ui.widget;

import com.tmall.campus.logger.Logger;
import com.tmall.campus.profile.ProfileUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileConfigView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.profile.ui.widget.ProfileConfigView$onSwitchChanged$1$1", m86453f = "ProfileConfigView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class ProfileConfigView$onSwitchChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isChecked;
    final /* synthetic */ String $key;
    int label;
    final /* synthetic */ ProfileConfigView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileConfigView$onSwitchChanged$1$1(String str, boolean z, ProfileConfigView profileConfigView, Continuation<? super ProfileConfigView$onSwitchChanged$1$1> continuation) {
        super(2, continuation);
        this.$key = str;
        this.$isChecked = z;
        this.this$0 = profileConfigView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ProfileConfigView$onSwitchChanged$1$1(this.$key, this.$isChecked, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ProfileConfigView$onSwitchChanged$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            ProfileUpdater profileUpdater = ProfileUpdater.INSTANCE;
            if (profileUpdater.setSingleProfileConfig(this.$key, String.valueOf(this.$isChecked))) {
                profileUpdater.updateProfileCache(MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(this.$key, String.valueOf(this.$isChecked))));
            }
            Function1 function1 = this.this$0.onSwitchChangedListener;
            if (function1 != null) {
                function1.invoke(Boxing.boxBoolean(this.$isChecked));
            }
        } catch (Exception e) {
            Logger.error("ProfileConfigView", "更新配置异常: " + e.getMessage(), new String[0]);
        }
        return Unit.INSTANCE;
    }
}
