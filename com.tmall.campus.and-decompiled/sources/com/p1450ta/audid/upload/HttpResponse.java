package com.p1450ta.audid.upload;

import android.text.TextUtils;
import com.p1450ta.audid.utils.MD5Utils;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.Base64;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: classes6.dex */
public class HttpResponse {
    public int httpResponseCode = -1;
    public long timestamp = 0;
    public String signature = "";
    public byte[] data = null;

    /* JADX INFO: renamed from: rt */
    public long f71158rt = 0;

    public static boolean checkSignature(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                UtdidLogger.m78451sd("", "result", str, ProtocolConst.KEY_SIGNATURE, str2);
                if (str2.equals(Base64.encodeToString(MD5Utils.getHmacMd5Hex(str).getBytes(), 2))) {
                    UtdidLogger.m78449d("", "signature is ok");
                    return true;
                }
                UtdidLogger.m78449d("", "signature is error");
            }
        } catch (Exception e) {
            UtdidLogger.m78449d("", e);
        }
        return false;
    }
}
