package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16667e {

    /* JADX INFO: renamed from: a */
    public int f62054a;

    /* JADX INFO: renamed from: b */
    public String f62055b = String.valueOf(-1);

    /* JADX INFO: renamed from: c */
    public String f62056c = "";

    /* JADX INFO: renamed from: d */
    public String f62057d = "";

    /* JADX INFO: renamed from: e */
    public int f62058e = -1;

    /* JADX INFO: renamed from: f */
    public String f62059f = "";

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f62060a;

        /* JADX INFO: renamed from: b */
        public String f62061b;

        /* JADX INFO: renamed from: c */
        public String f62062c;

        public a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.isNull("code")) {
                    m73052a(jSONObject.getString("code"));
                }
                if (!jSONObject.isNull("message")) {
                    m73053b(jSONObject.getString("message"));
                }
                if (jSONObject.isNull("value")) {
                    return;
                }
                m73054c(jSONObject.getString("value"));
            } catch (JSONException e) {
                DebugLogger.m72305e("SecurityMessage", "covert json error " + e.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public String m73051a() {
            return this.f62062c;
        }

        /* JADX INFO: renamed from: a */
        public void m73052a(String str) {
            this.f62060a = str;
        }

        /* JADX INFO: renamed from: b */
        public void m73053b(String str) {
            this.f62061b = str;
        }

        /* JADX INFO: renamed from: c */
        public void m73054c(String str) {
            this.f62062c = str;
        }

        public String toString() {
            return "PublicKeyStatus{code='" + this.f62060a + DinamicTokenizer.TokenSQ + ", message='" + this.f62061b + DinamicTokenizer.TokenSQ + ", publicKey='" + this.f62062c + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m73036a(MessageV3 messageV3) {
        JSONObject jSONObject;
        String notificationMessage = messageV3.getNotificationMessage();
        String string = null;
        try {
            try {
                if (!TextUtils.isEmpty(notificationMessage)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(notificationMessage).getJSONObject("data");
                        if (!jSONObject2.isNull("extra")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("extra");
                            if (!jSONObject3.isNull("se")) {
                                string = jSONObject3.getString("se");
                            }
                        }
                    } catch (JSONException e) {
                        DebugLogger.m72305e("SecurityMessage", "parse notification message error " + e.getMessage());
                        if (TextUtils.isEmpty(null)) {
                            jSONObject = new JSONObject(notificationMessage);
                            string = jSONObject.getString("se");
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        jSONObject = new JSONObject(notificationMessage);
                        string = jSONObject.getString("se");
                    }
                }
            } catch (Throwable th) {
                if (TextUtils.isEmpty(null)) {
                    try {
                        new JSONObject(notificationMessage).getString("se");
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
        DebugLogger.m72307i("SecurityMessage", "encrypt message " + string);
        return string;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73037a(String str, MessageV3 messageV3) {
        String str2;
        C16667e c16667eM73038e = m73038e(str);
        DebugLogger.m72305e("SecurityMessage", "securityMessage " + c16667eM73038e);
        if (System.currentTimeMillis() / 1000 > c16667eM73038e.m73039a()) {
            str2 = "message expire";
        } else if (!messageV3.getTitle().contains(c16667eM73038e.m73045c())) {
            str2 = "invalid title";
        } else if (!messageV3.getContent().contains(c16667eM73038e.m73047d())) {
            str2 = "invalid content";
        } else if (!String.valueOf(-1).equals(c16667eM73038e.m73042b()) && !c16667eM73038e.m73042b().equals(messageV3.getTaskId())) {
            str2 = "invalid taskId";
        } else {
            if (c16667eM73038e.m73049e() != -1) {
                int iM73049e = c16667eM73038e.m73049e();
                if (iM73049e == 1) {
                    if (!messageV3.getActivity().contains(c16667eM73038e.m73050f())) {
                        str2 = "invalid click activity";
                    }
                    return true;
                }
                if (iM73049e == 2) {
                    if (!messageV3.getWebUrl().contains(c16667eM73038e.m73050f())) {
                        str2 = "invalid web url";
                    }
                    return true;
                }
                if (iM73049e == 3 && !MzPushMessage.fromMessageV3(messageV3).getSelfDefineContentString().contains(c16667eM73038e.m73050f())) {
                    str2 = "invalid self define";
                }
                return true;
            }
            str2 = "invalid click type";
        }
        DebugLogger.m72305e("SecurityMessage", str2);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static C16667e m73038e(String str) {
        C16667e c16667e = new C16667e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP)) {
                c16667e.m73040a(jSONObject.getInt(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP));
            }
            if (!jSONObject.isNull("ti")) {
                c16667e.m73041a(jSONObject.getString("ti"));
            }
            if (!jSONObject.isNull("tl")) {
                c16667e.m73044b(jSONObject.getString("tl"));
            }
            if (!jSONObject.isNull("cont")) {
                c16667e.m73046c(jSONObject.getString("cont"));
            }
            if (!jSONObject.isNull("ct")) {
                c16667e.m73043b(jSONObject.getInt("ct"));
            }
            if (!jSONObject.isNull(C4902f.f15210bg)) {
                c16667e.m73048d(jSONObject.getString(C4902f.f15210bg));
            }
        } catch (Exception e) {
            DebugLogger.m72305e("SecurityMessage", "parse decryptSign error " + e.getMessage());
        }
        return c16667e;
    }

    /* JADX INFO: renamed from: a */
    public int m73039a() {
        return this.f62054a;
    }

    /* JADX INFO: renamed from: a */
    public void m73040a(int i) {
        this.f62054a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m73041a(String str) {
        this.f62055b = str;
    }

    /* JADX INFO: renamed from: b */
    public String m73042b() {
        return this.f62055b;
    }

    /* JADX INFO: renamed from: b */
    public void m73043b(int i) {
        this.f62058e = i;
    }

    /* JADX INFO: renamed from: b */
    public void m73044b(String str) {
        this.f62056c = str;
    }

    /* JADX INFO: renamed from: c */
    public String m73045c() {
        return this.f62056c;
    }

    /* JADX INFO: renamed from: c */
    public void m73046c(String str) {
        this.f62057d = str;
    }

    /* JADX INFO: renamed from: d */
    public String m73047d() {
        return this.f62057d;
    }

    /* JADX INFO: renamed from: d */
    public void m73048d(String str) {
        this.f62059f = str;
    }

    /* JADX INFO: renamed from: e */
    public int m73049e() {
        return this.f62058e;
    }

    /* JADX INFO: renamed from: f */
    public String m73050f() {
        return this.f62059f;
    }

    public String toString() {
        return "SecurityMessage{timestamp=" + this.f62054a + ", taskId='" + this.f62055b + DinamicTokenizer.TokenSQ + ", title='" + this.f62056c + DinamicTokenizer.TokenSQ + ", content='" + this.f62057d + DinamicTokenizer.TokenSQ + ", clickType=" + this.f62058e + ", params='" + this.f62059f + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
