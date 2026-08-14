package com.huawei.hms.framework.network.grs.p851c;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.f */
/* JADX INFO: loaded from: classes5.dex */
public class C12587f {

    /* JADX INFO: renamed from: a */
    private static final String f53201a = "f";

    /* JADX INFO: renamed from: b */
    private Map<String, List<String>> f53202b;

    /* JADX INFO: renamed from: c */
    private byte[] f53203c;

    /* JADX INFO: renamed from: d */
    private int f53204d;

    /* JADX INFO: renamed from: e */
    private long f53205e;

    /* JADX INFO: renamed from: f */
    private long f53206f;

    /* JADX INFO: renamed from: g */
    private long f53207g;

    /* JADX INFO: renamed from: h */
    private String f53208h;

    /* JADX INFO: renamed from: i */
    private int f53209i;

    /* JADX INFO: renamed from: j */
    private int f53210j;

    /* JADX INFO: renamed from: k */
    private String f53211k;

    /* JADX INFO: renamed from: l */
    private String f53212l;

    /* JADX INFO: renamed from: m */
    private String f53213m;

    /* JADX INFO: renamed from: n */
    private long f53214n;

    /* JADX INFO: renamed from: o */
    private Exception f53215o;

    /* JADX INFO: renamed from: p */
    private String f53216p;

    /* JADX INFO: renamed from: q */
    private int f53217q;

    public C12587f(int i, Map<String, List<String>> map, byte[] bArr, long j) {
        this.f53209i = 2;
        this.f53210j = 9001;
        this.f53211k = "";
        this.f53212l = "";
        this.f53213m = "";
        this.f53214n = 0L;
        this.f53204d = i;
        this.f53202b = map;
        this.f53203c = ByteBuffer.wrap(bArr).array();
        this.f53205e = j;
        m56580q();
    }

    public C12587f(Exception exc, long j) {
        this.f53204d = 0;
        this.f53209i = 2;
        this.f53210j = 9001;
        this.f53211k = "";
        this.f53212l = "";
        this.f53213m = "";
        this.f53214n = 0L;
        this.f53215o = exc;
        this.f53205e = j;
    }

    /* JADX INFO: renamed from: a */
    private void m56568a(Map<String, String> map) {
        long time;
        if (map == null || map.size() <= 0) {
            Logger.m56461w(f53201a, "getExpireTime {headers == null} or {headers.size() <= 0}");
            return;
        }
        if (map.containsKey("Cache-Control")) {
            String str = map.get("Cache-Control");
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                } catch (NumberFormatException e) {
                    e = e;
                    time = 0;
                }
                try {
                    Logger.m56460v(f53201a, "Cache-Control value{%s}", Long.valueOf(time));
                } catch (NumberFormatException e2) {
                    e = e2;
                    Logger.m56462w(f53201a, "getExpireTime addHeadersToResult NumberFormatException", e);
                }
            }
        } else {
            if (map.containsKey("Expires")) {
                String str2 = map.get("Expires");
                Logger.m56460v(f53201a, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey("Date") ? map.get("Date") : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e3) {
                    Logger.m56462w(f53201a, "getExpireTime ParseException.", e3);
                    time = 0;
                }
            } else {
                Logger.m56457i(f53201a, "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time <= 0 || time > 2592000) {
            time = 86400;
        }
        long j = time * 1000;
        Logger.m56460v(f53201a, "convert expireTime{%s}", Long.valueOf(j));
        m56570b(String.valueOf(j + System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: b */
    private void m56569b(int i) {
        this.f53210j = i;
    }

    /* JADX INFO: renamed from: b */
    private void m56570b(String str) {
        this.f53213m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m56571b(Map<String, String> map) {
        long j;
        if (map == null || map.size() <= 0) {
            Logger.m56461w(f53201a, "getExpireTime {headers == null} or {headers.size() <= 0}");
            return;
        }
        if (map.containsKey("Retry-After")) {
            String str = map.get("Retry-After");
            if (TextUtils.isEmpty(str)) {
                j = 0;
            } else {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException e) {
                    Logger.m56462w(f53201a, "getRetryAfter addHeadersToResult NumberFormatException", e);
                    j = 0;
                }
            }
        }
        long j2 = j * 1000;
        Logger.m56460v(f53201a, "convert retry-afterTime{%s}", Long.valueOf(j2));
        m56573c(j2);
    }

    /* JADX INFO: renamed from: c */
    private void m56572c(int i) {
        this.f53209i = i;
    }

    /* JADX INFO: renamed from: c */
    private void m56573c(long j) {
        this.f53214n = j;
    }

    /* JADX INFO: renamed from: c */
    private void m56574c(String str) {
        this.f53211k = str;
    }

    /* JADX INFO: renamed from: d */
    private void m56575d(String str) {
        this.f53212l = str;
    }

    /* JADX INFO: renamed from: e */
    private void m56576e(String str) {
        this.f53208h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a A[Catch: JSONException -> 0x003a, TryCatch #0 {JSONException -> 0x003a, blocks: (B:6:0x001c, B:11:0x0035, B:17:0x0044, B:20:0x004c, B:28:0x005c, B:30:0x0065, B:32:0x006c, B:34:0x0075, B:35:0x0079, B:36:0x007d, B:38:0x008a, B:40:0x0090, B:41:0x0094, B:9:0x002f, B:14:0x003c, B:16:0x0040), top: B:45:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m56577n() {
        int i;
        boolean z;
        String str = Constant.KEY_RESULT_CODE;
        if (!m56597m()) {
            Logger.m56457i(f53201a, "GRSSDK parse server body all failed.");
            m56572c(2);
            return;
        }
        try {
            String strByte2Str = StringUtils.byte2Str(this.f53203c);
            JSONObject jSONObject = new JSONObject(strByte2Str);
            if (!jSONObject.has("isSuccess")) {
                if (!jSONObject.has(Constant.KEY_RESULT_CODE)) {
                    Logger.m56454e(f53201a, "sth. wrong because server errorcode's key.");
                    i = -1;
                }
                m56572c(i);
                z = i != 0 && strByte2Str.contains("services");
                if (i == 1 && !z) {
                    m56572c(2);
                    m56569b(jSONObject.has("errorCode") ? jSONObject.getInt("errorCode") : 9001);
                    m56574c(jSONObject.has("errorDesc") ? jSONObject.getString("errorDesc") : "");
                    return;
                } else {
                    m56576e(jSONObject.getJSONObject("services").toString());
                    if (z) {
                        return;
                    }
                    m56575d(jSONObject.has("errorList") ? jSONObject.getString("errorList") : "");
                    return;
                }
            }
            str = "isSuccess";
            i = jSONObject.getInt(str);
            m56572c(i);
            if (i != 0) {
            }
            if (i == 1) {
            }
            m56576e(jSONObject.getJSONObject("services").toString());
            if (z) {
            }
        } catch (JSONException e) {
            Logger.m56462w(f53201a, "GrsResponse GrsResponse(String result) JSONException", e);
            m56572c(2);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m56578o() {
        if (m56597m() || m56596l()) {
            Map<String, String> mapM56579p = m56579p();
            try {
                if (m56597m()) {
                    m56568a(mapM56579p);
                }
                if (m56596l()) {
                    m56571b(mapM56579p);
                }
            } catch (JSONException e) {
                Logger.m56462w(f53201a, "parseHeader catch JSONException", e);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private Map<String, String> m56579p() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.f53202b;
        if (map2 == null || map2.size() <= 0) {
            Logger.m56459v(f53201a, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.f53202b.entrySet()) {
            map.put(entry.getKey(), entry.getValue().get(0));
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    private void m56580q() {
        m56578o();
        m56577n();
    }

    /* JADX INFO: renamed from: a */
    public String m56581a() {
        return this.f53213m;
    }

    /* JADX INFO: renamed from: a */
    public void m56582a(int i) {
        this.f53217q = i;
    }

    /* JADX INFO: renamed from: a */
    public void m56583a(long j) {
        this.f53207g = j;
    }

    /* JADX INFO: renamed from: a */
    public void m56584a(String str) {
        this.f53216p = str;
    }

    /* JADX INFO: renamed from: b */
    public int m56585b() {
        return this.f53204d;
    }

    /* JADX INFO: renamed from: b */
    public void m56586b(long j) {
        this.f53206f = j;
    }

    /* JADX INFO: renamed from: c */
    public int m56587c() {
        return this.f53210j;
    }

    /* JADX INFO: renamed from: d */
    public Exception m56588d() {
        return this.f53215o;
    }

    /* JADX INFO: renamed from: e */
    public int m56589e() {
        return this.f53209i;
    }

    /* JADX INFO: renamed from: f */
    public long m56590f() {
        return this.f53207g;
    }

    /* JADX INFO: renamed from: g */
    public long m56591g() {
        return this.f53206f;
    }

    /* JADX INFO: renamed from: h */
    public long m56592h() {
        return this.f53205e;
    }

    /* JADX INFO: renamed from: i */
    public String m56593i() {
        return this.f53208h;
    }

    /* JADX INFO: renamed from: j */
    public long m56594j() {
        return this.f53214n;
    }

    /* JADX INFO: renamed from: k */
    public String m56595k() {
        return this.f53216p;
    }

    /* JADX INFO: renamed from: l */
    public boolean m56596l() {
        return this.f53204d == 503;
    }

    /* JADX INFO: renamed from: m */
    public boolean m56597m() {
        return this.f53204d == 200;
    }
}
