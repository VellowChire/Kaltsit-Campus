package com.mobile.auth;

import android.content.Context;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.model.pns_vendor_query.UploadRB;
import com.mobile.auth.gatewayauth.network.RequestState;
import com.mobile.auth.gatewayauth.network.RequestUtil;
import com.mobile.auth.gatewayauth.sdktools.upload.pns.model.PnsUploadRequest;
import com.mobile.auth.gatewayauth.sdktools.upload.pns.model.UploadMonitorDTO;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class OO00Oo0 implements com.mobile.auth.gatewayauth.O000000o {
    @Override // com.mobile.auth.gatewayauth.O000000o
    public boolean O000000o(String str) {
        try {
            if (!com.mobile.auth.gatewayauth.utils.O0000Oo.O00000Oo()) {
                ExecutorManager.getInstance().scheduleFutureDelay(new Runnable() { // from class: com.mobile.auth.OO00Oo0.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            O0Oo000.O000000o((Context) null).O00000o0();
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, 1500L);
                return true;
            }
            if (!RequestState.getInstance().checkTokenValied(1)) {
                ExecutorManager.getInstance().scheduleFutureDelay(new Runnable() { // from class: com.mobile.auth.OO00Oo0.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            O0Oo000.O000000o((Context) null).O00000o0();
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, 1500L);
                return true;
            }
            PnsUploadRequest pnsUploadRequest = new PnsUploadRequest();
            try {
                pnsUploadRequest.setUploadMonitorDTOList(JSONUtils.parseJsonArray2JsonerList(str, new JsonType<UploadMonitorDTO>() { // from class: com.mobile.auth.OO00Oo0.3
                }));
                JSONObject json = pnsUploadRequest.toJson();
                UploadRB uploadRBFromJson = UploadRB.fromJson(RequestUtil.uploadUserTrackInfoByPop(RequestState.getInstance().getKeyRespone().getSk(), json.toString()));
                O0Oo000 o0Oo000O000000o = O0Oo000.O000000o((Context) null);
                if (o0Oo000O000000o != null) {
                    o0Oo000O000000o.O000000o(uploadRBFromJson);
                }
                ExecutorManager.getInstance().scheduleFutureDelay(new Runnable() { // from class: com.mobile.auth.OO00Oo0.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            O0Oo000.O000000o((Context) null).O00000o0();
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, 1500L);
                if (uploadRBFromJson == null || uploadRBFromJson.getAlibaba_aliqin_psc_info_upload_response() == null || uploadRBFromJson.getAlibaba_aliqin_psc_info_upload_response().getResult() == null || !C5750cb.f21390k.equals(uploadRBFromJson.getAlibaba_aliqin_psc_info_upload_response().getResult().getCode())) {
                    json.put("uploadResult2_0", "failed");
                    return false;
                }
                json.put("uploadResult2_0", "success");
                return true;
            } catch (Exception e) {
                com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o(e);
                ExecutorManager.getInstance().scheduleFutureDelay(new Runnable() { // from class: com.mobile.auth.OO00Oo0.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            O0Oo000.O000000o((Context) null).O00000o0();
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, 1500L);
                return false;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }
}
