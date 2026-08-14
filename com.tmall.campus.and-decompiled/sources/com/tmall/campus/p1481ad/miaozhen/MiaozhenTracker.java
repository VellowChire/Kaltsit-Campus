package com.tmall.campus.p1481ad.miaozhen;

import com.ali.user.mobile.rpc.ApiConstants;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MiaozhenTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\r\u0010\fJ3\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ad/miaozhen/MiaozhenTracker;", "", "", "eventId", "", "", "args", "", "exposure", "(I[Ljava/lang/String;)V", "click", "httpError", "([Ljava/lang/String;)V", "noAdvertiseIdentifier", "point", ApiConstants.ApiField.INFO, "(Ljava/lang/String;I[Ljava/lang/String;)V", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MiaozhenTracker {

    @NotNull
    public static final MiaozhenTracker INSTANCE = new MiaozhenTracker();

    public final void info(String point, int eventId, String... args) {
        Logger.INSTANCE.info("miaozhen", point, eventId, true, (String[]) Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.miaozhen.MiaozhenTracker$exposure$1 */
    /* JADX INFO: compiled from: MiaozhenTracker.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.miaozhen.MiaozhenTracker$exposure$1", m86453f = "MiaozhenTracker.kt", m86454i = {}, m86455l = {55}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String[] $args;
        final /* synthetic */ int $eventId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C210991(int i, String[] strArr, Continuation<? super C210991> continuation) {
            super(2, continuation);
            this.$eventId = i;
            this.$args = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C210991(this.$eventId, this.$args, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MiaozhenTracker miaozhenTracker = MiaozhenTracker.INSTANCE;
            int i2 = this.$eventId;
            String[] strArr = this.$args;
            miaozhenTracker.info("exposure", i2, (String[]) Arrays.copyOf(strArr, strArr.length));
            return Unit.INSTANCE;
        }
    }

    public final void exposure(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (eventId == 3300) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C210991(eventId, args, null), 3, null);
        } else {
            info("exposure", eventId, (String[]) Arrays.copyOf(args, args.length));
        }
    }

    public final void click(int eventId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        info("click", eventId, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void httpError(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("miaozhen", "httpError", 3308, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void noAdvertiseIdentifier(@NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("miaozhen", "noIdentifier", 3309, true, (String[]) Arrays.copyOf(args, args.length));
    }
}
