package com.byazt.gmr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p468js.C8567dt;
import com.byazt.p500lg.C8787i;
import com.byazt.p505ln.C8805a;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uwb.InterfaceC10286z;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gmr.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 120})
public class C8002mj implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public Context f34545a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10286z f34546dt;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f34547i;

    /* JADX INFO: renamed from: t */
    public String f34548t;

    /* JADX INFO: renamed from: vf */
    public C7083i f34549vf;

    public C8002mj(C7083i c7083i, Context context, InterfaceC10286z interfaceC10286z, Map<String, Object> map) {
        this.f34549vf = c7083i;
        this.f34545a = context;
        this.f34546dt = interfaceC10286z;
        this.f34547i = map;
    }

    /* JADX INFO: renamed from: vf */
    public void m35738vf(String str) {
        this.f34548t = str;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        return m35736vf();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35736vf() {
        C7083i c7083i = this.f34549vf;
        if (c7083i == null) {
            C10556t.m51587vf(this.f34547i, C8787i.f38999y);
            return false;
        }
        String strM28044vf = c7083i.m28044vf();
        if (this.f34546dt.mo28482w() != 3 || TextUtils.isEmpty(strM28044vf)) {
            C10556t.m51587vf(this.f34547i, C8787i.f38999y);
            return false;
        }
        boolean zM35737a = m35737a(strM28044vf);
        if (zM35737a) {
            m35732a();
            C10556t.m51587vf(this.f34547i, C8787i.f38997t);
        } else {
            m35735vf(false);
            C10556t.m51587vf(this.f34547i, C8787i.f38994g);
        }
        return zM35737a;
    }

    /* JADX INFO: renamed from: a */
    private void m35732a() {
        new CountDownTimer(C3774b.f5560a, C3774b.f5560a) { // from class: com.byazt.gmr.mj.1
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (C9420y.m44864qa() == null || C9420y.m44864qa().m44954vf()) {
                    C8002mj.this.m35735vf(true);
                } else {
                    C8002mj.this.m35735vf(false);
                }
            }
        }.start();
    }

    /* JADX INFO: renamed from: a */
    public boolean m35737a(String str) {
        if (this.f34545a == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            C8805a.startActivity(this.f34545a, intent, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35735vf(boolean z) {
        if (z) {
            C8567dt.m39452a(m35733t(), this.f34548t, "quickapp_success");
        } else {
            C8567dt.m39452a(m35733t(), this.f34548t, "quickapp_fail");
        }
    }

    /* JADX INFO: renamed from: t */
    private C7088k m35733t() {
        return C10556t.m51574vf(this.f34546dt, this.f34547i);
    }
}
