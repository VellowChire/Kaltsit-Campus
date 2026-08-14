package com.tmall.campus.home.seckill.p1493ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.main.adapter.NewMemberBenefitsAdapter;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillShowEvent;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewMemberBenefitsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010&\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 J \u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u0017H\u0002J\u0010\u0010-\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010.\u001a\u00020\u0017H\u0002J\u0016\u0010/\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+J\u0010\u00100\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/ui/NewMemberBenefitsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter;", "data", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "ivRight", "Landroid/widget/ImageView;", "margin12", "margin6", "margin8", "onItemClickListener", "Lkotlin/Function1;", "", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onRootViewClickListener", "getOnRootViewClickListener", "setOnRootViewClickListener", "owner", "Landroidx/lifecycle/LifecycleOwner;", "rvBenefits", "Landroidx/recyclerview/widget/RecyclerView;", "tvLookMore", "Landroid/widget/TextView;", "tvTitle", "addLifeCycleObserver", "handleSourceData", "", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsInfo;", "isSecKill", "", "initRecyclerView", "initView", "registerSeckillChangeEvent", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NewMemberBenefitsView extends ConstraintLayout {

    @Nullable
    public NewMemberBenefitsAdapter adapter;

    @Nullable
    public MemberBenefitsResourceCode.MemberBenefitsList data;
    public ImageView ivRight;
    public final int margin12;
    public final int margin6;
    public final int margin8;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Function1<? super String, Unit> onRootViewClickListener;

    @Nullable
    public LifecycleOwner owner;
    public RecyclerView rvBenefits;
    public TextView tvLookMore;
    public TextView tvTitle;

    @Nullable
    public final Function1<String, Unit> getOnRootViewClickListener() {
        return this.onRootViewClickListener;
    }

    public final void setOnRootViewClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onRootViewClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMemberBenefitsView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMemberBenefitsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMemberBenefitsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.margin6 = (int) Resource.getDimens(R$dimen.dp_6);
        this.margin12 = (int) Resource.getDimens(R$dimen.dp_12);
        this.margin8 = (int) Resource.getDimens(R$dimen.dp_8);
        initView(context);
    }

    public final void addLifeCycleObserver(@Nullable LifecycleOwner owner) {
        this.owner = owner;
        registerSeckillChangeEvent();
    }

    public final void setData(@NotNull MemberBenefitsResourceCode.MemberBenefitsList data, boolean isSecKill) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        List<MemberBenefitsResourceCode.MemberBenefitsInfo> listHandleSourceData = handleSourceData(data, isSecKill);
        if (listHandleSourceData != null) {
            NewMemberBenefitsAdapter newMemberBenefitsAdapter = this.adapter;
            if (newMemberBenefitsAdapter != null) {
                newMemberBenefitsAdapter.setOnItemClickListener(this.onItemClickListener);
            }
            NewMemberBenefitsAdapter newMemberBenefitsAdapter2 = this.adapter;
            if (newMemberBenefitsAdapter2 != null) {
                newMemberBenefitsAdapter2.setData(listHandleSourceData);
            }
            NewMemberBenefitsAdapter newMemberBenefitsAdapter3 = this.adapter;
            if (newMemberBenefitsAdapter3 != null) {
                newMemberBenefitsAdapter3.setExistSecKill(isSecKill);
            }
            updateView(isSecKill);
        }
        Logger logger = Logger.INSTANCE;
        TextView textView = this.tvLookMore;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLookMore");
            textView = null;
        }
        logger.bindExposureTag(textView, BlockEnum.MEMBER_BENEFITS_MORE.getBlock(), "0", BeanUtils.INSTANCE.beanListToMap(data));
    }

    public final List<MemberBenefitsResourceCode.MemberBenefitsInfo> handleSourceData(MemberBenefitsResourceCode.MemberBenefitsList data, boolean isSecKill) {
        if (isSecKill) {
            List<MemberBenefitsResourceCode.MemberBenefitsInfo> data2 = data.getData();
            if (data2 != null) {
                return CollectionsKt___CollectionsKt.take(data2, 2);
            }
            return null;
        }
        List<MemberBenefitsResourceCode.MemberBenefitsInfo> data3 = data.getData();
        if (data3 != null) {
            return CollectionsKt___CollectionsKt.take(data3, 4);
        }
        return null;
    }

    public final void updateView(boolean isSecKill) {
        ImageView imageView = this.ivRight;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (isSecKill) {
            layoutParams2.setMarginEnd(this.margin8);
            TextView textView = this.tvLookMore;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLookMore");
                textView = null;
            }
            ViewExtensionsKt.gone(textView);
        } else {
            layoutParams2.setMarginEnd(this.margin12);
            TextView textView2 = this.tvLookMore;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLookMore");
                textView2 = null;
            }
            ViewExtensionsKt.visible(textView2);
        }
        ImageView imageView3 = this.ivRight;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_new_member_benefits, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_look_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvLookMore = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivRight = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.rv_member_benefits);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.rvBenefits = (RecyclerView) viewFindViewById4;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.seckill.ui.NewMemberBenefitsView$initView$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String jumpUrl;
                HashMap map = new HashMap();
                MemberBenefitsResourceCode.MemberBenefitsList memberBenefitsList = this.this$0.data;
                if (memberBenefitsList != null && (jumpUrl = memberBenefitsList.getJumpUrl()) != null) {
                    Function1<String, Unit> onRootViewClickListener = this.this$0.getOnRootViewClickListener();
                    if (onRootViewClickListener != null) {
                        onRootViewClickListener.invoke(jumpUrl);
                    }
                    map.put("jumpUrl", jumpUrl);
                }
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.MEMBER_BENEFITS_MORE.getBlock(), map);
            }
        });
        initRecyclerView();
    }

    private final void initRecyclerView() {
        this.adapter = new NewMemberBenefitsAdapter();
        RecyclerView recyclerView = this.rvBenefits;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvBenefits");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.seckill.ui.NewMemberBenefitsView$initRecyclerView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.right = this.this$0.margin6;
                if (childAdapterPosition == 0) {
                    outRect.left = this.this$0.margin6;
                }
            }
        });
    }

    public final void registerSeckillChangeEvent() {
        final LifecycleOwner lifecycleOwner = this.owner;
        if (lifecycleOwner != null) {
            LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(SeckillShowEvent.class), lifecycleOwner, null, false, new Observer() { // from class: com.tmall.campus.home.seckill.ui.NewMemberBenefitsView$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    NewMemberBenefitsView.registerSeckillChangeEvent$lambda$4$lambda$3(lifecycleOwner, this, (SeckillShowEvent) obj);
                }
            }, 6, null);
        }
    }

    public static final void registerSeckillChangeEvent$lambda$4$lambda$3(LifecycleOwner lifecycle, NewMemberBenefitsView this$0, SeckillShowEvent seckillShowEvent) {
        Intrinsics.checkNotNullParameter(lifecycle, "$lifecycle");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycle), null, null, new NewMemberBenefitsView$registerSeckillChangeEvent$1$1$1(seckillShowEvent, this$0, null), 3, null);
    }
}
