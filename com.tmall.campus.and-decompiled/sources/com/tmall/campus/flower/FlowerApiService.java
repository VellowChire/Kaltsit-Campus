package com.tmall.campus.flower;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1499ui.bean.SendFlowerStatus;
import com.tmall.campus.user.biz.FlowerInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'JA\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\fH'¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerApiService;", "", "getFlowers", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/user/biz/FlowerInfo;", "sendFlowers", "Lcom/tmall/campus/ui/bean/SendFlowerStatus;", "bizType", "", "bizId", "idempotentId", "vote", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/apicenter/APICall;", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface FlowerApiService {
    @API(value = "mtop.tmall.campus.member.point.get", version = "1.0")
    @Nullable
    APICall<FlowerInfo> getFlowers();

    @API(value = "mtop.tmall.campus.content.point.give", version = "1.0")
    @Nullable
    APICall<SendFlowerStatus> sendFlowers(@Field("bizType") @NotNull String bizType, @Field("bizId") @NotNull String bizId, @Field("idempotentId") @NotNull String idempotentId, @Field("amount") @Nullable Integer vote);
}
