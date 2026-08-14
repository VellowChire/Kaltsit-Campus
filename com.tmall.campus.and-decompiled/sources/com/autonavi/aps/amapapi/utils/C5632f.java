package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3949fk;
import com.amap.api.col.p0933l.C4092ks;
import com.amap.api.location.AMapLocation;
import com.autonavi.aps.amapapi.security.C5617a;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.f */
/* JADX INFO: compiled from: ReportRecorder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5632f {

    /* JADX INFO: renamed from: f */
    private static C5632f f20877f;

    /* JADX INFO: renamed from: i */
    private static long f20878i;

    /* JADX INFO: renamed from: d */
    private File f20882d;

    /* JADX INFO: renamed from: e */
    private String f20883e;

    /* JADX INFO: renamed from: g */
    private Context f20884g;

    /* JADX INFO: renamed from: h */
    private boolean f20885h;

    /* JADX INFO: renamed from: c */
    private LinkedHashMap<String, Long> f20881c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: a */
    String f20879a = "";

    /* JADX INFO: renamed from: b */
    String f20880b = null;

    /* JADX INFO: renamed from: a */
    public static synchronized C5632f m17690a(Context context) {
        try {
            if (f20877f == null) {
                f20877f = new C5632f(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f20877f;
    }

    private C5632f(Context context) {
        this.f20883e = null;
        Context applicationContext = context.getApplicationContext();
        this.f20884g = applicationContext;
        String path = applicationContext.getFilesDir().getPath();
        if (this.f20883e == null) {
            this.f20883e = C5635i.m17791l(this.f20884g);
        }
        try {
            this.f20882d = new File(path, "reportRecorder");
        } catch (Throwable th) {
            C4092ks.m5427a(th);
        }
        m17692c();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m17694a() {
        if (this.f20885h) {
            m17693d();
            this.f20885h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:25:0x0067, B:27:0x006d, B:28:0x0079, B:32:0x0081, B:34:0x0088, B:37:0x0090, B:39:0x009c, B:41:0x00c6, B:43:0x00ce, B:45:0x00d5, B:46:0x00d8, B:40:0x00b9, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:59:0x0001, inners: #2 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m17695a(AMapLocation aMapLocation) {
        try {
            if (this.f20881c.containsKey(this.f20879a) || this.f20881c.size() < 8) {
                if (this.f20881c.containsKey(this.f20879a) && this.f20881c.size() >= 9) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, Long>> it = this.f20881c.entrySet().iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(it.next().getKey());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (arrayList.size() == this.f20881c.size() - 7) {
                            break;
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        this.f20881c.remove((String) it2.next());
                    }
                }
            }
            if (aMapLocation.getErrorCode() != 0) {
                return;
            }
            if (aMapLocation.getLocationType() != 6 && aMapLocation.getLocationType() != 5) {
                if (this.f20881c.containsKey(this.f20879a)) {
                    long jLongValue = this.f20881c.get(this.f20879a).longValue() + 1;
                    f20878i = jLongValue;
                    this.f20881c.put(this.f20879a, Long.valueOf(jLongValue));
                } else {
                    this.f20881c.put(this.f20879a, 1L);
                    f20878i = 1L;
                }
                long j = f20878i;
                if (j != 0 && j % 100 == 0) {
                    m17694a();
                }
                this.f20885h = true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m17696b() {
        try {
            if (m17691b(this.f20884g)) {
                for (Map.Entry<String, Long> entry : this.f20881c.entrySet()) {
                    try {
                        if (!this.f20879a.equals(entry.getKey())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("param_long_first", entry.getKey());
                            jSONObject.put("param_long_second", entry.getValue());
                            C5633g.m17708a(this.f20884g, "O023", jSONObject);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m17691b(Context context) {
        if (this.f20880b == null) {
            this.f20880b = C5634h.m17727a(context, "pref", "lastavedate", "0");
        }
        if (this.f20880b.equals(this.f20879a)) {
            return false;
        }
        SharedPreferences.Editor editorM17725a = C5634h.m17725a(context, "pref");
        C5634h.m17732a(editorM17725a, "lastavedate", this.f20879a);
        C5634h.m17728a(editorM17725a);
        this.f20880b = this.f20879a;
        return true;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m17692c() {
        LinkedHashMap<String, Long> linkedHashMap = this.f20881c;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            try {
                this.f20879a = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Iterator<String> it = C5635i.m17746a(this.f20882d).iterator();
                while (it.hasNext()) {
                    try {
                        try {
                            String[] strArrSplit = new String(C5617a.m17512b(C3949fk.m4447b(it.next()), this.f20883e), "UTF-8").split(SymbolExpUtil.SYMBOL_COMMA);
                            if (strArrSplit != null && strArrSplit.length > 1) {
                                this.f20881c.put(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m17693d() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Long> entry : this.f20881c.entrySet()) {
                try {
                    sb.append(C3949fk.m4446b(C5617a.m17509a((entry.getKey() + SymbolExpUtil.SYMBOL_COMMA + entry.getValue()).getBytes("UTF-8"), this.f20883e)) + "\n");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C5635i.m17747a(this.f20882d, string);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
