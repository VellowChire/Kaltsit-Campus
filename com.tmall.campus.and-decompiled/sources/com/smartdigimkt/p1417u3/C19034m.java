package com.smartdigimkt.p1417u3;

import android.content.Context;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1368m4.C18246d;
import com.smartdigimkt.p1380o4.C18413a;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.u3.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C19034m extends AbstractC19036o {

    /* JADX INFO: renamed from: e */
    public static volatile C19034m f70212e;

    public C19034m(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.p1417u3.AbstractC19036o
    /* JADX INFO: renamed from: a */
    public final void mo77910a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C18240c) it.next()).m77296a().toString());
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a == null) {
            C18246d c18246d = new C18246d(0, arrayList2);
            c18246d.f67807j = true;
            c18246d.mo76528a(0, (InterfaceC18021b) null);
            return;
        }
        int i = c19181aM78058a.f70631B;
        if (i != 1) {
            C18246d c18246d2 = new C18246d(i, arrayList2);
            c18246d2.f67807j = true;
            c18246d2.mo76528a(0, (InterfaceC18021b) null);
        } else {
            C18413a c18413a = new C18413a(arrayList2);
            String str = c19181aM78058a.f70634E;
            c18413a.f68116a = 1;
            c18413a.f68117b = str;
            c18413a.f68113e = true;
            c18413a.m77402a((InterfaceC18415c) null);
        }
    }
}
