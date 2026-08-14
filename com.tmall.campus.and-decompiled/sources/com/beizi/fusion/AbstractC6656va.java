package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.beizi.fusion.AbstractC6656va;
import com.beizi.fusion.C6751x4;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.va */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6656va {

    /* JADX INFO: renamed from: b */
    private final long f26778b = 1048576;

    /* JADX INFO: renamed from: e */
    protected final Object f26781e = new Object();

    /* JADX INFO: renamed from: a */
    private final long f26777a = ((long) mo19574a()) * 1048576;

    /* JADX INFO: renamed from: c */
    private final Map f26779c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Map f26780d = new HashMap();

    /* JADX INFO: renamed from: com.beizi.fusion.va$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final File f26782a;

        /* JADX INFO: renamed from: b */
        private final long f26783b;

        /* JADX INFO: renamed from: c */
        private final int f26784c;

        /* JADX INFO: renamed from: a */
        private void m24986a() {
            File[] fileArrM21010a = AbstractC6163e8.m21010a(this.f26782a, AbstractC6429n6.m23284a(7));
            if (fileArrM21010a == null || fileArrM21010a.length <= 0) {
                return;
            }
            m24987a(fileArrM21010a);
        }

        /* JADX INFO: renamed from: b */
        private void m24988b() {
            if (AbstractC6163e8.m21003a(this.f26782a) > this.f26783b) {
                ArrayList arrayList = new ArrayList();
                File[] fileArrListFiles = this.f26782a.listFiles();
                if (fileArrListFiles != null) {
                    Collections.addAll(arrayList, fileArrListFiles);
                    Collections.sort(arrayList, new Comparator() { // from class: com.beizi.fusion.va$b$$ExternalSyntheticLambda0
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return AbstractC6656va.b.m24985a((File) obj, (File) obj2);
                        }
                    });
                    int size = arrayList.size() / 2;
                    if (size > 0) {
                        File[] fileArr = new File[size];
                        for (int i = 0; i < size; i++) {
                            fileArr[i] = (File) arrayList.get(i);
                        }
                        m24987a(fileArr);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = this.f26782a;
            if (file != null && file.exists() && this.f26782a.isDirectory()) {
                m24986a();
                m24988b();
            }
        }

        private b(File file, long j) {
            this.f26784c = 7;
            this.f26782a = file;
            this.f26783b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m24985a(File file, File file2) {
            return file.lastModified() < file2.lastModified() ? 1 : -1;
        }

        /* JADX INFO: renamed from: a */
        private void m24987a(File[] fileArr) {
            if (fileArr != null) {
                for (File file : fileArr) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.va$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo19577a(String str);

        /* JADX INFO: renamed from: a */
        void mo19579a(String str, Object obj);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.va$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class d implements Runnable {

        /* JADX INFO: renamed from: a */
        protected final String f26785a;

        /* JADX INFO: renamed from: b */
        protected final File f26786b;

        /* JADX INFO: renamed from: c */
        protected final String f26787c;

        /* JADX INFO: renamed from: d */
        protected c f26788d;

        public d(String str, File file, String str2) {
            this.f26785a = str;
            this.f26786b = file;
            this.f26787c = str2;
        }

        /* JADX INFO: renamed from: a */
        public void m24989a(c cVar) {
            this.f26788d = cVar;
        }
    }

    /* JADX INFO: renamed from: c */
    private Set m24974c(String str) {
        synchronized (this.f26780d) {
            try {
                Set set = (Set) this.f26780d.get(str);
                if (set == null) {
                    return null;
                }
                HashSet hashSet = new HashSet(set);
                set.clear();
                return hashSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m24976d(String str) {
        boolean zContainsKey;
        synchronized (this.f26779c) {
            zContainsKey = this.f26779c.containsKey(m24983b(str));
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo19574a();

    /* JADX INFO: renamed from: a */
    public abstract d mo19575a(String str, File file, String str2);

    /* JADX INFO: renamed from: a */
    public abstract File mo19576a(Context context, EnumC6579sh enumC6579sh);

    /* JADX INFO: renamed from: a */
    public void m24978a(Context context, String str, EnumC6579sh enumC6579sh) {
        if (TextUtils.isEmpty(str) || m24975c(context, str, enumC6579sh) || m24976d(str) || context == null) {
            return;
        }
        String strMo23984a = mo23984a(str);
        File fileMo19576a = mo19576a(context, enumC6579sh);
        if (fileMo19576a != null) {
            String strM24983b = m24983b(str);
            d dVarMo19575a = mo19575a(str, new File(fileMo19576a, strMo23984a), strM24983b);
            m24973a(strM24983b, dVarMo19575a);
            ((InterfaceC6251hb) C6207fn.m21236a().m25701b(context.getApplicationContext())).mo21095c(dVarMo19575a);
        }
    }

    /* JADX INFO: renamed from: b */
    public File m24982b(Context context, String str, EnumC6579sh enumC6579sh) {
        File fileMo19576a = mo19576a(context, enumC6579sh);
        if (fileMo19576a != null) {
            return new File(fileMo19576a, mo23984a(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m24984e(String str) {
        synchronized (this.f26779c) {
            this.f26779c.remove(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m24983b(String str) {
        return AbstractC6607th.m24641a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24979a(Context context, String str, EnumC6579sh enumC6579sh, InterfaceC6437ne interfaceC6437ne, InterfaceC6465oe interfaceC6465oe) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM24983b = m24983b(str);
        synchronized (this.f26781e) {
            try {
                if (m24976d(str)) {
                    m24972a(strM24983b, interfaceC6437ne);
                    if (interfaceC6465oe != null) {
                        interfaceC6465oe.mo19851b(str);
                    }
                } else {
                    File fileMo19576a = mo19576a(context, enumC6579sh);
                    if (fileMo19576a != null) {
                        File file = new File(fileMo19576a, mo23984a(str));
                        if (!file.exists()) {
                            m24972a(strM24983b, interfaceC6437ne);
                            m24978a(context, str, enumC6579sh);
                        } else if (interfaceC6437ne != null) {
                            interfaceC6437ne.mo19850a(strM24983b, file);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m24975c(Context context, String str, EnumC6579sh enumC6579sh) {
        File fileMo19576a = mo19576a(context, enumC6579sh);
        if (fileMo19576a == null || !fileMo19576a.exists()) {
            return false;
        }
        return AbstractC6163e8.m21013b(fileMo19576a, mo23984a(str));
    }

    /* JADX INFO: renamed from: a */
    public void m24977a(Context context) {
        File fileMo19576a = mo19576a(context, EnumC6579sh.TEMPORARY);
        if (fileMo19576a != null) {
            m24971a(context, fileMo19576a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24980a(String str, Bitmap bitmap) {
        Set<InterfaceC6437ne> setM24974c = m24974c(str);
        if (setM24974c == null || setM24974c.isEmpty()) {
            return;
        }
        for (InterfaceC6437ne interfaceC6437ne : setM24974c) {
            if (interfaceC6437ne != null) {
                if (bitmap != null && (interfaceC6437ne instanceof C6751x4.c)) {
                    ((C6751x4.c) interfaceC6437ne).mo25689a(str, bitmap);
                } else {
                    interfaceC6437ne.mo19849a(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24973a(String str, d dVar) {
        synchronized (this.f26779c) {
            this.f26779c.put(str, dVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24972a(String str, InterfaceC6437ne interfaceC6437ne) {
        synchronized (this.f26780d) {
            if (interfaceC6437ne != null) {
                try {
                    Set hashSet = (Set) this.f26780d.get(str);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(interfaceC6437ne);
                    this.f26780d.put(str, hashSet);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24981a(String str, File file) {
        Set<InterfaceC6437ne> setM24974c = m24974c(str);
        if (setM24974c != null) {
            for (InterfaceC6437ne interfaceC6437ne : setM24974c) {
                if (interfaceC6437ne != null) {
                    if (file != null && file.exists()) {
                        interfaceC6437ne.mo19850a(str, file);
                    } else {
                        interfaceC6437ne.mo19849a(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24971a(Context context, File file) {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(context.getApplicationContext())).mo21095c(new b(file, this.f26777a));
    }

    /* JADX INFO: renamed from: a */
    public String mo23984a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String strM24039c = AbstractC6531qo.m24039c(str);
            if (!TextUtils.isEmpty(strM24039c)) {
                return AbstractC6607th.m24641a(str) + "." + strM24039c;
            }
            return "";
        }
        return "";
    }
}
