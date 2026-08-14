package com.tmall.campus.profile.p1496ui.benefit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BenefitCardScrollView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"J(\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H\u0014J\u0016\u0010(\u001a\u00020\u001d2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"J\b\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitCardScrollView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;", "itemMargin", "narrowWidth", "value", "Lkotlin/Function0;", "", "onAuthCheck", "getOnAuthCheck", "()Lkotlin/jvm/functions/Function0;", "setOnAuthCheck", "(Lkotlin/jvm/functions/Function0;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "snapHelper", "Lcom/tmall/campus/profile/ui/benefit/LeftPagerSnapHelper;", "transitionDistance", "viewWidth", "wideWidth", "calculateWidths", "", "convert", "", "", "memberBenefit", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;", "onSizeChanged", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "setAdapterWithItems", "benefitItems", "setMemberBenefitData", "setupRecyclerView", "updateScrollListener", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BenefitCardScrollView extends FrameLayout {

    @NotNull
    public BenefitAdapter adapter;
    public final int itemMargin;
    public int narrowWidth;

    @Nullable
    public Function0<Boolean> onAuthCheck;

    @NotNull
    public final RecyclerView recyclerView;

    @NotNull
    public final LeftPagerSnapHelper snapHelper;
    public int transitionDistance;
    public int viewWidth;
    public int wideWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCardScrollView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCardScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BenefitCardScrollView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCardScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adapter = new BenefitAdapter(context);
        int dimens = (int) Resource.getDimens(R$dimen.dp_4);
        this.itemMargin = dimens;
        this.snapHelper = new LeftPagerSnapHelper(dimens / 2);
        LayoutInflater.from(context).inflate(R$layout.view_looping_benefits, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        setupRecyclerView();
    }

    @Nullable
    public final Function0<Boolean> getOnAuthCheck() {
        return this.onAuthCheck;
    }

    public final void setOnAuthCheck(@Nullable Function0<Boolean> function0) {
        this.onAuthCheck = function0;
        this.adapter.setOnAuthCheck(function0);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || w == this.viewWidth) {
            return;
        }
        this.viewWidth = w;
        calculateWidths();
        updateScrollListener();
    }

    public final void calculateWidths() {
        int i = this.viewWidth;
        int i2 = this.itemMargin;
        int i3 = (i - (i2 * 3)) / 4;
        this.narrowWidth = i3;
        this.wideWidth = i3 * 2;
        this.transitionDistance = i3 + i2;
    }

    public final void updateScrollListener() {
        if (this.narrowWidth <= 0 || this.wideWidth <= 0) {
            return;
        }
        this.recyclerView.clearOnScrollListeners();
        this.recyclerView.addOnScrollListener(new BenefitCardScrollListener(this.narrowWidth, this.wideWidth, this.transitionDistance, this.itemMargin / 2));
        this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.profile.ui.benefit.BenefitCardScrollView.updateScrollListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                RecyclerView.LayoutManager layoutManager;
                View viewFindSnapView;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState != 0 || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindSnapView = BenefitCardScrollView.this.snapHelper.findSnapView(layoutManager)) == null) {
                    return;
                }
                int[] iArrCalculateDistanceToFinalSnap = BenefitCardScrollView.this.snapHelper.calculateDistanceToFinalSnap(layoutManager, viewFindSnapView);
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                if (i == 0 && i2 == 0) {
                    return;
                }
                recyclerView.smoothScrollBy(i, i2);
            }
        });
    }

    public final void setupRecyclerView() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.recyclerView.setClipToPadding(false);
        this.snapHelper.attachToRecyclerView(this.recyclerView);
    }

    public final void setMemberBenefitData(@NotNull ProfileFrameworkV2Info.MemberBenefitV2 memberBenefit) {
        Intrinsics.checkNotNullParameter(memberBenefit, "memberBenefit");
        final List<Object> listConvert = convert(memberBenefit);
        if (listConvert.isEmpty()) {
            return;
        }
        if (this.narrowWidth > 0 && this.wideWidth > 0) {
            setAdapterWithItems(listConvert);
        } else {
            post(new Runnable() { // from class: com.tmall.campus.profile.ui.benefit.BenefitCardScrollView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BenefitCardScrollView.setMemberBenefitData$lambda$0(this.f$0, listConvert);
                }
            });
        }
    }

    public static final void setMemberBenefitData$lambda$0(BenefitCardScrollView this$0, List benefitItems) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(benefitItems, "$benefitItems");
        if (this$0.narrowWidth <= 0 || this$0.wideWidth <= 0) {
            return;
        }
        this$0.setAdapterWithItems(benefitItems);
    }

    private final void setAdapterWithItems(List<? extends Object> benefitItems) {
        this.adapter.setContent(benefitItems, this.narrowWidth, this.wideWidth);
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        linearLayoutManager.scrollToPosition(1073741823 - (1073741823 % benefitItems.size()));
        this.recyclerView.post(new Runnable() { // from class: com.tmall.campus.profile.ui.benefit.BenefitCardScrollView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BenefitCardScrollView.setAdapterWithItems$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAdapterWithItems$lambda$1(BenefitCardScrollView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.recyclerView.dispatchSetSelected(false);
        this$0.recyclerView.scrollBy(1, 0);
        this$0.recyclerView.scrollBy(-1, 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final List<Object> convert(@NotNull ProfileFrameworkV2Info.MemberBenefitV2 memberBenefit) {
        ProfileFrameworkV2Info.EcItem ecItem;
        ProfileFrameworkV2Info.PointWithdraw pointWithdraw;
        ProfileFrameworkV2Info.ExchangeItem exchangeItem;
        ProfileFrameworkV2Info.PostTopic postTopic;
        Intrinsics.checkNotNullParameter(memberBenefit, "memberBenefit");
        ArrayList arrayList = new ArrayList();
        List<String> moduleSorts = memberBenefit.getModuleSorts();
        if (moduleSorts == null) {
            return arrayList;
        }
        for (String str : moduleSorts) {
            switch (str.hashCode()) {
                case -1309705007:
                    if (str.equals("ecItem") && (ecItem = memberBenefit.getEcItem()) != null) {
                        arrayList.add(ecItem);
                    }
                    break;
                case -1282984774:
                    if (str.equals("pointWithdraw") && (pointWithdraw = memberBenefit.getPointWithdraw()) != null) {
                        arrayList.add(pointWithdraw);
                    }
                    break;
                case 1429386198:
                    if (str.equals("exchangeItem") && (exchangeItem = memberBenefit.getExchangeItem()) != null) {
                        arrayList.add(exchangeItem);
                    }
                    break;
                case 1992665199:
                    if (str.equals("postTopic") && (postTopic = memberBenefit.getPostTopic()) != null) {
                        arrayList.add(postTopic);
                    }
                    break;
            }
        }
        return arrayList;
    }
}
