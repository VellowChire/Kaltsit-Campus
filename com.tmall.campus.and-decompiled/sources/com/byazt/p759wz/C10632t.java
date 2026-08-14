package com.byazt.p759wz;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8575y;
import com.byazt.p505ln.C8805a;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.wz.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 15})
public class C10632t extends C10630i implements InterfaceC8941t {
    public C10632t(Context context, C7088k c7088k, String str) {
        super(context, c7088k, str);
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: z */
    public boolean mo51794z() {
        if (this.f48414t.mo28227h() != null) {
            String strM27665a = this.f48414t.mo28227h().m27665a();
            if (!TextUtils.isEmpty(strM27665a)) {
                C7065cz.m27664vf((String) null);
                Uri uri = Uri.parse(strM27665a);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                C11136po.m54539t(intent);
                HashMap map = new HashMap();
                map.put("source", "AndroidRDMLicManager");
                map.put(NativeModel.JSON_KEY_SCHEME, C11136po.m54556vf(strM27665a));
                C8567dt.m39501vf(this.f48414t, this.f48397dt, map, this.f48405ju);
                try {
                    Context context = getContext();
                    C11136po.m54575vf(this.f48405ju, this.f48414t, this.f48397dt, mo41810mj());
                    C8805a.startActivity(context, intent, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
                    C8567dt.m39498vf(this.f48414t, this.f48397dt, (Throwable) null, this.f48405ju, true);
                    C8575y.m39660vf().m39662vf(this.f48414t, this.f48397dt, this.f48405ju, mo41810mj(), null);
                    return true;
                } catch (Throwable th) {
                    C8567dt.m39468t(this.f48414t, this.f48397dt, "open_fallback_download");
                    C8567dt.m39498vf(this.f48414t, this.f48397dt, th, this.f48405ju, false);
                }
            } else {
                m51818l();
            }
        }
        return false;
    }
}
