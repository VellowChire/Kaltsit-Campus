package com.unionpay.tsmservice.p1579mi.mini;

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
import com.unionpay.tsmservice.p1579mi.mini.ITsmCallback;
import com.unionpay.tsmservice.p1579mi.mini.ITsmServiceMini;
import com.unionpay.tsmservice.p1579mi.mini.data.Constant;
import com.unionpay.tsmservice.p1579mi.mini.request.QueryVendorPayStatusRequestParams;
import com.unionpay.tsmservice.p1579mi.mini.request.wrapper.BaseRequestParamsWrapper;
import com.unionpay.tsmservice.p1579mi.mini.request.wrapper.QueryVendorPayStatusRequestParamsWrapper;
import com.unionpay.tsmservice.p1579mi.mini.result.wrapper.BaseResultCallbackWrapper;
import com.unionpay.tsmservice.p1579mi.mini.result.wrapper.QueryVendorPayStatusResultCallbackWrapper;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class UPTsmAddonMini {

    /* JADX INFO: renamed from: a */
    private static UPTsmAddonMini f75440a;

    /* JADX INFO: renamed from: b */
    private static CopyOnWriteArrayList f75441b;

    /* JADX INFO: renamed from: c */
    private final Handler.Callback f75442c;

    /* JADX INFO: renamed from: d */
    private ITsmServiceMini f75443d;

    /* JADX INFO: renamed from: e */
    private final Handler f75444e;

    /* JADX INFO: renamed from: f */
    private Context f75445f;

    /* JADX INFO: renamed from: g */
    private ServiceConnection f75446g;

    /* JADX INFO: renamed from: h */
    private boolean f75447h;

    public interface UPTsmConnectionListener {
        void onTsmConnected();

        void onTsmDisconnected();
    }

    /* JADX INFO: renamed from: com.unionpay.tsmservice.mi.mini.UPTsmAddonMini$a */
    final class C23879a {

        /* JADX INFO: renamed from: c */
        private final String f75452c;

        /* JADX INFO: renamed from: d */
        private final BaseRequestParamsWrapper f75453d;

        /* JADX INFO: renamed from: e */
        private final BaseResultCallbackWrapper f75454e;

        /* JADX INFO: renamed from: b */
        private final int f75451b = 4001;

        /* JADX INFO: renamed from: f */
        private final ITsmProgressCallback f75455f = null;

        public C23879a(String str, BaseRequestParamsWrapper baseRequestParamsWrapper, BaseResultCallbackWrapper baseResultCallbackWrapper) {
            this.f75452c = str;
            this.f75453d = baseRequestParamsWrapper;
            this.f75454e = baseResultCallbackWrapper;
        }

        /* JADX INFO: renamed from: a */
        public final int m83237a() {
            if (!UPTsmAddonMini.this.m83232a(this.f75452c)) {
                return -8;
            }
            if (this.f75453d.isParamsValid() && this.f75454e != null) {
                try {
                    JSONObject reserveJSONObject = this.f75453d.getReserveJSONObject();
                    JSONObject requestJSONObject = this.f75453d.getRequestJSONObject();
                    requestJSONObject.put("interfaceId", this.f75451b);
                    return UPTsmAddonMini.this.commonInterface(requestJSONObject, reserveJSONObject, this.f75454e, this.f75455f);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return -3;
        }
    }

    /* JADX INFO: renamed from: com.unionpay.tsmservice.mi.mini.UPTsmAddonMini$b */
    final class BinderC23880b extends ITsmCallback.Stub {

        /* JADX INFO: renamed from: b */
        private final ITsmCallback f75457b;

        /* JADX INFO: renamed from: c */
        private final int f75458c;

        private BinderC23880b(ITsmCallback iTsmCallback, int i) {
            this.f75457b = iTsmCallback;
            this.f75458c = i;
        }

        public /* synthetic */ BinderC23880b(UPTsmAddonMini uPTsmAddonMini, ITsmCallback iTsmCallback, int i, byte b) {
            this(iTsmCallback, i);
        }

        @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
        public final void onError(String str, String str2) {
            ITsmCallback iTsmCallback = this.f75457b;
            if (iTsmCallback != null) {
                iTsmCallback.onError(str, str2);
            }
        }

        @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
        public final void onResult(Bundle bundle) {
            if (this.f75457b != null) {
                bundle.putInt("interfaceId", this.f75458c);
                this.f75457b.onResult(bundle);
            }
        }
    }

    private UPTsmAddonMini(Context context) {
        Handler.Callback callback = new Handler.Callback() { // from class: com.unionpay.tsmservice.mi.mini.UPTsmAddonMini.1
            @Override // android.os.Handler.Callback
            public final synchronized boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    UPTsmAddonMini.this.m83228a();
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                UPTsmAddonMini.this.m83234b();
                return true;
            }
        };
        this.f75442c = callback;
        this.f75443d = null;
        this.f75444e = new Handler(Looper.getMainLooper(), callback);
        this.f75446g = null;
        this.f75447h = false;
        this.f75445f = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m83228a() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75441b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (UPTsmConnectionListener uPTsmConnectionListener : f75441b) {
                if (uPTsmConnectionListener != null) {
                    uPTsmConnectionListener.onTsmConnected();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m83232a(String str) {
        String strM83233b = m83233b("com.unionpay.tsmservice.mi");
        return strM83233b != null && strM83233b.compareTo(str) >= 0;
    }

    /* JADX INFO: renamed from: b */
    private String m83233b(String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = this.f75445f.getPackageManager().getPackageInfo(str, 0);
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
    public synchronized void m83234b() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75441b;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (UPTsmConnectionListener uPTsmConnectionListener : f75441b) {
                if (uPTsmConnectionListener != null) {
                    uPTsmConnectionListener.onTsmDisconnected();
                }
            }
        }
    }

    public static synchronized UPTsmAddonMini getInstance(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (f75440a == null) {
                f75440a = new UPTsmAddonMini(context.getApplicationContext());
            }
            if (f75441b == null) {
                f75441b = new CopyOnWriteArrayList();
            }
            return f75440a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addConnectionListener(UPTsmConnectionListener uPTsmConnectionListener) {
        if (uPTsmConnectionListener != null) {
            f75441b.add(uPTsmConnectionListener);
        }
    }

    public boolean bind() {
        try {
            if (this.f75446g == null) {
                this.f75446g = new ServiceConnection() { // from class: com.unionpay.tsmservice.mi.mini.UPTsmAddonMini.2
                    @Override // android.content.ServiceConnection
                    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        UPTsmAddonMini.this.f75447h = true;
                        UPTsmAddonMini.this.f75443d = ITsmServiceMini.Stub.asInterface(iBinder);
                        UPTsmAddonMini.this.f75444e.sendEmptyMessage(0);
                    }

                    @Override // android.content.ServiceConnection
                    public final synchronized void onServiceDisconnected(ComponentName componentName) {
                        UPTsmAddonMini.this.f75447h = false;
                        UPTsmAddonMini.this.f75443d = null;
                        UPTsmAddonMini.this.f75444e.sendEmptyMessage(1);
                    }
                };
            }
            if (this.f75447h) {
                return true;
            }
            Intent intent = new Intent("com.unionpay.tsmservice.mi.UPServiceTsmMini");
            intent.setPackage("com.unionpay.tsmservice.mi");
            return this.f75445f.bindService(intent, this.f75446g, 1);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0055 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0007, B:11:0x0012, B:15:0x0018, B:20:0x0023, B:22:0x002b, B:25:0x0035, B:32:0x0045, B:35:0x0052, B:30:0x0040, B:36:0x0055), top: B:45:0x0007, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        if (this.f75443d == null) {
            return -1;
        }
        if (!m83232a(Constant.APK_VERSION_010035)) {
            return -8;
        }
        String strM83233b = m83233b("com.unionpay.tsmservice.mi");
        if (strM83233b == null || strM83233b.compareTo(Constant.APK_VERSION_010002) < 0) {
            return this.f75443d.commonInterface(jSONObject.toString(), jSONObject2.toString(), new BinderC23880b(this, iTsmCallback, iOptInt, (byte) 0), iTsmProgressCallback);
        }
        if (jSONObject2 != null) {
            try {
                jSONObject2.put("jarVersionCode", 36);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (jSONObject2 == null) {
                try {
                    jSONObject2.put("packageName", this.f75445f.getPackageName());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                return this.f75443d.commonInterface(jSONObject.toString(), jSONObject2.toString(), new BinderC23880b(this, iTsmCallback, iOptInt, (byte) 0), iTsmProgressCallback);
            }
        } else if (jSONObject2 == null) {
        }
    }

    public Context getContext() {
        return this.f75445f;
    }

    public synchronized int getListenerCount() {
        CopyOnWriteArrayList copyOnWriteArrayList = f75441b;
        if (copyOnWriteArrayList == null) {
            return 0;
        }
        return copyOnWriteArrayList.size();
    }

    public boolean isConnected() {
        return this.f75447h;
    }

    public synchronized int queryVendorPayStatus(QueryVendorPayStatusRequestParams queryVendorPayStatusRequestParams, ITsmCallback iTsmCallback) {
        return new C23879a(Constant.APK_VERSION_010035, new QueryVendorPayStatusRequestParamsWrapper(queryVendorPayStatusRequestParams), new QueryVendorPayStatusResultCallbackWrapper(4001, iTsmCallback)).m83237a();
    }

    public synchronized void removeConnectionListener(UPTsmConnectionListener uPTsmConnectionListener) {
        if (uPTsmConnectionListener != null) {
            f75441b.remove(uPTsmConnectionListener);
        }
    }

    public void unbind() {
        ServiceConnection serviceConnection = this.f75446g;
        if (serviceConnection == null || !this.f75447h) {
            return;
        }
        this.f75445f.unbindService(serviceConnection);
        this.f75447h = false;
    }
}
