package com.tmall.campus.messager.service.api;

import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.messager.chat.bean.OrderListRequestInfo;
import com.tmall.campus.messager.service.api.CustomerServiceApiService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceApiRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u000bJ*\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/CustomerServiceApiRepository;", "", "()V", "customerServiceApiService", "Lcom/tmall/campus/messager/service/api/CustomerServiceApiService;", "kotlin.jvm.PlatformType", "getCustomerServiceInfo", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;", "outShopId", "", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrderList", "Lcom/tmall/campus/messager/service/api/OrderListInfo;", "pageNum", "", "bizId", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CustomerServiceApiRepository {

    @NotNull
    public static final CustomerServiceApiRepository INSTANCE = new CustomerServiceApiRepository();
    public static CustomerServiceApiService customerServiceApiService = (CustomerServiceApiService) APICenter.get().create(CustomerServiceApiService.class);

    @Nullable
    public final Object getCustomerServiceInfo(@Nullable Long l, @NotNull Continuation<? super BaseResponse<CustomerServiceInfo>> continuation) {
        APICall<CustomerServiceInfo> customerServiceInfo = customerServiceApiService.getCustomerServiceInfo(l, "TMXY_CONTENT_KF");
        if (customerServiceInfo == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(customerServiceInfo, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getOrderList(int i, @Nullable String str, @NotNull Continuation<? super BaseResponse<OrderListInfo>> continuation) {
        String jSONString = JSON.toJSONString(new OrderListRequestInfo(Boxing.boxInt(i), LocalDateTime.now().minusDays(3L).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), str, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null));
        CustomerServiceApiService customerServiceApiService2 = customerServiceApiService;
        Intrinsics.checkNotNullExpressionValue(customerServiceApiService2, "customerServiceApiService");
        Intrinsics.checkNotNull(jSONString);
        APICall orderList$default = CustomerServiceApiService.DefaultImpls.getOrderList$default(customerServiceApiService2, jSONString, null, 2, null);
        if (orderList$default == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(orderList$default, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }
}
