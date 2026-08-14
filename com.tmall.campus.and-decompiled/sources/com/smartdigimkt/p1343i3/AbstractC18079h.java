package com.smartdigimkt.p1343i3;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.i3.h */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18079h extends AbstractC18074c {

    /* JADX INFO: renamed from: e0 */
    public long f67000e0;

    /* JADX INFO: renamed from: f0 */
    public String f67001f0;

    /* JADX INFO: renamed from: g0 */
    public int f67002g0;

    /* JADX INFO: renamed from: h0 */
    public String f67003h0;

    /* JADX INFO: renamed from: i0 */
    public C18081j f67004i0;

    /* JADX INFO: renamed from: j0 */
    public String f67005j0;

    /* JADX INFO: renamed from: k0 */
    public int f67006k0;

    /* JADX INFO: renamed from: l0 */
    public int f67007l0;

    /* JADX INFO: renamed from: m0 */
    public int f67008m0;

    /* JADX INFO: renamed from: n0 */
    public int f67009n0;

    /* JADX INFO: renamed from: o0 */
    public String f67010o0;

    /* JADX INFO: renamed from: p0 */
    public String f67011p0;

    /* JADX INFO: renamed from: q0 */
    public int f67012q0;

    /* JADX INFO: renamed from: r0 */
    public int f67013r0;

    /* JADX INFO: renamed from: s0 */
    public long f67014s0;

    /* JADX INFO: renamed from: t0 */
    public String f67015t0 = "";

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ ArrayList mo77073a(AbstractC18075d abstractC18075d, boolean z) {
        return m77162a((C18080i) abstractC18075d);
    }

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: b */
    public final ArrayList mo77077b(AbstractC18075d abstractC18075d) {
        C18080i c18080i = (C18080i) abstractC18075d;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(c18080i.f66871a + "", "2") && this.f67002g0 == 3 && !TextUtils.isEmpty(this.f66773e)) {
            arrayList.add(this.f66773e);
        }
        if (TextUtils.equals(String.valueOf(c18080i.f66871a), "4") && 1 != this.f67002g0 && !TextUtils.isEmpty(this.f66773e)) {
            arrayList.add(this.f66773e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m77164k() {
        return System.currentTimeMillis() >= this.f67014s0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0136  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m77162a(C18080i c18080i) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c18080i.f66871a), "0") && !TextUtils.isEmpty(this.f66777i)) {
            arrayList.add(this.f66777i);
        }
        if (!TextUtils.equals(String.valueOf(c18080i.f66871a), "1")) {
            z = true;
        } else if (m77085j()) {
            z = true;
            if (TextUtils.isEmpty(this.f66777i)) {
                if (c18080i.f66905l0 != 1 && c18080i.f66908m0 <= 0) {
                    stringBuffer.append("video_u,");
                } else if (c18080i.f66908m0 != 1) {
                    if (TextUtils.isEmpty(this.f66774f)) {
                        stringBuffer.append("full_u,");
                    } else if (!arrayList.contains(this.f66774f)) {
                        arrayList.add(this.f66774f);
                    }
                }
                z = false;
            } else {
                arrayList.add(this.f66777i);
            }
        } else {
            if (!TextUtils.isEmpty(this.f66773e)) {
                arrayList.add(this.f66773e);
            }
            if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
                z = false;
                if (TextUtils.isEmpty(this.f66777i)) {
                }
            } else {
                arrayList.add(this.f66774f);
                z = true;
                if (TextUtils.isEmpty(this.f66777i)) {
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c18080i.f66871a), "3")) {
            if (!m77085j()) {
                if (!TextUtils.isEmpty(this.f66773e)) {
                    arrayList.add(this.f66773e);
                }
                if (TextUtils.isEmpty(this.f66774f)) {
                    stringBuffer.append("full_u,");
                    z = false;
                } else {
                    arrayList.add(this.f66774f);
                }
            }
            if (m77082g() && this.f66782n == 1) {
                arrayList.add(this.f66777i);
            }
        }
        if (TextUtils.equals(c18080i.f66871a + "", "2")) {
            int i = this.f67002g0;
            if (i != 1) {
                if (i == 2) {
                    if (TextUtils.isEmpty(this.f67003h0)) {
                        stringBuffer.append("img_list,");
                        z = false;
                    }
                } else if (i != 3) {
                    if (i == 4) {
                    }
                } else if (!TextUtils.isEmpty(this.f66777i)) {
                    arrayList.add(this.f66777i);
                    if (!TextUtils.isEmpty(this.f66774f)) {
                        arrayList.add(this.f66774f);
                    }
                } else if (TextUtils.isEmpty(this.f66774f)) {
                    stringBuffer.append("full_u,");
                    z = false;
                } else {
                    arrayList.add(this.f66774f);
                }
            } else if (!TextUtils.isEmpty(this.f66777i)) {
                arrayList.add(this.f66777i);
                if (!TextUtils.isEmpty(this.f66774f)) {
                    arrayList.add(this.f66774f);
                }
            } else if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.f66774f);
            }
        }
        if (TextUtils.equals(String.valueOf(c18080i.f66871a), "4")) {
            if (!TextUtils.isEmpty(this.f66777i)) {
                arrayList.add(this.f66777i);
                if (!TextUtils.isEmpty(this.f66774f)) {
                    arrayList.add(this.f66774f);
                }
            } else if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
            } else {
                arrayList.add(this.f66774f);
            }
            if (z) {
            }
        } else if (z) {
            return arrayList;
        }
        this.f67015t0 = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: a */
    public String mo76846a() {
        return this.f67015t0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77163a(boolean z, boolean z2) {
        return z ? z2 ? this.f67006k0 == 1 : this.f67007l0 == 1 : z2 ? this.f67008m0 == 1 : this.f67009n0 == 1;
    }
}
