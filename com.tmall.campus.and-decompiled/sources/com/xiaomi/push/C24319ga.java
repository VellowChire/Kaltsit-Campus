package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ga */
/* JADX INFO: loaded from: classes8.dex */
public class C24319ga extends AbstractC24321gc {

    /* JADX INFO: renamed from: a */
    public a f76733a;

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f76734a;

    /* JADX INFO: renamed from: com.xiaomi.push.ga$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final a f76735a = new a("get");

        /* JADX INFO: renamed from: b */
        public static final a f76736b = new a("set");

        /* JADX INFO: renamed from: c */
        public static final a f76737c = new a("result");

        /* JADX INFO: renamed from: d */
        public static final a f76738d = new a("error");

        /* JADX INFO: renamed from: e */
        public static final a f76739e = new a("command");

        /* JADX INFO: renamed from: a */
        public String f76740a;

        public a(String str) {
            this.f76740a = str;
        }

        /* JADX INFO: renamed from: a */
        public static a m84982a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = f76735a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = f76736b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = f76738d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = f76737c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = f76739e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        public String toString() {
            return this.f76740a;
        }
    }

    public C24319ga() {
        this.f76733a = a.f76735a;
        this.f76734a = new HashMap();
    }

    public C24319ga(Bundle bundle) {
        super(bundle);
        this.f76733a = a.f76735a;
        this.f76734a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f76733a = a.m84982a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public Bundle mo84976a() {
        Bundle bundleMo84976a = super.mo84976a();
        a aVar = this.f76733a;
        if (aVar != null) {
            bundleMo84976a.putString("ext_iq_type", aVar.toString());
        }
        return bundleMo84976a;
    }

    /* JADX INFO: renamed from: a */
    public a m84977a() {
        return this.f76733a;
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public String mo84978a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (m85013j() != null) {
            sb.append("id=\"" + m85013j() + "\" ");
        }
        if (m85016l() != null) {
            sb.append("to=\"");
            sb.append(C24332gn.m85050a(m85016l()));
            sb.append("\" ");
        }
        if (m85018m() != null) {
            sb.append("from=\"");
            sb.append(C24332gn.m85050a(m85018m()));
            sb.append("\" ");
        }
        if (m85014k() != null) {
            sb.append("chid=\"");
            sb.append(C24332gn.m85050a(m85014k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f76734a.entrySet()) {
            sb.append(C24332gn.m85050a(entry.getKey()));
            sb.append("=\"");
            sb.append(C24332gn.m85050a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f76733a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m84977a());
            str = "\">";
        }
        sb.append(str);
        String strMo84981b = mo84981b();
        if (strMo84981b != null) {
            sb.append(strMo84981b);
        }
        sb.append(m85022o());
        C24325gg c24325ggM85007a = m85007a();
        if (c24325ggM85007a != null) {
            sb.append(c24325ggM85007a.m85030a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m84979a(a aVar) {
        if (aVar == null) {
            aVar = a.f76735a;
        }
        this.f76733a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84980a(Map<String, String> map) {
        this.f76734a.putAll(map);
    }

    /* JADX INFO: renamed from: b */
    public String mo84981b() {
        return null;
    }
}
