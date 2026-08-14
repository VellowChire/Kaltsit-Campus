package com.smartdigimkt.p1419v;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17544k;
import com.smartdigimkt.p1297b3.RunnableC17543j;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1308d0.C17640m;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18081j;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1368m4.C18252j;
import com.smartdigimkt.p1368m4.C18253k;
import com.smartdigimkt.p1368m4.C18254l;
import com.smartdigimkt.p1368m4.C18255m;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18353h;
import com.smartdigimkt.p1374n4.C18356k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19213h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19069o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70300a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f70301b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17639l f70302c;

    public RunnableC19069o(int i, AbstractC18074c abstractC18074c, C17639l c17639l) {
        this.f70300a = i;
        this.f70301b = abstractC18074c;
        this.f70302c = c17639l;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ee A[Catch: all -> 0x01e9, TryCatch #5 {all -> 0x01e9, blocks: (B:142:0x01c8, B:149:0x01ee, B:151:0x01f3), top: B:281:0x01c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f3 A[Catch: all -> 0x01e9, TRY_LEAVE, TryCatch #5 {all -> 0x01e9, blocks: (B:142:0x01c8, B:149:0x01ee, B:151:0x01f3), top: B:281:0x01c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0259 A[Catch: all -> 0x022a, TryCatch #6 {all -> 0x022a, blocks: (B:182:0x0293, B:185:0x029b, B:186:0x029e, B:153:0x020b, B:179:0x0259, B:180:0x025c, B:158:0x021f, B:176:0x0250, B:192:0x02cf, B:194:0x02d5), top: B:283:0x0293 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        C18081j c18081j;
        LinkedHashMap linkedHashMap;
        C17639l c17639l;
        AbstractC18079h abstractC18079h;
        String str3;
        String str4;
        String[] strArr;
        int i;
        int i2;
        boolean z;
        AbstractC18079h abstractC18079h2;
        String str5;
        String[] strArr2;
        LinkedHashMap linkedHashMap2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        String strM78191a;
        char c;
        LinkedHashMap linkedHashMap3;
        String str6;
        boolean zM78194a;
        C17629b c17629b;
        JSONObject jSONObject;
        RunnableC19069o runnableC19069o = this;
        Thread.currentThread().getName();
        AbstractC18074c abstractC18074c = runnableC19069o.f70301b;
        String str7 = "scenario";
        if (abstractC18074c instanceof C18190a) {
            C18190a c18190a = (C18190a) abstractC18074c;
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            boolean zM77977a = abstractC18075d != null ? AbstractC19070p.m77977a(abstractC18075d, runnableC19069o.f70300a) : false;
            if (runnableC19069o.f70300a == 8) {
                String str8 = c18190a.f67589e0;
                if (!TextUtils.isEmpty(str8)) {
                    new C18253k(str8, runnableC19069o.f70302c.f65413b, zM77977a).mo76528a(0, (InterfaceC18021b) null);
                }
            }
            C18252j c18252j = new C18252j(runnableC19069o.f70300a, c18190a, runnableC19069o.f70302c.f65413b);
            AbstractC18349d abstractC18349d = c18252j.f67801d;
            if (!TextUtils.isEmpty(abstractC18349d instanceof C18353h ? ((C18353h) abstractC18349d).f68015a : "")) {
                String str9 = runnableC19069o.f70302c.f65415d;
                try {
                    if (!TextUtils.isEmpty(str9) && (jSONObject = c18252j.f67810j) != null) {
                        jSONObject.put("scenario", str9);
                    }
                } catch (Throwable unused) {
                }
                c18252j.mo76528a(0, (InterfaceC18021b) null);
            }
        } else {
            int i6 = runnableC19069o.f70300a;
            AbstractC18079h abstractC18079h3 = (AbstractC18079h) abstractC18074c;
            C17639l c17639l2 = runnableC19069o.f70302c;
            C18081j c18081j2 = abstractC18079h3.f67004i0;
            if (c18081j2 != null) {
                LinkedHashMap linkedHashMapM78328a = AbstractC19247k.m78328a(c18081j2.f67045a);
                try {
                    switch (i6) {
                        case 1:
                            strArr = c18081j2.f67055f;
                            break;
                        case 2:
                            strArr = c18081j2.f67057g;
                            break;
                        case 3:
                            strArr = c18081j2.f67059h;
                            break;
                        case 4:
                            strArr = c18081j2.f67061i;
                            break;
                        case 5:
                            strArr = c18081j2.f67063j;
                            break;
                        case 6:
                            strArr = c18081j2.f67073o;
                            break;
                        case 7:
                            strArr = c18081j2.f67075p;
                            break;
                        case 8:
                            strArr = c18081j2.f67051d;
                            break;
                        case 9:
                            strArr = c18081j2.f67053e;
                            if (strArr == null || strArr.length == 0) {
                                strArr = null;
                            }
                            break;
                        case 10:
                            strArr = c18081j2.f67047b;
                            break;
                        case 11:
                            strArr = c18081j2.f67065k;
                            break;
                        case 12:
                            strArr = c18081j2.f67069m;
                            break;
                        case 13:
                            strArr = c18081j2.f67071n;
                            break;
                        case 14:
                            strArr = c18081j2.f67067l;
                            break;
                        case 15:
                            strArr = c18081j2.f67081t;
                            break;
                        case 16:
                            strArr = c18081j2.f67082u;
                            break;
                        case 17:
                            strArr = c18081j2.f67083v;
                            break;
                        case 18:
                            strArr = c18081j2.f67077q;
                            break;
                        case 19:
                            strArr = c18081j2.f67079r;
                            break;
                        case 20:
                            strArr = c18081j2.f67084w;
                            break;
                        case 21:
                            strArr = c18081j2.f67080s;
                            break;
                        case 23:
                            strArr = c18081j2.f67085x;
                            break;
                        case 24:
                            strArr = c18081j2.f67086y;
                            break;
                        case 25:
                            strArr = c18081j2.f67087z;
                            break;
                        case 26:
                            strArr = c18081j2.f67019A;
                            break;
                        case 27:
                            strArr = c18081j2.f67020B;
                            break;
                        case 28:
                            strArr = c18081j2.f67022D;
                            break;
                        case 29:
                            strArr = c18081j2.f67021C;
                            break;
                        case 30:
                            strArr = c18081j2.f67023E;
                            break;
                        case 31:
                            strArr = c18081j2.f67024F;
                            break;
                        case 32:
                            C17640m c17640m = c17639l2.f65419h;
                            HashMap map = c18081j2.f67025G;
                            if (c17640m != null && map != null) {
                                strArr = (String[]) map.get(Integer.valueOf(c17640m.f65435h));
                                break;
                            }
                            break;
                        case 33:
                            strArr = c18081j2.f67026H;
                            break;
                        case 34:
                            strArr = c18081j2.f67027I;
                            break;
                        case 35:
                            strArr = c18081j2.f67076p0;
                            break;
                        case 36:
                            strArr = c18081j2.f67049c;
                            break;
                    }
                    if (strArr != null) {
                        boolean z4 = (i6 == 8 || i6 == 9) ? abstractC18079h3.f66791w.f66875b0 : false;
                        boolean z5 = i6 == 8 || i6 == 9 || i6 == 24 || i6 == 10 || i6 == 36;
                        ArrayList arrayList = z5 ? new ArrayList() : null;
                        ArrayList arrayList2 = z5 ? new ArrayList() : null;
                        LinkedHashMap linkedHashMap4 = z5 ? new LinkedHashMap() : null;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        if (c17639l2 == null || (c17629b = c17639l2.f65420i) == null) {
                            str2 = "";
                            i = 0;
                        } else {
                            i = c17629b.f65382c;
                            str2 = "";
                        }
                        if (i6 == 9 && i == 1001) {
                            i2 = 9;
                            z = true;
                        } else {
                            i2 = 9;
                            z = false;
                        }
                        boolean z6 = i6 == i2;
                        try {
                            int length = strArr.length;
                            int i7 = 0;
                            while (i7 < length) {
                                boolean z7 = z4;
                                try {
                                    str5 = strArr[i7];
                                } catch (Throwable th) {
                                    th = th;
                                    str = str7;
                                    c18081j = c18081j2;
                                    linkedHashMap = linkedHashMapM78328a;
                                    c17639l = c17639l2;
                                    abstractC18079h2 = abstractC18079h3;
                                    abstractC18079h = abstractC18079h2;
                                    th.printStackTrace();
                                    switch (i6) {
                                    }
                                    if (!TextUtils.isEmpty(str4)) {
                                    }
                                    runnableC19069o = this;
                                    if (runnableC19069o.f70300a != 21) {
                                    }
                                }
                                try {
                                    if (TextUtils.isEmpty(str5)) {
                                        strArr2 = strArr;
                                        str = str7;
                                        c18081j = c18081j2;
                                        linkedHashMap = linkedHashMapM78328a;
                                        c17639l = c17639l2;
                                        abstractC18079h2 = abstractC18079h3;
                                        linkedHashMap2 = linkedHashMap4;
                                        z2 = z7;
                                        z3 = z6;
                                        i3 = length;
                                    } else {
                                        if (c17639l2 != null) {
                                            strArr2 = strArr;
                                            C17629b c17629b2 = c17639l2.f65420i;
                                            if (c17629b2 != null) {
                                                i5 = c17629b2.f65382c;
                                                i4 = length;
                                            }
                                            str = str7;
                                            if (i6 == 9 && i5 == 1001) {
                                                try {
                                                    zM78194a = AbstractC19213h.m78194a(str5);
                                                    boolean zM78195b = AbstractC19213h.m78195b(str5);
                                                    if (!zM78194a || zM78195b) {
                                                        c18081j = c18081j2;
                                                        linkedHashMap = linkedHashMapM78328a;
                                                        c17639l = c17639l2;
                                                        abstractC18079h2 = abstractC18079h3;
                                                        linkedHashMap2 = linkedHashMap4;
                                                        z2 = z7;
                                                        z3 = z6;
                                                        i3 = i4;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c18081j = c18081j2;
                                                    linkedHashMap = linkedHashMapM78328a;
                                                    c17639l = c17639l2;
                                                    abstractC18079h = abstractC18079h3;
                                                    th.printStackTrace();
                                                    switch (i6) {
                                                    }
                                                    if (!TextUtils.isEmpty(str4)) {
                                                    }
                                                    runnableC19069o = this;
                                                    if (runnableC19069o.f70300a != 21) {
                                                    }
                                                }
                                            }
                                            if (z) {
                                                arrayList3.add(str5);
                                            }
                                            if (z5) {
                                                arrayList.add(str5);
                                            }
                                            z2 = z7;
                                            i3 = i4;
                                            linkedHashMap = linkedHashMapM78328a;
                                            c18081j = c18081j2;
                                            c17639l = c17639l2;
                                            abstractC18079h2 = abstractC18079h3;
                                            strM78191a = AbstractC19213h.m78191a(str5, c17639l2, jCurrentTimeMillis, abstractC18079h3, z6, linkedHashMap4);
                                            if (TextUtils.isEmpty(strM78191a)) {
                                                c = 24;
                                                if (i6 == 24) {
                                                    linkedHashMap3 = linkedHashMap4;
                                                    strM78191a = AbstractC19213h.m78193a(strM78191a, "__DP_RESULT__", "0", linkedHashMap3);
                                                } else {
                                                    linkedHashMap3 = linkedHashMap4;
                                                }
                                                String str10 = i6 == 18 ? "1" : i6 == 19 ? "2" : i6 == 20 ? "3" : i6 == 21 ? "4" : null;
                                                if (str10 != null) {
                                                    strM78191a = AbstractC19213h.m78193a(strM78191a, "__DLD_PHASE__", str10, linkedHashMap3);
                                                }
                                                str6 = strM78191a;
                                            } else {
                                                str6 = strM78191a;
                                                linkedHashMap3 = linkedHashMap4;
                                                c = 24;
                                            }
                                            if (z5) {
                                                arrayList2.add(str6);
                                            }
                                            z3 = z6;
                                            linkedHashMap2 = linkedHashMap3;
                                            C18254l c18254l = new C18254l(i6, str6, abstractC18079h2, linkedHashMap, c17639l.f65412a);
                                            c18254l.f67811j = z2;
                                            c18254l.mo76528a(0, (InterfaceC18021b) null);
                                            i7++;
                                            z4 = z2;
                                            c17639l2 = c17639l;
                                            z6 = z3;
                                            linkedHashMap4 = linkedHashMap2;
                                            length = i3;
                                            strArr = strArr2;
                                            str7 = str;
                                            linkedHashMapM78328a = linkedHashMap;
                                            c18081j2 = c18081j;
                                            abstractC18079h3 = abstractC18079h2;
                                        } else {
                                            strArr2 = strArr;
                                        }
                                        i4 = length;
                                        i5 = 0;
                                        str = str7;
                                        if (i6 == 9) {
                                            zM78194a = AbstractC19213h.m78194a(str5);
                                            boolean zM78195b2 = AbstractC19213h.m78195b(str5);
                                            if (!zM78194a) {
                                            }
                                            c18081j = c18081j2;
                                            linkedHashMap = linkedHashMapM78328a;
                                            c17639l = c17639l2;
                                            abstractC18079h2 = abstractC18079h3;
                                            linkedHashMap2 = linkedHashMap4;
                                            z2 = z7;
                                            z3 = z6;
                                            i3 = i4;
                                        }
                                        if (z) {
                                        }
                                        if (z5) {
                                        }
                                        z2 = z7;
                                        i3 = i4;
                                        linkedHashMap = linkedHashMapM78328a;
                                        c18081j = c18081j2;
                                        c17639l = c17639l2;
                                        abstractC18079h2 = abstractC18079h3;
                                        strM78191a = AbstractC19213h.m78191a(str5, c17639l2, jCurrentTimeMillis, abstractC18079h3, z6, linkedHashMap4);
                                        if (TextUtils.isEmpty(strM78191a)) {
                                        }
                                        if (z5) {
                                        }
                                        z3 = z6;
                                        linkedHashMap2 = linkedHashMap3;
                                        C18254l c18254l2 = new C18254l(i6, str6, abstractC18079h2, linkedHashMap, c17639l.f65412a);
                                        c18254l2.f67811j = z2;
                                        c18254l2.mo76528a(0, (InterfaceC18021b) null);
                                        i7++;
                                        z4 = z2;
                                        c17639l2 = c17639l;
                                        z6 = z3;
                                        linkedHashMap4 = linkedHashMap2;
                                        length = i3;
                                        strArr = strArr2;
                                        str7 = str;
                                        linkedHashMapM78328a = linkedHashMap;
                                        c18081j2 = c18081j;
                                        abstractC18079h3 = abstractC18079h2;
                                    }
                                    if (!TextUtils.isEmpty(str5) && z) {
                                        arrayList4.add(str5);
                                    }
                                    i7++;
                                    z4 = z2;
                                    c17639l2 = c17639l;
                                    z6 = z3;
                                    linkedHashMap4 = linkedHashMap2;
                                    length = i3;
                                    strArr = strArr2;
                                    str7 = str;
                                    linkedHashMapM78328a = linkedHashMap;
                                    c18081j2 = c18081j;
                                    abstractC18079h3 = abstractC18079h2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    abstractC18079h = abstractC18079h2;
                                    th.printStackTrace();
                                    switch (i6) {
                                    }
                                    if (!TextUtils.isEmpty(str4)) {
                                    }
                                    runnableC19069o = this;
                                    if (runnableC19069o.f70300a != 21) {
                                    }
                                }
                            }
                            str = str7;
                            c18081j = c18081j2;
                            linkedHashMap = linkedHashMapM78328a;
                            c17639l = c17639l2;
                            abstractC18079h2 = abstractC18079h3;
                            LinkedHashMap linkedHashMap5 = linkedHashMap4;
                            if (z5 && arrayList != null && !arrayList.isEmpty()) {
                                AbstractC19029h.m77929a(abstractC18079h2, c17639l.f65412a, i6, arrayList, arrayList2, linkedHashMap5);
                            }
                            if (z) {
                                abstractC18079h = abstractC18079h2;
                                try {
                                    AbstractC19029h.m77930a(abstractC18079h, arrayList3, arrayList4);
                                } catch (Throwable th4) {
                                    th = th4;
                                    th.printStackTrace();
                                }
                            } else {
                                abstractC18079h = abstractC18079h2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str = str7;
                        }
                    } else {
                        str = "scenario";
                        str2 = "";
                        c18081j = c18081j2;
                        linkedHashMap = linkedHashMapM78328a;
                        c17639l = c17639l2;
                        abstractC18079h = abstractC18079h3;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = "scenario";
                    str2 = "";
                }
                switch (i6) {
                    case 1:
                        str3 = c18081j.f67031M;
                        str4 = str3;
                        break;
                    case 2:
                        str3 = c18081j.f67032N;
                        str4 = str3;
                        break;
                    case 3:
                        str3 = c18081j.f67033O;
                        str4 = str3;
                        break;
                    case 4:
                        str3 = c18081j.f67034P;
                        str4 = str3;
                        break;
                    case 5:
                        str3 = c18081j.f67035Q;
                        str4 = str3;
                        break;
                    case 6:
                        str3 = c18081j.f67040V;
                        str4 = str3;
                        break;
                    case 7:
                        str3 = c18081j.f67041W;
                        str4 = str3;
                        break;
                    case 8:
                        str3 = c18081j.f67029K;
                        str4 = str3;
                        break;
                    case 9:
                        str3 = c18081j.f67030L;
                        str4 = str3;
                        break;
                    case 10:
                        str3 = c18081j.f67028J;
                        str4 = str3;
                        break;
                    case 11:
                        str3 = c18081j.f67036R;
                        str4 = str3;
                        break;
                    case 12:
                        str3 = c18081j.f67038T;
                        str4 = str3;
                        break;
                    case 13:
                        str3 = c18081j.f67039U;
                        str4 = str3;
                        break;
                    case 14:
                        str3 = c18081j.f67037S;
                        str4 = str3;
                        break;
                    case 15:
                        str3 = c18081j.f67046a0;
                        str4 = str3;
                        break;
                    case 16:
                        str3 = c18081j.f67048b0;
                        str4 = str3;
                        break;
                    case 17:
                        str3 = c18081j.f67050c0;
                        str4 = str3;
                        break;
                    case 18:
                        str3 = c18081j.f67042X;
                        str4 = str3;
                        break;
                    case 19:
                        str3 = c18081j.f67043Y;
                        str4 = str3;
                        break;
                    case 20:
                        str3 = c18081j.f67052d0;
                        str4 = str3;
                        break;
                    case 21:
                        str3 = c18081j.f67044Z;
                        str4 = str3;
                        break;
                    case 22:
                    case 32:
                    default:
                        str4 = str2;
                        break;
                    case 23:
                        str3 = c18081j.f67054e0;
                        str4 = str3;
                        break;
                    case 24:
                        str3 = c18081j.f67056f0;
                        str4 = str3;
                        break;
                    case 25:
                        str3 = c18081j.f67058g0;
                        str4 = str3;
                        break;
                    case 26:
                        str3 = c18081j.f67060h0;
                        str4 = str3;
                        break;
                    case 27:
                        str3 = c18081j.f67062i0;
                        str4 = str3;
                        break;
                    case 28:
                        str3 = c18081j.f67066k0;
                        str4 = str3;
                        break;
                    case 29:
                        str3 = c18081j.f67064j0;
                        str4 = str3;
                        break;
                    case 30:
                        str3 = c18081j.f67068l0;
                        str4 = str3;
                        break;
                    case 31:
                        str3 = c18081j.f67070m0;
                        str4 = str3;
                        break;
                    case 33:
                        str3 = c18081j.f67072n0;
                        str4 = str3;
                        break;
                    case 34:
                        str3 = c18081j.f67074o0;
                        str4 = str3;
                        break;
                    case 35:
                        str3 = c18081j.f67078q0;
                        str4 = str3;
                        break;
                }
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        if (new JSONObject(str4).length() > 0) {
                            C18255m c18255m = new C18255m(i6, abstractC18079h, str4, linkedHashMap);
                            String str11 = c17639l.f65415d;
                            try {
                                if (!TextUtils.isEmpty(str11)) {
                                    ((C18356k) c18255m.f67801d).f68023a.put(str, str11);
                                }
                            } catch (Throwable unused2) {
                            }
                            c18255m.mo76528a(0, (InterfaceC18021b) null);
                        }
                    } catch (Throwable unused3) {
                    }
                }
                runnableC19069o = this;
            }
        }
        if (runnableC19069o.f70300a != 21) {
            AbstractC18074c abstractC18074c2 = runnableC19069o.f70301b;
            if (abstractC18074c2 instanceof C18073b) {
                C18073b c18073b = (C18073b) abstractC18074c2;
                if (c18073b.f66737v0 == 1 && AbstractC19247k.m78336b(C19229g.m78213f().m78225d().getApplicationContext(), c18073b.f66781m)) {
                    C17544k c17544kM76508a = C17544k.m76508a();
                    c17544kM76508a.getClass();
                    if (c18073b.f67013r0 == 1) {
                        int i8 = c18073b.f66783o;
                        if (i8 == 1 || i8 == 4) {
                            C19202e.m78157a().m78165c(new RunnableC17543j(c17544kM76508a, c18073b));
                        }
                    }
                }
            }
        }
    }
}
