package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.z */
/* JADX INFO: loaded from: classes5.dex */
public class C13015z {

    /* JADX INFO: renamed from: e */
    private Set<String> f54941e = new HashSet();

    /* JADX INFO: renamed from: f */
    private Set<String> f54942f = new HashSet();

    /* JADX INFO: renamed from: g */
    private Set<String> f54943g = new HashSet();

    /* JADX INFO: renamed from: h */
    private Set<String> f54944h = new HashSet();

    /* JADX INFO: renamed from: a */
    private String f54937a = C12997i.m58615a("f118f1f9431de3a626df48d7302911", "0820");

    /* JADX INFO: renamed from: b */
    private String f54938b = C12997i.m58615a("f118f1ef4616f3fc27d1", "0820");

    /* JADX INFO: renamed from: c */
    private String f54939c = C12997i.m58615a("f118f1e84f0bf5ba3bd1579c6d35", "0820");

    /* JADX INFO: renamed from: d */
    private String f54940d = C12997i.m58615a("fc03e7a44510", "0820");

    /* JADX INFO: renamed from: a */
    public JSONArray m58997a(Context context) throws Throwable {
        BufferedReader bufferedReader;
        int iIndexOf;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            try {
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                hashSet2.add("/system/fr");
                hashSet2.add("/system/em");
                hashSet2.add("/apex/com.");
                hashSet2.add("/data/dalv");
                hashSet2.add("/system/li");
                hashSet2.add("/vendor/li");
                hashSet2.add("/system/ve");
                String packageName = context.getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    this.f54941e.clear();
                    this.f54942f.clear();
                    this.f54943g.clear();
                    this.f54944h.clear();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.endsWith(".apk") || line.endsWith(".jar") || line.endsWith(".dex") || line.endsWith(".odex") || line.endsWith(".so")) {
                            if (!line.contains("gson.jar") && !line.contains("volley.jar") && !line.contains("FwkPlugin") && (iIndexOf = line.indexOf(47)) >= 0) {
                                String strSubstring = line.substring(iIndexOf);
                                if (strSubstring.contains(this.f54937a) || strSubstring.contains(this.f54938b) || strSubstring.contains(this.f54939c)) {
                                    this.f54941e.add(strSubstring);
                                } else {
                                    if (strSubstring.contains(this.f54940d) && !strSubstring.contains("libart.so") && !strSubstring.contains("libart64.so")) {
                                        this.f54944h.add(strSubstring);
                                    }
                                    if (!strSubstring.contains("es/.0/") && !strSubstring.contains("app_DvaPlugin") && !strSubstring.contains("/system_ext/") && (!strSubstring.contains(packageName) || strSubstring.contains("odex_cache") || strSubstring.contains("app_"))) {
                                        String strSubstring2 = strSubstring.length() > 10 ? strSubstring.substring(0, 10) : strSubstring;
                                        if (!strSubstring.contains("FeatureFramework") && !strSubstring.contains("GmsConfigOverlay") && !strSubstring.contains("/system/app/") && !strSubstring.contains("/system/vendor/lib/") && !strSubstring.contains("/hw_") && !strSubstring.contains("/system/product/lib")) {
                                            if (strSubstring.contains("mokee-") || strSubstring.contains("mokee.")) {
                                                this.f54942f.add(strSubstring);
                                            } else if (strSubstring.contains("lineageos-") || strSubstring.contains("lineageos.") || strSubstring.contains("Hook") || strSubstring.contains("hook")) {
                                                this.f54943g.add(strSubstring);
                                            } else if (strSubstring.contains("posedBridge") || !hashSet2.contains(strSubstring2)) {
                                                hashSet.add(strSubstring);
                                                if (hashSet.size() > 15 || this.f54941e.size() > 10 || this.f54942f.size() > 10 || this.f54943g.size() > 10) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (hashSet.size() > 0) {
                        JSONArray jSONArray = new JSONArray((Collection<?>) hashSet);
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                        return jSONArray;
                    }
                } else {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            } catch (Exception unused3) {
                if (bufferedReader != null) {
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m58996a() {
        try {
            Set<String> set = this.f54942f;
            if (set == null || set.size() <= 0) {
                return 0;
            }
            return this.f54942f.size();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public Set<String> m58998b() {
        try {
            Set<String> set = this.f54943g;
            if (set == null || set.size() <= 0) {
                return null;
            }
            return this.f54943g;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Set<String> m58999c() {
        try {
            Set<String> set = this.f54944h;
            if (set == null || set.size() <= 0) {
                return null;
            }
            return this.f54944h;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m59000d() {
        try {
            Set<String> set = this.f54941e;
            if (set == null || set.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (String str : this.f54941e) {
                if (str.contains(this.f54937a)) {
                    jSONObject.put("0", 1);
                } else if (str.contains(this.f54938b)) {
                    jSONObject.put("1", 1);
                } else if (str.contains(this.f54939c)) {
                    jSONObject.put("2", 1);
                }
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public Set m59001e() {
        try {
            HashSet hashSet = new HashSet();
            Set<String> set = this.f54941e;
            if (set == null || set.size() <= 0) {
                return null;
            }
            for (String str : this.f54941e) {
                if (str.endsWith("dex")) {
                    hashSet.add(str);
                }
                if (hashSet.size() > 5) {
                    break;
                }
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
