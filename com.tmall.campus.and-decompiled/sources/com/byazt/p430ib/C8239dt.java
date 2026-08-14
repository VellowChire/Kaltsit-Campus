package com.byazt.p430ib;

import com.byazt.p262an.C7023i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.byazt.ib.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 71})
public final class C8239dt {

    /* JADX INFO: renamed from: dt */
    public final boolean f36001dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f36002fo;

    /* JADX INFO: renamed from: g */
    public final boolean f36003g;

    /* JADX INFO: renamed from: h */
    public final boolean f36004h;

    /* JADX INFO: renamed from: i */
    public final boolean f36005i;

    /* JADX INFO: renamed from: ju */
    public final boolean f36006ju;

    /* JADX INFO: renamed from: l */
    public final int f36007l;

    /* JADX INFO: renamed from: lg */
    public final boolean f36008lg;

    /* JADX INFO: renamed from: mj */
    public final int f36009mj;

    /* JADX INFO: renamed from: t */
    public String f36010t;

    /* JADX INFO: renamed from: w */
    public final int f36011w;

    /* JADX INFO: renamed from: y */
    public final boolean f36012y;

    /* JADX INFO: renamed from: z */
    public final int f36013z;

    /* JADX INFO: renamed from: vf */
    public static final C8239dt f36000vf = new vf().m37415vf().m37414t();

    /* JADX INFO: renamed from: a */
    public static final C8239dt f35999a = new vf().m37413a().m37416vf(Integer.MAX_VALUE, TimeUnit.SECONDS).m37414t();

    private C8239dt(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f36001dt = z;
        this.f36005i = z2;
        this.f36011w = i;
        this.f36009mj = i2;
        this.f36012y = z3;
        this.f36003g = z4;
        this.f36002fo = z5;
        this.f36013z = i3;
        this.f36007l = i4;
        this.f36006ju = z6;
        this.f36004h = z7;
        this.f36008lg = z8;
        this.f36010t = str;
    }

    public C8239dt(vf vfVar) {
        this.f36001dt = vfVar.f36019vf;
        this.f36005i = vfVar.f36014a;
        this.f36011w = vfVar.f36018t;
        this.f36009mj = -1;
        this.f36012y = false;
        this.f36003g = false;
        this.f36002fo = false;
        this.f36013z = vfVar.f36015dt;
        this.f36007l = vfVar.f36016i;
        this.f36006ju = vfVar.f36020w;
        this.f36004h = vfVar.f36017mj;
        this.f36008lg = vfVar.f36021y;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37410vf() {
        return this.f36001dt;
    }

    /* JADX INFO: renamed from: a */
    public boolean m37403a() {
        return this.f36005i;
    }

    /* JADX INFO: renamed from: t */
    public int m37409t() {
        return this.f36011w;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m37404dt() {
        return this.f36012y;
    }

    /* JADX INFO: renamed from: i */
    public boolean m37407i() {
        return this.f36003g;
    }

    /* JADX INFO: renamed from: w */
    public boolean m37411w() {
        return this.f36002fo;
    }

    /* JADX INFO: renamed from: mj */
    public int m37408mj() {
        return this.f36013z;
    }

    /* JADX INFO: renamed from: y */
    public int m37412y() {
        return this.f36007l;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37406g() {
        return this.f36006ju;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m37405fo() {
        return this.f36008lg;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8239dt m37401vf(C8246jq c8246jq) {
        int i;
        int iM26999vf;
        String strTrim;
        C8246jq c8246jq2 = c8246jq;
        int iM37455vf = c8246jq.m37455vf();
        int i2 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iM26994a = -1;
        int iM26994a2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iM26994a3 = -1;
        int iM26994a4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i2 < iM37455vf) {
            String strM37456vf = c8246jq2.m37456vf(i2);
            String strM37452a = c8246jq2.m37452a(i2);
            if (!"Cache-Control".equalsIgnoreCase(strM37456vf)) {
                if (!"Pragma".equalsIgnoreCase(strM37456vf)) {
                    i2++;
                    c8246jq2 = c8246jq;
                }
            } else {
                if (str == null) {
                    str = strM37452a;
                }
                for (i = 0; i < strM37452a.length(); i = iM26999vf) {
                    int iM26999vf2 = C7023i.m26999vf(strM37452a, i, "=,;");
                    String strTrim2 = strM37452a.substring(i, iM26999vf2).trim();
                    if (iM26999vf2 == strM37452a.length() || strM37452a.charAt(iM26999vf2) == ',' || strM37452a.charAt(iM26999vf2) == ';') {
                        iM26999vf = iM26999vf2 + 1;
                        strTrim = null;
                    } else {
                        int iM26998vf = C7023i.m26998vf(strM37452a, iM26999vf2 + 1);
                        if (iM26998vf < strM37452a.length() && strM37452a.charAt(iM26998vf) == '\"') {
                            int i3 = iM26998vf + 1;
                            int iM26999vf3 = C7023i.m26999vf(strM37452a, i3, "\"");
                            strTrim = strM37452a.substring(i3, iM26999vf3);
                            iM26999vf = iM26999vf3 + 1;
                        } else {
                            iM26999vf = C7023i.m26999vf(strM37452a, iM26998vf, ",;");
                            strTrim = strM37452a.substring(iM26998vf, iM26999vf).trim();
                        }
                    }
                    if (HttpHeaderConstant.NO_CACHE.equalsIgnoreCase(strTrim2)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                        iM26994a = C7023i.m26994a(strTrim, -1);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                        iM26994a2 = C7023i.m26994a(strTrim, -1);
                    } else if ("private".equalsIgnoreCase(strTrim2)) {
                        z4 = true;
                    } else if (AtomString.ATOM_public.equalsIgnoreCase(strTrim2)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                        iM26994a3 = C7023i.m26994a(strTrim, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                        iM26994a4 = C7023i.m26994a(strTrim, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                        z9 = true;
                    }
                }
                i2++;
                c8246jq2 = c8246jq;
            }
            z = false;
            while (i < strM37452a.length()) {
            }
            i2++;
            c8246jq2 = c8246jq;
        }
        return new C8239dt(z2, z3, iM26994a, iM26994a2, z4, z5, z6, iM26994a3, iM26994a4, z7, z8, z9, !z ? null : str);
    }

    public String toString() {
        String str = this.f36010t;
        if (str != null) {
            return str;
        }
        String strM37402z = m37402z();
        this.f36010t = strM37402z;
        return strM37402z;
    }

    /* JADX INFO: renamed from: z */
    private String m37402z() {
        StringBuilder sb = new StringBuilder();
        if (this.f36001dt) {
            sb.append("no-cache, ");
        }
        if (this.f36005i) {
            sb.append("no-store, ");
        }
        if (this.f36011w != -1) {
            sb.append("max-age=");
            sb.append(this.f36011w);
            sb.append(", ");
        }
        if (this.f36009mj != -1) {
            sb.append("s-maxage=");
            sb.append(this.f36009mj);
            sb.append(", ");
        }
        if (this.f36012y) {
            sb.append("private, ");
        }
        if (this.f36003g) {
            sb.append("public, ");
        }
        if (this.f36002fo) {
            sb.append("must-revalidate, ");
        }
        if (this.f36013z != -1) {
            sb.append("max-stale=");
            sb.append(this.f36013z);
            sb.append(", ");
        }
        if (this.f36007l != -1) {
            sb.append("min-fresh=");
            sb.append(this.f36007l);
            sb.append(", ");
        }
        if (this.f36006ju) {
            sb.append("only-if-cached, ");
        }
        if (this.f36004h) {
            sb.append("no-transform, ");
        }
        if (this.f36008lg) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.byazt.ib.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 111})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public boolean f36014a;

        /* JADX INFO: renamed from: mj */
        public boolean f36017mj;

        /* JADX INFO: renamed from: vf */
        public boolean f36019vf;

        /* JADX INFO: renamed from: w */
        public boolean f36020w;

        /* JADX INFO: renamed from: y */
        public boolean f36021y;

        /* JADX INFO: renamed from: t */
        public int f36018t = -1;

        /* JADX INFO: renamed from: dt */
        public int f36015dt = -1;

        /* JADX INFO: renamed from: i */
        public int f36016i = -1;

        /* JADX INFO: renamed from: vf */
        public vf m37415vf() {
            this.f36019vf = true;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37416vf(int i, TimeUnit timeUnit) {
            if (i < 0) {
                throw new IllegalArgumentException("maxStale < 0: ".concat(String.valueOf(i)));
            }
            long seconds = timeUnit.toSeconds(i);
            this.f36015dt = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37413a() {
            this.f36020w = true;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public C8239dt m37414t() {
            return new C8239dt(this);
        }
    }
}
