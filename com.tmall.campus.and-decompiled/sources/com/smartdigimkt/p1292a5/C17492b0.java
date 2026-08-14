package com.smartdigimkt.p1292a5;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.p109c.p113d.C4515c;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.RunnableC17536c;
import com.smartdigimkt.p1299b5.C17562a;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.a5.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17492b0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17852f f65031a;

    public C17492b0(AbstractC17852f abstractC17852f) {
        this.f65031a = abstractC17852f;
    }

    /* JADX INFO: renamed from: a */
    public static void m76486a(C17562a c17562a) {
        if (c17562a == null) {
            return;
        }
        try {
            if (c17562a.f65170b) {
                SDMWinInfo sDMWinInfo = c17562a.f65171c;
                AbstractC17852f abstractC17852f = c17562a.f65169a;
                C18147b c18147b = abstractC17852f.f66036k;
                C18016a c18016a = abstractC17852f.f66028c;
                C18073b c18073b = abstractC17852f.f66030e;
                C19186f c19186f = abstractC17852f.f66035j;
                String strValueOf = String.valueOf(c18016a.f66597j);
                C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), strValueOf);
                c18240c.f67763a = "3000005";
                c18240c.m77298a(abstractC17852f.f66037l);
                c18240c.f67774l = strValueOf;
                c18240c.f67775m = c18016a.f66592e;
                c18240c.f67776n = c17562a.f65176h;
                c18240c.f67777o = String.valueOf(c18147b.f67435c);
                double secondPrice = sDMWinInfo.getSecondPrice();
                SDMAdConst.CURRENCY currency = sDMWinInfo.getCurrency();
                c18240c.f67778p = String.valueOf(secondPrice);
                if (currency != null) {
                    c18240c.f67779q = currency.toString();
                }
                c18240c.f67780r = String.valueOf(c19186f.f70750t == 1);
                c18240c.f67781s = String.valueOf(c18147b.f67445A);
                c18240c.f67782t = String.valueOf(c18147b.f67450F);
                c18240c.f67783u = c17562a.f65177i;
                c18240c.f67784v = c17562a.f65178j;
                String strM78326a = AbstractC19247k.m78326a("bidding_name", sDMWinInfo.getExtraMap());
                if (!TextUtils.isEmpty(strM78326a)) {
                    c18240c.f67785w = strM78326a;
                }
                c18240c.f67786x = "1";
                if (c18073b instanceof C18073b) {
                    c18240c.f67787y = c18073b.f67010o0;
                }
                c18240c.f67788z = c18073b != null ? c18073b.f66765a : "";
                c18240c.f67743A = c18016a.f66598k;
                AbstractC19029h.m77931a(c18240c);
                return;
            }
            SDMLossInfo sDMLossInfo = c17562a.f65172d;
            AbstractC17852f abstractC17852f2 = c17562a.f65169a;
            C18016a c18016a2 = abstractC17852f2.f66028c;
            C18073b c18073b2 = abstractC17852f2.f66030e;
            C19186f c19186f2 = abstractC17852f2.f66035j;
            C18147b c18147b2 = abstractC17852f2.f66036k;
            String strValueOf2 = String.valueOf(c18016a2.f66597j);
            C18240c c18240c2 = new C18240c(String.valueOf(c18016a2.f66589b), strValueOf2);
            c18240c2.f67763a = "3000006";
            c18240c2.m77298a(abstractC17852f2.f66037l);
            c18240c2.f67774l = strValueOf2;
            c18240c2.f67775m = c18016a2.f66592e;
            c18240c2.f67776n = c17562a.f65175g;
            SDMLossInfo.LOSS_REASON lossReason = sDMLossInfo.getLossReason();
            if (lossReason != null) {
                c18240c2.f67777o = String.valueOf(lossReason.getCode());
            }
            c18240c2.f67778p = String.valueOf(c18147b2.f67435c);
            c18240c2.f67779q = String.valueOf(sDMLossInfo.getWinPrice());
            c18240c2.f67780r = String.valueOf(sDMLossInfo.getCurrency());
            c18240c2.f67781s = String.valueOf(c19186f2.f70751u == 1);
            c18240c2.f67782t = String.valueOf(c18147b2.f67445A);
            c18240c2.f67783u = String.valueOf(c18147b2.f67450F);
            c18240c2.f67784v = c17562a.f65177i;
            c18240c2.f67785w = c17562a.f65178j;
            String strM78326a2 = AbstractC19247k.m78326a("bidding_name", sDMLossInfo.getExtraMap());
            if (!TextUtils.isEmpty(strM78326a2)) {
                c18240c2.f67786x = strM78326a2;
            }
            c18240c2.f67787y = "1";
            if (c18073b2 instanceof C18073b) {
                c18240c2.f67788z = c18073b2.f67010o0;
            }
            c18240c2.f67743A = c18073b2 != null ? c18073b2.f66765a : "";
            c18240c2.f67744B = c18016a2.f66598k;
            AbstractC19029h.m77931a(c18240c2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76489a() {
        AbstractC17852f abstractC17852f = this.f65031a;
        C18238a c18238a = abstractC17852f != null ? abstractC17852f.f66037l : null;
        if (c18238a != null) {
            return c18238a.f67735v;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m76483a(C18147b c18147b, double d) {
        if (c18147b.f67465p == 66) {
            double d2 = c18147b.f67450F;
            if (d2 > 0.0d) {
                return String.valueOf(d / d2);
            }
        }
        return String.valueOf(d);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0017  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap m76484a(AbstractC17852f abstractC17852f, SDMLossInfo sDMLossInfo, C17562a c17562a) {
        String str;
        HashMap map = new HashMap();
        double winPrice = sDMLossInfo.getWinPrice(SDMAdConst.CURRENCY.USD);
        SDMLossInfo.LOSS_REASON lossReason = sDMLossInfo.getLossReason();
        if (lossReason != null) {
            int i = AbstractC17490a0.f65029a[lossReason.ordinal()];
            if (i != 1) {
                str = i != 2 ? i != 3 ? "103" : "102" : "2";
            } else {
                str = "100";
            }
        }
        String str2 = TextUtils.equals(str, "1") ? "900" : TextUtils.equals(str, "2") ? "203" : (TextUtils.equals(str, "102") || TextUtils.equals(str, "103")) ? "203" : "900";
        String strM78326a = AbstractC19247k.m78326a("bidding_name", sDMLossInfo.getExtraMap());
        if (!TextUtils.isEmpty(strM78326a)) {
            map.put(C4515c.f10827i, strM78326a);
        } else {
            map.put(C4515c.f10827i, "");
        }
        map.put(C4515c.f10822d, str);
        map.put(C4515c.f10828j, str2);
        map.put(C4515c.f10829k, Long.valueOf(System.currentTimeMillis() / 1000));
        C18147b c18147b = abstractC17852f.f66036k;
        if (c18147b == null) {
            return map;
        }
        double d = c18147b.f67445A;
        if (d > 0.0d) {
            winPrice *= d;
        }
        String strM76483a = m76483a(c18147b, winPrice);
        map.put(C4515c.f10820b, strM76483a);
        String strM76483a2 = m76483a(c18147b, winPrice);
        try {
            strM76483a2 = String.valueOf((int) Math.round(Double.parseDouble(strM76483a2)));
        } catch (Throwable unused) {
        }
        map.put(C4515c.f10821c, strM76483a2);
        if (c17562a != null) {
            c17562a.f65175g = strM76483a;
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m76485a(AbstractC17852f abstractC17852f, SDMWinInfo sDMWinInfo, C17562a c17562a) {
        C18147b c18147b = abstractC17852f.f66036k;
        if (c18147b == null) {
            return new HashMap();
        }
        double secondPrice = sDMWinInfo.getSecondPrice(SDMAdConst.CURRENCY.USD);
        double d = c18147b.f67445A;
        if (d > 0.0d) {
            secondPrice *= d;
        }
        String strM78326a = AbstractC19247k.m78326a("bidding_name", sDMWinInfo.getExtraMap());
        if (TextUtils.isEmpty(strM78326a)) {
            strM78326a = "";
        }
        HashMap map = new HashMap();
        String strM76483a = m76483a(c18147b, secondPrice);
        map.put(C4515c.f10824f, strM76483a);
        if (!TextUtils.isEmpty(strM78326a)) {
            map.put(C4515c.f10827i, strM78326a);
        } else {
            map.put(C4515c.f10827i, "");
        }
        if (c17562a != null) {
            c17562a.f65176h = strM76483a;
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static C17562a m76482a(boolean z, AbstractC17852f abstractC17852f, SDMWinInfo sDMWinInfo, SDMLossInfo sDMLossInfo) {
        String strReplace;
        C18147b c18147b = abstractC17852f.f66036k;
        C17562a c17562a = new C17562a(abstractC17852f, z);
        c17562a.f65171c = sDMWinInfo;
        c17562a.f65172d = sDMLossInfo;
        if (c18147b == null) {
            return c17562a;
        }
        if (z) {
            strReplace = c18147b.f67439g;
            if (sDMWinInfo != null) {
                for (Map.Entry entry : m76485a(abstractC17852f, sDMWinInfo, c17562a).entrySet()) {
                    try {
                        strReplace = strReplace.replace((String) entry.getKey(), entry.getValue().toString());
                    } catch (Throwable unused) {
                    }
                }
            }
        } else {
            String strReplace2 = c18147b.f67440h;
            if (sDMLossInfo != null) {
                for (Map.Entry entry2 : m76484a(abstractC17852f, sDMLossInfo, c17562a).entrySet()) {
                    try {
                        strReplace2 = strReplace2.replace((String) entry2.getKey(), entry2.getValue().toString());
                    } catch (Throwable unused2) {
                    }
                }
                strReplace = strReplace2.replace(C4515c.f10823e, "");
            } else {
                strReplace = strReplace2;
            }
        }
        if (z) {
            c17562a.f65173e = strReplace;
        } else {
            c17562a.f65174f = strReplace;
        }
        return c17562a;
    }

    /* JADX INFO: renamed from: a */
    public static void m76487a(AbstractC17852f abstractC17852f, SDMLossInfo sDMLossInfo) {
        C19186f c19186f;
        C18147b c18147b;
        if (abstractC17852f == null || sDMLossInfo == null || (c19186f = abstractC17852f.f66035j) == null || (c18147b = c19186f.f70731a) == null) {
            return;
        }
        synchronized (c18147b) {
            if (c18147b.f67470u) {
                return;
            }
            c18147b.f67470u = true;
            c18147b.f67472w = sDMLossInfo;
            if (sDMLossInfo.getLossReason() == SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE) {
                C17539f c17539fM76507a = C17539f.m76507a();
                Context contextM78225d = C19229g.m78213f().m78225d();
                String str = c18147b.f67437e;
                c17539fM76507a.getClass();
                C19202e.m78157a().m78165c(new RunnableC17536c(c17539fM76507a, contextM78225d, str));
            }
            if (c19186f.f70751u == 1) {
                C19202e.m78157a().m78164b(new RunnableC17515y(abstractC17852f, sDMLossInfo));
                return;
            }
            C17562a c17562a = new C17562a(abstractC17852f, false);
            c17562a.f65172d = sDMLossInfo;
            m76486a(c17562a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76488a(AbstractC17852f abstractC17852f, SDMWinInfo sDMWinInfo) {
        C19186f c19186f;
        C18147b c18147b;
        if (abstractC17852f == null || sDMWinInfo == null || (c19186f = abstractC17852f.f66035j) == null || (c18147b = c19186f.f70731a) == null) {
            return;
        }
        synchronized (c18147b) {
            if (c18147b.f67470u) {
                return;
            }
            c18147b.f67470u = true;
            c18147b.f67471v = true;
            if (c19186f.f70750t == 1) {
                C19202e.m78157a().m78164b(new RunnableC17514x(abstractC17852f, sDMWinInfo));
                return;
            }
            C17562a c17562a = new C17562a(abstractC17852f, true);
            c17562a.f65171c = sDMWinInfo;
            m76486a(c17562a);
        }
    }
}
