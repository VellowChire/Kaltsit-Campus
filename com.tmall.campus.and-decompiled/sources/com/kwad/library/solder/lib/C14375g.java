package com.kwad.library.solder.lib;

import android.content.Context;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.g */
/* JADX INFO: loaded from: classes5.dex */
public class C14375g extends AbstractC14351a {
    public C14375g(String str) {
        super(str);
    }

    @Override // com.kwad.library.solder.lib.p1075a.AbstractC14351a
    /* JADX INFO: renamed from: l */
    public void mo66075l(Context context, String str) throws PluginError.LoadError {
        m66268e(new File(str));
    }

    /* JADX INFO: renamed from: e */
    private static void m66268e(File file) throws PluginError.LoadError {
        if (!file.exists()) {
            throw new PluginError.LoadError("Apk file not exist.", 4001);
        }
        if (file.getAbsolutePath().trim().startsWith("/data/")) {
            return;
        }
        file.getAbsolutePath();
    }
}
