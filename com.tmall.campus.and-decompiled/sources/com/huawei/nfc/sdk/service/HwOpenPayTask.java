package com.huawei.nfc.sdk.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService;
import com.huawei.nfc.sdk.service.ICUPOnlinePayService;
import com.unionpay.utils.C23900j;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class HwOpenPayTask {
    private static final String BANK_OPEN_API_PAY_ACTION = "com.huawei.nfc.action.OPEN_AIDL_API_PAY";
    private static final String TAG = "HwOpenPayTask";
    private static final String WALLET_PACKAGE_NAME = "com.huawei.wallet";
    private boolean haveInitService;
    private WeakReference mContext;
    private ICUPOnlinePayService mOpenService;
    private IHwPayResultCallBack payResultCallBack;
    private IHwResultCallBack resultCallBack;
    private final byte[] lock = new byte[0];
    private ServiceConnection mNfcServiceConnection = new MyServiceConnection();
    private ICUPOnlinePayCallBackService hwPayCallBackService = new ICUPOnlinePayCallBackService.Stub() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.1
        @Override // com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService
        public void onError(String str, String str2) {
            C23900j.m83305b(HwOpenPayTask.TAG, "getUnionOnlinePayStatus---onError--- errorCode is " + str + " and errorMsg is " + str2);
            if (HwOpenPayTask.this.payResultCallBack != null) {
                HwOpenPayTask.this.payResultCallBack.onError(str, str2);
                HwOpenPayTask.this.payResultCallBack = null;
            }
            if (HwOpenPayTask.this.haveInitService) {
                HwOpenPayTask.this.disConnect();
            }
        }

        @Override // com.huawei.nfc.sdk.service.ICUPOnlinePayCallBackService
        public void onResult(Bundle bundle) {
            C23900j.m83305b(HwOpenPayTask.TAG, "getUnionOnlinePayStatus---onResult---");
            if (HwOpenPayTask.this.payResultCallBack != null) {
                HwOpenPayTask.this.payResultCallBack.onResult(bundle);
                HwOpenPayTask.this.payResultCallBack = null;
            }
            if (HwOpenPayTask.this.haveInitService) {
                HwOpenPayTask.this.disConnect();
            }
        }
    };

    public interface IHwPayResultCallBack {
        void onError(String str, String str2);

        void onResult(Bundle bundle);
    }

    public interface IHwResultCallBack {
        void onResult(int i, Bundle bundle);
    }

    class MyServiceConnection implements ServiceConnection {
        private MyServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C23900j.m83305b(HwOpenPayTask.TAG, "---onServiceConnected---begin");
            synchronized (HwOpenPayTask.this.lock) {
                HwOpenPayTask.this.mOpenService = ICUPOnlinePayService.Stub.asInterface(iBinder);
                C23900j.m83305b(HwOpenPayTask.TAG, "---onServiceConnected---");
                HwOpenPayTask.this.lock.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C23900j.m83305b(HwOpenPayTask.TAG, "---onServiceDisconnected---begin");
            synchronized (HwOpenPayTask.this.lock) {
                C23900j.m83305b(HwOpenPayTask.TAG, "---onServiceDisconnected---");
                HwOpenPayTask.this.mOpenService = null;
                HwOpenPayTask.this.lock.notifyAll();
            }
        }
    }

    public interface SupportCapacityResult {
        public static final int CAPACITY_RESULT_NOT_SUPPORT = 0;
        public static final int CAPACITY_RESULT_SUPPORT = 1;
    }

    public HwOpenPayTask(Context context) {
        this.mContext = new WeakReference(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disConnect() {
        if (this.haveInitService) {
            this.haveInitService = false;
            this.mOpenService = null;
            if (this.mContext == null || this.mNfcServiceConnection == null) {
                return;
            }
            C23900j.m83305b(TAG, "---unbindService---start");
            try {
                Context context = (Context) this.mContext.get();
                if (context != null) {
                    context.unbindService(this.mNfcServiceConnection);
                }
            } catch (Exception unused) {
            }
            C23900j.m83305b(TAG, "---unbindService---end");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failResult() {
        C23900j.m83305b(TAG, "--failResult--:");
        IHwResultCallBack iHwResultCallBack = this.resultCallBack;
        if (iHwResultCallBack != null) {
            iHwResultCallBack.onResult(0, new Bundle());
        }
        IHwPayResultCallBack iHwPayResultCallBack = this.payResultCallBack;
        if (iHwPayResultCallBack != null) {
            iHwPayResultCallBack.onError("003", "WALLET VERSION LOWER");
        }
        disConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initNfcService() {
        String str;
        String str2;
        Context context;
        synchronized (this.lock) {
            try {
                if (this.mOpenService == null) {
                    Intent intent = new Intent(BANK_OPEN_API_PAY_ACTION);
                    intent.setPackage(WALLET_PACKAGE_NAME);
                    C23900j.m83305b(TAG, "---bindService---start");
                    WeakReference weakReference = this.mContext;
                    boolean zBindService = (weakReference == null || (context = (Context) weakReference.get()) == null) ? false : context.bindService(intent, this.mNfcServiceConnection, 1);
                    C23900j.m83305b(TAG, "---bindService---end:" + zBindService);
                    if (zBindService) {
                        this.haveInitService = true;
                        if (this.mOpenService == null) {
                            try {
                                C23900j.m83305b(TAG, "--waiting--");
                                this.lock.wait();
                            } catch (Exception unused) {
                                C23900j.m83306c(TAG, "---InterruptedException--");
                                failResult();
                            }
                        } else {
                            str = TAG;
                            str2 = "---initNfcService---isConnection mOpenService not null";
                        }
                    } else {
                        failResult();
                    }
                } else {
                    str = TAG;
                    str2 = "---initNfcService---mOpenService not null";
                }
                C23900j.m83305b(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void getUnionOnlinePayStatus(final IHwPayResultCallBack iHwPayResultCallBack) {
        Executors.newCachedThreadPool().execute(new Runnable() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (HwOpenPayTask.this.lock) {
                    HwOpenPayTask.this.payResultCallBack = iHwPayResultCallBack;
                    HwOpenPayTask.this.initNfcService();
                    if (HwOpenPayTask.this.mOpenService != null) {
                        try {
                            C23900j.m83305b(HwOpenPayTask.TAG, "getUnionOnlinePayStatus");
                            HwOpenPayTask.this.mOpenService.getUnionOnlinePayStatus(HwOpenPayTask.this.hwPayCallBackService);
                        } catch (Exception unused) {
                            C23900j.m83306c(HwOpenPayTask.TAG, "getUnionOnlinePayStatus---RemoteException--");
                            HwOpenPayTask.this.failResult();
                        }
                    } else {
                        C23900j.m83305b(HwOpenPayTask.TAG, "mOpenService is null");
                    }
                }
            }
        });
    }

    public void supportCapacity(final String str, final IHwResultCallBack iHwResultCallBack) {
        Executors.newCachedThreadPool().execute(new Runnable() { // from class: com.huawei.nfc.sdk.service.HwOpenPayTask.2
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                HwOpenPayTask hwOpenPayTask;
                synchronized (HwOpenPayTask.this.lock) {
                    HwOpenPayTask.this.resultCallBack = iHwResultCallBack;
                    HwOpenPayTask.this.initNfcService();
                    if (HwOpenPayTask.this.mOpenService != null) {
                        try {
                            try {
                                C23900j.m83305b(HwOpenPayTask.TAG, "supportCapacity capacity is " + str);
                                boolean zSupportCapacity = HwOpenPayTask.this.mOpenService.supportCapacity(str);
                                C23900j.m83305b(HwOpenPayTask.TAG, "supportCapacity result is " + zSupportCapacity);
                                IHwResultCallBack iHwResultCallBack2 = iHwResultCallBack;
                                if (iHwResultCallBack2 != null) {
                                    iHwResultCallBack2.onResult(zSupportCapacity ? 1 : 0, new Bundle());
                                }
                                hwOpenPayTask = HwOpenPayTask.this;
                            } catch (Exception unused) {
                                C23900j.m83306c(HwOpenPayTask.TAG, "supportCapacity---RemoteException--");
                                iHwResultCallBack.onResult(0, new Bundle());
                                hwOpenPayTask = HwOpenPayTask.this;
                            }
                            hwOpenPayTask.disConnect();
                        } catch (Throwable th) {
                            HwOpenPayTask.this.disConnect();
                            throw th;
                        }
                    } else {
                        C23900j.m83305b(HwOpenPayTask.TAG, "mOpenService is null");
                    }
                }
            }
        });
    }
}
