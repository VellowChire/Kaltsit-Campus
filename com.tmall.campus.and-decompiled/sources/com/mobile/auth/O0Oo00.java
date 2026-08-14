package com.mobile.auth;

import android.content.Context;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager;
import com.mobile.auth.gatewayauth.model.psc_sdk_config.ConfigRB;
import com.mobile.auth.gatewayauth.network.RequestState;
import com.mobile.auth.gatewayauth.network.RequestUtil;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.mobile.auth.gatewayauth.utils.EncryptUtils;
import com.nirvana.tools.requestqueue.TimeoutCallable;

/* JADX INFO: loaded from: classes5.dex */
public class O0Oo00 implements TimeoutCallable<OO0000> {
    private Context O000000o;
    private O0Oo000 O00000Oo;
    private VendorSdkInfoManager O00000o0;

    public O0Oo00(Context context, VendorSdkInfoManager vendorSdkInfoManager, O0Oo000 o0Oo000) {
        this.O000000o = context;
        this.O00000Oo = o0Oo000;
        this.O00000o0 = vendorSdkInfoManager;
    }

    public OO0000 O000000o() {
        try {
            return new OO0000(true);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public OO0000 O00000Oo() throws Exception {
        try {
            if (!RequestState.getInstance().checkTokenValied(1)) {
                this.O00000Oo.O00000o("request expiration date out");
                return new OO0000(false);
            }
            try {
                EncryptUtils.generateAesKey();
                String sDKConfigByPop = RequestUtil.getSDKConfigByPop(RequestState.getInstance().getKeyRespone().getSk(), EncryptUtils.noEncryptTinfo(this.O000000o, this.O00000o0.O00000Oo(), com.mobile.auth.gatewayauth.utils.O00000Oo.O00000Oo(this.O000000o)));
                this.O00000Oo.O000000o("getSdkConfig Ret:", sDKConfigByPop);
                ConfigRB configRBFromJson = ConfigRB.fromJson(sDKConfigByPop);
                if (configRBFromJson != null) {
                    if (configRBFromJson.getResponse() == null || configRBFromJson.getResponse().getResult() == null) {
                        if (configRBFromJson.getErrorResponse() != null) {
                            if (configRBFromJson.getErrorResponse().getCode() == 22) {
                                UTSharedPreferencesHelper.saveSDKConfigCloseFlag(this.O000000o, true);
                            } else if (configRBFromJson.getErrorResponse().getCode() == 7) {
                                UTSharedPreferencesHelper.saveSDKConfigLimitFlag(this.O000000o, com.mobile.auth.gatewayauth.utils.O000000o.O000000o());
                            }
                        }
                    } else if (configRBFromJson.getResponse().getResult().getModel() != null && C5750cb.f21390k.equals(configRBFromJson.getResponse().getResult().getCode())) {
                        return new OO0000(false, configRBFromJson.getResponse().getResult().getModel());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new OO0000(false);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ Object call() throws Exception {
        try {
            return O00000Oo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    @Override // com.nirvana.tools.requestqueue.TimeoutCallable
    public /* synthetic */ OO0000 onTimeout() {
        try {
            return O000000o();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
