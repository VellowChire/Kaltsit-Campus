package org.extra.relinker;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: org.extra.relinker.c */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC25654c {

    /* JADX INFO: renamed from: org.extra.relinker.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo86646a(Context context, String[] strArr, String str, File file, C25655d c25655d);
    }

    /* JADX INFO: renamed from: org.extra.relinker.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo86651a(String str);

        /* JADX INFO: renamed from: a */
        String[] mo86652a();

        /* JADX INFO: renamed from: b */
        String mo86653b(String str);

        /* JADX INFO: renamed from: c */
        void mo86654c(String str);

        /* JADX INFO: renamed from: d */
        String mo86655d(String str);
    }

    /* JADX INFO: renamed from: org.extra.relinker.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m86656a(Throwable th);
    }

    /* JADX INFO: renamed from: a */
    public static void m86649a(Context context, String str) {
        m86650a(context, str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m86650a(Context context, String str, String str2, c cVar) {
        new C25655d().m86661a(context, str, str2, cVar);
    }
}
