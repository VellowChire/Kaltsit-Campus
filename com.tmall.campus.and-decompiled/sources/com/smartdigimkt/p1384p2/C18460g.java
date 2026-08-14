package com.smartdigimkt.p1384p2;

import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18080i;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.p2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18460g implements InterfaceC18463j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18464k f68247a;

    public C18460g(C18464k c18464k) {
        this.f68247a = c18464k;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Override // com.smartdigimkt.p1384p2.InterfaceC18463j
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo76920a(C18073b c18073b) {
        boolean z;
        String str;
        String string = "";
        if (!this.f68247a.f68252b.m77085j()) {
            C18464k c18464k = this.f68247a;
            if (c18464k.f68252b.m77162a((C18080i) c18464k.f68253c.f66605r) == null) {
                z = false;
                str = this.f68247a.f68252b.f67015t0;
            } else {
                z = true;
                str = "";
            }
        }
        System.currentTimeMillis();
        C18464k c18464k2 = this.f68247a;
        long j = c18464k2.f68257g;
        if (c18464k2.f68259i) {
            if (z) {
                C18016a c18016a = c18464k2.f68253c;
                String str2 = c18016a.f66592e;
                C18073b c18073b2 = c18464k2.f68252b;
                String str3 = c18073b2.f67010o0;
                String str4 = c18073b2.f66765a;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f68247a.f68257g;
                String str5 = "" + this.f68247a.f68258h;
                C18073b c18073b3 = this.f68247a.f68252b;
                String str6 = c18073b3.f66777i;
                String str7 = c18073b3.f66780l;
                String[] strArr = c18073b3.f67004i0.f67051d;
                String string2 = strArr != null ? Arrays.toString(strArr) : "";
                C18459f c18459f = this.f68247a.f68256f;
                if (c18459f != null && c18459f.f68243f.size() > 0) {
                    string = this.f68247a.f68256f.f68243f.toString();
                }
                AbstractC19029h.m77919a(c18016a, str2, str3, str4, "1", jCurrentTimeMillis, "", str5, str6, str7, string2, string);
            } else {
                C18016a c18016a2 = c18464k2.f68253c;
                String str8 = c18016a2.f66592e;
                C18073b c18073b4 = c18464k2.f68252b;
                String str9 = c18073b4.f67010o0;
                String str10 = c18073b4.f66765a;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f68247a.f68257g;
                String str11 = "" + this.f68247a.f68258h;
                C18073b c18073b5 = this.f68247a.f68252b;
                String str12 = c18073b5.f66777i;
                String str13 = c18073b5.f66780l;
                String[] strArr2 = c18073b5.f67004i0.f67051d;
                String string3 = strArr2 != null ? Arrays.toString(strArr2) : "";
                C18459f c18459f2 = this.f68247a.f68256f;
                if (c18459f2 != null && c18459f2.f68243f.size() > 0) {
                    string = this.f68247a.f68256f.f68243f.toString();
                }
                AbstractC19029h.m77919a(c18016a2, str8, str9, str10, "-4", jCurrentTimeMillis2, str, str11, str12, str13, string3, string);
            }
        }
        InterfaceC18463j interfaceC18463j = this.f68247a.f68255e;
        if (interfaceC18463j != null) {
            interfaceC18463j.mo76920a(c18073b);
        }
    }

    @Override // com.smartdigimkt.p1384p2.InterfaceC18463j
    /* JADX INFO: renamed from: a */
    public final void mo76921a(String str, String str2) {
        C18464k c18464k = this.f68247a;
        if (c18464k.f68259i) {
            C18016a c18016a = c18464k.f68253c;
            String str3 = c18016a.f66592e;
            C18073b c18073b = c18464k.f68252b;
            String str4 = c18073b.f67010o0;
            String str5 = c18073b.f66765a;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f68247a.f68257g;
            String str6 = "" + this.f68247a.f68258h;
            C18073b c18073b2 = this.f68247a.f68252b;
            String str7 = c18073b2.f66777i;
            String str8 = c18073b2.f66780l;
            String[] strArr = c18073b2.f67004i0.f67051d;
            String string = strArr != null ? Arrays.toString(strArr) : "";
            C18459f c18459f = this.f68247a.f68256f;
            AbstractC19029h.m77919a(c18016a, str3, str4, str5, str, jCurrentTimeMillis, str2, str6, str7, str8, string, (c18459f == null || c18459f.f68243f.size() <= 0) ? "" : this.f68247a.f68256f.f68243f.toString());
        }
        InterfaceC18463j interfaceC18463j = this.f68247a.f68255e;
        if (interfaceC18463j != null) {
            interfaceC18463j.mo76921a(str, str2);
        }
    }
}
