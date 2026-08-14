package com.ubix.ssp.p1504ad.p1509e.p1518q.p1519g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import android.widget.ImageView;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.C23204c;
import com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a;
import com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23203b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23208a extends AbstractC23206e implements InterfaceC23202a {

    /* JADX INFO: renamed from: d */
    private SoftReference<AbstractC23206e.a> f72372d;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC23206e.b f72373a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f72374b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ImageView f72375c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f72376d;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$a$a, reason: collision with other inner class name */
        public class C26301a implements InterfaceC23203b {
            public C26301a() {
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23203b
            /* JADX INFO: renamed from: a */
            public void mo79403a(String str, AdError adError, String str2) {
                if (C23208a.this.f72372d == null || C23208a.this.f72372d.get() == null) {
                    return;
                }
                ((AbstractC23206e.a) C23208a.this.f72372d.get()).sendMessage(C23208a.this.m79417a(adError));
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23203b
            /* JADX INFO: renamed from: a */
            public void mo79404a(String str, String str2) {
                try {
                    a aVar = a.this;
                    C23208a.this.mo79398a(str, aVar.f72375c);
                    if (C23208a.this.f72372d == null || C23208a.this.f72372d.get() == null) {
                        return;
                    }
                    ((AbstractC23206e.a) C23208a.this.f72372d.get()).sendMessage(C23208a.this.m79418a(str, str2));
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (C23208a.this.f72372d == null || C23208a.this.f72372d.get() == null) {
                        return;
                    }
                    ((AbstractC23206e.a) C23208a.this.f72372d.get()).sendMessage(C23208a.this.m79417a(C23353a.m80318f(5, "资源下载错误")));
                }
            }
        }

        public a(AbstractC23206e.b bVar, String str, ImageView imageView, int i) {
            this.f72373a = bVar;
            this.f72374b = str;
            this.f72375c = imageView;
            this.f72376d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23208a.this.f72372d = new SoftReference(new AbstractC23206e.a(this.f72373a));
                if (!C23208a.this.mo79402c(this.f72374b)) {
                    if (this.f72376d * 1000 > 0) {
                        ((AbstractC23206e.a) C23208a.this.f72372d.get()).sendMessageDelayed(C23208a.this.m79417a(C23353a.m80319g(3, "请求超时")), ((long) this.f72376d) * 1000);
                    }
                    C23204c.m79411b().m79412a(C23312c.m80008e(), this.f72374b, 1, new C26301a());
                    return;
                }
                C23208a.this.mo79398a(this.f72374b, this.f72375c);
                if (C23208a.this.f72372d == null || C23208a.this.f72372d.get() == null) {
                    return;
                }
                AbstractC23206e.a aVar = (AbstractC23206e.a) C23208a.this.f72372d.get();
                C23208a c23208a = C23208a.this;
                String str = this.f72374b;
                aVar.sendMessage(c23208a.m79418a(str, c23208a.m79438d(str).getAbsolutePath()));
            } catch (Exception e) {
                e.printStackTrace();
                if (C23208a.this.f72372d == null || C23208a.this.f72372d.get() == null) {
                    return;
                }
                ((AbstractC23206e.a) C23208a.this.f72372d.get()).sendMessage(C23208a.this.m79417a(C23353a.m80318f(9, "内容加载失败")));
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72379a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f72380b;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ((C23200e) b.this.f72380b).setRoundImageBitmap((Bitmap) AbstractC23206e.f72368a.get(b.this.f72379a));
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b$b, reason: collision with other inner class name */
        public class RunnableC26302b implements Runnable {
            public RunnableC26302b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = b.this.f72380b;
                if (imageView != null) {
                    imageView.setImageBitmap((Bitmap) AbstractC23206e.f72368a.get(b.this.f72379a));
                }
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b$c */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = b.this.f72380b;
                ((C23200e) imageView).m79380a(imageView.getWidth(), b.this.f72380b.getHeight());
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b$d */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = b.this.f72380b;
                ((C23200e) imageView).m79380a(imageView.getWidth(), b.this.f72380b.getHeight());
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.q.g.a$b$e */
        public class e implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Bitmap f72386a;

            public e(Bitmap bitmap) {
                this.f72386a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = b.this.f72380b;
                if (imageView != null) {
                    imageView.setImageBitmap(this.f72386a);
                }
            }
        }

        public b(String str, ImageView imageView) {
            this.f72379a = str;
            this.f72380b = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!C23208a.this.mo79402c(this.f72379a)) {
                throw new Exception("resource not found form cache");
            }
            if (AbstractC23206e.f72368a.get(this.f72379a) != null) {
                ImageView imageView = this.f72380b;
                if (imageView != null) {
                    imageView.post(imageView instanceof C23200e ? new a() : new RunnableC26302b());
                    return;
                }
                return;
            }
            if (AbstractC23206e.f72369b.get(this.f72379a) != null) {
                ImageView imageView2 = this.f72380b;
                if (imageView2 instanceof C23200e) {
                    imageView2.post(new c());
                    ((C23200e) this.f72380b).setGifImage((byte[]) AbstractC23206e.f72369b.get(this.f72379a));
                    return;
                }
                return;
            }
            if (C23208a.this.m79438d(this.f72379a).exists()) {
                if (C23208a.this.m79451f(this.f72379a)) {
                    synchronized (AbstractC23206e.f72369b) {
                        try {
                            if (AbstractC23206e.f72369b.get(this.f72379a) == null) {
                                LruCache lruCache = AbstractC23206e.f72369b;
                                String str = this.f72379a;
                                C23208a c23208a = C23208a.this;
                                lruCache.put(str, c23208a.m79435b(c23208a.m79438d(str)));
                            }
                        } finally {
                        }
                    }
                    ImageView imageView3 = this.f72380b;
                    if (imageView3 instanceof C23200e) {
                        imageView3.post(new d());
                        ((C23200e) this.f72380b).setGifImage((byte[]) AbstractC23206e.f72369b.get(this.f72379a));
                        return;
                    }
                    return;
                }
                C23208a c23208a2 = C23208a.this;
                Bitmap bitmapM79423a = c23208a2.m79423a(c23208a2.m79438d(this.f72379a));
                C23329t.m80216b("url=" + this.f72379a + "bitmap=" + bitmapM79423a);
                if (bitmapM79423a != null) {
                    synchronized (AbstractC23206e.f72368a) {
                        AbstractC23206e.f72368a.put(this.f72379a, bitmapM79423a);
                    }
                    ImageView imageView4 = this.f72380b;
                    if (imageView4 != null) {
                        imageView4.post(new e(bitmapM79423a));
                        return;
                    }
                    return;
                }
                return;
                th.printStackTrace();
            }
        }
    }

    public C23208a() {
        if (C23329t.m80214a()) {
            C23329t.m80216b("imageCache=" + AbstractC23206e.f72368a.size() + ";" + AbstractC23206e.f72368a.maxSize());
            C23329t.m80216b("bytesCache=" + AbstractC23206e.f72369b.size() + ";" + AbstractC23206e.f72369b.maxSize());
        }
    }

    /* JADX INFO: renamed from: a */
    private int m79422a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int iMin = Math.min(Math.round(i3 / i2), Math.round(i4 / i));
        while ((i4 * i3) / (iMin * iMin) > i * i2 * 2) {
            iMin++;
        }
        return iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Bitmap m79423a(File file) throws IOException {
        C23329t.m80216b("file.exists()=" + file.exists());
        if (!file.exists()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        Bitmap bitmapM79424a = m79424a(m79431a(fileInputStream), false);
        fileInputStream.close();
        return bitmapM79424a;
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m79424a(byte[] bArr, boolean z) {
        if (bArr == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (z) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iMin = Math.min(i, i2);
            float f = i / i2;
            if (Math.round(f) > 0) {
                options.inSampleSize = m79422a(options, iMin, iMin / Math.round(f));
            }
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m79431a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        if (inputStream.available() > Runtime.getRuntime().freeMemory() && inputStream.available() > Runtime.getRuntime().maxMemory() - Runtime.getRuntime().totalMemory()) {
            C23329t.m80216b("Do not load bytes,current length=" + inputStream.available() + ";total length=" + Runtime.getRuntime().totalMemory() + ";free length=" + Runtime.getRuntime().freeMemory() + ";allow length=" + (Runtime.getRuntime().maxMemory() - Runtime.getRuntime().totalMemory()));
            return null;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public byte[] m79435b(File file) throws IOException {
        if (!file.exists()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[fileInputStream.available()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public File m79438d(String str) {
        return new File(C23319j.m80107e(C23312c.m80008e()), str.hashCode() + "");
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: a */
    public LruCache<String, Bitmap> mo79396a() {
        return AbstractC23206e.f72368a;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: a */
    public void mo79397a(String str, int i, AbstractC23206e.b bVar) {
        mo79399a(str, null, i, bVar);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: a */
    public void mo79398a(String str, ImageView imageView) {
        if (C23312c.f72769h == null) {
            C23312c.f72769h = C23312c.m80037x();
        }
        C23312c.f72769h.execute(new b(str, imageView));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: a */
    public void mo79399a(String str, ImageView imageView, int i, AbstractC23206e.b bVar) {
        try {
            if (C23312c.f72769h == null) {
                C23312c.f72769h = C23312c.m80037x();
            }
            C23312c.f72769h.execute(new a(bVar, str, imageView, i));
        } catch (Exception e) {
            e.printStackTrace();
            if (bVar != null) {
                bVar.mo78767a(C23353a.m80318f(9, "内容加载失败"));
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: a */
    public void mo79400a(String str, AbstractC23206e.b bVar) {
        mo79399a(str, null, -1, bVar);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e, com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: b */
    public Bitmap mo79401b(String str) {
        if (AbstractC23206e.f72368a.get(str) != null) {
            return AbstractC23206e.f72368a.get(str);
        }
        byte[] bArr = AbstractC23206e.f72369b.get(str);
        if (bArr != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a
    /* JADX INFO: renamed from: c */
    public boolean mo79402c(String str) throws IOException {
        if (AbstractC23206e.f72368a.get(str) != null || AbstractC23206e.f72369b.get(str) != null) {
            return true;
        }
        File fileM79438d = m79438d(str);
        if (fileM79438d == null || !fileM79438d.exists()) {
            return false;
        }
        if (m79451f(str)) {
            if (AbstractC23206e.f72369b.get(str) != null) {
                return false;
            }
            AbstractC23206e.f72369b.put(str, m79435b(m79438d(str)));
            return true;
        }
        Bitmap bitmapM79423a = m79423a(fileM79438d);
        if (bitmapM79423a == null) {
            return false;
        }
        synchronized (AbstractC23206e.f72368a) {
            AbstractC23206e.f72368a.put(str, bitmapM79423a);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public String m79450e(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options.outMimeType;
    }

    /* JADX INFO: renamed from: f */
    public boolean m79451f(String str) {
        String strM79450e = m79450e(m79438d(str).getAbsolutePath());
        if (strM79450e == null) {
            return false;
        }
        return strM79450e.toLowerCase().contains("gif");
    }
}
