package com.byazt.p430ib;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.p215e.C5263b;
import com.byazt.p262an.C7020dt;
import com.byazt.p499lf.C8784vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.LongCompanionObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.ib.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public final class C8248l {

    /* JADX INFO: renamed from: fo */
    public final boolean f36057fo;

    /* JADX INFO: renamed from: g */
    public final String f36058g;

    /* JADX INFO: renamed from: i */
    public final String f36059i;

    /* JADX INFO: renamed from: ju */
    public final boolean f36060ju;

    /* JADX INFO: renamed from: l */
    public final boolean f36061l;

    /* JADX INFO: renamed from: mj */
    public final long f36062mj;

    /* JADX INFO: renamed from: w */
    public final String f36063w;

    /* JADX INFO: renamed from: y */
    public final String f36064y;

    /* JADX INFO: renamed from: z */
    public final boolean f36065z;

    /* JADX INFO: renamed from: vf */
    public static final Pattern f36056vf = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: a */
    public static final Pattern f36053a = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: t */
    public static final Pattern f36055t = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: dt */
    public static final Pattern f36054dt = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    private C8248l(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f36059i = str;
        this.f36063w = str2;
        this.f36062mj = j;
        this.f36064y = str3;
        this.f36058g = str4;
        this.f36057fo = z;
        this.f36065z = z2;
        this.f36060ju = z3;
        this.f36061l = z4;
    }

    /* JADX INFO: renamed from: vf */
    public String m37475vf() {
        return this.f36059i;
    }

    /* JADX INFO: renamed from: a */
    public String m37474a() {
        return this.f36063w;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m37473vf(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C9649t.m46141t(str);
    }

    /* JADX INFO: renamed from: vf */
    public static C8248l m37471vf(C8260tn c8260tn, String str) {
        return m37470vf(System.currentTimeMillis(), c8260tn, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1 A[PHI: r0
  0x00c1: PHI (r0v16 long) = (r0v2 long), (r0v6 long) binds: [B:41:0x00bf, B:52:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8248l m37470vf(long j, C8260tn c8260tn, String str) {
        long j2;
        C8248l c8248l;
        String str2;
        String str3;
        int length = str.length();
        char c = DinamicTokenizer.TokenSEM;
        int iM46144vf = C9649t.m46144vf(str, 0, length, DinamicTokenizer.TokenSEM);
        char c2 = C3734a.f5362h;
        int iM46144vf2 = C9649t.m46144vf(str, 0, iM46144vf, C3734a.f5362h);
        if (iM46144vf2 == iM46144vf) {
            return null;
        }
        String strM46140t = C9649t.m46140t(str, 0, iM46144vf2);
        if (strM46140t.isEmpty() || C9649t.m46134a(strM46140t) != -1) {
            return null;
        }
        String strM46140t2 = C9649t.m46140t(str, iM46144vf2 + 1, iM46144vf);
        if (C9649t.m46134a(strM46140t2) != -1) {
            return null;
        }
        int i = iM46144vf + 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        String strM37466a = null;
        boolean z4 = true;
        long jM37468vf = -1;
        long jM37469vf = 253402300799999L;
        String str4 = null;
        while (i < length) {
            int iM46144vf3 = C9649t.m46144vf(str, i, length, c);
            int iM46144vf4 = C9649t.m46144vf(str, i, iM46144vf3, c2);
            String strM46140t3 = C9649t.m46140t(str, i, iM46144vf4);
            String strM46140t4 = iM46144vf4 < iM46144vf3 ? C9649t.m46140t(str, iM46144vf4 + 1, iM46144vf3) : "";
            if ("expires".equalsIgnoreCase(strM46140t3)) {
                try {
                    jM37469vf = m37469vf(strM46140t4, 0, strM46140t4.length());
                    z3 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if ("max-age".equalsIgnoreCase(strM46140t3)) {
                jM37468vf = m37468vf(strM46140t4);
                z3 = true;
            } else if (C5263b.a.f18272H.equalsIgnoreCase(strM46140t3)) {
                strM37466a = m37466a(strM46140t4);
                z4 = false;
            } else if (FileProvider.ATTR_PATH.equalsIgnoreCase(strM46140t3)) {
                str4 = strM46140t4;
            } else if ("secure".equalsIgnoreCase(strM46140t3)) {
                z = true;
            } else if ("httponly".equalsIgnoreCase(strM46140t3)) {
                z2 = true;
            }
            i = iM46144vf3 + 1;
            c = DinamicTokenizer.TokenSEM;
            c2 = C3734a.f5362h;
        }
        long j3 = Long.MIN_VALUE;
        if (jM37468vf != Long.MIN_VALUE) {
            if (jM37468vf != -1) {
                j3 = j + (jM37468vf <= 9223372036854775L ? jM37468vf * 1000 : LongCompanionObject.MAX_VALUE);
                j2 = (j3 < j || j3 > 253402300799999L) ? 253402300799999L : j3;
            } else {
                j2 = jM37469vf;
            }
        }
        String strM37615mj = c8260tn.m37615mj();
        if (strM37466a == null) {
            str2 = strM37615mj;
            c8248l = null;
        } else {
            if (!m37473vf(strM37615mj, strM37466a)) {
                return null;
            }
            c8248l = null;
            str2 = strM37466a;
        }
        if (strM37615mj.length() != str2.length() && C8784vf.m40882vf().m40885vf(str2) == null) {
            return c8248l;
        }
        String strSubstring = "/";
        if (str4 == null || !str4.startsWith("/")) {
            String strM37610g = c8260tn.m37610g();
            int iLastIndexOf = strM37610g.lastIndexOf(47);
            if (iLastIndexOf != 0) {
                strSubstring = strM37610g.substring(0, iLastIndexOf);
            }
            str3 = strSubstring;
        } else {
            str3 = str4;
        }
        return new C8248l(strM46140t, strM46140t2, j2, str2, str3, z, z2, z4, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m37469vf(String str, int i, int i2) {
        int iM37467vf = m37467vf(str, i, i2, false);
        Matcher matcher = f36054dt.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iIndexOf = -1;
        int i6 = -1;
        int i7 = -1;
        while (iM37467vf < i2) {
            int iM37467vf2 = m37467vf(str, iM37467vf + 1, i2, true);
            matcher.region(iM37467vf, iM37467vf2);
            if (i4 == -1 && matcher.usePattern(f36054dt).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i6 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f36055t).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern = f36053a;
                if (matcher.usePattern(pattern).matches()) {
                    iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i3 == -1 && matcher.usePattern(f36056vf).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            }
            iM37467vf = m37467vf(str, iM37467vf2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 <= 0 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(C9649t.f43299mj);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX INFO: renamed from: vf */
    private static int m37467vf(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: vf */
    private static long m37468vf(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                if (str.startsWith("-")) {
                    return Long.MIN_VALUE;
                }
                return LongCompanionObject.MAX_VALUE;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m37466a(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strM46149vf = C9649t.m46149vf(str);
        if (strM46149vf != null) {
            return strM46149vf;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: vf */
    public static List<C8248l> m37472vf(C8260tn c8260tn, C8246jq c8246jq) {
        List<String> listM37453a = c8246jq.m37453a("Set-Cookie");
        int size = listM37453a.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            C8248l c8248lM37471vf = m37471vf(c8260tn, listM37453a.get(i));
            if (c8248lM37471vf != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c8248lM37471vf);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String toString() {
        return m37476vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public String m37476vf(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f36059i);
        sb.append(C3734a.f5362h);
        sb.append(this.f36063w);
        if (this.f36061l) {
            if (this.f36062mj == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(C7020dt.m26980vf(new Date(this.f36062mj)));
            }
        }
        if (!this.f36060ju) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f36064y);
        }
        sb.append("; path=");
        sb.append(this.f36058g);
        if (this.f36057fo) {
            sb.append("; secure");
        }
        if (this.f36065z) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8248l)) {
            return false;
        }
        C8248l c8248l = (C8248l) obj;
        return c8248l.f36059i.equals(this.f36059i) && c8248l.f36063w.equals(this.f36063w) && c8248l.f36064y.equals(this.f36064y) && c8248l.f36058g.equals(this.f36058g) && c8248l.f36062mj == this.f36062mj && c8248l.f36057fo == this.f36057fo && c8248l.f36065z == this.f36065z && c8248l.f36061l == this.f36061l && c8248l.f36060ju == this.f36060ju;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f36059i.hashCode() + 527) * 31) + this.f36063w.hashCode()) * 31) + this.f36064y.hashCode()) * 31) + this.f36058g.hashCode()) * 31;
        long j = this.f36062mj;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f36057fo ? 1 : 0)) * 31) + (!this.f36065z ? 1 : 0)) * 31) + (!this.f36061l ? 1 : 0)) * 31) + (!this.f36060ju ? 1 : 0);
    }
}
