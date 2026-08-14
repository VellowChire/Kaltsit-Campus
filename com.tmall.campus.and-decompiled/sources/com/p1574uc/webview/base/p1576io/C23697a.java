package com.p1574uc.webview.base.p1576io;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23687a;
import com.p1574uc.webview.base.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.uc.webview.base.io.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23697a {

    /* JADX INFO: renamed from: d */
    private static final String f74086d = "a";

    /* JADX INFO: renamed from: a */
    public final File f74087a;

    /* JADX INFO: renamed from: b */
    public final a f74088b;

    /* JADX INFO: renamed from: e */
    private final long f74090e;

    /* JADX INFO: renamed from: f */
    private final C23698b f74091f;

    /* JADX INFO: renamed from: g */
    private c f74092g = null;

    /* JADX INFO: renamed from: c */
    public d f74089c = null;

    /* JADX INFO: renamed from: com.uc.webview.base.io.a$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo81623a(String str);

        /* JADX INFO: renamed from: b */
        String mo81624b(String str);
    }

    /* JADX INFO: renamed from: com.uc.webview.base.io.a$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b implements a {
        @Override // com.p1574uc.webview.base.p1576io.C23697a.a
        /* JADX INFO: renamed from: a */
        public final String mo81623a(String str) {
            return C23687a.c.m81536a(str);
        }

        @Override // com.p1574uc.webview.base.p1576io.C23697a.a
        /* JADX INFO: renamed from: b */
        public final String mo81624b(String str) {
            return C23687a.c.m81538b(str);
        }
    }

    public C23697a(File file, long j, a aVar) {
        this.f74087a = file;
        this.f74090e = j;
        C23698b c23698b = new C23698b(file, true);
        this.f74091f = c23698b;
        this.f74088b = aVar;
        c23698b.m81628a();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81619a() {
        try {
            if (!this.f74087a.exists()) {
                return false;
            }
            long length = this.f74087a.length();
            if (length > 0) {
                return length <= this.f74090e;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m81620b() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("path=");
            sb.append(this.f74087a.getAbsolutePath());
            sb.append(", exists=");
            sb.append(this.f74087a.exists());
            if (this.f74087a.exists()) {
                sb.append(", length=");
                sb.append(this.f74087a.length());
            }
            if (this.f74090e != LongCompanionObject.MAX_VALUE) {
                sb.append(", maxSize=");
                sb.append(this.f74090e);
            }
            return sb.toString();
        } catch (Throwable th) {
            return th.toString();
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m81621c() throws Exception {
        if (this.f74092g == null) {
            this.f74092g = new c(this.f74087a);
        }
        String strM81625a = this.f74092g.m81625a();
        a aVar = this.f74088b;
        return (aVar == null || strM81625a == null) ? strM81625a : aVar.mo81624b(strM81625a);
    }

    /* JADX INFO: renamed from: d */
    public final void m81622d() {
        c cVar = this.f74092g;
        if (cVar != null) {
            C23700d.m81636a(cVar.f74094b);
            C23700d.m81636a(cVar.f74093a);
            this.f74092g = null;
        }
        d dVar = this.f74089c;
        if (dVar != null) {
            C23700d.m81636a(dVar.f74097b);
            C23700d.m81636a(dVar.f74096a);
            this.f74089c = null;
        }
        C23698b c23698b = this.f74091f;
        if (c23698b != null) {
            c23698b.m81629b();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.io.a$c */
    /* JADX INFO: compiled from: U4Source */
    public class c {

        /* JADX INFO: renamed from: a */
        final InputStream f74093a;

        /* JADX INFO: renamed from: b */
        final BufferedReader f74094b;

        public c(File file) throws Exception {
            FileInputStream fileInputStream = new FileInputStream(file);
            this.f74093a = fileInputStream;
            this.f74094b = new BufferedReader(new InputStreamReader(fileInputStream), 1024);
        }

        /* JADX INFO: renamed from: a */
        public final String m81625a() {
            try {
                return this.f74094b.readLine();
            } catch (Throwable th) {
                Log.m81522w(C23697a.f74086d, "readLine failed", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.io.a$d */
    /* JADX INFO: compiled from: U4Source */
    public class d {

        /* JADX INFO: renamed from: a */
        final OutputStream f74096a;

        /* JADX INFO: renamed from: b */
        final BufferedWriter f74097b;

        /* JADX INFO: renamed from: d */
        private long f74099d;

        public d(File file, boolean z) throws Exception {
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            this.f74096a = fileOutputStream;
            this.f74097b = new BufferedWriter(new OutputStreamWriter(fileOutputStream), 1024);
            try {
                this.f74099d = file.length();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m81626a(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                this.f74097b.write(str);
                this.f74097b.newLine();
                long length = this.f74099d + ((long) str.length());
                this.f74099d = length;
                if (length < C23697a.this.f74090e) {
                    return true;
                }
                Log.m81521w(C23697a.f74086d, "write file reach max limit, length:" + this.f74099d);
                return false;
            } catch (Throwable th) {
                Log.m81522w(C23697a.f74086d, "writeLine failed", th);
                return false;
            }
        }
    }
}
