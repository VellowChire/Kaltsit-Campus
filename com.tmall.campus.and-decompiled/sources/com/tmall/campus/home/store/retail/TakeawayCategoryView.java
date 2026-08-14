package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakeawayCategoryView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0002-.B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\u0014\u0010$\u001a\u00020\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0%J \u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\"H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b\u001f\u0010\u000e¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/TakeawayCategoryView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayCategory;", "firstLinearLayout", "getFirstLinearLayout", "()Landroid/widget/LinearLayout;", "firstLinearLayout$delegate", "Lkotlin/Lazy;", "horizontalScrollView", "Landroid/widget/HorizontalScrollView;", "getHorizontalScrollView", "()Landroid/widget/HorizontalScrollView;", "horizontalScrollView$delegate", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "getInflater", "()Landroid/view/LayoutInflater;", "inflater$delegate", "interLeftMargin", "", "secondLinearLayout", "getSecondLinearLayout", "secondLinearLayout$delegate", "buildSingleLineView", "", "buildTwoLineView", "setData", "", "setLayoutParams", "itemView", "Landroid/view/View;", "index", "isSingleLine", "", "updateView", "Companion", "ViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TakeawayCategoryView extends LinearLayout {

    @NotNull
    public final List<StoreOperateResourceCode.TakeawayCategory> data;

    /* JADX INFO: renamed from: firstLinearLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy firstLinearLayout;

    /* JADX INFO: renamed from: horizontalScrollView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy horizontalScrollView;

    /* JADX INFO: renamed from: inflater$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy inflater;
    public float interLeftMargin;

    /* JADX INFO: renamed from: secondLinearLayout$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy secondLinearLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TakeawayCategoryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TakeawayCategoryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TakeawayCategoryView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = new ArrayList();
        this.inflater = LazyKt__LazyJVMKt.lazy(new Function0<LayoutInflater>() { // from class: com.tmall.campus.home.store.retail.TakeawayCategoryView$inflater$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final LayoutInflater invoke() {
                return LayoutInflater.from(context);
            }
        });
        this.horizontalScrollView = LazyKt__LazyJVMKt.lazy(new Function0<HorizontalScrollView>() { // from class: com.tmall.campus.home.store.retail.TakeawayCategoryView$horizontalScrollView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HorizontalScrollView invoke() {
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.setOverScrollMode(2);
                return horizontalScrollView;
            }
        });
        this.firstLinearLayout = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.home.store.retail.TakeawayCategoryView$firstLinearLayout$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LinearLayout invoke() {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                return linearLayout;
            }
        });
        this.secondLinearLayout = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.home.store.retail.TakeawayCategoryView$secondLinearLayout$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LinearLayout invoke() {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                return linearLayout;
            }
        });
        setOrientation(1);
    }

    public /* synthetic */ TakeawayCategoryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final LayoutInflater getInflater() {
        return (LayoutInflater) this.inflater.getValue();
    }

    private final HorizontalScrollView getHorizontalScrollView() {
        return (HorizontalScrollView) this.horizontalScrollView.getValue();
    }

    private final LinearLayout getFirstLinearLayout() {
        return (LinearLayout) this.firstLinearLayout.getValue();
    }

    private final LinearLayout getSecondLinearLayout() {
        return (LinearLayout) this.secondLinearLayout.getValue();
    }

    public final void setData(@NotNull List<StoreOperateResourceCode.TakeawayCategory> data) {
        float screenW;
        float f;
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        List<StoreOperateResourceCode.TakeawayCategory> list = this.data;
        if (data.size() > 10) {
            data = data.subList(0, 10);
        }
        list.addAll(data);
        if (this.data.size() <= 5 || this.data.size() == 10) {
            screenW = (DeviceUtils.INSTANCE.getScreenW() - StoreUIExtensionsKt.getMargin40()) - (5 * StoreUIExtensionsKt.getMargin50());
            f = 4.0f;
        } else {
            screenW = ((DeviceUtils.INSTANCE.getScreenW() - StoreUIExtensionsKt.getMargin32()) - StoreUIExtensionsKt.getMargin13_5()) - (5 * StoreUIExtensionsKt.getMargin50());
            f = 5.0f;
        }
        this.interLeftMargin = screenW / f;
        Logger.bindExposureTag$default(Logger.INSTANCE, this, BlockEnum.STOREMODULE_TAKEAWAY_CATEGORY.getBlock(), "0", null, 8, null);
        updateView();
    }

    public final void updateView() {
        removeAllViews();
        getFirstLinearLayout().removeAllViews();
        getSecondLinearLayout().removeAllViews();
        if (this.data.size() < 10) {
            buildSingleLineView();
        } else {
            buildTwoLineView();
        }
    }

    /* JADX INFO: compiled from: TakeawayCategoryView.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/TakeawayCategoryView$ViewHolder;", "", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/store/retail/TakeawayCategoryView;Landroid/view/View;)V", "getItemView", "()Landroid/view/View;", "ivCategory", "Landroid/widget/ImageView;", "tvCategory", "Landroid/widget/TextView;", "bindData", "", "category", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayCategory;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nTakeawayCategoryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakeawayCategoryView.kt\ncom/tmall/campus/home/store/retail/TakeawayCategoryView$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public final class ViewHolder {

        @NotNull
        public final View itemView;

        @NotNull
        public final ImageView ivCategory;
        public final /* synthetic */ TakeawayCategoryView this$0;

        @NotNull
        public final TextView tvCategory;

        public ViewHolder(@NotNull TakeawayCategoryView takeawayCategoryView, View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = takeawayCategoryView;
            this.itemView = itemView;
            View viewFindViewById = itemView.findViewById(R$id.iv_category);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCategory = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_category);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvCategory = (TextView) viewFindViewById2;
        }

        @NotNull
        public final View getItemView() {
            return this.itemView;
        }

        public final void bindData(@NotNull final StoreOperateResourceCode.TakeawayCategory category) {
            Intrinsics.checkNotNullParameter(category, "category");
            final TakeawayCategoryView takeawayCategoryView = this.this$0;
            String picUrl = category.getPicUrl();
            if (picUrl != null) {
                ImageViewExtensionsKt.load(this.ivCategory, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String name = category.getName();
            if (name != null) {
                this.tvCategory.setText(name);
            }
            ViewExtensionsKt.setOnThrottleClickListener(this.itemView, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.TakeawayCategoryView$ViewHolder$bindData$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    Logger.INSTANCE.viewClick("Page_Home", BlockEnum.STOREMODULE_TAKEAWAY_CATEGORY.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, category));
                    String jumpUrl = category.getJumpUrl();
                    if (jumpUrl != null) {
                        NavigatorHelperKt.openUrl(takeawayCategoryView, jumpUrl);
                    }
                }
            });
        }
    }

    public final void buildSingleLineView() {
        int size = this.data.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = getInflater().inflate(R$layout.item_takeaway_category, (ViewGroup) getFirstLinearLayout(), false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            ViewHolder viewHolder = new ViewHolder(this, viewInflate);
            viewHolder.bindData(this.data.get(i));
            setLayoutParams(viewHolder.getItemView(), i, true);
            getFirstLinearLayout().addView(viewHolder.getItemView());
        }
        if (getFirstLinearLayout().getParent() == null) {
            getHorizontalScrollView().addView(getFirstLinearLayout());
        }
        addView(getHorizontalScrollView());
    }

    public final void setLayoutParams(View itemView, int index, boolean isSingleLine) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (isSingleLine) {
            if (index == 0) {
                layoutParams.setMarginStart((int) StoreUIExtensionsKt.getMargin8());
            } else {
                layoutParams.setMarginStart((int) this.interLeftMargin);
            }
            if (index == this.data.size() - 1) {
                layoutParams.setMarginEnd((int) StoreUIExtensionsKt.getMargin8());
            }
        } else if (index % 5 == 0) {
            layoutParams.setMarginStart((int) StoreUIExtensionsKt.getMargin8());
        } else {
            layoutParams.setMarginStart((int) this.interLeftMargin);
        }
        itemView.setLayoutParams(layoutParams);
    }

    public final void buildTwoLineView() {
        int size = this.data.size();
        for (int i = 0; i < size; i++) {
            View viewInflate = getInflater().inflate(R$layout.item_takeaway_category, getSecondLinearLayout(), false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            ViewHolder viewHolder = new ViewHolder(this, viewInflate);
            viewHolder.bindData(this.data.get(i));
            setLayoutParams(viewHolder.getItemView(), i, false);
            if (i < 5) {
                getFirstLinearLayout().addView(viewHolder.getItemView());
            } else {
                getSecondLinearLayout().addView(viewHolder.getItemView());
            }
        }
        addView(getFirstLinearLayout());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) StoreUIExtensionsKt.getMargin12();
        addView(getSecondLinearLayout(), layoutParams);
    }
}
