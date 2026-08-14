package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24372i;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.b */
/* JADX INFO: loaded from: classes8.dex */
public class C24138b {

    /* JADX INFO: renamed from: a */
    public static volatile C24138b f75980a;

    /* JADX INFO: renamed from: a */
    public Context f75981a;

    /* JADX INFO: renamed from: a */
    public a f75982a;

    /* JADX INFO: renamed from: a */
    public String f75983a;

    /* JADX INFO: renamed from: a */
    public Map<String, a> f75984a;

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f75986a;

        /* JADX INFO: renamed from: a */
        public String f75987a;

        /* JADX INFO: renamed from: b */
        public String f75989b;

        /* JADX INFO: renamed from: c */
        public String f75991c;

        /* JADX INFO: renamed from: d */
        public String f75992d;

        /* JADX INFO: renamed from: e */
        public String f75993e;

        /* JADX INFO: renamed from: f */
        public String f75994f;

        /* JADX INFO: renamed from: g */
        public String f75995g;

        /* JADX INFO: renamed from: h */
        public String f75996h;

        /* JADX INFO: renamed from: a */
        public boolean f75988a = true;

        /* JADX INFO: renamed from: b */
        public boolean f75990b = false;

        /* JADX INFO: renamed from: a */
        public int f75985a = 1;

        public a(Context context) {
            this.f75986a = context;
        }

        /* JADX INFO: renamed from: a */
        public static String m83941a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f75987a);
                jSONObject.put("appToken", aVar.f75989b);
                jSONObject.put("regId", aVar.f75991c);
                jSONObject.put("regSec", aVar.f75992d);
                jSONObject.put("devId", aVar.f75994f);
                jSONObject.put("vName", aVar.f75993e);
                jSONObject.put("valid", aVar.f75988a);
                jSONObject.put("paused", aVar.f75990b);
                jSONObject.put("envType", aVar.f75985a);
                jSONObject.put("regResource", aVar.f75995g);
                return jSONObject.toString();
            } catch (Throwable th) {
                AbstractC24090b.m83713a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m83942a() {
            Context context = this.f75986a;
            return C24318g.m84966a(context, context.getPackageName());
        }

        /* JADX INFO: renamed from: a */
        public void m83943a() {
            C24138b.m83917a(this.f75986a).edit().clear().commit();
            this.f75987a = null;
            this.f75989b = null;
            this.f75991c = null;
            this.f75992d = null;
            this.f75994f = null;
            this.f75993e = null;
            this.f75988a = false;
            this.f75990b = false;
            this.f75996h = null;
            this.f75985a = 1;
        }

        /* JADX INFO: renamed from: a */
        public void m83944a(int i) {
            this.f75985a = i;
        }

        /* JADX INFO: renamed from: a */
        public void m83945a(String str, String str2) {
            this.f75991c = str;
            this.f75992d = str2;
            this.f75994f = C24372i.m85447l(this.f75986a);
            this.f75993e = m83942a();
            this.f75988a = true;
        }

        /* JADX INFO: renamed from: a */
        public void m83946a(String str, String str2, String str3) {
            this.f75987a = str;
            this.f75989b = str2;
            this.f75995g = str3;
            SharedPreferences.Editor editorEdit = C24138b.m83917a(this.f75986a).edit();
            editorEdit.putString("appId", this.f75987a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        /* JADX INFO: renamed from: a */
        public void m83947a(boolean z) {
            this.f75990b = z;
        }

        /* JADX INFO: renamed from: a */
        public boolean m83948a() {
            return m83949a(this.f75987a, this.f75989b);
        }

        /* JADX INFO: renamed from: a */
        public boolean m83949a(String str, String str2) {
            boolean zEquals = TextUtils.equals(this.f75987a, str);
            boolean zEquals2 = TextUtils.equals(this.f75989b, str2);
            boolean z = !TextUtils.isEmpty(this.f75991c);
            boolean z2 = !TextUtils.isEmpty(this.f75992d);
            boolean z3 = TextUtils.equals(this.f75994f, C24372i.m85447l(this.f75986a)) || TextUtils.equals(this.f75994f, C24372i.m85446k(this.f75986a));
            boolean z4 = zEquals && zEquals2 && z && z2 && z3;
            if (!z4) {
                AbstractC24090b.m83719e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        /* JADX INFO: renamed from: b */
        public void m83950b() {
            this.f75988a = false;
            C24138b.m83917a(this.f75986a).edit().putBoolean("valid", this.f75988a).commit();
        }

        /* JADX INFO: renamed from: b */
        public void m83951b(String str, String str2, String str3) {
            this.f75991c = str;
            this.f75992d = str2;
            this.f75994f = C24372i.m85447l(this.f75986a);
            this.f75993e = m83942a();
            this.f75988a = true;
            this.f75996h = str3;
            SharedPreferences.Editor editorEdit = C24138b.m83917a(this.f75986a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f75994f);
            editorEdit.putString("vName", m83942a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }
    }

    public C24138b(Context context) {
        this.f75981a = context;
        m83934c();
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m83917a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C24138b m83918a(Context context) {
        if (f75980a == null) {
            synchronized (C24138b.class) {
                try {
                    if (f75980a == null) {
                        f75980a = new C24138b(context);
                    }
                } finally {
                }
            }
        }
        return f75980a;
    }

    /* JADX INFO: renamed from: a */
    public int m83919a() {
        return this.f75982a.f75985a;
    }

    /* JADX INFO: renamed from: a */
    public String m83920a() {
        return this.f75982a.f75987a;
    }

    /* JADX INFO: renamed from: a */
    public void m83921a() {
        this.f75982a.m83943a();
    }

    /* JADX INFO: renamed from: a */
    public void m83922a(int i) {
        this.f75982a.m83944a(i);
        m83917a(this.f75981a).edit().putInt("envType", i).commit();
    }

    /* JADX INFO: renamed from: a */
    public void m83923a(String str) {
        SharedPreferences.Editor editorEdit = m83917a(this.f75981a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f75982a.f75993e = str;
    }

    /* JADX INFO: renamed from: a */
    public void m83924a(String str, a aVar) {
        this.f75984a.put(str, aVar);
        m83917a(this.f75981a).edit().putString("hybrid_app_info_" + str, a.m83941a(aVar)).commit();
    }

    /* JADX INFO: renamed from: a */
    public void m83925a(String str, String str2, String str3) {
        this.f75982a.m83946a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public void m83926a(boolean z) {
        this.f75982a.m83947a(z);
        m83917a(this.f75981a).edit().putBoolean("paused", z).commit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m83927a() {
        Context context = this.f75981a;
        return !TextUtils.equals(C24318g.m84966a(context, context.getPackageName()), this.f75982a.f75993e);
    }

    /* JADX INFO: renamed from: a */
    public boolean m83928a(String str, String str2) {
        return this.f75982a.m83949a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public String m83929b() {
        return this.f75982a.f75989b;
    }

    /* JADX INFO: renamed from: b */
    public void m83930b() {
        this.f75982a.m83950b();
    }

    /* JADX INFO: renamed from: b */
    public void m83931b(String str, String str2, String str3) {
        this.f75982a.m83951b(str, str2, str3);
    }

    /* JADX INFO: renamed from: b */
    public boolean m83932b() {
        if (this.f75982a.m83948a()) {
            return true;
        }
        AbstractC24090b.m83710a("Don't send message before initialization succeeded!");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public String m83933c() {
        return this.f75982a.f75991c;
    }

    /* JADX INFO: renamed from: c */
    public final void m83934c() {
        this.f75982a = new a(this.f75981a);
        this.f75984a = new HashMap();
        SharedPreferences sharedPreferencesM83917a = m83917a(this.f75981a);
        this.f75982a.f75987a = sharedPreferencesM83917a.getString("appId", null);
        this.f75982a.f75989b = sharedPreferencesM83917a.getString("appToken", null);
        this.f75982a.f75991c = sharedPreferencesM83917a.getString("regId", null);
        this.f75982a.f75992d = sharedPreferencesM83917a.getString("regSec", null);
        this.f75982a.f75994f = sharedPreferencesM83917a.getString("devId", null);
        if (!TextUtils.isEmpty(this.f75982a.f75994f) && C24372i.m85425a(this.f75982a.f75994f)) {
            this.f75982a.f75994f = C24372i.m85447l(this.f75981a);
            sharedPreferencesM83917a.edit().putString("devId", this.f75982a.f75994f).commit();
        }
        this.f75982a.f75993e = sharedPreferencesM83917a.getString("vName", null);
        this.f75982a.f75988a = sharedPreferencesM83917a.getBoolean("valid", true);
        this.f75982a.f75990b = sharedPreferencesM83917a.getBoolean("paused", false);
        this.f75982a.f75985a = sharedPreferencesM83917a.getInt("envType", 1);
        this.f75982a.f75995g = sharedPreferencesM83917a.getString("regResource", null);
        this.f75982a.f75996h = sharedPreferencesM83917a.getString("appRegion", null);
    }

    /* JADX INFO: renamed from: c */
    public boolean m83935c() {
        return this.f75982a.m83948a();
    }

    /* JADX INFO: renamed from: d */
    public String m83936d() {
        return this.f75982a.f75992d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m83937d() {
        return (TextUtils.isEmpty(this.f75982a.f75987a) || TextUtils.isEmpty(this.f75982a.f75989b) || TextUtils.isEmpty(this.f75982a.f75991c) || TextUtils.isEmpty(this.f75982a.f75992d)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public String m83938e() {
        return this.f75982a.f75995g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m83939e() {
        return this.f75982a.f75990b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m83940f() {
        return !this.f75982a.f75988a;
    }
}
