package com.xiaomi.push;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24472bf;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.xiaomi.push.fa */
/* JADX INFO: loaded from: classes8.dex */
public class C24292fa {

    /* JADX INFO: renamed from: a */
    public int f76624a;

    /* JADX INFO: renamed from: a */
    public du$a f76625a;

    /* JADX INFO: renamed from: a */
    public String f76626a;

    /* JADX INFO: renamed from: a */
    public short f76627a;

    /* JADX INFO: renamed from: b */
    public byte[] f76628b;

    /* JADX INFO: renamed from: b */
    public static String f76623b = C24332gn.m85049a(5) + "-";

    /* JADX INFO: renamed from: a */
    public static long f76621a = 0;

    /* JADX INFO: renamed from: a */
    public static final byte[] f76622a = new byte[0];

    public C24292fa() {
        this.f76627a = (short) 2;
        this.f76628b = f76622a;
        this.f76626a = null;
        this.f76625a = new du$a();
        this.f76624a = 1;
    }

    public C24292fa(du$a du_a, short s, byte[] bArr) {
        this.f76626a = null;
        this.f76625a = du_a;
        this.f76627a = s;
        this.f76628b = bArr;
        this.f76624a = 2;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static C24292fa m84817a(AbstractC24321gc abstractC24321gc, String str) {
        int i;
        C24292fa c24292fa = new C24292fa();
        try {
            i = Integer.parseInt(abstractC24321gc.m85014k());
        } catch (Exception e) {
            AbstractC24090b.m83710a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        c24292fa.m84824a(i);
        c24292fa.m84826a(abstractC24321gc.m85013j());
        c24292fa.m84838c(abstractC24321gc.m85018m());
        c24292fa.m84835b(abstractC24321gc.m85020n());
        c24292fa.m84827a("XMLMSG", (String) null);
        try {
            c24292fa.m84829a(abstractC24321gc.mo84978a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                c24292fa.m84828a((short) 3);
            } else {
                c24292fa.m84828a((short) 2);
                c24292fa.m84827a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            AbstractC24090b.m83710a("Blob setPayload err： " + e2.getMessage());
        }
        return c24292fa;
    }

    /* JADX INFO: renamed from: a */
    public static C24292fa m84818a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            du$a du_a = new du$a();
            du_a.m84672a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new C24292fa(du_a, s, bArr);
        } catch (Exception e) {
            AbstractC24090b.m83710a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized String m84819d() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f76623b);
        long j = f76621a;
        f76621a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public int m84820a() {
        return this.f76625a.m84492c();
    }

    /* JADX INFO: renamed from: a */
    public String m84821a() {
        return this.f76625a.m84495c();
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer mo84822a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(mo84836c());
        }
        byteBuffer.putShort(this.f76627a);
        byteBuffer.putShort((short) this.f76625a.mo84462a());
        byteBuffer.putInt(this.f76628b.length);
        int iPosition = byteBuffer.position();
        this.f76625a.m84673a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f76625a.mo84462a());
        byteBuffer.position(iPosition + this.f76625a.mo84462a());
        byteBuffer.put(this.f76628b);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a */
    public short m84823a() {
        return this.f76627a;
    }

    /* JADX INFO: renamed from: a */
    public void m84824a(int i) {
        this.f76625a.m84483a(i);
    }

    /* JADX INFO: renamed from: a */
    public void m84825a(long j, String str, String str2) {
        if (j != 0) {
            this.f76625a.m84484a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f76625a.m84485a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f76625a.m84489b(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m84826a(String str) {
        this.f76625a.m84503e(str);
    }

    /* JADX INFO: renamed from: a */
    public void m84827a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f76625a.m84494c(str);
        this.f76625a.m84482a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f76625a.m84499d(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m84828a(short s) {
        this.f76627a = s;
    }

    /* JADX INFO: renamed from: a */
    public void m84829a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f76625a.m84493c(0);
            this.f76628b = bArr;
        } else {
            this.f76625a.m84493c(1);
            this.f76628b = C24472bf.m86167a(C24472bf.m86165a(str, m84839e()), bArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84830a() {
        return this.f76625a.m84513j();
    }

    /* JADX INFO: renamed from: a */
    public byte[] m84831a() {
        return C24293fb.m84842a(this, this.f76628b);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m84832a(String str) {
        if (this.f76625a.m84502e() == 1) {
            return C24293fb.m84842a(this, C24472bf.m86167a(C24472bf.m86165a(str, m84839e()), this.f76628b));
        }
        if (this.f76625a.m84502e() == 0) {
            return C24293fb.m84842a(this, this.f76628b);
        }
        AbstractC24090b.m83710a("unknow cipher = " + this.f76625a.m84502e());
        return C24293fb.m84842a(this, this.f76628b);
    }

    /* JADX INFO: renamed from: b */
    public int m84833b() {
        return this.f76625a.m84506f();
    }

    /* JADX INFO: renamed from: b */
    public String m84834b() {
        return this.f76625a.m84500d();
    }

    /* JADX INFO: renamed from: b */
    public void m84835b(String str) {
        this.f76626a = str;
    }

    /* JADX INFO: renamed from: c */
    public int mo84836c() {
        return this.f76625a.mo84470b() + 8 + this.f76628b.length;
    }

    /* JADX INFO: renamed from: c */
    public String m84837c() {
        return this.f76625a.m84508f();
    }

    /* JADX INFO: renamed from: c */
    public void m84838c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT);
        try {
            long j = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf("/", iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f76625a.m84484a(j);
            this.f76625a.m84485a(strSubstring);
            this.f76625a.m84489b(strSubstring2);
        } catch (Exception e) {
            AbstractC24090b.m83710a("Blob parse user err " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public String m84839e() {
        String strM84504e = this.f76625a.m84504e();
        if ("ID_NOT_AVAILABLE".equals(strM84504e)) {
            return null;
        }
        if (this.f76625a.m84510g()) {
            return strM84504e;
        }
        String strM84819d = m84819d();
        this.f76625a.m84503e(strM84819d);
        return strM84819d;
    }

    /* JADX INFO: renamed from: f */
    public String m84840f() {
        return this.f76626a;
    }

    /* JADX INFO: renamed from: g */
    public String m84841g() {
        if (!this.f76625a.m84491b()) {
            return null;
        }
        return Long.toString(this.f76625a.m84481a()) + DinamicConstant.DINAMIC_PREFIX_AT + this.f76625a.m84486a() + "/" + this.f76625a.m84490b();
    }

    public String toString() {
        return "Blob [chid=" + m84820a() + "; Id=" + m84839e() + "; cmd=" + m84821a() + "; type=" + ((int) m84823a()) + "; from=" + m84841g() + " ]";
    }
}
