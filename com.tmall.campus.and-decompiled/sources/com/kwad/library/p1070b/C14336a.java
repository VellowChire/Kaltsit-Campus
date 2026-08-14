package com.kwad.library.p1070b;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import com.kwad.library.p1070b.p1071a.C14337a;
import com.kwad.library.p1070b.p1071a.C14338b;
import com.kwad.library.p1070b.p1072b.C14340b;
import com.kwad.library.solder.lib.C14376h;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.sdk.utils.C15637y;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: com.kwad.library.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14336a extends C14376h {
    private C14338b aDG;
    private Resources aDH;

    public C14336a(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: DG */
    public final C14338b m66074DG() {
        return this.aDG;
    }

    public final Resources getResources() {
        return this.aDH;
    }

    @Override // com.kwad.library.solder.lib.C14376h, com.kwad.library.solder.lib.C14375g, com.kwad.library.solder.lib.p1075a.AbstractC14351a
    /* JADX INFO: renamed from: l */
    public final void mo66075l(Context context, String str) throws PluginError.LoadError {
        super.mo66075l(context, str);
        File file = new File(str);
        try {
            File fileM66073d = m66073d(file);
            try {
                if (Build.VERSION.SDK_INT >= 34 && context != null && context.getApplicationInfo().targetSdkVersion >= 34) {
                    file.setReadOnly();
                    fileM66073d.setReadOnly();
                }
            } catch (Throwable unused) {
            }
            this.aDG = m66072a(fileM66073d, file);
            try {
                this.aDH = C14340b.m66077a(context, context.getResources(), str);
                Objects.toString(this.aDG);
                Objects.toString(this.aDH);
            } catch (Exception e) {
                Log.getStackTraceString(e);
                throw new PluginError.LoadError(e, 4006);
            }
        } catch (IOException e2) {
            throw new PluginError.LoadError(e2, 4002);
        }
    }

    /* JADX INFO: renamed from: d */
    private File m66073d(File file) throws IOException {
        File file2 = new File(file.getParentFile(), this.aEj.m66233En());
        C15637y.m71462aa(file2);
        return file2;
    }

    /* JADX INFO: renamed from: a */
    private C14338b m66072a(File file, File file2) {
        C14337a c14337a = new C14337a((BaseDexClassLoader) C14336a.class.getClassLoader());
        String absolutePath = file2.getAbsolutePath();
        String absolutePath2 = this.aEE.getAbsolutePath();
        C14363b c14363b = this.aEK;
        return new C14338b(c14337a, absolutePath, file, absolutePath2, c14363b.aFz, c14363b.aFy);
    }
}
