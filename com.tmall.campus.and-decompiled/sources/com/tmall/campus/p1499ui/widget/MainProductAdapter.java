package com.tmall.campus.p1499ui.widget;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.utils.AKConst;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.BannerResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainProductAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001BB\u0007¢\u0006\u0004\b@\u0010AJ\u001b\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0011\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R>\u0010/\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(\"\u0004\b7\u0010*R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/MainProductAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;", "", "Lcom/tmall/campus/ui/bean/BannerResourceCode$BannerInfo;", "data", "", "setData", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;I)V", "", "", "payloads", "(Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "onViewDetachedFromWindow", "(Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;)V", "viewHolder", "setPositionItemView", "(ILcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;)V", "dataUpdate", "Landroid/view/View;", "view", "toggleLayout", "(Landroid/view/View;)V", "Lkotlin/Function1;", "", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onProductPositionChange", "getOnProductPositionChange", "setOnProductPositionChange", "Lkotlin/Function3;", "onProductImgClickListener", "Lkotlin/jvm/functions/Function3;", "getOnProductImgClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnProductImgClickListener", "(Lkotlin/jvm/functions/Function3;)V", "onBgImageClickListener", "getOnBgImageClickListener", "setOnBgImageClickListener", "Ljava/util/List;", "", "statusList", "Landroid/animation/ObjectAnimator;", "animator", "Landroid/animation/ObjectAnimator;", "refreshImageLoad", "Z", "<init>", "()V", "ViewHolder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainProductAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainProductAdapter.kt\ncom/tmall/campus/ui/widget/MainProductAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n1864#2,3:203\n*S KotlinDebug\n*F\n+ 1 MainProductAdapter.kt\ncom/tmall/campus/ui/widget/MainProductAdapter\n*L\n182#1:203,3\n*E\n"})
public final class MainProductAdapter extends RecyclerView.Adapter<ViewHolder> {

    @Nullable
    public ObjectAnimator animator;

    @Nullable
    public Function1<? super String, Unit> onBgImageClickListener;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Function3<? super String, ? super String, ? super Integer, Unit> onProductImgClickListener;

    @Nullable
    public Function1<? super Integer, Unit> onProductPositionChange;
    public boolean refreshImageLoad;

    @NotNull
    public final List<BannerResourceCode.BannerInfo> data = new ArrayList();

    @NotNull
    public List<Boolean> statusList = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((ViewHolder) viewHolder, i, (List<Object>) list);
    }

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnProductPositionChange() {
        return this.onProductPositionChange;
    }

    public final void setOnProductPositionChange(@Nullable Function1<? super Integer, Unit> function1) {
        this.onProductPositionChange = function1;
    }

    public final void setOnProductImgClickListener(@Nullable Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        this.onProductImgClickListener = function3;
    }

    public final void setOnBgImageClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onBgImageClickListener = function1;
    }

    /* JADX INFO: compiled from: MainProductAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/MainProductAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ui/widget/MainProductAdapter;Landroid/view/View;)V", "clProduct", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClProduct", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clProductSubTitle", "Landroid/widget/TextView;", "getClProductSubTitle", "()Landroid/widget/TextView;", "clProductTitle", "getClProductTitle", "ivOutsideProduct", "Landroid/widget/ImageView;", "getIvOutsideProduct", "()Landroid/widget/ImageView;", "ivProduct", "getIvProduct", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ConstraintLayout clProduct;

        @NotNull
        public final TextView clProductSubTitle;

        @NotNull
        public final TextView clProductTitle;

        @NotNull
        public final ImageView ivOutsideProduct;

        @NotNull
        public final ImageView ivProduct;
        public final /* synthetic */ MainProductAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MainProductAdapter mainProductAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = mainProductAdapter;
            View viewFindViewById = itemView.findViewById(R$id.cl_product);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.clProduct = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_product_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.clProductTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_product_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.clProductSubTitle = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.iv_product);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ivProduct = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_outside_product);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ivOutsideProduct = (ImageView) viewFindViewById5;
        }

        @NotNull
        public final ConstraintLayout getClProduct() {
            return this.clProduct;
        }

        @NotNull
        public final TextView getClProductTitle() {
            return this.clProductTitle;
        }

        @NotNull
        public final TextView getClProductSubTitle() {
            return this.clProductSubTitle;
        }

        @NotNull
        public final ImageView getIvProduct() {
            return this.ivProduct;
        }

        @NotNull
        public final ImageView getIvOutsideProduct() {
            return this.ivOutsideProduct;
        }
    }

    public final void setData(@NotNull List<BannerResourceCode.BannerInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        this.statusList.clear();
        int size = data.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < size) {
                List<Boolean> list = this.statusList;
                if (i != 0) {
                    z = false;
                }
                list.add(Boolean.valueOf(z));
                i++;
            } else {
                this.refreshImageLoad = true;
                notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_product_banner, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final ViewHolder holder, @SuppressLint({"RecyclerView"}) final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final BannerResourceCode.BannerInfo bannerInfo = this.data.get(position);
        holder.getClProductTitle().setText(bannerInfo.getTitle());
        holder.getClProductSubTitle().setText(bannerInfo.getSubTitle());
        String icon = bannerInfo.getIcon();
        if (icon != null) {
            ImageViewExtensionsKt.load(holder.getIvProduct(), icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 10 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            ImageViewExtensionsKt.load(holder.getIvOutsideProduct(), icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 10 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        holder.getClProduct().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.ui.widget.MainProductAdapter.onBindViewHolder.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                holder.getClProduct().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                holder.getClProduct().getWidth();
                holder.getClProduct().getHeight();
                this.dataUpdate(holder, position);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(holder.getClProduct(), new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.MainProductAdapter.onBindViewHolder.3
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
                Function1<String, Unit> onItemClickListener;
                String jumpUrl = bannerInfo.getJumpUrl();
                if (jumpUrl != null && (onItemClickListener = this.getOnItemClickListener()) != null) {
                    onItemClickListener.invoke(jumpUrl);
                }
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.BRANDBANNER.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), this.data));
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(holder.getIvOutsideProduct(), new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.MainProductAdapter.onBindViewHolder.4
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
                MainProductAdapter.this.setPositionItemView(position, holder);
                Function1<Integer, Unit> onProductPositionChange = MainProductAdapter.this.getOnProductPositionChange();
                if (onProductPositionChange != null) {
                    onProductPositionChange.invoke(Integer.valueOf(position));
                }
            }
        });
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (Intrinsics.areEqual(payloads.get(0).toString(), AKConst.API_HIDE)) {
            ViewExtensionsKt.gone(holder.getClProduct());
            ViewExtensionsKt.gone(holder.getIvProduct());
            ViewExtensionsKt.visible(holder.getIvOutsideProduct());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final void dataUpdate(ViewHolder holder, int position) {
        Function3<? super String, ? super String, ? super Integer, Unit> function3;
        BannerResourceCode.BannerInfo bannerInfo = this.data.get(position);
        if (this.refreshImageLoad && this.statusList.get(position).booleanValue()) {
            String backGroudImg = bannerInfo.getBackGroudImg();
            if (backGroudImg != null && (function3 = this.onProductImgClickListener) != null) {
                function3.invoke(backGroudImg, bannerInfo.getColor(), Integer.valueOf(position));
            }
            this.refreshImageLoad = false;
        }
        holder.getClProduct().setVisibility(this.statusList.get(position).booleanValue() ? 0 : 8);
        holder.getIvOutsideProduct().setVisibility(this.statusList.get(position).booleanValue() ? 8 : 0);
        holder.getIvProduct().setVisibility(this.statusList.get(position).booleanValue() ? 0 : 8);
    }

    public final void toggleLayout(View view) {
        if (view.getVisibility() == 8) {
            ViewExtensionsKt.visible(view);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -view.getWidth(), 0.0f);
            this.animator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(300L);
            }
            ObjectAnimator objectAnimator = this.animator;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.animator = null;
    }

    public final void setPositionItemView(int position, @NotNull ViewHolder viewHolder) {
        String backGroudImg;
        Function3<? super String, ? super String, ? super Integer, Unit> function3;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        try {
            Iterator<T> it = this.statusList.iterator();
            int i = 0;
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((Boolean) next).booleanValue() && i != position) {
                    notifyItemChanged(i, AKConst.API_HIDE);
                }
                List<Boolean> list = this.statusList;
                if (i != position) {
                    z = false;
                }
                list.set(i, Boolean.valueOf(z));
                i = i2;
            }
            toggleLayout(viewHolder.getClProduct());
            ViewExtensionsKt.visible(viewHolder.getIvProduct());
            ViewExtensionsKt.gone(viewHolder.getIvOutsideProduct());
            if (!(!this.data.isEmpty()) || this.data.size() <= position || (backGroudImg = this.data.get(position).getBackGroudImg()) == null || (function3 = this.onProductImgClickListener) == null) {
                return;
            }
            function3.invoke(backGroudImg, this.data.get(position).getColor(), Integer.valueOf(position));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
