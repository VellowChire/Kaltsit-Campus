package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* JADX INFO: renamed from: com.hihonor.push.sdk.g1 */
/* JADX INFO: loaded from: classes4.dex */
public class C12394g1 extends AbstractC12391f1<Void> {
    public C12394g1(String str, IMessageEntity iMessageEntity) {
        super(str, iMessageEntity);
    }

    @Override // com.hihonor.push.sdk.AbstractC12391f1
    /* JADX INFO: renamed from: a */
    public void mo56048a(ApiException apiException, Object obj) {
        if (apiException == null) {
            apiException = HonorPushErrorEnum.ERROR_UNKNOWN.toApiException();
        }
        if (apiException.getErrorCode() == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
            this.f52673a.m56067a((Object) null);
        } else {
            apiException.getErrorCode();
            this.f52673a.m56066a((Exception) apiException);
        }
    }
}
