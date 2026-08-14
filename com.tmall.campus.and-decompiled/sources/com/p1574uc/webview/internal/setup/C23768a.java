package com.p1574uc.webview.internal.setup;

import android.content.Context;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23698b;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.zip.C23713a;
import com.p1574uc.webview.export.extension.JSILoader;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23768a extends AbstractCallableC23708c {

    /* JADX INFO: renamed from: c */
    private static volatile a f74349c;

    /* JADX INFO: renamed from: d */
    private final Context f74350d;

    /* JADX INFO: renamed from: e */
    private final C23810n f74351e;

    /* JADX INFO: renamed from: f */
    private final C23698b f74352f;

    /* JADX INFO: renamed from: g */
    private final ArrayList<File> f74353g = new ArrayList<>();

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.a$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo81709a(File[] fileArr);
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: f */
    public final int mo81674f() {
        return StartupTimingKeys.CLEANER;
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
    public /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
        return super.call();
    }

    /* JADX INFO: renamed from: a */
    public static void m81822a(a aVar) {
        synchronized (C23768a.class) {
            f74349c = aVar;
        }
    }

    public C23768a(Context context, C23810n c23810n) {
        this.f74350d = context;
        this.f74351e = c23810n;
        this.f74352f = PathUtils.m81596a(context, "Cleaner");
    }

    /* JADX INFO: renamed from: a */
    public final C23768a m81830a(File file) {
        if (file != null && !this.f74353g.contains(file)) {
            this.f74353g.add(file);
        }
        return this;
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: a */
    public final AbstractCallableC23708c mo81668a() {
        return m81669a(C3774b.f5560a);
    }

    /* JADX INFO: renamed from: h */
    public final void m81831h() {
        mo81672d();
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: d */
    public final void mo81672d() {
        synchronized (PathUtils.m81603a()) {
            m81826i();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m81826i() {
        try {
            this.f74352f.m81628a();
            m81827j();
            m81829l();
            m81828k();
            C23709d.m81681a("cleanAbf", new Runnable() { // from class: com.uc.webview.internal.setup.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C23768a.m81823a(C23768a.this);
                }
            }, 15000L);
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: e */
    public final String mo81673e() {
        return "Cleaner";
    }

    /* JADX INFO: renamed from: j */
    private void m81827j() {
        C23808l c23808lM82224g = C23811o.m82213b().m82224g();
        if (c23808lM82224g != null && !C23766e.m81802e()) {
            m81830a(c23808lM82224g.m82191u());
        }
        m81830a(JSILoader.getUsingDir());
        File fileM81612e = PathUtils.m81612e(this.f74350d);
        if (m81824b(fileM81612e)) {
            return;
        }
        C23700d.m81638a("Cleaner-ud", fileM81612e, true, this.f74353g);
    }

    /* JADX INFO: renamed from: b */
    private boolean m81824b(File file) {
        synchronized (C23768a.class) {
            try {
                if (f74349c == null) {
                    return false;
                }
                File[] fileArrM81825c = m81825c(file);
                if (fileArrM81825c != null && fileArrM81825c.length != 0) {
                    Log.m81519i("Cleaner", "use deleter to delete " + Arrays.toString(fileArrM81825c));
                    f74349c.mo81709a(fileArrM81825c);
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private File[] m81825c(File file) {
        File[] fileArrListFiles;
        try {
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory() && !C23700d.m81644a(this.f74353g, file2)) {
                        arrayList.add(file2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return (File[]) arrayList.toArray(new File[arrayList.size()]);
            }
            return null;
        } catch (Throwable th) {
            Log.m81522w("Cleaner", "findDelDirs failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m81828k() {
        IDownloadHandle iDownloadHandle;
        C23810n c23810n = this.f74351e;
        if (c23810n == null || (iDownloadHandle = c23810n.f74765i) == null) {
            return;
        }
        iDownloadHandle.delete();
    }

    /* JADX INFO: renamed from: l */
    private void m81829l() {
        try {
            File[] fileArrListFiles = PathUtils.getDirCache(this.f74350d).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file != null && file.isDirectory() && file.getName().startsWith(".tmp_unz_")) {
                        C23700d.m81638a("tmpunz-o", file, false, (ArrayList<File>) null);
                    }
                }
            }
            File[] fileArrListFiles2 = PathUtils.m81616i(this.f74350d).listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    if (file2 != null && file2.isDirectory() && !C23713a.m81703a(file2)) {
                        C23700d.m81638a("tmpunz", file2, false, (ArrayList<File>) null);
                    }
                }
            }
        } catch (Throwable th) {
            Log.m81522w("Cleaner", "cleanTmpUnz failed", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81823a(C23768a c23768a) {
        synchronized (C23768a.class) {
            try {
                String[] strArr = {"ucwa/wa_upload_new.wa", "shared_prefs/UC_WA_STAT.xml"};
                for (int i = 0; i < 2; i++) {
                    C23700d.m81649c("Cleaner-ab", new File(c23768a.f74350d.getApplicationInfo().dataDir, strArr[i]));
                }
                String[] strArr2 = {"app_cyclone", "app_ucmsdk"};
                for (int i2 = 0; i2 < 2; i2++) {
                    C23700d.m81637a("Cleaner-af", new File(c23768a.f74350d.getApplicationInfo().dataDir, strArr2[i2]));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
