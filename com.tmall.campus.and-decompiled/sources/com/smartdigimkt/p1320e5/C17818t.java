package com.smartdigimkt.p1320e5;

import android.content.Context;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1326f4.C17869a;
import com.smartdigimkt.p1326f4.C17870b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19237b0;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.e5.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C17818t extends AbstractC17622c {
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        if (c17620a.f65330k) {
            return true;
        }
        C19111d.m78055c().m78060e();
        Context context = c17620a.f65320a;
        String strM78229i = C19229g.m78213f().m78229i();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(AbstractC19244h.m78260a(context));
        stringBuffer.append("&");
        stringBuffer.append(AbstractC19244h.m78294q());
        stringBuffer.append("&");
        stringBuffer.append(strM78229i);
        stringBuffer.append("&");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("&");
        stringBuffer.append(new Random().nextInt(10000));
        c17620a.f65326g = AbstractC19245i.m78314b(stringBuffer.toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17724a c17724a = c17620a.f65328i;
        if (c17724a != null) {
            c17724a.f65611b = jCurrentTimeMillis;
        }
        String str = c17620a.f65324e;
        C19185e c19185eM78071a = C19120m.m78070a().m78071a(str);
        C18238a c18238aM78243a = AbstractC19237b0.m78243a(c17620a);
        AbstractC19237b0.m78244a(c18238aM78243a, c19185eM78071a);
        c17620a.f65338s = c18238aM78243a;
        C17869a c17869a = new C17869a(str);
        c17869a.f66078b = c19185eM78071a;
        c17869a.f66079c = new C17816r(this, c17620a, c19185eM78071a, c18238aM78243a);
        C19202e.m78157a().m78165c(new RunnableC17817s(new C17870b(c17869a)));
        return false;
    }
}
