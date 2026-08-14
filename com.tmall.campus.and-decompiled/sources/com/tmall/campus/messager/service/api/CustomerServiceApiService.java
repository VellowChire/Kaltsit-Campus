package com.tmall.campus.messager.service.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\bH'¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00032\b\b\u0001\u0010\f\u001a\u00020\b2\b\b\u0003\u0010\r\u001a\u00020\bH'¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/CustomerServiceApiService;", "", "getCustomerServiceInfo", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;", "outShopId", "", "bizType", "", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "getOrderList", "Lcom/tmall/campus/messager/service/api/OrderListInfo;", "requestJson", "requestType", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface CustomerServiceApiService {
    @API(value = "mtop.tmall.campus.content.applet.customer.service.info", version = "1.0")
    @Nullable
    APICall<CustomerServiceInfo> getCustomerServiceInfo(@Field("outShopId") @Nullable Long outShopId, @Field("bizType") @NotNull String bizType);

    @API(value = "mtop.tmall.campus.share.applet.general.user.order.list", version = "1.0")
    @Nullable
    APICall<OrderListInfo> getOrderList(@Field("requestJson") @NotNull String requestJson, @Field("requestType") @NotNull String requestType);

    /* JADX INFO: compiled from: CustomerServiceApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall getOrderList$default(CustomerServiceApiService customerServiceApiService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrderList");
            }
            if ((i & 2) != 0) {
                str2 = "USER_ORDER_LIST";
            }
            return customerServiceApiService.getOrderList(str, str2);
        }
    }
}
