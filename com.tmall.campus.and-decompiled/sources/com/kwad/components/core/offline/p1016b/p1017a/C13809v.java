package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import com.kwad.components.offline.api.core.api.IZipper;
import com.kwad.sdk.utils.C15614cg;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.v */
/* JADX INFO: loaded from: classes5.dex */
final class C13809v implements IZipper {
    @Override // com.kwad.components.offline.api.core.api.IZipper
    public final boolean unZip(Context context, InputStream inputStream, String str) {
        return C15614cg.unZip(context, inputStream, str);
    }

    @Override // com.kwad.components.offline.api.core.api.IZipper
    public final void zipFile(File file) {
        C15614cg.zipFile(file);
    }

    @Override // com.kwad.components.offline.api.core.api.IZipper
    public final boolean zip(File file, File file2) {
        return C15614cg.zip(file, file2);
    }
}
