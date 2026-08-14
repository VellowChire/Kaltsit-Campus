package com.unionpay.p1578b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.huawei.nfc.sdk.service.HwOpenPayTask;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.UPQuerySEPayInfoCallback;
import com.unionpay.UPSEInfoResp;
import com.unionpay.tsmservice.mini.UPTsmAddonMini;
import com.unionpay.tsmservice.mini.data.Constant;
import com.unionpay.tsmservice.mini.request.QueryVendorPayStatusRequestParams;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23900j;
import com.unionpay.utils.UPUtils;

/* JADX INFO: renamed from: com.unionpay.b.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C23847b {

    /* JADX INFO: renamed from: a */
    private Context f75378a;

    /* JADX INFO: renamed from: b */
    private UPQuerySEPayInfoCallback f75379b;

    /* JADX INFO: renamed from: c */
    private UPTsmAddonMini f75380c;

    /* JADX INFO: renamed from: f */
    private boolean f75383f;

    /* JADX INFO: renamed from: h */
    private QueryVendorPayStatusRequestParams f75385h;

    /* JADX INFO: renamed from: i */
    private final Handler.Callback f75386i;

    /* JADX INFO: renamed from: j */
    private final Handler f75387j;

    /* JADX INFO: renamed from: k */
    private final UPTsmAddonMini.UPTsmConnectionListener f75388k;

    /* JADX INFO: renamed from: d */
    private String f75381d = "";

    /* JADX INFO: renamed from: e */
    private String f75382e = "";

    /* JADX INFO: renamed from: g */
    private boolean f75384g = false;

    public C23847b(Context context, UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback) {
        this.f75383f = false;
        C23848c c23848c = new C23848c(this);
        this.f75386i = c23848c;
        this.f75387j = new Handler(c23848c);
        this.f75388k = new C23850e(this);
        this.f75378a = context;
        this.f75379b = uPQuerySEPayInfoCallback;
        this.f75383f = true;
        try {
            System.loadLibrary("entryexpro");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83188a(C23847b c23847b, int i, String str) {
        if (i != 4000) {
            return;
        }
        c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_SUPPORT, str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83189a(C23847b c23847b, Bundle bundle) {
        Context context;
        c23847b.f75381d = bundle.getString("vendorPayName");
        c23847b.f75382e = bundle.getString("vendorPayAliasType");
        int i = bundle.getInt("vendorPayStatus");
        String string = bundle.getString("errorDesc");
        int i2 = bundle.getInt("cardNumber", 0);
        if (!TextUtils.isEmpty(c23847b.f75382e) && (context = c23847b.f75378a) != null) {
            UPUtils.m83257a(context, c23847b.f75382e, "se_type");
        }
        if (i == 0) {
            if (i2 > 0) {
                c23847b.m83191a(c23847b.f75381d, c23847b.f75382e, i2, bundle);
                return;
            } else {
                c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_READY, "card number 0");
                return;
            }
        }
        if (i == 1) {
            c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_READY, "not ready");
        } else if (i == 2 || i == 3 || i == 4) {
            c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_SUPPORT, string);
        } else {
            c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_SUPPORT, string);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m83191a(String str, String str2, int i, Bundle bundle) {
        m83199d();
        UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback = this.f75379b;
        if (uPQuerySEPayInfoCallback != null) {
            uPQuerySEPayInfoCallback.onResult(str, str2, i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m83192a(String str, String str2, String str3, String str4) {
        m83199d();
        UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback = this.f75379b;
        if (uPQuerySEPayInfoCallback != null) {
            uPQuerySEPayInfoCallback.onError(str, str2, str3, str4);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m83193a(String str) {
        PackageInfo packageInfo = null;
        try {
            packageInfo = this.f75378a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        if (packageInfo == null) {
            return false;
        }
        C23900j.m83304a("tsm-client", "tsm version code=" + packageInfo.versionCode);
        return packageInfo.versionCode >= 78;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m83195b(C23847b c23847b, Bundle bundle) {
        if (bundle != null) {
            c23847b.f75381d = "Huawei Pay";
            c23847b.f75382e = o0OO000.OooO0OO.OooO;
            if (!"0000".equals(bundle.getString(Constant.KEY_RESULT_CODE))) {
                c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_NOT_READY, "not ready");
            } else {
                c23847b.m83191a(c23847b.f75381d, c23847b.f75382e, bundle.getInt("cardNumber"), bundle);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ UPQuerySEPayInfoCallback m83196c(C23847b c23847b) {
        c23847b.f75379b = null;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m83197c() {
        String str;
        String str2;
        String str3;
        String str4;
        if (!m83193a("com.unionpay.tsmservice")) {
            if (C23892b.m83285e(this.f75378a, "com.unionpay.tsmservice")) {
                str = this.f75381d;
                str2 = this.f75382e;
                str3 = UPSEInfoResp.ERROR_NOT_SUPPORT;
                str4 = "Tsm service apk version is low";
            } else {
                str = this.f75381d;
                str2 = this.f75382e;
                str3 = UPSEInfoResp.ERROR_TSM_UNINSTALLED;
                str4 = "Tsm service apk is not installed";
            }
            m83192a(str, str2, str3, str4);
            return;
        }
        UPTsmAddonMini uPTsmAddonMini = UPTsmAddonMini.getInstance(this.f75378a);
        this.f75380c = uPTsmAddonMini;
        uPTsmAddonMini.addConnectionListener(this.f75388k);
        C23900j.m83306c("uppay-spay", "type se  bind service");
        UPTsmAddonMini uPTsmAddonMini2 = this.f75380c;
        if (uPTsmAddonMini2 != null && !uPTsmAddonMini2.isConnected()) {
            C23900j.m83306c("uppay", "bind service");
            if (this.f75380c.bind()) {
                return;
            }
            m83192a(this.f75381d, this.f75382e, UPSEInfoResp.ERROR_NONE, "Tsm service bind fail");
            return;
        }
        UPTsmAddonMini uPTsmAddonMini3 = this.f75380c;
        if (uPTsmAddonMini3 == null || !uPTsmAddonMini3.isConnected()) {
            return;
        }
        C23900j.m83306c("uppay", "tsm service already connected");
        m83207b();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m83198c(C23847b c23847b, Bundle bundle) {
        if (bundle != null) {
            c23847b.f75381d = "Huawei Pay";
            c23847b.f75382e = o0OO000.OooO0OO.OooO;
            String string = bundle.getString("errorCode");
            c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, "0002".equals(string) ? UPSEInfoResp.ERROR_NOT_READY : UPSEInfoResp.ERROR_NOT_SUPPORT, bundle.getString("errorDesc"));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m83199d() {
        UPTsmAddonMini uPTsmAddonMini = this.f75380c;
        if (uPTsmAddonMini != null) {
            uPTsmAddonMini.removeConnectionListener(this.f75388k);
            this.f75380c.unbind();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m83201e(C23847b c23847b) {
        HwOpenPayTask hwOpenPayTask = new HwOpenPayTask(c23847b.f75378a);
        C23900j.m83306c("uppay", "queryHwPayStatus start");
        c23847b.f75387j.sendEmptyMessageDelayed(4003, C3774b.f5560a);
        hwOpenPayTask.getUnionOnlinePayStatus(new C23851f(c23847b));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m83203g(C23847b c23847b) {
        c23847b.f75384g = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final int m83206a() {
        if (this.f75378a == null || this.f75379b == null) {
            return UPSEInfoResp.PARAM_ERROR;
        }
        this.f75384g = false;
        if (C23892b.m83271a()) {
            HwOpenPayTask hwOpenPayTask = new HwOpenPayTask(this.f75378a);
            C23900j.m83306c("uppay", "supportCapacity");
            this.f75387j.sendEmptyMessageDelayed(4005, 2000L);
            hwOpenPayTask.supportCapacity("UNIONONLINEPAY", new C23849d(this));
        } else {
            m83197c();
        }
        return UPSEInfoResp.SUCCESS;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83207b() {
        try {
            C23900j.m83306c("uppay", "getVendorPayStatus()");
            if (this.f75385h == null) {
                this.f75385h = new QueryVendorPayStatusRequestParams();
            }
            if (this.f75380c.queryVendorPayStatus(this.f75385h, new BinderC23846a(this.f75387j)) != 0) {
                C23900j.m83306c("uppay", "ret != 0");
                m83192a(this.f75381d, this.f75382e, UPSEInfoResp.ERROR_NOT_SUPPORT, "Tsm service apk version is low");
                return false;
            }
            Handler handler = this.f75387j;
            handler.sendMessageDelayed(Message.obtain(handler, 4, 4000, 0, ""), 5000L);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
