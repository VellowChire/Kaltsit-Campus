package com.byazt.p459jg;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.jg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1090, 16})
public class C8520vf extends C8517i {

    /* JADX INFO: renamed from: a */
    public static ThreadLocal<byte[]> f37499a = new ThreadLocal<>();

    /* JADX INFO: renamed from: vf */
    public static byte[] m39034vf() {
        byte[] bArr = f37499a.get();
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[4];
        f37499a.set(bArr2);
        return bArr2;
    }

    public C8520vf(InterfaceC8521w interfaceC8521w) {
        super(interfaceC8521w);
    }

    /* JADX INFO: renamed from: a */
    public int m39035a() throws IOException {
        byte[] bArrM39034vf = m39034vf();
        mo39032vf(bArrM39034vf, 0, 4);
        return ((bArrM39034vf[0] & 255) << 24) | (bArrM39034vf[3] & 255) | ((bArrM39034vf[2] & 255) << 8) | ((bArrM39034vf[1] & 255) << 16);
    }

    /* JADX INFO: renamed from: a_ */
    public short m39036a_() throws IOException {
        byte[] bArrM39034vf = m39034vf();
        mo39032vf(bArrM39034vf, 0, 2);
        return (short) (((bArrM39034vf[0] & 255) << 8) | (bArrM39034vf[1] & 255));
    }

    /* JADX INFO: renamed from: vf */
    public boolean m39038vf(String str) throws IOException {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int iM39037b_ = m39037b_();
        for (int i = 0; i < 4; i++) {
            if (((iM39037b_ >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b_ */
    public int m39037b_() throws IOException {
        byte[] bArrM39034vf = m39034vf();
        mo39032vf(bArrM39034vf, 0, 4);
        return ((bArrM39034vf[3] & 255) << 24) | (bArrM39034vf[0] & 255) | ((bArrM39034vf[1] & 255) << 8) | ((bArrM39034vf[2] & 255) << 16);
    }
}
