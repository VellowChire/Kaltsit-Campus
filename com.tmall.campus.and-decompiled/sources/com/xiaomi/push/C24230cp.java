package com.xiaomi.push;

import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.amap.api.services.district.DistrictSearchQuery;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.cp */
/* JADX INFO: loaded from: classes8.dex */
public class C24230cp {

    /* JADX INFO: renamed from: a */
    public long f76232a;

    /* JADX INFO: renamed from: a */
    public String f76233a;

    /* JADX INFO: renamed from: b */
    public String f76236b;

    /* JADX INFO: renamed from: c */
    public String f76237c;

    /* JADX INFO: renamed from: d */
    public String f76238d;

    /* JADX INFO: renamed from: e */
    public String f76239e;

    /* JADX INFO: renamed from: f */
    public String f76240f;

    /* JADX INFO: renamed from: g */
    public String f76241g;

    /* JADX INFO: renamed from: h */
    public String f76242h;

    /* JADX INFO: renamed from: i */
    public String f76243i;

    /* JADX INFO: renamed from: a */
    public ArrayList<C24239cy> f76234a = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public double f76231a = 0.1d;

    /* JADX INFO: renamed from: j */
    public String f76244j = "s.mi1.cc";

    /* JADX INFO: renamed from: b */
    public long f76235b = 86400000;

    public C24230cp(String str) {
        this.f76233a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f76232a = System.currentTimeMillis();
        this.f76234a.add(new C24239cy(str, -1));
        this.f76233a = C24234ct.m84346a();
        this.f76236b = str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24230cp m84310a(JSONObject jSONObject) {
        this.f76233a = jSONObject.optString("net");
        this.f76235b = jSONObject.getLong(RemoteMessageConst.TTL);
        this.f76231a = jSONObject.getDouble("pct");
        this.f76232a = jSONObject.getLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
        this.f76238d = jSONObject.optString(DistrictSearchQuery.KEYWORDS_CITY);
        this.f76237c = jSONObject.optString("prv");
        this.f76241g = jSONObject.optString("cty");
        this.f76239e = jSONObject.optString("isp");
        this.f76240f = jSONObject.optString(TbAuthConstants.f4322IP);
        this.f76236b = jSONObject.optString("host");
        this.f76242h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            m84318a(new C24239cy().m84386a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m84311a() {
        if (!TextUtils.isEmpty(this.f76243i)) {
            return this.f76243i;
        }
        if (TextUtils.isEmpty(this.f76239e)) {
            return "hardcode_isp";
        }
        String strM84199a = C24204bn.m84199a(new String[]{this.f76239e, this.f76237c, this.f76238d, this.f76241g, this.f76240f}, "_");
        this.f76243i = strM84199a;
        return strM84199a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized ArrayList<String> m84312a() {
        return mo84314a(false);
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<String> m84313a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f76236b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = mo84314a(true).iterator();
        while (it.hasNext()) {
            C24232cr c24232crM84340a = C24232cr.m84340a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), c24232crM84340a.m84343a(), c24232crM84340a.m84342a(), url.getFile()).toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized ArrayList<String> mo84314a(boolean z) {
        ArrayList<String> arrayList;
        int iIndexOf;
        try {
            int size = this.f76234a.size();
            C24239cy[] c24239cyArr = new C24239cy[size];
            this.f76234a.toArray(c24239cyArr);
            Arrays.sort(c24239cyArr);
            arrayList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                C24239cy c24239cy = c24239cyArr[i];
                String strSubstring = (z || (iIndexOf = c24239cy.f76271a.indexOf(SymbolExpUtil.SYMBOL_COLON)) == -1) ? c24239cy.f76271a : c24239cy.f76271a.substring(0, iIndexOf);
                arrayList.add(strSubstring);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized JSONObject m84315a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("net", this.f76233a);
            jSONObject.put(RemoteMessageConst.TTL, this.f76235b);
            jSONObject.put("pct", this.f76231a);
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, this.f76232a);
            jSONObject.put(DistrictSearchQuery.KEYWORDS_CITY, this.f76238d);
            jSONObject.put("prv", this.f76237c);
            jSONObject.put("cty", this.f76241g);
            jSONObject.put("isp", this.f76239e);
            jSONObject.put(TbAuthConstants.f4322IP, this.f76240f);
            jSONObject.put("host", this.f76236b);
            jSONObject.put("xf", this.f76242h);
            JSONArray jSONArray = new JSONArray();
            Iterator<C24239cy> it = this.f76234a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m84387a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m84316a(double d) {
        this.f76231a = d;
    }

    /* JADX INFO: renamed from: a */
    public void m84317a(long j) {
        if (j > 0) {
            this.f76235b = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84318a(C24239cy c24239cy) {
        m84331c(c24239cy.f76271a);
        this.f76234a.add(c24239cy);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84319a(String str) {
        m84318a(new C24239cy(str));
    }

    /* JADX INFO: renamed from: a */
    public void m84320a(String str, int i, long j, long j2, Exception exc) {
        mo84323a(str, new C24229co(i, j, j2, exc));
    }

    /* JADX INFO: renamed from: a */
    public void m84321a(String str, long j, long j2) {
        try {
            m84328b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84322a(String str, long j, long j2, Exception exc) {
        try {
            m84329b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r1.m84388a(r5);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void mo84323a(String str, C24229co c24229co) {
        Iterator<C24239cy> it = this.f76234a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C24239cy next = it.next();
            if (TextUtils.equals(str, next.f76271a)) {
                break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84324a(String[] strArr) {
        int i;
        try {
            int size = this.f76234a.size() - 1;
            while (true) {
                i = 0;
                if (size < 0) {
                    break;
                }
                int length = strArr.length;
                while (true) {
                    if (i < length) {
                        if (TextUtils.equals(this.f76234a.get(size).f76271a, strArr[i])) {
                            this.f76234a.remove(size);
                            break;
                        }
                        i++;
                    }
                }
                size--;
            }
            Iterator<C24239cy> it = this.f76234a.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = it.next().f76269a;
                if (i3 > i2) {
                    i2 = i3;
                }
            }
            while (i < strArr.length) {
                m84318a(new C24239cy(strArr[i], (strArr.length + i2) - i));
                i++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84325a() {
        return TextUtils.equals(this.f76233a, C24234ct.m84346a());
    }

    /* JADX INFO: renamed from: a */
    public boolean m84326a(C24230cp c24230cp) {
        return TextUtils.equals(this.f76233a, c24230cp.f76233a);
    }

    /* JADX INFO: renamed from: b */
    public void m84327b(String str) {
        this.f76244j = str;
    }

    /* JADX INFO: renamed from: b */
    public void m84328b(String str, long j, long j2) {
        m84320a(str, 0, j, j2, null);
    }

    /* JADX INFO: renamed from: b */
    public void m84329b(String str, long j, long j2, Exception exc) {
        m84320a(str, -1, j, j2, exc);
    }

    /* JADX INFO: renamed from: b */
    public boolean mo84330b() {
        return System.currentTimeMillis() - this.f76232a < this.f76235b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m84331c(String str) {
        Iterator<C24239cy> it = this.f76234a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f76271a, str)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m84332c() {
        long j = this.f76235b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f76232a;
        return jCurrentTimeMillis - j2 > j || (jCurrentTimeMillis - j2 > this.f76235b && this.f76233a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f76233a);
        sb.append("\n");
        sb.append(m84311a());
        for (C24239cy c24239cy : this.f76234a) {
            sb.append("\n");
            sb.append(c24239cy.toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
