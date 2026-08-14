package com.tmall.campus.profile.p1496ui;

import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.profile.R$string;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileOrderView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.profile.ui.ProfileOrderView$startCountdown$countdownJob$1", m86453f = "ProfileOrderView.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
public final class ProfileOrderView$startCountdown$countdownJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.LongRef $remainingTime;
    final /* synthetic */ TextView $textView;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ProfileOrderView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileOrderView$startCountdown$countdownJob$1(Ref.LongRef longRef, ProfileOrderView profileOrderView, TextView textView, Continuation<? super ProfileOrderView$startCountdown$countdownJob$1> continuation) {
        super(2, continuation);
        this.$remainingTime = longRef;
        this.this$0 = profileOrderView;
        this.$textView = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ProfileOrderView$startCountdown$countdownJob$1 profileOrderView$startCountdown$countdownJob$1 = new ProfileOrderView$startCountdown$countdownJob$1(this.$remainingTime, this.this$0, this.$textView, continuation);
        profileOrderView$startCountdown$countdownJob$1.L$0 = obj;
        return profileOrderView$startCountdown$countdownJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ProfileOrderView$startCountdown$countdownJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:14:0x003a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (this.$remainingTime.element > 0) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef = this.$remainingTime;
            long j = longRef.element - ((long) 1000);
            longRef.element = j;
            longRef.element = Math.max(0L, j);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                String time = this.this$0.parseTime(this.$remainingTime.element);
                this.$textView.setText(this.this$0.getContext().getString(R$string.to_pay) + time);
            }
            if (this.$remainingTime.element > 0) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.LongRef longRef2 = this.$remainingTime;
                long j2 = longRef2.element - ((long) 1000);
                longRef2.element = j2;
                longRef2.element = Math.max(0L, j2);
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
                if (this.$remainingTime.element > 0) {
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        this.$textView.setText(this.this$0.getContext().getString(R$string.to_pay));
                        this.this$0.countdownJobs.remove(this.$textView);
                    }
                    return Unit.INSTANCE;
                }
            }
        }
    }
}
