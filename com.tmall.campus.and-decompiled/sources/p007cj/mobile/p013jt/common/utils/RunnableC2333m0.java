package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2333m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f3307b;

    public RunnableC2333m0(String str, String str2) {
        this.f3306a = str;
        this.f3307b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Context appContext = JuTuiAdSdk.getAppContext();
            if (appContext == null) {
                return;
            }
            if (!Geocoder.isPresent()) {
                C2168a.m1335a("Geocoder not available");
                return;
            }
            List<Address> fromLocation = new Geocoder(appContext).getFromLocation(Double.parseDouble(this.f3306a), Double.parseDouble(this.f3307b), 1);
            String str = "";
            if (fromLocation != null && fromLocation.size() > 0) {
                String countryCode = fromLocation.get(0).getCountryCode();
                if (!C2310e1.m1476a(countryCode)) {
                    SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
                    editorEdit.putString("last_country_code", countryCode);
                    editorEdit.commit();
                }
                str = countryCode;
            }
            C2168a.m1335a(" onLocationChanged latitude=" + this.f3306a + "&longitude=" + this.f3307b + "&countryCode=" + str);
        } catch (Exception e) {
            C2168a.m1338b("Failed to get country code from location: " + e.getMessage());
        }
    }
}
