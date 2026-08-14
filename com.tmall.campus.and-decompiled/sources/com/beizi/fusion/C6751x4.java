package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.x4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6751x4 {

    /* JADX INFO: renamed from: a */
    private final e f27544a;

    /* JADX INFO: renamed from: com.beizi.fusion.x4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Bitmap f27545a;

        /* JADX INFO: renamed from: b */
        private final Context f27546b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC6490pb f27547c;

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapM23288a = AbstractC6431n8.m23288a(this.f27546b, this.f27545a, 20.0f);
            if (bitmapM23288a != null) {
                this.f27547c.mo23341a(bitmapM23288a);
            } else {
                this.f27547c.mo23340a();
            }
        }

        private b(Context context, Bitmap bitmap, InterfaceC6490pb interfaceC6490pb) {
            this.f27546b = context;
            this.f27545a = bitmap;
            this.f27547c = interfaceC6490pb;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c extends InterfaceC6437ne {
        /* JADX INFO: renamed from: a */
        void mo25689a(String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static C6751x4 f27548a = new C6751x4();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class e extends LinkedHashMap {

        /* JADX INFO: renamed from: a */
        private final int f27549a;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f27549a;
        }

        private e(int i) {
            super(i, 0.75f, true);
            this.f27549a = i;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class f implements c {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6490pb f27550a;

        @Override // com.beizi.fusion.InterfaceC6437ne
        /* JADX INFO: renamed from: a */
        public void mo19850a(String str, File file) {
            if (file.exists()) {
                try {
                    file.setLastModified(System.currentTimeMillis());
                } catch (IllegalArgumentException | SecurityException unused) {
                }
                try {
                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), new BitmapFactory.Options());
                    if (bitmapDecodeFile != null) {
                        C6751x4.m25682a().m25684a(str, bitmapDecodeFile);
                        this.f27550a.mo23341a(bitmapDecodeFile);
                        return;
                    }
                } catch (Exception e) {
                    AbstractC6556rm.m24193a(e);
                }
            }
            this.f27550a.mo23340a();
        }

        private f(InterfaceC6490pb interfaceC6490pb) {
            this.f27550a = interfaceC6490pb;
        }

        @Override // com.beizi.fusion.InterfaceC6437ne
        /* JADX INFO: renamed from: a */
        public void mo19849a(String str) {
            this.f27550a.mo23340a();
        }

        @Override // com.beizi.fusion.C6751x4.c
        /* JADX INFO: renamed from: a */
        public void mo25689a(String str, Bitmap bitmap) {
            if (bitmap != null) {
                C6751x4.m25682a().m25684a(str, bitmap);
                this.f27550a.mo23341a(bitmap);
            } else {
                this.f27550a.mo23340a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String m25685b(String str) {
        return AbstractC6607th.m24641a(str);
    }

    private C6751x4() {
        this.f27544a = new e(20);
        if (d.f27548a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6751x4 m25682a() {
        return d.f27548a;
    }

    /* JADX INFO: renamed from: a */
    public void m25688a(Context context, String str, boolean z, InterfaceC6490pb interfaceC6490pb) {
        if (TextUtils.isEmpty(str)) {
            if (interfaceC6490pb != null) {
                interfaceC6490pb.mo23340a();
                return;
            }
            return;
        }
        Bitmap bitmapM25681a = m25681a(m25685b(str));
        if (bitmapM25681a == null) {
            C6522qf.m23982b().m24979a(context, str, z ? EnumC6579sh.TEMPORARY : EnumC6579sh.PERMANENT, new f(interfaceC6490pb), null);
        } else if (interfaceC6490pb != null) {
            interfaceC6490pb.mo23341a(bitmapM25681a);
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m25686a(Context context, String str, int i) {
        Bitmap bitmapM23983a;
        return (TextUtils.isEmpty(str) || (bitmapM23983a = C6522qf.m23982b().m23983a(context, str, true)) == null) ? BitmapFactory.decodeResource(context.getResources(), i) : bitmapM23983a;
    }

    /* JADX INFO: renamed from: a */
    public void m25687a(Context context, Bitmap bitmap, InterfaceC6490pb interfaceC6490pb) {
        if (context != null) {
            ((InterfaceC6251hb) C6207fn.m21236a().m25701b(context)).mo21098f(new b(context, bitmap, interfaceC6490pb));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25684a(String str, Bitmap bitmap) {
        synchronized (this.f27544a) {
            this.f27544a.put(str, bitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private Bitmap m25681a(String str) {
        Bitmap bitmap;
        synchronized (this.f27544a) {
            bitmap = (Bitmap) this.f27544a.get(str);
        }
        return bitmap;
    }
}
