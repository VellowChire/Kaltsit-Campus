package com.smartdigimkt.p1327g;

import android.util.SparseIntArray;
import com.smartdigimkt.p1345j.AbstractC18089c;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.smartdigimkt.g.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C17900z {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f66188m = 0;

    /* JADX INFO: renamed from: a */
    public String f66189a;

    /* JADX INFO: renamed from: b */
    public String f66190b;

    /* JADX INFO: renamed from: c */
    public String f66191c;

    /* JADX INFO: renamed from: d */
    public boolean f66192d;

    /* JADX INFO: renamed from: f */
    public long f66194f;

    /* JADX INFO: renamed from: g */
    public long f66195g;

    /* JADX INFO: renamed from: h */
    public int f66196h;

    /* JADX INFO: renamed from: j */
    public C17876c0 f66198j;

    /* JADX INFO: renamed from: k */
    public ExecutorService f66199k;

    /* JADX INFO: renamed from: l */
    public C17899y f66200l;

    /* JADX INFO: renamed from: e */
    public int f66193e = 2;

    /* JADX INFO: renamed from: i */
    public int f66197i = 1;

    /* JADX INFO: renamed from: a */
    public static void m76867a(C17900z c17900z) throws ProtocolException {
        if (c17900z.f66194f > 0) {
            if (c17900z.f66192d) {
                c17900z.m76868a();
                return;
            }
            String str = c17900z.f66189a;
            c17900z.f66193e = 1;
            c17900z.f66199k.execute(new C17896v(0, str, AbstractC18089c.m77177a(0, c17900z.f66191c), c17900z.f66190b, c17900z.f66195g, 0, 0, 0, c17900z.f66200l, c17900z));
            return;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(c17900z.f66189a).openConnection();
        httpURLConnection.setRequestMethod("HEAD");
        long contentLength = httpURLConnection.getContentLength();
        c17900z.f66194f = contentLength;
        if (contentLength <= 0) {
            c17900z.m76869a(3, "downloadSize <= 0");
            return;
        }
        String headerField = httpURLConnection.getHeaderField("Accept-Ranges");
        if (headerField != null && headerField.equals("bytes")) {
            c17900z.f66192d = true;
            c17900z.m76868a();
        } else {
            c17900z.f66192d = false;
            String str2 = c17900z.f66189a;
            c17900z.f66193e = 1;
            c17900z.f66199k.execute(new C17896v(0, str2, AbstractC18089c.m77177a(0, c17900z.f66191c), c17900z.f66190b, c17900z.f66195g, 0, 0, 0, c17900z.f66200l, c17900z));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76868a() {
        C17900z c17900z = this;
        int i = c17900z.f66196h;
        if (i > 0 && c17900z.f66194f < i) {
            c17900z.f66193e = 1;
        }
        int i2 = c17900z.f66193e;
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            File file = new File(c17900z.f66191c + "_" + i3);
            if (file.exists()) {
                arrayList.add(file);
            }
        }
        m76870a(sparseIntArray, sparseIntArray2, sparseIntArray3, i2, c17900z.f66194f, c17900z.f66191c);
        if (arrayList.size() > 0 && i2 != arrayList.size()) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                File file2 = (File) arrayList.get(i4);
                if (file2.exists()) {
                    file2.delete();
                }
            }
            m76870a(sparseIntArray, sparseIntArray2, sparseIntArray3, i2, c17900z.f66194f, c17900z.f66191c);
        }
        int i5 = 0;
        while (i5 < i2) {
            c17900z.f66199k.execute(new C17896v(i5, c17900z.f66189a, AbstractC18089c.m77177a(i5, c17900z.f66191c), c17900z.f66190b, c17900z.f66195g, sparseIntArray.get(i5), sparseIntArray2.get(i5), sparseIntArray3.get(i5), c17900z.f66200l, this));
            i5++;
            c17900z = this;
            i2 = i2;
            sparseIntArray3 = sparseIntArray3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76870a(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, SparseIntArray sparseIntArray3, int i, long j, String str) {
        long length;
        long length2;
        long jCeil = (long) Math.ceil(j / ((double) i));
        for (int i2 = 0; i2 < i; i2++) {
            File file = new File(AbstractC18089c.m77177a(i2, str));
            file.length();
            if (file.exists()) {
                length = file.length() + (((long) i2) * jCeil);
                length2 = file.length();
            } else if (!file.createNewFile()) {
                m76869a(3, "create part File failed.");
                return;
            } else {
                length = ((long) i2) * jCeil;
                length2 = 0;
            }
            long jMin = Math.min(((((long) i2) * jCeil) + jCeil) - 1, j - 1);
            long jMin2 = Math.min(length, jMin);
            long jMin3 = Math.min(length2, jCeil - 1);
            sparseIntArray.put(i2, (int) jMin2);
            sparseIntArray2.put(i2, (int) jMin);
            sparseIntArray3.put(i2, (int) jMin3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76869a(int i, String str) {
        C17876c0 c17876c0 = this.f66198j;
        if (c17876c0 != null) {
            c17876c0.m76843a(7);
            this.f66198j.m76844a(i, str);
        }
    }
}
