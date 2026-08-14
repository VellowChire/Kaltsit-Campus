package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.baidu.mobads.sdk.internal.C5759ck;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bx */
/* JADX INFO: loaded from: classes2.dex */
public class C5745bx extends Thread {

    /* JADX INFO: renamed from: b */
    private static final String f21355b = "ApkDownloadThread";

    /* JADX INFO: renamed from: c */
    private static final int f21356c = 900000;

    /* JADX INFO: renamed from: h */
    private static volatile C5745bx f21357h;

    /* JADX INFO: renamed from: d */
    private volatile String f21359d;

    /* JADX INFO: renamed from: e */
    private String f21360e;

    /* JADX INFO: renamed from: f */
    private double f21361f;

    /* JADX INFO: renamed from: g */
    private Handler f21362g;

    /* JADX INFO: renamed from: i */
    private final Context f21363i;

    /* JADX INFO: renamed from: k */
    private final C5747bz f21365k;

    /* JADX INFO: renamed from: j */
    private C5759ck f21364j = null;

    /* JADX INFO: renamed from: l */
    private C5743bv f21366l = C5743bv.m18291a();

    /* JADX INFO: renamed from: a */
    C5759ck.a f21358a = new C5746by(this);

    /* JADX INFO: renamed from: a */
    public static C5745bx m18314a(Context context, C5747bz c5747bz, String str, Handler handler) {
        if (f21357h == null) {
            f21357h = new C5745bx(context, c5747bz, str, handler);
        }
        return f21357h;
    }

    private C5745bx(Context context, C5747bz c5747bz, String str, Handler handler) {
        this.f21360e = null;
        this.f21363i = context;
        this.f21365k = c5747bz;
        m18320a(c5747bz.m18325c());
        this.f21362g = handler;
        this.f21360e = str;
    }

    /* JADX INFO: renamed from: a */
    public void m18320a(String str) {
        this.f21359d = str;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (m18319b()) {
                try {
                    m18316a();
                    this.f21366l.m18294a(f21355b, "download apk successfully, downloader exit");
                    f21357h = null;
                } catch (IOException e) {
                    this.f21366l.m18294a(f21355b, "create File or HTTP Get failed, exception: " + e.getMessage());
                }
                this.f21366l.m18294a(f21355b, "no newer apk, downloader exit");
                f21357h = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18318a(String str, C5747bz c5747bz, String str2) {
        if (str.equals(C5750cb.f21390k) || str.equals("ERROR")) {
            Message messageObtainMessage = this.f21362g.obtainMessage();
            Bundle bundle = new Bundle();
            bundle.putParcelable(C5750cb.f21392m, c5747bz);
            bundle.putString("CODE", str);
            messageObtainMessage.setData(bundle);
            this.f21362g.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m18316a() throws IOException {
        String str = "__xadsdk__remote__final__" + UUID.randomUUID().toString() + ".jar";
        String str2 = this.f21360e + str;
        File file = new File(str2);
        try {
            file.createNewFile();
            this.f21364j.m18385a(this.f21360e, str);
            return str2;
        } catch (IOException e) {
            file.delete();
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m18319b() throws C5750cb.a {
        double d;
        try {
            try {
                this.f21364j = new C5759ck(this.f21363i, new URL(this.f21359d), this.f21365k, this.f21358a);
            } catch (MalformedURLException unused) {
                this.f21364j = new C5759ck(this.f21363i, this.f21359d, this.f21365k, this.f21358a);
            }
            if (C5750cb.f21396q != null) {
                d = C5750cb.f21396q.f21314b;
            } else if (C5750cb.f21395p == null) {
                d = 0.0d;
            } else if (C5750cb.f21395p.f21314b > 0.0d) {
                d = C5750cb.f21395p.f21314b;
            } else {
                d = C5750cb.f21395p.f21314b;
            }
            this.f21366l.m18294a(f21355b, "isNewApkAvailable: local apk version is: " + d + ", remote apk version: " + this.f21365k.m18324b());
            if (d > 0.0d) {
                if (this.f21365k.m18324b() > 0.0d) {
                    this.f21366l.m18294a(f21355b, "remote not null, local apk version is null, force upgrade");
                    this.f21361f = this.f21365k.m18324b();
                    return true;
                }
                this.f21366l.m18294a(f21355b, "remote is null, local apk version is null, do not upgrade");
                return false;
            }
            if (this.f21365k.m18324b() > 0.0d) {
                if (this.f21365k.m18324b() <= d) {
                    return false;
                }
                this.f21361f = this.f21365k.m18324b();
                return true;
            }
            this.f21366l.m18294a(f21355b, "remote apk version is: null, local apk version is: " + d + ", do not upgrade");
            return false;
        } catch (Exception e) {
            String str = "parse apk failed, error:" + e.toString();
            this.f21366l.m18294a(f21355b, str);
            throw new C5750cb.a(str);
        }
    }
}
