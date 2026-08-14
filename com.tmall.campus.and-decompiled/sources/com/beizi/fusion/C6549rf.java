package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.collection.LruCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.beizi.fusion.rf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6549rf {

    /* JADX INFO: renamed from: d */
    private static Context f26061d;

    /* JADX INFO: renamed from: e */
    private static C6549rf f26062e;

    /* JADX INFO: renamed from: a */
    private ExecutorService f26063a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b */
    private LruCache f26064b = new LruCache(4194304);

    /* JADX INFO: renamed from: c */
    private Handler f26065c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.beizi.fusion.rf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26066a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ f f26067b;

        /* JADX INFO: renamed from: com.beizi.fusion.rf$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25940a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f26069a;

            public RunnableC25940a(Bitmap bitmap) {
                this.f26069a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f26067b.mo18937a(this.f26069a);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.rf$a$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f26067b.mo18936a();
            }
        }

        public a(String str, f fVar) {
            this.f26066a = str;
            this.f26067b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f26066a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(2000);
                if (httpURLConnection.getResponseCode() == 200) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    C6549rf.this.f26065c.post(new RunnableC25940a(bitmapDecodeStream));
                    C6549rf.this.f26064b.put(this.f26066a, bitmapDecodeStream);
                    String str = this.f26066a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6108c8.m20432e(C6549rf.f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)))));
                }
            } catch (Exception unused) {
                C6549rf.this.f26065c.post(new b());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ f f26072a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bitmap f26073b;

        public b(f fVar, Bitmap bitmap) {
            this.f26072a = fVar;
            this.f26073b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26072a.mo18937a(this.f26073b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ f f26075a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bitmap f26076b;

        public c(f fVar, Bitmap bitmap) {
            this.f26075a = fVar;
            this.f26076b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26075a.mo18937a(this.f26076b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26078a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f26079b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ f f26080c;

        /* JADX INFO: renamed from: com.beizi.fusion.rf$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f26082a;

            public a(Bitmap bitmap) {
                this.f26082a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f26080c.mo18937a(this.f26082a);
            }
        }

        public d(String str, boolean z, f fVar) {
            this.f26078a = str;
            this.f26079b = z;
            this.f26080c = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f26078a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(2000);
                if (httpURLConnection.getResponseCode() == 200) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    if (!this.f26079b) {
                        this.f26080c.mo18937a(bitmapDecodeStream);
                    } else if (C6549rf.this.f26065c != null) {
                        C6549rf.this.f26065c.post(new a(bitmapDecodeStream));
                    }
                    C6549rf.this.f26064b.put(this.f26078a, bitmapDecodeStream);
                    String str = this.f26078a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6108c8.m20432e(C6549rf.f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)))));
                }
            } catch (Exception unused) {
                this.f26080c.mo18936a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26084a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ f f26085b;

        /* JADX INFO: renamed from: com.beizi.fusion.rf$e$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f26085b.mo18936a();
            }
        }

        public e(String str, f fVar) {
            this.f26084a = str;
            this.f26085b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f26084a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(2000);
                if (httpURLConnection.getResponseCode() == 200) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    C6549rf.this.f26064b.put(this.f26084a, bitmapDecodeStream);
                    String str = this.f26084a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6108c8.m20430c(C6549rf.f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)))));
                }
            } catch (Exception unused) {
                C6549rf.this.f26065c.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo18936a();

        /* JADX INFO: renamed from: a */
        void mo18937a(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: b */
    private static C6549rf m24133b() {
        if (f26062e == null) {
            synchronized (C6549rf.class) {
                try {
                    if (f26062e == null) {
                        f26062e = new C6549rf();
                    }
                } finally {
                }
            }
        }
        return f26062e;
    }

    /* JADX INFO: renamed from: c */
    private boolean m24136c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: a */
    public static C6549rf m24132a(Context context) {
        if (C6076b4.m20076j().f23185u != null) {
            f26061d = C6076b4.m20076j().f23185u;
        } else if (context != null) {
            f26061d = context.getApplicationContext();
        } else {
            f26061d = C6508q1.m23854i().m23874n();
        }
        return m24133b();
    }

    /* JADX INFO: renamed from: b */
    public void m24140b(String str, f fVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.f26064b.get(str);
        if (bitmap != null) {
            fVar.mo18937a(bitmap);
            return;
        }
        File file = new File(AbstractC6108c8.m20430c(f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f26064b.put(str, bitmapDecodeFile);
            fVar.mo18937a(bitmapDecodeFile);
        } else {
            this.f26063a.submit(new e(str, fVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public g m24137a(String str) {
        return new g(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24138a(String str, f fVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.f26064b.get(str);
        if (bitmap != null) {
            fVar.mo18937a(bitmap);
            return;
        }
        File file = new File(AbstractC6108c8.m20432e(f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f26064b.put(str, bitmapDecodeFile);
            fVar.mo18937a(bitmapDecodeFile);
        } else {
            this.f26063a.submit(new a(str, fVar));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.rf$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a */
        String f26088a;

        /* JADX INFO: renamed from: b */
        ImageView f26089b;

        /* JADX INFO: renamed from: com.beizi.fusion.rf$g$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f26091a;

            public a(Bitmap bitmap) {
                this.f26091a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f26089b.setImageBitmap(this.f26091a);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.rf$g$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public g(String str) {
            this.f26088a = str;
        }

        /* JADX INFO: renamed from: b */
        private void m24142b() {
            C6549rf.this.f26065c.post(new b());
        }

        /* JADX INFO: renamed from: a */
        public void m24143a(ImageView imageView) {
            this.f26089b = imageView;
            if (TextUtils.isEmpty(this.f26088a)) {
                return;
            }
            Bitmap bitmap = (Bitmap) C6549rf.this.f26064b.get(this.f26088a);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            Bitmap bitmapM24141a = m24141a();
            if (bitmapM24141a == null) {
                C6549rf.this.f26063a.submit(this);
            } else {
                imageView.setImageBitmap(bitmapM24141a);
                C6549rf.this.f26064b.put(this.f26088a, bitmapM24141a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f26088a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(2000);
                if (httpURLConnection.getResponseCode() != 200) {
                    m24142b();
                    return;
                }
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                C6549rf.this.f26065c.post(new a(bitmapDecodeStream));
                C6549rf.this.f26064b.put(this.f26088a, bitmapDecodeStream);
                String str = this.f26088a;
                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6108c8.m20430c(C6549rf.f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)))));
            } catch (FileNotFoundException unused) {
            } catch (Exception e) {
                e.printStackTrace();
                m24142b();
            }
        }

        /* JADX INFO: renamed from: a */
        private Bitmap m24141a() {
            String str = this.f26088a;
            File file = new File(AbstractC6108c8.m20430c(C6549rf.f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24139a(String str, boolean z, f fVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.f26064b.get(str);
        if (bitmap != null) {
            if (z) {
                if (m24136c()) {
                    fVar.mo18937a(bitmap);
                    return;
                }
                Handler handler = this.f26065c;
                if (handler != null) {
                    handler.post(new b(fVar, bitmap));
                    return;
                }
                return;
            }
            fVar.mo18937a(bitmap);
            return;
        }
        File file = new File(AbstractC6108c8.m20432e(f26061d), AbstractC6164e9.m21014a(str.substring(str.lastIndexOf("/") + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f26064b.put(str, bitmapDecodeFile);
            if (z) {
                if (m24136c()) {
                    fVar.mo18937a(bitmapDecodeFile);
                    return;
                }
                Handler handler2 = this.f26065c;
                if (handler2 != null) {
                    handler2.post(new c(fVar, bitmapDecodeFile));
                    return;
                }
                return;
            }
            fVar.mo18937a(bitmapDecodeFile);
            return;
        }
        this.f26063a.submit(new d(str, z, fVar));
    }
}
