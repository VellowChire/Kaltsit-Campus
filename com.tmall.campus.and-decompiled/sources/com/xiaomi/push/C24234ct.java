package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.amap.api.services.district.DistrictSearchQuery;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24441a;
import com.xiaomi.push.service.module.PushChannelRegion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.ct */
/* JADX INFO: loaded from: classes8.dex */
public class C24234ct {

    /* JADX INFO: renamed from: a */
    public static Context f76249a;

    /* JADX INFO: renamed from: a */
    public static a f76250a;

    /* JADX INFO: renamed from: a */
    public static C24234ct f76251a;

    /* JADX INFO: renamed from: c */
    public static String f76254c;

    /* JADX INFO: renamed from: d */
    public static String f76255d;

    /* JADX INFO: renamed from: a */
    public long f76256a;

    /* JADX INFO: renamed from: a */
    public InterfaceC24233cs f76257a;

    /* JADX INFO: renamed from: a */
    public b f76258a;

    /* JADX INFO: renamed from: a */
    public String f76259a;

    /* JADX INFO: renamed from: a */
    public final Map<String, C24231cq> f76260a;

    /* JADX INFO: renamed from: b */
    public final long f76261b;

    /* JADX INFO: renamed from: b */
    public String f76262b;

    /* JADX INFO: renamed from: c */
    public long f76263c;

    /* JADX INFO: renamed from: b */
    public static final Map<String, C24230cp> f76253b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static boolean f76252a = false;

    /* JADX INFO: renamed from: com.xiaomi.push.ct$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C24234ct mo84373a(Context context, InterfaceC24233cs interfaceC24233cs, b bVar, String str);
    }

    /* JADX INFO: renamed from: com.xiaomi.push.ct$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        String mo84374a(String str);
    }

    public C24234ct(Context context, InterfaceC24233cs interfaceC24233cs, b bVar, String str) {
        this(context, interfaceC24233cs, bVar, str, null, null);
    }

    public C24234ct(Context context, InterfaceC24233cs interfaceC24233cs, b bVar, String str, String str2, String str3) {
        this.f76260a = new HashMap();
        this.f76259a = "0";
        this.f76256a = 0L;
        this.f76261b = 15L;
        this.f76263c = 0L;
        this.f76262b = "isp_prov_city_country_ip";
        this.f76258a = bVar;
        this.f76257a = interfaceC24233cs == null ? new C24235cu(this) : interfaceC24233cs;
        this.f76259a = str;
        f76254c = str2 == null ? context.getPackageName() : str2;
        f76255d = str3 == null ? m84372f() : str3;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24234ct m84345a() {
        C24234ct c24234ct;
        c24234ct = f76251a;
        if (c24234ct == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return c24234ct;
    }

    /* JADX INFO: renamed from: a */
    public static String m84346a() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context context = f76249a;
        if (context == null) {
            return "unknown";
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable unused) {
        }
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() != 1) {
            return activeNetworkInfo.getTypeName() + "-" + activeNetworkInfo.getSubtypeName();
        }
        WifiManager wifiManager = (WifiManager) f76249a.getSystemService(UtilityImpl.NET_TYPE_WIFI);
        if (wifiManager != null && wifiManager.getConnectionInfo() != null) {
            return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: a */
    public static String m84347a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m84348a(Context context, InterfaceC24233cs interfaceC24233cs, b bVar, String str, String str2, String str3) {
        try {
            Context applicationContext = context.getApplicationContext();
            f76249a = applicationContext;
            if (applicationContext == null) {
                f76249a = context;
            }
            if (f76251a == null) {
                a aVar = f76250a;
                if (aVar == null) {
                    f76251a = new C24234ct(context, interfaceC24233cs, bVar, str, str2, str3);
                } else {
                    f76251a = aVar.mo84373a(context, interfaceC24233cs, bVar, str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m84349a(a aVar) {
        f76250a = aVar;
        f76251a = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m84350a(String str, String str2) {
        Map<String, C24230cp> map = f76253b;
        C24230cp c24230cp = map.get(str);
        synchronized (map) {
            try {
                if (c24230cp == null) {
                    C24230cp c24230cp2 = new C24230cp(str);
                    c24230cp2.m84317a(604800000L);
                    c24230cp2.m84319a(str2);
                    map.put(str, c24230cp2);
                } else {
                    c24230cp.m84319a(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C24230cp m84351a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return m84352a(new URL(str).getHost(), true);
    }

    /* JADX INFO: renamed from: a */
    public C24230cp m84352a(String str, boolean z) {
        C24230cp c24230cpM84370e;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f76257a.mo84344a(str)) {
            return null;
        }
        C24230cp c24230cpM84364c = m84364c(str);
        return (c24230cpM84364c == null || !c24230cpM84364c.mo84330b()) ? (z && C24198bh.m84153b(f76249a) && (c24230cpM84370e = m84370e(str)) != null) ? c24230cpM84370e : new C24236cv(this, str, c24230cpM84364c) : c24230cpM84364c;
    }

    /* JADX INFO: renamed from: a */
    public String mo84353a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<InterfaceC24197bg> arrayList3 = new ArrayList();
        arrayList3.add(new C24195be("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new C24195be("conpt", m84347a(C24198bh.m84144a(f76249a))));
        }
        if (z) {
            arrayList3.add(new C24195be("reserved", "1"));
        }
        arrayList3.add(new C24195be(AlipayConstant.SSO_ALIPAY_UUID_KEY, str2));
        arrayList3.add(new C24195be("list", C24204bn.m84196a(arrayList, SymbolExpUtil.SYMBOL_COMMA)));
        arrayList3.add(new C24195be("countrycode", C24441a.m85951a(f76249a).m85956b()));
        C24230cp c24230cpM84364c = m84364c(m84361b());
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", m84361b());
        if (c24230cpM84364c == null) {
            arrayList2.add(str3);
            Map<String, C24230cp> map = f76253b;
            synchronized (map) {
                try {
                    C24230cp c24230cp = map.get("resolver.msg.xiaomi.net");
                    if (c24230cp != null) {
                        Iterator<String> it = c24230cp.mo84314a(true).iterator();
                        while (it.hasNext()) {
                            arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it.next()));
                        }
                    }
                } finally {
                }
            }
        } else {
            arrayList2 = c24230cpM84364c.m84313a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (InterfaceC24197bg interfaceC24197bg : arrayList3) {
                builderBuildUpon.appendQueryParameter(interfaceC24197bg.mo84135a(), interfaceC24197bg.mo84136b());
            }
            try {
                b bVar = this.f76258a;
                return bVar == null ? C24198bh.m84145a(f76249a, new URL(builderBuildUpon.toString())) : bVar.mo84374a(builderBuildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        AbstractC24090b.m83710a("network exception: " + e.getMessage());
        throw e;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C24230cp> m84354a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m84369d();
        synchronized (this.f76260a) {
            try {
                m84359a();
                for (String str : this.f76260a.keySet()) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            } finally {
            }
        }
        Map<String, C24230cp> map = f76253b;
        synchronized (map) {
            try {
                for (Object obj : map.values().toArray()) {
                    C24230cp c24230cp = (C24230cp) obj;
                    if (!c24230cp.mo84330b()) {
                        f76253b.remove(c24230cp.f76236b);
                    }
                }
            } finally {
            }
        }
        if (!arrayList.contains(m84361b())) {
            arrayList.add(m84361b());
        }
        ArrayList<C24230cp> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = C24198bh.m84156e(f76249a) ? UtilityImpl.NET_TYPE_WIFI : "wap";
            String strMo84353a = mo84353a(arrayList, str2, this.f76259a, true);
            if (!TextUtils.isEmpty(strMo84353a)) {
                JSONObject jSONObject3 = new JSONObject(strMo84353a);
                AbstractC24090b.m83716b(strMo84353a);
                if (C5750cb.f21390k.equalsIgnoreCase(jSONObject3.getString("S"))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString(DistrictSearchQuery.KEYWORDS_PROVINCE);
                    String string2 = jSONObject4.getString(DistrictSearchQuery.KEYWORDS_CITY);
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString(TbAuthConstants.f4322IP);
                    String string5 = jSONObject4.getString(DistrictSearchQuery.KEYWORDS_COUNTRY);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    AbstractC24090b.m83717c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            AbstractC24090b.m83710a("no bucket found for " + str3);
                            jSONObject = jSONObject5;
                        } else {
                            C24230cp c24230cp2 = new C24230cp(str3);
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i3);
                                if (TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                } else {
                                    jSONObject2 = jSONObject5;
                                    c24230cp2.m84318a(new C24239cy(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i2, c24230cp2);
                            c24230cp2.f76241g = string5;
                            c24230cp2.f76237c = string;
                            c24230cp2.f76239e = string3;
                            c24230cp2.f76240f = string4;
                            c24230cp2.f76238d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                c24230cp2.m84316a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                c24230cp2.m84327b(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has(RemoteMessageConst.TTL)) {
                                c24230cp2.m84317a(((long) jSONObject4.getInt(RemoteMessageConst.TTL)) * 1000);
                            }
                            m84357a(c24230cp2.m84311a());
                        }
                        i2++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j = jSONObject4.has("reserved-ttl") ? ((long) jSONObject4.getInt("reserved-ttl")) * 1000 : 604800000L;
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                AbstractC24090b.m83710a("no bucket found for " + next);
                            } else {
                                C24230cp c24230cp3 = new C24230cp(next);
                                c24230cp3.m84317a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        c24230cp3.m84318a(new C24239cy(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                Map<String, C24230cp> map2 = f76253b;
                                synchronized (map2) {
                                    try {
                                        if (this.f76257a.mo84344a(next)) {
                                            map2.put(next, c24230cp3);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            C24230cp c24230cp4 = arrayList2.get(i5);
            if (c24230cp4 != null) {
                m84358a(arrayList.get(i5), c24230cp4);
            }
        }
        m84366c();
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m84355a() {
        JSONObject jSONObject;
        synchronized (this.f76260a) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("ver", 2);
                JSONArray jSONArray = new JSONArray();
                Iterator<C24231cq> it = this.f76260a.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m84337a());
                }
                jSONObject.put("data", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<C24230cp> it2 = f76253b.values().iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next().m84315a());
                }
                jSONObject.put("reserved", jSONArray2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m84356a() {
        synchronized (this.f76260a) {
            this.f76260a.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84357a(String str) {
        this.f76262b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m84358a(String str, C24230cp c24230cp) {
        if (TextUtils.isEmpty(str) || c24230cp == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + c24230cp);
        }
        if (this.f76257a.mo84344a(str)) {
            synchronized (this.f76260a) {
                try {
                    m84359a();
                    if (this.f76260a.containsKey(str)) {
                        this.f76260a.get(str).m84338a(c24230cp);
                    } else {
                        C24231cq c24231cq = new C24231cq(str);
                        c24231cq.m84338a(c24230cp);
                        this.f76260a.put(str, c24231cq);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84359a() {
        synchronized (this.f76260a) {
            try {
                if (f76252a) {
                    return true;
                }
                f76252a = true;
                this.f76260a.clear();
                try {
                    String strM84368d = m84368d();
                    if (!TextUtils.isEmpty(strM84368d)) {
                        m84363b(strM84368d);
                        AbstractC24090b.m83716b("loading the new hosts succeed");
                        return true;
                    }
                } catch (Throwable th) {
                    AbstractC24090b.m83710a("load bucket failure: " + th.getMessage());
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C24230cp m84360b(String str) {
        return m84352a(str, true);
    }

    /* JADX INFO: renamed from: b */
    public String m84361b() {
        String strM85952a = C24441a.m85951a(f76249a).m85952a();
        return (TextUtils.isEmpty(strM85952a) || PushChannelRegion.China.name().equals(strM85952a)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* JADX INFO: renamed from: b */
    public void m84362b() {
        ArrayList<String> arrayList;
        synchronized (this.f76260a) {
            try {
                m84359a();
                arrayList = new ArrayList<>(this.f76260a.keySet());
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C24231cq c24231cq = this.f76260a.get(arrayList.get(size));
                    if (c24231cq != null && c24231cq.m84333a() != null) {
                        arrayList.remove(size);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<C24230cp> arrayListM84354a = m84354a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListM84354a.get(i) != null) {
                m84358a(arrayList.get(i), arrayListM84354a.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84363b(String str) {
        synchronized (this.f76260a) {
            try {
                this.f76260a.clear();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ver") != 2) {
                    throw new JSONException("Bad version");
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        C24231cq c24231cqM84334a = new C24231cq().m84334a(jSONArrayOptJSONArray.getJSONObject(i));
                        this.f76260a.put(c24231cqM84334a.m84335a(), c24231cqM84334a);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                        String strOptString = jSONObject2.optString("host");
                        if (!TextUtils.isEmpty(strOptString)) {
                            try {
                                C24230cp c24230cpM84310a = new C24230cp(strOptString).m84310a(jSONObject2);
                                f76253b.put(c24230cpM84310a.f76236b, c24230cpM84310a);
                                AbstractC24090b.m83710a("load local reserved host for " + c24230cpM84310a.f76236b);
                            } catch (JSONException unused) {
                                AbstractC24090b.m83710a("parse reserved host fail.");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public C24230cp m84364c(String str) {
        C24231cq c24231cq;
        C24230cp c24230cpM84333a;
        synchronized (this.f76260a) {
            m84359a();
            c24231cq = this.f76260a.get(str);
        }
        if (c24231cq == null || (c24230cpM84333a = c24231cq.m84333a()) == null) {
            return null;
        }
        return c24230cpM84333a;
    }

    /* JADX INFO: renamed from: c */
    public String m84365c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f76260a) {
            try {
                for (Map.Entry<String, C24231cq> entry : this.f76260a.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append(":\n");
                    sb.append(entry.getValue().toString());
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void m84366c() {
        synchronized (this.f76260a) {
            try {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f76249a.openFileOutput(m84371e(), 0)));
                    String string = m84355a().toString();
                    if (!TextUtils.isEmpty(string)) {
                        bufferedWriter.write(string);
                    }
                    bufferedWriter.close();
                } catch (Exception e) {
                    AbstractC24090b.m83710a("persist bucket failure: " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C24230cp m84367d(String str) {
        C24230cp c24230cp;
        Map<String, C24230cp> map = f76253b;
        synchronized (map) {
            c24230cp = map.get(str);
        }
        return c24230cp;
    }

    /* JADX INFO: renamed from: d */
    public String m84368d() {
        BufferedReader bufferedReader;
        File file;
        try {
            file = new File(f76249a.getFilesDir(), m84371e());
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            if (!file.isFile()) {
                C24532z.m86369a((Closeable) null);
                return null;
            }
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return sb.toString();
                    }
                    sb.append(line);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            AbstractC24090b.m83710a("load host exception " + th.getMessage());
            return null;
        } finally {
            C24532z.m86369a(bufferedReader);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m84369d() {
        String next;
        synchronized (this.f76260a) {
            try {
                Iterator<C24231cq> it = this.f76260a.values().iterator();
                while (it.hasNext()) {
                    it.next().m84339a(true);
                }
                while (true) {
                    Iterator<String> it2 = this.f76260a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f76260a.get(next).m84336a().isEmpty()) {
                            break;
                        }
                    }
                    this.f76260a.remove(next);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public C24230cp m84370e(String str) {
        if (System.currentTimeMillis() - this.f76263c <= this.f76256a * 60000) {
            return null;
        }
        this.f76263c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        C24230cp c24230cp = m84354a(arrayList).get(0);
        if (c24230cp != null) {
            this.f76256a = 0L;
            return c24230cp;
        }
        long j = this.f76256a;
        if (j >= 15) {
            return null;
        }
        this.f76256a = j + 1;
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m84371e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f76249a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }

    /* JADX INFO: renamed from: f */
    public final String m84372f() {
        try {
            PackageInfo packageInfo = f76249a.getPackageManager().getPackageInfo(f76249a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }
}
