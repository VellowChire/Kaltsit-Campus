package p007cj.mobile.p015wm.adIdUtils.oaid.impl;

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
import p007cj.mobile.p015wm.adIdUtils.oaid.lib.oplus.stdid.IStdID;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class OppoExtImpl extends OppoImpl {
    public final String ACTION;
    public final String CLASS_NAME;
    public final String PACKAGE_NAME;
    public final Context context;

    public OppoExtImpl(Context context) {
        super(context);
        this.ACTION = dexc.dexa("bdujpo/dpn/pqmvt/tueje/JE`TFSWJDF");
        this.PACKAGE_NAME = dexc.dexa("dpn/dpmpspt/ndt");
        this.CLASS_NAME = dexc.dexa("dpn/pqmvt/tueje/JefoujgzTfswjdf");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String dexb(IBinder iBinder) throws OAIDException, RemoteException {
        try {
            return realGetOUID(iBinder);
        } catch (RemoteException e) {
            throw e;
        } catch (OAIDException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new OAIDException(e3);
        }
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.impl.OppoImpl, p007cj.mobile.p015wm.adIdUtils.oaid.IOAID
    public void doGet(IGetter iGetter) {
        if (this.context == null || iGetter == null) {
            return;
        }
        Intent intent = new Intent(this.ACTION);
        intent.setComponent(new ComponentName(this.PACKAGE_NAME, this.CLASS_NAME));
        OAIDService.bind(this.context, intent, iGetter, new OAIDService.RemoteCaller() { // from class: cj.mobile.wm.adIdUtils.oaid.impl.OppoExtImpl$$ExternalSyntheticLambda0
            @Override // cj.mobile.wm.adIdUtils.oaid.impl.OAIDService.RemoteCaller
            public final String callRemoteInterface(IBinder iBinder) {
                return this.f$0.dexb(iBinder);
            }
        });
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.impl.OppoImpl
    public String getSerId(IBinder iBinder, String str, String str2) throws OAIDException, RemoteException {
        IStdID iStdIDAsInterface = IStdID.Stub.asInterface(iBinder);
        if (iStdIDAsInterface != null) {
            return iStdIDAsInterface.getSerID(str, str2, dexc.dexa("PVJE"));
        }
        throw new OAIDException(dexc.dexa("PqqpFyuJnqm!JTueJE!jt!ovmm"));
    }

    @Override // p007cj.mobile.p015wm.adIdUtils.oaid.impl.OppoImpl, p007cj.mobile.p015wm.adIdUtils.oaid.IOAID
    public boolean supported() {
        if (this.context == null) {
            return false;
        }
        if (IOAID.checkDone) {
            return IOAID.isSupported;
        }
        try {
            OAIDLog.print(dexc.dexa("PqqpFyuJnqm!difdl!tvqqpsufe"));
            IOAID.checkDone = true;
            IOAID.isSupported = this.context.getPackageManager().getPackageInfo(this.PACKAGE_NAME, 0) != null;
        } catch (Throwable th) {
            OAIDLog.print(dexc.dexa("PqqpFyuJnqm!difdl!tvqqpsufe!gbjm-") + th);
        }
        return IOAID.isSupported;
    }
}
