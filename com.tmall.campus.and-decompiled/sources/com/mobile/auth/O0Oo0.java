package com.mobile.auth;

import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.O000000o;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.requestqueue.TimeoutCallable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class O0Oo0 implements TimeoutCallable<OO0000o> {
    private com.mobile.auth.gatewayauth.manager.O0000O0o O000000o;
    private String O00000Oo;
    private String O00000o;
    private long O00000o0;

    public O0Oo0(com.mobile.auth.gatewayauth.manager.O0000O0o o0000O0o, String str, long j, String str2) {
        this.O000000o = o0000O0o;
        this.O00000Oo = str;
        this.O00000o0 = j;
        this.O00000o = str2;
    }

    public OO0000o O000000o() {
        try {
            OO0000o oO0000o = new OO0000o(true);
            oO0000o.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
            return oO0000o;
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

    public abstract void O000000o(RequestCallback requestCallback, com.mobile.auth.gatewayauth.manager.O000000o o000000o);

    public OO0000o O00000Oo() {
        try {
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(this.O00000o, "doRequest", System.currentTimeMillis());
            com.mobile.auth.gatewayauth.manager.O000000o O000000o = this.O000000o.O000000o(this.O00000Oo);
            if (Constant.VENDOR_CMCC.equals(this.O00000Oo) && this.O000000o.O000000o()) {
                O000000o = this.O000000o.O000000o(Constant.VENDOR_NTCM);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final OO0000o oO0000o = new OO0000o(false);
            O000000o(new RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.O0Oo0.1
                public void O000000o(O000000o.C26198O000000o c26198O000000o) {
                    try {
                        oO0000o.O000000o(true);
                        oO0000o.O000000o(c26198O000000o);
                        LoginPhoneInfo loginPhoneInfoBuild = LoginPhoneInfo.newLoginPhoneInfo().build();
                        loginPhoneInfoBuild.setVendor(c26198O000000o.O0000Oo0());
                        loginPhoneInfoBuild.setChannelCode(c26198O000000o.O0000OOo());
                        loginPhoneInfoBuild.setDispatchFlag(c26198O000000o.O0000O0o());
                        loginPhoneInfoBuild.setProtocolName(c26198O000000o.O00000oO());
                        loginPhoneInfoBuild.setProtocolUrl(c26198O000000o.O00000oo());
                        loginPhoneInfoBuild.setPhoneNumber(c26198O000000o.O00000Oo());
                        oO0000o.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O00000o0(c26198O000000o.O00000o0()).O000000o(loginPhoneInfoBuild).O000000o(c26198O000000o.O00000o()).O000000o());
                        countDownLatch.countDown();
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                public void O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo o00000Oo) {
                    try {
                        oO0000o.O000000o(o00000Oo);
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
                public /* synthetic */ void onSuccess(O000000o.C26198O000000o c26198O000000o) {
                    try {
                        O000000o(c26198O000000o);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, O000000o);
            try {
                long j = this.O00000o0;
                if (j <= 5000) {
                    j = 5000;
                }
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                oO0000o.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e)));
            }
            return oO0000o;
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
    public /* synthetic */ OO0000o onTimeout() {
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
