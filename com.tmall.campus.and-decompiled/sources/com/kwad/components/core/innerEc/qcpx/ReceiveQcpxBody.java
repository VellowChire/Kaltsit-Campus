package com.kwad.components.core.innerEc.qcpx;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdCouponReceiveParam;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class ReceiveQcpxBody extends AdCouponReceiveParam {
    public long creativeId;
    public String flowTag = "universeClosure";
    public long llsid;

    public static ReceiveQcpxBody newInstance(AdTemplate adTemplate) {
        AdCouponReceiveParam adCouponReceiveParam;
        if (adTemplate == null || (adCouponReceiveParam = C15136e.m69168eO(adTemplate).adCouponReceiveParam) == null) {
            return null;
        }
        ReceiveQcpxBody receiveQcpxBody = new ReceiveQcpxBody();
        receiveQcpxBody.receiveToast = adCouponReceiveParam.receiveToast;
        receiveQcpxBody.receiveFailToast = adCouponReceiveParam.receiveFailToast;
        receiveQcpxBody.sign = adCouponReceiveParam.sign;
        String str = adCouponReceiveParam.ext;
        receiveQcpxBody.ext = str;
        if (str == null) {
            receiveQcpxBody.ext = "";
        }
        receiveQcpxBody.flowType = adCouponReceiveParam.flowType;
        receiveQcpxBody.llsid = C15136e.m69165eL(adTemplate);
        receiveQcpxBody.creativeId = C15136e.m69178eY(adTemplate);
        return receiveQcpxBody;
    }
}
