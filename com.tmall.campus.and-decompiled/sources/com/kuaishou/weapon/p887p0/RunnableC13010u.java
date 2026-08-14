package com.kuaishou.weapon.p887p0;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.u */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC13010u implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final int f54771a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f54772b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f54773c = 4;

    /* JADX INFO: renamed from: d */
    public static final int f54774d = 0;

    /* JADX INFO: renamed from: e */
    public static final int f54775e = 8;

    /* JADX INFO: renamed from: f */
    public static final int f54776f = 1;

    /* JADX INFO: renamed from: g */
    public static final int f54777g = 3;

    /* JADX INFO: renamed from: h */
    public static final int f54778h = 4;

    /* JADX INFO: renamed from: o */
    private static long f54779o;

    /* JADX INFO: renamed from: j */
    private Context f54781j;

    /* JADX INFO: renamed from: k */
    private C13006q f54782k;

    /* JADX INFO: renamed from: l */
    private C13009t f54783l;

    /* JADX INFO: renamed from: m */
    private File f54784m;

    /* JADX INFO: renamed from: n */
    private C12991dn f54785n;

    /* JADX INFO: renamed from: p */
    private int f54786p;

    /* JADX INFO: renamed from: r */
    private boolean f54788r;

    /* JADX INFO: renamed from: q */
    private int f54787q = 0;

    /* JADX INFO: renamed from: i */
    List<Integer> f54780i = new ArrayList();

    /* JADX INFO: renamed from: s */
    private Map<Integer, a> f54789s = new HashMap();

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.u$a */
    public class a {

        /* JADX INFO: renamed from: a */
        int f54790a;

        public a(int i) {
            this.f54790a = i;
        }
    }

    public RunnableC13010u(Context context, int i, boolean z) {
        this.f54786p = 0;
        this.f54788r = false;
        this.f54781j = context;
        this.f54782k = C13006q.m58687a(context);
        this.f54783l = C13009t.m58713a(context);
        this.f54785n = C12991dn.m58560a(context);
        this.f54784m = new File(context.getFilesDir(), ".tmp");
        this.f54786p = i;
        this.f54788r = z;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58730a() {
        try {
            String str = C12969cs.f54424a + C12969cs.f54430g;
            String strM58450a = C12970ct.m58450a(this.f54781j);
            if (!TextUtils.isEmpty(strM58450a)) {
                str = str + "?" + strM58450a;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectM58455c = C12970ct.m58455c(this.f54781j);
            if (jSONObjectM58455c != null) {
                jSONObject.put("data", new C12935bl(this.f54781j).m58325c(jSONObjectM58455c.toString()));
            }
            C13001l c13001lM58629a = C13001l.m58629a(this.f54781j);
            C13002m c13002m = new C13002m(str, jSONObject);
            c13002m.m58641a(WeaponHI.cookieData);
            c13002m.m58643b(WeaponHI.encryENV);
            JSONObject jSONObject2 = new JSONObject(c13001lM58629a.m58633a(c13002m));
            int iOptInt = jSONObject2.optInt("result", 0);
            if (iOptInt != 1) {
                if (iOptInt != -7) {
                    return null;
                }
                C12991dn.m58560a(this.f54781j).m58564a(C12991dn.f54621a, 1, false);
                return null;
            }
            String strM58322a = new C12935bl(this.f54781j).m58322a(jSONObject2.getString("antispamPluginManageRsp"));
            if (TextUtils.isEmpty(strM58322a)) {
                if (this.f54787q == 0) {
                    this.f54787q = 8;
                }
                throw new NetworkErrorException("kuaishou risk pluginloader response is null");
            }
            JSONObject jSONObject3 = new JSONObject(strM58322a);
            if (jSONObject3.optInt("status", 0) == 1) {
                return jSONObject3.optJSONObject("plugin");
            }
            C12991dn c12991dn = this.f54785n;
            if (c12991dn == null) {
                return null;
            }
            c12991dn.m58565a(C12991dn.f54622b, System.currentTimeMillis(), true);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator<String> it;
        JSONObject jSONObject;
        boolean z;
        try {
            synchronized (RunnableC13010u.class) {
                try {
                    int i = this.f54786p;
                    if (i == 1 || i == 2 || i == 4 || this.f54788r || System.currentTimeMillis() - f54779o >= 300000) {
                        this.f54783l.m58727d();
                        f54779o = System.currentTimeMillis();
                        if ((System.currentTimeMillis() - this.f54785n.m58562a(C12991dn.f54622b)) - (((long) this.f54785n.m58561a(C12991dn.f54623c, 6)) * C12930bg.f54279s) > 0) {
                            List<C13008s> listM58718a = this.f54783l.m58718a();
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList<C13008s> arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            JSONObject jSONObjectM58730a = m58730a();
                            if (jSONObjectM58730a == null) {
                                throw new Exception("pluginJsonObject is null ");
                            }
                            boolean z2 = false;
                            try {
                                boolean zM58539b = C12988dk.m58539b(this.f54781j);
                                Iterator<String> itKeys = jSONObjectM58730a.keys();
                                HashSet hashSet = new HashSet();
                                boolean z3 = false;
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    if (zM58539b && next.endsWith("64")) {
                                        if (next.length() > 3) {
                                            hashSet.add(next.substring(0, next.length() - 3));
                                            hashSet.add(next.substring(0, next.length() - 3) + ".32");
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                    } else if (!zM58539b && next.endsWith("32")) {
                                        if (next.length() > 3) {
                                            hashSet.add(next.substring(0, next.length() - 3));
                                            hashSet.add(next.substring(0, next.length() - 3) + ".64");
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                    } else if (zM58539b && next.endsWith("v8")) {
                                        if (next.length() > 3) {
                                            hashSet.add(next.substring(0, next.length() - 3));
                                            hashSet.add(next.substring(0, next.length() - 3) + ".v7");
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                        }
                                    } else if (!zM58539b && next.endsWith("v7")) {
                                        if (next.length() > 3) {
                                            hashSet.add(next.substring(0, next.length() - 3));
                                            hashSet.add(next.substring(0, next.length() - 3) + ".v8");
                                        }
                                        z3 = true;
                                    }
                                }
                                if (z3) {
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        jSONObjectM58730a.remove((String) it2.next());
                                    }
                                }
                                z2 = z3;
                            } catch (Throwable unused) {
                            }
                            Iterator<String> itKeys2 = jSONObjectM58730a.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                C13008s c13008sM58648a = C13004o.m58648a(jSONObjectM58730a.optJSONObject(next2));
                                if (c13008sM58648a != null) {
                                    if (z2 && !c13008sM58648a.f54738y && (next2.endsWith("32") || next2.endsWith("64") || next2.endsWith("v7") || next2.endsWith("v8"))) {
                                        c13008sM58648a.f54738y = true;
                                    }
                                    if (c13008sM58648a.f54735v) {
                                        arrayList4.add(next2);
                                    }
                                    if (!c13008sM58648a.f54738y) {
                                        arrayList3.add(c13008sM58648a);
                                    }
                                    int iIndexOf = listM58718a.indexOf(c13008sM58648a);
                                    if (iIndexOf >= 0 && c13008sM58648a.f54738y) {
                                        C13008s c13008s = listM58718a.get(iIndexOf);
                                        if (C12989dl.m58546b(c13008sM58648a.f54717d, c13008s.f54717d)) {
                                            int i2 = c13008sM58648a.f54737x;
                                            if (i2 != c13008s.f54737x) {
                                                this.f54783l.m58726c(c13008sM58648a.f54714a, i2);
                                            }
                                            if (!this.f54783l.m58728d(c13008sM58648a.f54714a)) {
                                                arrayList2.add(c13008sM58648a);
                                            }
                                            it = itKeys2;
                                            jSONObject = jSONObjectM58730a;
                                            z = z2;
                                        } else {
                                            jSONObject = jSONObjectM58730a;
                                            z = z2;
                                            it = itKeys2;
                                            this.f54785n.m58565a(C12991dn.f54622b, System.currentTimeMillis(), true);
                                            int i3 = c13008sM58648a.f54737x;
                                            if (i3 != c13008s.f54737x) {
                                                this.f54783l.m58726c(c13008sM58648a.f54714a, i3);
                                            }
                                            arrayList.add(c13008sM58648a);
                                        }
                                        listM58718a.remove(iIndexOf);
                                    } else {
                                        it = itKeys2;
                                        jSONObject = jSONObjectM58730a;
                                        z = z2;
                                        if (c13008sM58648a.f54738y) {
                                            arrayList2.add(c13008sM58648a);
                                        }
                                    }
                                    jSONObjectM58730a = jSONObject;
                                    z2 = z;
                                    itKeys2 = it;
                                }
                            }
                            for (C13008s c13008s2 : listM58718a) {
                                if (!arrayList4.contains(c13008s2.f54716c)) {
                                    List<Integer> list = this.f54780i;
                                    if (list != null) {
                                        list.add(Integer.valueOf(c13008s2.f54714a));
                                    }
                                    this.f54782k.m58692a(c13008s2.f54716c);
                                }
                            }
                            for (C13008s c13008s3 : arrayList3) {
                                if (!arrayList4.contains(c13008s3.f54716c)) {
                                    List<Integer> list2 = this.f54780i;
                                    if (list2 != null) {
                                        list2.add(Integer.valueOf(c13008s3.f54714a));
                                    }
                                    this.f54782k.m58692a(c13008s3.f54716c);
                                }
                            }
                            ArrayList<C13008s> arrayList5 = new ArrayList();
                            if (arrayList2.size() != 0) {
                                arrayList5.addAll(arrayList2);
                            }
                            if (arrayList.size() != 0) {
                                arrayList5.addAll(arrayList);
                            }
                            for (C13008s c13008s4 : arrayList5) {
                                if (c13008s4 != null) {
                                    if (arrayList.contains(c13008s4)) {
                                        this.f54782k.m58694a(c13008s4.f54714a, c13008s4.f54717d, (PackageInfo) null);
                                    } else if (arrayList2.contains(c13008s4)) {
                                        m58729a(c13008s4);
                                    }
                                }
                            }
                        } else {
                            this.f54782k.m58698c();
                            this.f54783l.m58721b();
                        }
                    }
                } finally {
                    WeaponHI.m58040iD();
                }
            }
        } catch (Throwable unused2) {
            this.f54782k.m58698c();
            this.f54783l.m58721b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m58729a(C13008s c13008s) {
        try {
            if (!TextUtils.isEmpty(c13008s.f54723j) && c13008s.f54723j.length() >= 10) {
                if (!this.f54784m.exists()) {
                    this.f54784m.mkdir();
                }
                File file = new File(this.f54784m, c13008s.f54714a + "-" + c13008s.f54717d + ".tmp");
                File file2 = new File(this.f54784m, c13008s.f54714a + "-" + c13008s.f54717d + ".zip");
                boolean zM58638a = C13001l.m58629a(this.f54781j).m58638a(c13008s.f54722i, file);
                if (!zM58638a) {
                    zM58638a = C13001l.m58629a(this.f54781j).m58638a(c13008s.f54722i, file);
                }
                if (zM58638a) {
                    if (file2.exists()) {
                        file2.delete();
                    }
                    int iM58186c = C12923b.m58186c(file.getAbsolutePath(), file2.getAbsolutePath(), C12950c.m58372a("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes(SymbolExpUtil.CHARSET_UTF8), 2));
                    if (iM58186c != 0) {
                        if (file2.exists()) {
                            file2.delete();
                        }
                        zM58638a = false;
                    }
                    if (iM58186c == 0 && file.exists()) {
                        file.delete();
                    }
                } else {
                    this.f54789s.put(Integer.valueOf(c13008s.f54714a), new a(3));
                }
                String strM58582a = C12994f.m58582a(file2);
                if (zM58638a && c13008s.f54723j.equals(strM58582a)) {
                    C12989dl.m58541a(file2.getAbsolutePath(), Boolean.TRUE);
                    c13008s.f54718e = file2.getAbsolutePath();
                    if (this.f54782k.m58695a(c13008s, (String) null, (String) null)) {
                        Map<Integer, a> map = this.f54789s;
                        if (map != null && !map.containsKey(Integer.valueOf(c13008s.f54714a))) {
                            this.f54789s.put(Integer.valueOf(c13008s.f54714a), new a(1));
                        }
                        this.f54785n.m58565a(C12991dn.f54622b, System.currentTimeMillis(), true);
                        return;
                    }
                    Map<Integer, a> map2 = this.f54789s;
                    if (map2 != null && !map2.containsKey(Integer.valueOf(c13008s.f54714a))) {
                        this.f54789s.put(Integer.valueOf(c13008s.f54714a), new a(4));
                    }
                    this.f54782k.m58694a(c13008s.f54714a, c13008s.f54717d, (PackageInfo) null);
                    return;
                }
                if (file.exists()) {
                    file.length();
                    file.delete();
                }
                this.f54782k.m58694a(c13008s.f54714a, c13008s.f54717d, (PackageInfo) null);
                return;
            }
            this.f54782k.m58694a(c13008s.f54714a, c13008s.f54717d, (PackageInfo) null);
        } catch (Throwable unused) {
            this.f54782k.m58694a(c13008s.f54714a, c13008s.f54717d, (PackageInfo) null);
        }
    }
}
