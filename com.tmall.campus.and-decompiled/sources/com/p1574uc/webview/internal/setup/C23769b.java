package com.p1574uc.webview.internal.setup;

import android.content.Context;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23769b {

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.b$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo81834a(C23808l c23808l, UCKnownException uCKnownException);

        /* JADX INFO: renamed from: a */
        boolean mo81835a();

        /* JADX INFO: renamed from: b */
        String mo81836b();

        /* JADX INFO: renamed from: c */
        String mo81837c();
    }

    /* JADX INFO: renamed from: a */
    public static a m81832a(Context context) {
        C23805i c23805iM82126a;
        b bVarM81840d = b.m81840d();
        return (bVarM81840d == null && (c23805iM82126a = C23805i.m82126a(context)) != null && c23805iM82126a.f74678a) ? b.m81838a(c23805iM82126a.m82193w(), c23805iM82126a.m82191u(), c23805iM82126a.f74680c) : bVarM81840d;
    }

    /* JADX INFO: renamed from: a */
    public static void m81833a(int i) {
        Log.m81521w("CoreSwitcher", "clearSwitchedCore ");
        C23805i.m82130c(EnvInfo.getContext());
        GlobalSettings.set(99, 4 == i);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.b$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b implements a {

        /* JADX INFO: renamed from: a */
        public static final String f74355a = "local-core#compress";

        /* JADX INFO: renamed from: b */
        public static final String f74356b = "local-core#compress-reuse";

        /* JADX INFO: renamed from: c */
        public static final String f74357c = "local-core#replace";

        /* JADX INFO: renamed from: d */
        private static final String f74358d = "/data/local/tmp/u4_local.so";

        /* JADX INFO: renamed from: e */
        private final boolean f74359e;

        /* JADX INFO: renamed from: f */
        private final String f74360f;

        /* JADX INFO: renamed from: g */
        private final String f74361g;

        /* JADX INFO: renamed from: d */
        public static b m81840d() {
            try {
                if (m81839a(new File(f74358d))) {
                    return new b(f74355a, false);
                }
                return null;
            } catch (Throwable th) {
                Log.rInfo("local-core", "create failed", th);
                return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        
            if (com.p1574uc.webview.internal.setup.C23769b.b.f74358d.equals(r2 != null ? r2.getPath() : null) != false) goto L12;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static b m81838a(File file, File file2, boolean z) {
            if (!z) {
                try {
                } catch (Throwable th) {
                    Log.rInfo("local-core", "create failed", th);
                }
            }
            return new b(z ? f74357c : f74356b, !PathUtils.getFileCoreDex(file2).exists());
            return null;
        }

        private b(String str, boolean z) {
            this.f74360f = str;
            this.f74359e = z;
            this.f74361g = f74355a.equals(str) ? f74358d : null;
        }

        @Override // com.p1574uc.webview.internal.setup.C23769b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo81835a() {
            return this.f74359e;
        }

        @Override // com.p1574uc.webview.internal.setup.C23769b.a
        /* JADX INFO: renamed from: b */
        public final String mo81836b() {
            return this.f74360f;
        }

        @Override // com.p1574uc.webview.internal.setup.C23769b.a
        /* JADX INFO: renamed from: c */
        public final String mo81837c() {
            return this.f74361g;
        }

        @Override // com.p1574uc.webview.internal.setup.C23769b.a
        /* JADX INFO: renamed from: a */
        public final void mo81834a(C23808l c23808l, UCKnownException uCKnownException) {
            FileOutputStream fileOutputStream;
            StringBuilder sb = new StringBuilder("using ");
            sb.append(this.f74360f);
            sb.append(", {\n");
            sb.append(c23808l != null ? c23808l.toString() : "null");
            sb.append("\n}");
            String string = sb.toString();
            if (uCKnownException != null) {
                string = "failed ".concat(String.valueOf(string));
            }
            Log.rInfo("local-core", string, uCKnownException);
            String str = f74358d;
            String str2 = "clear [" + str + "] ";
            try {
                File file = new File(str);
                if (m81839a(file)) {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(1);
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        fileOutputStream = null;
                    }
                    C23700d.m81636a(fileOutputStream);
                    Log.rInfo("local-core", str2 + "len:" + file.length(), null);
                }
            } catch (Throwable th) {
                Log.rInfo("local-core", str2 + "execption", th);
            }
        }

        /* JADX INFO: renamed from: a */
        private static boolean m81839a(File file) {
            return file.exists() && file.length() > 1 && file.canRead();
        }
    }
}
