package com.tmall.campus.p1481ad.mixad;

import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.mapper.AdMixMapper;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMixView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ad.mixad.AdMixView$getUbixBannerData$2", m86453f = "AdMixView.kt", m86454i = {}, m86455l = {108}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nAdMixView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView$getUbixBannerData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1549#2:264\n1620#2,3:265\n1#3:268\n*S KotlinDebug\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView$getUbixBannerData$2\n*L\n103#1:264\n103#1:265,3\n*E\n"})
final class AdMixView$getUbixBannerData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AdResourceCode.ResourceData>>, Object> {
    final /* synthetic */ AdResourceCode.AdResource $data;
    final /* synthetic */ int $programCount;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdMixView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMixView$getUbixBannerData$2(int i, AdMixView adMixView, AdResourceCode.AdResource adResource, Continuation<? super AdMixView$getUbixBannerData$2> continuation) {
        super(2, continuation);
        this.$programCount = i;
        this.this$0 = adMixView;
        this.$data = adResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AdMixView$getUbixBannerData$2 adMixView$getUbixBannerData$2 = new AdMixView$getUbixBannerData$2(this.$programCount, this.this$0, this.$data, continuation);
        adMixView$getUbixBannerData$2.L$0 = obj;
        return adMixView$getUbixBannerData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AdResourceCode.ResourceData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AdResourceCode.ResourceData>>) continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<AdResourceCode.ResourceData>> continuation) {
        return ((AdMixView$getUbixBannerData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntRange intRange = new IntRange(1, this.$programCount);
            AdMixView adMixView = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AdMixView$getUbixBannerData$2$deferredResults$1$1(adMixView, null), 3, null));
            }
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<? extends UMNNativeAdBean> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull((List) obj);
        String str = this.this$0.programNode;
        if (str != null && (!listFilterNotNull.isEmpty())) {
            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
        }
        return AdMixMapper.INSTANCE.ubixTransform(this.$data, listFilterNotNull);
    }
}
