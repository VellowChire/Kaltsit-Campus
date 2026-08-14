package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.collection.LruCache;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.beizi.fusion.yp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6800yp {

    /* JADX INFO: renamed from: d */
    private static C6800yp f27833d;

    /* JADX INFO: renamed from: a */
    private ExecutorService f27834a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b */
    private LruCache f27835b = new LruCache(1048576);

    /* JADX INFO: renamed from: c */
    private Handler f27836c = new Handler();

    /* JADX INFO: renamed from: com.beizi.fusion.yp$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f27837a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f27838b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ e f27839c;

        /* JADX INFO: renamed from: com.beizi.fusion.yp$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25950a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f27841a;

            public RunnableC25950a(String str) {
                this.f27841a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f27839c.mo19107a(this.f27841a);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.yp$a$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f27839c.mo19106a();
            }
        }

        public a(String str, Context context, e eVar) {
            this.f27837a = str;
            this.f27838b = context;
            this.f27839c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputStream inputStream = ((HttpURLConnection) new URL(this.f27837a).openConnection()).getInputStream();
                String str = this.f27837a;
                File file = new File(AbstractC6108c8.m20432e(this.f27838b), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        String absolutePath = file.getAbsolutePath();
                        C6800yp.this.f27836c.post(new RunnableC25950a(absolutePath));
                        C6800yp.this.f27835b.put(this.f27837a, absolutePath);
                        fileOutputStream.close();
                        inputStream.close();
                        bufferedInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Exception unused) {
                C6800yp.this.f27836c.post(new b());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yp$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f27844a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f27845b;

        public b(e eVar, String str) {
            this.f27844a = eVar;
            this.f27845b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27844a.mo19107a(this.f27845b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yp$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f27847a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f27848b;

        public c(e eVar, String str) {
            this.f27847a = eVar;
            this.f27848b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27847a.mo19107a(this.f27848b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yp$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f27850a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f27851b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f27852c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ e f27853d;

        /* JADX INFO: renamed from: com.beizi.fusion.yp$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f27855a;

            public a(String str) {
                this.f27855a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f27853d.mo19107a(this.f27855a);
            }
        }

        public d(String str, Context context, boolean z, e eVar) {
            this.f27850a = str;
            this.f27851b = context;
            this.f27852c = z;
            this.f27853d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputStream inputStream = ((HttpURLConnection) new URL(this.f27850a).openConnection()).getInputStream();
                String str = this.f27850a;
                String strSubstring = str.substring(str.lastIndexOf("/") + 1);
                File file = new File(AbstractC6108c8.m20432e(this.f27851b), AbstractC6164e9.m21014a(strSubstring) + "_" + Thread.currentThread().getId() + "_" + System.currentTimeMillis());
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                File file2 = new File(AbstractC6108c8.m20432e(this.f27851b), AbstractC6164e9.m21014a(strSubstring));
                if (file2.exists()) {
                    file.delete();
                } else {
                    file.renameTo(file2);
                }
                String absolutePath = file2.getAbsolutePath();
                if (!this.f27852c) {
                    this.f27853d.mo19107a(absolutePath);
                } else if (C6800yp.this.f27836c != null) {
                    C6800yp.this.f27836c.post(new a(absolutePath));
                }
                C6800yp.this.f27835b.put(this.f27850a, absolutePath);
                fileOutputStream.close();
                inputStream.close();
                bufferedInputStream.close();
            } catch (Exception unused) {
                this.f27853d.mo19106a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yp$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo19106a();

        /* JADX INFO: renamed from: a */
        void mo19107a(String str);
    }

    /* JADX INFO: renamed from: c */
    public static C6800yp m26184c() {
        return m26181a();
    }

    /* JADX INFO: renamed from: a */
    private static C6800yp m26181a() {
        if (f27833d == null) {
            synchronized (C6800yp.class) {
                try {
                    if (f27833d == null) {
                        f27833d = new C6800yp();
                    }
                } finally {
                }
            }
        }
        return f27833d;
    }

    /* JADX INFO: renamed from: b */
    private boolean m26183b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: a */
    public void m26186a(Context context, String str, e eVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = (String) this.f27835b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            eVar.mo19107a(str2);
            return;
        }
        File file = new File(AbstractC6108c8.m20432e(context), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
        String absolutePath = (!file.exists() || file.length() <= 0) ? null : file.getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            this.f27835b.put(str, absolutePath);
            eVar.mo19107a(absolutePath);
        } else {
            this.f27834a.submit(new a(str, context, eVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26187a(Context context, String str, boolean z, e eVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = (String) this.f27835b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            if (z) {
                if (m26183b()) {
                    eVar.mo19107a(str2);
                    return;
                }
                Handler handler = this.f27836c;
                if (handler != null) {
                    handler.post(new b(eVar, str2));
                    return;
                }
                return;
            }
            eVar.mo19107a(str2);
            return;
        }
        File file = new File(AbstractC6108c8.m20432e(context), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
        String absolutePath = (!file.exists() || file.length() <= 0) ? null : file.getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            this.f27835b.put(str, absolutePath);
            if (z) {
                if (m26183b()) {
                    eVar.mo19107a(absolutePath);
                    return;
                }
                Handler handler2 = this.f27836c;
                if (handler2 != null) {
                    handler2.post(new c(eVar, absolutePath));
                    return;
                }
                return;
            }
            eVar.mo19107a(absolutePath);
            return;
        }
        this.f27834a.submit(new d(str, context, z, eVar));
    }

    /* JADX INFO: renamed from: a */
    public void m26185a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!TextUtils.isEmpty((String) this.f27835b.get(str))) {
                this.f27835b.remove(str);
            }
            File file = new File(AbstractC6108c8.m20432e(context), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
            if (!file.exists() || file.length() <= 0) {
                return;
            }
            file.delete();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
