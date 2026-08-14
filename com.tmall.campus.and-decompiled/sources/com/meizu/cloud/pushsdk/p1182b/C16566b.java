package com.meizu.cloud.pushsdk.p1182b;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16566b implements InterfaceC16577f {

    /* JADX INFO: renamed from: j */
    public ThreadPoolExecutor f61548j;

    /* JADX INFO: renamed from: d */
    public long f61542d = 60;

    /* JADX INFO: renamed from: e */
    public int f61543e = 10;

    /* JADX INFO: renamed from: i */
    public boolean f61547i = false;

    /* JADX INFO: renamed from: a */
    public final SimpleDateFormat f61539a = new SimpleDateFormat("MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: b */
    public final List<a> f61540b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: c */
    public final Handler f61541c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public String f61545g = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/pushSdk/defaultLog";

    /* JADX INFO: renamed from: f */
    public final C16576e f61544f = new C16576e();

    /* JADX INFO: renamed from: h */
    public final String f61546h = String.valueOf(Process.myPid());

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public final String f61551a;

        /* JADX INFO: renamed from: b */
        public final String f61552b;

        /* JADX INFO: renamed from: c */
        public final String f61553c;

        public a(String str, String str2, String str3) {
            this.f61551a = C16566b.this.f61539a.format(new Date()) + TextNode.PADDING_TEXT + C16566b.this.f61546h + "-" + Thread.currentThread().getId() + TextNode.PADDING_TEXT + str + "/";
            this.f61552b = str2;
            this.f61553c = str3;
        }
    }

    public C16566b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C16581j().m72447a("log-pool-%d").m72448a());
        this.f61548j = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m72397a(a aVar) {
        try {
            this.f61540b.add(aVar);
        } catch (Exception e) {
            Log.e("Logger", "add logInfo error " + e.getMessage());
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72398a(String str) {
        this.f61545g = str;
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72399a(String str, String str2) {
        if (this.f61547i) {
            Log.d(str, str2);
        }
        synchronized (this.f61540b) {
            m72403b();
            m72397a(new a("D", str, str2));
            m72406c();
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72400a(String str, String str2, Throwable th) {
        if (this.f61547i) {
            Log.e(str, str2, th);
        }
        synchronized (this.f61540b) {
            m72403b();
            m72397a(new a(ExifInterface.LONGITUDE_EAST, str, str2 + "\n" + Log.getStackTraceString(th)));
            m72406c();
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72401a(boolean z) {
        ThreadPoolExecutor threadPoolExecutor;
        Runnable runnable = new Runnable() { // from class: com.meizu.cloud.pushsdk.b.b.2
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<a> arrayList;
                C16566b c16566b;
                synchronized (C16566b.this.f61540b) {
                    C16566b.this.f61541c.removeCallbacksAndMessages(null);
                    arrayList = new ArrayList(C16566b.this.f61540b);
                    C16566b.this.f61540b.clear();
                }
                try {
                    try {
                        C16566b.this.f61544f.m72438a(C16566b.this.f61545g);
                        for (a aVar : arrayList) {
                            C16566b.this.f61544f.m72439a(aVar.f61551a, aVar.f61552b, aVar.f61553c);
                        }
                        c16566b = C16566b.this;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Exception unused2) {
                    c16566b = C16566b.this;
                } catch (Throwable th) {
                    try {
                        C16566b.this.f61544f.m72436a();
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
                c16566b.f61544f.m72436a();
            }
        };
        if (!z || (threadPoolExecutor = this.f61548j) == null) {
            runnable.run();
        } else {
            threadPoolExecutor.execute(runnable);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public boolean mo72402a() {
        return this.f61547i;
    }

    /* JADX INFO: renamed from: b */
    public final void m72403b() {
        if (this.f61540b.size() == 0) {
            this.f61541c.postDelayed(new Runnable() { // from class: com.meizu.cloud.pushsdk.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C16566b.this.mo72401a(true);
                }
            }, this.f61542d * 1000);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: b */
    public void mo72404b(String str, String str2) {
        if (this.f61547i) {
            Log.i(str, str2);
        }
        synchronized (this.f61540b) {
            m72403b();
            m72397a(new a("I", str, str2));
            m72406c();
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: b */
    public void mo72405b(boolean z) {
        this.f61547i = z;
    }

    /* JADX INFO: renamed from: c */
    public final void m72406c() {
        if (this.f61540b.size() == this.f61543e) {
            mo72401a(true);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: c */
    public void mo72407c(String str, String str2) {
        if (this.f61547i) {
            Log.w(str, str2);
        }
        synchronized (this.f61540b) {
            m72403b();
            m72397a(new a(ExifInterface.LONGITUDE_WEST, str, str2));
            m72406c();
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: d */
    public void mo72408d(String str, String str2) {
        if (this.f61547i) {
            Log.e(str, str2);
        }
        synchronized (this.f61540b) {
            m72403b();
            m72397a(new a(ExifInterface.LONGITUDE_EAST, str, str2));
            m72406c();
        }
    }
}
