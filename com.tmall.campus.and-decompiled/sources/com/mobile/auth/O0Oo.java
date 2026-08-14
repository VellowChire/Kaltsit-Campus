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
public class O0Oo implements TimeoutCallable<OO000OO> {
    private com.mobile.auth.gatewayauth.manager.O0000O0o O000000o;
    private O000000o.O00000Oo O00000Oo;
    private long O00000o;
    private String O00000o0;

    public O0Oo(com.mobile.auth.gatewayauth.manager.O0000O0o o0000O0o, String str, O000000o.O00000Oo o00000Oo, long j) {
        this.O000000o = o0000O0o;
        this.O00000Oo = o00000Oo;
        this.O00000o0 = str;
        this.O00000o = j;
    }

    public OO000OO O000000o() {
        try {
            OO000OO oo000oo = new OO000OO(true);
            oo000oo.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(ResultCode.CODE_ERROR_FUNCTION_TIME_OUT, "请求超时"));
            return oo000oo;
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

    public OO000OO O00000Oo() {
        try {
            com.mobile.auth.gatewayauth.utils.O00000o.O000000o().O000000o(this.O00000Oo.O00000Oo(), "doRequest", System.currentTimeMillis());
            com.mobile.auth.gatewayauth.manager.O000000o O000000o = this.O000000o.O000000o(this.O00000o0);
            if (Constant.VENDOR_CMCC.equals(this.O00000o0) && this.O000000o.O000000o()) {
                O000000o = this.O000000o.O000000o(Constant.VENDOR_NTCM);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final OO000OO oo000oo = new OO000OO(false);
            O000000o.O00000o0(new RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>() { // from class: com.mobile.auth.O0Oo.1
                public void O000000o(O000000o.C26198O000000o c26198O000000o) {
                    try {
                        oo000oo.O000000o(true);
                        LoginPhoneInfo loginPhoneInfoBuild = LoginPhoneInfo.newLoginPhoneInfo().build();
                        loginPhoneInfoBuild.setVendor(c26198O000000o.O0000Oo0());
                        loginPhoneInfoBuild.setChannelCode(c26198O000000o.O0000OOo());
                        loginPhoneInfoBuild.setDispatchFlag(c26198O000000o.O0000O0o());
                        loginPhoneInfoBuild.setProtocolName(c26198O000000o.O00000oO());
                        loginPhoneInfoBuild.setProtocolUrl(c26198O000000o.O00000oo());
                        loginPhoneInfoBuild.setPhoneNumber(c26198O000000o.O00000Oo());
                        oo000oo.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o().O00000o0(c26198O000000o.O00000o0()).O000000o(loginPhoneInfoBuild).O000000o(c26198O000000o.O00000o()).O000000o());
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
                        LoginPhoneInfo loginPhoneInfoBuild = LoginPhoneInfo.newLoginPhoneInfo().build();
                        if (o00000Oo.O0000OOo() != null) {
                            loginPhoneInfoBuild.setVendor(o00000Oo.O0000OOo().getVendor());
                        }
                        o00000Oo.O000000o(loginPhoneInfoBuild);
                        oo000oo.O000000o(o00000Oo);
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
            }, this.O00000Oo);
            try {
                long j = this.O00000o;
                if (j <= 5000) {
                    j = 5000;
                }
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                oo000oo.O000000o(com.mobile.auth.gatewayauth.manager.base.O00000Oo.O000000o(Constant.CODE_ERROR_UNKNOWN_FAIL, ExecutorManager.getErrorInfoFromException(e)));
            }
            return oo000oo;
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
    public /* synthetic */ OO000OO onTimeout() {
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
