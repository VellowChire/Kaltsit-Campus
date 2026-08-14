package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.AbstractRunnableC4048jb;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.col.p0933l.C4012ht;
import com.amap.api.col.p0933l.C4047ja;
import com.anythink.core.common.p117d.C4559i;
import com.autonavi.aps.amapapi.C5605d;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5634h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URL;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.a */
/* JADX INFO: compiled from: AMapDnsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5621a {

    /* JADX INFO: renamed from: a */
    public static int f20732a = 1;

    /* JADX INFO: renamed from: b */
    public static int f20733b = 2;

    /* JADX INFO: renamed from: e */
    private static C5621a f20734e;

    /* JADX INFO: renamed from: j */
    private Context f20741j;

    /* JADX INFO: renamed from: k */
    private String f20742k;

    /* JADX INFO: renamed from: c */
    private long f20735c = 0;

    /* JADX INFO: renamed from: d */
    private boolean f20736d = false;

    /* JADX INFO: renamed from: f */
    private ArrayList<String> f20737f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private C5605d f20738g = new C5605d();

    /* JADX INFO: renamed from: h */
    private C5605d f20739h = new C5605d();

    /* JADX INFO: renamed from: i */
    private long f20740i = C4559i.l.f11441c;

    /* JADX INFO: renamed from: l */
    private boolean f20743l = false;

    /* JADX INFO: renamed from: a */
    public static synchronized C5621a m17552a(Context context) {
        try {
            if (f20734e == null) {
                f20734e = new C5621a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f20734e;
    }

    private C5621a(Context context) {
        this.f20741j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public C5605d m17555b(int i) {
        if (i == f20733b) {
            return this.f20739h;
        }
        return this.f20738g;
    }

    /* JADX INFO: renamed from: c */
    private static String m17560c(int i) {
        if (i == f20733b) {
            return "last_ip_6";
        }
        return "last_ip_4";
    }

    /* JADX INFO: renamed from: a */
    public final String m17565a(C5624d c5624d, int i) {
        try {
            if (C5627a.m17635p() && c5624d != null) {
                String url = c5624d.getURL();
                String host = new URL(url).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(url) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!C3946fh.m4342g(str)) {
                        return null;
                    }
                    String strM17562e = m17562e(i);
                    if (!TextUtils.isEmpty(strM17562e)) {
                        c5624d.m17585c(url.replace(host, strM17562e));
                        c5624d.getRequestHead().put("host", str);
                        c5624d.m17587d(str);
                        c5624d.setIPV6Request(i == f20733b);
                        return strM17562e;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m17566a(int i) {
        if (!m17555b(i).m17325e()) {
            this.f20737f.add(m17555b(i).m17320b());
            m17561d(i);
            m17557b(true, i);
            return;
        }
        m17561d(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m17567a(boolean z, int i) {
        m17555b(i).m17322b(z);
        if (z) {
            String strM17323c = m17555b(i).m17323c();
            String strM17320b = m17555b(i).m17320b();
            if (TextUtils.isEmpty(strM17320b) || strM17320b.equals(strM17323c)) {
                return;
            }
            SharedPreferences.Editor editorM17725a = C5634h.m17725a(this.f20741j, "cbG9jaXA");
            C5634h.m17732a(editorM17725a, m17560c(i), strM17320b);
            C5634h.m17728a(editorM17725a);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m17561d(int i) {
        if (m17555b(i).m17324d()) {
            SharedPreferences.Editor editorM17725a = C5634h.m17725a(this.f20741j, "cbG9jaXA");
            C5634h.m17729a(editorM17725a, m17560c(i));
            C5634h.m17728a(editorM17725a);
            m17555b(i).m17317a(false);
        }
    }

    /* JADX INFO: renamed from: e */
    private String m17562e(int i) {
        String str;
        int i2 = 0;
        m17557b(false, i);
        String[] strArrM17319a = m17555b(i).m17319a();
        if (strArrM17319a != null && strArrM17319a.length > 0) {
            int length = strArrM17319a.length;
            while (true) {
                if (i2 >= length) {
                    str = null;
                    break;
                }
                str = strArrM17319a[i2];
                if (!this.f20737f.contains(str)) {
                    break;
                }
                i2++;
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            m17555b(i).m17316a(str);
            return str;
        }
        m17564g(i);
        return m17555b(i).m17320b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m17563f(int i) {
        if (m17555b(i).m17319a() == null || m17555b(i).m17319a().length <= 0) {
            return;
        }
        String str = m17555b(i).m17319a()[0];
        if (str.equals(this.f20742k) || this.f20737f.contains(str)) {
            return;
        }
        this.f20742k = str;
        SharedPreferences.Editor editorM17725a = C5634h.m17725a(this.f20741j, "cbG9jaXA");
        C5634h.m17732a(editorM17725a, m17560c(i), str);
        C5634h.m17728a(editorM17725a);
    }

    /* JADX INFO: renamed from: g */
    private void m17564g(int i) {
        String strM17727a = C5634h.m17727a(this.f20741j, "cbG9jaXA", m17560c(i), (String) null);
        if (TextUtils.isEmpty(strM17727a) || this.f20737f.contains(strM17727a)) {
            return;
        }
        m17555b(i).m17316a(strM17727a);
        m17555b(i).m17321b(strM17727a);
        m17555b(i).m17317a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m17558b(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!strArr[i].equals(strArr2[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: all -> 0x000f, LOOP:0: B:24:0x004c->B:25:0x004e, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0012, B:14:0x001a, B:23:0x0034, B:25:0x004e, B:26:0x0083), top: B:31:0x0003 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m17557b(boolean z, final int i) {
        if (!z) {
            if (!C5627a.m17634o() && this.f20743l) {
                return;
            }
            if (this.f20735c != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.f20735c;
                if (jCurrentTimeMillis - j < this.f20740i) {
                    return;
                }
                if (jCurrentTimeMillis - j < 60000) {
                    return;
                }
            }
            this.f20735c = System.currentTimeMillis();
            this.f20743l = true;
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuffer stringBuffer = new StringBuffer();
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement.getClassName() + "(" + stackTraceElement.getMethodName() + SymbolExpUtil.SYMBOL_COLON + stackTraceElement.getLineNumber() + "),");
            }
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.autonavi.aps.amapapi.trans.a.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    int i2;
                    StringBuilder sb = new StringBuilder("http://");
                    sb.append(C5627a.m17636q());
                    sb.append("?host=dualstack-a.apilocate.amap.com&query=");
                    sb.append(i == C5621a.f20733b ? 6 : 4);
                    String string = sb.toString();
                    C5622b c5622b = new C5622b();
                    c5622b.m17568a(string);
                    c5622b.m17571b(string);
                    c5622b.setDegradeAbility(AbstractC4020ia.a.SINGLE);
                    c5622b.setHttpProtocol(AbstractC4020ia.c.HTTP);
                    try {
                        C4012ht.m4964a();
                        JSONObject jSONObject = new JSONObject(new String(C4012ht.m4966a(c5622b).f7381a));
                        String[] strArrM17559b = C5621a.m17559b(jSONObject.optJSONArray("ips"), C5621a.f20732a);
                        if (strArrM17559b != null && strArrM17559b.length > 0 && !C5621a.m17558b(strArrM17559b, C5621a.this.m17555b(C5621a.f20732a).m17319a())) {
                            C5621a.this.m17555b(C5621a.f20732a).m17318a(strArrM17559b);
                            C5621a.this.m17563f(C5621a.f20732a);
                        }
                        String[] strArrM17559b2 = C5621a.m17559b(jSONObject.optJSONArray("ipsv6"), C5621a.f20733b);
                        if (strArrM17559b2 != null && strArrM17559b2.length > 0 && !C5621a.m17558b(strArrM17559b2, C5621a.this.m17555b(C5621a.f20733b).m17319a())) {
                            C5621a.this.m17555b(C5621a.f20733b).m17318a(strArrM17559b2);
                            C5621a.this.m17563f(C5621a.f20733b);
                        }
                        if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has(RemoteMessageConst.TTL) && (i2 = jSONObject.getInt(RemoteMessageConst.TTL)) > 30) {
                            C5621a.this.f20740i = i2 * 1000;
                        }
                    } catch (Throwable th) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("key", "dnsError");
                            jSONObject2.put("reason", th.getMessage());
                        } catch (Throwable unused) {
                        }
                        C5633g.m17708a(C5621a.this.f20741j, "O018", jSONObject2);
                    }
                }
            });
            return;
        }
        if (this.f20735c != 0) {
        }
        this.f20735c = System.currentTimeMillis();
        this.f20743l = true;
        StackTraceElement[] stackTrace2 = Thread.currentThread().getStackTrace();
        StringBuffer stringBuffer2 = new StringBuffer();
        while (i < r1) {
        }
        C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.autonavi.aps.amapapi.trans.a.1
            @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
            public final void runTask() {
                int i2;
                StringBuilder sb = new StringBuilder("http://");
                sb.append(C5627a.m17636q());
                sb.append("?host=dualstack-a.apilocate.amap.com&query=");
                sb.append(i == C5621a.f20733b ? 6 : 4);
                String string = sb.toString();
                C5622b c5622b = new C5622b();
                c5622b.m17568a(string);
                c5622b.m17571b(string);
                c5622b.setDegradeAbility(AbstractC4020ia.a.SINGLE);
                c5622b.setHttpProtocol(AbstractC4020ia.c.HTTP);
                try {
                    C4012ht.m4964a();
                    JSONObject jSONObject = new JSONObject(new String(C4012ht.m4966a(c5622b).f7381a));
                    String[] strArrM17559b = C5621a.m17559b(jSONObject.optJSONArray("ips"), C5621a.f20732a);
                    if (strArrM17559b != null && strArrM17559b.length > 0 && !C5621a.m17558b(strArrM17559b, C5621a.this.m17555b(C5621a.f20732a).m17319a())) {
                        C5621a.this.m17555b(C5621a.f20732a).m17318a(strArrM17559b);
                        C5621a.this.m17563f(C5621a.f20732a);
                    }
                    String[] strArrM17559b2 = C5621a.m17559b(jSONObject.optJSONArray("ipsv6"), C5621a.f20733b);
                    if (strArrM17559b2 != null && strArrM17559b2.length > 0 && !C5621a.m17558b(strArrM17559b2, C5621a.this.m17555b(C5621a.f20733b).m17319a())) {
                        C5621a.this.m17555b(C5621a.f20733b).m17318a(strArrM17559b2);
                        C5621a.this.m17563f(C5621a.f20733b);
                    }
                    if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has(RemoteMessageConst.TTL) && (i2 = jSONObject.getInt(RemoteMessageConst.TTL)) > 30) {
                        C5621a.this.f20740i = i2 * 1000;
                    }
                } catch (Throwable th) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("key", "dnsError");
                        jSONObject2.put("reason", th.getMessage());
                    } catch (Throwable unused) {
                    }
                    C5633g.m17708a(C5621a.this.f20741j, "O018", jSONObject2);
                }
            }
        });
        return;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String[] m17559b(JSONArray jSONArray, int i) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArray.getString(i2);
            if (!TextUtils.isEmpty(string)) {
                if (i == f20733b) {
                    string = "[" + string + "]";
                }
                strArr[i2] = string;
            }
        }
        return strArr;
    }
}
