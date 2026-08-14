package com.p1450ta.utdid2.device;

import com.p1450ta.audid.upload.HttpResponse;
import com.p1450ta.audid.utils.UtdidLogger;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidResponse {
    public static boolean response(HttpResponse httpResponse) {
        String str;
        try {
            str = new String(httpResponse.data, "UTF-8");
        } catch (Exception e) {
            UtdidLogger.m78449d("", e);
            str = "";
        }
        if (HttpResponse.checkSignature(str, httpResponse.signature)) {
            return BizResponse.isSuccess(BizResponse.parseResult(str).code);
        }
        return false;
    }
}
