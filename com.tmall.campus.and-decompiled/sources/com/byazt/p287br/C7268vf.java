package com.byazt.p287br;

import com.byazt.p338dy.C7585vf;
import com.byazt.p338dy.InterfaceC7581a;
import com.byazt.p450ix.C8468a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p681tn.C10131vf;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.br.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1519, 16})
public class C7268vf {
    /* JADX INFO: renamed from: vf */
    public static List<C7585vf> m30106vf(InterfaceC7581a interfaceC7581a, C8468a c8468a) throws Exception {
        return m30107vf(C10131vf.m49446vf(interfaceC7581a, c8468a, 1896449818).f45776vf);
    }

    /* JADX INFO: renamed from: vf */
    public static List<C7585vf> m30107vf(ByteBuffer byteBuffer) {
        try {
            ByteBuffer byteBufferM49447vf = C10131vf.m49447vf(byteBuffer);
            if (!byteBufferM49447vf.hasRemaining()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (byteBufferM49447vf.hasRemaining()) {
                try {
                    arrayList.add(m30105a(C10131vf.m49447vf(byteBufferM49447vf)));
                } catch (Exception unused) {
                    return null;
                }
            }
            return arrayList;
        } catch (Exception unused2) {
            return null;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private static C7585vf m30105a(ByteBuffer byteBuffer) throws Exception {
        ByteBuffer byteBufferM49447vf = C10131vf.m49447vf(byteBuffer);
        byteBufferM49447vf.get(new byte[byteBufferM49447vf.remaining()]);
        byteBufferM49447vf.flip();
        byteBufferM49447vf.position(0);
        C10131vf.m49447vf(byteBufferM49447vf);
        byte[] bArrM49445a = C10131vf.m49445a(C10131vf.m49447vf(byteBufferM49447vf));
        try {
            return new C7585vf(String.valueOf(((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArrM49445a))).getSubjectDN()), bArrM49445a);
        } catch (Exception unused) {
            return null;
        }
    }
}
