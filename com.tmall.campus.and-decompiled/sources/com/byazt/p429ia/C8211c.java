package com.byazt.p429ia;

import android.net.Uri;
import com.byazt.p429ia.C8212cp;
import com.byazt.p429ia.C8225ot;
import com.byazt.p429ia.InterfaceC8234z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.ia.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 527})
public class C8211c {

    /* JADX INFO: renamed from: a */
    public final Set<String> f35864a;

    /* JADX INFO: renamed from: dt */
    public final C8225ot f35865dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC8234z.a f35866i;

    /* JADX INFO: renamed from: t */
    public final C8212cp f35867t = C8213cz.f35873vf;

    /* JADX INFO: renamed from: vf */
    public final Set<String> f35868vf;

    public C8211c(C8225ot c8225ot, Set<String> set, Set<String> set2) {
        this.f35865dt = c8225ot;
        if (set == null || set.isEmpty()) {
            this.f35868vf = new LinkedHashSet();
        } else {
            this.f35868vf = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.f35864a = new LinkedHashSet();
        } else {
            this.f35864a = new LinkedHashSet(set2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized EnumC8226p m37266vf(boolean z, String str, AbstractC8210a abstractC8210a) throws C8225ot.vf {
        EnumC8226p enumC8226pM37263a;
        InterfaceC8234z.a aVar;
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            EnumC8226p enumC8226p = this.f35864a.contains(abstractC8210a.mo37260vf()) ? EnumC8226p.PUBLIC : null;
            for (String str2 : this.f35868vf) {
                if (uri.getHost().equals(str2) || host.endsWith(".".concat(String.valueOf(str2)))) {
                    enumC8226p = EnumC8226p.PRIVATE;
                    break;
                }
            }
            if (enumC8226p == null && (aVar = this.f35866i) != null && aVar.m37382vf(str)) {
                if (this.f35866i.m37383vf(str, abstractC8210a.mo37260vf())) {
                    return null;
                }
                enumC8226p = EnumC8226p.PRIVATE;
            }
            if (z) {
                enumC8226pM37263a = m37265vf(str, abstractC8210a);
            } else {
                enumC8226pM37263a = m37263a(str, abstractC8210a);
            }
            return enumC8226pM37263a != null ? enumC8226pM37263a : enumC8226p;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized EnumC8226p m37265vf(String str, AbstractC8210a abstractC8210a) throws C8225ot.vf {
        return m37262vf(str, abstractC8210a, true);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized EnumC8226p m37263a(String str, AbstractC8210a abstractC8210a) {
        return m37262vf(str, abstractC8210a, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m37268vf(InterfaceC8234z.a aVar) {
        this.f35866i = aVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m37267vf(C8212cp.vf vfVar) {
        C8212cp c8212cp = this.f35867t;
        if (c8212cp != null) {
            c8212cp.m37272vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37264a(C8212cp.vf vfVar) {
        C8212cp c8212cp = this.f35867t;
        if (c8212cp != null) {
            c8212cp.m37270a(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    private EnumC8226p m37262vf(String str, AbstractC8210a abstractC8210a, boolean z) {
        C8225ot c8225ot;
        if (!z || (c8225ot = this.f35865dt) == null) {
            return null;
        }
        C8225ot.t tVarM37338vf = c8225ot.m37338vf(str, this.f35868vf);
        if (tVarM37338vf.f35932t.contains(abstractC8210a.mo37260vf())) {
            return null;
        }
        if (tVarM37338vf.f35931a.contains(abstractC8210a.mo37260vf())) {
            return EnumC8226p.PRIVATE;
        }
        if (tVarM37338vf.f35933vf.compareTo(abstractC8210a.m37259a()) < 0) {
            return null;
        }
        return tVarM37338vf.f35933vf;
    }
}
