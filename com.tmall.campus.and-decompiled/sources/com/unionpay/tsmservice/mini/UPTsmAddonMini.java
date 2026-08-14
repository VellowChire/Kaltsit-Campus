package com.unionpay.tsmservice.mini;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.unionpay.tsmservice.mini.ITsmCallback;
import com.unionpay.tsmservice.mini.ITsmServiceMini;
import com.unionpay.tsmservice.mini.data.Constant;
import com.unionpay.tsmservice.mini.request.QueryVendorPayStatusRequestParams;
import com.unionpay.tsmservice.mini.request.wrapper.BaseRequestParamsWrapper;
import com.unionpay.tsmservice.mini.request.wrapper.QueryVendorPayStatusRequestParamsWrapper;
import com.unionpay.tsmservice.mini.result.wrapper.BaseResultCallbackWrapper;
import com.unionpay.tsmservice.mini.result.wrapper.QueryVendorPayStatusResultCallbackWrapper;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class UPTsmAddonMini {

    /* JADX INFO: renamed from: a */
    private static UPTsmAddonMini f75465a;

    /* JADX INFO: renamed from: b */
    private static CopyOnWriteArrayList f75466b;

    /* JADX INFO: renamed from: c */
    private final Handler.Callback f75467c;

    /* JADX INFO: renamed from: d */
    private ITsmServiceMini f75468d;

    /* JADX INFO: renamed from: e */
    private final Handler f75469e;

    /* JADX INFO: renamed from: f */
    private Context f75470f;

    /* JADX INFO: renamed from: g */
    private ServiceConnection f75471g;

    /* JADX INFO: renamed from: h */
    private boolean f75472h;

    /* JADX INFO: renamed from: i */
    private boolean f75473i;

    public interface UPTsmConnectionListener {
        void onTsmConnected();

        void onTsmDisconnected();
    }

    /* JADX INFO: renamed from: com.unionpay.tsmservice.mini.UPTsmAddonMini$a */
    final class C23887a {

        /* JADX INFO: renamed from: c */
        private final String f75478c;

        /* JADX INFO: renamed from: d */
        private final BaseRequestParamsWrapper f75479d;

        /* JADX INFO: renamed from: e */
        private final BaseResultCallbackWrapper f75480e;

        /* JADX INFO: renamed from: b */
        private final int f75477b = 4001;

        /* JADX INFO: renamed from: f */
        private final ITsmProgressCallback f75481f = null;

        public C23887a(String str, BaseRequestParamsWrapper baseRequestParamsWrapper, BaseResultCallbackWrapper baseResultCallbackWrapper) {
            this.f75478c = str;
            this.f75479d = baseRequestParamsWrapper;
            this.f75480e = baseResultCallbackWrapper;
        }

        /* JADX INFO: renamed from: a */
        public final int m83250a() {
            if (!UPTsmAddonMini.this.m83248c() || !UPTsmAddonMini.this.m83243a(this.f75478c)) {
                return -8;
            }
            if (this.f75479d.isParamsValid() && this.f75480e != null) {
                try {
                    JSONObject reserveJSONObject = this.f75479d.getReserveJSONObject();
                    JSONObject requestJSONObject = this.f75479d.getRequestJSONObject();
                    requestJSONObject.put("interfaceId", this.f75477b);
                    return UPTsmAddonMini.this.commonInterface(requestJSONObject, reserveJSONObject, this.f75480e, this.f75481f);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return -3;
        }
    }

    /* JADX INFO: renamed from: com.unionpay.tsmservice.mini.UPTsmAddonMini$b */
    final class BinderC23888b extends ITsmCallback.Stub {

        /* JADX INFO: renamed from: b */
        private final ITsmCallback f75483b;

        /* JADX INFO: renamed from: c */
        private final int f75484c;

        private BinderC23888b(ITsmCallback iTsmCallback, int i) {
            this.f75483b = iTsmCallback;
            this.f75484c = i;
        }

        public /* synthetic */ BinderC23888b(UPTsmAddonMini uPTsmAddonMini, ITsmCallback iTsmCallback, int i, byte b) {
            this(iTsmCallback, i);
        }

        @Override // com.unionpay.tsmservice.mini.ITsmCallback
        public final void onError(String str, String str2) {
            ITsmCallback iTsmCallback = this.f75483b;
            if (iTsmCallback != null) {
                iTsmCallback.onError(str, str2);
            }
        }

        @Override // com.unionpay.tsmservice.mini.ITsmCallback
        public final void onResult(Bundle bundle) {
            if (this.f75483b != null) {
                bundle.putInt("interfaceId", this.f75484c);
                this.f75483b.onResult(bundle);
            }
        }
    }

    private UPTsmAddonMini(Context context) {
        Handler.Callback callback = new Handler.Callback() { // from class: com.unionpay.tsmservice.mini.UPTsmAddonMini.1
            @Override // android.os.Handler.Callback
            public final synchronized boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    UPTsmAddonMini.this.m83239a();
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                UPTsmAddonMini.this.m83245b();
                return true;
            }
        };
        this.f75467c = callback;
        this.f75468d = null;
        this.f75469e = new Handler(Looper.getMainLooper(), callback);
        this.f75471g = null;
        this.f75472h = false;
        this.f75473i = false;
        this.f75470f = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m83239a() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75466b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (UPTsmConnectionListener uPTsmConnectionListener : f75466b) {
                if (uPTsmConnectionListener != null) {
                    uPTsmConnectionListener.onTsmConnected();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m83243a(String str) {
        String strM83244b = m83244b("com.unionpay.tsmservice");
        return strM83244b != null && strM83244b.compareTo(str) >= 0;
    }

    /* JADX INFO: renamed from: b */
    private String m83244b(String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = this.f75470f.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionName;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m83245b() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75466b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (UPTsmConnectionListener uPTsmConnectionListener : f75466b) {
                if (uPTsmConnectionListener != null) {
                    uPTsmConnectionListener.onTsmDisconnected();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m83248c() {
        String strM83244b = m83244b("com.unionpay.tsmservice");
        if (strM83244b == null || strM83244b.compareTo(Constant.SUPPORTED_MIN_APK_VERSION) < 0) {
            return false;
        }
        if (strM83244b.compareTo(Constant.APK_VERSION_010018) >= 0) {
            this.f75473i = true;
            return true;
        }
        if (strM83244b.compareTo(Constant.APK_VERSION_010012) >= 0 && strM83244b.compareTo(Constant.APK_VERSION_010016) <= 0) {
            this.f75473i = false;
            return true;
        }
        if (strM83244b.compareTo(Constant.APK_VERSION_010017) != 0 && strM83244b.compareTo(Constant.SUPPORTED_MIN_APK_VERSION) != 0) {
            return false;
        }
        this.f75473i = false;
        return true;
    }

    public static synchronized UPTsmAddonMini getInstance(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (f75465a == null) {
                f75465a = new UPTsmAddonMini(context.getApplicationContext());
            }
            if (f75466b == null) {
                f75466b = new CopyOnWriteArrayList();
            }
            return f75465a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addConnectionListener(UPTsmConnectionListener uPTsmConnectionListener) {
        if (uPTsmConnectionListener != null) {
            f75466b.add(uPTsmConnectionListener);
        }
    }

    public boolean bind() {
        try {
            if (this.f75471g == null) {
                this.f75471g = new ServiceConnection() { // from class: com.unionpay.tsmservice.mini.UPTsmAddonMini.2
                    @Override // android.content.ServiceConnection
                    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        UPTsmAddonMini.this.f75472h = true;
                        UPTsmAddonMini.this.f75468d = ITsmServiceMini.Stub.asInterface(iBinder);
                        UPTsmAddonMini.this.f75469e.sendEmptyMessage(0);
                    }

                    @Override // android.content.ServiceConnection
                    public final synchronized void onServiceDisconnected(ComponentName componentName) {
                        UPTsmAddonMini.this.f75472h = false;
                        UPTsmAddonMini.this.f75468d = null;
                        UPTsmAddonMini.this.f75469e.sendEmptyMessage(1);
                    }
                };
            }
            if (this.f75472h) {
                return true;
            }
            Intent intent = new Intent("com.unionpay.tsmservice.UPServiceTsmMini");
            intent.setPackage("com.unionpay.tsmservice");
            return this.f75470f.bindService(intent, this.f75471g, 1);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0051 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x0007, B:11:0x0012, B:15:0x0018, B:20:0x0023, B:24:0x002b, B:27:0x0031, B:34:0x0041, B:37:0x004e, B:32:0x003c, B:38:0x0051), top: B:45:0x0007, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int commonInterface(JSONObject jSONObject, JSONObject jSONObject2, ITsmCallback iTsmCallback, ITsmProgressCallback iTsmProgressCallback) {
        if (jSONObject == null || iTsmCallback == null) {
            return -3;
        }
        int iOptInt = jSONObject.optInt("interfaceId", -1);
        if (iOptInt == -1) {
            return -3;
        }
        if (this.f75468d == null) {
            return -1;
        }
        if (!m83243a(Constant.APK_VERSION_010078)) {
            return -8;
        }
        if (!m83248c()) {
            return -8;
        }
        if (!this.f75473i) {
            return this.f75468d.commonInterface(jSONObject.toString(), jSONObject2.toString(), new BinderC23888b(this, iTsmCallback, iOptInt, (byte) 0), iTsmProgressCallback);
        }
        if (jSONObject2 != null) {
            try {
                jSONObject2.put("jarVersionCode", 79);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (jSONObject2 == null) {
                try {
                    jSONObject2.put("packageName", this.f75470f.getPackageName());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                return this.f75468d.commonInterface(jSONObject.toString(), jSONObject2.toString(), new BinderC23888b(this, iTsmCallback, iOptInt, (byte) 0), iTsmProgressCallback);
            }
        } else if (jSONObject2 == null) {
        }
    }

    public Context getContext() {
        return this.f75470f;
    }

    public synchronized int getListenerCount() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75466b;
        if (copyOnWriteArrayList == null) {
            return 0;
        }
        return copyOnWriteArrayList.size();
    }

    public boolean isConnected() {
        return this.f75472h;
    }

    public synchronized int queryVendorPayStatus(QueryVendorPayStatusRequestParams queryVendorPayStatusRequestParams, ITsmCallback iTsmCallback) {
        return new C23887a(Constant.APK_VERSION_010078, new QueryVendorPayStatusRequestParamsWrapper(queryVendorPayStatusRequestParams), new QueryVendorPayStatusResultCallbackWrapper(4001, iTsmCallback)).m83250a();
    }

    public synchronized void removeConnectionListener(UPTsmConnectionListener uPTsmConnectionListener) {
        if (uPTsmConnectionListener != null) {
            f75466b.remove(uPTsmConnectionListener);
        }
    }

    public void unbind() {
        ServiceConnection serviceConnection = this.f75471g;
        if (serviceConnection == null || !this.f75472h) {
            return;
        }
        this.f75470f.unbindService(serviceConnection);
        this.f75472h = false;
    }
}
