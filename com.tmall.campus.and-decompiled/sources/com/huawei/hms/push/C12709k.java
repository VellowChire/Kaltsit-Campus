package com.huawei.hms.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.push.k */
/* JADX INFO: compiled from: PushSelfShowMessage.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12709k {

    /* JADX INFO: renamed from: B */
    public int f53557B;

    /* JADX INFO: renamed from: D */
    public String f53559D;

    /* JADX INFO: renamed from: b */
    public int f53563b;

    /* JADX INFO: renamed from: c */
    public String f53564c;

    /* JADX INFO: renamed from: d */
    public String f53565d;

    /* JADX INFO: renamed from: l */
    public String f53573l;

    /* JADX INFO: renamed from: m */
    public String f53574m;

    /* JADX INFO: renamed from: n */
    public String f53575n;

    /* JADX INFO: renamed from: o */
    public String f53576o;

    /* JADX INFO: renamed from: p */
    public String f53577p;

    /* JADX INFO: renamed from: r */
    public String f53579r;

    /* JADX INFO: renamed from: s */
    public String f53580s;

    /* JADX INFO: renamed from: z */
    public String f53587z;

    /* JADX INFO: renamed from: a */
    public String f53562a = "";

    /* JADX INFO: renamed from: e */
    public String f53566e = "";

    /* JADX INFO: renamed from: f */
    public String f53567f = "";

    /* JADX INFO: renamed from: g */
    public String f53568g = "";

    /* JADX INFO: renamed from: h */
    public String f53569h = "";

    /* JADX INFO: renamed from: i */
    public String f53570i = "";

    /* JADX INFO: renamed from: j */
    public String f53571j = "";

    /* JADX INFO: renamed from: k */
    public String f53572k = "";

    /* JADX INFO: renamed from: q */
    public String f53578q = "";

    /* JADX INFO: renamed from: t */
    public int f53581t = EnumC12712n.STYLE_DEFAULT.ordinal();

    /* JADX INFO: renamed from: u */
    public String f53582u = "";

    /* JADX INFO: renamed from: v */
    public String f53583v = "";

    /* JADX INFO: renamed from: w */
    public String f53584w = "";

    /* JADX INFO: renamed from: x */
    public int f53585x = 0;

    /* JADX INFO: renamed from: y */
    public int f53586y = 0;

    /* JADX INFO: renamed from: A */
    public String f53556A = "";

    /* JADX INFO: renamed from: C */
    public String f53558C = "";

    /* JADX INFO: renamed from: E */
    public String f53560E = "";

    /* JADX INFO: renamed from: F */
    public String f53561F = "";

    public C12709k(byte[] bArr, byte[] bArr2) {
        Charset charset = C12724w.f53613a;
        this.f53579r = new String(bArr, charset);
        this.f53580s = new String(bArr2, charset);
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m57201a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject);
        jSONObject2.put("group", this.f53562a);
        jSONObject2.put("tag", this.f53556A);
        jSONObject2.put(RemoteMessageConst.Notification.AUTO_CANCEL, this.f53585x);
        jSONObject2.put("visibility", this.f53586y);
        jSONObject2.put(RemoteMessageConst.Notification.WHEN, this.f53587z);
        return jSONObject2;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m57205b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.f53568g);
        jSONObject2.put("content", this.f53569h);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_ICON, this.f53570i);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, this.f53571j);
        jSONObject2.put("notifySummary", this.f53572k);
        jSONObject2.put(RemoteMessageConst.MessageBody.PARAM, jSONObject);
        return jSONObject2;
    }

    /* JADX INFO: renamed from: c */
    public final void m57207c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ap")) {
            String string = jSONObject.getString("ap");
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f53565d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i = 0; i < length; i++) {
                sb.append("0");
            }
            sb.append(string);
            this.f53565d = sb.toString();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m57209d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(RemoteMessageConst.Notification.CLICK_ACTION)) {
            this.f53574m = jSONObject.getString(RemoteMessageConst.Notification.CLICK_ACTION);
        }
        if (jSONObject.has(RemoteMessageConst.Notification.INTENT_URI)) {
            this.f53564c = jSONObject.getString(RemoteMessageConst.Notification.INTENT_URI);
        }
        if (jSONObject.has("appPackageName")) {
            this.f53573l = jSONObject.getString("appPackageName");
            return true;
        }
        HMSLog.m57334d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m57211e(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(RemoteMessageConst.MSGID)) {
            HMSLog.m57339i("PushSelfShowLog", "msgId == null");
            return false;
        }
        Object obj = jSONObject.get(RemoteMessageConst.MSGID);
        if (obj instanceof String) {
            this.f53566e = (String) obj;
            return true;
        }
        if (!(obj instanceof Integer)) {
            return true;
        }
        this.f53566e = String.valueOf(((Integer) obj).intValue());
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m57213f(JSONObject jSONObject) {
        HMSLog.m57334d("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
            if (jSONObject2.has("style")) {
                this.f53581t = jSONObject2.getInt("style");
            }
            this.f53582u = jSONObject2.optString("bigTitle");
            this.f53583v = jSONObject2.optString("bigContent");
            this.f53560E = jSONObject2.optString(RemoteMessageConst.Notification.ICON);
            return true;
        } catch (JSONException e) {
            HMSLog.m57339i("PushSelfShowLog", e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m57215g(JSONObject jSONObject) {
        this.f53562a = jSONObject.optString("group");
        HMSLog.m57334d("PushSelfShowLog", "NOTIFY_GROUP:" + this.f53562a);
        this.f53585x = jSONObject.optInt(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        HMSLog.m57334d("PushSelfShowLog", "autoCancel: " + this.f53585x);
        this.f53586y = jSONObject.optInt("visibility", 0);
        this.f53587z = jSONObject.optString(RemoteMessageConst.Notification.WHEN);
        this.f53556A = jSONObject.optString("tag");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m57217h(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
            if (jSONObject2.has("autoClear")) {
                this.f53563b = jSONObject2.getInt("autoClear");
            } else {
                this.f53563b = 0;
            }
            if ("app".equals(this.f53568g) || "cosa".equals(this.f53568g)) {
                m57209d(jSONObject2);
                return true;
            }
            if ("url".equals(this.f53568g)) {
                m57223k(jSONObject2);
                return true;
            }
            if (!"rp".equals(this.f53568g)) {
                return true;
            }
            m57221j(jSONObject2);
            return true;
        } catch (Exception e) {
            HMSLog.m57338e("PushSelfShowLog", "ParseParam error ", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m57219i(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(RemoteMessageConst.MessageBody.PS_CONTENT)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
            this.f53568g = jSONObject2.getString("cmd");
            this.f53569h = jSONObject2.optString("content");
            this.f53570i = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f53571j = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f53572k = jSONObject2.optString("notifySummary");
            this.f53559D = jSONObject2.optString(RemoteMessageConst.Notification.TICKER);
            if ((!jSONObject2.has(RemoteMessageConst.MessageBody.NOTIFY_DETAIL) || m57213f(jSONObject2)) && jSONObject2.has(RemoteMessageConst.MessageBody.PARAM)) {
                return m57217h(jSONObject2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m57221j(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("appPackageName")) {
            this.f53573l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.m57334d("PushSelfShowLog", "rpl or rpt is null");
            return false;
        }
        this.f53576o = jSONObject.getString("rpl");
        this.f53577p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f53578q = jSONObject.getString("rpct");
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m57223k(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (!jSONObject.has("url")) {
            HMSLog.m57334d("PushSelfShowLog", "url is null");
            return false;
        }
        this.f53575n = jSONObject.getString("url");
        if (jSONObject.has("appPackageName")) {
            this.f53573l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            return true;
        }
        this.f53576o = jSONObject.getString("rpl");
        this.f53577p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f53578q = jSONObject.getString("rpct");
        return true;
    }

    /* JADX INFO: renamed from: l */
    public String m57224l() {
        return this.f53562a;
    }

    /* JADX INFO: renamed from: m */
    public String m57225m() {
        return this.f53560E;
    }

    /* JADX INFO: renamed from: n */
    public String m57226n() {
        return this.f53564c;
    }

    /* JADX INFO: renamed from: o */
    public byte[] m57227o() {
        try {
            return m57201a(m57202a(m57205b(m57234v()), m57230r())).toString().getBytes(C12724w.f53613a);
        } catch (JSONException e) {
            HMSLog.m57338e("PushSelfShowLog", "getMsgData failed JSONException:", e);
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: p */
    public String m57228p() {
        HMSLog.m57334d("PushSelfShowLog", "msgId =" + this.f53566e);
        return this.f53566e;
    }

    /* JADX INFO: renamed from: q */
    public String m57229q() {
        return this.f53556A;
    }

    /* JADX INFO: renamed from: r */
    public final JSONObject m57230r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f53581t);
        jSONObject.put("bigTitle", this.f53582u);
        jSONObject.put("bigContent", this.f53583v);
        jSONObject.put("bigPic", this.f53584w);
        return jSONObject;
    }

    /* JADX INFO: renamed from: s */
    public int m57231s() {
        return this.f53557B;
    }

    /* JADX INFO: renamed from: t */
    public String m57232t() {
        return this.f53572k;
    }

    /* JADX INFO: renamed from: u */
    public String m57233u() {
        return this.f53571j;
    }

    /* JADX INFO: renamed from: v */
    public final JSONObject m57234v() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f53563b);
        jSONObject.put("url", this.f53575n);
        jSONObject.put("rpl", this.f53576o);
        jSONObject.put("rpt", this.f53577p);
        jSONObject.put("rpct", this.f53578q);
        jSONObject.put("appPackageName", this.f53573l);
        jSONObject.put(RemoteMessageConst.Notification.CLICK_ACTION, this.f53574m);
        jSONObject.put(RemoteMessageConst.Notification.INTENT_URI, this.f53564c);
        return jSONObject;
    }

    /* JADX INFO: renamed from: w */
    public int m57235w() {
        return this.f53581t;
    }

    /* JADX INFO: renamed from: x */
    public String m57236x() {
        return this.f53559D;
    }

    /* JADX INFO: renamed from: y */
    public byte[] m57237y() {
        return this.f53580s.getBytes(C12724w.f53613a);
    }

    /* JADX INFO: renamed from: z */
    public boolean m57238z() {
        try {
            if (TextUtils.isEmpty(this.f53579r)) {
                HMSLog.m57334d("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.f53579r);
            m57215g(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
            if (!m57211e(jSONObject2)) {
                return false;
            }
            this.f53567f = jSONObject2.optString("dispPkgName");
            m57207c(jSONObject2);
            this.f53557B = jSONObject2.optInt(RemoteMessageConst.Notification.NOTIFY_ID, -1);
            this.f53558C = jSONObject2.optString("data");
            this.f53561F = jSONObject2.optString("analyticInfo");
            return m57219i(jSONObject2);
        } catch (JSONException unused) {
            HMSLog.m57334d("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e) {
            HMSLog.m57334d("PushSelfShowLog", e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m57202a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f53567f);
        jSONObject3.put(RemoteMessageConst.MSGID, this.f53566e);
        jSONObject3.put("ap", this.f53565d);
        jSONObject3.put(RemoteMessageConst.Notification.NOTIFY_ID, this.f53557B);
        jSONObject3.put(RemoteMessageConst.MessageBody.PS_CONTENT, jSONObject);
        jSONObject3.put(RemoteMessageConst.MessageBody.NOTIFY_DETAIL, jSONObject2);
        jSONObject3.put(RemoteMessageConst.Notification.TICKER, this.f53559D);
        jSONObject3.put("data", this.f53558C);
        return jSONObject3;
    }

    /* JADX INFO: renamed from: b */
    public String m57204b() {
        return this.f53561F;
    }

    /* JADX INFO: renamed from: d */
    public String m57208d() {
        return this.f53573l;
    }

    /* JADX INFO: renamed from: g */
    public String m57214g() {
        return this.f53583v;
    }

    /* JADX INFO: renamed from: e */
    public int m57210e() {
        return this.f53585x;
    }

    /* JADX INFO: renamed from: f */
    public int m57212f() {
        return this.f53563b;
    }

    /* JADX INFO: renamed from: j */
    public String m57220j() {
        return this.f53569h;
    }

    /* JADX INFO: renamed from: c */
    public String m57206c() {
        return this.f53565d;
    }

    /* JADX INFO: renamed from: k */
    public String m57222k() {
        return this.f53567f;
    }

    /* JADX INFO: renamed from: h */
    public String m57216h() {
        return this.f53582u;
    }

    /* JADX INFO: renamed from: i */
    public String m57218i() {
        return this.f53568g;
    }

    /* JADX INFO: renamed from: a */
    public String m57200a() {
        return this.f53574m;
    }

    /* JADX INFO: renamed from: a */
    public void m57203a(int i) {
        this.f53557B = i;
    }
}
