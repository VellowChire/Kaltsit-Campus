package com.smartdigimkt.p1419v;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1424v4.C19117j;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.p1444z0.C19291a;

/* JADX INFO: renamed from: com.smartdigimkt.v.z */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19080z {
    /* JADX INFO: renamed from: a */
    public static int m77983a(Context context, int i) {
        return (i == 1 || i == 4) ? AbstractC19247k.m78322a(context, "myoffer_shake_full_title_download_type", "string") : AbstractC19247k.m78322a(context, "myoffer_shake_full_title", "string");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77991b(AbstractC18074c abstractC18074c) {
        return abstractC18074c != null && abstractC18074c.m77085j();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m77993c(AbstractC18074c abstractC18074c, C18016a c18016a) {
        AbstractC18075d abstractC18075d;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) {
            return false;
        }
        String strValueOf = String.valueOf(abstractC18075d.f66871a);
        strValueOf.getClass();
        switch (strValueOf) {
            case "0":
            case "2":
            case "4":
                return abstractC18074c != null && abstractC18074c.m77082g();
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77994d(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (abstractC18074c == null || c18016a == null) {
            return false;
        }
        String strValueOf = String.valueOf(c18016a.f66589b);
        strValueOf.getClass();
        if (strValueOf.equals("4") && c18016a.f66605r.f66808E0 > 0) {
            return (TextUtils.isEmpty(abstractC18074c.f66774f) && TextUtils.isEmpty(abstractC18074c.f66773e)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m77995e(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (abstractC18074c == null || c18016a == null) {
            return false;
        }
        String strValueOf = String.valueOf(c18016a.f66589b);
        strValueOf.getClass();
        switch (strValueOf) {
            case "0":
            case "2":
            case "4":
                return !abstractC18074c.m77085j() && abstractC18074c.m77082g() && AbstractC19283s.m78387a(abstractC18074c, c18016a.f66605r);
            case "1":
                return true;
            case "3":
                return abstractC18074c.f66782n == 1 && abstractC18074c.m77082g();
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m77996f(AbstractC18074c abstractC18074c, C18016a c18016a) {
        AbstractC18075d abstractC18075d;
        int i;
        boolean z = false;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18074c == null) {
            return 0;
        }
        int i2 = c18016a.f66589b;
        int i3 = 4;
        if ((i2 == 3 || i2 == 4) && abstractC18075d.f66805D0 == 1) {
            return 0;
        }
        String str = abstractC18074c.f66780l;
        if (abstractC18075d.f66930t1 == 1) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            int i4 = zIsEmpty ? 2 : 1;
            boolean z2 = !zIsEmpty;
            if (z2 && !str.startsWith("http")) {
                z2 = false;
                i4 = 3;
            }
            if (!z2 || (i = abstractC18074c.f66783o) == 2 || i == 3) {
                z = z2;
                i3 = i4;
            }
            if (z && TextUtils.isEmpty(abstractC18074c.f66779k)) {
                return 5;
            }
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77992b(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (abstractC18074c == null || c18016a == null) {
            return false;
        }
        String strValueOf = String.valueOf(c18016a.f66589b);
        strValueOf.getClass();
        if (strValueOf.equals("3")) {
            return !m77995e(abstractC18074c, c18016a);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77987a(C18016a c18016a) {
        AbstractC18075d abstractC18075d;
        if (c18016a != null && (abstractC18075d = c18016a.f66605r) != null && !C19229g.m78213f().m78221a("sensor_deny") && C19291a.m78395a().f71111b != null) {
            int i = abstractC18075d.f66851S1;
            if (i <= 0) {
                return abstractC18075d.f66825K == 1;
            }
            if (i == 1) {
                Boolean bool = abstractC18075d.f66833M1;
                if (bool != null) {
                    return bool.booleanValue();
                }
                if (!C19117j.m78063b().m78066a(1)) {
                    abstractC18075d.f66833M1 = Boolean.FALSE;
                    return false;
                }
                abstractC18075d.f66833M1 = Boolean.TRUE;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m77986a(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if ((!(abstractC18074c instanceof C18073b) || TextUtils.isEmpty(((C18073b) abstractC18074c).f66736u0)) && abstractC18074c != null && c18016a != null) {
            boolean zM77082g = abstractC18074c.m77082g();
            boolean z = (TextUtils.isEmpty(abstractC18074c.f66774f) && TextUtils.isEmpty(abstractC18074c.mo77072a(abstractC18074c.f66791w))) ? false : true;
            int iM77080d = abstractC18074c.m77080d();
            if (iM77080d == 3) {
                return zM77082g ? 7 : 8;
            }
            if (iM77080d == 2) {
                return zM77082g ? 6 : 5;
            }
            if (zM77082g && z) {
                return 3;
            }
            if (zM77082g) {
                return 2;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m77985a(C18016a c18016a, Context context) {
        if (c18016a == null) {
            return 1;
        }
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d != null && c18016a.f66589b == 4) {
            return abstractC18075d.f66907m;
        }
        return AbstractC19244h.m78310y(context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77988a(AbstractC18074c abstractC18074c) {
        return (TextUtils.isEmpty(abstractC18074c.f66773e) && TextUtils.isEmpty(abstractC18074c.f66769c) && TextUtils.isEmpty(abstractC18074c.f66771d)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m77984a(Context context, AbstractC18074c abstractC18074c) {
        int i = abstractC18074c.f66783o;
        if (i != 1 && i != 4) {
            return AbstractC19247k.m78322a(context, "myoffer_cta_learn_more", "string");
        }
        return AbstractC19247k.m78322a(context, "myoffer_cta_install_now", "string");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77989a(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d, C17639l c17639l, int i) {
        C17628a c17628a;
        int i2;
        if (abstractC18074c == null || abstractC18075d == null || c17639l == null || (c17628a = c17639l.f65418g) == null) {
            return false;
        }
        int i3 = abstractC18074c.f66783o;
        if (abstractC18075d.f66892h != 1 || i != i3) {
            return false;
        }
        int i4 = i == 4 ? abstractC18075d.f66895i : 0;
        if (i == 1) {
            i4 = abstractC18075d.f66898j;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    return false;
                }
                if (c17628a.f65378s == 0 && ((i2 = c17628a.f65379t) == 1 || i2 == 5 || i2 == 6 || i2 == 24 || i2 == 25 || i2 == 40 || i2 == 41)) {
                    return false;
                }
            }
        } else if (c17628a.f65378s != 2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77990a(AbstractC18075d abstractC18075d) {
        if (abstractC18075d == null || abstractC18075d.f66911n0 != 1) {
            return false;
        }
        return !(TextUtils.equals(String.valueOf(abstractC18075d.f66871a), "4") || TextUtils.equals(String.valueOf(abstractC18075d.f66871a), "3") || TextUtils.equals(String.valueOf(abstractC18075d.f66871a), "1")) || abstractC18075d.f66829L0 == 1;
    }
}
