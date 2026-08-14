package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.ext.C14371c;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.InterfaceC14352b;
import com.kwad.library.solder.lib.p1078d.C14366b;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15637y;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.c */
/* JADX INFO: loaded from: classes5.dex */
final class C14361c implements InterfaceC14352b {
    private final File aEh;
    private final File aEi;
    private final C14371c aEj;
    private final Context mContext;

    public C14361c(Context context, C14371c c14371c) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.aEj = c14371c;
        this.aEh = applicationContext.getDir(c14371c.m66232Em(), 0);
        this.aEi = applicationContext.getCacheDir();
    }

    /* JADX INFO: renamed from: i */
    private boolean m66197i(String str, String str2, boolean z) {
        if (!C15637y.m71474hH(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.equals(str2, C15559an.getFileMD5Digest(str))) {
            return true;
        }
        delete(str);
        return false;
    }

    private static void delete(String str) {
        C15637y.delete(str);
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: cw */
    public final void mo66153cw(String str) {
        File file = new File(mo66154cx(str));
        if (file.exists()) {
            C15637y.m71451V(file);
        }
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: G */
    public final void mo66149G(String str, String str2) {
        File file = new File(m66195H(str, str2));
        if (file.exists()) {
            C15637y.m71451V(file);
        }
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: DI */
    public final void mo66148DI() throws IOException {
        if (this.aEh.getFreeSpace() < 10000000) {
            throw new IOException("No enough capacity.");
        }
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: e */
    public final File mo66155e(String str, boolean z) {
        String md5;
        if (str == null || (md5 = C14366b.getMD5(str)) == null) {
            return null;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(md5);
            if (this.aEj.m66236Eq() != null) {
                sb.append(this.aEj.m66236Eq());
            }
            File file = new File(this.aEi, sb.toString());
            if (file.exists() || file.createNewFile()) {
                return file;
            }
            return null;
        }
        return File.createTempFile(md5 + System.currentTimeMillis(), this.aEj.m66236Eq(), this.aEi);
    }

    /* JADX INFO: renamed from: DJ */
    private String m66194DJ() {
        return this.aEh.getAbsolutePath();
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: cx */
    public final String mo66154cx(@NonNull String str) {
        return m66194DJ() + File.separator + str;
    }

    /* JADX INFO: renamed from: H */
    private String m66195H(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m66194DJ());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: I */
    public final String mo66150I(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m66194DJ());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(this.aEj.m66237Er());
        return sb.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private String m66196a(AbstractC14351a abstractC14351a) {
        return mo66150I(abstractC14351a.getId(), abstractC14351a.getVersion());
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: a */
    public final boolean mo66151a(String str, String str2, String str3) {
        if (this.aEj.m66238Es()) {
            return false;
        }
        return m66197i(mo66150I(str, str2), str3, true);
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14352b
    /* JADX INFO: renamed from: b */
    public final String mo66152b(AbstractC14351a abstractC14351a) throws PluginError.InstallError {
        String strM66196a = m66196a(abstractC14351a);
        if (TextUtils.isEmpty(strM66196a)) {
            throw new PluginError.InstallError("Can not get install path.", PluginError.ERROR_INS_INSTALL_PATH);
        }
        abstractC14351a.getId();
        File file = new File(strM66196a);
        if (file.exists() && !this.aEj.m66238Es() && m66197i(file.getAbsolutePath(), abstractC14351a.m66142DW(), true)) {
            return strM66196a;
        }
        String strM66141DV = abstractC14351a.m66141DV();
        abstractC14351a.getId();
        File file2 = new File(strM66141DV);
        if (!file2.exists()) {
            throw new PluginError.InstallError("Plugin file not exist.", 3001);
        }
        abstractC14351a.getId();
        if (!m66197i(strM66141DV, abstractC14351a.m66142DW(), true)) {
            abstractC14351a.m66142DW();
            throw new PluginError.InstallError("check plugin md5 fail:" + abstractC14351a.m66142DW() + TextNode.PADDING_TEXT + strM66141DV, 3003);
        }
        if (file2.renameTo(file)) {
            abstractC14351a.getId();
            return strM66196a;
        }
        try {
            mo66148DI();
            try {
                C15637y.m71471h(file2, file);
                C15637y.m71451V(file2);
                return strM66196a;
            } catch (Throwable th) {
                C14350a.m66139e("PluginInstallerImpl", th);
                throw new PluginError.InstallError(th, 3004);
            }
        } catch (Throwable th2) {
            C14350a.m66139e("PluginInstallerImpl", th2);
            throw new PluginError.InstallError(th2, 3005);
        }
    }
}
