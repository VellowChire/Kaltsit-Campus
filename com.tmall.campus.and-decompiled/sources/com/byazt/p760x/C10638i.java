package com.byazt.p760x;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.byazt.x.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1291, 73})
public class C10638i implements Serializable, Comparable<C10638i> {

    /* JADX INFO: renamed from: a */
    public DateFormat f48482a;

    /* JADX INFO: renamed from: vf */
    public final long f48483vf;

    public C10638i(long j) {
        this.f48483vf = j;
    }

    /* JADX INFO: renamed from: vf */
    public long m51895vf() {
        return this.f48483vf;
    }

    /* JADX INFO: renamed from: a */
    public long m51891a() {
        return m51889vf(this.f48483vf);
    }

    /* JADX INFO: renamed from: t */
    public Date m51893t() {
        return new Date(m51889vf(this.f48483vf));
    }

    /* JADX INFO: renamed from: vf */
    public static long m51889vf(long j) {
        long j2 = j >>> 32;
        return ((j2 & 4294967295L) * 1000) + ((j2 & 2147483648L) == 0 ? 2085978496000L : -2208988800000L) + Math.round(((j & 4294967295L) * 1000.0d) / 4.294967296E9d);
    }

    /* JADX INFO: renamed from: a */
    public static C10638i m51885a(long j) {
        return new C10638i(m51888t(j));
    }

    /* JADX INFO: renamed from: dt */
    public static C10638i m51886dt() {
        return m51885a(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: t */
    public static long m51888t(long j) {
        boolean z = j < 2085978496000L;
        long j2 = j - (z ? -2208988800000L : 2085978496000L);
        long j3 = j2 / 1000;
        long j4 = ((j2 % 1000) * 4294967296L) / 1000;
        if (z) {
            j3 |= 2147483648L;
        }
        return j4 | (j3 << 32);
    }

    public int hashCode() {
        long j = this.f48483vf;
        return (int) (j ^ (j >>> 32));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C10638i) && this.f48483vf == ((C10638i) obj).m51895vf();
    }

    public String toString() {
        return m51887dt(this.f48483vf);
    }

    /* JADX INFO: renamed from: vf */
    private static void m51890vf(StringBuilder sb, long j) {
        String hexString = Long.toHexString(j);
        for (int length = hexString.length(); length < 8; length++) {
            sb.append('0');
        }
        sb.append(hexString);
    }

    /* JADX INFO: renamed from: dt */
    public static String m51887dt(long j) {
        StringBuilder sb = new StringBuilder();
        m51890vf(sb, (j >>> 32) & 4294967295L);
        sb.append('.');
        m51890vf(sb, j & 4294967295L);
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public String m51892i() {
        if (this.f48482a == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, MMM dd yyyy HH:mm:ss.SSS", Locale.US);
            this.f48482a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
        }
        return this.f48482a.format(m51893t());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C10638i c10638i) {
        long j = this.f48483vf;
        long j2 = c10638i.f48483vf;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
