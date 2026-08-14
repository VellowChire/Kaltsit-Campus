package org.extra.relinker;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.extra.relinker.AbstractC25654c;
import org.extra.relinker.elf.C25665i;

/* JADX INFO: renamed from: org.extra.relinker.d */
/* JADX INFO: loaded from: classes8.dex */
public class C25655d {

    /* JADX INFO: renamed from: a */
    public final Set f78488a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25654c.b f78489b;

    /* JADX INFO: renamed from: c */
    public final AbstractC25654c.a f78490c;

    /* JADX INFO: renamed from: d */
    public boolean f78491d;

    /* JADX INFO: renamed from: e */
    public boolean f78492e;

    /* JADX INFO: renamed from: org.extra.relinker.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f78493a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f78494b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f78495c;

        public a(Context context, String str, String str2, AbstractC25654c.c cVar) {
            this.f78493a = context;
            this.f78494b = str;
            this.f78495c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            try {
                C25655d.this.m86665c(this.f78493a, this.f78494b, this.f78495c);
                throw null;
            } catch (UnsatisfiedLinkError unused) {
                throw null;
            } catch (C25653b unused2) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: org.extra.relinker.d$b */
    public class b implements FilenameFilter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f78497a;

        public b(String str) {
            this.f78497a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f78497a);
        }
    }

    public C25655d() {
        this(new C25656e(), new C25652a());
    }

    /* JADX INFO: renamed from: a */
    public void m86662a(String str) {
    }

    /* JADX INFO: renamed from: b */
    public File m86664b(Context context, String str, String str2) {
        String strMo86655d = this.f78489b.mo86655d(str);
        if (AbstractC25670f.m86678a(str2)) {
            return new File(m86658a(context), strMo86655d);
        }
        return new File(m86658a(context), strMo86655d + "." + str2);
    }

    /* JADX INFO: renamed from: c */
    public final void m86665c(Context context, String str, String str2) throws Throwable {
        C25665i c25665i;
        if (this.f78488a.contains(str) && !this.f78491d) {
            m86663a("%s already loaded previously!", str);
            return;
        }
        try {
            this.f78489b.mo86651a(str);
            this.f78488a.add(str);
            m86663a("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            m86663a("Loading the library normally failed: %s", Log.getStackTraceString(e));
            m86663a("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM86664b = m86664b(context, str, str2);
            if (!fileM86664b.exists() || this.f78491d) {
                if (this.f78491d) {
                    m86663a("Forcing a re-link of %s (%s)...", str, str2);
                }
                m86660a(context, str, str2);
                this.f78490c.mo86646a(context, this.f78489b.mo86652a(), this.f78489b.mo86655d(str), fileM86664b, this);
            }
            try {
                if (this.f78492e) {
                    try {
                        c25665i = new C25665i(fileM86664b);
                        try {
                            List listM86674b = c25665i.m86674b();
                            c25665i.close();
                            Iterator it = listM86674b.iterator();
                            while (it.hasNext()) {
                                m86659a(context, this.f78489b.mo86653b((String) it.next()));
                            }
                        } catch (Throwable th) {
                            th = th;
                            c25665i.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c25665i = null;
                    }
                }
            } catch (IOException unused) {
            }
            this.f78489b.mo86654c(fileM86664b.getAbsolutePath());
            this.f78488a.add(str);
            m86663a("%s (%s) was re-linked!", str, str2);
        }
    }

    public C25655d(AbstractC25654c.b bVar, AbstractC25654c.a aVar) {
        this.f78488a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f78489b = bVar;
        this.f78490c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m86659a(Context context, String str) {
        m86661a(context, str, (String) null, (AbstractC25654c.c) null);
    }

    /* JADX INFO: renamed from: a */
    public void m86661a(Context context, String str, String str2, AbstractC25654c.c cVar) {
        if (context != null) {
            if (!AbstractC25670f.m86678a(str)) {
                m86663a("Beginning load of %s...", str);
                if (cVar == null) {
                    m86665c(context, str, str2);
                    return;
                }
                try {
                    new Thread(new a(context, str, str2, cVar)).start();
                    return;
                } catch (Error | Exception e) {
                    cVar.m86656a(e);
                    return;
                }
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }

    /* JADX INFO: renamed from: a */
    public File m86658a(Context context) {
        return context.getDir("lib", 0);
    }

    /* JADX INFO: renamed from: a */
    public void m86660a(Context context, String str, String str2) {
        File fileM86658a = m86658a(context);
        File fileM86664b = m86664b(context, str, str2);
        File[] fileArrListFiles = fileM86658a.listFiles(new b(this.f78489b.mo86655d(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f78491d || !file.getAbsolutePath().equals(fileM86664b.getAbsolutePath())) {
                try {
                    file.delete();
                } catch (SecurityException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86663a(String str, Object... objArr) {
        m86662a(String.format(Locale.US, str, objArr));
    }
}
