package p007cj.mobile;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class _ln {
    /* JADX INFO: renamed from: _a */
    public static String m895_a(String str) {
        try {
            _lk.f1800_e.getClass();
            byte[] bArrM890_a = _lk.m890_a(str);
            byte[] bArr = _lm.f1803_a;
            int length = bArrM890_a.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                if (i2 >= 3) {
                    i2 = 0;
                }
                bArrM890_a[i] = (byte) (bArrM890_a[i] ^ bArr[i2]);
                i++;
                i2++;
            }
            return new String(bArrM890_a, Charset.forName("UTF-8"));
        } catch (Exception unused) {
            return "";
        }
    }
}
