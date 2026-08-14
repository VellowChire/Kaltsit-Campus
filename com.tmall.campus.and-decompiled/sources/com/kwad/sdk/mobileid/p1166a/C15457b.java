package com.kwad.sdk.mobileid.p1166a;

import android.annotation.SuppressLint;
import com.ali.user.open.core.util.ParamsConstants;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.utils.C15559an;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15457b extends AbstractC15084d {
    private static String biY;

    @Override // com.kwad.sdk.core.network.AbstractC15084d, com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69969Fe();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final JSONObject getBody() {
        try {
            biY = m70365Ss();
            String strM70366St = m70366St();
            String strM70369ao = m70369ao(strM70366St, biY);
            putBody("timestamp", strM70366St);
            putBody("sign", strM70369ao);
            putBody(ParamsConstants.Key.PARAM_TRACE_ID, biY);
            putBody("appId", m70367Su());
            putBody("interfaceVersion", "2.0");
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
        return this.mBodyParams;
    }

    /* JADX INFO: renamed from: Ss */
    private static String m70365Ss() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /* JADX INFO: renamed from: ao */
    private static String m70369ao(String str, String str2) {
        return C15559an.md5(m70367Su() + str + str2 + "2.0" + m70368Sv());
    }

    @SuppressLint({"SimpleDateFormat"})
    /* JADX INFO: renamed from: St */
    private static String m70366St() {
        return new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
    }

    /* JADX INFO: renamed from: Su */
    private static String m70367Su() {
        return "300012755841";
    }

    /* JADX INFO: renamed from: Sv */
    private static String m70368Sv() {
        return "CB607A51A7A639E532D288AB8C963DB6";
    }
}
