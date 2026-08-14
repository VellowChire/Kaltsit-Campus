package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.beizi.fusion.AbstractC6656va;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.beizi.fusion.qf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6522qf extends AbstractC6656va {

    /* JADX INFO: renamed from: f */
    private static final String f25933f;

    /* JADX INFO: renamed from: g */
    private static final String f25934g;

    /* JADX INFO: renamed from: com.beizi.fusion.qf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements AbstractC6656va.c {

        /* JADX INFO: renamed from: a */
        private final File f25935a;

        private b(File file) {
            this.f25935a = file;
        }

        @Override // com.beizi.fusion.AbstractC6656va.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19579a(String str, InputStream inputStream) {
            synchronized (C6522qf.this.f26781e) {
                C6522qf.this.m24984e(str);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferQualityOverSpeed = false;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            C6522qf.this.m24980a(str, bitmapDecodeStream);
            if (bitmapDecodeStream == null || this.f25935a == null) {
                return;
            }
            try {
                bitmapDecodeStream.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.f25935a));
            } catch (FileNotFoundException unused) {
            }
        }

        @Override // com.beizi.fusion.AbstractC6656va.c
        /* JADX INFO: renamed from: a */
        public void mo19577a(String str) {
            synchronized (C6522qf.this.f26781e) {
                C6522qf.this.m24984e(str);
                C6522qf.this.m24981a(str, (File) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.qf$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c extends AbstractC6656va.d {
        public c(String str, File file, String str2) {
            super(str, file, str2);
        }

        @Override // java.lang.Runnable
        public void run() {
            C6567s5 c6567s5M24421a = new C6567s5().m24422a(true).m24421a(new a());
            c6567s5M24421a.m24426a(this.f26785a);
            c6567s5M24421a.m24424a().run();
        }

        /* JADX INFO: renamed from: com.beizi.fusion.qf$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6628ua {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6628ua
            /* JADX INFO: renamed from: a */
            public void mo20066a(int i, InputStream inputStream) {
                c cVar = c.this;
                AbstractC6656va.c cVar2 = cVar.f26788d;
                if (cVar2 != null) {
                    cVar2.mo19579a(cVar.f26787c, inputStream);
                }
            }

            @Override // com.beizi.fusion.InterfaceC6628ua
            /* JADX INFO: renamed from: a */
            public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
                c cVar = c.this;
                AbstractC6656va.c cVar2 = cVar.f26788d;
                if (cVar2 != null) {
                    cVar2.mo19577a(cVar.f26787c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.qf$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static C6522qf f25938a = new C6522qf();
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("Image_permanent");
        String str = File.separator;
        sb.append(str);
        f25933f = sb.toString();
        f25934g = "Image_temporary" + str;
    }

    /* JADX INFO: renamed from: b */
    public static C6522qf m23982b() {
        return d.f25938a;
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public int mo19574a() {
        return 200;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m23983a(Context context, String str, boolean z) {
        Bitmap bitmapDecodeFile;
        File fileM24982b = m24982b(context, str, z ? EnumC6579sh.TEMPORARY : EnumC6579sh.PERMANENT);
        if (fileM24982b != null && fileM24982b.exists() && (bitmapDecodeFile = BitmapFactory.decodeFile(fileM24982b.getAbsolutePath())) != null) {
            return bitmapDecodeFile;
        }
        m23982b().m24978a(context, str, z ? EnumC6579sh.TEMPORARY : EnumC6579sh.PERMANENT);
        return null;
    }

    private C6522qf() {
        if (d.f25938a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public File mo19576a(Context context, EnumC6579sh enumC6579sh) {
        if (context != null) {
            File file = enumC6579sh == EnumC6579sh.PERMANENT ? new File(context.getCacheDir(), f25933f) : null;
            if (enumC6579sh == EnumC6579sh.TEMPORARY) {
                file = new File(context.getCacheDir(), f25934g);
            }
            if (file != null) {
                try {
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return file;
                } catch (SecurityException unused) {
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public String mo23984a(String str) {
        return AbstractC6607th.m24641a(str);
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public AbstractC6656va.d mo19575a(String str, File file, String str2) {
        c cVar = new c(str, file, str2);
        cVar.m24989a(new b(file));
        return cVar;
    }
}
