package com.smartdigimkt.p1425w;

import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.w.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19138l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19139m f70486a;

    public RunnableC19138l(C19139m c19139m) {
        this.f70486a = c19139m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String scheme;
        C17628a c17628a;
        C19139m c19139m;
        AbstractC18074c abstractC18074c;
        AbstractC18075d abstractC18075d;
        C19144r c19144r;
        boolean z = C18932l.m77862a().f69943h;
        this.f70486a.f70491e.add(Boolean.valueOf(z));
        if (this.f70486a.f70491e.size() == 3 && (abstractC18074c = (c19139m = this.f70486a).f70487a) != null && (abstractC18075d = abstractC18074c.f66791w) != null && abstractC18075d.f66824J1 == 1 && !z && (c19144r = c19139m.f70492f) != null) {
            c19144r.m78085b();
        }
        if (this.f70486a.f70491e.size() < 5) {
            C19139m c19139m2 = this.f70486a;
            c19139m2.getClass();
            C19202e.m78157a().m78163a(new RunnableC19138l(c19139m2), 1000L, 2);
            return;
        }
        C19139m c19139m3 = this.f70486a;
        if (TextUtils.isEmpty(c19139m3.f70489c)) {
            scheme = "";
        } else {
            try {
                scheme = Uri.parse(c19139m3.f70489c).getScheme();
            } catch (Throwable unused) {
                scheme = "";
            }
        }
        C17639l c17639l = c19139m3.f70490d;
        int i = (c17639l == null || (c17628a = c17639l.f65418g) == null) ? -1 : c17628a.f65378s;
        AbstractC18074c abstractC18074c2 = c19139m3.f70487a;
        C18016a c18016a = c19139m3.f70488b;
        String str = c19139m3.f70489c;
        ArrayList arrayList = c19139m3.f70491e;
        boolean z2 = C18932l.m77862a().f69951p;
        if (abstractC18074c2 == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004756";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c2.f66765a;
        if (abstractC18074c2 instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c2).f67010o0;
        }
        c18240c.f67776n = str;
        c18240c.f67777o = scheme;
        c18240c.f67778p = String.valueOf(c18016a.f66589b);
        c18240c.f67780r = String.valueOf(i);
        if (arrayList != null && arrayList.size() == 5) {
            Boolean bool = (Boolean) arrayList.get(0);
            Boolean bool2 = (Boolean) arrayList.get(1);
            Boolean bool3 = (Boolean) arrayList.get(2);
            Boolean bool4 = (Boolean) arrayList.get(3);
            Boolean bool5 = (Boolean) arrayList.get(4);
            if (bool != null) {
                c18240c.f67781s = bool.booleanValue() ? "1" : "2";
            }
            if (bool2 != null) {
                c18240c.f67782t = bool2.booleanValue() ? "1" : "2";
            }
            if (bool3 != null) {
                c18240c.f67783u = bool3.booleanValue() ? "1" : "2";
            }
            if (bool4 != null) {
                c18240c.f67784v = bool4.booleanValue() ? "1" : "2";
            }
            if (bool5 != null) {
                c18240c.f67785w = bool5.booleanValue() ? "1" : "2";
            }
        }
        c18240c.f67786x = z2 ? "1" : "2";
        c18240c.f67787y = abstractC18074c2.m77084i() ? "1" : "2";
        if (abstractC18074c2.f66783o == 3 && TextUtils.isEmpty(abstractC18074c2.f66781m) && !TextUtils.isEmpty(scheme)) {
            c18240c.f67788z = AbstractC18152a.m77238a(scheme, "://");
        }
        AbstractC19029h.m77931a(c18240c);
    }
}
