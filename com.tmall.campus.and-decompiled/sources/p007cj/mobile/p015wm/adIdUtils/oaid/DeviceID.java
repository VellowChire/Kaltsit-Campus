package p007cj.mobile.p015wm.adIdUtils.oaid;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import p007cj.mobile.p015wm.adIdUtils.oaid.impl.OAIDFactory;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceID implements IGetter {
    public Application application;
    public String oaid;

    public static void getOAID(Context context, IGetter iGetter) {
        OAIDFactory.create(context).doGet(iGetter);
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.IGetter
    public void onOAIDGetComplete(String str) {
        if (TextUtils.isEmpty(str)) {
            onOAIDGetError(new OAIDException(dexc.dexa("PBJE!jt!fnquz")));
            return;
        }
        this.oaid = str;
        OAIDLog.print(dexc.dexa("poPBJEHfuDpnqmfuf!pbje>") + this.oaid);
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.IGetter
    public void onOAIDGetError(Exception exc) {
        OAIDLog.printE(dexc.dexa("poPBJEHfuFssps!fssps>") + exc.toString());
    }
}
