package com.mobile.auth;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.mobile.auth.O000OO0o;
import com.mobile.auth.O000o00;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class O0000o0 {
    private static final String O000000o = "O0000o0";

    /* JADX INFO: renamed from: com.mobile.auth.O0000o0$3 */
    public class C167423 extends O000o00.O000000o {
        final /* synthetic */ Context O000000o;
        final /* synthetic */ String O00000Oo;
        final /* synthetic */ String O00000o;
        final /* synthetic */ String O00000o0;
        final /* synthetic */ String O00000oO;
        final /* synthetic */ String O00000oo;
        final /* synthetic */ O00000Oo O0000O0o;

        public C167423(Context context, String str, String str2, String str3, String str4, String str5, O00000Oo o00000Oo) {
            this.O000000o = context;
            this.O00000Oo = str;
            this.O00000o0 = str2;
            this.O00000o = str3;
            this.O00000oO = str4;
            this.O00000oo = str5;
            this.O0000O0o = o00000Oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (new O000OO0o().O000000o(this.O000000o, "https://id6.me/auth/preauth.do")) {
                    if (O000000o()) {
                        return;
                    }
                    String strO000000o = O0000o0.O000000o(O0000o0.this, this.O000000o, this.O00000Oo, this.O00000o0, this.O00000o, null, this.O00000oO, this.O00000oo);
                    if (O000000o()) {
                    } else {
                        O000000o.O00000Oo(this.O000000o, strO000000o, this.O00000oo, this.O0000O0o);
                    }
                } else if (O000000o()) {
                } else {
                    O000000o.O00000Oo(this.O000000o, O000Oo0.O000000o(80800, "WIFI切换超时"), this.O00000oo, this.O0000O0o);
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

    public static /* synthetic */ String O000000o() {
        try {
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

    public static String O000000o(Context context, String str, String str2, Network network) {
        try {
            return O00000o0(context, O000OO00.O000000o(context, str, network), str2, network);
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

    private String O000000o(Context context, String str, String str2, String str3, Network network, String str4, String str5) {
        try {
            new O000OOo();
            String strO00000Oo = O00000Oo();
            String strO000000o = O000OOOo.O000000o(context, str, str2, str3, strO00000Oo);
            String str6 = O000000o;
            O000000o.O000000o(str6, "request params : " + strO000000o);
            O000OOo o000OOoO000000o = O000OO00.O000000o(context, O000OO.O0000Oo(context), strO000000o, network, str4, str5, true);
            if (o000OOoO000000o.O00000o) {
                o000OOoO000000o = O000OO00.O000000o(context, o000OOoO000000o.O00000oO.equals("2") ? "https://card.e.189.cn/auth/preauth.do" : "https://id6.me/auth/preauth.do", strO000000o, network, str4, str5, false);
            }
            O000000o.O000000o(str6, "request result : " + o000OOoO000000o.O00000Oo);
            String strO00000Oo2 = O00000Oo(context, o000OOoO000000o.O00000Oo, strO00000Oo, network);
            o000OOoO000000o.O00000Oo = strO00000Oo2;
            if (TextUtils.isEmpty(strO00000Oo2)) {
                o000OOoO000000o.O00000Oo = "{\"result\":80001,\"msg\":\"请求异常\"}";
                return "{\"result\":80001,\"msg\":\"请求异常\"}";
            }
            O0000Oo.O000000o(str5, o000OOoO000000o.O00000Oo, strO000000o);
            return o000OOoO000000o.O00000Oo;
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

    private static String O000000o(Context context, List<String> list, String str, Network network) {
        String strO000000o;
        JSONObject jSONObject;
        for (int i = 0; i < list.size(); i++) {
            try {
                try {
                    list.get(i);
                    TextUtils.isEmpty(list.get(i));
                    strO000000o = O000000o(context, list.get(i), str, network);
                    try {
                        jSONObject = !TextUtils.isEmpty(strO000000o) ? new JSONObject(strO000000o) : null;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (jSONObject != null && jSONObject.getInt("result") == 0) {
                    return strO000000o;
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
        return null;
    }

    public static /* synthetic */ String O000000o(O0000o0 o0000o0, Context context, String str, String str2, String str3, Network network, String str4, String str5) {
        try {
            return o0000o0.O000000o(context, str, str2, str3, network, str4, str5);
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

    public static String O000000o(String str, String str2) {
        try {
            return O000O0OO.O00000Oo(str, str2);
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

    private void O000000o(final Context context, final String str, final O000o00.O000000o o000000o, final int i, final O00000Oo o00000Oo) {
        try {
            final Future futureO00000Oo = O000o00.O000000o().O00000Oo(o000000o);
            O000o00.O000000o().O000000o(new Runnable() { // from class: com.mobile.auth.O0000o0.4
                @Override // java.lang.Runnable
                public void run() {
                    Future future;
                    Future future2;
                    try {
                        try {
                            futureO00000Oo.get(i, TimeUnit.MILLISECONDS);
                            future2 = futureO00000Oo;
                        } catch (Throwable th) {
                            try {
                                ExceptionProcessor.processException(th);
                                return;
                            } catch (Throwable th2) {
                                ExceptionProcessor.processException(th2);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            o000000o.O000000o(true);
                            if (th3 instanceof TimeoutException) {
                                O0000Oo.O000000o(str, "{\"result\":80000,\"msg\":\"请求超时\"}", "");
                                O0000Oo.O000000o(str).O0000OOo("submitOnTimeoutInterrupted()");
                                O000000o.O00000Oo(context, "{\"result\":80000,\"msg\":\"请求超时\"}", str, o00000Oo);
                            } else {
                                O0000Oo.O000000o(str, "{\"result\":80001,\"msg\":\"请求异常\"}", "");
                                O0000Oo.O000000o(str).O0000OOo("submitOnTimeoutInterrupted other exception : " + th3.getMessage());
                                O000000o.O000000o(O0000o0.O000000o(), "submitOnTimeoutInterrupted other exception", th3);
                                O000000o.O00000Oo(context, "{\"result\":80001,\"msg\":\"请求异常\"}", str, o00000Oo);
                            }
                            Future future3 = futureO00000Oo;
                            if (future3 == null || future3.isDone()) {
                                return;
                            } else {
                                future = futureO00000Oo;
                            }
                        } catch (Throwable th4) {
                            Future future4 = futureO00000Oo;
                            if (future4 != null && !future4.isDone()) {
                                futureO00000Oo.cancel(true);
                            }
                            throw th4;
                        }
                    }
                    if (future2 == null || future2.isDone()) {
                        return;
                    }
                    future = futureO00000Oo;
                    future.cancel(true);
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

    private String O00000Oo() {
        try {
            String string = UUID.randomUUID().toString();
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            String strReplace = string.replace("-", "");
            return strReplace.length() >= 16 ? strReplace.substring(0, 16) : strReplace;
        } catch (Throwable th) {
            try {
                O000000o.O000000o(O000000o, "generateAesKey error", th);
                return "";
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return null;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return null;
                }
            }
        }
    }

    private String O00000Oo(Context context, String str, String str2, Network network) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("result");
                String strOptString = jSONObject.optString("data");
                if ((iOptInt == 0 || iOptInt == 30002) && !TextUtils.isEmpty(strOptString)) {
                    String strO000000o = O000000o(strOptString, str2);
                    if (!TextUtils.isEmpty(strO000000o)) {
                        try {
                            jSONObject.put("data", new JSONObject(strO000000o));
                        } catch (JSONException e) {
                            e.printStackTrace();
                            jSONObject.put("data", strO000000o);
                        }
                        if (iOptInt != 30002) {
                            return jSONObject.toString();
                        }
                        JSONObject jSONObject2 = (JSONObject) jSONObject.opt("data");
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("urls");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                arrayList.add(jSONArrayOptJSONArray.getString(i));
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return null;
                        }
                        return O000000o(context, arrayList, str2, network);
                    }
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                O000000o.O000000o(O000000o, "decryptResult error", th);
                return null;
            }
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return null;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        }
    }

    private static String O00000o0(Context context, String str, String str2, Network network) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("result");
                String strOptString = jSONObject.optString("data");
                if (iOptInt == 0 && !TextUtils.isEmpty(strOptString)) {
                    String strO000000o = O000000o(strOptString, str2);
                    if (!TextUtils.isEmpty(strO000000o)) {
                        try {
                            jSONObject.put("data", new JSONObject(strO000000o));
                        } catch (JSONException e) {
                            e.printStackTrace();
                            jSONObject.put("data", strO000000o);
                        }
                    }
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                O000000o.O000000o(O000000o, "decryptResult error", th);
                return null;
            }
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return null;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        }
    }

    public void O000000o(final Context context, final String str, final String str2, final String str3, final O00000Oo o00000Oo) {
        try {
            int i = O000000o.O00000Oo;
            if (i <= 0) {
                i = 10000;
            }
            final String strO000000o = O000O00o.O000000o();
            final String strO000000o2 = O000O00o.O000000o(context);
            O0000Oo.O000000o(strO000000o).O000000o(str).O00000Oo(strO000000o2).O00000o("preauth").O00000o0(O000OO.O00000oo(context)).O0000Oo0(context.getPackageName());
            O000000o(context, strO000000o, new O000o00.O000000o() { // from class: com.mobile.auth.O0000o0.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strO000000o3 = O0000o0.O000000o(O0000o0.this, context, str, str2, str3, null, strO000000o2, strO000000o);
                        if (O000000o()) {
                            return;
                        }
                        O000000o.O00000Oo(context, strO000000o3, strO000000o, o00000Oo);
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            }, i, o00000Oo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000Oo(final Context context, final String str, final String str2, final String str3, final O00000Oo o00000Oo) {
        try {
            int i = O000000o.O00000Oo;
            if (i <= 0) {
                i = 10000;
            }
            final String strO000000o = O000O00o.O000000o();
            final String strO000000o2 = O000O00o.O000000o(context);
            O0000Oo.O000000o(strO000000o).O000000o(str).O00000Oo(strO000000o2).O00000o("preauth").O00000o0(O000OO.O00000oo(context)).O0000Oo0(context.getPackageName());
            O000OO0o o000OO0o = new O000OO0o();
            o000OO0o.O000000o(context, new O000OO0o.O000000o() { // from class: com.mobile.auth.O0000o0.2
                private boolean O0000Oo0 = false;
                private boolean O0000Oo = false;

                @Override // com.mobile.auth.O000OO0o.O000000o
                public synchronized void O000000o() {
                    try {
                        this.O0000Oo0 = true;
                        if (!this.O0000Oo) {
                            O0000Oo.O000000o(strO000000o, "{\"result\":80000,\"msg\":\"请求超时\"}", "");
                            O000000o.O00000Oo(context, "{\"result\":80000,\"msg\":\"请求超时\"}", strO000000o, o00000Oo);
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }

                @Override // com.mobile.auth.O000OO0o.O000000o
                public synchronized void O000000o(int i2, String str4, long j) {
                    try {
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                    if (!this.O0000Oo0 && !this.O0000Oo) {
                        this.O0000Oo = true;
                        O0000Oo.O000000o(strO000000o).O0000OOo("switchToMobile_L  onFail()  expendTime : " + j).O000000o(i2).O00000oo(str4).O00000Oo(j);
                        O000000o.O00000Oo(context, O000Oo0.O000000o(i2, str4), strO000000o, o00000Oo);
                        O000000o.O000000o(O0000o0.O000000o(), "Switching network failed (L), errorMsg :" + str4 + " , expendTime ：" + j);
                    }
                }

                @Override // com.mobile.auth.O000OO0o.O000000o
                public void O000000o(Network network, long j) {
                    try {
                        O000000o.O000000o(O0000o0.O000000o(), "Switching network successfully (L) , expendTime ：" + j);
                        if (!this.O0000Oo0 && !this.O0000Oo) {
                            O0000Oo.O000000o(strO000000o).O00000Oo(j);
                            String strO000000o3 = O0000o0.O000000o(O0000o0.this, context, str, str2, str3, network, strO000000o2, strO000000o);
                            synchronized (this) {
                                try {
                                    if (!this.O0000Oo0 && !this.O0000Oo) {
                                        this.O0000Oo = true;
                                        O000000o.O00000Oo(context, strO000000o3, strO000000o, o00000Oo);
                                    }
                                } finally {
                                }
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
            });
            o000OO0o.O000000o(i);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
