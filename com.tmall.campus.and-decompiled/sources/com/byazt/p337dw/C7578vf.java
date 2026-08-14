package com.byazt.p337dw;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8575y;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.wuu.C10556t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 897, 16})
public class C7578vf {

    /* JADX INFO: renamed from: vf */
    public String f32179vf = "";

    /* JADX INFO: renamed from: vf */
    public C7578vf m32425vf(String str) {
        this.f32179vf = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m32426vf(final Context context, final Map<String, Object> map, final InterfaceC10279g interfaceC10279g) {
        if (interfaceC10279g == null || interfaceC10279g.mo28227h() == null) {
            return;
        }
        final String strM27665a = interfaceC10279g.mo28227h().m27665a();
        if (TextUtils.isEmpty(strM27665a)) {
            return;
        }
        C9400jq.m44657w().postDelayed(new Runnable() { // from class: com.byazt.dw.vf.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strM27665a));
                    intent.addFlags(268435456);
                    HashMap map2 = new HashMap();
                    map2.put("source", "LiveDoubleOpenProcessor");
                    map2.put(NativeModel.JSON_KEY_SCHEME, strM27665a);
                    C8567dt.m39501vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), C7578vf.this.f32179vf, (Map<String, Object>) map2, false);
                    C8805a.m40975vf(context, intent, new C8805a.vf() { // from class: com.byazt.dw.vf.1.1
                        @Override // com.byazt.p505ln.C8805a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32159vf() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C8567dt.m39498vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), C7578vf.this.f32179vf, (Throwable) null, false, true);
                            C8575y c8575yM39660vf = C8575y.m39660vf();
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            c8575yM39660vf.m39662vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), C7578vf.this.f32179vf, false, false, null);
                        }

                        @Override // com.byazt.p505ln.C8805a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32160vf(Throwable th) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C8567dt.m39498vf(C10556t.m51574vf(interfaceC10279g, (Map<String, Object>) map), C7578vf.this.f32179vf, th, false, false);
                        }
                    }, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }, 50L);
    }
}
