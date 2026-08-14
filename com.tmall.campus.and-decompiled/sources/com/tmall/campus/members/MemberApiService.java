package com.tmall.campus.members;

import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.members.code.MemberInfo;
import com.tmall.campus.members.orderstatus.MemberCodePollInfo;
import com.tmall.campus.members.orderstatus.OrderInfo;
import com.tmall.campus.members.orderstatus.PromotionInfo;
import com.tmall.campus.members.orderstatus.RecheckStateInfo;
import com.tmall.campus.members.paymethod.PayMethodListInfo;
import com.tmall.campus.members.quickpay.PayAbilityInfo;
import com.tmall.campus.members.unionpay.SignInfo;
import com.tmall.campus.members.unionpay.SignResultInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00032\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0003H'J\u0012\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0003H'J*\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00032\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0006H'J\u001e\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00032\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0006H'J\u001e\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00032\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0006H'J\u0012\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0003H'J*\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00032\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0006H'J*\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0006H'J\u001e\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00032\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u0006H'¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/members/MemberApiService;", "", "getMemberCode", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/members/code/MemberInfo;", "channel", "", "getOrderInfo", "Lcom/tmall/campus/members/orderstatus/OrderInfo;", "paymentOrderId", "getPayAbility", "Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "getPayMethodList", "Lcom/tmall/campus/members/paymethod/PayMethodListInfo;", "getPromotion", "Lcom/tmall/campus/members/orderstatus/PromotionInfo;", "id", "type", "getSignStatus", "Lcom/tmall/campus/members/unionpay/SignResultInfo;", "contractNo", "pollMemberCode", "Lcom/tmall/campus/members/orderstatus/MemberCodePollInfo;", "memberCode", "queryPaidMemberInfo", "Lcom/tmall/campus/members/StoreMemberInfo;", "recheckOrder", "Lcom/tmall/campus/members/orderstatus/RecheckStateInfo;", MUSConstants.PASSWORD, "selectPayMethod", "submitSign", "Lcom/tmall/campus/members/unionpay/SignInfo;", "signChannel", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface MemberApiService {
    @API(value = "mtop.tmall.campus.member.membercode.get", version = "1.0")
    @Nullable
    APICall<MemberInfo> getMemberCode(@Field("channel") @NotNull String channel);

    @API(value = "mtop.tmall.campus.cashier.payment.order.info", version = "1.0")
    @Nullable
    APICall<OrderInfo> getOrderInfo(@Field("paymentOrderId") @Nullable String paymentOrderId);

    @API(value = "mtop.tmall.campus.cashier.pay.ability.get", version = "1.0")
    @Nullable
    APICall<PayAbilityInfo> getPayAbility();

    @API(value = "mtop.tmall.campus.cashier.pay.method.get", version = "1.0")
    @Nullable
    APICall<PayMethodListInfo> getPayMethodList();

    @API(value = "mtop.tmall.campus.cashier.pay.method.promotion.get", version = "1.0")
    @Nullable
    APICall<PromotionInfo> getPromotion(@Field("id") @Nullable String id, @Field("type") @Nullable String type);

    @API(value = "mtop.tmall.campus.cashier.user.sign.getstatus", version = "1.0")
    @Nullable
    APICall<SignResultInfo> getSignStatus(@Field("contractNo") @Nullable String contractNo);

    @API(value = "mtop.tmall.campus.cashier.membercode.poll", version = "1.0")
    @Nullable
    APICall<MemberCodePollInfo> pollMemberCode(@Field("memberCode") @Nullable String memberCode);

    @API(value = "mtop.tmall.campus.guide.store.member.info.query", version = "1.0")
    @Nullable
    APICall<StoreMemberInfo> queryPaidMemberInfo();

    @API(value = "mtop.tmall.campus.cashier.payment.order.recheck", version = "1.0")
    @Nullable
    APICall<RecheckStateInfo> recheckOrder(@Field("paymentOrderId") @Nullable String paymentOrderId, @Field(MUSConstants.PASSWORD) @Nullable String password);

    @API(value = "mtop.tmall.campus.cashier.pay.method.select", version = "1.0")
    @Nullable
    APICall<String> selectPayMethod(@Field("id") @Nullable String id, @Field("type") @Nullable String type);

    @API(value = "mtop.tmall.campus.cashier.user.sign.submit", version = "1.0")
    @Nullable
    APICall<SignInfo> submitSign(@Field("signChannel") @Nullable String signChannel);
}
