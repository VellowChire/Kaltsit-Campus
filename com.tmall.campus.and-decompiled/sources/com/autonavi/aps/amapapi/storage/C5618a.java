package com.autonavi.aps.amapapi.storage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.amap.api.col.p0933l.C3949fk;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.restruct.C5611d;
import com.autonavi.aps.amapapi.restruct.C5612e;
import com.autonavi.aps.amapapi.restruct.C5616i;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.storage.a */
/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5618a {

    /* JADX INFO: renamed from: a */
    Hashtable<String, ArrayList<a>> f20712a = new Hashtable<>();

    /* JADX INFO: renamed from: i */
    private long f20720i = 0;

    /* JADX INFO: renamed from: j */
    private boolean f20721j = false;

    /* JADX INFO: renamed from: k */
    private String f20722k = "2.0.201501131131".replace(".", "");

    /* JADX INFO: renamed from: l */
    private String f20723l = null;

    /* JADX INFO: renamed from: b */
    boolean f20713b = true;

    /* JADX INFO: renamed from: c */
    long f20714c = 0;

    /* JADX INFO: renamed from: d */
    String f20715d = null;

    /* JADX INFO: renamed from: e */
    C5611d f20716e = null;

    /* JADX INFO: renamed from: m */
    private String f20724m = null;

    /* JADX INFO: renamed from: n */
    private long f20725n = 0;

    /* JADX INFO: renamed from: f */
    boolean f20717f = true;

    /* JADX INFO: renamed from: g */
    boolean f20718g = true;

    /* JADX INFO: renamed from: h */
    String f20719h = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    /* JADX INFO: renamed from: a */
    public final void m17535a(String str, StringBuilder sb, C5607a c5607a, Context context, boolean z) {
        try {
            if (C5635i.m17752a(c5607a)) {
                String str2 = str + "&" + c5607a.isOffset() + "&" + c5607a.m17353i() + "&" + c5607a.m17354j();
                if (!m17521a(str2, c5607a) || c5607a.m17345e().equals("mem") || c5607a.m17345e().equals(FileSchemeHandler.SCHEME) || c5607a.m17345e().equals("wifioff") || "-3".equals(c5607a.m17343d())) {
                    return;
                }
                if (m17525b()) {
                    m17526c();
                }
                JSONObject jSONObjectM17347f = c5607a.m17347f();
                if (C5635i.m17755a(jSONObjectM17347f, "offpct")) {
                    jSONObjectM17347f.remove("offpct");
                    c5607a.m17336a(jSONObjectM17347f);
                }
                if (str2.contains(UtilityImpl.NET_TYPE_WIFI)) {
                    if (TextUtils.isEmpty(sb)) {
                        return;
                    }
                    if (c5607a.getAccuracy() >= 300.0f) {
                        int i = 0;
                        for (String str3 : sb.toString().split("#")) {
                            if (str3.contains(SymbolExpUtil.SYMBOL_COMMA)) {
                                i++;
                            }
                        }
                        if (i >= 8) {
                            return;
                        }
                    } else if (c5607a.getAccuracy() <= 3.0f) {
                        return;
                    }
                    if (str2.contains("cgiwifi") && !TextUtils.isEmpty(c5607a.m17349g())) {
                        String strReplace = str2.replace("cgiwifi", "cgi");
                        C5607a c5607aM17351h = c5607a.m17351h();
                        if (C5635i.m17752a(c5607aM17351h)) {
                            m17535a(strReplace, new StringBuilder(), c5607aM17351h, context, true);
                        }
                    }
                } else if (str2.contains("cgi") && ((sb != null && sb.indexOf(SymbolExpUtil.SYMBOL_COMMA) != -1) || "4".equals(c5607a.m17343d()))) {
                    return;
                }
                C5607a c5607aM17514a = m17514a(str2, sb, false);
                if (C5635i.m17752a(c5607aM17514a) && c5607aM17514a.toStr().equals(c5607a.toStr(3))) {
                    return;
                }
                this.f20720i = C5635i.m17762b();
                a aVar = new a();
                aVar.m17538a(c5607a);
                aVar.m17539a(TextUtils.isEmpty(sb) ? null : sb.toString());
                if (this.f20712a.containsKey(str2)) {
                    this.f20712a.get(str2).add(aVar);
                } else {
                    ArrayList<a> arrayList = new ArrayList<>();
                    arrayList.add(aVar);
                    this.f20712a.put(str2, arrayList);
                }
                if (z) {
                    try {
                        m17518a(str2, c5607a, sb, context);
                    } catch (Throwable th) {
                        C5628b.m17647a(th, "Cache", AtomString.ATOM_add);
                    }
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "Cache", AtomString.ATOM_add);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17528a(Context context, String str, StringBuilder sb, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || !C5627a.m17621e()) {
            return null;
        }
        String str2 = str + "&" + this.f20717f + "&" + this.f20718g + "&" + this.f20719h;
        if (str2.contains(GeocodeSearch.GPS) || !C5627a.m17621e() || sb == null) {
            return null;
        }
        if (m17525b()) {
            m17526c();
            return null;
        }
        if (z && !this.f20721j) {
            try {
                String strM17516a = m17516a(str2, sb, context);
                m17526c();
                m17517a(context, strM17516a, z2);
            } catch (Throwable unused) {
            }
        }
        if (this.f20712a.isEmpty()) {
            return null;
        }
        return m17514a(str2, sb, z2);
    }

    /* JADX INFO: renamed from: a */
    private C5607a m17514a(String str, StringBuilder sb, boolean z) {
        a aVarM17515a;
        try {
            if (str.contains("cgiwifi") || str.contains(UtilityImpl.NET_TYPE_WIFI)) {
                aVarM17515a = m17515a(sb, str);
            } else {
                aVarM17515a = (str.contains("cgi") && this.f20712a.containsKey(str) && this.f20712a.get(str).size() > 0) ? this.f20712a.get(str).get(0) : null;
            }
            if (aVarM17515a != null && C5635i.m17752a(aVarM17515a.m17537a())) {
                C5607a c5607aM17537a = aVarM17515a.m17537a();
                c5607aM17537a.m17346e("mem");
                c5607aM17537a.m17352h(aVarM17515a.m17540b());
                if (!z && !C5627a.m17609a(c5607aM17537a.getTime())) {
                    Hashtable<String, ArrayList<a>> hashtable = this.f20712a;
                    if (hashtable != null && hashtable.containsKey(str)) {
                        this.f20712a.get(str).remove(aVarM17515a);
                    }
                }
                if (C5635i.m17752a(c5607aM17537a)) {
                    this.f20714c = 0L;
                }
                c5607aM17537a.setLocationType(4);
                return c5607aM17537a;
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "Cache", "get1");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private boolean m17525b() {
        long jM17762b = C5635i.m17762b();
        long j = this.f20720i;
        long j2 = jM17762b - j;
        if (j == 0) {
            return false;
        }
        return this.f20712a.size() > 360 || j2 > C5735bn.f21294e;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17521a(String str, C5607a c5607a) {
        if (TextUtils.isEmpty(str) || !C5635i.m17752a(c5607a) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    /* JADX INFO: renamed from: c */
    private void m17526c() {
        this.f20720i = 0L;
        if (!this.f20712a.isEmpty()) {
            this.f20712a.clear();
        }
        this.f20721j = false;
    }

    /* JADX INFO: renamed from: a */
    private a m17515a(StringBuilder sb, String str) {
        a aVar;
        char c;
        a aVar2;
        if (this.f20712a.isEmpty() || TextUtils.isEmpty(sb)) {
            return null;
        }
        if (!this.f20712a.containsKey(str)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        ArrayList<a> arrayList = this.f20712a.get(str);
        char c2 = 1;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            a aVar3 = arrayList.get(size);
            if (!TextUtils.isEmpty(aVar3.m17540b())) {
                if (!m17522a(aVar3.m17540b(), sb)) {
                    c = 0;
                } else {
                    if (C5635i.m17754a(aVar3.m17540b(), sb.toString())) {
                        aVar2 = aVar3;
                        aVar = aVar2;
                        break;
                    }
                    c = c2;
                }
                m17519a(aVar3.m17540b(), (Hashtable<String, String>) hashtable);
                m17519a(sb.toString(), (Hashtable<String, String>) hashtable2);
                hashtable3.clear();
                Iterator it = hashtable.keySet().iterator();
                while (it.hasNext()) {
                    hashtable3.put((String) it.next(), "");
                }
                Iterator it2 = hashtable2.keySet().iterator();
                while (it2.hasNext()) {
                    hashtable3.put((String) it2.next(), "");
                }
                Set setKeySet = hashtable3.keySet();
                double[] dArr = new double[setKeySet.size()];
                double[] dArr2 = new double[setKeySet.size()];
                Iterator it3 = setKeySet.iterator();
                int i = 0;
                while (it3 != null && it3.hasNext()) {
                    String str2 = (String) it3.next();
                    double d = 0.0d;
                    dArr[i] = hashtable.containsKey(str2) ? 1.0d : 0.0d;
                    if (hashtable2.containsKey(str2)) {
                        d = 1.0d;
                    }
                    dArr2[i] = d;
                    i++;
                }
                setKeySet.clear();
                double[] dArrM17524a = m17524a(dArr, dArr2);
                if (dArrM17524a[0] < 0.800000011920929d) {
                    aVar2 = aVar3;
                    if (dArrM17524a[c2] >= Math.min(C5627a.m17624g(), 0.618d) || (c != 0 && dArrM17524a[0] >= Math.min(C5627a.m17624g(), 0.618d))) {
                        aVar = aVar2;
                        break;
                    }
                } else {
                    aVar2 = aVar3;
                    aVar = aVar2;
                    break;
                }
            }
            size--;
            c2 = 1;
        }
        aVar = null;
        hashtable.clear();
        hashtable2.clear();
        hashtable3.clear();
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17522a(String str, StringBuilder sb) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb) || !str.contains(",access") || sb.indexOf(",access") == -1) {
            return false;
        }
        String[] strArrSplit = str.split(",access");
        if (strArrSplit[0].contains("#")) {
            String str2 = strArrSplit[0];
            strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
        } else {
            strSubstring = strArrSplit[0];
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        return sb.toString().contains(strSubstring + ",access");
    }

    /* JADX INFO: renamed from: a */
    private static void m17519a(String str, Hashtable<String, String> hashtable) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains("|")) {
                hashtable.put(str2, "");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static double[] m17524a(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < dArr.length; i3++) {
            double d4 = dArr[i3];
            d2 += d4 * d4;
            double d5 = dArr2[i3];
            d3 += d5 * d5;
            d += d4 * d5;
            if (d5 == 1.0d) {
                i2++;
                if (d4 == 1.0d) {
                    i++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d6 = i;
        dArr3[1] = (d6 * 1.0d) / ((double) i2);
        dArr3[2] = d6;
        for (int i4 = 0; i4 < 2; i4++) {
            if (dArr3[i4] > 1.0d) {
                dArr3[i4] = 1.0d;
            }
        }
        return dArr3;
    }

    /* JADX INFO: renamed from: a */
    public final void m17531a(Context context) {
        if (this.f20721j) {
            return;
        }
        try {
            m17526c();
            m17517a(context, (String) null, false);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Cache", "loadDB");
        }
        this.f20721j = true;
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.storage.a$a */
    /* JADX INFO: compiled from: Cache.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C5607a f20726a = null;

        /* JADX INFO: renamed from: b */
        private String f20727b = null;

        /* JADX INFO: renamed from: a */
        public final C5607a m17537a() {
            return this.f20726a;
        }

        /* JADX INFO: renamed from: a */
        public final void m17538a(C5607a c5607a) {
            this.f20726a = c5607a;
        }

        /* JADX INFO: renamed from: b */
        public final String m17540b() {
            return this.f20727b;
        }

        /* JADX INFO: renamed from: a */
        public final void m17539a(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f20727b = null;
            } else {
                this.f20727b = str.replace("##", "#");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m17516a(String str, StringBuilder sb, Context context) {
        String strSubstring;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.f20723l = C5635i.m17791l(context);
            if (str.contains("&")) {
                str = str.substring(0, str.indexOf("&"));
            }
            String strSubstring2 = str.substring(str.lastIndexOf("#") + 1);
            if (strSubstring2.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (strSubstring2.length() + 9)));
                String[] strArrSplit = sb.toString().split(",access");
                if (strArrSplit[0].contains("#")) {
                    String str2 = strArrSplit[0];
                    strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
                } else {
                    strSubstring = strArrSplit[0];
                }
                jSONObject.put("mmac", strSubstring);
            }
            return C3949fk.m4446b(C5617a.m17509a(jSONObject.toString().getBytes("UTF-8"), this.f20723l));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: a */
    private void m17518a(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) throws Exception {
        if (context == null) {
            return;
        }
        if (this.f20723l == null) {
            this.f20723l = C5635i.m17791l(context);
        }
        String strM17516a = m17516a(str, sb, context);
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb2.append("CREATE TABLE IF NOT EXISTS hist");
            sb2.append(this.f20722k);
            sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
            sb2.delete(0, sb2.length());
            sb2.append("REPLACE INTO ");
            sb2.append("hist");
            sb2.append(this.f20722k);
            sb2.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = strM17516a;
            byte[] bArrM17509a = C5617a.m17509a(sb.toString().getBytes("UTF-8"), this.f20723l);
            objArr[1] = bArrM17509a;
            objArr[2] = C5617a.m17509a(aMapLocation.toStr().getBytes("UTF-8"), this.f20723l);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            for (int i = 1; i < 3; i++) {
                objArr[i] = C3949fk.m4446b((byte[]) objArr[i]);
            }
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString(), objArr);
            sb2.delete(0, sb2.length());
            sb2.delete(0, sb2.length());
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th) {
            try {
                C5628b.m17647a(th, DXMonitorConstant.DX_MONITOR_DB, "updateHist");
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th2) {
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02b4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027e A[EDGE_INSN: B:134:0x027e->B:91:0x027e BREAK  A[LOOP:0: B:40:0x00d8->B:93:0x028e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028e A[LOOP:0: B:40:0x00d8->B:93:0x028e, LOOP_END] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17517a(Context context, String str, boolean z) throws Exception {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabase;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        StringBuilder sb;
        char c;
        int i;
        String str2;
        if (C5627a.m17621e() && context != null) {
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                int i2 = 0;
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
                try {
                    try {
                        if (!C5635i.m17749a(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                            if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                                return;
                            }
                            sQLiteDatabaseOpenOrCreateDatabase.close();
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if (!z) {
                            long jM17741a = C5635i.m17741a() - C5627a.m17618d();
                            sb2.append("time >");
                            sb2.append(jM17741a);
                            if (str != null) {
                                sb2.append(" and feature = '");
                                sb2.append(str + DXBindingXConstant.SINGLE_QUOTE);
                            }
                        } else {
                            long jM17741a2 = C5635i.m17741a() - C5735bn.f21294e;
                            sb2.append("time >");
                            sb2.append(jM17741a2);
                            if (str != null) {
                                sb2.append(" and feature = '");
                                sb2.append(str + DXBindingXConstant.SINGLE_QUOTE);
                            }
                        }
                        int i3 = 1;
                        cursorQuery = sQLiteDatabaseOpenOrCreateDatabase.query("hist" + this.f20722k, new String[]{DMRequester.HEADER_FEATURE_KEY, " nb", "loc"}, sb2.toString(), null, null, null, "time ASC", null);
                        try {
                            StringBuilder sb3 = new StringBuilder();
                            if (this.f20723l == null) {
                                try {
                                    this.f20723l = C5635i.m17791l(context);
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteDatabase2 = sQLiteDatabaseOpenOrCreateDatabase;
                                    C5628b.m17647a(th, DXMonitorConstant.DX_MONITOR_DB, "fetchHist p2");
                                }
                            }
                            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                            } else {
                                while (true) {
                                    if (cursorQuery.getString(i2).startsWith("{")) {
                                        jSONObject = new JSONObject(cursorQuery.getString(i2));
                                        sb3.delete(i2, sb3.length());
                                        if (!TextUtils.isEmpty(cursorQuery.getString(i3))) {
                                            sb3.append(cursorQuery.getString(i3));
                                        } else if (C5635i.m17755a(jSONObject, "mmac")) {
                                            sb3.append("#");
                                            sb3.append(jSONObject.getString("mmac"));
                                            sb3.append(",access");
                                        }
                                        jSONObject2 = new JSONObject(cursorQuery.getString(2));
                                        if (C5635i.m17755a(jSONObject2, "type")) {
                                            jSONObject2.put("type", AtomString.ATOM_new);
                                        }
                                    } else {
                                        JSONObject jSONObject3 = new JSONObject(new String(C5617a.m17512b(C3949fk.m4447b(cursorQuery.getString(i2)), this.f20723l), "UTF-8"));
                                        sb3.delete(0, sb3.length());
                                        if (!TextUtils.isEmpty(cursorQuery.getString(1))) {
                                            sb3.append(new String(C5617a.m17512b(C3949fk.m4447b(cursorQuery.getString(1)), this.f20723l), "UTF-8"));
                                        } else if (C5635i.m17755a(jSONObject3, "mmac")) {
                                            sb3.append("#");
                                            sb3.append(jSONObject3.getString("mmac"));
                                            sb3.append(",access");
                                        }
                                        JSONObject jSONObject4 = new JSONObject(new String(C5617a.m17512b(C3949fk.m4447b(cursorQuery.getString(2)), this.f20723l), "UTF-8"));
                                        if (C5635i.m17755a(jSONObject4, "type")) {
                                            jSONObject4.put("type", AtomString.ATOM_new);
                                        }
                                        jSONObject = jSONObject3;
                                        jSONObject2 = jSONObject4;
                                    }
                                    C5607a c5607a = new C5607a("");
                                    c5607a.m17340b(jSONObject2);
                                    try {
                                        if (C5635i.m17755a(jSONObject, "mmac") && C5635i.m17755a(jSONObject, "cgi")) {
                                            String str3 = (jSONObject.getString("cgi") + "#") + "network#";
                                            if (jSONObject.getString("cgi").contains("#")) {
                                                str2 = str3 + "cgiwifi";
                                            } else {
                                                str2 = str3 + UtilityImpl.NET_TYPE_WIFI;
                                            }
                                        } else {
                                            if (C5635i.m17755a(jSONObject, "cgi")) {
                                                String str4 = (jSONObject.getString("cgi") + "#") + "network#";
                                                if (jSONObject.getString("cgi").contains("#")) {
                                                    str2 = str4 + "cgi";
                                                }
                                            }
                                            sb = sb2;
                                            sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                                            c = 2;
                                            i = 1;
                                            if (cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            i3 = i;
                                            sb2 = sb;
                                            sQLiteDatabaseOpenOrCreateDatabase = sQLiteDatabase;
                                            i2 = 0;
                                        }
                                        m17535a(str2, sb3, c5607a, context, false);
                                        if (cursorQuery.moveToNext()) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    c = 2;
                                    i = 1;
                                    sb = sb2;
                                    sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                                }
                                sb3.delete(0, sb3.length());
                                sb.delete(0, sb.length());
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (sQLiteDatabase.isOpen()) {
                                sQLiteDatabase.close();
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursorQuery = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                    cursorQuery = null;
                }
                sQLiteDatabase2 = sQLiteDatabase;
            } catch (Throwable th6) {
                th = th6;
                cursorQuery = null;
            }
            try {
                C5628b.m17647a(th, DXMonitorConstant.DX_MONITOR_DB, "fetchHist p2");
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                    sQLiteDatabase2.close();
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: c */
    private void m17527c(Context context) throws Exception {
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!C5635i.m17749a(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
                return;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.delete("hist" + this.f20722k, "time<?", new String[]{String.valueOf(C5635i.m17741a() - C5735bn.f21294e)});
            } catch (Throwable th) {
                C5628b.m17647a(th, DXMonitorConstant.DX_MONITOR_DB, "clearHist");
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    message.contains("no such table");
                }
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                return;
            }
            sQLiteDatabaseOpenOrCreateDatabase.close();
        } catch (Throwable th2) {
            try {
                C5628b.m17647a(th2, DXMonitorConstant.DX_MONITOR_DB, "clearHist p2");
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Throwable th3) {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17536b(Context context) {
        try {
            m17526c();
            m17527c(context);
            this.f20721j = false;
            this.f20715d = null;
            this.f20725n = 0L;
        } catch (Throwable th) {
            C5628b.m17647a(th, "Cache", "destroy part");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17532a(AMapLocationClientOption aMapLocationClientOption) {
        this.f20718g = aMapLocationClientOption.isNeedAddress();
        this.f20717f = aMapLocationClientOption.isOffset();
        this.f20713b = aMapLocationClientOption.isLocationCacheEnable();
        this.f20719h = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    /* JADX INFO: renamed from: a */
    public final void m17533a(C5611d c5611d) {
        this.f20716e = c5611d;
    }

    /* JADX INFO: renamed from: a */
    private boolean m17520a(C5607a c5607a, boolean z) {
        if (m17523a(z)) {
            return c5607a == null || C5627a.m17609a(c5607a.getTime()) || z;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m17523a(boolean z) {
        if (C5627a.m17621e() || z) {
            return this.f20713b || C5627a.m17623f() || z;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00d5  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5607a m17529a(C5612e c5612e, boolean z, C5607a c5607a, C5616i c5616i, StringBuilder sb, String str, Context context, boolean z2) {
        C5611d c5611d;
        boolean z3;
        String str2;
        C5607a c5607aM17528a;
        String str3;
        if (!m17520a(c5607a, z2)) {
            return null;
        }
        try {
            C5611d c5611dM17428e = c5612e.m17428e();
            boolean z4 = !(c5611dM17428e == null && this.f20716e == null) && ((c5611d = this.f20716e) == null || !c5611d.equals(c5611dM17428e));
            if (c5607a != null) {
                z3 = c5607a.getAccuracy() > 299.0f && c5616i.m17493e().size() > 5;
            } else {
                z3 = false;
            }
            if (c5607a != null && (str3 = this.f20715d) != null && !z3 && !z4) {
                boolean zM17754a = C5635i.m17754a(str3, sb.toString());
                boolean z5 = this.f20714c != 0 && C5635i.m17762b() - this.f20714c < C3774b.f5560a;
                if ((zM17754a || z5) && C5635i.m17752a(c5607a)) {
                    c5607a.m17346e("mem");
                    c5607a.setLocationType(2);
                    return c5607a;
                }
                if (!zM17754a) {
                    this.f20714c = C5635i.m17762b();
                } else {
                    this.f20714c = 0L;
                }
            } else {
                this.f20714c = C5635i.m17762b();
            }
            String str4 = this.f20724m;
            if (str4 == null || str.equals(str4)) {
                if (this.f20724m == null) {
                    this.f20725n = C5635i.m17741a();
                    this.f20724m = str;
                } else {
                    this.f20725n = C5635i.m17741a();
                }
            } else {
                if (C5635i.m17741a() - this.f20725n < C3774b.f5560a) {
                    str2 = this.f20724m;
                    c5607aM17528a = (!z3 || z) ? null : m17528a(context, str2, sb, false, false);
                    if ((z && !C5635i.m17752a(c5607aM17528a)) || z3 || z) {
                        return null;
                    }
                    this.f20714c = 0L;
                    c5607aM17528a.setLocationType(4);
                    return c5607aM17528a;
                }
                this.f20725n = C5635i.m17741a();
                this.f20724m = str;
            }
            str2 = str;
            if (z3) {
            }
            if (z) {
                this.f20714c = 0L;
                c5607aM17528a.setLocationType(4);
                return c5607aM17528a;
            }
            this.f20714c = 0L;
            c5607aM17528a.setLocationType(4);
            return c5607aM17528a;
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17534a(String str) {
        this.f20715d = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m17530a() {
        this.f20714c = 0L;
        this.f20715d = null;
    }
}
