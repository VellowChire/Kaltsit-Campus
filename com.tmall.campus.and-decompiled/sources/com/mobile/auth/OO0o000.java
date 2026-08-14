package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javax.crypto.Cipher;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class OO0o000 {
    public OO0o00 O00000Oo;
    private ExecutorService O00000o0 = Executors.newSingleThreadExecutor();
    public ScheduledExecutorService O000000o = Executors.newScheduledThreadPool(1);

    public static String O000000o(Context context) {
        String string = "";
        try {
            try {
                String strO00000o0 = OOO0oO.O00000o0();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                String string2 = sb.toString();
                String strO00000Oo = OOO00O0.O00000Oo();
                String packageName = context.getPackageName();
                String strO0000O0o = OOO0o00.O0000O0o();
                String strO000000o = OOO0o00.O000000o();
                String strO000000o2 = OOO0o00.O000000o(strO0000O0o, strO000000o.substring(0, 16), strO000000o.substring(16, 32));
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(OO0Oo0.O00000Oo("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCVc1ecjpc5k7TkabF935iQONDZ0/E5XWPVv9FEsI59XTRW0+BCMK1MODRSWMvHFrPMh9ZilnRr7qXuAKCBEynQEghmpIVvMYhFu48FAI9bKfkI5lKuQK+tc4X0+zTbNrpedNoKXK4C7dDjTETBH6prwWE9j5WsAf0gbjUbIs3FxwIDAQAB")));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, publicKeyGeneratePublic);
                String strO000000o3 = OO0Oo0.O000000o(cipher.doFinal(strO000000o.getBytes()));
                String strO000000o4 = OOO0o00.O000000o(context, context.getPackageName(), OOO00O0.O00000Oo);
                String strO00000Oo2 = OOO0oO.O00000Oo();
                if (!TextUtils.isEmpty(strO00000Oo2)) {
                    strO00000Oo2 = "0";
                }
                String str = strO000000o4 + "\n" + strO00000o0 + "\n" + XStateConstants.VALUE_SSR_PV + "\njson\n" + strO00000Oo2 + "\n" + packageName + "\n" + strO000000o2 + "\n" + strO00000Oo + "\n" + strO000000o3 + "\n" + string2;
                String strO000000o5 = OOO0o00.O000000o(str.replaceAll("\n", ""));
                OOO0OO0.O000000o("unSignDebugInfo=".concat(str));
                String strO000000o6 = OO0Oo0.O000000o(strO000000o2);
                String strO000000o7 = OO0Oo0.O000000o(strO000000o3);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("androidMd5", strO000000o4);
                jSONObject.put(StrategyEventDBModel.COLUMN_API_KEY, strO00000o0);
                jSONObject.put("apiVersion", XStateConstants.VALUE_SSR_PV);
                jSONObject.put("format", "json");
                jSONObject.put(ProtocolConst.KEY_OPERATOR, strO00000Oo2);
                jSONObject.put("packName", packageName);
                jSONObject.put("privateIp", strO000000o6);
                jSONObject.put("sdkVersion", strO00000Oo);
                jSONObject.put("secretKey", strO000000o7);
                jSONObject.put("timeStamp", string2);
                jSONObject.put("sign", strO000000o5);
                string = jSONObject.toString();
                OOO0OO0.O00000o0("getPreCheckParam_CU_Oath: param ok  \n");
                return string;
            } catch (Exception e) {
                e.printStackTrace();
                return string;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static /* synthetic */ void O000000o(OO0o000 oO0o000) {
        try {
            try {
                ScheduledExecutorService scheduledExecutorService = oO0o000.O000000o;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    oO0o000.O000000o = null;
                    return;
                }
                return;
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
                return;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
        ExceptionProcessor.processException(th);
    }

    public final void O000000o(final Context context, final int i, final Object obj, final OO0o0 oO0o0) {
        try {
            synchronized (this) {
                try {
                    this.O00000o0.submit(new Runnable() { // from class: com.mobile.auth.OO0o000.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                try {
                                    String str = "";
                                    int i2 = i;
                                    if (i2 != 2) {
                                        oO0o0.O000000o(i2, 410009, "410009no this type");
                                    } else {
                                        str = OOO0oO.O000000o() + OOO0O0O.O000000o(OO0o000.O000000o(context), "&");
                                    }
                                    OO0o oO0o = new OO0o();
                                    Context context2 = context;
                                    HashMap<String, String> map = new HashMap<>();
                                    map.put("user-agent", "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1");
                                    map.put(XStateConstants.KEY_NETTYPE, "2");
                                    map.put("os", "android");
                                    map.put("Accept", "*/*");
                                    String strO000000o = oO0o.O000000o(context2, str, map, obj);
                                    if (OOO0oO.O0000OOo() == 1) {
                                        try {
                                            OOO00Oo.O000000o().O00000Oo();
                                            OOO0OO0.O00000o0("\n  WIFI + 流量 \n call releaseNetwork() \n");
                                        } catch (Exception unused) {
                                            OOO0OO0.O00000Oo();
                                        }
                                    }
                                    if (TextUtils.isEmpty(strO000000o)) {
                                        oO0o0.O000000o(i, 410002, "网络请求响应为空");
                                    } else {
                                        oO0o0.O000000o(i, 1, strO000000o);
                                    }
                                } catch (Throwable th) {
                                    ExceptionProcessor.processException(th);
                                }
                            } catch (Exception unused2) {
                                OOO0OO0.O00000Oo();
                            }
                        }
                    });
                } catch (Exception e) {
                    oO0o0.O000000o(i, 410009, "410009" + e.getMessage());
                }
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
