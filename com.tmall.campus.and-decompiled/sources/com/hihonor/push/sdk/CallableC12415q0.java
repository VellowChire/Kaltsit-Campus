package com.hihonor.push.sdk;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.hihonor.push.sdk.q0 */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12415q0 implements Callable<HonorPushDataMsg> {

    /* JADX INFO: renamed from: a */
    public final Intent f52715a;

    public CallableC12415q0(Intent intent) {
        this.f52715a = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HonorPushDataMsg call() throws Exception {
        byte[] byteArrayExtra;
        String string;
        Intent intent = this.f52715a;
        if (intent == null) {
            return null;
        }
        long longExtra = 0;
        try {
            longExtra = intent.getLongExtra("msg_id", 0L);
        } catch (Exception e) {
            C12379c.m56047a("PassByMsgIntentParser", "parserMsgId", e);
        }
        try {
            byteArrayExtra = this.f52715a.getByteArrayExtra("msg_content");
        } catch (Exception e2) {
            C12379c.m56047a("PassByMsgIntentParser", "parseMsgContent", e2);
            byteArrayExtra = null;
        }
        if (byteArrayExtra != null && byteArrayExtra.length != 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayExtra);
            InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, new Inflater());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    byte[] bArr = new byte[256];
                    while (true) {
                        int i = inflaterInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    string = byteArrayOutputStream.toString("UTF-8");
                    C12376b.m56034a(byteArrayInputStream);
                    C12376b.m56034a(inflaterInputStream);
                    C12376b.m56034a(byteArrayOutputStream);
                } catch (Throwable th) {
                    C12376b.m56034a(byteArrayInputStream);
                    C12376b.m56034a(inflaterInputStream);
                    C12376b.m56034a(byteArrayOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                C12379c.m56047a("DeflateUtil", "unZipString", e3);
                C12376b.m56034a(byteArrayInputStream);
                C12376b.m56034a(inflaterInputStream);
                C12376b.m56034a(byteArrayOutputStream);
                string = null;
            }
            if (string != null) {
                return null;
            }
            String strOptString = new JSONObject(string).optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            HonorPushDataMsg honorPushDataMsg = new HonorPushDataMsg();
            honorPushDataMsg.setMsgId(longExtra);
            honorPushDataMsg.setData(strOptString);
            return honorPushDataMsg;
        }
        Log.w("DeflateUtil", "un zip data is empty");
        string = null;
        if (string != null) {
        }
    }
}
