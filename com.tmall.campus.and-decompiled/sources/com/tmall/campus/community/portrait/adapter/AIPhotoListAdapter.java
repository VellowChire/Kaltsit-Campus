package com.tmall.campus.community.portrait.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.imageview.ShapeableImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "Lcom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIPhotoListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoListAdapter.kt\ncom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class AIPhotoListAdapter extends BaseQuickAdapter<AIPhotoDetailResource.AIPhotoDetailInfo, ViewHolder> {

    /* JADX INFO: compiled from: AIPhotoListAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "iv", "Lcom/google/android/material/imageview/ShapeableImageView;", "kotlin.jvm.PlatformType", "ivFail", "Landroid/widget/ImageView;", "tvGen", "Landroid/widget/TextView;", "tvRetry", "tvStatus", "tvTitle", "bind", "", "item", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nAIPhotoListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoListAdapter.kt\ncom/tmall/campus/community/portrait/adapter/AIPhotoListAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        public final ShapeableImageView iv;
        public final ImageView ivFail;
        public final TextView tvGen;
        public final TextView tvRetry;
        public final TextView tvStatus;
        public final TextView tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.iv = (ShapeableImageView) itemView.findViewById(R$id.f71459iv);
            this.tvTitle = (TextView) itemView.findViewById(R$id.tv_title);
            this.tvStatus = (TextView) itemView.findViewById(R$id.tv_status);
            this.tvRetry = (TextView) itemView.findViewById(R$id.tv_retry);
            this.tvGen = (TextView) itemView.findViewById(R$id.tv_gen);
            this.ivFail = (ImageView) itemView.findViewById(R$id.iv_fail);
        }

        public final void bind(@NotNull AIPhotoDetailResource.AIPhotoDetailInfo item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.tvTitle.setText(item.getStyleTitle());
            String status = item.getStatus();
            if (Intrinsics.areEqual(status, "SUCCESS")) {
                this.tvStatus.setText(R$string.generated);
                this.tvStatus.setTextColor(Color.parseColor("#999999"));
                TextView tvRetry = this.tvRetry;
                Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
                ViewExtensionsKt.gone(tvRetry);
                String generateThumbnailImage = item.getGenerateThumbnailImage();
                if (generateThumbnailImage != null) {
                    ShapeableImageView iv = this.iv;
                    Intrinsics.checkNotNullExpressionValue(iv, "iv");
                    ImageViewExtensionsKt.load(iv, generateThumbnailImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
                this.iv.setForeground(null);
                ImageView ivFail = this.ivFail;
                Intrinsics.checkNotNullExpressionValue(ivFail, "ivFail");
                ViewExtensionsKt.gone(ivFail);
                TextView tvGen = this.tvGen;
                Intrinsics.checkNotNullExpressionValue(tvGen, "tvGen");
                ViewExtensionsKt.gone(tvGen);
                return;
            }
            if (Intrinsics.areEqual(status, "FAILED")) {
                this.tvStatus.setText(R$string.generate_fail);
                this.tvStatus.setTextColor(Color.parseColor("#FF2842"));
                TextView tvRetry2 = this.tvRetry;
                Intrinsics.checkNotNullExpressionValue(tvRetry2, "tvRetry");
                ViewExtensionsKt.visible(tvRetry2);
                String originalThumbnailImage = item.getOriginalThumbnailImage();
                if (originalThumbnailImage != null) {
                    ShapeableImageView iv2 = this.iv;
                    Intrinsics.checkNotNullExpressionValue(iv2, "iv");
                    ImageViewExtensionsKt.load(iv2, originalThumbnailImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
                this.iv.setForeground(Resource.INSTANCE.getDrawable(R$drawable.fg_black_corner_8));
                ImageView ivFail2 = this.ivFail;
                Intrinsics.checkNotNullExpressionValue(ivFail2, "ivFail");
                ViewExtensionsKt.visible(ivFail2);
                TextView tvGen2 = this.tvGen;
                Intrinsics.checkNotNullExpressionValue(tvGen2, "tvGen");
                ViewExtensionsKt.gone(tvGen2);
                return;
            }
            this.tvStatus.setText(R$string.wait_for_generation);
            this.tvStatus.setTextColor(Color.parseColor("#999999"));
            TextView tvRetry3 = this.tvRetry;
            Intrinsics.checkNotNullExpressionValue(tvRetry3, "tvRetry");
            ViewExtensionsKt.gone(tvRetry3);
            String originalThumbnailImage2 = item.getOriginalThumbnailImage();
            if (originalThumbnailImage2 != null) {
                ShapeableImageView iv3 = this.iv;
                Intrinsics.checkNotNullExpressionValue(iv3, "iv");
                ImageViewExtensionsKt.load(iv3, originalThumbnailImage2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            this.iv.setForeground(Resource.INSTANCE.getDrawable(R$drawable.fg_black_corner_8));
            ImageView ivFail3 = this.ivFail;
            Intrinsics.checkNotNullExpressionValue(ivFail3, "ivFail");
            ViewExtensionsKt.gone(ivFail3);
            TextView tvGen3 = this.tvGen;
            Intrinsics.checkNotNullExpressionValue(tvGen3, "tvGen");
            ViewExtensionsKt.visible(tvGen3);
        }
    }

    public AIPhotoListAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_ai_photo_list, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable AIPhotoDetailResource.AIPhotoDetailInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item);
        }
    }
}
