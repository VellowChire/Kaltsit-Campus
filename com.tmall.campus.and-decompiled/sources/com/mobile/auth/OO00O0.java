package com.mobile.auth;

import android.text.TextUtils;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.ubixnow.ooooo.o0O0o;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class OO00O0 {
    private static volatile OO00O0 O000000o;
    private OO00OO O00000oO;
    private int O00000Oo = 0;
    private int O00000o0 = 3000;
    private int O00000o = 3000;

    public static OO00O0 O000000o() {
        try {
            if (O000000o == null) {
                synchronized (OO00O0.class) {
                    try {
                        if (O000000o == null) {
                            O000000o = new OO00O0();
                        }
                    } finally {
                    }
                }
            }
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

    public OO00O0 O000000o(int i) {
        try {
            this.O00000o0 = i;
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

    public OO00O0 O000000o(OO00OO oo00oo) {
        try {
            this.O00000oO = oo00oo;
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

    public OO00O0o O00000Oo() {
        OO00O0o oO00O0o;
        OO00OO oo00oo;
        try {
            oO00O0o = new OO00O0o();
            oo00oo = this.O00000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        if (oo00oo == null) {
            oO00O0o.O000000o("100008");
            oO00O0o.O00000Oo("请求参数为空");
            oO00O0o.O000000o(false);
            return oO00O0o;
        }
        if (TextUtils.isEmpty(oo00oo.getBaseUrl())) {
            oO00O0o.O000000o("100004");
            oO00O0o.O00000Oo("url 为空");
            oO00O0o.O000000o(false);
            return oO00O0o;
        }
        try {
            if (TextUtils.isEmpty(new URL(this.O00000oO.getBaseUrl()).getHost())) {
                oO00O0o.O000000o("100001");
                oO00O0o.O00000Oo("host 为空");
                oO00O0o.O000000o(false);
                return oO00O0o;
            }
            if (TextUtils.isEmpty(this.O00000oO.getMethod()) && TextUtils.isEmpty(this.O00000oO.getAction())) {
                oO00O0o.O000000o("100002");
                oO00O0o.O00000Oo("api 为空");
                oO00O0o.O000000o(false);
                return oO00O0o;
            }
            if (this.O00000oO.isSign() && TextUtils.isEmpty(this.O00000oO.getAccessKeySecret())) {
                oO00O0o.O000000o("100003");
                oO00O0o.O00000Oo("未设置secretkey");
                oO00O0o.O000000o(false);
                return oO00O0o;
            }
            try {
                this.O00000oO.setRequestMethod("POST");
                this.O00000Oo = 0;
                String strO000000o = this.O00000oO.getBaseUrl().startsWith("https://") ? OO000o0.O000000o(this.O00000oO, this.O00000o0, this.O00000o) : OO000o0.O000000o(this.O00000oO, this.O00000o0, this.O00000o, this.O00000Oo);
                if (TextUtils.isEmpty(strO000000o) || "{}".equals(strO000000o)) {
                    oO00O0o.O000000o("100007");
                    oO00O0o.O00000Oo("数据返回错误");
                    oO00O0o.O000000o(false);
                } else {
                    oO00O0o.O000000o(o0O0o.OooO0O0);
                    oO00O0o.O00000Oo("请求成功");
                    oO00O0o.O000000o(true);
                    oO00O0o.O00000o0(strO000000o);
                }
                return oO00O0o;
            } catch (IOException e) {
                e.printStackTrace();
                oO00O0o.O000000o("100006");
                oO00O0o.O00000Oo(e.getLocalizedMessage());
                oO00O0o.O000000o(false);
                return oO00O0o;
            }
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            oO00O0o.O000000o("100001");
            oO00O0o.O00000Oo("host 为空");
            oO00O0o.O000000o(false);
            return oO00O0o;
        }
        ExceptionProcessor.processException(th);
        return null;
    }
}
