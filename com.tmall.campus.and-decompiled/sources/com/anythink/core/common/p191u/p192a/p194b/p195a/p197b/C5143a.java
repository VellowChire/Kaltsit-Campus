package com.anythink.core.common.p191u.p192a.p194b.p195a.p197b;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4850a;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p157m.p162d.C4889a;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.varbto.utils.anr.AnrHandler;
import com.varbto.utils.api.MediationUtilsManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5143a {

    /* JADX INFO: renamed from: e */
    private static final String f17310e = "ANRReportPrefs";

    /* JADX INFO: renamed from: f */
    private static final String f17311f = "last_anr_report_date";

    /* JADX INFO: renamed from: g */
    private static final String f17312g = "anr_report_count";

    /* JADX INFO: renamed from: d */
    private List<File> f17316d;

    /* JADX INFO: renamed from: b */
    private final String f17314b = C5143a.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private List<String> f17315c = new ArrayList();

    /* JADX INFO: renamed from: h */
    private AbstractC4898f.a f17317h = new AbstractC4898f.a() { // from class: com.anythink.core.common.u.a.b.a.b.a.1
        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11756a(Throwable th) {
        }

        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11755a(Object obj) {
            try {
                if (C5143a.this.f17316d == null || C5143a.this.f17316d.isEmpty() || C5143a.this.f17316d.get(0) == null) {
                    return;
                }
                MediationUtilsManager.getInstance(C5143a.this.f17313a).markAnrFileSent(((File) C5143a.this.f17316d.get(0)).getName(), 1);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: i */
    private InterfaceC4915s f17318i = new InterfaceC4915s() { // from class: com.anythink.core.common.u.a.b.a.b.a.2
        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadCanceled(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadError(int i, String str, AdError adError) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadStart(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadFinish(int i, Object obj) {
            try {
                if (C5143a.this.f17316d == null || C5143a.this.f17316d.isEmpty() || C5143a.this.f17316d.get(0) == null) {
                    return;
                }
                MediationUtilsManager.getInstance(C5143a.this.f17313a).markAnrFileSent(((File) C5143a.this.f17316d.get(0)).getName(), 1);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: a */
    private Context f17313a = C4569s.m8182b().m8317g();

    /* JADX INFO: renamed from: a */
    public final void m13984a() {
        long jCurrentTimeMillis;
        if (C4569s.m8182b().m8277a()) {
            try {
                AnrHandler anrHandler = MediationUtilsManager.getInstance(this.f17313a).getAnrHandler();
                if (anrHandler == null) {
                    return;
                }
                List<File> anrFileList = anrHandler.getAnrFileList("1");
                this.f17316d = anrFileList;
                if (anrFileList != null && !anrFileList.isEmpty()) {
                    File file = this.f17316d.get(0);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        String strM13981a = m13981a(file);
                        String name = file.getName();
                        try {
                            if (!TextUtils.isEmpty(name)) {
                                jCurrentTimeMillis = Long.parseLong(name);
                            }
                        } catch (Throwable unused) {
                        }
                        this.f17315c.add(strM13981a);
                    } catch (Throwable unused2) {
                    }
                }
                return;
            } catch (Throwable unused3) {
                jCurrentTimeMillis = 0;
            }
            long j = jCurrentTimeMillis;
            C5263b c5263bM15374b = C5265d.m15352a(this.f17313a).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                if (c5263bM15374b.m15218aL() == 2) {
                    C4889a c4889a = new C4889a(this.f17315c, j);
                    c4889a.m11760a(1, c5263bM15374b.m15284w());
                    c4889a.m11761a(this.f17317h);
                    return;
                }
                new C4850a(this.f17313a, c5263bM15374b.m15285x(), this.f17315c, j).mo7194a(0, this.f17318i);
                return;
            }
            new C4850a(this.f17313a, 0, this.f17315c, j).mo7194a(0, this.f17318i);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m13981a(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charset.forName("UTF-8")));
        try {
            char[] cArr = new char[8192];
            while (true) {
                int i = bufferedReader.read(cArr);
                if (i != -1) {
                    sb.append(cArr, 0, i);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
