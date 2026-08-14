package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResp;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.l */
/* JADX INFO: compiled from: GetTokenTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12688l extends TaskApiCall<PushClient, TokenResult> {

    /* JADX INFO: renamed from: a */
    public Context f53468a;

    /* JADX INFO: renamed from: b */
    public TokenReq f53469b;

    public C12688l(String str, TokenReq tokenReq, Context context, String str2) {
        super(str, JsonUtil.createJsonString(tokenReq), str2);
        this.f53468a = context;
        this.f53469b = tokenReq;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void doExecute(PushClient pushClient, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<TokenResult> taskCompletionSource) {
        if (responseErrorCode.getErrorCode() != 0) {
            HMSLog.m57337e(HmsInstanceId.TAG, "TokenTask failed, ErrorCode: " + responseErrorCode.getErrorCode());
            ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(responseErrorCode.getErrorCode());
            if (errorEnumFromCode != ErrorEnum.ERROR_UNKNOWN) {
                taskCompletionSource.setException(errorEnumFromCode.toApiException());
            } else {
                taskCompletionSource.setException(new ApiException(new Status(responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason())));
            }
        } else {
            TokenResp tokenResp = (TokenResp) JsonUtil.jsonToEntity(str, new TokenResp());
            ErrorEnum errorEnumFromCode2 = ErrorEnum.fromCode(tokenResp.getRetCode());
            if (errorEnumFromCode2 != ErrorEnum.SUCCESS) {
                taskCompletionSource.setException(errorEnumFromCode2.toApiException());
                HMSLog.m57337e(HmsInstanceId.TAG, "TokenTask failed, StatusCode:" + errorEnumFromCode2.getExternalCode());
            } else {
                TokenResult tokenResult = new TokenResult();
                tokenResult.setToken(tokenResp.getToken());
                tokenResult.setBelongId(tokenResp.getBelongId());
                tokenResult.setRetCode(ErrorEnum.fromCode(tokenResp.getRetCode()).getExternalCode());
                taskCompletionSource.setResult(tokenResult);
                String token = tokenResp.getToken();
                if (TextUtils.isEmpty(token)) {
                    HMSLog.m57339i(HmsInstanceId.TAG, "GetTokenTask receive a empty token, please check HmsMessageService.onNewToken receive result.");
                    C12693q.m57144a(pushClient.getContext(), getUri(), responseErrorCode);
                    return;
                } else {
                    m57116a(token, this.f53469b.getSubjectId());
                    C12690n.m57117a(this.f53468a, token);
                }
            }
        }
        C12693q.m57144a(pushClient.getContext(), getUri(), responseErrorCode);
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return this.f53469b.isMultiSender() ? 50004300 : 30000000;
    }

    /* JADX INFO: renamed from: a */
    public final void m57116a(String str, String str2) {
        if (C12685i.m57107a(this.f53468a).m57111b(str2).equals(str)) {
            return;
        }
        HMSLog.m57339i(HmsInstanceId.TAG, "receive a token, refresh the local token");
        C12685i.m57107a(this.f53468a).m57112b(str2, str);
    }
}
