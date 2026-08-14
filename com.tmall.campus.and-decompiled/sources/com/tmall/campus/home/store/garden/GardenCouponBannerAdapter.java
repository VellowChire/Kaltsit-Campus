package com.tmall.campus.home.store.garden;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.p1499ui.util.BannerUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: GardenCouponBannerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014\u0015B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J \u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenCouponBannerAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "()V", "bindData", "", "itemView", "Landroid/view/View;", "item", "viewType", "", "position", "getItemCount", "getItemView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "getRealCount", "getRealPosition", "Companion", "ViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class GardenCouponBannerAdapter extends BaseRecyclerAdapter<StoreOperateResourceCode.CouponCenterInfo> {
    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealCount() {
        return getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() > 1 ? getData().size() + 2 : getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealPosition(int position) {
        return BannerUtil.INSTANCE.getRealPosition(true, position, getData().size());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewHolder viewHolder = new ViewHolder(this, context);
        viewHolder.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return viewHolder;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @NotNull StoreOperateResourceCode.CouponCenterInfo item, int viewType, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        ViewHolder viewHolder = itemView instanceof ViewHolder ? (ViewHolder) itemView : null;
        if (viewHolder != null) {
            viewHolder.setData(item);
        }
    }

    /* JADX INFO: compiled from: GardenCouponBannerAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenCouponBannerAdapter$ViewHolder;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Lcom/tmall/campus/home/store/garden/GardenCouponBannerAdapter;Landroid/content/Context;)V", "setData", "", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends LinearLayout {
        public final /* synthetic */ GardenCouponBannerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull GardenCouponBannerAdapter gardenCouponBannerAdapter, Context context) {
            super(context, null, 0);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = gardenCouponBannerAdapter;
        }

        public final void setData(@NotNull StoreOperateResourceCode.CouponCenterInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            removeAllViews();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GardenCouponItemView gardenCouponItemView = new GardenCouponItemView(context, null, 0, 6, null);
            gardenCouponItemView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            gardenCouponItemView.setData(data);
            addView(gardenCouponItemView);
        }
    }
}
