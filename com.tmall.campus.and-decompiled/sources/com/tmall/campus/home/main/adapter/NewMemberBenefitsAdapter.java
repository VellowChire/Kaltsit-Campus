package com.tmall.campus.home.main.adapter;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewMemberBenefitsAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\u001b\u001a\u00020\u00142\n\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u001d\u001a\u00020\u001aH\u0016J\u001c\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0014\u0010\"\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0#J\u000e\u0010$\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010%\u001a\u00020\u00142\n\u0010\u001c\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0014\u0010&\u001a\u00020\u00142\n\u0010\u001c\u001a\u00060\u0002R\u00020\u0000H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter$ViewHolder;", "()V", "benefitsWidth", "", "getBenefitsWidth", "()F", "benefitsWidth$delegate", "Lkotlin/Lazy;", "data", "", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsInfo;", "isSecKill", "", "margin24", "margin6", "onItemClickListener", "Lkotlin/Function1;", "", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "setExistSecKill", "showMemberAndSecKill", "showMemberBenefits", "ViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNewMemberBenefitsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMemberBenefitsAdapter.kt\ncom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class NewMemberBenefitsAdapter extends RecyclerView.Adapter<ViewHolder> {
    public boolean isSecKill;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @NotNull
    public final List<MemberBenefitsResourceCode.MemberBenefitsInfo> data = new ArrayList();
    public final float margin6 = Resource.getDimens(R$dimen.dp_6);
    public final float margin24 = Resource.getDimens(R$dimen.dp_24);

    /* JADX INFO: renamed from: benefitsWidth$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy benefitsWidth = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.tmall.campus.home.main.adapter.NewMemberBenefitsAdapter$benefitsWidth$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(((DeviceUtils.INSTANCE.getScreenWidth() - this.this$0.margin24) - this.this$0.margin6) / 2);
        }
    });

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final float getBenefitsWidth() {
        return ((Number) this.benefitsWidth.getValue()).floatValue();
    }

    /* JADX INFO: compiled from: NewMemberBenefitsAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/main/adapter/NewMemberBenefitsAdapter;Landroid/view/View;)V", "ivContent", "Landroid/widget/ImageView;", "getIvContent", "()Landroid/widget/ImageView;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivContent;
        public final /* synthetic */ NewMemberBenefitsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull NewMemberBenefitsAdapter newMemberBenefitsAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = newMemberBenefitsAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_benefits);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivContent = (ImageView) viewFindViewById;
        }

        @NotNull
        public final ImageView getIvContent() {
            return this.ivContent;
        }
    }

    public final void setData(@NotNull List<MemberBenefitsResourceCode.MemberBenefitsInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_new_member_benefits, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @SuppressLint({"RecyclerView"}) final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final MemberBenefitsResourceCode.MemberBenefitsInfo memberBenefitsInfo = this.data.get(position);
        if (!this.isSecKill) {
            showMemberBenefits(holder);
        } else {
            showMemberAndSecKill(holder);
        }
        String coverUrl = memberBenefitsInfo.getCoverUrl();
        if (coverUrl != null) {
            ImageViewExtensionsKt.load(holder.getIvContent(), coverUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.home.main.adapter.NewMemberBenefitsAdapter.onBindViewHolder.2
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
                String jumpUrl = memberBenefitsInfo.getJumpUrl();
                if (jumpUrl != null && (onItemClickListener = this.getOnItemClickListener()) != null) {
                    onItemClickListener.invoke(jumpUrl);
                }
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.MEMBER_BENEFITS.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), this.data));
            }
        });
        Logger logger = Logger.INSTANCE;
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        logger.bindExposureTag(itemView2, BlockEnum.MEMBER_BENEFITS.getBlock(), "tmindex" + position, BeanUtils.INSTANCE.beanToMap(memberBenefitsInfo));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final void showMemberBenefits(ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams = holder.getIvContent().getLayoutParams();
        int screenWidth = (int) (((DeviceUtils.INSTANCE.getScreenWidth() - (2 * this.margin24)) - (5 * this.margin6)) / 4);
        layoutParams.width = screenWidth;
        layoutParams.height = screenWidth;
        holder.getIvContent().setLayoutParams(layoutParams);
    }

    public final void showMemberAndSecKill(ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams = holder.getIvContent().getLayoutParams();
        int benefitsWidth = (int) (((getBenefitsWidth() - this.margin24) - (3 * this.margin6)) / 2);
        layoutParams.width = benefitsWidth;
        layoutParams.height = benefitsWidth;
        holder.getIvContent().setLayoutParams(layoutParams);
    }

    public final void setExistSecKill(boolean isSecKill) {
        this.isSecKill = isSecKill;
    }
}
