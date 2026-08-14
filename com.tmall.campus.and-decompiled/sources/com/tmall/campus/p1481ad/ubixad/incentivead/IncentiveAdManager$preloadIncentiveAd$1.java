package com.tmall.campus.p1481ad.ubixad.incentivead;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.tmall.campus.p1481ad.ubixad.incentivead.enums.IncentiveAdStatus;
import com.tmall.campus.p1481ad.ubixad.incentivead.util.IncentivePreloadAd;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.ubixnow.adtype.reward.api.UMNRewardAd;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: IncentiveAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ad.ubixad.incentivead.IncentiveAdManager$preloadIncentiveAd$1", m86453f = "IncentiveAdManager.kt", m86454i = {}, m86455l = {87}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nIncentiveAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IncentiveAdManager.kt\ncom/tmall/campus/ad/ubixad/incentivead/IncentiveAdManager$preloadIncentiveAd$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
final class IncentiveAdManager$preloadIncentiveAd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveAdManager$preloadIncentiveAd$1(String str, Context context, Continuation<? super IncentiveAdManager$preloadIncentiveAd$1> continuation) {
        super(2, continuation);
        this.$source = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new IncentiveAdManager$preloadIncentiveAd$1(this.$source, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((IncentiveAdManager$preloadIncentiveAd$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IncentivePreloadAd incentivePreloadAd = IncentivePreloadAd.INSTANCE;
            incentivePreloadAd.setOnIncentiveAdListener(new Function1<IncentiveAdStatus, Unit>() { // from class: com.tmall.campus.ad.ubixad.incentivead.IncentiveAdManager$preloadIncentiveAd$1.1

                /* JADX INFO: renamed from: com.tmall.campus.ad.ubixad.incentivead.IncentiveAdManager$preloadIncentiveAd$1$1$WhenMappings */
                /* JADX INFO: compiled from: IncentiveAdManager.kt */
                @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[IncentiveAdStatus.values().length];
                        try {
                            iArr[IncentiveAdStatus.DISMISS.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[IncentiveAdStatus.REWARDVERIFY.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[IncentiveAdStatus.VIDEOPLAYERROR.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[IncentiveAdStatus.ERROR.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IncentiveAdStatus incentiveAdStatus) {
                    invoke2(incentiveAdStatus);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull IncentiveAdStatus incentiveAdStatus) {
                    Intrinsics.checkNotNullParameter(incentiveAdStatus, "incentiveAdStatus");
                    int i2 = WhenMappings.$EnumSwitchMapping$0[incentiveAdStatus.ordinal()];
                    if (i2 == 1) {
                        WVCallBackContext wVCallBackContext = IncentiveAdManager.callback;
                        if (wVCallBackContext != null) {
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                            return;
                        }
                        return;
                    }
                    if (i2 == 2) {
                        WVCallBackContext wVCallBackContext2 = IncentiveAdManager.callback;
                        if (wVCallBackContext2 != null) {
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
                            return;
                        }
                        return;
                    }
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return;
                        }
                        IncentiveAdManager.isLoadError = true;
                    } else {
                        WVCallBackContext wVCallBackContext3 = IncentiveAdManager.callback;
                        if (wVCallBackContext3 != null) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext3, (String) null);
                        }
                    }
                }
            });
            String str = this.$source;
            Context context = this.$context;
            this.label = 1;
            obj = incentivePreloadAd.preloadAd(str, context, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        UMNRewardAd uMNRewardAd = (UMNRewardAd) obj;
        if (uMNRewardAd != null) {
            IncentiveAdManager.rewardAdCache.add(uMNRewardAd);
        }
        return Unit.INSTANCE;
    }
}
