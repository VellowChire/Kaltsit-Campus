package com.kwad.sdk.liteapi.oaid.helpers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.oaid.helpers.HONORProxy;
import com.kwad.sdk.liteapi.oaid.interfaces.HONORInterface;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class HONORDeviceIDHelper {
    private static final String TAG = "HONORDeviceIDHelper";
    private Context mContext;
    private final LinkedBlockingQueue<IBinder> mLinkedBlockingQueue = new LinkedBlockingQueue<>(1);
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.liteapi.oaid.helpers.HONORDeviceIDHelper.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                LiteApiLogger.m70220d(HONORDeviceIDHelper.TAG, "onServiceConnected ： " + iBinder);
                HONORDeviceIDHelper.this.mLinkedBlockingQueue.put(iBinder);
            } catch (Exception e) {
                LiteApiLogger.m70221d(HONORDeviceIDHelper.TAG, e);
            }
        }
    };

    public HONORDeviceIDHelper(Context context) {
        this.mContext = context;
    }

    public HONORProxy.C15418c getAdInfo() {
        Context context;
        ServiceConnection serviceConnection;
        HONORProxy hONORProxy = new HONORProxy();
        hONORProxy.mContext = this.mContext;
        try {
            Intent intent = new Intent();
            intent.setAction("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            if (hONORProxy.isAdvertisingIdAvailable(this.mContext) && this.mContext.bindService(intent, this.serviceConnection, 1)) {
                try {
                    try {
                        hONORProxy.info = new HONORProxy.C15418c();
                        HONORInterface.BinderC15426a binderC15426a = new HONORInterface.BinderC15426a(this.mLinkedBlockingQueue.take());
                        binderC15426a.getIDs(hONORProxy.mBinderOne);
                        binderC15426a.getBoos(hONORProxy.mBinderTwo);
                        hONORProxy.mCountDownLatch.await(C3774b.f5560a, TimeUnit.MICROSECONDS);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    } catch (Exception e) {
                        LiteApiLogger.m70221d(TAG, e);
                        context = this.mContext;
                        serviceConnection = this.serviceConnection;
                    }
                    context.unbindService(serviceConnection);
                } catch (Throwable th) {
                    this.mContext.unbindService(this.serviceConnection);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            LiteApiLogger.m70220d(TAG, "getOAID honor service not found" + th2);
        }
        return hONORProxy.info;
    }

    public String getOAID() {
        String string;
        try {
            string = Settings.Global.getString(this.mContext.getContentResolver(), "oaid");
        } catch (Throwable th) {
            th = th;
            string = "";
        }
        try {
            if (TextUtils.isEmpty(string)) {
                string = Settings.Secure.getString(this.mContext.getContentResolver(), "oaid");
            }
            LiteApiLogger.m70222i(TAG, "getOAID secure: " + string);
        } catch (Throwable th2) {
            th = th2;
            LiteApiLogger.printStackTrace(th);
        }
        if (string != null && !string.isEmpty()) {
            return string;
        }
        HONORProxy.C15418c adInfo = getAdInfo();
        return adInfo != null ? adInfo.f59688id : "";
    }
}
