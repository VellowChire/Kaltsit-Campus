package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.AbstractC6656va;
import java.io.File;

/* JADX INFO: renamed from: com.beizi.fusion.aq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6013aq extends AbstractC6656va {

    /* JADX INFO: renamed from: f */
    private static final String f22815f;

    /* JADX INFO: renamed from: g */
    private static final String f22816g;

    /* JADX INFO: renamed from: com.beizi.fusion.aq$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements AbstractC6656va.c {
        public a() {
        }

        @Override // com.beizi.fusion.AbstractC6656va.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19579a(String str, File file) {
            synchronized (C6013aq.this.f26781e) {
                C6013aq.this.m24984e(str);
                C6013aq.this.m24981a(str, file);
            }
        }

        @Override // com.beizi.fusion.AbstractC6656va.c
        /* JADX INFO: renamed from: a */
        public void mo19577a(String str) {
            synchronized (C6013aq.this.f26781e) {
                C6013aq.this.m24984e(str);
                C6013aq.this.m24981a(str, (File) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.aq$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6013aq f22818a = new C6013aq(null);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.aq$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c extends AbstractC6656va.d {
        public c(String str, File file, String str2) {
            super(str, file, str2);
        }

        @Override // java.lang.Runnable
        public void run() {
            C6567s5 c6567s5M24421a = new C6567s5().m24422a(true).m24421a(new a());
            c6567s5M24421a.m24427a(this.f26785a, this.f26786b);
            c6567s5M24421a.m24424a().run();
        }

        /* JADX INFO: renamed from: com.beizi.fusion.aq$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6073b1 {
            public a() {
            }

            @Override // com.beizi.fusion.AbstractC6073b1
            /* JADX INFO: renamed from: a */
            public void mo19409a(InterfaceC6600ta interfaceC6600ta) {
                c cVar = c.this;
                AbstractC6656va.c cVar2 = cVar.f26788d;
                if (cVar2 != null) {
                    cVar2.mo19579a(cVar.f26787c, cVar.f26786b);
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

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("Video_permanent");
        String str = File.separator;
        sb.append(str);
        f22815f = sb.toString();
        f22816g = "Video_temporary" + str;
    }

    public /* synthetic */ C6013aq(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static C6013aq m19573b() {
        return b.f22818a;
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public int mo19574a() {
        return 300;
    }

    private C6013aq() {
        if (b.f22818a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    @Override // com.beizi.fusion.AbstractC6656va
    /* JADX INFO: renamed from: a */
    public File mo19576a(Context context, EnumC6579sh enumC6579sh) {
        if (context != null) {
            File file = enumC6579sh == EnumC6579sh.PERMANENT ? new File(context.getCacheDir(), f22815f) : null;
            if (enumC6579sh == EnumC6579sh.TEMPORARY) {
                file = new File(context.getCacheDir(), f22816g);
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
    public AbstractC6656va.d mo19575a(String str, File file, String str2) {
        c cVar = new c(str, file, str2);
        cVar.m24989a(new a());
        return cVar;
    }
}
