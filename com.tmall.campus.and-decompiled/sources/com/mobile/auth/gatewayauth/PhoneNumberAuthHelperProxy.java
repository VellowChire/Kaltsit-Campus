package com.mobile.auth.gatewayauth;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.mobile.auth.O0Oo000;
import com.mobile.auth.OO00O0o;
import com.mobile.auth.gatewayauth.annotations.AuthNumber;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.manager.O00000o;
import com.mobile.auth.gatewayauth.manager.O0000O0o;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.manager.SystemManager;
import com.mobile.auth.gatewayauth.manager.TokenMaskManager;
import com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager;
import com.mobile.auth.gatewayauth.manager.base.CacheKey;
import com.mobile.auth.gatewayauth.manager.compat.ResultCodeProcessor;
import com.mobile.auth.gatewayauth.model.ConfigRule;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.mobile.auth.gatewayauth.model.TokenRet;
import com.mobile.auth.gatewayauth.model.UStruct;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import com.mobile.auth.gatewayauth.network.DispatchInfoRespone;
import com.mobile.auth.gatewayauth.network.PrivateKeyRespone;
import com.mobile.auth.gatewayauth.network.PrivateRespone;
import com.mobile.auth.gatewayauth.network.RequestState;
import com.mobile.auth.gatewayauth.network.RequestUtil;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.mobile.auth.gatewayauth.utils.EncryptUtils;
import com.mobile.auth.gatewayauth.utils.O00000o0;
import com.mobile.auth.gatewayauth.utils.O0000OOo;
import com.mobile.auth.gatewayauth.utils.security.PackageUtils;
import com.nirvana.tools.core.ComponentSdkCore;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import com.nirvana.tools.logger.UaidTracker;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class PhoneNumberAuthHelperProxy {
    protected static volatile PhoneNumberAuthHelperProxy O000000o = null;

    @AuthNumber
    public static final int SERVICE_TYPE_AUTH = 1;

    @AuthNumber
    public static final int SERVICE_TYPE_LOGIN = 2;
    private TokenResultListener O00000Oo;
    private com.mobile.auth.gatewayauth.manager.O00000Oo O00000o;
    private SystemManager O00000o0;
    private VendorSdkInfoManager O00000oO;
    private TokenMaskManager O00000oo;
    private O00000o O0000O0o;
    private O0000O0o O0000OOo;
    private O0Oo000 O0000Oo;
    private Future<?> O0000Oo0;
    private String O0000OoO;
    private final ResultCodeProcessor O0000Ooo = new com.mobile.auth.gatewayauth.manager.compat.O000000o();
    private volatile String O0000o00;

    private PhoneNumberAuthHelperProxy(Context context, TokenResultListener tokenResultListener) {
        this.O00000Oo = tokenResultListener;
        ComponentSdkCore.register(context.getApplicationContext());
        O000000o(context.getApplicationContext());
    }

    public static /* synthetic */ SystemManager O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O00000o0;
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

    private void O000000o(Context context) {
        try {
            O00000o o00000o = new O00000o(context);
            this.O0000O0o = o00000o;
            O0Oo000 o0Oo000O000000o = o00000o.O000000o();
            this.O0000Oo = o0Oo000O000000o;
            SystemManager systemManager = new SystemManager(context, o0Oo000O000000o);
            this.O00000o0 = systemManager;
            VendorSdkInfoManager vendorSdkInfoManager = new VendorSdkInfoManager(this.O0000O0o, systemManager);
            this.O00000oO = vendorSdkInfoManager;
            this.O00000o = new com.mobile.auth.gatewayauth.manager.O00000Oo(context, vendorSdkInfoManager, this.O0000O0o);
            O0000O0o o0000O0o = new O0000O0o(this.O00000o0, this.O0000O0o);
            this.O0000OOo = o0000O0o;
            this.O0000O0o.O000000o(o0000O0o);
            this.O00000oo = new TokenMaskManager(this.O00000o, this.O00000o0, this.O0000O0o, this.O0000OOo, this.O00000oO);
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).getSimCacheKey(false, null);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            if (O00000o0(this.O00000o0.O00000oO())) {
                this.O0000Oo0 = O0000O0o();
            }
            O00000oO();
            UaidTracker.getInstance().setKey(EncryptUtils.getSecret5().substring(4, 10) + EncryptUtils.getSecret6().substring(1, 7), EncryptUtils.getSecret5().substring(15) + EncryptUtils.getSecret6().substring(38, 54), EncryptUtils.getSecret6().substring(70, 76) + EncryptUtils.getSecret6().substring(86, 92));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, int i, ResultCodeProcessor resultCodeProcessor, boolean z, TokenResultListener tokenResultListener) {
        try {
            phoneNumberAuthHelperProxy.justGetToken(i, resultCodeProcessor, z, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, PreLoginResultListener preLoginResultListener) {
        try {
            phoneNumberAuthHelperProxy.justPreVerify(j, preLoginResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, PreLoginResultListener preLoginResultListener, ResultCodeProcessor resultCodeProcessor, boolean z, boolean z2) {
        try {
            phoneNumberAuthHelperProxy.justPreLogin(j, preLoginResultListener, resultCodeProcessor, z, z2);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, long j, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor) {
        try {
            phoneNumberAuthHelperProxy.justGetLoginToken(j, tokenResultListener, resultCodeProcessor);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, Context context) {
        try {
            phoneNumberAuthHelperProxy.O00000o(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            phoneNumberAuthHelperProxy.O000000o(str, str2, str3, str4, tokenResultListener, resultCodeProcessor, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, boolean z2, String str, String str2, MonitorStruct monitorStruct, TokenResultListener tokenResultListener) {
        try {
            phoneNumberAuthHelperProxy.O000000o(z, z2, str, str2, monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O000000o(String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            this.O0000O0o.O0000OOo();
            if (monitorStruct.getAction().equals(this.O00000o0.O00000o(str4))) {
                O000000o(false, false, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            } else {
                O000000o(false, true, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O000000o(final String str, final boolean z, final MonitorStruct monitorStruct, final boolean z2) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.33
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (monitorStruct != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            monitorStruct.setSuccess(z);
                            monitorStruct.setEndTime(jCurrentTimeMillis);
                            if (!z) {
                                monitorStruct.setFailRet(str);
                            }
                            PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O000000o(PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O000000o(monitorStruct), monitorStruct.getUrgency());
                        }
                        if (z2) {
                            PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O000000o();
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O000000o(final boolean z, final String str, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.32
                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                public void onException(Throwable th) {
                    try {
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("TokenResultListener callback exception!", ExecutorManager.getErrorInfoFromException(th));
                    } catch (Throwable th2) {
                        try {
                            ExceptionProcessor.processException(th2);
                        } catch (Throwable th3) {
                            ExceptionProcessor.processException(th3);
                        }
                    }
                }

                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                public void safeRun() {
                    try {
                        if (z) {
                            tokenResultListener.onTokenSuccess(str);
                        } else {
                            tokenResultListener.onTokenFailed(str);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O000000o(boolean z, boolean z2, String str, String str2, MonitorStruct monitorStruct, TokenResultListener tokenResultListener) {
        if (tokenResultListener != null) {
            try {
                O000000o(z, str2, tokenResultListener);
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return;
                }
            }
        }
        if (monitorStruct != null && !Constant.ACTION_SDK_LIFE_BODY_VERIFY.equals(monitorStruct.getAction())) {
            O000000o(str, z, monitorStruct, z2);
        }
    }

    public static /* synthetic */ boolean O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str2, MonitorStruct monitorStruct, String str3) {
        try {
            return phoneNumberAuthHelperProxy.O000000o(z, str, tokenResultListener, resultCodeProcessor, str2, monitorStruct, str3);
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

    public static /* synthetic */ boolean O000000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, boolean z, String str, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2, TokenResultListener tokenResultListener, String str3) {
        try {
            return phoneNumberAuthHelperProxy.O000000o(z, str, resultCodeProcessor, monitorStruct, str2, tokenResultListener, str3);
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

    private boolean O000000o(final String str, String str2, final String str3) {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = (str3 == null || str3.equals(str2)) ? false : true;
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            final boolean z2 = z;
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.35
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O000000o(PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O000000o(str3, Constant.ACTION_SDK_CROSS_CARRIER_CHANGE, UStruct.newUStruct().isCarrierChanged(String.valueOf(z2)).requestId(PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O00000oO()).sessionId(str).startTime(jCurrentTimeMillis).endTime(jCurrentTimeMillis2).build(), ""), 2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            return z;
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

    private boolean O000000o(boolean z, String str, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str2, MonitorStruct monitorStruct, String str3) {
        try {
            this.O0000O0o.O0000OOo();
            if (!TextUtils.isEmpty(str2)) {
                O000000o(str2, str, monitorStruct, resultCodeProcessor, tokenResultListener);
                return true;
            }
            this.O0000Oo.O00000o("GetLoginToken from cache is null!");
            if (z) {
                monitorStruct.setAuthSdkCode(Constant.CODE_ERROR_UNKNOWN_FAIL);
                O000000o(false, true, Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常"), str, monitorStruct, tokenResultListener, resultCodeProcessor, str3);
            }
            return false;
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

    private boolean O000000o(boolean z, String str, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str2, TokenResultListener tokenResultListener, String str3) {
        try {
            this.O0000O0o.O0000Oo0();
            if (!TextUtils.isEmpty(str2)) {
                O000000o(str2, str, monitorStruct, resultCodeProcessor, tokenResultListener);
                return true;
            }
            this.O0000Oo.O00000o("GetVerifyToken from cache is null!");
            if (z) {
                O000000o(false, true, Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, "未知异常"), str, monitorStruct, tokenResultListener, resultCodeProcessor, str3);
            }
            return false;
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

    public static /* synthetic */ com.mobile.auth.gatewayauth.manager.O00000Oo O00000Oo(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O00000o;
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

    public static /* synthetic */ void O00000Oo(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy, String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            phoneNumberAuthHelperProxy.O00000Oo(str, str2, str3, str4, tokenResultListener, resultCodeProcessor, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O00000Oo(String str, String str2, String str3, String str4, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, MonitorStruct monitorStruct, String str5) {
        try {
            this.O0000O0o.O0000Oo0();
            if (monitorStruct.getAction().equals(this.O00000o0.O00000oO(str4))) {
                O000000o(false, false, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            } else {
                O000000o(false, true, str, str2, str3, str4, monitorStruct, tokenResultListener, resultCodeProcessor, str5);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private boolean O00000Oo(final Context context) {
        try {
            String authSDKPrivateKey = UTSharedPreferencesHelper.readAuthSDKPrivateKey(context);
            if (TextUtils.isEmpty(authSDKPrivateKey)) {
                this.O0000Oo.O000000o("local pritekey is empty");
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.12
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
                return false;
            }
            try {
                PrivateKeyRespone privateKeyRespone = (PrivateKeyRespone) JSONUtils.fromJson(new JSONObject(new String(com.mobile.auth.gatewayauth.utils.security.O000000o.O000000o(authSDKPrivateKey))), (JsonType) new JsonType<PrivateKeyRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.23
                }, (List<Field>) null);
                if (privateKeyRespone == null) {
                    this.O0000Oo.O000000o("parse local privatekey is empty");
                    RequestState.getInstance().setUseRequest(true);
                    ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.34
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, context);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    });
                    return false;
                }
                RequestState.getInstance().setKeyRespone(privateKeyRespone);
                if (RequestState.getInstance().checkTokenValied(30)) {
                    return true;
                }
                this.O0000Oo.O000000o("local privatekey expired not enough");
                long expiredTime = privateKeyRespone.getExpiredTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.36
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
                if (expiredTime - jCurrentTimeMillis > 0) {
                    return true;
                }
                this.O0000Oo.O000000o("local privatekey has expired");
                return false;
            } catch (JSONException e) {
                e.printStackTrace();
                this.O0000Oo.O000000o("parse local privatekey error");
                RequestState.getInstance().setUseRequest(true);
                ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.37
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, context);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                });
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

    public static /* synthetic */ VendorSdkInfoManager O00000o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O00000oO;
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

    private void O00000o(Context context) {
        try {
            OO00O0o privateKey = RequestUtil.getPrivateKey(context, this.O00000oO.O00000Oo(), this.O0000O0o.O0000Oo());
            if (!privateKey.O00000Oo() || TextUtils.isEmpty(privateKey.O000000o())) {
                return;
            }
            try {
                PrivateRespone privateRespone = (PrivateRespone) JSONUtils.fromJson(new JSONObject(privateKey.O000000o()), (JsonType) new JsonType<PrivateRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.39
                }, (List<Field>) null);
                if (C5750cb.f21390k.equals(privateRespone.getCode())) {
                    PrivateKeyRespone data = privateRespone.getData();
                    if (data.getExpiredTime() <= System.currentTimeMillis()) {
                        return;
                    }
                    UTSharedPreferencesHelper.saveAuthSDKPrivateKey(context, com.mobile.auth.gatewayauth.utils.security.O000000o.O000000o(data.toJson().toString().getBytes()));
                    RequestState.getInstance().setKeyRespone(data);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000o0(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            phoneNumberAuthHelperProxy.O00000oo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private boolean O00000o0(Context context) {
        try {
            String authSDKPrivateKey = UTSharedPreferencesHelper.readAuthSDKPrivateKey(context);
            if (!TextUtils.isEmpty(authSDKPrivateKey)) {
                try {
                    PrivateKeyRespone privateKeyRespone = (PrivateKeyRespone) JSONUtils.fromJson(new JSONObject(new String(com.mobile.auth.gatewayauth.utils.security.O000000o.O000000o(authSDKPrivateKey))), (JsonType) new JsonType<PrivateKeyRespone>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.38
                    }, (List<Field>) null);
                    if (privateKeyRespone == null) {
                        return false;
                    }
                    RequestState.getInstance().setKeyRespone(privateKeyRespone);
                    return RequestState.getInstance().checkTokenValied(0);
                } catch (JSONException e) {
                    e.printStackTrace();
                    this.O0000Oo.O000000o("parse local privatekey error");
                }
            }
            return false;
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

    public static /* synthetic */ O00000o O00000oO(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O0000O0o;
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

    private static boolean O00000oO() {
        try {
            int i = UaidTracker.$r8$clinit;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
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

    public static /* synthetic */ ResultCodeProcessor O00000oo(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O0000Ooo;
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

    private void O00000oo() {
        try {
            if (TextUtils.isEmpty(this.O00000oO.O00000Oo()) || O00000o0.O000000o().O00000o()) {
                return;
            }
            O00000o0.O000000o().O00000oo(true);
            MonitorStruct monitorStruct = new MonitorStruct();
            long jCurrentTimeMillis = System.currentTimeMillis();
            monitorStruct.setStartTime(jCurrentTimeMillis);
            monitorStruct.setAction(Constant.ACTION_SDK_VENDOTLIST_DISPATCH);
            DispatchInfoRespone dispatchInfoResponeQueryDispatchInfo = RequestUtil.queryDispatchInfo(this.O00000o0.O00000oO(), this.O00000oO.O00000Oo(), this.O0000O0o.O0000Oo(), "1", 1000);
            monitorStruct.setRequestId(this.O0000O0o.O00000oO());
            monitorStruct.setSessionId(this.O0000O0o.O00000o0());
            monitorStruct.setUrgency(1);
            if (dispatchInfoResponeQueryDispatchInfo == null || !dispatchInfoResponeQueryDispatchInfo.isSuccess() || dispatchInfoResponeQueryDispatchInfo.getData() == null || dispatchInfoResponeQueryDispatchInfo.getItems() == null || dispatchInfoResponeQueryDispatchInfo.getItems().size() <= 0) {
                monitorStruct.setSuccess(false);
                O00000o0.O000000o().O000000o(true);
                O00000o0.O000000o().O00000Oo(false);
            } else {
                monitorStruct.setSuccess(true);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("data", dispatchInfoResponeQueryDispatchInfo.getData());
                    jSONObject.put("requestid", dispatchInfoResponeQueryDispatchInfo.getRequestId());
                    jSONObject.put("time", System.currentTimeMillis());
                    UTSharedPreferencesHelper.saveDispatch(this.O00000o0.O00000oO(), this.O00000oO.O00000Oo(), jSONObject.toString());
                } catch (JSONException e) {
                    e.printStackTrace();
                    O00000o0.O000000o().O00000oo(false);
                }
            }
            O00000o0.O000000o().O00000oo(false);
            this.O00000oO.O00000Oo(false);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            monitorStruct.setEndTime(jCurrentTimeMillis2);
            monitorStruct.setWholeMS(jCurrentTimeMillis2 - jCurrentTimeMillis);
            this.O0000Oo.O000000o(this.O0000O0o.O000000o(monitorStruct), monitorStruct.getUrgency());
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O0000O0o(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O0000Oo;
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

    private Future<?> O0000O0o() {
        try {
            return ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.40
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this).O000000o(new RequestCallback<ConfigRule, Void>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.40.1
                            public void O000000o(ConfigRule configRule) {
                                try {
                                    countDownLatch.countDown();
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            public void O000000o(Void r1) {
                                try {
                                    countDownLatch.countDown();
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                            public /* synthetic */ void onError(Void r1) {
                                try {
                                    O000000o(r1);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                            public /* synthetic */ void onSuccess(ConfigRule configRule) {
                                try {
                                    O000000o(configRule);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }
                        });
                        try {
                            countDownLatch.await(C3774b.f5560a, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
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

    public static /* synthetic */ O0000O0o O0000OOo(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O0000OOo;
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

    private void O0000OOo() {
        Context contextO00000oO;
        String strO00000Oo;
        try {
            String dispatch = UTSharedPreferencesHelper.readDispatch(this.O00000o0.O00000oO(), this.O00000oO.O00000Oo());
            if (TextUtils.isEmpty(dispatch)) {
                this.O00000oO.O000000o((DispatchInfoItem) null);
                this.O00000oO.O00000Oo((DispatchInfoItem) null);
                this.O00000oO.O00000o0(null);
                this.O00000oO.O000000o(0L);
                this.O0000OOo.O000000o(this.O00000oO, false, true);
                O00000o0.O000000o().O000000o(true);
                O00000o0.O000000o().O00000Oo(false);
                O00000oo();
                return;
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject(dispatch);
                    if (System.currentTimeMillis() - jSONObject.optLong("time") >= 889032704) {
                        this.O00000oO.O000000o((DispatchInfoItem) null);
                        this.O00000oO.O00000Oo((DispatchInfoItem) null);
                        this.O00000oO.O00000o0(null);
                        this.O00000oO.O000000o(0L);
                        O00000o0.O000000o().O000000o(true);
                        O00000o0.O000000o().O00000Oo(false);
                        UTSharedPreferencesHelper.saveDispatch(this.O00000o0.O00000oO(), this.O00000oO.O00000Oo(), "");
                        this.O0000OOo.O000000o(this.O00000oO, false, true);
                        O00000oo();
                        return;
                    }
                    String strOptString = jSONObject.optString("data");
                    if (TextUtils.isEmpty(strOptString)) {
                        O00000o0.O000000o().O000000o(true);
                        O00000o0.O000000o().O00000Oo(false);
                        UTSharedPreferencesHelper.saveDispatch(this.O00000o0.O00000oO(), this.O00000oO.O00000Oo(), "");
                        return;
                    }
                    List jsonArray2JsonerList = JSONUtils.parseJsonArray2JsonerList(CryptUtil.decryptBy3DesAndBase64(strOptString, PackageUtils.getPackageName(this.O00000o0.O00000oO()) + PackageUtils.getSign(this.O00000o0.O00000oO())), new JsonType<DispatchInfoItem>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.25
                    });
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    int iRandom = (int) (Math.random() * 100.0d);
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    for (int i4 = 0; i4 < jsonArray2JsonerList.size(); i4++) {
                        DispatchInfoItem dispatchInfoItem = (DispatchInfoItem) jsonArray2JsonerList.get(i4);
                        int dispatchRatio = dispatchInfoItem.getDispatchRatio();
                        if (dispatchInfoItem.getOperator() == 1) {
                            int i5 = dispatchRatio + i;
                            if (i5 >= iRandom) {
                                int i6 = i5 - iRandom;
                                linkedHashMap3.put(Integer.valueOf(i6), dispatchInfoItem);
                                arrayList3.add(Integer.valueOf(i6));
                            }
                            i = i5;
                        } else if (dispatchInfoItem.getOperator() == 2) {
                            int i7 = dispatchRatio + i2;
                            if (i7 >= iRandom) {
                                int i8 = i7 - iRandom;
                                linkedHashMap2.put(Integer.valueOf(i8), dispatchInfoItem);
                                arrayList2.add(Integer.valueOf(i8));
                            }
                            i2 = i7;
                        } else if (dispatchInfoItem.getOperator() == 3) {
                            int i9 = dispatchRatio + i3;
                            if (i9 >= iRandom) {
                                int i10 = i9 - iRandom;
                                linkedHashMap.put(Integer.valueOf(i10), dispatchInfoItem);
                                arrayList.add(Integer.valueOf(i10));
                            }
                            i3 = i9;
                        }
                    }
                    if (!linkedHashMap3.isEmpty()) {
                        if (linkedHashMap3.size() > 1) {
                            Collections.sort(arrayList3, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.26
                                public int O000000o(Integer num, Integer num2) {
                                    try {
                                        return num.intValue() < num2.intValue() ? -1 : 1;
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }

                                @Override // java.util.Comparator
                                public /* synthetic */ int compare(Integer num, Integer num2) {
                                    try {
                                        return O000000o(num, num2);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }
                            });
                        }
                        this.O00000oO.O000000o((DispatchInfoItem) linkedHashMap3.get(arrayList3.get(0)));
                        this.O00000oO.O000000o(System.currentTimeMillis());
                    }
                    if (!linkedHashMap2.isEmpty()) {
                        if (linkedHashMap2.size() > 1) {
                            Collections.sort(arrayList2, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.27
                                public int O000000o(Integer num, Integer num2) {
                                    try {
                                        return num.intValue() < num2.intValue() ? -1 : 1;
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }

                                @Override // java.util.Comparator
                                public /* synthetic */ int compare(Integer num, Integer num2) {
                                    try {
                                        return O000000o(num, num2);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }
                            });
                        }
                        this.O00000oO.O00000Oo((DispatchInfoItem) linkedHashMap2.get(arrayList2.get(0)));
                        this.O00000oO.O000000o(System.currentTimeMillis());
                    }
                    if (!linkedHashMap.isEmpty()) {
                        if (linkedHashMap.size() > 1) {
                            Collections.sort(arrayList, new Comparator<Integer>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.28
                                public int O000000o(Integer num, Integer num2) {
                                    try {
                                        return num.intValue() < num2.intValue() ? -1 : 1;
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }

                                @Override // java.util.Comparator
                                public /* synthetic */ int compare(Integer num, Integer num2) {
                                    try {
                                        return O000000o(num, num2);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                            return -1;
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                            return -1;
                                        }
                                    }
                                }
                            });
                        }
                        this.O00000oO.O00000o0((DispatchInfoItem) linkedHashMap.get(arrayList.get(0)));
                        this.O00000oO.O000000o(System.currentTimeMillis());
                    }
                    this.O0000OOo.O000000o(this.O00000oO, true, true);
                } catch (JSONException e) {
                    e.printStackTrace();
                    this.O00000oO.O000000o((DispatchInfoItem) null);
                    this.O00000oO.O00000Oo((DispatchInfoItem) null);
                    this.O00000oO.O00000o0(null);
                    this.O00000oO.O000000o(0L);
                    this.O0000OOo.O000000o(this.O00000oO, false, true);
                    O00000o0.O000000o().O000000o(true);
                    O00000o0.O000000o().O00000Oo(false);
                    contextO00000oO = this.O00000o0.O00000oO();
                    strO00000Oo = this.O00000oO.O00000Oo();
                    UTSharedPreferencesHelper.saveDispatch(contextO00000oO, strO00000Oo, "");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                this.O00000oO.O000000o((DispatchInfoItem) null);
                this.O00000oO.O00000Oo((DispatchInfoItem) null);
                this.O00000oO.O00000o0(null);
                this.O00000oO.O000000o(0L);
                O00000o0.O000000o().O000000o(true);
                O00000o0.O000000o().O00000Oo(false);
                contextO00000oO = this.O00000o0.O00000oO();
                strO00000Oo = this.O00000oO.O00000Oo();
                UTSharedPreferencesHelper.saveDispatch(contextO00000oO, strO00000Oo, "");
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ Future O0000Oo0(PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy) {
        try {
            return phoneNumberAuthHelperProxy.O0000Oo0;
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

    @AuthNumber
    public static PhoneNumberAuthHelperProxy getInstance(Context context, TokenResultListener tokenResultListener) {
        try {
            if (O000000o == null && context != null) {
                synchronized (PhoneNumberAuthHelperProxy.class) {
                    try {
                        if (O000000o == null) {
                            O000000o = new PhoneNumberAuthHelperProxy(context, tokenResultListener);
                        }
                    } finally {
                    }
                }
            }
            O000000o.setAuthListener(tokenResultListener);
            return O000000o;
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

    /* JADX WARN: Unreachable blocks removed: 7, instructions: 7 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:8:0x0009
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @com.mobile.auth.gatewayauth.annotations.AuthNumber
    public static java.lang.String getVersion() {
        /*
            java.lang.String r0 = "9.7.9"
            return r0
        L3:
            r0 = move-exception
            r1 = 0
            com.mobile.auth.gatewayauth.ExceptionProcessor.processException(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r0 = move-exception
            com.mobile.auth.gatewayauth.ExceptionProcessor.processException(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.getVersion():java.lang.String");
    }

    @SafeProtector
    private void justGetLoginPhone(final MonitorStruct monitorStruct, final String str, int i, final ResultCodeProcessor resultCodeProcessor, boolean z, final RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, String str2, String str3, int i2) {
        try {
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.putApiParam("timeout", String.valueOf(i));
            monitorStruct.setSessionId(str3);
            monitorStruct.setRequestId(str2);
            monitorStruct.setAction(this.O00000o0.O00000oo(str));
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(str);
            monitorStruct.setVendorSubKey(O000000o(str));
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            long j = i <= 0 ? 5000 : i;
            final O00000Oo o00000Oo = new O00000Oo(j, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.22
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            TokenRet tokenRetO000000o = this.O00000o0.O000000o(resultCodeProcessor, false, str);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str2, "checkEnv", System.currentTimeMillis());
            if (tokenRetO000000o != null) {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()));
                }
                this.O0000Oo.O00000o("justGetLoginPhone env is not safe!", tokenRetO000000o.toJsonString());
                return;
            }
            if (z && !this.O00000oO.O000000o()) {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO));
                }
                this.O0000Oo.O00000o("justGetLoginPhone SceneCode = null");
                return;
            }
            if (this.O0000OOo.O000000o(str) == null) {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"));
                }
                this.O0000Oo.O00000o("justGetLoginPhone errorCode = ", ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "; errorMsg = ", "无法判运营商");
            } else {
                if (this.O00000o.O00000o0()) {
                    if (o00000Oo.O00000o()) {
                        requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"));
                    }
                    this.O0000Oo.O00000o("justGetLoginPhone errorCode = ", Constant.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                    return;
                }
                CacheKey simCacheKey = this.O00000o0.getSimCacheKey(!z, str);
                com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str2, AdvertCacheDBModel.COLUMN_CACHE_KEY, System.currentTimeMillis());
                this.O0000OoO = str;
                this.O0000OOo.O000000o(str).O000000o(j);
                if (!"PEUM00".equals(com.mobile.auth.gatewayauth.utils.O0000O0o.O00000o0())) {
                    O00000o0.O000000o().O000000o(false);
                    O00000o0.O000000o().O00000Oo(true);
                    O0000OOo();
                }
                this.O00000oo.updateMask(j, str, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.24
                    public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache(String.valueOf(o00000Oo2.O00000oO()));
                                LoginPhoneInfo loginPhoneInfoO0000OOo = o00000Oo2.O0000OOo();
                                monitorStruct.setPhoneNumber(loginPhoneInfoO0000OOo.getPhoneNumber());
                                PhoneNumberAuthHelperProxy.this.O00000Oo(loginPhoneInfoO0000OOo.getPhoneNumber());
                                monitorStruct.setAuthSdkCode(resultCodeProcessor.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                                requestCallback.onSuccess(loginPhoneInfoO0000OOo);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("cacheVendorKey", str);
                                    jSONObject.put("timeStamp", System.currentTimeMillis());
                                    UTSharedPreferencesHelper.saveLastVendor(PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000oO(), PhoneNumberAuthHelperProxy.O00000o(PhoneNumberAuthHelperProxy.this).O00000Oo(), CryptUtil.encryptBy3DesAndBase64(jSONObject.toString(), PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O000000o() + PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000Oo()));
                                } catch (JSONException | Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    public void O00000Oo(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache("false");
                                monitorStruct.setCarrierFailedResultData(o00000Oo2.O00000o());
                                PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justGetLoginPhone failed!", o00000Oo2.O0000Oo0());
                                requestCallback.onError(o00000Oo2);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O00000Oo(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O000000o(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, simCacheKey, i2, this.O00000oO.O000000o(!z), str2, str3);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void justGetLoginPhoneWhenUserControllVendorKey(final MonitorStruct monitorStruct, String str, int i, final ResultCodeProcessor resultCodeProcessor, boolean z, final RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, String str2, String str3, int i2) {
        try {
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.putApiParam("timeout", String.valueOf(i));
            monitorStruct.setSessionId(str3);
            monitorStruct.setRequestId(str2);
            monitorStruct.setAction(this.O00000o0.O00000oo(str));
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(str);
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            long j = i <= 0 ? 5000 : i;
            final O00000Oo o00000Oo = new O00000Oo(j, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.20
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            if (this.O0000OOo.O000000o(str) == null) {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"));
                }
                this.O0000Oo.O00000o("justGetLoginPhone errorCode = ", ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "; errorMsg = ", "无法判运营商");
                return;
            }
            if (this.O00000o.O00000o0()) {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"));
                }
                this.O0000Oo.O00000o("justGetLoginPhone errorCode = ", Constant.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                return;
            }
            CacheKey simCacheKey = this.O00000o0.getSimCacheKey(!z, str);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str2, AdvertCacheDBModel.COLUMN_CACHE_KEY, System.currentTimeMillis());
            if (!z || this.O00000oO.O000000o()) {
                this.O0000OoO = str;
                this.O0000OOo.O000000o(str).O000000o(j);
                this.O00000oo.updateMask(j, str, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.21
                    public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache(String.valueOf(o00000Oo2.O00000oO()));
                                LoginPhoneInfo loginPhoneInfoO0000OOo = o00000Oo2.O0000OOo();
                                monitorStruct.setPhoneNumber(loginPhoneInfoO0000OOo.getPhoneNumber());
                                PhoneNumberAuthHelperProxy.this.O00000Oo(loginPhoneInfoO0000OOo.getPhoneNumber());
                                monitorStruct.setAuthSdkCode(resultCodeProcessor.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                                requestCallback.onSuccess(loginPhoneInfoO0000OOo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    public void O00000Oo(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache("false");
                                monitorStruct.setCarrierFailedResultData(o00000Oo2.O00000o());
                                PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justGetLoginPhone failed!", o00000Oo2.O0000Oo0());
                                requestCallback.onError(o00000Oo2);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O00000Oo(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O000000o(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, simCacheKey, i2, this.O00000oO.O000000o(!z), str2, str3);
            } else {
                if (o00000Oo.O00000o()) {
                    requestCallback.onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO));
                }
                this.O0000Oo.O00000o("justGetLoginPhone SceneCode = null");
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void justGetLoginToken(long j, final TokenResultListener tokenResultListener, final ResultCodeProcessor resultCodeProcessor) {
        try {
            final String strO0000Oo = this.O0000O0o.O0000Oo();
            String strO00000o0 = this.O0000O0o.O00000o0();
            final String strO00000Oo = this.O00000o0.O00000Oo(this.O00000oO.O00000Oo());
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(j));
            monitorStruct.setSessionId(strO00000o0);
            monitorStruct.setRequestId(strO0000Oo);
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(strO00000Oo);
            monitorStruct.setVendorSubKey(O000000o(strO00000Oo));
            monitorStruct.setAction(this.O00000o0.O0000O0o(strO00000Oo));
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            final O00000Oo o00000Oo = new O00000Oo(j, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justGetLoginToken Timeout!");
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            TokenRet tokenRetO000000o = this.O00000o0.O000000o(resultCodeProcessor, false, strO00000Oo);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(strO0000Oo, "checkEnv", System.currentTimeMillis());
            if (tokenRetO000000o != null) {
                if (o00000Oo.O00000o()) {
                    O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                    this.O0000Oo.O00000o("justGetLoginToken env is not safe!", tokenRetO000000o.toJsonString());
                    return;
                }
                return;
            }
            com.mobile.auth.gatewayauth.manager.O000000o O000000o2 = this.O0000OOo.O000000o(strO00000Oo);
            if (O000000o2 == null) {
                if (o00000Oo.O00000o()) {
                    O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                    this.O0000Oo.O00000o("justGetLoginToken errorCode = ", ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "; errorMsg = ", "无法判运营商");
                    return;
                }
                return;
            }
            if (this.O00000o.O00000o0()) {
                if (o00000Oo.O00000o()) {
                    O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                    this.O0000Oo.O00000o("justGetLoginToken errcode = ", Constant.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用", "; action = ", monitorStruct.getAction());
                    return;
                }
                return;
            }
            CacheKey vendorCacheKey = this.O00000o0.getVendorCacheKey(strO00000Oo);
            if (!O000000o(strO00000o0, this.O0000OoO, strO00000Oo)) {
                String strO000000o = this.O00000oO.O000000o(false);
                O000000o2.O000000o(j);
                this.O00000oo.O000000o(j, strO00000Oo, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.8
                    public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache(String.valueOf(o00000Oo2.O00000oO()));
                                PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, true, strO00000Oo, tokenResultListener, resultCodeProcessor, o00000Oo2.O00000o(), monitorStruct, strO0000Oo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    public void O00000Oo(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct.setCache("false");
                                monitorStruct.setCarrierFailedResultData(o00000Oo2.O00000o());
                                PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, o00000Oo2.O00000Oo(), o00000Oo2.O00000o0(), o00000Oo2.O0000O0o(), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O00000Oo(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O000000o(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, vendorCacheKey, strO000000o, 10000L, 5, strO0000Oo, strO00000o0);
            } else if (o00000Oo.O00000o()) {
                O000000o(ResultCode.CODE_ERROR_NET_SIM_CHANGE, ResultCode.MSG_ERROR_NET_SIM_CHANGE, com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_NET_SIM_CHANGE, ResultCode.MSG_ERROR_NET_SIM_CHANGE), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                this.O0000Oo.O00000o("Sim card changed", "LoginPhoneVendorKey:", this.O0000OoO, ", Current VendorKey:", vendorCacheKey.getKey());
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void justGetToken(int i, final ResultCodeProcessor resultCodeProcessor, boolean z, final TokenResultListener tokenResultListener) {
        MonitorStruct monitorStruct;
        try {
            final String strO0000Oo = this.O0000O0o.O0000Oo();
            String strO00000o = this.O0000O0o.O00000o();
            int i2 = i <= 0 ? 5000 : i;
            long j = i2;
            final String strO00000Oo = this.O00000o0.O00000Oo(this.O00000oO.O00000Oo());
            final MonitorStruct monitorStruct2 = new MonitorStruct();
            monitorStruct2.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct2.putApiParam("timeout", String.valueOf(i2));
            monitorStruct2.setSessionId(strO00000o);
            monitorStruct2.setRequestId(strO0000Oo);
            monitorStruct2.setStartTime(System.currentTimeMillis());
            monitorStruct2.setUrgency(1);
            monitorStruct2.setVendorKey(strO00000Oo);
            monitorStruct2.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            monitorStruct2.setAction(this.O00000o0.O0000OOo(strO00000Oo));
            monitorStruct2.setVendorSubKey(O000000o(strO00000Oo));
            final O00000Oo o00000Oo = new O00000Oo(j, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justGetToken Timeout!");
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            TokenRet tokenRetO000000o = this.O00000o0.O000000o(resultCodeProcessor, false, strO00000Oo);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(strO0000Oo, "checkEnv", System.currentTimeMillis());
            if (tokenRetO000000o != null) {
                if (o00000Oo.O00000o()) {
                    monitorStruct2.setAuthSdkCode(tokenRetO000000o.getCode());
                    O00000Oo(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                    this.O0000Oo.O00000o("justGetToken env is not safe!", tokenRetO000000o.toJsonString());
                    return;
                }
                return;
            }
            com.mobile.auth.gatewayauth.manager.O000000o O000000o2 = this.O0000OOo.O000000o(strO00000Oo);
            if (O000000o2 == null) {
                if (o00000Oo.O00000o()) {
                    O00000Oo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                    this.O0000Oo.O00000o("justGetToken errorCode = ", ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "; errorMsg = ", "无法判运营商");
                    return;
                }
                return;
            }
            if (this.O00000o.O00000Oo()) {
                if (o00000Oo.O00000o()) {
                    monitorStruct = monitorStruct2;
                    O00000Oo(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                } else {
                    monitorStruct = monitorStruct2;
                }
                this.O0000Oo.O00000o("justGetToken errorCode = ", Constant.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用", "; action = ", monitorStruct.getAction());
                return;
            }
            CacheKey simCacheKey = this.O00000o0.getSimCacheKey(!z, strO00000Oo);
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(strO0000Oo, AdvertCacheDBModel.COLUMN_CACHE_KEY, System.currentTimeMillis());
            String strO000000o = this.O00000oO.O000000o(!z);
            if (!z || this.O00000oO.O000000o()) {
                O000000o2.O000000o(j);
                this.O00000oo.O000000o(j, strO00000Oo, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.10
                    public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct2.setCache(String.valueOf(o00000Oo2.O00000oO()));
                                PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, true, strO00000Oo, resultCodeProcessor, monitorStruct2, o00000Oo2.O00000o(), tokenResultListener, strO0000Oo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    public void O00000Oo(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            if (o00000Oo.O00000o()) {
                                monitorStruct2.setCache("false");
                                monitorStruct2.setCarrierFailedResultData(o00000Oo2.O00000o());
                                PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this, o00000Oo2.O00000Oo(), o00000Oo2.O00000o0(), o00000Oo2.O0000O0o(), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                            }
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O00000Oo(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                    public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                        try {
                            O000000o(o00000Oo2);
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                            }
                        }
                    }
                }, simCacheKey, 10000L, strO000000o, strO0000Oo, strO00000o);
            } else {
                this.O0000Oo.O00000o("justGetToken SceneCode = null");
                if (o00000Oo.O00000o()) {
                    O00000Oo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct2, strO0000Oo);
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void justPreLogin(long j, final PreLoginResultListener preLoginResultListener, final ResultCodeProcessor resultCodeProcessor, boolean z, boolean z2) {
        char c;
        int i;
        char c2;
        try {
            final String strO0000Oo = this.O0000O0o.O0000Oo();
            String strO00000oo = this.O0000O0o.O00000oo();
            long j2 = j <= 0 ? 5000L : j;
            final String strO00000Oo = this.O00000o0.O00000Oo(this.O00000oO.O00000Oo());
            final String strO00000o0 = this.O00000o0.O00000o0(strO00000Oo);
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.setApiLevel(resultCodeProcessor.getApiLevel());
            monitorStruct.putApiParam("timeout", String.valueOf(j2));
            monitorStruct.setSessionId(strO00000oo);
            monitorStruct.setRequestId(strO0000Oo);
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(strO00000Oo);
            monitorStruct.setAction(this.O00000o0.O00000o(strO00000Oo));
            monitorStruct.setVendorSubKey(O000000o(strO00000Oo));
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            if (preLoginResultListener == null) {
                O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null"), strO00000Oo, (TokenResultListener) null, resultCodeProcessor, monitorStruct, strO0000Oo);
                this.O0000Oo.O00000o("accelerateLoginPage errorMsg = PreLoginResultListener is null");
                return;
            }
            final TokenResultListener tokenResultListener = new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.29
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    try {
                        preLoginResultListener.onTokenFailed(strO00000o0, str);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                    try {
                        preLoginResultListener.onTokenSuccess(strO00000o0);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            };
            final O00000Oo o00000Oo = new O00000Oo(j2, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.30
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justPreLogin errorCode = ", ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "; errorMsg = ", "请求超时", "; action = ", monitorStruct.getAction());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            TokenRet tokenRetO000000o = this.O00000o0.O000000o(resultCodeProcessor, false, strO00000Oo);
            if (tokenRetO000000o != null && o00000Oo.O00000o()) {
                O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                this.O0000Oo.O00000o("justPreLogin errorCode = ", tokenRetO000000o.getCode(), "; errorMsg = ", tokenRetO000000o.getMsg(), "; action = ", monitorStruct.getAction());
                return;
            }
            if (z && !this.O00000oO.O000000o()) {
                this.O0000Oo.O00000o("justGetToken SceneCode = null");
                if (o00000Oo.O00000o()) {
                    O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO), strO00000o0, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                    return;
                }
                return;
            }
            com.mobile.auth.gatewayauth.manager.O000000o O000000o2 = this.O0000OOo.O000000o(strO00000Oo);
            if (O000000o2 == null) {
                if (o00000Oo.O00000o()) {
                    i = 4;
                    c2 = 1;
                    O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                } else {
                    i = 4;
                    c2 = 1;
                }
                O0Oo000 o0Oo000 = this.O0000Oo;
                String[] strArr = new String[i];
                strArr[0] = "justPreLogin errorCode = ";
                strArr[c2] = ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL;
                strArr[2] = "; errorMsg = ";
                strArr[3] = "无法判运营商";
                o0Oo000.O00000o(strArr);
                return;
            }
            if (!this.O00000o.O00000o0()) {
                if (!z2) {
                    O000000o2.O000000o(j2);
                    this.O00000oo.updateMask(j2, strO00000Oo, new RequestCallback<com.mobile.auth.gatewayauth.manager.base.O00000Oo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.31
                        public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                if (o00000Oo.O00000o()) {
                                    monitorStruct.setCache(String.valueOf(o00000Oo2.O00000oO()));
                                    monitorStruct.setAuthSdkCode(resultCodeProcessor.convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                                    PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, true, false, "", strO00000o0, monitorStruct, tokenResultListener);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        public void O00000Oo(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                if (o00000Oo.O00000o()) {
                                    monitorStruct.setCache("false");
                                    monitorStruct.setCarrierFailedResultData(o00000Oo2.O00000o());
                                    PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, o00000Oo2.O00000Oo(), o00000Oo2.O00000o0(), o00000Oo2.O0000O0o(), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                        public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                O00000Oo(o00000Oo2);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                        public /* synthetic */ void onSuccess(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                O000000o(o00000Oo2);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    }, this.O00000o0.getSimCacheKey(!z, strO00000Oo), 6, this.O00000oO.O000000o(!z), strO0000Oo, strO00000oo);
                    return;
                } else {
                    if (o00000Oo.O00000o()) {
                        O000000o(ResultCode.CODE_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, ResultCode.MSG_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE, ResultCode.MSG_ERROR_CALL_PRE_LOGIN_IN_AUTH_PAGE), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
                    }
                    this.O0000Oo.O00000o("Auth page has been showing!");
                    return;
                }
            }
            if (o00000Oo.O00000o()) {
                c = 1;
                O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"), strO00000Oo, tokenResultListener, resultCodeProcessor, monitorStruct, strO0000Oo);
            } else {
                c = 1;
            }
            O0Oo000 o0Oo0002 = this.O0000Oo;
            String[] strArr2 = new String[6];
            strArr2[0] = "justPreLogin errorCode = ";
            strArr2[c] = Constant.CODE_ERROR_FUNCTION_DEMOTE;
            strArr2[2] = "; errorMsg = ";
            strArr2[3] = "系统维护，功能不可用";
            strArr2[4] = "; action = ";
            strArr2[5] = monitorStruct.getAction();
            o0Oo0002.O00000o(strArr2);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void justPreVerify(long j, final PreLoginResultListener preLoginResultListener) {
        int i;
        char c;
        int i2;
        char c2;
        char c3;
        int i3;
        char c4;
        long j2 = j <= 0 ? 5000L : j;
        try {
            final String strO0000Oo = this.O0000O0o.O0000Oo();
            String strO0000O0o = this.O0000O0o.O0000O0o();
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.setApiLevel(this.O0000Ooo.getApiLevel());
            final String strO00000Oo = this.O00000o0.O00000Oo(this.O00000oO.O00000Oo());
            final String strO00000o0 = this.O00000o0.O00000o0(strO00000Oo);
            monitorStruct.putApiParam("timeout", String.valueOf(j2));
            monitorStruct.setSessionId(strO0000O0o);
            monitorStruct.setRequestId(strO0000Oo);
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setVendorKey(strO00000Oo);
            monitorStruct.setAction(this.O00000o0.O00000oO(strO00000Oo));
            monitorStruct.setVendorSubKey(O000000o(strO00000Oo));
            monitorStruct.setUrgency(1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o0.O00000oO(), true));
            if (preLoginResultListener == null) {
                O00000Oo(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, "PreLoginResultListener is null"), strO00000Oo, null, this.O0000Ooo, monitorStruct, strO0000Oo);
                this.O0000Oo.O00000o("accelerateVerify errorMsg = PreLoginResultListener is null");
                return;
            }
            final TokenResultListener tokenResultListener = new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.15
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    try {
                        preLoginResultListener.onTokenFailed(strO00000o0, str);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                    try {
                        preLoginResultListener.onTokenSuccess(strO00000o0);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            };
            final O00000Oo o00000Oo = new O00000Oo(j2, new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.16
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this, ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"), strO00000Oo, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), monitorStruct, strO0000Oo);
                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("justPreVerify errorCode = ", ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "; errorMsg = ", "请求超时", "; action = ", monitorStruct.getAction());
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            o00000Oo.O000000o();
            TokenRet tokenRetO000000o = this.O00000o0.O000000o(this.O0000Ooo, false, strO00000Oo);
            if (tokenRetO000000o != null) {
                if (o00000Oo.O00000o()) {
                    c3 = 4;
                    i3 = 6;
                    c4 = 1;
                    O00000Oo(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, tokenResultListener, this.O0000Ooo, monitorStruct, strO0000Oo);
                } else {
                    c3 = 4;
                    i3 = 6;
                    c4 = 1;
                }
                O0Oo000 o0Oo000 = this.O0000Oo;
                String[] strArr = new String[i3];
                strArr[0] = "justPreVerify errorCode = ";
                strArr[c4] = tokenRetO000000o.getCode();
                strArr[2] = "; errorMsg = ";
                strArr[3] = tokenRetO000000o.getMsg();
                strArr[c3] = "; action = ";
                strArr[5] = monitorStruct.getAction();
                o0Oo000.O00000o(strArr);
                return;
            }
            com.mobile.auth.gatewayauth.manager.O000000o O000000o2 = this.O0000OOo.O000000o(strO00000Oo);
            if (O000000o2 == null) {
                if (o00000Oo.O00000o()) {
                    i2 = 4;
                    c2 = 1;
                    O00000Oo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商"), strO00000Oo, tokenResultListener, this.O0000Ooo, monitorStruct, strO0000Oo);
                } else {
                    i2 = 4;
                    c2 = 1;
                }
                O0Oo000 o0Oo0002 = this.O0000Oo;
                String[] strArr2 = new String[i2];
                strArr2[0] = "justPreVerify errorCode = ";
                strArr2[c2] = ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL;
                strArr2[2] = "; errorMsg = ";
                strArr2[3] = "无法判运营商";
                o0Oo0002.O00000o(strArr2);
                return;
            }
            if (!this.O00000o.O00000Oo()) {
                if (this.O00000oO.O000000o()) {
                    O000000o2.O000000o(j2);
                    this.O00000oo.O00000Oo(j2, strO00000Oo, new RequestCallback<String, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.17
                        public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                if (o00000Oo.O00000o()) {
                                    monitorStruct.setCache("false");
                                    monitorStruct.setCarrierFailedResultData(o00000Oo2.O00000o());
                                    PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this, o00000Oo2.O00000Oo(), o00000Oo2.O00000o0(), o00000Oo2.O0000O0o(), strO00000Oo, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), monitorStruct, strO0000Oo);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        public void O000000o(String str) {
                            try {
                                if (o00000Oo.O00000o()) {
                                    monitorStruct.setCache(str);
                                    monitorStruct.setAuthSdkCode(PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertCode(Constant.CODE_GET_TOKEN_SUCCESS));
                                    PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, true, false, "", strO00000o0, monitorStruct, tokenResultListener);
                                }
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                        public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo2) {
                            try {
                                O000000o(o00000Oo2);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }

                        @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                        public /* synthetic */ void onSuccess(String str) {
                            try {
                                O000000o(str);
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    }, this.O00000o0.getSimCacheKey(false, strO00000Oo), com.mobile.auth.gatewayauth.manager.O00000o0.O000000o(strO00000Oo), this.O00000oO.O000000o(false), strO0000Oo, strO0000O0o);
                    return;
                } else {
                    this.O0000Oo.O00000o("justPreVerify SceneCode = null");
                    if (o00000Oo.O00000o()) {
                        O00000Oo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, com.mobile.auth.gatewayauth.utils.O000000o.O000000o(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO), strO00000o0, tokenResultListener, this.O0000Ooo, monitorStruct, strO0000Oo);
                        return;
                    }
                    return;
                }
            }
            if (o00000Oo.O00000o()) {
                i = 6;
                c = 1;
                O00000Oo(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", com.mobile.auth.gatewayauth.utils.O000000o.O000000o(Constant.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用"), strO00000Oo, tokenResultListener, this.O0000Ooo, monitorStruct, strO0000Oo);
            } else {
                i = 6;
                c = 1;
            }
            O0Oo000 o0Oo0003 = this.O0000Oo;
            String[] strArr3 = new String[i];
            strArr3[0] = "justPreVerify errorCode = ";
            strArr3[c] = Constant.CODE_ERROR_FUNCTION_DEMOTE;
            strArr3[2] = "; errorMsg = ";
            strArr3[3] = "系统维护，功能不可用";
            strArr3[4] = "; action = ";
            strArr3[5] = monitorStruct.getAction();
            o0Oo0003.O00000o(strArr3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public SystemManager O000000o() {
        try {
            return this.O00000o0;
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String O000000o(String str) {
        byte b;
        try {
            if ("unknown".equalsIgnoreCase(str)) {
                return "";
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1350608857) {
                if (iHashCode != 95009260) {
                    b = (iHashCode == 880617272 && str.equals(Constant.VENDOR_CMCC)) ? (byte) 0 : (byte) -1;
                } else if (str.equals(Constant.VENDOR_CUCC)) {
                    b = 1;
                }
            } else if (str.equals(Constant.VENDOR_CTCC)) {
                b = 2;
            }
            return b != 0 ? b != 1 ? b != 2 ? "" : this.O00000oO.O00000oo() == null ? Constant.VENDOR_CTCC_TYPE1 : this.O00000oO.O00000oo().getSupplierSdkType() : this.O00000oO.O00000oO() == null ? Constant.VENDOR_CUCC_TYPE1 : this.O00000oO.O00000oO().getSupplierSdkType() : this.O00000oO.O00000o() == null ? Constant.VENDOR_CMCC_TYPE1 : this.O00000oO.O00000o().getSupplierSdkType();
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

    public void O000000o(final long j, final TokenResultListener tokenResultListener, final ResultCodeProcessor resultCodeProcessor) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o(tokenResultListener) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.6
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, j, tokenResultListener, resultCodeProcessor);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(String str, String str2, MonitorStruct monitorStruct, ResultCodeProcessor resultCodeProcessor, TokenResultListener tokenResultListener) {
        if (tokenResultListener == null) {
            return;
        }
        try {
            TokenRet tokenRetConvertErrorInfo = resultCodeProcessor.convertErrorInfo(Constant.CODE_GET_TOKEN_SUCCESS, "获取token成功", str2);
            tokenRetConvertErrorInfo.setToken(str);
            tokenRetConvertErrorInfo.setRequestId(monitorStruct.getRequestId());
            monitorStruct.setPerformanceTrace(com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(monitorStruct.getRequestId()));
            monitorStruct.setAccessCode(str);
            monitorStruct.setAuthSdkCode(tokenRetConvertErrorInfo.getCode());
            O000000o(true, true, "", tokenRetConvertErrorInfo.toJsonString(), monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(boolean z, boolean z2, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, TokenResultListener tokenResultListener, ResultCodeProcessor resultCodeProcessor, String str5) {
        try {
            TokenRet tokenRetConvertErrorInfo = resultCodeProcessor.convertErrorInfo(str, str2, str4);
            if (monitorStruct != null) {
                monitorStruct.setPerformanceTrace(com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(str5));
                monitorStruct.setAuthSdkCode(tokenRetConvertErrorInfo.getCode());
                tokenRetConvertErrorInfo.setCarrierFailedResultData(monitorStruct.getCarrierFailedResultData());
            }
            tokenRetConvertErrorInfo.setRequestId(str5);
            O000000o(z, z2, str3, tokenRetConvertErrorInfo.toJsonString(), monitorStruct, tokenResultListener);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public O00000o O00000Oo() {
        try {
            return this.O0000O0o;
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

    public synchronized void O00000Oo(String str) {
        try {
            this.O0000o00 = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public boolean O00000o() {
        try {
            SystemManager systemManager = this.O00000o0;
            LoginPhoneInfo loginPhoneInfoO000000o = this.O00000oo.O000000o(systemManager.getSimCacheKey(false, systemManager.O00000Oo(this.O00000oO.O00000Oo())));
            if (loginPhoneInfoO000000o != null && !TextUtils.isEmpty(loginPhoneInfoO000000o.getPhoneNumber())) {
                if (loginPhoneInfoO000000o.getPhoneNumber().equals(this.O0000o00)) {
                    return false;
                }
            }
            return true;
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

    public String O00000o0() {
        try {
            return this.O00000oO.O00000Oo();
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

    @AuthNumber
    public void accelerateLoginPage(final int i, final PreLoginResultListener preLoginResultListener, final boolean z) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o(this.O00000Oo) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.11
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                        PhoneNumberAuthHelperProxy.O000000o(phoneNumberAuthHelperProxy, i, preLoginResultListener, PhoneNumberAuthHelperProxy.O00000oo(phoneNumberAuthHelperProxy), true, z);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public void accelerateVerify(final int i, final PreLoginResultListener preLoginResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o(new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.13
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    try {
                        PreLoginResultListener preLoginResultListener2 = preLoginResultListener;
                        if (preLoginResultListener2 != null) {
                            preLoginResultListener2.onTokenFailed("", str);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                }
            }) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.14
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this, i, preLoginResultListener);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public void checkEnvAvailable(@IntRange(from = 1, m29to = 2) final int i, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.4
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    int i2;
                    try {
                        String strO00000Oo = PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000Oo(PhoneNumberAuthHelperProxy.O00000o(PhoneNumberAuthHelperProxy.this).O00000Oo());
                        String strO0000Oo = PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O0000Oo();
                        TokenRet tokenRet = null;
                        try {
                            try {
                                int i3 = i;
                                if (i3 != 1 && i3 != 2) {
                                    TokenRet tokenRetConvertErrorInfo = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo("600025", "参数错误", strO00000Oo);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                    if (tokenRetConvertErrorInfo != null) {
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        return;
                                    }
                                    return;
                                }
                                TokenRet tokenRetO000000o = PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O000000o(PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), true, strO00000Oo);
                                if (tokenRetO000000o != null) {
                                    try {
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("checkEnvAvailable errorCode = ", tokenRetO000000o.getCode(), "; errorMsg = ", tokenRetO000000o.getMsg());
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        return;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = 2;
                                        e.printStackTrace();
                                        TokenRet tokenRetConvertErrorInfo2 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strO00000Oo);
                                        O0Oo000 o0Oo000O0000O0o = PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this);
                                        String[] strArr = new String[i2];
                                        strArr[0] = "checkEnvAvailable exception:";
                                        strArr[1] = tokenRetConvertErrorInfo2.toJsonString();
                                        o0Oo000O0000O0o.O00000o(strArr);
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                    } catch (Throwable th) {
                                        th = th;
                                        tokenRet = tokenRetO000000o;
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                        if (tokenRet != null) {
                                            PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRet.getCode(), tokenRet.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRet.getCode(), tokenRet.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        }
                                        throw th;
                                    }
                                }
                                if (!PhoneNumberAuthHelperProxy.O00000o(PhoneNumberAuthHelperProxy.this).O000000o()) {
                                    TokenRet tokenRetConvertErrorInfo3 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, strO00000Oo);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, "; errorMsg = ", ResultCode.MSG_ERROR_ANALYZE_SDK_INFO);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                    if (tokenRetConvertErrorInfo3 != null) {
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        return;
                                    }
                                    return;
                                }
                                if (PhoneNumberAuthHelperProxy.O0000OOo(PhoneNumberAuthHelperProxy.this).O000000o(strO00000Oo) == null) {
                                    TokenRet tokenRetConvertErrorInfo4 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", strO00000Oo);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("checkEnvAvailable failed! Unsupported Vendor!");
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                    if (tokenRetConvertErrorInfo4 != null) {
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo4.getCode(), tokenRetConvertErrorInfo4.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo4.getCode(), tokenRetConvertErrorInfo4.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        return;
                                    }
                                    return;
                                }
                                if (PhoneNumberAuthHelperProxy.O0000Oo0(PhoneNumberAuthHelperProxy.this) != null) {
                                    PhoneNumberAuthHelperProxy.O0000Oo0(PhoneNumberAuthHelperProxy.this).get();
                                }
                                if (i == 1) {
                                    if (PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this).O00000Oo()) {
                                        TokenRet tokenRetConvertErrorInfo5 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", strO00000Oo);
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                                        PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                        if (tokenRetConvertErrorInfo5 != null) {
                                            PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo5.getCode(), tokenRetConvertErrorInfo5.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo5.getCode(), tokenRetConvertErrorInfo5.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                            return;
                                        }
                                        return;
                                    }
                                } else if (PhoneNumberAuthHelperProxy.O00000Oo(PhoneNumberAuthHelperProxy.this).O00000o0()) {
                                    TokenRet tokenRetConvertErrorInfo6 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "系统维护，功能不可用", strO00000Oo);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000o("checkEnvAvailable errorCode = ", ResultCode.CODE_ERROR_FUNCTION_DEMOTE, "; errorMsg = ", "系统维护，功能不可用");
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                    if (tokenRetConvertErrorInfo6 != null) {
                                        PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo6.getCode(), tokenRetConvertErrorInfo6.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo6.getCode(), tokenRetConvertErrorInfo6.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                        return;
                                    }
                                    return;
                                }
                                PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                                i2 = 2;
                                try {
                                    phoneNumberAuthHelperProxy.O000000o(true, false, ResultCode.CODE_ERROR_ENV_CHECK_SUCCESS, ResultCode.MSG_ERROR_ENV_CHECK_SUCCESS, "", strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(phoneNumberAuthHelperProxy), strO0000Oo);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    TokenRet tokenRetConvertErrorInfo22 = PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this).convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strO00000Oo);
                                    O0Oo000 o0Oo000O0000O0o2 = PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this);
                                    String[] strArr2 = new String[i2];
                                    strArr2[0] = "checkEnvAvailable exception:";
                                    strArr2[1] = tokenRetConvertErrorInfo22.toJsonString();
                                    o0Oo000O0000O0o2.O00000o(strArr2);
                                    PhoneNumberAuthHelperProxy.O0000O0o(PhoneNumberAuthHelperProxy.this).O00000Oo();
                                    PhoneNumberAuthHelperProxy.this.O000000o(false, false, tokenRetConvertErrorInfo22.getCode(), tokenRetConvertErrorInfo22.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo22.getCode(), tokenRetConvertErrorInfo22.getMsg()), strO00000Oo, null, tokenResultListener, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), strO0000Oo);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Throwable th3) {
                        try {
                            ExceptionProcessor.processException(th3);
                        } catch (Throwable th4) {
                            ExceptionProcessor.processException(th4);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    @Deprecated
    public boolean checkEnvAvailable() throws Throwable {
        TokenRet tokenRetO000000o;
        char c;
        int i;
        try {
            String strO00000Oo = this.O00000o0.O00000Oo(this.O00000oO.O00000Oo());
            String strO0000Oo = this.O0000O0o.O0000Oo();
            TokenRet tokenRet = null;
            try {
                try {
                    tokenRetO000000o = this.O00000o0.O000000o(this.O0000Ooo, true, strO00000Oo);
                    if (tokenRetO000000o != null) {
                        O000000o(false, false, tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                        this.O0000Oo.O00000o("checkEnvAvailable code = ", tokenRetO000000o.getCode(), "; msg = ", tokenRetO000000o.getMsg());
                        return false;
                    }
                    i = 4;
                    try {
                        if (!this.O00000oO.O000000o()) {
                            TokenRet tokenRetConvertErrorInfo = this.O0000Ooo.convertErrorInfo(ResultCode.CODE_ERROR_ANALYZE_SDK_INFO, ResultCode.MSG_ERROR_ANALYZE_SDK_INFO, strO00000Oo);
                            this.O0000Oo.O00000o("checkEnvAvailable failed! Has no sceneCode!");
                            if (tokenRetConvertErrorInfo != null) {
                                O000000o(false, false, tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo.getCode(), tokenRetConvertErrorInfo.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                                this.O0000Oo.O00000o("checkEnvAvailable code = ", tokenRetConvertErrorInfo.getCode(), "; msg = ", tokenRetConvertErrorInfo.getMsg());
                            } else {
                                O000000o(true, false, "", "", "", "", null, null, this.O0000Ooo, strO0000Oo);
                            }
                            return false;
                        }
                        if (this.O0000OOo.O000000o(strO00000Oo) != null) {
                            if (tokenRetO000000o != null) {
                                O000000o(false, false, tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                                this.O0000Oo.O00000o("checkEnvAvailable code = ", tokenRetO000000o.getCode(), "; msg = ", tokenRetO000000o.getMsg());
                            } else {
                                O000000o(true, false, "", "", "", "", null, null, this.O0000Ooo, strO0000Oo);
                            }
                            return true;
                        }
                        TokenRet tokenRetConvertErrorInfo2 = this.O0000Ooo.convertErrorInfo(ResultCode.CODE_ERROR_OPERATOR_UNKNOWN_FAIL, "无法判运营商", strO00000Oo);
                        this.O0000Oo.O00000o("checkEnvAvailable failed! Unsupported Vendor!");
                        if (tokenRetConvertErrorInfo2 != null) {
                            O000000o(false, false, tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo2.getCode(), tokenRetConvertErrorInfo2.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                            this.O0000Oo.O00000o("checkEnvAvailable code = ", tokenRetConvertErrorInfo2.getCode(), "; msg = ", tokenRetConvertErrorInfo2.getMsg());
                        } else {
                            O000000o(true, false, "", "", "", "", null, null, this.O0000Ooo, strO0000Oo);
                        }
                        return false;
                    } catch (Exception e) {
                        e = e;
                        c = 1;
                        tokenRet = tokenRetO000000o;
                        e.printStackTrace();
                        TokenRet tokenRetConvertErrorInfo3 = this.O0000Ooo.convertErrorInfo(ResultCode.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e), strO00000Oo);
                        if (tokenRetConvertErrorInfo3 != null) {
                            O000000o(false, false, tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetConvertErrorInfo3.getCode(), tokenRetConvertErrorInfo3.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                            O0Oo000 o0Oo000 = this.O0000Oo;
                            String[] strArr = new String[i];
                            strArr[0] = "checkEnvAvailable code = ";
                            strArr[c] = tokenRetConvertErrorInfo3.getCode();
                            strArr[2] = "; msg = ";
                            strArr[3] = tokenRetConvertErrorInfo3.getMsg();
                            o0Oo000.O00000o(strArr);
                        } else {
                            O000000o(true, false, "", "", "", "", null, null, this.O0000Ooo, strO0000Oo);
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (tokenRetO000000o != null) {
                            O000000o(false, false, tokenRetO000000o.getCode(), tokenRetO000000o.getMsg(), com.mobile.auth.gatewayauth.utils.O000000o.O000000o(tokenRetO000000o.getCode(), tokenRetO000000o.getMsg()), strO00000Oo, null, null, this.O0000Ooo, strO0000Oo);
                            this.O0000Oo.O00000o("checkEnvAvailable code = ", tokenRetO000000o.getCode(), "; msg = ", tokenRetO000000o.getMsg());
                        } else {
                            O000000o(true, false, "", "", "", "", null, null, this.O0000Ooo, strO0000Oo);
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    c = 1;
                    i = 4;
                }
            } catch (Throwable th2) {
                th = th2;
                tokenRetO000000o = tokenRet;
            }
        } catch (Throwable th3) {
            try {
                ExceptionProcessor.processException(th3);
                return false;
            } catch (Throwable th4) {
                ExceptionProcessor.processException(th4);
                return false;
            }
        }
    }

    @AuthNumber
    public void clearPreInfo() {
        try {
            this.O00000oo.O000000o();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public String getCurrentCarrierName() {
        try {
            return this.O00000o0.O00000o();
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

    @AuthNumber
    public String getLoginMaskPhone(int i, final String str, final OnLoginPhoneListener onLoginPhoneListener, final boolean z, boolean z2, final String str2) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            String strO00000oo = this.O0000O0o.O00000oo();
            monitorStruct.setStartTime(System.currentTimeMillis());
            justGetLoginPhone(monitorStruct, str, i, this.O0000Ooo, z2, new RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18
                public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O0000OOo();
                        PhoneNumberAuthHelperProxy.this.O000000o(false, z, o00000Oo.O00000Oo(), o00000Oo.O00000o0(), o00000Oo.O0000O0o(), str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.3
                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenFailed(String str3) {
                                try {
                                    onLoginPhoneListener.onGetFailed(str3);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenSuccess(String str3) {
                            }
                        }, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), str2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void O000000o(final LoginPhoneInfo loginPhoneInfo) {
                    try {
                        loginPhoneInfo.setVendor(PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000o0(str));
                        if (com.mobile.auth.gatewayauth.utils.O00000Oo.O00000oo(PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000oO())) {
                            PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                            phoneNumberAuthHelperProxy.O000000o(true, z, "600000", "获取掩码成功", "", str, monitorStruct, null, PhoneNumberAuthHelperProxy.O00000oo(phoneNumberAuthHelperProxy), str2);
                            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.1
                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                public void onException(Throwable th) {
                                }

                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                public void safeRun() {
                                    try {
                                        onLoginPhoneListener.onGetLoginPhone(loginPhoneInfo);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }
                            });
                        } else {
                            PhoneNumberAuthHelperProxy.this.O000000o(false, z, ResultCode.CODE_ERROR_NO_MOBILE_NETWORK_FAIL, ResultCode.MSG_ERROR_NO_MOBILE_NETWORK_FAIL, "", str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.18.2
                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenFailed(String str3) {
                                    try {
                                        onLoginPhoneListener.onGetFailed(str3);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }

                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenSuccess(String str3) {
                                }
                            }, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), str2);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        O000000o(o00000Oo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onSuccess(LoginPhoneInfo loginPhoneInfo) {
                    try {
                        O000000o(loginPhoneInfo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, str2, strO00000oo, 6);
            return str2;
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

    @AuthNumber
    public String getLoginMaskPhoneWhenUserControllVendorKey(int i, final String str, final OnLoginPhoneListener onLoginPhoneListener, final boolean z, boolean z2, final String str2) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            String strO00000oo = this.O0000O0o.O00000oo();
            monitorStruct.setStartTime(System.currentTimeMillis());
            justGetLoginPhoneWhenUserControllVendorKey(monitorStruct, str, i, this.O0000Ooo, z2, new RequestCallback<LoginPhoneInfo, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19
                public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        PhoneNumberAuthHelperProxy.O00000oO(PhoneNumberAuthHelperProxy.this).O0000OOo();
                        PhoneNumberAuthHelperProxy.this.O000000o(false, z, o00000Oo.O00000Oo(), o00000Oo.O00000o0(), o00000Oo.O0000O0o(), str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.3
                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenFailed(String str3) {
                                try {
                                    onLoginPhoneListener.onGetFailed(str3);
                                } catch (Throwable th) {
                                    try {
                                        ExceptionProcessor.processException(th);
                                    } catch (Throwable th2) {
                                        ExceptionProcessor.processException(th2);
                                    }
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.TokenResultListener
                            public void onTokenSuccess(String str3) {
                            }
                        }, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), str2);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void O000000o(final LoginPhoneInfo loginPhoneInfo) {
                    try {
                        loginPhoneInfo.setVendor(PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000o0(str));
                        if (com.mobile.auth.gatewayauth.utils.O00000Oo.O00000oo(PhoneNumberAuthHelperProxy.O000000o(PhoneNumberAuthHelperProxy.this).O00000oO())) {
                            PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                            phoneNumberAuthHelperProxy.O000000o(true, z, "600000", "获取掩码成功", "", str, monitorStruct, null, PhoneNumberAuthHelperProxy.O00000oo(phoneNumberAuthHelperProxy), str2);
                            ExecutorManager.getInstance().postMain(new ExecutorManager.SafeRunnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.1
                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                public void onException(Throwable th) {
                                }

                                @Override // com.nirvana.tools.core.ExecutorManager.SafeRunnable
                                public void safeRun() {
                                    try {
                                        onLoginPhoneListener.onGetLoginPhone(loginPhoneInfo);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }
                            });
                        } else {
                            PhoneNumberAuthHelperProxy.this.O000000o(false, z, ResultCode.CODE_ERROR_NO_MOBILE_NETWORK_FAIL, ResultCode.MSG_ERROR_NO_MOBILE_NETWORK_FAIL, "", str, monitorStruct, new TokenResultListener() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.19.2
                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenFailed(String str3) {
                                    try {
                                        onLoginPhoneListener.onGetFailed(str3);
                                    } catch (Throwable th) {
                                        try {
                                            ExceptionProcessor.processException(th);
                                        } catch (Throwable th2) {
                                            ExceptionProcessor.processException(th2);
                                        }
                                    }
                                }

                                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                                public void onTokenSuccess(String str3) {
                                }
                            }, PhoneNumberAuthHelperProxy.O00000oo(PhoneNumberAuthHelperProxy.this), str2);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onError(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        O000000o(o00000Oo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.gatewayauth.manager.RequestCallback
                public /* synthetic */ void onSuccess(LoginPhoneInfo loginPhoneInfo) {
                    try {
                        O000000o(loginPhoneInfo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, str2, strO00000oo, 6);
            return str2;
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

    @AuthNumber
    public PnsReporter getReporter() {
        try {
            return this.O0000O0o.O00000Oo();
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

    @AuthNumber
    public void getVerifyToken(final int i, final TokenResultListener tokenResultListener) {
        try {
            ExecutorManager.getInstance().scheduleFuture(new O0000OOo.O000000o(tokenResultListener) { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.5
                @Override // com.mobile.auth.gatewayauth.utils.O0000OOo.O000000o
                public void O000000o() {
                    try {
                        PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                        PhoneNumberAuthHelperProxy.O000000o(phoneNumberAuthHelperProxy, i, PhoneNumberAuthHelperProxy.O00000oo(phoneNumberAuthHelperProxy), true, tokenResultListener);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public void prohibitUseUtdid() {
        try {
            O00000o o00000o = this.O0000O0o;
            if (o00000o != null) {
                o00000o.O0000o0();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public void setAuthListener(TokenResultListener tokenResultListener) {
        try {
            this.O00000Oo = tokenResultListener;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @AuthNumber
    public void setAuthSDKInfo(String str) {
        try {
            this.O0000Oo.O000000o("setAuthSDKInfo secretInfo = ", str);
            this.O00000o0.O000000o(str);
            this.O00000oO.setLocalVendorSdkInfo(str);
            this.O00000oO.O000000o((DispatchInfoItem) null);
            this.O00000oO.O00000Oo((DispatchInfoItem) null);
            this.O00000oO.O00000o0(null);
            this.O00000oO.O000000o(0L);
            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PhoneNumberAuthHelperProxy.O00000o0(PhoneNumberAuthHelperProxy.this);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            });
            if (!this.O0000OOo.O000000o(this.O00000oO, false, true)) {
                this.O0000Oo.O00000o("VendorSdkFactor update local VendorConfig failed!");
                return;
            }
            com.mobile.auth.gatewayauth.utils.O00000Oo.O0000OOo(this.O00000o0.O00000oO());
            if (O00000Oo(this.O00000o0.O00000oO())) {
                if (RequestState.getInstance().checkTokenValied(1)) {
                    this.O0000Oo.O00000o();
                } else {
                    if (RequestState.getInstance().isUseRequest() || RequestState.getInstance().checkTokenValied(1)) {
                        return;
                    }
                    ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.gatewayauth.PhoneNumberAuthHelperProxy.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                PhoneNumberAuthHelperProxy phoneNumberAuthHelperProxy = PhoneNumberAuthHelperProxy.this;
                                PhoneNumberAuthHelperProxy.O000000o(phoneNumberAuthHelperProxy, PhoneNumberAuthHelperProxy.O000000o(phoneNumberAuthHelperProxy).O00000oO());
                            } catch (Throwable th) {
                                try {
                                    ExceptionProcessor.processException(th);
                                } catch (Throwable th2) {
                                    ExceptionProcessor.processException(th2);
                                }
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
