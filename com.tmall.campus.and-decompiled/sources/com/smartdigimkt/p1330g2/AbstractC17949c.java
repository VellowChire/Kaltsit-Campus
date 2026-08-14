package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1424v4.C19117j;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.DeviceDataInfo;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.g2.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17949c {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f66450a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f66451b;

    /* JADX INFO: renamed from: c */
    public final C18016a f66452c;

    /* JADX INFO: renamed from: d */
    public final int f66453d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f66454e;

    /* JADX INFO: renamed from: f */
    public final HashMap f66455f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final boolean f66456g;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC17949c(ViewGroup viewGroup, AbstractC18074c abstractC18074c, C18016a c18016a, int i, InterfaceC17953e interfaceC17953e) {
        int i2;
        RelativeLayout relativeLayout;
        View viewFindViewById;
        View viewFindViewById2;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ArrayList<AbstractC17955f> arrayList;
        int i3;
        int i4;
        C17976z c17976z;
        int i5;
        String strValueOf;
        AbstractC18075d abstractC18075d;
        int i6;
        int i7;
        AbstractC18075d abstractC18075d2;
        boolean z;
        Context contextM78225d;
        SensorManager sensorManager;
        int i8;
        int i9;
        int i10 = 0;
        this.f66456g = false;
        this.f66450a = viewGroup;
        this.f66451b = abstractC18074c;
        this.f66452c = c18016a;
        this.f66453d = i;
        abstractC18074c.getClass();
        if (i != 100) {
            switch (i) {
                case 1:
                case 2:
                    i5 = m76934c(i) ? 16 : i5;
                    AbstractC18075d abstractC18075d3 = c18016a.f66605r;
                    i5 = (!abstractC18075d3.f66881d0 || abstractC18075d3.f66884e0 || abstractC18075d3.f66887f0) ? i5 | 4 : i5;
                    if ((i != 1 || i == 2 || i == 3 || i == 5 || i == 6) && AbstractC19080z.m77987a(c18016a)) {
                        strValueOf = String.valueOf(c18016a.f66589b);
                        strValueOf.getClass();
                        if (!strValueOf.equals("4") && (abstractC18074c instanceof AbstractC18079h)) {
                            boolean z2 = 1 != ((AbstractC18079h) abstractC18074c).f67002g0;
                            abstractC18075d = c18016a.f66605r;
                            if (abstractC18075d.f66907m == 1 || ((z2 || abstractC18075d.f66912n1 != 2) && (!z2 || abstractC18075d.f66915o1 != 2))) {
                                i5 |= 1;
                            }
                        }
                        Context context = this.f66450a.getContext();
                        int i11 = this.f66453d;
                        ArrayList arrayList2 = new ArrayList();
                        relativeLayout = (RelativeLayout) viewGroup.findViewById(AbstractC19247k.m78322a(context, "myoffer_guide2click_container", "id"));
                        View viewFindViewById3 = viewGroup.findViewById(AbstractC19247k.m78322a(context, "myoffer_guide2click_mask", "id"));
                        viewFindViewById = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_rl_root", "id"));
                        if (viewFindViewById == null || !(viewFindViewById instanceof ViewGroup)) {
                            viewFindViewById2 = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_splash_root", "id"));
                            if (viewFindViewById2 != null || !(viewFindViewById2 instanceof ViewGroup)) {
                                viewGroup2 = viewGroup;
                                if ((i2 & 16) != 16) {
                                    C17957g c17957g = new C17957g();
                                    arrayList = arrayList2;
                                    i3 = i11;
                                    i4 = i2;
                                    c17957g.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i11, interfaceC17953e);
                                    arrayList.add(c17957g);
                                } else {
                                    arrayList = arrayList2;
                                    i3 = i11;
                                    i4 = i2;
                                }
                                if ((i4 & 1) == 1) {
                                    C17973w c17973w = new C17973w();
                                    c17973w.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17973w);
                                }
                                if ((i4 & 2) == 2) {
                                    C17959i c17959i = new C17959i();
                                    c17959i.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17959i);
                                }
                                if ((i4 & 4) == 4) {
                                    C17976z c17976z2 = new C17976z();
                                    c17976z2.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17976z2);
                                }
                                if (relativeLayout != null && (i4 & 8) == 8) {
                                    C17960j c17960j = new C17960j();
                                    c17960j.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17960j);
                                }
                                if (relativeLayout != null && (i4 & 32) == 32) {
                                    C17964n c17964n = new C17964n();
                                    c17964n.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17964n);
                                }
                                if ((i4 & 64) == 64) {
                                    C17951d c17951d = new C17951d();
                                    c17951d.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17951d);
                                }
                                if ((i4 & 128) == 128) {
                                    C17950c0 c17950c0 = new C17950c0();
                                    c17950c0.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17950c0);
                                }
                                if ((i4 & 256) == 256) {
                                    C17956f0 c17956f0 = new C17956f0();
                                    c17956f0.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                                    arrayList.add(c17956f0);
                                }
                                this.f66454e = arrayList;
                                this.f66456g = m76934c(this.f66453d);
                                if (arrayList.size() <= 0) {
                                    for (AbstractC17955f abstractC17955f : arrayList) {
                                        if (abstractC17955f instanceof C17976z) {
                                            c17976z = (C17976z) abstractC17955f;
                                        }
                                    }
                                    c17976z = null;
                                } else {
                                    c17976z = null;
                                }
                                if (c17976z == null) {
                                    viewGroup.post(new RunnableC17945a(this, c17976z));
                                    return;
                                }
                                return;
                            }
                            viewGroup3 = (ViewGroup) viewFindViewById2;
                        } else {
                            viewGroup3 = (ViewGroup) viewFindViewById;
                        }
                        viewGroup2 = viewGroup3;
                        if ((i2 & 16) != 16) {
                        }
                        if ((i4 & 1) == 1) {
                        }
                        if ((i4 & 2) == 2) {
                        }
                        if ((i4 & 4) == 4) {
                        }
                        if (relativeLayout != null) {
                            C17960j c17960j2 = new C17960j();
                            c17960j2.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                            arrayList.add(c17960j2);
                        }
                        if (relativeLayout != null) {
                            C17964n c17964n2 = new C17964n();
                            c17964n2.mo76937a(viewGroup2.getContext(), abstractC18074c, c18016a, viewGroup2, relativeLayout, viewFindViewById3, i3, interfaceC17953e);
                            arrayList.add(c17964n2);
                        }
                        if ((i4 & 64) == 64) {
                        }
                        if ((i4 & 128) == 128) {
                        }
                        if ((i4 & 256) == 256) {
                        }
                        this.f66454e = arrayList;
                        this.f66456g = m76934c(this.f66453d);
                        if (arrayList.size() <= 0) {
                        }
                        if (c17976z == null) {
                        }
                    }
                    if ((i != 1 || i == 3) && c18016a.f66605r.f66846R == 1 && C18444d.m77410a().m77416c(C4522b.d.f10995i)) {
                        i5 |= 2;
                    }
                    AbstractC18075d abstractC18075d4 = c18016a.f66605r;
                    int i12 = abstractC18075d4.f66920q0;
                    i5 = i12 == 1 ? i5 | 8 : i5;
                    i6 = c18016a.f66589b;
                    if (i6 == 1) {
                        boolean zM77416c = i6 == 1 && (i12 != 1 || TextUtils.isEmpty(abstractC18075d4.f66926s0)) && c18016a.f66605r.f66897i1 != 1;
                        if (zM77416c && c18016a.f66605r.f66897i1 == 2) {
                            zM77416c = AbstractC19247k.m78330a() ? C18444d.m77410a().m77416c(C4522b.d.f11001o) : C18444d.m77410a().m77416c(C4522b.d.f11000n);
                        }
                        if (zM77416c) {
                            i5 |= 32;
                        }
                    }
                    AbstractC18075d abstractC18075d5 = c18016a.f66605r;
                    i7 = abstractC18075d5.f66909m1;
                    if (i7 != 1 && ((i9 = c18016a.f66589b) == 3 ? !(i7 != 2 ? i7 != 3 || i != 2 || abstractC18075d5.f66917p0 == 1 : AbstractC19080z.m77987a(c18016a) || ((TextUtils.isEmpty(abstractC18074c.f66780l) && TextUtils.isEmpty(abstractC18074c.f66779k)) || !C18444d.m77410a().m77416c(C4522b.d.f10988b))) : !(i9 != 4 || i7 != 2 || AbstractC19080z.m77987a(c18016a) || ((TextUtils.isEmpty(abstractC18074c.f66780l) && TextUtils.isEmpty(abstractC18074c.f66779k)) || !C18444d.m77410a().m77416c(C4522b.d.f10988b))))) {
                        i5 |= 64;
                    }
                    AbstractC18075d abstractC18075d6 = c18016a.f66605r;
                    int i13 = abstractC18075d6 != null ? abstractC18075d6.f66851S1 : -1;
                    if ((i == 1 || i == 2 || i == 3) && i13 == 3 && !C19229g.m78213f().m78221a(DeviceDataInfo.GYROSCOPE_DENY)) {
                        abstractC18075d2 = c18016a.f66605r;
                        if (abstractC18075d2 == null) {
                            z = false;
                            try {
                                contextM78225d = C19229g.m78213f().m78225d();
                                if (contextM78225d != null && (sensorManager = (SensorManager) contextM78225d.getSystemService(o0O0o.o00OoO0o)) != null) {
                                    if (sensorManager.getDefaultSensor(4) != null) {
                                        i10 = 1;
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            i10 = (z || i10 == 0 || !C19117j.m78063b().m78066a(3)) ? i5 : i5 | 256;
                            i8 = this.f66453d;
                            if ((i8 != 1 || i8 == 2 || i8 == 3) && i13 == 2) {
                            }
                            break;
                        } else {
                            float f = abstractC18075d2.f66860V1;
                            float f2 = abstractC18075d2.f66863W1;
                            float f3 = abstractC18075d2.f66866X1;
                            if (f > 0.0f || f2 > 0.0f || f3 > 0.0f) {
                                z = true;
                            }
                            contextM78225d = C19229g.m78213f().m78225d();
                            if (contextM78225d != null) {
                                if (sensorManager.getDefaultSensor(4) != null) {
                                }
                            }
                            if (z) {
                                i8 = this.f66453d;
                                i10 = i8 != 1 ? i10 | 128 : i10 | 128;
                                break;
                            }
                        }
                    }
                    Context context2 = this.f66450a.getContext();
                    int i112 = this.f66453d;
                    ArrayList arrayList22 = new ArrayList();
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(AbstractC19247k.m78322a(context2, "myoffer_guide2click_container", "id"));
                    View viewFindViewById32 = viewGroup.findViewById(AbstractC19247k.m78322a(context2, "myoffer_guide2click_mask", "id"));
                    viewFindViewById = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_rl_root", "id"));
                    if (viewFindViewById == null) {
                        viewFindViewById2 = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_splash_root", "id"));
                        if (viewFindViewById2 != null) {
                        }
                        viewGroup2 = viewGroup;
                    }
                    if ((i2 & 16) != 16) {
                    }
                    if ((i4 & 1) == 1) {
                    }
                    if ((i4 & 2) == 2) {
                    }
                    if ((i4 & 4) == 4) {
                    }
                    if (relativeLayout != null) {
                    }
                    if (relativeLayout != null) {
                    }
                    if ((i4 & 64) == 64) {
                    }
                    if ((i4 & 128) == 128) {
                    }
                    if ((i4 & 256) == 256) {
                    }
                    this.f66454e = arrayList;
                    this.f66456g = m76934c(this.f66453d);
                    if (arrayList.size() <= 0) {
                    }
                    if (c17976z == null) {
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                    i5 = 0;
                    AbstractC18075d abstractC18075d32 = c18016a.f66605r;
                    if (abstractC18075d32.f66881d0) {
                        if (i != 1) {
                            strValueOf = String.valueOf(c18016a.f66589b);
                            strValueOf.getClass();
                            if (!strValueOf.equals("4")) {
                                if (1 != ((AbstractC18079h) abstractC18074c).f67002g0) {
                                }
                                abstractC18075d = c18016a.f66605r;
                                if (abstractC18075d.f66907m == 1) {
                                    i5 |= 1;
                                    if (i != 1) {
                                        i5 |= 2;
                                        AbstractC18075d abstractC18075d42 = c18016a.f66605r;
                                        int i122 = abstractC18075d42.f66920q0;
                                        if (i122 == 1) {
                                        }
                                        i6 = c18016a.f66589b;
                                        if (i6 == 1) {
                                        }
                                        AbstractC18075d abstractC18075d52 = c18016a.f66605r;
                                        i7 = abstractC18075d52.f66909m1;
                                        if (i7 != 1) {
                                        }
                                        AbstractC18075d abstractC18075d62 = c18016a.f66605r;
                                        if (abstractC18075d62 != null) {
                                        }
                                        if (i == 1) {
                                            abstractC18075d2 = c18016a.f66605r;
                                            if (abstractC18075d2 == null) {
                                            }
                                        } else {
                                            abstractC18075d2 = c18016a.f66605r;
                                            if (abstractC18075d2 == null) {
                                            }
                                        }
                                        break;
                                    } else {
                                        i5 |= 2;
                                        AbstractC18075d abstractC18075d422 = c18016a.f66605r;
                                        int i1222 = abstractC18075d422.f66920q0;
                                        if (i1222 == 1) {
                                        }
                                        i6 = c18016a.f66589b;
                                        if (i6 == 1) {
                                        }
                                        AbstractC18075d abstractC18075d522 = c18016a.f66605r;
                                        i7 = abstractC18075d522.f66909m1;
                                        if (i7 != 1) {
                                        }
                                        AbstractC18075d abstractC18075d622 = c18016a.f66605r;
                                        if (abstractC18075d622 != null) {
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                }
                            }
                        } else {
                            strValueOf = String.valueOf(c18016a.f66589b);
                            strValueOf.getClass();
                            if (!strValueOf.equals("4")) {
                            }
                        }
                    }
                    Context context22 = this.f66450a.getContext();
                    int i1122 = this.f66453d;
                    ArrayList arrayList222 = new ArrayList();
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(AbstractC19247k.m78322a(context22, "myoffer_guide2click_container", "id"));
                    View viewFindViewById322 = viewGroup.findViewById(AbstractC19247k.m78322a(context22, "myoffer_guide2click_mask", "id"));
                    viewFindViewById = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_rl_root", "id"));
                    if (viewFindViewById == null) {
                    }
                    if ((i2 & 16) != 16) {
                    }
                    if ((i4 & 1) == 1) {
                    }
                    if ((i4 & 2) == 2) {
                    }
                    if ((i4 & 4) == 4) {
                    }
                    if (relativeLayout != null) {
                    }
                    if (relativeLayout != null) {
                    }
                    if ((i4 & 64) == 64) {
                    }
                    if ((i4 & 128) == 128) {
                    }
                    if ((i4 & 256) == 256) {
                    }
                    this.f66454e = arrayList;
                    this.f66456g = m76934c(this.f66453d);
                    if (arrayList.size() <= 0) {
                    }
                    if (c17976z == null) {
                    }
                    break;
            }
        } else {
            i2 = AbstractC19080z.m77987a(c18016a) ? 1 : i2;
            Context context222 = this.f66450a.getContext();
            int i11222 = this.f66453d;
            ArrayList arrayList2222 = new ArrayList();
            relativeLayout = (RelativeLayout) viewGroup.findViewById(AbstractC19247k.m78322a(context222, "myoffer_guide2click_container", "id"));
            View viewFindViewById3222 = viewGroup.findViewById(AbstractC19247k.m78322a(context222, "myoffer_guide2click_mask", "id"));
            viewFindViewById = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_rl_root", "id"));
            if (viewFindViewById == null) {
            }
            if ((i2 & 16) != 16) {
            }
            if ((i4 & 1) == 1) {
            }
            if ((i4 & 2) == 2) {
            }
            if ((i4 & 4) == 4) {
            }
            if (relativeLayout != null) {
            }
            if (relativeLayout != null) {
            }
            if ((i4 & 64) == 64) {
            }
            if ((i4 & 128) == 128) {
            }
            if ((i4 & 256) == 256) {
            }
            this.f66454e = arrayList;
            this.f66456g = m76934c(this.f66453d);
            if (arrayList.size() <= 0) {
            }
            if (c17976z == null) {
            }
        }
        i2 = i10;
        Context context2222 = this.f66450a.getContext();
        int i112222 = this.f66453d;
        ArrayList arrayList22222 = new ArrayList();
        relativeLayout = (RelativeLayout) viewGroup.findViewById(AbstractC19247k.m78322a(context2222, "myoffer_guide2click_container", "id"));
        View viewFindViewById32222 = viewGroup.findViewById(AbstractC19247k.m78322a(context2222, "myoffer_guide2click_mask", "id"));
        viewFindViewById = viewGroup.findViewById(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_rl_root", "id"));
        if (viewFindViewById == null) {
        }
        if ((i2 & 16) != 16) {
        }
        if ((i4 & 1) == 1) {
        }
        if ((i4 & 2) == 2) {
        }
        if ((i4 & 4) == 4) {
        }
        if (relativeLayout != null) {
        }
        if (relativeLayout != null) {
        }
        if ((i4 & 64) == 64) {
        }
        if ((i4 & 128) == 128) {
        }
        if ((i4 & 256) == 256) {
        }
        this.f66454e = arrayList;
        this.f66456g = m76934c(this.f66453d);
        if (arrayList.size() <= 0) {
        }
        if (c17976z == null) {
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract ViewGroup.LayoutParams mo76930a();

    /* JADX INFO: renamed from: a */
    public final void m76931a(int i) {
        if ((i == 103 || i == 118) && !this.f66456g && !AbstractC19080z.m77992b(this.f66451b, this.f66452c)) {
            int iM77985a = AbstractC19080z.m77985a(this.f66452c, this.f66450a.getContext());
            AbstractC18074c abstractC18074c = this.f66451b;
            C18016a c18016a = this.f66452c;
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            AbstractC19029h.m77924a(abstractC18074c, c18016a, iM77985a, false, 0, "", 0, abstractC18075d != null ? abstractC18075d.f66835N0 : 1);
        }
        m76933b(i);
    }

    /* JADX INFO: renamed from: b */
    public final void m76933b(int i) {
        ArrayList arrayList = this.f66454e;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        C19202e.m78157a().getClass();
        if (!C19202e.m78158b()) {
            C19202e.m78157a().m78162a(new RunnableC17947b(this, i));
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = this.f66455f;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put("key_has_endcard_improve", Boolean.valueOf(this.f66456g));
        Iterator it = this.f66454e.iterator();
        while (it.hasNext()) {
            ((AbstractC17955f) it.next()).mo76936a(i, map);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cc, code lost:
    
        if (r0.f66908m0 == 1) goto L15;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76934c(int i) {
        if (i == 2) {
            return this.f66452c.f66605r.f66835N0 == 5;
        }
        if (i != 1) {
            return false;
        }
        C18016a c18016a = this.f66452c;
        int i2 = c18016a.f66605r.f66835N0;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            boolean zM77416c = !AbstractC19080z.m77992b(this.f66451b, c18016a);
            AbstractC18075d abstractC18075d = this.f66452c.f66605r;
            if (abstractC18075d.f66835N0 == 4 && zM77416c) {
                if (TextUtils.isEmpty(abstractC18075d.f66868Y0)) {
                    zM77416c = false;
                } else {
                    C18479n c18479nM77464a = C18479n.m77464a();
                    String strM78314b = AbstractC19245i.m78314b(this.f66452c.f66605r.f66868Y0);
                    c18479nM77464a.getClass();
                    zM77416c = TextUtils.isEmpty(strM78314b) ? false : new File(c18479nM77464a.m77471b(3, strM78314b)).exists();
                    String str = this.f66452c.f66605r.f66868Y0;
                }
            }
            if (zM77416c) {
                if (this.f66452c.f66605r.f66835N0 == 3) {
                    zM77416c = C18444d.m77410a().m77416c(C4522b.d.f10987a);
                }
                if (this.f66452c.f66605r.f66835N0 == 2) {
                    zM77416c = C18444d.m77410a().m77416c(C4522b.d.f10995i);
                }
                if (this.f66452c.f66605r.f66835N0 == 4) {
                    zM77416c = C18444d.m77410a().m77416c(C4522b.d.f11002p);
                }
            }
            if (zM77416c && TextUtils.equals(String.valueOf(this.f66452c.f66589b), "1") && TextUtils.isEmpty(this.f66451b.f66777i)) {
                AbstractC18075d abstractC18075d2 = this.f66452c.f66605r;
                if (abstractC18075d2.f66905l0 == 1) {
                    zM77416c = false;
                }
            }
            return zM77416c;
        }
        if (i2 == 5) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m76932a(HashMap map) {
        if (map != null) {
            this.f66455f.putAll(map);
        }
    }
}
