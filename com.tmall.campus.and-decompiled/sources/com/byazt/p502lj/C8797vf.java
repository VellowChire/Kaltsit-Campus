package com.byazt.p502lj;

import android.content.Context;
import android.net.Uri;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p600qa.C9552ju;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 844, 16})
public class C8797vf {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m40931vf(Context context, JSONObject jSONObject, boolean z) {
        byte[] bytes;
        JSONObject jSONObjectM40930vf;
        byte[] bytes2 = new byte[0];
        try {
            bytes2 = jSONObject.toString().getBytes("UTF-8");
            String strClientPackedBase64 = TTEncryptUtils.clientPackedBase64(bytes2, bytes2.length);
            if (C10823vf.m52889a()) {
                C10823vf.m52894vf("__kite", "请求体整体进行sword加密：加密内容：".concat(String.valueOf(jSONObject)));
                C10823vf.m52891t("__kite", "请求体整体进行sword加密：加密结果：".concat(String.valueOf(strClientPackedBase64)));
            }
            bytes = strClientPackedBase64.getBytes("UTF-8");
        } catch (Exception e) {
            C10823vf.m52890dt("__kite", "error: " + e.getMessage());
            bytes = bytes2;
        }
        if (bytes == null) {
            C10823vf.m52891t("__kite", "data is null ");
            return new JSONObject();
        }
        try {
            jSONObjectM40930vf = m40930vf(context, Uri.parse("https://toblog.ctobsnssdk.com/service/2/device_sdk/kite/").buildUpon().appendQueryParameter("req_id", UUID.randomUUID().toString()).build().toString(), bytes, z);
        } catch (Exception e2) {
            C10823vf.m52887a("__kiteerror " + e2.getMessage());
            jSONObjectM40930vf = null;
        }
        return jSONObjectM40930vf == null ? new JSONObject() : jSONObjectM40930vf;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40930vf(Context context, String str, byte[] bArr, boolean z) {
        String strM48029vf;
        try {
            if (C9552ju.m45797dt()) {
                try {
                    strM48029vf = C9948vf.m48029vf(context, str, bArr, null, false, false);
                } catch (RuntimeException e) {
                    C10823vf.m52890dt("__kite", "error " + e.getMessage());
                    strM48029vf = C9948vf.m48029vf(context, str, bArr, "application/json; charset=utf-8", true, true);
                }
            } else {
                try {
                    strM48029vf = C9948vf.m48029vf(context, str, bArr, "application/json; charset=utf-8", false, true);
                } catch (Exception e2) {
                    C10823vf.m52890dt("__kite", "error " + e2.getMessage());
                    strM48029vf = "";
                }
            }
        } catch (Exception e3) {
            C10823vf.m52890dt("__kite", "network error " + e3.getMessage());
            strM48029vf = "";
        }
        try {
            return new JSONObject(strM48029vf);
        } catch (Exception e4) {
            C10823vf.m52890dt("__kite", "error: " + e4.getMessage());
            return new JSONObject();
        }
    }
}
