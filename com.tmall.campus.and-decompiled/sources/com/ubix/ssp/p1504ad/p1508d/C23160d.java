package com.ubix.ssp.p1504ad.p1508d;

import android.net.Uri;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23160d {

    /* JADX INFO: renamed from: a */
    private String f71816a;

    /* JADX INFO: renamed from: b */
    private String f71817b;

    /* JADX INFO: renamed from: c */
    private boolean f71818c;

    public C23160d(String str, String str2, boolean z) {
        this.f71816a = str;
        this.f71817b = str2;
        this.f71818c = z;
    }

    /* JADX INFO: renamed from: a */
    public static C23160d m78963a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Uri uri = Uri.parse(str);
            return new C23160d(uri.getScheme(), uri.getHost(), z);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m78964a(String str) {
        if (TextUtils.isEmpty(this.f71817b)) {
            return false;
        }
        return this.f71817b.equals("host") || this.f71817b.equals(str);
    }

    /* JADX INFO: renamed from: b */
    private boolean m78965b(String str) {
        if (TextUtils.isEmpty(this.f71816a)) {
            return false;
        }
        return this.f71816a.equals(NativeModel.JSON_KEY_SCHEME) || this.f71816a.equals(str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m78966a(String str, String str2) {
        if (m78965b(str) && m78964a(str2)) {
            if (this.f71818c) {
                return false;
            }
            this.f71818c = true;
        }
        return true;
    }
}
