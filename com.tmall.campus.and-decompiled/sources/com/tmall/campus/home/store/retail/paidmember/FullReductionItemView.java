package com.tmall.campus.home.store.retail.paidmember;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FullReductionItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/paidmember/FullReductionItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityItem;", "ivGoods", "Landroid/widget/ImageView;", "tvGoodsTitle", "Landroid/widget/TextView;", "tvReduction", "initView", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFullReductionItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullReductionItemView.kt\ncom/tmall/campus/home/store/retail/paidmember/FullReductionItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class FullReductionItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.LimitedTimeActivityItem data;
    public ImageView ivGoods;
    public TextView tvGoodsTitle;
    public TextView tvReduction;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullReductionItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullReductionItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullReductionItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void setData(@NotNull StoreOperateResourceCode.LimitedTimeActivityItem data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView(data);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_full_reduction, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_goods);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivGoods = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvGoodsTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_reduction);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvReduction = (TextView) viewFindViewById3;
    }

    public final void updateView(StoreOperateResourceCode.LimitedTimeActivityItem data) {
        ImageView imageView;
        String name = data.getName();
        TextView textView = null;
        if (name != null) {
            TextView textView2 = this.tvGoodsTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvGoodsTitle");
                textView2 = null;
            }
            textView2.setText(name);
        }
        String img = data.getImg();
        if (img != null) {
            ImageView imageView2 = this.ivGoods;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivGoods");
                imageView = null;
            } else {
                imageView = imageView2;
            }
            ImageViewExtensionsKt.load(imageView, img, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        String detailDesc = data.getDetailDesc();
        if (detailDesc != null) {
            TextView textView3 = this.tvReduction;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvReduction");
            } else {
                textView = textView3;
            }
            textView.setText(detailDesc);
        }
    }
}
