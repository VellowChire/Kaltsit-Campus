package p007cj.mobile.p015wm.appsdkdex.crypt;

import p007cj.mobile.p015wm.dexn;
import p007cj.mobile.p015wm.dexp;

/* JADX INFO: loaded from: classes.dex */
@dexp
public class WMStringFogImpl implements dexn {
    public String decode(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] - 1);
            }
            return new String(bytes, "UTF-8");
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // p007cj.mobile.p015wm.dexn
    public String decrypt(String str, String str2) {
        return decode(str);
    }

    public String encode(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] + 1);
            }
            return new String(bytes, "UTF-8");
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // p007cj.mobile.p015wm.dexn
    public String encrypt(String str, String str2) {
        return encode(str);
    }

    @Override // p007cj.mobile.p015wm.dexn
    public boolean overflow(String str, String str2) {
        return str != null && (str.length() * 4) / 3 >= 65535;
    }
}
