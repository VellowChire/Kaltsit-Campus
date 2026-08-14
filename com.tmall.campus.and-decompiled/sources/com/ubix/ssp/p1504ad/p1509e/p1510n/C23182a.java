package com.ubix.ssp.p1504ad.p1509e.p1510n;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ubix.ssp.open.comm.AdActivity;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23182a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    String f72210a;

    public C23182a() {
    }

    public C23182a(String str) {
        this.f72210a = str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (!new String(C23322m.m80127a().m80131a(AdActivity.INSTALL_ACTION)).equals(intent.getAction()) || intent.getData() == null) {
                return;
            }
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            if (!schemeSpecificPart.equals(this.f72210a) || C23183b.f72212b.get(schemeSpecificPart) == null) {
                return;
            }
            C23241a c23241a = C23183b.f72212b.get(schemeSpecificPart);
            C23183b.f72212b.remove(schemeSpecificPart);
            C23183b.m79260b().mo79266a(context, schemeSpecificPart, c23241a);
        } catch (Throwable unused) {
        }
    }
}
