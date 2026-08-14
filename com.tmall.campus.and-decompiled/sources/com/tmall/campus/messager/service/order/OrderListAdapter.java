package com.tmall.campus.messager.service.order;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.service.api.OrderDetailStatus;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/service/order/OrderListAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/service/api/OrderResponses;", "Lcom/tmall/campus/messager/service/order/OrderListAdapter$OrderViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "OrderViewHolder", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OrderListAdapter extends BaseQuickAdapter<OrderResponses, OrderViewHolder> {
    public OrderListAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public OrderViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_order_list, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new OrderViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull OrderViewHolder holder, int position, @Nullable OrderResponses item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
    }

    /* JADX INFO: compiled from: OrderListAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/messager/service/order/OrderListAdapter$OrderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/messager/service/order/OrderListAdapter;Landroid/view/View;)V", "ivProductIcon", "Landroid/widget/ImageView;", "tvAddress", "Landroid/widget/TextView;", "tvCreateTime", "tvDeviceType", "tvOrderAmount", "tvOrderStatus", "tvPayAmount", "tvWorkMode", "bindData", "", DXDataParserVideoControlConfig.ORDER, "Lcom/tmall/campus/messager/service/api/OrderResponses;", "buildAddressText", "", "setOrdersStatus", "orderDetailStatus", "setProductIcon", "deviceType", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class OrderViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivProductIcon;
        public final /* synthetic */ OrderListAdapter this$0;

        @NotNull
        public final TextView tvAddress;

        @NotNull
        public final TextView tvCreateTime;

        @NotNull
        public final TextView tvDeviceType;

        @NotNull
        public final TextView tvOrderAmount;

        @NotNull
        public final TextView tvOrderStatus;

        @NotNull
        public final TextView tvPayAmount;

        @NotNull
        public final TextView tvWorkMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderViewHolder(@NotNull OrderListAdapter orderListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = orderListAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_create_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvCreateTime = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_order_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvOrderStatus = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_product_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivProductIcon = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_device_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvDeviceType = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.tv_work_mode);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvWorkMode = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.tv_address);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvAddress = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.tv_order_amount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.tvOrderAmount = (TextView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.tv_pay_amount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.tvPayAmount = (TextView) viewFindViewById8;
        }

        @SuppressLint({"SetTextI18n"})
        public final void bindData(@NotNull OrderResponses order) {
            Intrinsics.checkNotNullParameter(order, "order");
            this.tvCreateTime.setText(order.getIsvOrderCreateTime());
            setOrdersStatus(order.getOrderDetailStatus());
            setProductIcon(order.getWashDeviceType());
            TextView textView = this.tvDeviceType;
            StringBuilder sb = new StringBuilder();
            String washDeviceTypeDesc = order.getWashDeviceTypeDesc();
            if (washDeviceTypeDesc == null) {
                washDeviceTypeDesc = "";
            }
            sb.append(washDeviceTypeDesc);
            sb.append(' ');
            String isvResNo = order.getIsvResNo();
            sb.append(isvResNo != null ? isvResNo : "");
            textView.setText(sb.toString());
            this.tvWorkMode.setText(order.getWorkModeName());
            this.tvAddress.setText(buildAddressText(order));
            String totalAmountYuan = order.getTotalAmountYuan();
            String str = "0.00";
            if (totalAmountYuan == null) {
                totalAmountYuan = "0.00";
            }
            this.tvOrderAmount.setText(Resource.getString(R$string.yuan_unit) + totalAmountYuan);
            String actualPaymentAmountYuan = order.getActualPaymentAmountYuan();
            if (actualPaymentAmountYuan == null) {
                String totalAmountYuan2 = order.getTotalAmountYuan();
                if (totalAmountYuan2 != null) {
                    str = totalAmountYuan2;
                }
            } else {
                str = actualPaymentAmountYuan;
            }
            this.tvPayAmount.setText(Resource.getString(R$string.yuan_unit) + str);
        }

        public final void setOrdersStatus(String orderDetailStatus) {
            this.tvOrderStatus.setText(OrderDetailStatus.INSTANCE.getMsg(orderDetailStatus));
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void setProductIcon(String deviceType) {
            if (deviceType != null) {
                switch (deviceType.hashCode()) {
                    case -604705833:
                        if (deviceType.equals("BATHING_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_bathing_m);
                            break;
                        }
                        break;
                    case -212101838:
                        if (deviceType.equals("DRINKING_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_drink_m);
                            break;
                        }
                        break;
                    case 54503869:
                        if (deviceType.equals("SHOE_CLEAN_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_shoe_clean_m);
                            break;
                        }
                        break;
                    case 897991859:
                        if (deviceType.equals("HAIR_DRIER_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_hair_dry_m);
                            break;
                        }
                        break;
                    case 1084015987:
                        if (deviceType.equals("DRY_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_dry_m);
                            break;
                        }
                        break;
                    case 1282514091:
                        if (deviceType.equals("WASHING_MACHINE")) {
                            this.ivProductIcon.setImageResource(R$drawable.ic_washing_m);
                            break;
                        }
                        break;
                }
            }
        }

        public final String buildAddressText(OrderResponses order) {
            return order.getCampusAreaInfoName() + " | " + order.getBuildingName() + order.getFloorName() + order.getAddress();
        }
    }
}
