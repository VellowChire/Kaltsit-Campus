package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.util.Log;
import com.byazt.p399gv.C8071mj;
import com.byazt.p545nl.C9151a;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25397h1;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.j1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25403j1 {

    /* JADX INFO: renamed from: a */
    protected final C25397h1.pblb f78328a;

    /* JADX INFO: renamed from: t */
    protected final C25397h1.pgla f78329t;

    /* JADX INFO: renamed from: vf */
    protected final HashSet f78330vf = new HashSet();

    public C25403j1(C25397h1.pblb pblbVar, pbld pbldVar) {
        this.f78328a = pblbVar;
        this.f78329t = pbldVar;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86488vf(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        String.format(Locale.US, "Beginning load of %s...", "Pglbizssdk_ml");
        m86487vf(context, "Pglbizssdk_ml", null);
    }

    /* JADX INFO: renamed from: vf */
    private void m86487vf(Context context, String str, String str2) {
        if (this.f78330vf.contains(str)) {
            String.format(Locale.US, "%s already loaded previously!", str);
            return;
        }
        try {
            ((C25445x1) this.f78328a).getClass();
            C8071mj.m36180vf(str);
            this.f78330vf.add(str);
            String.format(Locale.US, "%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            Object[] objArr = {Log.getStackTraceString(e)};
            Locale locale = Locale.US;
            String.format(locale, "Loading the library normally failed: %s", objArr);
            String.format(locale, "%s (%s) was not loaded normally, re-linking...", str, str2);
            ((C25445x1) this.f78328a).getClass();
            String strMapLibraryName = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
            File file = (str2 == null || str2.length() == 0) ? new File(C9151a.m42948vf(context, "lib", 0), strMapLibraryName) : new File(C9151a.m42948vf(context, "lib", 0), strMapLibraryName + "." + str2);
            if (!file.exists()) {
                File fileM42948vf = C9151a.m42948vf(context, "lib", 0);
                ((C25445x1) this.f78328a).getClass();
                String strMapLibraryName2 = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
                File file2 = (str2 == null || str2.length() == 0) ? new File(C9151a.m42948vf(context, "lib", 0), strMapLibraryName2) : new File(C9151a.m42948vf(context, "lib", 0), strMapLibraryName2 + "." + str2);
                ((C25445x1) this.f78328a).getClass();
                File[] fileArrListFiles = fileM42948vf.listFiles(new C25400i1((str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str)));
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        if (!file3.getAbsolutePath().equals(file2.getAbsolutePath())) {
                            file3.delete();
                        }
                    }
                }
                C25397h1.pgla pglaVar = this.f78329t;
                String[] strArrM86601vf = ((C25445x1) this.f78328a).m86601vf();
                ((C25445x1) this.f78328a).getClass();
                ((pbld) pglaVar).m86517vf(context, strArrM86601vf, (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str), file, this);
            }
            C25397h1.pblb pblbVar = this.f78328a;
            String absolutePath = file.getAbsolutePath();
            ((C25445x1) pblbVar).getClass();
            System.load(absolutePath);
            this.f78330vf.add(str);
            String.format(Locale.US, "%s (%s) was re-linked!", str, str2);
        }
    }
}
