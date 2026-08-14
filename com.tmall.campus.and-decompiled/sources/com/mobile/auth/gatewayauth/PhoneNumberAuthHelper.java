package com.mobile.auth.gatewayauth;

import android.content.Context;
import androidx.annotation.IntRange;
import com.mobile.auth.BuildConfig;
import com.mobile.auth.gatewayauth.annotations.AuthNumber;
import com.mobile.auth.gatewayauth.manager.compat.ResultCodeProcessor;
import com.mobile.auth.gatewayauth.utils.O0000OOo;
import com.nirvana.tools.core.ExecutorManager;

/* JADX INFO: loaded from: classes5.dex */
@AuthNumber
public class PhoneNumberAuthHelper {

    @AuthNumber
    public static final int SERVICE_TYPE_AUTH = 1;

    @AuthNumber
    public static final int SERVICE_TYPE_LOGIN = 2;
    protected static volatile PhoneNumberAuthHelper mInstance;
    private PhoneNumberAuthHelperProxy mAuthProxy;
    private ResultCodeProcessor mCodeProcessorV2 = new com.mobile.auth.gatewayauth.manager.compat.O000000o();

    private PhoneNumberAuthHelper(Context context) {
        this.mAuthProxy = PhoneNumberAuthHelperProxy.getInstance(context, null);
    }

    public static /* synthetic */ PhoneNumberAuthHelperProxy access$000(PhoneNumberAuthHelper phoneNumberAuthHelper) {
        try {
            return phoneNumberAuthHelper.mAuthProxy;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    @AuthNumber
    public static PhoneNumberAuthHelper getInstance(Context context) {
        try {
            if (mInstance == null && context != null) {
                synchronized (PhoneNumberAuthHelper.class) {
                    try {
                        if (mInstance == null) {
                            mInstance = new PhoneNumberAuthHelper(context);
                        }
                    } finally {
                    }
                }
            }
            return mInstance;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    @AuthNumber
    public static String getVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @AuthNumber
    public void accelerateVerify(int i, PreLoginResultListener preLoginResultListener) {
        try {
            this.mAuthProxy.accelerateVerify(i, preLoginResultListener);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public void checkEnvAvailable(@IntRange(from = 1, m29to = 2) int i, TokenResultListener tokenResultListener) {
        try {
            this.mAuthProxy.checkEnvAvailable(i, tokenResultListener);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    @Deprecated
    public boolean checkEnvAvailable() {
        try {
            return this.mAuthProxy.checkEnvAvailable();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    @AuthNumber
    public void clearPreInfo() {
        try {
            this.mAuthProxy.clearPreInfo();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public String getCurrentCarrierName() {
        try {
            return this.mAuthProxy.getCurrentCarrierName();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    @AuthNumber
    public void getLoginMaskPhone(final int i, final OnLoginPhoneListener onLoginPhoneListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelper.1
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        String strO0000Oo = PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).O00000Oo().O0000Oo();
                        PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).getLoginMaskPhone(i, PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).O000000o().O00000o0(), onLoginPhoneListener, true, true, strO0000Oo);
                    } catch (Throwable th) {
                        ExceptionProcessor.processException(th);
                    }
                }
            });
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public void getLoginMaskPhone(final int i, final String str, final OnLoginPhoneListener onLoginPhoneListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelper.2
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        String strO0000Oo = PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).O00000Oo().O0000Oo();
                        String strO00000Oo = PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).O000000o().O00000Oo(PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).O00000o0());
                        if ("unknown".equals(strO00000Oo)) {
                            strO00000Oo = Constant.VENDOR_CUXZ.equals(str) ? Constant.VENDOR_CUCC : str;
                        }
                        PhoneNumberAuthHelper.access$000(PhoneNumberAuthHelper.this).getLoginMaskPhoneWhenUserControllVendorKey(i, strO00000Oo, onLoginPhoneListener, true, true, strO0000Oo);
                    } catch (Throwable th) {
                        ExceptionProcessor.processException(th);
                    }
                }
            });
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public void getLoginToken(int i, TokenResultListener tokenResultListener) {
        try {
            this.mAuthProxy.O000000o(i, tokenResultListener, this.mCodeProcessorV2);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public PnsReporter getReporter() {
        try {
            return this.mAuthProxy.getReporter();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    @AuthNumber
    public void getVerifyToken(int i, TokenResultListener tokenResultListener) {
        try {
            this.mAuthProxy.getVerifyToken(i, tokenResultListener);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public boolean isNeedUpdateMaskPhone() {
        try {
            return this.mAuthProxy.O00000o();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    @AuthNumber
    public void prohibitUseUtdid() {
        try {
            this.mAuthProxy.prohibitUseUtdid();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @AuthNumber
    public void setAuthSDKInfo(String str) {
        try {
            this.mAuthProxy.setAuthSDKInfo(str);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
