package com.tmall.campus.profile.p1496ui.paidvip;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BenefitCarouselHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBa\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012:\u0010\b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0016\u001a\u00020\u000eJ.\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00150\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u000eJ\u0006\u0010\u001b\u001a\u00020\u000eJ\b\u0010\u001c\u001a\u00020\u000eH\u0002R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00150\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/BenefitCarouselHelper;", "", "items", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$BenefitItem;", "itemView1", "Landroid/view/View;", "itemView2", "onBindGroup", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", AtomString.ATOM_EXT_first, "second", "", "(Ljava/util/List;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function2;)V", "carouselJob", "Lkotlinx/coroutines/Job;", "currentGroupIndex", "", "itemGroups", "Lkotlin/Pair;", "bindFirstGroup", "buildItemGroups", "shouldCarousel", "", "startCarousel", "stopCarousel", "switchToNextGroup", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BenefitCarouselHelper {

    @Nullable
    public Job carouselJob;
    public int currentGroupIndex;

    @NotNull
    public final List<Pair<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem>> itemGroups;

    @NotNull
    public final View itemView1;

    @NotNull
    public final View itemView2;

    @NotNull
    public final List<ProfileFrameworkV2Info.BenefitItem> items;

    @NotNull
    public final Function2<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem, Unit> onBindGroup;

    /* JADX WARN: Multi-variable type inference failed */
    public BenefitCarouselHelper(@NotNull List<ProfileFrameworkV2Info.BenefitItem> items, @NotNull View itemView1, @NotNull View itemView2, @NotNull Function2<? super ProfileFrameworkV2Info.BenefitItem, ? super ProfileFrameworkV2Info.BenefitItem, Unit> onBindGroup) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemView1, "itemView1");
        Intrinsics.checkNotNullParameter(itemView2, "itemView2");
        Intrinsics.checkNotNullParameter(onBindGroup, "onBindGroup");
        this.items = items;
        this.itemView1 = itemView1;
        this.itemView2 = itemView2;
        this.onBindGroup = onBindGroup;
        this.itemGroups = buildItemGroups(items);
    }

    public final List<Pair<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem>> buildItemGroups(List<ProfileFrameworkV2Info.BenefitItem> items) {
        Object orNull;
        if (items.size() < 2) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < items.size(); i += 2) {
            ProfileFrameworkV2Info.BenefitItem benefitItem = items.get(i);
            int i2 = i + 1;
            if (i2 < items.size()) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(items, i2);
            } else {
                orNull = CollectionsKt___CollectionsKt.getOrNull(items, i - 1);
            }
            arrayList.add(new Pair(benefitItem, (ProfileFrameworkV2Info.BenefitItem) orNull));
        }
        return arrayList;
    }

    public final boolean shouldCarousel() {
        return this.itemGroups.size() > 1;
    }

    public final void bindFirstGroup() {
        if (!this.itemGroups.isEmpty()) {
            Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(this.itemGroups, 0);
            this.currentGroupIndex = 0;
            this.onBindGroup.mo86887invoke(pair != null ? (ProfileFrameworkV2Info.BenefitItem) pair.getFirst() : null, pair != null ? (ProfileFrameworkV2Info.BenefitItem) pair.getSecond() : null);
        }
    }

    public final void startCarousel() {
        if (shouldCarousel()) {
            stopCarousel();
            Context context = this.itemView1.getContext();
            this.carouselJob = context != null ? CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C227031(null), 2, (Object) null) : null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.paidvip.BenefitCarouselHelper$startCarousel$1 */
    /* JADX INFO: compiled from: BenefitCarouselHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.paidvip.BenefitCarouselHelper$startCarousel$1", m86453f = "BenefitCarouselHelper.kt", m86454i = {0}, m86455l = {92}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
    public static final class C227031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C227031(Continuation<? super C227031> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C227031 c227031 = BenefitCarouselHelper.this.new C227031(continuation);
            c227031.L$0 = obj;
            return c227031;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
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
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                BenefitCarouselHelper.this.switchToNextGroup();
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(C3774b.f5560a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void stopCarousel() {
        Job job = this.carouselJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.carouselJob = null;
    }

    public final void switchToNextGroup() {
        int size = (this.currentGroupIndex + 1) % this.itemGroups.size();
        this.currentGroupIndex = size;
        final Pair<ProfileFrameworkV2Info.BenefitItem, ProfileFrameworkV2Info.BenefitItem> pair = this.itemGroups.get(size);
        View view = this.itemView1;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f, 0.2f);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.itemView2, (Property<View, Float>) property, 1.0f, 0.2f);
        objectAnimatorOfFloat2.setDuration(300L);
        final ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.itemView1, (Property<View, Float>) property, 0.2f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        final ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.itemView2, (Property<View, Float>) property, 0.2f, 1.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.profile.ui.paidvip.BenefitCarouselHelper.switchToNextGroup.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                BenefitCarouselHelper.this.onBindGroup.mo86887invoke(pair.getFirst(), pair.getSecond());
                objectAnimatorOfFloat3.start();
                objectAnimatorOfFloat4.start();
            }
        });
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }
}
