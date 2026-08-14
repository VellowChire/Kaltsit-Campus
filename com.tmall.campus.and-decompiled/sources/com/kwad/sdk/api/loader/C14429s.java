package com.kwad.sdk.api.loader;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.api.C14399c;
import com.kwad.sdk.api.loader.C14408a;
import com.kwad.sdk.api.loader.C14418h;
import java.io.File;
import java.util.Objects;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.s */
/* JADX INFO: loaded from: classes5.dex */
final class C14429s {

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$c */
    public interface c<T> {
        /* JADX INFO: renamed from: m */
        void mo66442m(T t);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$f */
    public interface f<T> {
        /* JADX INFO: renamed from: a */
        void mo66525a(InterfaceC14410ab interfaceC14410ab, c<T> cVar);
    }

    /* JADX INFO: renamed from: HK */
    public static f<Boolean> m66524HK() {
        return new e(new g(new d(new h(new b()))));
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$a */
    public static abstract class a<T> implements c<T> {
        c<T> aID;

        public a(c<T> cVar) {
            this.aID = cVar;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$e */
    public static class e implements f<Boolean> {
        f<C14408a.a> aIH;

        public e(f<C14408a.a> fVar) {
            this.aIH = fVar;
        }

        @Override // com.kwad.sdk.api.loader.C14429s.f
        /* JADX INFO: renamed from: a */
        public final void mo66525a(final InterfaceC14410ab interfaceC14410ab, final c<Boolean> cVar) {
            this.aIH.mo66525a(interfaceC14410ab, new c<C14408a.a>() { // from class: com.kwad.sdk.api.loader.s.e.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.C14429s.c
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void mo66442m(@NonNull C14408a.a aVar) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        C14422l.m66493b(aVar);
                        if (!C14414d.m66455a(interfaceC14410ab.getContext(), AnonymousClass1.class.getClassLoader(), aVar.aHE.getPath(), aVar.sdkVersion)) {
                            m66527a(aVar, 1, new RuntimeException("Apk pre install fail"));
                            return;
                        }
                        C14419i.m66473t(interfaceC14410ab.getContext(), aVar.sdkVersion);
                        C14420j.m66481j(aVar.aHE);
                        C14422l.m66495b(aVar, System.currentTimeMillis() - jCurrentTimeMillis);
                        cVar.mo66442m(Boolean.TRUE);
                    } catch (Throwable th) {
                        m66527a(aVar, 2, th);
                    }
                }

                /* JADX INFO: renamed from: a */
                private void m66527a(C14408a.a aVar, int i, Throwable th) {
                    C14420j.m66481j(aVar.aHE);
                    C14422l.m66494b(aVar, i, Log.getStackTraceString(th));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$g */
    public static class g implements f<C14408a.a> {
        f<C14408a.a> aIH;

        public g(f<C14408a.a> fVar) {
            this.aIH = fVar;
        }

        @Override // com.kwad.sdk.api.loader.C14429s.f
        /* JADX INFO: renamed from: a */
        public final void mo66525a(InterfaceC14410ab interfaceC14410ab, final c<C14408a.a> cVar) {
            this.aIH.mo66525a(interfaceC14410ab, new a<C14408a.a>(cVar) { // from class: com.kwad.sdk.api.loader.s.g.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.C14429s.c
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void mo66442m(@NonNull C14408a.a aVar) {
                    try {
                        File file = aVar.aHE;
                        if (!C14434x.m66561k(file)) {
                            m66529a(aVar, 1, new RuntimeException("Security checkFileValid fail"));
                        } else if (!C14434x.m66560a(file, aVar.md5)) {
                            m66529a(aVar, 2, new RuntimeException("Security checkMd5 fail"));
                        } else {
                            cVar.mo66442m(aVar);
                        }
                    } catch (Throwable th) {
                        m66529a(aVar, 3, th);
                    }
                }

                /* JADX INFO: renamed from: a */
                private void m66529a(C14408a.a aVar, int i, Throwable th) {
                    C14420j.m66481j(aVar.aHE);
                    C14422l.m66490a(aVar, i, th.getMessage());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$d */
    public static class d implements f<C14408a.a> {
        f<C14408a.a> aIH;

        public d(f<C14408a.a> fVar) {
            this.aIH = fVar;
        }

        @Override // com.kwad.sdk.api.loader.C14429s.f
        /* JADX INFO: renamed from: a */
        public final void mo66525a(final InterfaceC14410ab interfaceC14410ab, final c<C14408a.a> cVar) {
            this.aIH.mo66525a(interfaceC14410ab, new a<C14408a.a>(cVar) { // from class: com.kwad.sdk.api.loader.s.d.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.C14429s.c
                @WorkerThread
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void mo66442m(@NonNull C14408a.a aVar) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    File fileM66482v = null;
                    try {
                        C14422l.m66489a(aVar);
                        fileM66482v = C14420j.m66482v(interfaceC14410ab.getContext(), aVar.sdkVersion);
                        C14421k.m66487c(aVar.aHD, fileM66482v);
                        C14422l.m66491a(aVar, System.currentTimeMillis() - jCurrentTimeMillis);
                        aVar.aHE = fileM66482v;
                        cVar.mo66442m(aVar);
                    } catch (Throwable th) {
                        C14422l.m66492a(aVar, System.currentTimeMillis() - jCurrentTimeMillis, Log.getStackTraceString(th));
                        C14420j.m66481j(fileM66482v);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$h */
    public static class h implements f<C14408a.a> {
        f<C14408a.a> aIH;

        public h(f<C14408a.a> fVar) {
            this.aIH = fVar;
        }

        @Override // com.kwad.sdk.api.loader.C14429s.f
        /* JADX INFO: renamed from: a */
        public final void mo66525a(final InterfaceC14410ab interfaceC14410ab, final c<C14408a.a> cVar) {
            this.aIH.mo66525a(interfaceC14410ab, new c<C14408a.a>() { // from class: com.kwad.sdk.api.loader.s.h.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.api.loader.C14429s.c
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void mo66442m(C14408a.a aVar) {
                    String strM66468bo = C14419i.m66468bo(interfaceC14410ab.getContext());
                    if (TextUtils.isEmpty(strM66468bo)) {
                        strM66468bo = C14399c.m66373Hu().getSDKVersion();
                    }
                    String str = aVar.sdkVersion;
                    C14412b.m66444a(interfaceC14410ab.getContext(), "interval", aVar.interval);
                    C14412b.m66444a(interfaceC14410ab.getContext(), "lastUpdateTime", System.currentTimeMillis());
                    if (aVar.m66435HB()) {
                        C14409aa.m66438bv(interfaceC14410ab.getContext());
                        new RuntimeException("DynamicType == -1, curVersion: " + strM66468bo);
                        return;
                    }
                    if (C14419i.m66467N(aVar.sdkVersion, strM66468bo) && aVar.m66434HA()) {
                        cVar.mo66442m(aVar);
                        return;
                    }
                    new RuntimeException("No new sdkVersion. remote sdkVersion:" + aVar.sdkVersion + " currentDynamicVersion:" + strM66468bo + " dynamicType:" + aVar.aHC);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.s$b */
    public static class b implements f<C14408a.a> {
        @Override // com.kwad.sdk.api.loader.C14429s.f
        /* JADX INFO: renamed from: a */
        public final void mo66525a(final InterfaceC14410ab interfaceC14410ab, final c<C14408a.a> cVar) {
            try {
                new C14418h(interfaceC14410ab).m66465a(new C14418h.a() { // from class: com.kwad.sdk.api.loader.s.b.1
                    @Override // com.kwad.sdk.api.loader.C14418h.a
                    @WorkerThread
                    /* JADX INFO: renamed from: a */
                    public final void mo66466a(C14408a.b bVar) {
                        Objects.toString(bVar);
                        if (bVar.isLegal()) {
                            cVar.mo66442m(bVar.aHF);
                        } else {
                            new RuntimeException("UpdateData is illegal");
                        }
                        try {
                            C14416f.m66460bn(interfaceC14410ab.getContext()).cancel();
                        } catch (Throwable unused) {
                        }
                    }
                });
            } catch (Exception unused) {
            }
        }
    }
}
