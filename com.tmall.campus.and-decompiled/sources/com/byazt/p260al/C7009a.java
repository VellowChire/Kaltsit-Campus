package com.byazt.p260al;

import android.util.Pair;
import com.byazt.p338dy.InterfaceC7581a;
import com.byazt.p450ix.C8468a;
import com.byazt.p450ix.C8469vf;
import com.byazt.p597py.AbstractC9539vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.al.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1559, 63})
public class C7009a {
    /* JADX INFO: renamed from: vf */
    public static C8468a m26950vf(InterfaceC7581a interfaceC7581a) throws C8469vf, IOException {
        Pair<ByteBuffer, Long> pairM45731vf = AbstractC9539vf.m45731vf(interfaceC7581a);
        if (pairM45731vf == null) {
            throw new C8469vf("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairM45731vf.first;
        long jLongValue = ((Long) pairM45731vf.second).longValue();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        long jM45730vf = AbstractC9539vf.m45730vf(byteBuffer);
        if (jM45730vf > jLongValue) {
            throw new C8469vf("ZIP Central Directory start offset out of range: " + jM45730vf + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        long jM45724a = AbstractC9539vf.m45724a(byteBuffer);
        long j = jM45730vf + jM45724a;
        if (j > jLongValue) {
            throw new C8469vf("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j + ", EoCD start: " + jLongValue);
        }
        return new C8468a(jM45730vf, jM45724a, AbstractC9539vf.m45728t(byteBuffer), jLongValue, byteBuffer);
    }

    /* JADX INFO: renamed from: vf */
    public static vf m26949vf(InterfaceC7581a interfaceC7581a, C8468a c8468a) throws Exception {
        long jM38755vf = c8468a.m38755vf();
        long jM38751a = c8468a.m38751a() + jM38755vf;
        long jM38752dt = c8468a.m38752dt();
        if (jM38751a != jM38752dt) {
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + jM38751a + ", EoCD start: " + jM38752dt);
        }
        if (jM38755vf < 32) {
            throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(jM38755vf)));
        }
        ByteBuffer byteBufferMo32433vf = interfaceC7581a.mo32433vf(jM38755vf - 24, 24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferMo32433vf.order(byteOrder);
        if (byteBufferMo32433vf.getLong(8) != 2334950737559900225L || byteBufferMo32433vf.getLong(16) != 3617552046287187010L) {
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        long j = byteBufferMo32433vf.getLong(0);
        if (j < byteBufferMo32433vf.capacity() || j > 2147483639) {
            throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j)));
        }
        long j2 = (int) (8 + j);
        long j3 = jM38755vf - j2;
        if (j3 < 0) {
            throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
        }
        ByteBuffer byteBufferMo32433vf2 = interfaceC7581a.mo32433vf(j3, 8);
        byteBufferMo32433vf2.order(byteOrder);
        long j4 = byteBufferMo32433vf2.getLong(0);
        if (j4 != j) {
            throw new Exception("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j);
        }
        return new vf(j3, interfaceC7581a.mo32432vf(j3, j2));
    }

    /* JADX INFO: renamed from: com.byazt.al.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1559, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final InterfaceC7581a f28485a;

        /* JADX INFO: renamed from: vf */
        public final long f28486vf;

        public vf(long j, InterfaceC7581a interfaceC7581a) {
            this.f28486vf = j;
            this.f28485a = interfaceC7581a;
        }

        /* JADX INFO: renamed from: vf */
        public long m26952vf() {
            return this.f28486vf;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC7581a m26951a() {
            return this.f28485a;
        }
    }
}
