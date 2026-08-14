package com.octopus.p1218ad.internal;

import android.os.Handler;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.u */
/* JADX INFO: compiled from: RetryHttpGet.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17310u {

    /* JADX INFO: renamed from: a */
    private int f64284a = 0;

    /* JADX INFO: renamed from: b */
    private final String f64285b;

    /* JADX INFO: renamed from: c */
    private final String f64286c;

    /* JADX INFO: renamed from: d */
    private final String f64287d;

    /* JADX INFO: renamed from: e */
    private final long f64288e;

    /* JADX INFO: renamed from: f */
    private final String f64289f;

    /* JADX INFO: renamed from: g */
    private boolean f64290g;

    /* JADX INFO: renamed from: h */
    private AbstractC17236d.a f64291h;

    /* JADX INFO: renamed from: i */
    private ArrayList<String> f64292i;

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m75618c(C17310u c17310u) {
        int i = c17310u.f64284a;
        c17310u.f64284a = i - 1;
        return i;
    }

    public C17310u(String str, String str2, String str3, long j, String str4, ArrayList<String> arrayList, boolean z) {
        this.f64285b = str;
        this.f64286c = str2;
        this.f64287d = str3;
        this.f64288e = j;
        this.f64289f = str4;
        this.f64290g = z;
        this.f64292i = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m75621a(AbstractC17236d.a aVar) {
        this.f64291h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m75620a() {
        C17298i c17298i = new C17298i(this.f64289f);
        if (this.f64290g) {
            c17298i.m75533a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.u.1
                @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
                /* JADX INFO: renamed from: a */
                public void mo74910a(int i, boolean z, String str) {
                    if (z) {
                        if (C17310u.this.f64291h != null) {
                            C17310u.this.f64291h.mo74910a(i, z, str);
                        }
                        C17310u.this.m75613a(i);
                    } else {
                        if (C17310u.this.f64284a > 0) {
                            new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.u.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C17310u.this.m75620a();
                                    C17310u.m75618c(C17310u.this);
                                }
                            }, 200L);
                        }
                        if (C17310u.this.f64284a == 0) {
                            C17310u.this.m75616b(i);
                        }
                    }
                }
            });
        } else {
            AbstractC17236d.a aVar = this.f64291h;
            if (aVar != null) {
                aVar.mo74910a(200, true, "");
            }
        }
        c17298i.m75079b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75613a(int i) {
        try {
            ArrayList<String> arrayList = this.f64292i;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            if (this.f64292i.contains(new URL(this.f64289f).getHost())) {
                C17304o.m75556a(new C17301l("imp".equals(this.f64285b) ? "IMPSUC" : "CLKSUC", this.f64286c, this.f64287d, System.currentTimeMillis() - this.f64288e, m75619c(i)));
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m75616b(int i) {
        C17304o.m75556a(new C17301l("imp".equals(this.f64285b) ? "IMPFAIL" : "CLKFAIL", this.f64286c, this.f64287d, System.currentTimeMillis() - this.f64288e, m75619c(i)));
    }

    /* JADX INFO: renamed from: c */
    private String m75619c(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", this.f64289f);
            jSONObject.put("http_status_code", i);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
