package com.smartdigimkt.p1374n4;

import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.p1361l3.C18190a;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n4.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18353h extends AbstractC18349d {

    /* JADX INFO: renamed from: a */
    public final String f68015a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f68016b;

    public C18353h(int i, C18190a c18190a, String str) {
        String str2;
        String str3 = "";
        try {
            switch (i) {
                case 1:
                    str2 = c18190a.f67590f0;
                    str3 = str2;
                    break;
                case 2:
                    str2 = c18190a.f67591g0;
                    str3 = str2;
                    break;
                case 3:
                    str2 = c18190a.f67592h0;
                    str3 = str2;
                    break;
                case 4:
                    str2 = c18190a.f67593i0;
                    str3 = str2;
                    break;
                case 5:
                    str2 = c18190a.f67594j0;
                    str3 = str2;
                    break;
                case 6:
                    str2 = c18190a.f67595k0;
                    str3 = str2;
                    break;
                case 7:
                    str2 = c18190a.f67596l0;
                    str3 = str2;
                    break;
                case 8:
                    str2 = c18190a.f67597m0;
                    str3 = str2;
                    break;
                case 9:
                    str2 = c18190a.f67598n0;
                    str3 = str2;
                    break;
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            Uri uri = Uri.parse(c18190a.m77264b(str3));
            this.f68015a = uri.getScheme() + "://" + uri.getAuthority() + uri.getPath();
            this.f68016b = new JSONObject();
            for (String str4 : uri.getQueryParameterNames()) {
                this.f68016b.put(str4, URLEncoder.encode(uri.getQueryParameter(str4)));
            }
            this.f68016b.put("req_id", str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: h */
    public final byte[] mo76536h() {
        JSONObject jSONObject = this.f68016b;
        if (jSONObject == null) {
            return new byte[0];
        }
        try {
            jSONObject.put("t", String.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
        return AbstractC18349d.m77363a(this.f68016b.toString());
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: j */
    public final int mo76538j() {
        return 1;
    }

    @Override // com.smartdigimkt.p1374n4.AbstractC18349d
    /* JADX INFO: renamed from: k */
    public final String mo76539k() {
        return this.f68015a;
    }
}
