package com.byazt.p361fa;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import com.byazt.p401gx.C8082a;
import com.byazt.p401gx.C8090w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8827r;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p809zf.C11065a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.fa.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 764, 73})
public class C7741i {

    /* JADX INFO: renamed from: vf */
    public Context f33006vf;

    public C7741i(Context context) {
        this.f33006vf = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: vf */
    public void m33839vf(final C7739dt c7739dt, final InterfaceC7742mj interfaceC7742mj) {
        if (c7739dt == null || TextUtils.isEmpty(c7739dt.m33830vf())) {
            m33836vf(interfaceC7742mj, c7739dt, 1001, "Invalid zip config");
            return;
        }
        if (this.f33006vf == null) {
            m33836vf(interfaceC7742mj, c7739dt, 1002, "Context is null");
            return;
        }
        String strM33830vf = c7739dt.m33830vf();
        final String strM33881t = C7746y.m33877vf().m33881t(strM33830vf);
        if (TextUtils.isEmpty(strM33881t)) {
            m33836vf(interfaceC7742mj, c7739dt, 1003, "Invalid cache path");
            return;
        }
        if (!m33838vf(this.f33006vf)) {
            m33836vf(interfaceC7742mj, c7739dt, 1004, "Insufficient disk space");
            return;
        }
        try {
            File file = new File(C9151a.m42943a(this.f33006vf), "tt_lottie_temp");
            if (!file.exists()) {
                file.mkdirs();
            }
            final String strM41168a = C8832w.m41168a(strM33830vf);
            final File file2 = new File(file, strM41168a);
            C8082a.m36260vf(strM33830vf, file, strM41168a, new C8082a.vf() { // from class: com.byazt.fa.i.1
                @Override // com.byazt.p401gx.C8082a.vf
                /* JADX INFO: renamed from: vf */
                public void mo33840vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    C7741i.this.m33831vf(c7739dt, file2, strM33881t, strM41168a, interfaceC7742mj);
                }

                @Override // com.byazt.p401gx.C8082a.vf
                /* JADX INFO: renamed from: vf */
                public void mo33841vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    C7741i.this.m33836vf(interfaceC7742mj, c7739dt, 1005, iOException != null ? iOException.getMessage() : "Unknown error");
                    C7741i.this.m33837vf(file2);
                }
            });
        } catch (Exception e) {
            C8090w.m36333vf("Download zip failed: " + e.getMessage(), e);
            m33836vf(interfaceC7742mj, c7739dt, 1005, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33831vf(C7739dt c7739dt, File file, String str, String str2, InterfaceC7742mj interfaceC7742mj) {
        try {
            if (!file.exists()) {
                m33836vf(interfaceC7742mj, c7739dt, 1006, "Downloaded file not found");
                return;
            }
            if (!TextUtils.isEmpty(c7739dt.m33828a()) && !TextUtils.equals(C8832w.m41169vf(file), c7739dt.m33828a())) {
                m33837vf(file);
                m33836vf(interfaceC7742mj, c7739dt, 1007, "MD5 verification failed");
                return;
            }
            File file2 = new File(str);
            if (file2.exists()) {
                C8834y.m41185t(file2);
            }
            if (!file2.exists()) {
                file2.mkdirs();
            }
            C8827r.m41145vf(file.getAbsolutePath(), file2.getAbsolutePath());
            C7746y.m33877vf().m33884vf(c7739dt.m33830vf());
            m33837vf(file);
            m33835vf(interfaceC7742mj, c7739dt);
        } catch (Exception e) {
            C8090w.m36333vf("Handle download success failed: " + e.getMessage(), e);
            m33837vf(file);
            m33836vf(interfaceC7742mj, c7739dt, 1008, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33837vf(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m33838vf(Context context) {
        try {
            File fileM42943a = C9151a.m42943a(context);
            if (fileM42943a == null) {
                return false;
            }
            StatFs statFs = new StatFs(fileM42943a.getPath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() >= 10485760;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return true;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33835vf(InterfaceC7742mj interfaceC7742mj, C7739dt c7739dt) {
        if (interfaceC7742mj != null) {
            interfaceC7742mj.mo33842vf(c7739dt);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33836vf(InterfaceC7742mj interfaceC7742mj, C7739dt c7739dt, int i, String str) {
        if (interfaceC7742mj != null) {
            interfaceC7742mj.mo33843vf(c7739dt, i, str);
        }
    }
}
