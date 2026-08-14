package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.octopus.p1218ad.DownloadService;
import com.octopus.p1218ad.internal.C17298i;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.activity.DownloadDialogActivity;
import com.octopus.p1218ad.model.ComplianceInfo;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.octopus.ad.d.c */
/* JADX INFO: compiled from: ApkDownloadManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17181c {

    /* JADX INFO: renamed from: a */
    private static volatile C17181c f63075a;

    /* JADX INFO: renamed from: b */
    private WeakReference<Context> f63076b;

    /* JADX INFO: renamed from: c */
    private C17095a f63077c;

    /* JADX INFO: renamed from: d */
    private int f63078d;

    /* JADX INFO: renamed from: e */
    private String f63079e;

    /* JADX INFO: renamed from: f */
    private boolean f63080f;

    /* JADX INFO: renamed from: g */
    private boolean f63081g;

    /* JADX INFO: renamed from: h */
    private boolean f63082h;

    /* JADX INFO: renamed from: i */
    private C17171b f63083i;

    /* JADX INFO: renamed from: j */
    private C17087c.b f63084j;

    /* JADX INFO: renamed from: k */
    private ComplianceInfo f63085k;

    private C17181c(Context context) {
        this.f63076b = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: a */
    public static C17181c m74498a(Context context) {
        if (f63075a == null) {
            synchronized (C17181c.class) {
                try {
                    if (f63075a == null) {
                        f63075a = new C17181c(context);
                    }
                } finally {
                }
            }
        }
        return f63075a;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74507a(boolean z) {
        this.f63080f = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17171b m74500a() {
        return this.f63083i;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74504a(C17171b c17171b) {
        this.f63083i = c17171b;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74501a(int i) {
        this.f63078d = i;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74502a(C17087c.b bVar) {
        this.f63084j = bVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74505a(ComplianceInfo complianceInfo) {
        this.f63085k = complianceInfo;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public ComplianceInfo m74509b() {
        return this.f63085k;
    }

    /* JADX INFO: renamed from: b */
    public C17181c m74508b(Context context) {
        this.f63076b = new WeakReference<>(context);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74503a(C17095a c17095a) {
        this.f63077c = c17095a;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17181c m74506a(String str) {
        if (str != null && !str.equals(this.f63079e)) {
            this.f63081g = false;
            this.f63082h = false;
        }
        this.f63079e = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m74511c() {
        if (C17306q.m75560a().m75607u() || this.f63080f) {
            m74513e();
            return;
        }
        try {
            if (this.f63076b.get() != null) {
                Intent intent = new Intent(this.f63076b.get(), (Class<?>) DownloadDialogActivity.class);
                intent.setFlags(268435456);
                this.f63076b.get().startActivity(intent);
                C17095a c17095a = this.f63077c;
                if (c17095a != null) {
                    c17095a.m74095b();
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74512d() {
        C17095a c17095a = this.f63077c;
        if (c17095a != null) {
            c17095a.m74096c();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m74513e() {
        if (!m74499g()) {
            Log.d("OctopusAd", "startDownloadService download:下载必要参数为null");
            return;
        }
        try {
            if (this.f63076b.get() != null) {
                this.f63076b.get().startService(new Intent(this.f63076b.get(), (Class<?>) DownloadService.class));
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m74499g() {
        C17171b c17171b = this.f63083i;
        if (c17171b == null) {
            return false;
        }
        if (TextUtils.isEmpty(c17171b.m74426a())) {
            C17177f.m74453d("ApkDownloadManager", "apkUrl can not be empty!");
            return false;
        }
        if (TextUtils.isEmpty(this.f63083i.m74428b())) {
            C17177f.m74453d("ApkDownloadManager", "apkName can not be empty!");
            return false;
        }
        if (this.f63083i.m74428b().endsWith(".apk")) {
            return true;
        }
        C17177f.m74453d("ApkDownloadManager", "apkName must endsWith .apk!");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m74510b(boolean z) {
        C17087c.b bVar = this.f63084j;
        if (bVar != null) {
            if (z) {
                if (this.f63082h) {
                    return;
                } else {
                    this.f63082h = true;
                }
            } else if (this.f63081g) {
                return;
            } else {
                this.f63081g = true;
            }
            List<C17087c.i> listM73590v = bVar.m73590v();
            if (listM73590v != null) {
                for (int i = 0; i < listM73590v.size(); i++) {
                    C17087c.i iVar = listM73590v.get(i);
                    if (iVar != null && !TextUtils.isEmpty(iVar.m73669d())) {
                        String strM73669d = iVar.m73669d();
                        if (strM73669d.contains("track=oct")) {
                            if (z) {
                                strM73669d = strM73669d + "&opt=5";
                            } else if (this.f63078d != 0) {
                                strM73669d = strM73669d + "&opt=" + this.f63078d;
                            }
                        }
                        new C17298i(strM73669d).m75079b();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m74514f() {
        f63075a = null;
        this.f63076b = null;
    }
}
