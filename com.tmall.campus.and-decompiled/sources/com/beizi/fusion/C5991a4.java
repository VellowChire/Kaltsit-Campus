package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.collection.LruCache;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.beizi.fusion.a4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C5991a4 {

    /* JADX INFO: renamed from: d */
    private static Context f22744d;

    /* JADX INFO: renamed from: e */
    private static C5991a4 f22745e;

    /* JADX INFO: renamed from: a */
    private ExecutorService f22746a = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b */
    private LruCache f22747b = new LruCache(4194304);

    /* JADX INFO: renamed from: c */
    private Handler f22748c = new Handler();

    /* JADX INFO: renamed from: com.beizi.fusion.a4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22749a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ c f22750b;

        /* JADX INFO: renamed from: com.beizi.fusion.a4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25920a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f22752a;

            public RunnableC25920a(Bitmap bitmap) {
                this.f22752a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f22750b.mo19458a(this.f22752a);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.a4$a$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f22750b.mo19457a();
            }
        }

        public a(String str, c cVar) {
            this.f22749a = str;
            this.f22750b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f22749a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                if (httpURLConnection.getResponseCode() == 200) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    C5991a4.this.f22748c.post(new RunnableC25920a(bitmapDecodeStream));
                    C5991a4.this.f22747b.put(this.f22749a, bitmapDecodeStream);
                    String str = this.f22749a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6327k4.m22524a(C5991a4.f22744d), C5991a4.m19453c(str.substring(str.lastIndexOf("/") + 1)))));
                }
            } catch (Exception unused) {
                C5991a4.this.f22748c.post(new b());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22755a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ c f22756b;

        /* JADX INFO: renamed from: com.beizi.fusion.a4$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f22756b.mo19457a();
            }
        }

        public b(String str, c cVar) {
            this.f22755a = str;
            this.f22756b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f22755a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                if (httpURLConnection.getResponseCode() == 200) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    httpURLConnection.disconnect();
                    C5991a4.this.f22747b.put(this.f22755a, bitmapDecodeStream);
                    String str = this.f22755a;
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(new File(AbstractC6327k4.m22524a(C5991a4.f22744d), C5991a4.m19453c(str.substring(str.lastIndexOf("/") + 1)))));
                }
            } catch (Exception unused) {
                C5991a4.this.f22748c.post(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo19457a();

        /* JADX INFO: renamed from: a */
        void mo19458a(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: b */
    private static C5991a4 m19450b() {
        if (f22745e == null) {
            synchronized (C5991a4.class) {
                try {
                    if (f22745e == null) {
                        f22745e = new C5991a4();
                    }
                } finally {
                }
            }
        }
        return f22745e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static String m19453c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m19449a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5991a4 m19447a(Context context) {
        if (context == null) {
            AbstractC6670vo.m25108c("Illegal Argument: context is null");
        } else {
            f22744d = context;
        }
        return m19450b();
    }

    /* JADX INFO: renamed from: a */
    public void m19454a(String str, c cVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.f22747b.get(str);
        if (bitmap != null) {
            cVar.mo19458a(bitmap);
            return;
        }
        File file = new File(AbstractC6327k4.m22524a(f22744d), m19453c(str.substring(str.lastIndexOf("/") + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f22747b.put(str, bitmapDecodeFile);
            cVar.mo19458a(bitmapDecodeFile);
        } else {
            this.f22746a.submit(new a(str, cVar));
        }
    }

    /* JADX INFO: renamed from: b */
    public d m19455b(String str) {
        return new d(str);
    }

    /* JADX INFO: renamed from: b */
    public void m19456b(String str, c cVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) this.f22747b.get(str);
        if (bitmap != null) {
            cVar.mo19458a(bitmap);
            return;
        }
        File file = new File(AbstractC6327k4.m22524a(f22744d), m19453c(str.substring(str.lastIndexOf("/") + 1)));
        Bitmap bitmapDecodeFile = (!file.exists() || file.length() <= 0) ? null : BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f22747b.put(str, bitmapDecodeFile);
            cVar.mo19458a(bitmapDecodeFile);
        } else {
            this.f22746a.submit(new b(str, cVar));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        String f22759a;

        /* JADX INFO: renamed from: b */
        ImageView f22760b;

        /* JADX INFO: renamed from: com.beizi.fusion.a4$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f22762a;

            public a(Bitmap bitmap) {
                this.f22762a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f22760b.setImageBitmap(this.f22762a);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.a4$d$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public d(String str) {
            this.f22759a = str;
        }

        /* JADX INFO: renamed from: b */
        private void m19460b() {
            C5991a4.this.f22748c.post(new b());
        }

        /* JADX INFO: renamed from: a */
        public void m19461a(ImageView imageView) {
            this.f22760b = imageView;
            if (TextUtils.isEmpty(this.f22759a)) {
                return;
            }
            Bitmap bitmap = (Bitmap) C5991a4.this.f22747b.get(this.f22759a);
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                return;
            }
            Bitmap bitmapM19459a = m19459a();
            if (bitmapM19459a == null) {
                C5991a4.this.f22746a.submit(this);
            } else {
                imageView.setImageBitmap(bitmapM19459a);
                C5991a4.this.f22747b.put(this.f22759a, bitmapM19459a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f22759a).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                if (httpURLConnection.getResponseCode() != 200) {
                    m19460b();
                    return;
                }
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                C5991a4.this.f22748c.post(new a(bitmapDecodeStream));
                C5991a4.this.f22747b.put(this.f22759a, bitmapDecodeStream);
                String str = this.f22759a;
                File file = new File(AbstractC6327k4.m22524a(C5991a4.f22744d), C5991a4.m19453c(str.substring(str.lastIndexOf("/") + 1)));
                AbstractC6396mh.m23008a("BeiZis", "BeiZiImageUtils run file == " + file);
                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file));
            } catch (FileNotFoundException unused) {
            } catch (Exception unused2) {
                m19460b();
            }
        }

        /* JADX INFO: renamed from: a */
        private Bitmap m19459a() {
            String str = this.f22759a;
            File file = new File(AbstractC6327k4.m22524a(C5991a4.f22744d), C5991a4.m19453c(str.substring(str.lastIndexOf("/") + 1)));
            AbstractC6396mh.m23008a("BeiZis", "BeiZiImageUtils getBitmapFile file == " + file);
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m19449a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            int i = (b2 >>> 4) & 15;
            int i2 = 0;
            while (true) {
                sb.append((char) ((i < 0 || i > 9) ? i + 87 : i + 48));
                i = b2 & 15;
                int i3 = i2 + 1;
                if (i2 >= 1) {
                    break;
                }
                i2 = i3;
            }
        }
        return sb.toString();
    }
}
