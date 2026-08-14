package p007cj.mobile.p015wm.adIdUtils.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import p007cj.mobile.p015wm.adIdUtils.oaid.IGetter;
import p007cj.mobile.p015wm.adIdUtils.oaid.IOAID;
import p007cj.mobile.p015wm.adIdUtils.oaid.OAIDException;
import p007cj.mobile.p015wm.adIdUtils.oaid.OAIDLog;
import p007cj.mobile.p015wm.adIdUtils.oaid.impl.OAIDService;
import p007cj.mobile.p015wm.adIdUtils.oaid.lib.uodis.opendevice.aidl.OpenDeviceIdentifierService;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class HuaweiImpl extends IOAID {
    public final Context context;
    public String packageName;
    public final String PACKAGE_NAME1 = dexc.dexa("dpn/ivbxfj/ixje");
    public final String PACKAGE_NAME2 = dexc.dexa("dpn/ivbxfj/ixje/uw");
    public final String PACKAGE_NAME3 = dexc.dexa("dpn/ivbxfj/int");
    public final String ACTION = dexc.dexa("dpn/vpejt/pqfoefwjdf/PQFOJET`TFSWJDF");

    public HuaweiImpl(Context context) {
        this.context = context;
    }

    public static /* synthetic */ String dexa(IBinder iBinder) throws OAIDException, RemoteException {
        OpenDeviceIdentifierService openDeviceIdentifierServiceAsInterface = OpenDeviceIdentifierService.Stub.asInterface(iBinder);
        if (openDeviceIdentifierServiceAsInterface.isOaidTrackLimited()) {
            throw new OAIDException(dexc.dexa("IvbxfjJnqm!Vtfs!ibt!ejtbcmfe!bewfsujtjoh!jefoujgjfs"));
        }
        return openDeviceIdentifierServiceAsInterface.getOaid();
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.IOAID
    public void doGet(IGetter iGetter) {
        Context context = this.context;
        if (context == null || iGetter == null) {
            return;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), dexc.dexa("qqt`pbje"));
            if (!TextUtils.isEmpty(string)) {
                OAIDLog.print(dexc.dexa("IvbxfjJnqm!Hfu!pbje!gspn!hmpcbm!tfuujoht-pbje>") + string);
                iGetter.onOAIDGetComplete(string);
                return;
            }
        } catch (Exception e) {
            OAIDLog.print(e);
        }
        if (TextUtils.isEmpty(this.packageName) && !supported()) {
            iGetter.onOAIDGetError(new OAIDException(dexc.dexa("IvbxfjJnqm!opu!tvqqpsufe")));
            return;
        }
        Intent intent = new Intent(this.ACTION);
        intent.setPackage(this.packageName);
        OAIDService.bind(this.context, intent, iGetter, new OAIDService.RemoteCaller() { // from class: cj.mobile.wm.adIdUtils.oaid.impl.HuaweiImpl$$ExternalSyntheticLambda0
            @Override // cj.mobile.wm.adIdUtils.oaid.impl.OAIDService.RemoteCaller
            public final String callRemoteInterface(IBinder iBinder) {
                return HuaweiImpl.dexa(iBinder);
            }
        });
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.IOAID
    public boolean supported() {
        if (this.context == null) {
            return false;
        }
        if (IOAID.checkDone) {
            return IOAID.isSupported;
        }
        try {
            OAIDLog.print(dexc.dexa("IvbxfjJnqm!difdl!tvqqpsufe"));
            IOAID.checkDone = true;
            PackageManager packageManager = this.context.getPackageManager();
            if (packageManager.getPackageInfo(this.PACKAGE_NAME1, 0) != null) {
                this.packageName = this.PACKAGE_NAME1;
                IOAID.isSupported = true;
            } else if (packageManager.getPackageInfo(this.PACKAGE_NAME2, 0) != null) {
                this.packageName = this.PACKAGE_NAME2;
                IOAID.isSupported = true;
            } else {
                String str = this.PACKAGE_NAME3;
                this.packageName = str;
                IOAID.isSupported = packageManager.getPackageInfo(str, 0) != null;
            }
        } catch (Throwable th) {
            OAIDLog.print(dexc.dexa("IvbxfjJnqm!difdl!tvqqpsufe!gbjm-") + th);
        }
        return IOAID.isSupported;
    }
}
