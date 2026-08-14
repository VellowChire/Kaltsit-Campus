package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.p1574uc.webview.internal.C23765d;
import com.p1574uc.webview.internal.setup.component.InterfaceC23775e;
import com.p1574uc.webview.stat.C23832a;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.r */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23788r {

    /* JADX INFO: renamed from: c */
    private static final long f74538c = System.currentTimeMillis() / 1000;

    /* JADX INFO: renamed from: e */
    private static final boolean f74539e;

    /* JADX INFO: renamed from: a */
    String f74540a;

    /* JADX INFO: renamed from: b */
    int f74541b;

    /* JADX INFO: renamed from: d */
    private final int f74542d;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.r$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: d */
        final String[] f74543d = new String[6];

        /* JADX INFO: renamed from: a */
        public final void m82009a(long j) {
            this.f74543d[0] = Long.toString(j);
        }

        /* JADX INFO: renamed from: b */
        public final void m82011b(long j) {
            this.f74543d[1] = Long.toString(j);
        }

        /* JADX INFO: renamed from: c */
        public final void m82012c(long j) {
            this.f74543d[2] = Long.toString(j);
        }

        /* JADX INFO: renamed from: d */
        public final void m82013d(long j) {
            this.f74543d[3] = Long.toString(j);
        }

        /* JADX INFO: renamed from: e */
        public final void m82014e(long j) {
            this.f74543d[4] = Long.toString(j);
        }

        /* JADX INFO: renamed from: b */
        public final void m82010b() {
            this.f74543d[5] = Long.toString(1L);
        }
    }

    static {
        f74539e = C23765d.m81793a("debug.uc.patch.stats", 0) == 1;
    }

    public C23788r(String str, int i, int i2) {
        this.f74540a = str;
        this.f74541b = i;
        this.f74542d = i2;
    }

    /* JADX INFO: renamed from: a */
    public void mo82008a(int i, a aVar) {
        if (InterfaceC23775e.b.m81906a(i)) {
            StringBuilder sb = new StringBuilder();
            sb.append("id~");
            sb.append(this.f74541b);
            sb.append("^sid~");
            sb.append(f74538c);
            sb.append("^ev~");
            sb.append(i);
            sb.append("^et~");
            sb.append(((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400);
            sb.append("^tc~");
            sb.append(this.f74542d);
            if (aVar != null) {
                int i2 = 0;
                while (true) {
                    String[] strArr = aVar.f74543d;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    String str = strArr[i2];
                    if (!TextUtils.isEmpty(str)) {
                        sb.append("^");
                        sb.append((char) (i2 + 97));
                        sb.append("~");
                        sb.append(str);
                    }
                    i2++;
                }
            }
            C23832a.bj bjVar = new C23832a.bj();
            String string = sb.toString();
            bjVar.f75134b = string;
            if (f74539e) {
                C23778h.m81927b(this.f74540a, "Stats: %s", string);
            }
            bjVar.m82338l();
        }
    }
}
