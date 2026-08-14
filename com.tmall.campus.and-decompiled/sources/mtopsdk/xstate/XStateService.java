package mtopsdk.xstate;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.xstate.aidl.IXState;

/* JADX INFO: loaded from: classes8.dex */
public class XStateService extends Service {
    private static final String TAG = "mtopsdk.XStateService";
    IXState.Stub stub = null;
    Object lock = new Object();

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        synchronized (this.lock) {
            try {
                if (this.stub == null) {
                    XStateStub xStateStub = new XStateStub();
                    this.stub = xStateStub;
                    try {
                        xStateStub.init();
                    } catch (RemoteException e) {
                        TBSdkLog.m86613e(TAG, "[onBind]init() exception", e);
                    } catch (Throwable th) {
                        TBSdkLog.m86613e(TAG, "[onBind]init() error", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[onBind] XStateService  stub= " + this.stub.hashCode());
        }
        return this.stub;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.lock) {
            try {
                IXState.Stub stub = this.stub;
                if (stub != null) {
                    try {
                        try {
                            stub.unInit();
                        } catch (RemoteException e) {
                            TBSdkLog.m86613e(TAG, "[onDestroy]unInit() exception", e);
                        }
                    } catch (Throwable th) {
                        TBSdkLog.m86613e(TAG, "[onDestroy]unInit() error", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public class XStateStub extends IXState.Stub {
        public XStateStub() {
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public String removeKey(String str) throws RemoteException {
            return XStateDelegate.removeKey(str);
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void setValue(String str, String str2) throws RemoteException {
            XStateDelegate.setValue(str, str2);
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void init() throws RemoteException {
            XStateDelegate.init(XStateService.this.getBaseContext());
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void unInit() throws RemoteException {
            XStateDelegate.unInit();
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public String getValue(String str) throws RemoteException {
            return XStateDelegate.getValue(str);
        }
    }
}
