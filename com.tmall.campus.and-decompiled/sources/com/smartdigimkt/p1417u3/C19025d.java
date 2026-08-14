package com.smartdigimkt.p1417u3;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1368m4.C18259q;
import com.smartdigimkt.p1380o4.C18418f;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.u3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19025d extends AbstractC19036o {

    /* JADX INFO: renamed from: e */
    public static volatile C19025d f70179e;

    public C19025d(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static C19025d m77907a(Context context) {
        if (f70179e == null) {
            synchronized (C19025d.class) {
                try {
                    if (f70179e == null) {
                        f70179e = new C19025d(context);
                    }
                } finally {
                }
            }
        }
        return f70179e;
    }

    /* JADX INFO: renamed from: b */
    public static void m77908b(int i, C18238a c18238a) {
        if (i == 4) {
            c18238a.f67715f = 1;
        } else if (i == 6 && c18238a.f67715f != 1) {
            c18238a.f67713e = 1;
        }
        C19023b.m77905a().getClass();
        if (c18238a == null || TextUtils.isEmpty(c18238a.f67705a) || TextUtils.isEmpty(null)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 4) {
            if (i != 6) {
                return;
            }
            c18238a.f67722i0 = jCurrentTimeMillis;
        } else {
            try {
                String str = c18238a.f67709c;
                if (!TextUtils.isEmpty(str)) {
                    str.equals("0");
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            c18238a.f67720h0 = jCurrentTimeMillis;
        }
    }

    @Override // com.smartdigimkt.p1417u3.AbstractC19036o
    /* JADX INFO: renamed from: a */
    public final void mo77910a(ArrayList arrayList) {
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null) {
            int i = c19181aM78058a.f70631B;
            if (i == 1) {
                C18418f c18418f = new C18418f(arrayList);
                String str = c19181aM78058a.f70634E;
                c18418f.f68116a = 1;
                c18418f.f68117b = str;
                c18418f.m77402a((InterfaceC18415c) null);
                return;
            }
            if (i != 2) {
                new C18259q(i, arrayList).mo76528a(0, (InterfaceC18021b) null);
                return;
            }
            new C18259q(i, arrayList).mo76528a(0, (InterfaceC18021b) null);
            C18418f c18418f2 = new C18418f(arrayList);
            String str2 = c19181aM78058a.f70634E;
            c18418f2.f68116a = 2;
            c18418f2.f68117b = str2;
            c18418f2.m77402a((InterfaceC18415c) null);
            return;
        }
        new C18259q(0, arrayList).mo76528a(0, (InterfaceC18021b) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m77909a(int i, C18238a c18238a) {
        if (c18238a != null && c18238a.f67693O == 66) {
            synchronized (c18238a) {
                m77908b(i, c18238a);
            }
            Handler handler = this.f70215b;
            if (handler != null) {
                handler.post(new RunnableC19024c(this, i, c18238a));
            }
        }
    }
}
