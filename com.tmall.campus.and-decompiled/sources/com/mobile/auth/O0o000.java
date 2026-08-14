package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.O000000o;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.mobile.auth.gatewayauth.model.ctcctoken.CTCCTokenRet;
import com.mobile.auth.gatewayauth.model.ctcctoken.Data;
import com.nirvana.tools.core.ExecutorManager;

/* JADX INFO: loaded from: classes5.dex */
public class O0o000 extends com.mobile.auth.gatewayauth.manager.O000000o {
    private volatile String O0000Oo;
    private O00000o0 O0000Oo0;

    public O0o000(Context context, com.mobile.auth.gatewayauth.manager.O00000o o00000o) {
        super(context, o00000o, Constant.VENDOR_CTCC, null);
        this.O0000Oo0 = new O00000o0() { // from class: com.mobile.auth.O0o000.1
            @Override // com.mobile.auth.O00000o0
            public void O000000o(String str, String str2) {
                try {
                    O0o000.O000000o(O0o000.this).O000000o(str, str2);
                } catch (Throwable th) {
                    try {
                        ExceptionProcessor.processException(th);
                    } catch (Throwable th2) {
                        ExceptionProcessor.processException(th2);
                    }
                }
            }

            @Override // com.mobile.auth.O00000o0
            public void O000000o(String str, String str2, Throwable th) {
                try {
                    if (th != null) {
                        O0o000.O00000Oo(O0o000.this).O00000o0(str, str2, ExecutorManager.getErrorInfoFromException(th));
                    } else {
                        O0o000.O00000o0(O0o000.this).O00000o0(str, str2);
                    }
                } catch (Throwable th2) {
                    try {
                        ExceptionProcessor.processException(th2);
                    } catch (Throwable th3) {
                        ExceptionProcessor.processException(th3);
                    }
                }
            }
        };
    }

    public static /* synthetic */ O0Oo000 O000000o(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O000000o(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(O0o000 o0o000, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            o0o000.O000000o(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private synchronized void O000000o(final RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, final MonitorStruct monitorStruct, final String str) {
        try {
            O000000o.O000000o((int) this.O00000o0, (int) this.O00000o0, (int) this.O00000o0, this.O0000Oo0);
            O000000o.O000000o(this.O00000o, this.O000000o, this.O00000Oo, new O00000Oo() { // from class: com.mobile.auth.O0o000.2
                @Override // com.mobile.auth.O00000Oo
                public void O000000o(String str2) {
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (!TextUtils.isEmpty("")) {
                            O0o000.O00000o(O0o000.this).O000000o("ctcc：", "getLoginInfo:", str2);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            O0o000.O000000o(O0o000.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CTCC 获得的手机授权码结果为空", "", Constant.VENDOR_CTCC, monitorStruct, str);
                            return;
                        }
                        try {
                            CTCCTokenRet cTCCTokenRetFromJson = CTCCTokenRet.fromJson(str2);
                            if (cTCCTokenRetFromJson != null) {
                                monitorStruct.setCarrierTraceId(cTCCTokenRetFromJson.getReqId());
                                if (cTCCTokenRetFromJson.getResult() != 0 || cTCCTokenRetFromJson.getData() == null) {
                                    O0o000.O00000o(O0o000.this, requestCallback, String.valueOf(cTCCTokenRetFromJson.getResult()), cTCCTokenRetFromJson.getMsg(), str2, Constant.VENDOR_CTCC, monitorStruct, str);
                                    return;
                                }
                                Data data = cTCCTokenRetFromJson.getData();
                                String number = data.getNumber();
                                String accessCode = data.getAccessCode();
                                if (TextUtils.isEmpty(number)) {
                                    O0o000.O00000o0(O0o000.this, requestCallback, String.valueOf(cTCCTokenRetFromJson.getResult()), cTCCTokenRetFromJson.getMsg(), str2, Constant.VENDOR_CTCC, monitorStruct, str);
                                    return;
                                }
                                requestCallback.onSuccess(O000000o.C26198O000000o.O000000o().O000000o(number).O00000o0(Constant.CTCC_PROTOCOL).O00000o(Constant.CTCC_PROTOCOL_URL).O00000Oo(accessCode).O00000oO(O0o000.O00000oo(O0o000.this)).O000000o(true ^ TextUtils.isEmpty(O0o000.O00000oo(O0o000.this))).O000000o(System.currentTimeMillis() + ((long) (data.getExpiredTime() * 1000))).O000000o());
                                monitorStruct.setPhoneNumber(number);
                                monitorStruct.setAccessCode(accessCode);
                                O0o000.O000000o(O0o000.this, String.valueOf(cTCCTokenRetFromJson.getResult()), "", "", true, Constant.VENDOR_CTCC, monitorStruct);
                            }
                        } catch (Exception e) {
                            O0o000.O00000oO(O0o000.this).O00000o("CTCCValidManager init exception:", ExecutorManager.getErrorInfoFromException(e));
                            O0o000.O00000Oo(O0o000.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "JSON转换失败", str2, Constant.VENDOR_CTCC, monitorStruct, str);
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

    public static /* synthetic */ O0Oo000 O00000Oo(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O00000Oo(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000Oo(O0o000 o0o000, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            o0o000.O000000o(str, str2, str3, z, str4, monitorStruct);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000o(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O00000o(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000o0(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O00000o0(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O00000oO(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O00000oO(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ String O00000oo(O0o000 o0o000) {
        try {
            return o0o000.O0000Oo;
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

    public static /* synthetic */ void O00000oo(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O0000O0o(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O0000O0o(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ O0Oo000 O0000OOo(O0o000 o0o000) {
        try {
            return o0o000.O0000OOo;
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

    public static /* synthetic */ void O0000OOo(O0o000 o0o000, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o000.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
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
            this.O0000Oo = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O000000o(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String O00000Oo(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                int i = Integer.parseInt(str);
                if (i >= 10000 && i <= 40000) {
                    return str2;
                }
            } catch (Exception unused) {
            }
            switch (str) {
                case "-10002":
                    return "600025";
                case "80000":
                case "80005":
                case "80800":
                case "-8003":
                case "-720002":
                    return ResultCode.CODE_ERROR_FUNCTION_TIME_OUT;
                case "-8100":
                case "80003":
                case "80004":
                case "-8004":
                    return Constant.CODE_ERROR_NO_MOBILE_NETWORK_FAIL;
                case "-6":
                case "-20005":
                    return ResultCode.CODE_ERROR_OPEATOR_APPID_ERROR;
                default:
                    return str2;
            }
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

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000o(RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CTCC_LOGIN_CODE);
            monitorStruct.setVendorKey(Constant.VENDOR_CTCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_CTCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            O000000o(requestCallback, monitorStruct, ResultCode.CODE_GET_MASK_FAIL);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O00000o0() {
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000oO(RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CTCC_LOGIN_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CTCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_CTCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            O000000o(requestCallback, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public synchronized void O00000oo(final RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            final MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CTCC_AUTH_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CTCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_CTCC_TYPE1);
            monitorStruct.setNetworkType(com.mobile.auth.gatewayauth.utils.O00000Oo.O000000o(this.O00000o, true));
            O000000o.O000000o((int) this.O00000o0, (int) this.O00000o0, (int) this.O00000o0, this.O0000Oo0);
            O000000o.O000000o(this.O00000o, this.O000000o, this.O00000Oo, new O00000Oo() { // from class: com.mobile.auth.O0o000.3
                @Override // com.mobile.auth.O00000Oo
                public void O000000o(String str) {
                    try {
                        monitorStruct.setCarrierReturnTime(System.currentTimeMillis());
                        if (!TextUtils.isEmpty("")) {
                            O0o000.O0000O0o(O0o000.this).O000000o("ctcc：", "getVerifyInfo:", str);
                        }
                        if (TextUtils.isEmpty(str)) {
                            O0o000.O00000oO(O0o000.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "CTCC 获得认证Token结果为空", "", Constant.VENDOR_CTCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                            return;
                        }
                        try {
                            CTCCTokenRet cTCCTokenRetFromJson = CTCCTokenRet.fromJson(str);
                            if (cTCCTokenRetFromJson != null) {
                                monitorStruct.setCarrierTraceId(cTCCTokenRetFromJson.getReqId());
                                if (cTCCTokenRetFromJson.getResult() != 0 || cTCCTokenRetFromJson.getData() == null) {
                                    O0o000.O0000OOo(O0o000.this, requestCallback, String.valueOf(cTCCTokenRetFromJson.getResult()), cTCCTokenRetFromJson.getMsg(), str, Constant.VENDOR_CTCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                                    return;
                                }
                                Data data = cTCCTokenRetFromJson.getData();
                                String accessCode = data.getAccessCode();
                                if (TextUtils.isEmpty(accessCode)) {
                                    O0o000.O0000O0o(O0o000.this, requestCallback, String.valueOf(cTCCTokenRetFromJson.getResult()), cTCCTokenRetFromJson.getMsg(), str, Constant.VENDOR_CTCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
                                    return;
                                }
                                monitorStruct.setAccessCode(accessCode);
                                O0o000.O00000Oo(O0o000.this, String.valueOf(cTCCTokenRetFromJson.getResult()), cTCCTokenRetFromJson.getMsg(), "", true, Constant.VENDOR_CTCC, monitorStruct);
                                requestCallback.onSuccess(O000000o.C26198O000000o.O000000o().O00000Oo(accessCode).O000000o(true ^ TextUtils.isEmpty(O0o000.O00000oo(O0o000.this))).O00000oO(O0o000.O00000oo(O0o000.this)).O000000o(System.currentTimeMillis() + ((long) (data.getExpiredTime() * 1000))).O000000o());
                            }
                        } catch (Exception e) {
                            O0o000.O0000OOo(O0o000.this).O00000o("CTCCValidManager init exception:", ExecutorManager.getErrorInfoFromException(e));
                            O0o000.O00000oo(O0o000.this, requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "JSON转换失败", str, Constant.VENDOR_CTCC, monitorStruct, ResultCode.CODE_GET_TOKEN_FAIL);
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
}
