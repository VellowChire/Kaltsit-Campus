package com.smartdigimkt.p1424v4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.v4.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19117j {

    /* JADX INFO: renamed from: o */
    public static C19117j f70409o;

    /* JADX INFO: renamed from: a */
    public C19115h f70410a;

    /* JADX INFO: renamed from: b */
    public final HashMap f70411b = new HashMap();

    /* JADX INFO: renamed from: c */
    public long f70412c;

    /* JADX INFO: renamed from: d */
    public int f70413d;

    /* JADX INFO: renamed from: e */
    public long f70414e;

    /* JADX INFO: renamed from: f */
    public int f70415f;

    /* JADX INFO: renamed from: g */
    public long f70416g;

    /* JADX INFO: renamed from: h */
    public int f70417h;

    /* JADX INFO: renamed from: i */
    public long f70418i;

    /* JADX INFO: renamed from: j */
    public int f70419j;

    /* JADX INFO: renamed from: k */
    public boolean f70420k;

    /* JADX INFO: renamed from: l */
    public boolean f70421l;

    /* JADX INFO: renamed from: m */
    public boolean f70422m;

    /* JADX INFO: renamed from: n */
    public String f70423n;

    public C19117j() {
        try {
            Context contextM78225d = C19229g.m78213f().m78225d();
            if (contextM78225d != null) {
                String strM78366b = AbstractC19261y.m78366b(contextM78225d, "interaction_control", "last_save_date");
                String strM78062a = m78062a(System.currentTimeMillis());
                if (TextUtils.equals(strM78366b, strM78062a)) {
                    String strM78366b2 = AbstractC19261y.m78366b(contextM78225d, "interaction_control", "daily_count_day");
                    if (!TextUtils.isEmpty(strM78366b2)) {
                        strM78366b = strM78366b2;
                    }
                    if (TextUtils.equals(strM78366b, strM78062a)) {
                        this.f70412c = AbstractC19261y.m78363a(contextM78225d, "interaction_control", "sp_cross_last_time");
                        this.f70413d = AbstractC19261y.m78362a(contextM78225d, "interaction_control", "sp_cross_daily_count", 0);
                        this.f70414e = AbstractC19261y.m78363a(contextM78225d, "interaction_control", "sp_shake_last_time");
                        this.f70415f = AbstractC19261y.m78362a(contextM78225d, "interaction_control", "sp_shake_daily_count", 0);
                        this.f70416g = AbstractC19261y.m78363a(contextM78225d, "interaction_control", "sp_swipe_last_time");
                        this.f70417h = AbstractC19261y.m78362a(contextM78225d, "interaction_control", "sp_swipe_daily_count", 0);
                        this.f70418i = AbstractC19261y.m78363a(contextM78225d, "interaction_control", "sp_twist_last_time");
                        this.f70419j = AbstractC19261y.m78362a(contextM78225d, "interaction_control", "sp_twist_daily_count", 0);
                        this.f70423n = strM78062a;
                    } else {
                        m78068c();
                    }
                } else {
                    m78068c();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C19117j m78063b() {
        try {
            if (f70409o == null) {
                synchronized (C19117j.class) {
                    try {
                        if (f70409o == null) {
                            f70409o = new C19117j();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f70409o;
    }

    /* JADX INFO: renamed from: a */
    public final void m78064a(C19118k c19118k) {
        Object objValueOf;
        try {
            Objects.toString(c19118k.f70424a);
            C19115h c19115h = c19118k.f70424a;
            this.f70410a = c19115h;
            Objects.toString(c19115h);
            ArrayList arrayList = c19118k.f70425b;
            if (arrayList != null) {
                arrayList.size();
            }
            ArrayList<C19114g> arrayList2 = c19118k.f70425b;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                this.f70411b.clear();
                for (C19114g c19114g : arrayList2) {
                    this.f70411b.put(Integer.valueOf(c19114g.f70401a), c19114g);
                    c19114g.toString();
                }
            }
            C19115h c19115h2 = this.f70410a;
            if (c19115h2 != null) {
                boolean z = true;
                if (c19115h2.f70405a != 1) {
                    z = false;
                }
                objValueOf = Boolean.valueOf(z);
            } else {
                objValueOf = "null";
            }
            objValueOf.toString();
            this.f70411b.size();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m78068c() {
        try {
            this.f70412c = 0L;
            this.f70413d = 0;
            this.f70414e = 0L;
            this.f70415f = 0;
            this.f70416g = 0L;
            this.f70417h = 0;
            this.f70418i = 0L;
            this.f70419j = 0;
            this.f70423n = m78062a(System.currentTimeMillis());
            C19202e.m78157a().m78161a(new C19116i(this), 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m78067b(int i) {
        int i2;
        int i3 = 0;
        try {
            if (i == 1) {
                i2 = this.f70415f;
            } else if (i == 2) {
                i2 = this.f70417h;
            } else {
                if (i != 3) {
                    return 0;
                }
                i2 = this.f70419j;
            }
            i3 = i2;
            return i3;
        } catch (Throwable unused) {
            return i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if ((((int) (java.lang.Math.random() * 100.0d)) + 1) <= r2) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #1 {all -> 0x006b, blocks: (B:18:0x0035, B:25:0x0043, B:19:0x0038, B:20:0x003b), top: B:81:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:3:0x0001, B:5:0x000d, B:8:0x0016, B:10:0x0024, B:12:0x0029, B:33:0x0056, B:35:0x005a, B:36:0x005d, B:38:0x0061, B:39:0x0064, B:41:0x0068, B:56:0x0086, B:67:0x009d, B:70:0x00a8, B:73:0x00b1, B:47:0x0072, B:49:0x0076, B:50:0x0079, B:52:0x007d, B:53:0x0080, B:55:0x0084, B:7:0x0013), top: B:80:0x0001 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m78066a(int i) {
        long j;
        boolean z;
        try {
            String strM78062a = m78062a(System.currentTimeMillis());
            String str = this.f70423n;
            if (str == null || !TextUtils.equals(str, strM78062a)) {
                m78068c();
            }
            C19114g c19114g = (C19114g) this.f70411b.get(Integer.valueOf(i));
            if (c19114g == null) {
                return m78065a();
            }
            int i2 = c19114g.f70402b;
            try {
                if (i == 1) {
                    z = this.f70420k;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            z = this.f70422m;
                        }
                        if (i2 > 0) {
                        }
                        if (i == 1) {
                            if (i != 2) {
                                if (i == 3 && !this.f70422m) {
                                    this.f70422m = true;
                                }
                            } else if (!this.f70421l) {
                                this.f70421l = true;
                            }
                        } else if (!this.f70420k) {
                            this.f70420k = true;
                        }
                        return false;
                    }
                    z = this.f70421l;
                }
                if (!z) {
                    if (i2 > 0) {
                    }
                    if (i == 1) {
                    }
                    return false;
                }
            } catch (Throwable unused) {
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && !this.f70422m) {
                        this.f70422m = true;
                    }
                } else if (!this.f70421l) {
                    this.f70421l = true;
                }
            } else if (!this.f70420k) {
                this.f70420k = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            if (i == 1) {
                j = this.f70414e;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        j = this.f70418i;
                    }
                    return jCurrentTimeMillis - j2 < c19114g.f70403c * 1000 && m78067b(i) < c19114g.f70404d && m78065a();
                }
                j = this.f70416g;
            }
            j2 = j;
            if (jCurrentTimeMillis - j2 < c19114g.f70403c * 1000) {
                return false;
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m78065a() {
        try {
            C19115h c19115h = this.f70410a;
            if (c19115h != null && c19115h.f70405a == 1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19115h c19115h2 = this.f70410a;
                if (jCurrentTimeMillis - this.f70412c < c19115h2.f70406b * 1000) {
                    return false;
                }
                if (this.f70413d >= c19115h2.f70407c) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m78062a(long j) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            return String.format("%04d%02d%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
        } catch (Throwable unused) {
            return "19700101";
        }
    }
}
