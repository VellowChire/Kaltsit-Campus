package com.p1450ta.audid.device;

import com.p1450ta.audid.utils.ByteUtils;
import com.p1450ta.utdid2.android.utils.Base64;

/* JADX INFO: loaded from: classes6.dex */
public class AppUtdidDecoder {
    public static UtdidObj decode(String str) {
        UtdidObj utdidObj = new UtdidObj();
        if (str != null && str.length() == 24) {
            try {
                byte[] bArrDecode = Base64.decode(str, 2);
                if (bArrDecode.length == 18) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(bArrDecode, 0, bArr, 0, 4);
                    byte b = bArrDecode[8];
                    try {
                        utdidObj.setValid(true);
                        utdidObj.setTimestamp(ByteUtils.getLongByByte4(bArr));
                        utdidObj.setVersion(b);
                        return utdidObj;
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                utdidObj.setValid(false);
                return utdidObj;
            }
        } else {
            utdidObj.setValid(false);
        }
        return utdidObj;
    }
}
