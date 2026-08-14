package com.byazt.p760x;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.x.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1291, 71})
public class C10637dt {

    /* JADX INFO: renamed from: a */
    public List<String> f48476a;

    /* JADX INFO: renamed from: dt */
    public Long f48477dt;

    /* JADX INFO: renamed from: i */
    public final long f48478i;

    /* JADX INFO: renamed from: t */
    public Long f48479t;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10639t f48480vf;

    /* JADX INFO: renamed from: w */
    public boolean f48481w;

    public C10637dt(InterfaceC10639t interfaceC10639t, long j, boolean z) {
        this(interfaceC10639t, j, null, z);
    }

    public C10637dt(InterfaceC10639t interfaceC10639t, long j, List<String> list, boolean z) {
        if (interfaceC10639t == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f48478i = j;
        this.f48480vf = interfaceC10639t;
        this.f48476a = list;
        if (z) {
            m51884vf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m51884vf() {
        if (this.f48481w) {
            return;
        }
        this.f48481w = true;
        if (this.f48476a == null) {
            this.f48476a = new ArrayList();
        }
        C10638i c10638iMo51874l = this.f48480vf.mo51874l();
        long jM51891a = c10638iMo51874l.m51891a();
        C10638i c10638iMo51873ju = this.f48480vf.mo51873ju();
        long jM51891a2 = c10638iMo51873ju.m51891a();
        C10638i c10638iMo51882z = this.f48480vf.mo51882z();
        long jM51891a3 = c10638iMo51882z.m51891a();
        long j = 0;
        if (c10638iMo51874l.m51895vf() == 0) {
            if (c10638iMo51882z.m51895vf() != 0) {
                this.f48477dt = Long.valueOf(jM51891a3 - this.f48478i);
                this.f48476a.add("Error: zero orig time -- cannot compute delay");
                return;
            } else {
                this.f48476a.add("Error: zero orig time -- cannot compute delay/offset");
                return;
            }
        }
        if (c10638iMo51873ju.m51895vf() == 0 || c10638iMo51882z.m51895vf() == 0) {
            this.f48476a.add("Warning: zero rcvNtpTime or xmitNtpTime");
            long j2 = this.f48478i;
            if (jM51891a > j2) {
                this.f48476a.add("Error: OrigTime > DestRcvTime");
            } else {
                this.f48479t = Long.valueOf(j2 - jM51891a);
            }
            if (c10638iMo51873ju.m51895vf() != 0) {
                this.f48477dt = Long.valueOf(jM51891a2 - jM51891a);
                return;
            } else {
                if (c10638iMo51882z.m51895vf() != 0) {
                    this.f48477dt = Long.valueOf(jM51891a3 - this.f48478i);
                    return;
                }
                return;
            }
        }
        long j3 = this.f48478i - jM51891a;
        if (jM51891a3 < jM51891a2) {
            this.f48476a.add("Error: xmitTime < rcvTime");
        } else {
            long j4 = jM51891a3 - jM51891a2;
            if (j4 <= j3) {
                j = j3 - j4;
            } else if (j4 - j3 != 1) {
                this.f48476a.add("Warning: processing time > total network time");
            } else if (j3 != 0) {
                this.f48476a.add("Info: processing time > total network time by 1 ms -> assume zero delay");
            }
            this.f48479t = Long.valueOf(j);
            if (jM51891a > this.f48478i) {
                this.f48476a.add("Error: OrigTime > DestRcvTime");
            }
            this.f48477dt = Long.valueOf(((jM51891a2 - jM51891a) + (jM51891a3 - this.f48478i)) / 2);
        }
        j = j3;
        this.f48479t = Long.valueOf(j);
        if (jM51891a > this.f48478i) {
        }
        this.f48477dt = Long.valueOf(((jM51891a2 - jM51891a) + (jM51891a3 - this.f48478i)) / 2);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10639t m51883a() {
        return this.f48480vf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C10637dt c10637dt = (C10637dt) obj;
            if (this.f48478i == c10637dt.f48478i && this.f48480vf.equals(c10637dt.f48480vf)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f48478i) * 31) + this.f48480vf.hashCode();
    }
}
