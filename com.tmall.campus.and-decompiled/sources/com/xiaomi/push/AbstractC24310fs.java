package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.xiaomi.push.fs */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24310fs extends AbstractC24303fl {

    /* JADX INFO: renamed from: a */
    public Exception f76703a;

    /* JADX INFO: renamed from: a */
    public Socket f76704a;

    /* JADX INFO: renamed from: b */
    public XMPushService f76705b;

    /* JADX INFO: renamed from: c */
    public int f76706c;

    /* JADX INFO: renamed from: c */
    public String f76707c;

    /* JADX INFO: renamed from: d */
    public String f76708d;

    /* JADX INFO: renamed from: e */
    public volatile long f76709e;

    /* JADX INFO: renamed from: f */
    public volatile long f76710f;

    /* JADX INFO: renamed from: g */
    public volatile long f76711g;

    public AbstractC24310fs(XMPushService xMPushService, C24304fm c24304fm) {
        super(xMPushService, c24304fm);
        this.f76703a = null;
        this.f76707c = null;
        this.f76709e = 0L;
        this.f76710f = 0L;
        this.f76711g = 0L;
        this.f76705b = xMPushService;
    }

    /* JADX INFO: renamed from: a */
    public C24230cp m84934a(String str) {
        C24230cp c24230cpM84352a = C24234ct.m84345a().m84352a(str, false);
        if (!c24230cpM84352a.mo84330b()) {
            C24333go.m85056a(new RunnableC24313fv(this, str));
        }
        return c24230cpM84352a;
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: a */
    public String mo84894a() {
        return this.f76708d;
    }

    /* JADX INFO: renamed from: a */
    public Socket m84935a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84867a();

    /* JADX INFO: renamed from: a */
    public synchronized void mo84868a(int i, Exception exc) {
        if (m84903b() == 2) {
            return;
        }
        m84898a(2, i, exc);
        ((AbstractC24303fl) this).f76677a = "";
        try {
            this.f76704a.close();
        } catch (Throwable unused) {
        }
        this.f76709e = 0L;
        this.f76710f = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m84936a(C24304fm c24304fm) throws Throwable {
        m84938a(c24304fm.m84925c(), c24304fm.m84918a());
    }

    /* JADX INFO: renamed from: a */
    public void m84937a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.f76711g < 300000) {
            if (!C24198bh.m84153b(this.f76705b)) {
                return;
            }
            int i = this.f76706c + 1;
            this.f76706c = i;
            if (i < 2) {
                return;
            }
            String strMo84894a = mo84894a();
            AbstractC24090b.m83710a("max short conn time reached, sink down current host:" + strMo84894a);
            m84939a(strMo84894a, 0L, exc);
        }
        this.f76706c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02d3  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m84938a(String str, int i) throws Throwable {
        StringBuilder sb;
        boolean z;
        Iterator<String> it;
        C24230cp c24230cp;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string;
        String str8;
        String str9;
        C24230cp c24230cp2;
        String str10;
        C24230cp c24230cp3;
        String str11;
        StringBuilder sb2;
        String str12 = "|";
        this.f76703a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        Integer numM83699a = AbstractC24090b.m83699a("get bucket for host : " + str);
        numM83699a.intValue();
        C24230cp c24230cpM84934a = m84934a(str);
        AbstractC24090b.m83709a(numM83699a);
        if (c24230cpM84934a != null) {
            arrayList = c24230cpM84934a.mo84314a(true);
        }
        C24230cp c24230cpM84367d = C24234ct.m84345a().m84367d(str);
        if (c24230cpM84367d != null) {
            for (String str13 : c24230cpM84367d.mo84314a(true)) {
                if (arrayList.indexOf(str13) == -1) {
                    arrayList.add(str13);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        String str14 = "";
        if (C24169af.f76049a && C24414l.m85857b(this.f76705b)) {
            String strM85874a = C24422s.m85874a("log.tag.debug.xmsf.ip", "");
            if (!TextUtils.isEmpty(strM85874a)) {
                arrayList.clear();
                arrayList.add(strM85874a);
                AbstractC24090b.m83710a("[debug] connect ip：" + strM85874a);
            }
        }
        this.f76711g = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM84144a = C24198bh.m84144a((Context) this.f76705b);
        StringBuilder sb3 = new StringBuilder();
        int i2 = 0;
        for (Iterator<String> it2 = arrayList.iterator(); it2.hasNext(); it2 = it) {
            String next = it2.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((AbstractC24303fl) this).f76672a++;
            int i3 = i2 + 1;
            try {
                try {
                    try {
                        AbstractC24090b.m83710a("begin to connect to " + next);
                        this.f76704a = m84935a();
                        it = it2;
                    } catch (Exception e) {
                        e = e;
                        str4 = str12;
                        it = it2;
                    }
                } catch (Throwable th) {
                    th = th;
                    str4 = str12;
                    it = it2;
                }
            } catch (Exception e2) {
                e = e2;
                it = it2;
                c24230cp = c24230cpM84934a;
                str2 = strM84144a;
                str3 = str12;
                sb = sb3;
            }
            try {
                this.f76704a.connect(C24232cr.m84341a(next, i), 8000);
                AbstractC24090b.m83710a("tcp connected");
                this.f76704a.setTcpNoDelay(true);
                this.f76708d = next;
                mo84867a();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    ((AbstractC24303fl) this).f76673a = jCurrentTimeMillis2;
                    ((AbstractC24303fl) this).f76683b = strM84144a;
                    if (c24230cpM84934a != null) {
                        str5 = str14;
                        str4 = str12;
                        str6 = strM84144a;
                        sb = sb3;
                        c24230cp = c24230cpM84934a;
                        try {
                            try {
                                c24230cpM84934a.m84328b(next, jCurrentTimeMillis2, 0L);
                            } catch (Exception e3) {
                                e = e3;
                                str14 = str5;
                                next = next;
                                str2 = str6;
                                str3 = str4;
                                try {
                                    this.f76703a = e;
                                    AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.f76703a.getClass().getSimpleName());
                                    sb.append("\n");
                                    string = TextUtils.isEmpty(str14) ? next : str14 + str3 + next;
                                    C24344gz.m85107a(next, this.f76703a);
                                    if (c24230cp != null) {
                                        C24230cp c24230cp4 = c24230cp;
                                        String str15 = next;
                                        str8 = str3;
                                        c24230cp2 = c24230cp;
                                        str10 = str2;
                                        c24230cp4.m84329b(str15, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f76703a);
                                    } else {
                                        c24230cp2 = c24230cp;
                                        str8 = str3;
                                        str10 = str2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c24230cp3 = c24230cp;
                                    String str16 = str3;
                                    str11 = str2;
                                    AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                                    sb.append("SMACK: Could not connect to ");
                                    sb.append(next);
                                    sb.append(" port:");
                                    sb.append(i);
                                    sb.append(" err:");
                                    sb.append(this.f76703a.getClass().getSimpleName());
                                    sb.append("\n");
                                    if (TextUtils.isEmpty(str14)) {
                                    }
                                    C24344gz.m85107a(next, this.f76703a);
                                    if (c24230cp3 != null) {
                                    }
                                    if (!TextUtils.equals(str11, C24198bh.m84144a((Context) this.f76705b))) {
                                    }
                                }
                                if (TextUtils.equals(str10, C24198bh.m84144a((Context) this.f76705b))) {
                                    str14 = string;
                                    c24230cpM84934a = c24230cp2;
                                    sb3 = sb;
                                    strM84144a = str10;
                                    str12 = str8;
                                    i2 = i3;
                                } else {
                                    str14 = string;
                                    i2 = i3;
                                    z = false;
                                    C24234ct.m84345a().m84366c();
                                    int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    if (z) {
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            next = next;
                            try {
                                this.f76703a = new Exception("abnormal exception", th);
                                AbstractC24090b.m83713a(th);
                                AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f76703a.getClass().getSimpleName());
                                sb.append("\n");
                                if (TextUtils.isEmpty(str5)) {
                                    string = next;
                                    str7 = str4;
                                } else {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(str5);
                                    str7 = str4;
                                    sb4.append(str7);
                                    sb4.append(next);
                                    string = sb4.toString();
                                }
                                C24344gz.m85107a(next, this.f76703a);
                                if (c24230cp != null) {
                                    String str17 = next;
                                    str8 = str7;
                                    c24230cp.m84329b(str17, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f76703a);
                                } else {
                                    str8 = str7;
                                }
                                str9 = str6;
                            } catch (Throwable th4) {
                                th = th4;
                                str14 = str5;
                                str2 = str6;
                                str3 = str4;
                                c24230cp3 = c24230cp;
                                String str162 = str3;
                                str11 = str2;
                                AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f76703a.getClass().getSimpleName());
                                sb.append("\n");
                                String str18 = TextUtils.isEmpty(str14) ? str14 + str162 + next : next;
                                C24344gz.m85107a(next, this.f76703a);
                                if (c24230cp3 != null) {
                                    c24230cp3.m84329b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f76703a);
                                }
                                if (!TextUtils.equals(str11, C24198bh.m84144a((Context) this.f76705b))) {
                                    throw th;
                                }
                                str14 = str18;
                                i2 = i3;
                                z = false;
                                C24234ct.m84345a().m84366c();
                                int iElapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (z) {
                                }
                            }
                            if (TextUtils.equals(str9, C24198bh.m84144a((Context) this.f76705b))) {
                                str14 = string;
                                c24230cp2 = c24230cp;
                                str10 = str9;
                                c24230cpM84934a = c24230cp2;
                                sb3 = sb;
                                strM84144a = str10;
                                str12 = str8;
                                i2 = i3;
                            } else {
                                str14 = string;
                                i2 = i3;
                                z = false;
                                C24234ct.m84345a().m84366c();
                                int iElapsedRealtime22 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (z) {
                                }
                            }
                        }
                    } else {
                        str4 = str12;
                        str5 = str14;
                        str6 = strM84144a;
                        sb = sb3;
                        c24230cp = c24230cpM84934a;
                    }
                    try {
                        this.f76711g = SystemClock.elapsedRealtime();
                        sb2 = new StringBuilder();
                        sb2.append("connected to ");
                        next = next;
                    } catch (Exception e4) {
                        e = e4;
                        next = next;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str4 = str12;
                    str6 = strM84144a;
                    sb = sb3;
                    c24230cp = c24230cpM84934a;
                } catch (Throwable th5) {
                    th = th5;
                    str4 = str12;
                    str5 = str14;
                    str6 = strM84144a;
                    sb = sb3;
                    c24230cp = c24230cpM84934a;
                }
                try {
                    sb2.append(next);
                    sb2.append(" in ");
                    sb2.append(((AbstractC24303fl) this).f76673a);
                    AbstractC24090b.m83710a(sb2.toString());
                    str14 = str5;
                    i2 = i3;
                    z = true;
                    break;
                } catch (Exception e6) {
                    e = e6;
                    str14 = str5;
                    str2 = str6;
                    str3 = str4;
                    this.f76703a = e;
                    AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                    sb.append("SMACK: Could not connect to ");
                    sb.append(next);
                    sb.append(" port:");
                    sb.append(i);
                    sb.append(" err:");
                    sb.append(this.f76703a.getClass().getSimpleName());
                    sb.append("\n");
                    if (TextUtils.isEmpty(str14)) {
                    }
                    C24344gz.m85107a(next, this.f76703a);
                    if (c24230cp != null) {
                    }
                    if (TextUtils.equals(str10, C24198bh.m84144a((Context) this.f76705b))) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    this.f76703a = new Exception("abnormal exception", th);
                    AbstractC24090b.m83713a(th);
                    AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                    sb.append("SMACK: Could not connect to ");
                    sb.append(next);
                    sb.append(" port:");
                    sb.append(i);
                    sb.append(" err:");
                    sb.append(this.f76703a.getClass().getSimpleName());
                    sb.append("\n");
                    if (TextUtils.isEmpty(str5)) {
                    }
                    C24344gz.m85107a(next, this.f76703a);
                    if (c24230cp != null) {
                    }
                    str9 = str6;
                    if (TextUtils.equals(str9, C24198bh.m84144a((Context) this.f76705b))) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                str4 = str12;
                str6 = strM84144a;
                sb = sb3;
                c24230cp = c24230cpM84934a;
                str2 = str6;
                str3 = str4;
                this.f76703a = e;
                AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                sb.append("SMACK: Could not connect to ");
                sb.append(next);
                sb.append(" port:");
                sb.append(i);
                sb.append(" err:");
                sb.append(this.f76703a.getClass().getSimpleName());
                sb.append("\n");
                if (TextUtils.isEmpty(str14)) {
                }
                C24344gz.m85107a(next, this.f76703a);
                if (c24230cp != null) {
                }
                if (TextUtils.equals(str10, C24198bh.m84144a((Context) this.f76705b))) {
                }
            } catch (Throwable th7) {
                th = th7;
                str4 = str12;
                str5 = str14;
                str6 = strM84144a;
                sb = sb3;
                c24230cp = c24230cpM84934a;
                this.f76703a = new Exception("abnormal exception", th);
                AbstractC24090b.m83713a(th);
                AbstractC24090b.m83718d("SMACK: Could not connect to:" + next);
                sb.append("SMACK: Could not connect to ");
                sb.append(next);
                sb.append(" port:");
                sb.append(i);
                sb.append(" err:");
                sb.append(this.f76703a.getClass().getSimpleName());
                sb.append("\n");
                if (TextUtils.isEmpty(str5)) {
                }
                C24344gz.m85107a(next, this.f76703a);
                if (c24230cp != null) {
                }
                str9 = str6;
                if (TextUtils.equals(str9, C24198bh.m84144a((Context) this.f76705b))) {
                }
            }
        }
        sb = sb3;
        z = false;
        C24234ct.m84345a().m84366c();
        int iElapsedRealtime222 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
        if (z) {
            C24344gz.m85103a(0, EnumC24287ew.BATCH_TCP_CONN_FAIL.m84774a(), iElapsedRealtime222, str14, C24198bh.m84154c(this.f76705b.getApplicationContext()) ? 1 : 0);
            throw new C24314fw(sb.toString());
        }
        C24344gz.m85103a(0, EnumC24287ew.BATCH_TCP_CONN_SUCCESS.m84774a(), iElapsedRealtime222, str14, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m84939a(String str, long j, Exception exc) {
        C24230cp c24230cpM84352a = C24234ct.m84345a().m84352a(C24304fm.m84916a(), false);
        if (c24230cpM84352a != null) {
            c24230cpM84352a.m84329b(str, j, 0L, exc);
            C24234ct.m84345a().m84366c();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84873a(boolean z);

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: b */
    public void mo84906b(int i, Exception exc) {
        mo84868a(i, exc);
        if ((exc != null || i == 18) && this.f76711g != 0) {
            m84937a(exc);
        }
    }

    @Override // com.xiaomi.push.AbstractC24303fl
    /* JADX INFO: renamed from: b */
    public void mo84909b(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        mo84873a(z);
        if (z) {
            return;
        }
        this.f76705b.m85910a(new C24311ft(this, 13, jCurrentTimeMillis), 10000L);
    }

    /* JADX INFO: renamed from: c */
    public String m84940c() {
        return ((AbstractC24303fl) this).f76677a;
    }

    /* JADX INFO: renamed from: c */
    public void m84941c(int i, Exception exc) {
        this.f76705b.m85909a(new C24312fu(this, 2, i, exc));
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m84942e() {
        try {
            if (!m84912c() && !m84910b()) {
                m84898a(0, 0, (Exception) null);
                m84936a(((AbstractC24303fl) this).f76674a);
                return;
            }
            AbstractC24090b.m83710a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new C24314fw(e);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m84943f() {
        this.f76709e = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: g */
    public void m84944g() {
        this.f76710f = SystemClock.elapsedRealtime();
    }
}
