package com.xiaomi.push;

import android.os.Build;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p549nr.BaseConstants;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24472bf;
import com.xiaomi.push.service.C24478bl;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.fd */
/* JADX INFO: loaded from: classes8.dex */
public class C24295fd {

    /* JADX INFO: renamed from: a */
    public int f76638a;

    /* JADX INFO: renamed from: a */
    public C24299fh f76639a;

    /* JADX INFO: renamed from: a */
    public OutputStream f76640a;

    /* JADX INFO: renamed from: a */
    public byte[] f76643a;

    /* JADX INFO: renamed from: b */
    public int f76644b;

    /* JADX INFO: renamed from: a */
    public ByteBuffer f76641a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b */
    public ByteBuffer f76645b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a */
    public Adler32 f76642a = new Adler32();

    public C24295fd(OutputStream outputStream, C24299fh c24299fh) {
        this.f76640a = new BufferedOutputStream(outputStream);
        this.f76639a = c24299fh;
        TimeZone timeZone = TimeZone.getDefault();
        this.f76638a = timeZone.getRawOffset() / BaseConstants.Time.HOUR;
        this.f76644b = timeZone.useDaylightTime() ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public int m84849a(C24292fa c24292fa) {
        int iMo84836c = c24292fa.mo84836c();
        if (iMo84836c > 32768) {
            AbstractC24090b.m83710a("Blob size=" + iMo84836c + " should be less than 32768 Drop blob chid=" + c24292fa.m84820a() + " id=" + c24292fa.m84839e());
            return 0;
        }
        this.f76641a.clear();
        int i = iMo84836c + 12;
        if (i > this.f76641a.capacity() || this.f76641a.capacity() > 4096) {
            this.f76641a = ByteBuffer.allocate(i);
        }
        this.f76641a.putShort((short) -15618);
        this.f76641a.putShort((short) 5);
        this.f76641a.putInt(iMo84836c);
        int iPosition = this.f76641a.position();
        this.f76641a = c24292fa.mo84822a(this.f76641a);
        if (!"CONN".equals(c24292fa.m84821a())) {
            if (this.f76643a == null) {
                this.f76643a = this.f76639a.m84876a();
            }
            C24472bf.m86168a(this.f76643a, this.f76641a.array(), true, iPosition, iMo84836c);
        }
        this.f76642a.reset();
        this.f76642a.update(this.f76641a.array(), 0, this.f76641a.position());
        this.f76645b.putInt(0, (int) this.f76642a.getValue());
        this.f76640a.write(this.f76641a.array(), 0, this.f76641a.position());
        this.f76640a.write(this.f76645b.array(), 0, 4);
        this.f76640a.flush();
        int iPosition2 = this.f76641a.position() + 4;
        AbstractC24090b.m83717c("[Slim] Wrote {cmd=" + c24292fa.m84821a() + ";chid=" + c24292fa.m84820a() + ";len=" + iPosition2 + C3781i.f5608d);
        return iPosition2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.xiaomi.push.du$e, com.xiaomi.push.e] */
    /* JADX INFO: renamed from: a */
    public void m84850a() {
        ?? r0 = new AbstractC24266e() { // from class: com.xiaomi.push.du$e

            /* JADX INFO: renamed from: a */
            public boolean f76400a;

            /* JADX INFO: renamed from: b */
            public boolean f76403b;

            /* JADX INFO: renamed from: c */
            public boolean f76406c;

            /* JADX INFO: renamed from: d */
            public boolean f76409d;

            /* JADX INFO: renamed from: e */
            public boolean f76411e;

            /* JADX INFO: renamed from: f */
            public boolean f76413f;

            /* JADX INFO: renamed from: g */
            public boolean f76414g;

            /* JADX INFO: renamed from: h */
            public boolean f76415h;

            /* JADX INFO: renamed from: i */
            public boolean f76416i;

            /* JADX INFO: renamed from: j */
            public boolean f76417j;

            /* JADX INFO: renamed from: a */
            public int f76397a = 0;

            /* JADX INFO: renamed from: a */
            public String f76399a = "";

            /* JADX INFO: renamed from: b */
            public String f76402b = "";

            /* JADX INFO: renamed from: c */
            public String f76405c = "";

            /* JADX INFO: renamed from: b */
            public int f76401b = 0;

            /* JADX INFO: renamed from: d */
            public String f76408d = "";

            /* JADX INFO: renamed from: e */
            public String f76410e = "";

            /* JADX INFO: renamed from: f */
            public String f76412f = "";

            /* JADX INFO: renamed from: a */
            public du$b f76398a = null;

            /* JADX INFO: renamed from: c */
            public int f76404c = 0;

            /* JADX INFO: renamed from: d */
            public int f76407d = -1;

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public int mo84462a() {
                if (this.f76407d < 0) {
                    mo84470b();
                }
                return this.f76407d;
            }

            /* JADX INFO: renamed from: a */
            public du$b m84559a() {
                return this.f76398a;
            }

            /* JADX INFO: renamed from: a */
            public du$e m84560a(int i) {
                this.f76400a = true;
                this.f76397a = i;
                return this;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public du$e mo84464a(C24190b c24190b) throws C24241d {
                while (true) {
                    int iM84110a = c24190b.m84110a();
                    switch (iM84110a) {
                        case 0:
                            return this;
                        case 8:
                            m84560a(c24190b.m84127c());
                            break;
                        case 18:
                            m84562a(c24190b.m84114a());
                            break;
                        case 26:
                            m84566b(c24190b.m84114a());
                            break;
                        case 34:
                            m84571c(c24190b.m84114a());
                            break;
                        case 40:
                            m84565b(c24190b.m84122b());
                            break;
                        case 50:
                            m84575d(c24190b.m84114a());
                            break;
                        case 58:
                            m84579e(c24190b.m84114a());
                            break;
                        case 66:
                            m84582f(c24190b.m84114a());
                            break;
                        case 74:
                            du$b du_b = new du$b();
                            c24190b.m84117a(du_b);
                            m84561a(du_b);
                            break;
                        case 80:
                            m84570c(c24190b.m84122b());
                            break;
                        default:
                            if (!m84674a(c24190b, iM84110a)) {
                                return this;
                            }
                            break;
                            break;
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public du$e m84561a(du$b du_b) {
                du_b.getClass();
                this.f76416i = true;
                this.f76398a = du_b;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public du$e m84562a(String str) {
                this.f76403b = true;
                this.f76399a = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public String m84563a() {
                return this.f76399a;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public void mo84468a(C24217c c24217c) throws IOException {
                if (m84564a()) {
                    c24217c.m84276b(1, m84569c());
                }
                if (m84568b()) {
                    c24217c.m84265a(2, m84563a());
                }
                if (m84573c()) {
                    c24217c.m84265a(3, m84567b());
                }
                if (m84577d()) {
                    c24217c.m84265a(4, m84572c());
                }
                if (m84581e()) {
                    c24217c.m84261a(5, m84574d());
                }
                if (m84584f()) {
                    c24217c.m84265a(6, m84576d());
                }
                if (m84585g()) {
                    c24217c.m84265a(7, m84580e());
                }
                if (m84586h()) {
                    c24217c.m84265a(8, m84583f());
                }
                if (m84587i()) {
                    c24217c.m84264a(9, (AbstractC24266e) m84559a());
                }
                if (m84588j()) {
                    c24217c.m84261a(10, m84578e());
                }
            }

            /* JADX INFO: renamed from: a */
            public boolean m84564a() {
                return this.f76400a;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: b */
            public int mo84470b() {
                int iM84251b = m84564a() ? C24217c.m84251b(1, m84569c()) : 0;
                if (m84568b()) {
                    iM84251b += C24217c.m84240a(2, m84563a());
                }
                if (m84573c()) {
                    iM84251b += C24217c.m84240a(3, m84567b());
                }
                if (m84577d()) {
                    iM84251b += C24217c.m84240a(4, m84572c());
                }
                if (m84581e()) {
                    iM84251b += C24217c.m84236a(5, m84574d());
                }
                if (m84584f()) {
                    iM84251b += C24217c.m84240a(6, m84576d());
                }
                if (m84585g()) {
                    iM84251b += C24217c.m84240a(7, m84580e());
                }
                if (m84586h()) {
                    iM84251b += C24217c.m84240a(8, m84583f());
                }
                if (m84587i()) {
                    iM84251b += C24217c.m84239a(9, (AbstractC24266e) m84559a());
                }
                if (m84588j()) {
                    iM84251b += C24217c.m84236a(10, m84578e());
                }
                this.f76407d = iM84251b;
                return iM84251b;
            }

            /* JADX INFO: renamed from: b */
            public du$e m84565b(int i) {
                this.f76411e = true;
                this.f76401b = i;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public du$e m84566b(String str) {
                this.f76406c = true;
                this.f76402b = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public String m84567b() {
                return this.f76402b;
            }

            /* JADX INFO: renamed from: b */
            public boolean m84568b() {
                return this.f76403b;
            }

            /* JADX INFO: renamed from: c */
            public int m84569c() {
                return this.f76397a;
            }

            /* JADX INFO: renamed from: c */
            public du$e m84570c(int i) {
                this.f76417j = true;
                this.f76404c = i;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public du$e m84571c(String str) {
                this.f76409d = true;
                this.f76405c = str;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public String m84572c() {
                return this.f76405c;
            }

            /* JADX INFO: renamed from: c */
            public boolean m84573c() {
                return this.f76406c;
            }

            /* JADX INFO: renamed from: d */
            public int m84574d() {
                return this.f76401b;
            }

            /* JADX INFO: renamed from: d */
            public du$e m84575d(String str) {
                this.f76413f = true;
                this.f76408d = str;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public String m84576d() {
                return this.f76408d;
            }

            /* JADX INFO: renamed from: d */
            public boolean m84577d() {
                return this.f76409d;
            }

            /* JADX INFO: renamed from: e */
            public int m84578e() {
                return this.f76404c;
            }

            /* JADX INFO: renamed from: e */
            public du$e m84579e(String str) {
                this.f76414g = true;
                this.f76410e = str;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public String m84580e() {
                return this.f76410e;
            }

            /* JADX INFO: renamed from: e */
            public boolean m84581e() {
                return this.f76411e;
            }

            /* JADX INFO: renamed from: f */
            public du$e m84582f(String str) {
                this.f76415h = true;
                this.f76412f = str;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public String m84583f() {
                return this.f76412f;
            }

            /* JADX INFO: renamed from: f */
            public boolean m84584f() {
                return this.f76413f;
            }

            /* JADX INFO: renamed from: g */
            public boolean m84585g() {
                return this.f76414g;
            }

            /* JADX INFO: renamed from: h */
            public boolean m84586h() {
                return this.f76415h;
            }

            /* JADX INFO: renamed from: i */
            public boolean m84587i() {
                return this.f76416i;
            }

            /* JADX INFO: renamed from: j */
            public boolean m84588j() {
                return this.f76417j;
            }
        };
        r0.m84560a(106);
        String str = Build.MODEL;
        r0.m84562a(str);
        r0.m84566b(C24526t.m86353a());
        r0.m84571c(C24478bl.m86183a());
        r0.m84565b(45);
        r0.m84575d(this.f76639a.m84904b());
        r0.m84579e(this.f76639a.mo84894a());
        r0.m84582f(Locale.getDefault().toString());
        int i = Build.VERSION.SDK_INT;
        r0.m84570c(i);
        byte[] bArrMo84922a = this.f76639a.m84893a().mo84922a();
        if (bArrMo84922a != null) {
            r0.m84561a(du$b.m84515a(bArrMo84922a));
        }
        C24292fa c24292fa = new C24292fa();
        c24292fa.m84824a(0);
        c24292fa.m84827a("CONN", (String) null);
        c24292fa.m84825a(0L, "xiaomi.com", null);
        c24292fa.m84829a(r0.m84675a(), (String) null);
        m84849a(c24292fa);
        AbstractC24090b.m83710a("[slim] open conn: andver=" + i + " sdk=45 tz=" + this.f76638a + SymbolExpUtil.SYMBOL_COLON + this.f76644b + " Model=" + str + " os=" + Build.VERSION.INCREMENTAL);
    }

    /* JADX INFO: renamed from: b */
    public void m84851b() throws IOException {
        C24292fa c24292fa = new C24292fa();
        c24292fa.m84827a("CLOSE", (String) null);
        m84849a(c24292fa);
        this.f76640a.close();
    }
}
