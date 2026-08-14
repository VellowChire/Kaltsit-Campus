package com.ali.user.open.ucc.biz;

import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.broadcast.LoginAction;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccService;
import com.ali.user.open.ucc.data.DataRepository;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.Utils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class UccUnbindPresenter {
    private static volatile UccUnbindPresenter instance;
    public String PASSPORT_PREFERENCE = "passport_preference";

    public static UccUnbindPresenter getInstance() {
        if (instance == null) {
            synchronized (UccUnbindPresenter.class) {
                try {
                    if (instance == null) {
                        instance = new UccUnbindPresenter();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendUnBindBroadcast(String str) {
        HashMap map = new HashMap();
        map.put("tlsite", str);
        CommonUtils.sendBroadcast(LoginAction.NOTIFY_SNS_UNBIND, map);
    }

    public void doUnbind(final UccParams uccParams, final String str, final UccCallback uccCallback) {
        DataRepository.unbind(uccParams, new RpcRequestCallbackWithCode() { // from class: com.ali.user.open.ucc.biz.UccUnbindPresenter.1
            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSuccess(RpcResponse rpcResponse) {
                rpcResultlHit(rpcResponse.code + "");
                if (TextUtils.equals("SUCCESS", rpcResponse.actionType)) {
                    ((UccService) AliMemberSDK.getService(UccService.class)).logout(KernelContext.getApplicationContext(), str);
                    try {
                        if ("weibo".equals(str)) {
                            UccUnbindPresenter.this.sendUnBindBroadcast("sina");
                            KernelContext.getApplicationContext().getSharedPreferences(UccUnbindPresenter.this.PASSPORT_PREFERENCE, 0).edit().putString("sina_sns_info", "").apply();
                        } else {
                            UccUnbindPresenter.this.sendUnBindBroadcast(str);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (uccCallback != null) {
                        uccCallback.onSuccess(str, new HashMap());
                        return;
                    }
                    return;
                }
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, Utils.buidErrorCode(rpcResponse, 1009), Utils.buidErrorMessage(rpcResponse, "解绑失败"));
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onSystemError(String str2, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1009);
                rpcResultlHit(iBuidErrorCode + "");
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "解绑失败"));
                }
            }

            @Override // com.ali.user.open.core.model.RpcRequestCallbackWithCode
            public void onError(String str2, RpcResponse rpcResponse) {
                int iBuidErrorCode = Utils.buidErrorCode(rpcResponse, 1009);
                rpcResultlHit(iBuidErrorCode + "");
                UccCallback uccCallback2 = uccCallback;
                if (uccCallback2 != null) {
                    uccCallback2.onFail(str, iBuidErrorCode, Utils.buidErrorMessage(rpcResponse, "解绑失败"));
                }
            }

            private void rpcResultlHit(String str2) {
                HashMap map = new HashMap();
                map.put("code", str2);
                UTHitUtils.send(UTHitConstants.PageUccUnBind, "UccUnbind_Invoke_Result", uccParams, map);
            }
        });
    }
}
