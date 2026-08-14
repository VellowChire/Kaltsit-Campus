package com.mobile.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.manager.O000000o;
import com.mobile.auth.gatewayauth.manager.RequestCallback;
import com.mobile.auth.gatewayauth.model.MonitorStruct;
import com.nirvana.tools.core.ExecutorManager;

/* JADX INFO: loaded from: classes5.dex */
public class O0o0 extends com.mobile.auth.gatewayauth.manager.O000000o {
    private volatile String O0000Oo0;

    public O0o0(Context context, com.mobile.auth.gatewayauth.manager.O00000o o00000o) {
        super(context, o00000o, Constant.VENDOR_CMCC, null);
    }

    public static /* synthetic */ Context O000000o(O0o0 o0o0) {
        try {
            return o0o0.O00000o;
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

    public static /* synthetic */ void O000000o(O0o0 o0o0, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o0.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(O0o0 o0o0, String str, String str2, String str3, boolean z, String str4, MonitorStruct monitorStruct) {
        try {
            o0o0.O000000o(str, str2, str3, z, str4, monitorStruct);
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
            if (com.mobile.auth.gatewayauth.utils.O00000Oo.O00000oo(this.O00000o)) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.O00000o.getApplicationContext().getSystemService("connectivity");
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                builder.addTransportType(0);
                connectivityManager.requestNetwork(builder.build(), new ConnectivityManager.NetworkCallback() { // from class: com.mobile.auth.O0o0.1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(final Network network) {
                        try {
                            ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.mobile.auth.O0o0.1.1
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v10, types: [com.mobile.auth.gatewayauth.model.MonitorStruct] */
                                /* JADX WARN: Type inference failed for: r0v15, types: [com.mobile.auth.gatewayauth.model.MonitorStruct] */
                                /* JADX WARN: Type inference failed for: r3v10 */
                                /* JADX WARN: Type inference failed for: r3v11 */
                                /* JADX WARN: Type inference failed for: r3v12 */
                                /* JADX WARN: Type inference failed for: r3v3 */
                                /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
                                /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
                                /* JADX WARN: Type inference failed for: r3v7 */
                                /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
                                /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0123 -> B:33:0x0154). Please report as a decompilation issue!!! */
                                /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:23:0x00fd
                                    	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
                                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                                    	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                                    */
                                @Override // java.lang.Runnable
                                public void run() {
                                    /*
                                        Method dump skipped, instruction units count: 341
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.mobile.auth.O0o0.C167831.AnonymousClass1.run():void");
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
                });
            } else {
                monitorStruct.setSuccess(false);
                monitorStruct.setCarrierFailedResultData("号码解析失败");
                O000000o(requestCallback, Constant.CODE_ERROR_UNKNOWN_FAIL, "JSON转换失败", "", Constant.VENDOR_CMCC, monitorStruct, str);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ String O00000Oo(O0o0 o0o0) {
        try {
            return o0o0.O000000o;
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

    public static /* synthetic */ void O00000Oo(O0o0 o0o0, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o0.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O00000o(O0o0 o0o0, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o0.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ String O00000o0(O0o0 o0o0) {
        try {
            return o0o0.O0000Oo0;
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

    public static /* synthetic */ void O00000o0(O0o0 o0o0, RequestCallback requestCallback, String str, String str2, String str3, String str4, MonitorStruct monitorStruct, String str5) {
        try {
            o0o0.O000000o((RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo>) requestCallback, str, str2, str3, str4, monitorStruct, str5);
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
            this.O0000Oo0 = str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    public void O000000o(String str, String str2) {
        try {
            super.O000000o(str, str2);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    @Override // com.mobile.auth.gatewayauth.manager.O000000o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String O00000Oo(String str, String str2) {
        byte b;
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 1507426) {
                b = (iHashCode == 46730163 && str.equals("10002")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("1003")) {
                b = 1;
            }
            return b != 0 ? b != 1 ? str2 : Constant.CODE_ERROR_NO_MOBILE_NETWORK_FAIL : "600025";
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
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_CODE);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_NTCM);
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
            monitorStruct.setAction(Constant.ACTION_CMCC_LOGIN_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_NTCM);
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
    public synchronized void O00000oo(RequestCallback<O000000o.C26198O000000o, com.mobile.auth.gatewayauth.manager.base.O00000Oo> requestCallback, O000000o.O00000Oo o00000Oo) {
        try {
            MonitorStruct monitorStruct = new MonitorStruct();
            monitorStruct.putApiParam("timeout", String.valueOf(this.O00000o0));
            monitorStruct.setSessionId(o00000Oo.O00000o0());
            monitorStruct.setRequestId(o00000Oo.O00000Oo());
            monitorStruct.setStartTime(System.currentTimeMillis());
            monitorStruct.setAction(Constant.ACTION_CMCC_AUTH_TOKEN);
            monitorStruct.setVendorKey(Constant.VENDOR_CMCC);
            monitorStruct.setVendorSubKey(Constant.VENDOR_NTCM);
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
}
