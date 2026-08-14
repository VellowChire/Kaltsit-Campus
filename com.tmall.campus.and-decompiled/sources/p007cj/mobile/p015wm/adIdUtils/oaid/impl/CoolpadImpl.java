package p007cj.mobile.p015wm.adIdUtils.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import p007cj.mobile.p015wm.adIdUtils.oaid.IGetter;
import p007cj.mobile.p015wm.adIdUtils.oaid.IOAID;
import p007cj.mobile.p015wm.adIdUtils.oaid.OAIDException;
import p007cj.mobile.p015wm.adIdUtils.oaid.OAIDLog;
import p007cj.mobile.p015wm.adIdUtils.oaid.impl.OAIDService;
import p007cj.mobile.p015wm.adIdUtils.oaid.lib.coolpad.deviceidsupport.IDeviceIdManager;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class CoolpadImpl extends IOAID {
    public final Context context;
    public final String PACKAGE_NAME = dexc.dexa("dpn/dppmqbe/efwjdfjetvqqpsu");
    public final String CLASS_NAME = dexc.dexa("dpn/dppmqbe/efwjdfjetvqqpsu/EfwjdfJeTfswjdf");

    public CoolpadImpl(Context context) {
        if (context instanceof Application) {
            this.context = context;
        } else {
            this.context = context.getApplicationContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String dexa(IBinder iBinder) throws OAIDException, RemoteException {
        IDeviceIdManager iDeviceIdManagerAsInterface = IDeviceIdManager.Stub.asInterface(iBinder);
        if (iDeviceIdManagerAsInterface != null) {
            return iDeviceIdManagerAsInterface.getOAID(this.context.getPackageName());
        }
        throw new OAIDException(dexc.dexa("DppmqbeJnqm!JEfwjdfJeNbobhfs!jt!ovmm"));
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.IOAID
    public void doGet(IGetter iGetter) {
        if (this.context == null || iGetter == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.PACKAGE_NAME, this.CLASS_NAME));
        OAIDService.bind(this.context, intent, iGetter, new OAIDService.RemoteCaller() { // from class: cj.mobile.wm.adIdUtils.oaid.impl.CoolpadImpl$$ExternalSyntheticLambda0
            @Override // cj.mobile.wm.adIdUtils.oaid.impl.OAIDService.RemoteCaller
            public final String callRemoteInterface(IBinder iBinder) {
                return this.f$0.dexa(iBinder);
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
            OAIDLog.print(dexc.dexa("DppmqbeJnqm!difdl!tvqqpsufe"));
            IOAID.checkDone = true;
            IOAID.isSupported = this.context.getPackageManager().getPackageInfo(this.PACKAGE_NAME, 0) != null;
        } catch (Throwable th) {
            OAIDLog.print(dexc.dexa("DppmqbeJnqm!difdl!tvqqpsufe!gbjm-") + th);
        }
        return IOAID.isSupported;
    }
}
