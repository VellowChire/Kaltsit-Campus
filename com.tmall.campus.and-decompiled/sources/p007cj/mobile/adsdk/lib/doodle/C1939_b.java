package p007cj.mobile.adsdk.lib.doodle;

import com.anythink.china.p097a.C4422c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p007cj.mobile._b0;
import p007cj.mobile._bn;
import p007cj.mobile._fq;
import p007cj.mobile._ov;
import p007cj.mobile.adsdk.lib.doodle.C1941_d;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._b */
/* JADX INFO: loaded from: classes.dex */
public final class C1939_b {

    /* JADX INFO: renamed from: _a */
    public static final C1938_a f2511_a;

    static {
        String str = _bn.f395_a;
        f2511_a = new C1938_a(4096, C4422c.f10184C, "/doodle/source/");
    }

    /* JADX INFO: renamed from: _a */
    public static File m1172_a(InputStream inputStream, _b0 _b0Var, boolean z) throws Throwable {
        File file;
        C1938_a c1938_a = f2511_a;
        File file2 = new File(c1938_a.m1170_c(_b0Var));
        if (file2.exists()) {
            return file2;
        }
        try {
            file = new File(file2.getParent(), file2.getName() + ".tmp");
            try {
                if (_ov.m1070_a(inputStream, file)) {
                    if (!z) {
                        if (z) {
                            _ov.m1069_a(file);
                        }
                        return file;
                    }
                    if (!file.renameTo(file2)) {
                        if (file2.exists()) {
                        }
                    }
                    c1938_a.m1165_a(_b0Var, file2, false);
                    if (z) {
                        _ov.m1069_a(file);
                    }
                    return file2;
                }
                throw new IOException("Download failed");
            } catch (Throwable th) {
                th = th;
                if (z) {
                    _ov.m1069_a(file);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            file = null;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static File m1173_a(final String str) {
        final _b0 _b0Var = new _b0(str);
        FutureTask futureTask = new FutureTask(new Callable() { // from class: cj.mobile.adsdk.lib.doodle._b$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1939_b.m1174_a(str, _b0Var);
            }
        });
        C1941_d._b _bVar = C1941_d.f2523_c;
        synchronized (_bVar) {
            try {
                C1942_e c1942_e = new C1942_e(_bVar, futureTask, true, _b0Var);
                HashSet hashSet = C1941_d._b.f2531_a;
                if (hashSet.contains(_b0Var)) {
                    HashMap map = C1941_d._b.f2532_b;
                    LinkedList linkedList = (LinkedList) map.get(_b0Var);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        map.put(_b0Var, linkedList);
                    }
                    linkedList.offer(c1942_e);
                } else {
                    hashSet.add(_b0Var);
                    C1941_d.f2522_b.execute(c1942_e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return (File) futureTask.get();
        } catch (Throwable th2) {
            _fq.m687_a("Doodle", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static InputStream m1175_a(int i, String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            return httpURLConnection.getInputStream();
        }
        if (responseCode < 300 || responseCode >= 400) {
            throw new IOException("Request failed, status code:" + responseCode);
        }
        if (i > 5) {
            httpURLConnection.disconnect();
            throw new IOException("Redirect too much");
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        httpURLConnection.disconnect();
        if (headerField == null || headerField.isEmpty()) {
            throw new IOException("Empty redirect url");
        }
        if (str.equals(headerField)) {
            throw new IOException("Redirect loop");
        }
        return m1175_a(i + 1, headerField);
    }

    /* JADX INFO: renamed from: _a */
    public static File m1174_a(String str, _b0 _b0Var) {
        String str2 = _bn.f395_a;
        return m1172_a(m1175_a(1, str), _b0Var, true);
    }
}
