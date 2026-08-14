package com.tmall.campus.p1499ui.widget;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.ShareResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.ShareChannalEnum;
import com.tmall.campus.p1499ui.exposure.ExposureLayout;
import com.tmall.campus.p1499ui.exposure.IExposureCallback;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001&B\u0007¢\u0006\u0004\b$\u0010%J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u00072\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR2\u0010\u001d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ShareViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/ui/widget/ShareViewAdapter$ViewHolder;", "Lcom/tmall/campus/ui/bean/ShareResourceCode;", "data", "", "index", "", "addData", "(Lcom/tmall/campus/ui/bean/ShareResourceCode;I)V", "", "setData", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lcom/tmall/campus/ui/enums/ShareChannalEnum;", "listener", "setOnShareItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/ui/widget/ShareViewAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/tmall/campus/ui/widget/ShareViewAdapter$ViewHolder;I)V", "getItemCount", "()I", "onItemClickListener", "Lkotlin/jvm/functions/Function1;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "", "Ljava/util/List;", "<init>", "()V", "ViewHolder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareViewAdapter.kt\ncom/tmall/campus/ui/widget/ShareViewAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class ShareViewAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final List<ShareResourceCode> data = new ArrayList();

    @Nullable
    public Function1<? super ShareChannalEnum, Unit> onItemClickListener;

    @Nullable
    public final Function1<ShareChannalEnum, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    /* JADX INFO: compiled from: ShareViewAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ShareViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ui/widget/ShareViewAdapter;Landroid/view/View;)V", "clShare", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClShare", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "exposureLayout", "Lcom/tmall/campus/ui/exposure/ExposureLayout;", "getExposureLayout", "()Lcom/tmall/campus/ui/exposure/ExposureLayout;", "ivShare", "Landroid/widget/ImageView;", "getIvShare", "()Landroid/widget/ImageView;", "tvShareTitle", "Landroid/widget/TextView;", "getTvShareTitle", "()Landroid/widget/TextView;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ConstraintLayout clShare;

        @NotNull
        public final ExposureLayout exposureLayout;

        @NotNull
        public final ImageView ivShare;
        public final /* synthetic */ ShareViewAdapter this$0;

        @NotNull
        public final TextView tvShareTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ShareViewAdapter shareViewAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = shareViewAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_share);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivShare = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_share_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvShareTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.cl_share);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.clShare = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.exposureLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.exposureLayout = (ExposureLayout) viewFindViewById4;
        }

        @NotNull
        public final ImageView getIvShare() {
            return this.ivShare;
        }

        @NotNull
        public final TextView getTvShareTitle() {
            return this.tvShareTitle;
        }

        @NotNull
        public final ConstraintLayout getClShare() {
            return this.clShare;
        }

        @NotNull
        public final ExposureLayout getExposureLayout() {
            return this.exposureLayout;
        }
    }

    public final void addData(@NotNull ShareResourceCode data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.add(index, data);
        notifyItemInserted(index);
    }

    public final void setData(@NotNull List<ShareResourceCode> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    public final void setOnShareItemClickListener(@NotNull Function1<? super ShareChannalEnum, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @SuppressLint({"RecyclerView"}) final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ShareResourceCode shareResourceCode = this.data.get(position);
        Integer imageResId = shareResourceCode.getImageResId();
        if (imageResId != null) {
            holder.getIvShare().setImageResource(imageResId.intValue());
        }
        String title = shareResourceCode.getTitle();
        if (title != null) {
            holder.getTvShareTitle().setText(title);
        }
        ViewExtensionsKt.setOnThrottleClickListener(holder.getClShare(), new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareViewAdapter.onBindViewHolder.3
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
                Function1<ShareChannalEnum, Unit> onItemClickListener = ShareViewAdapter.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.invoke(shareResourceCode.getType());
                }
                Logger.INSTANCE.viewClick("Page_Share", BlockEnum.SHARE_CHANNEL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(position), shareResourceCode));
            }
        });
        ExposureLayout exposureLayout = holder.getExposureLayout();
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setTimeLimit(500);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.tmall.campus.ui.widget.ShareViewAdapter$onBindViewHolder$4$1
            @Override // com.tmall.campus.p1499ui.exposure.IExposureCallback
            public void show(long duration) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(BeanUtils.INSTANCE.beanToMap(shareResourceCode));
                mutableMap.put("viewId", "tmindex" + position);
                mutableMap.put("duration", String.valueOf(duration));
                Logger.INSTANCE.customExposure("Page_Share", BlockEnum.SHARE_CHANNEL.getBlock(), "", mutableMap);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
