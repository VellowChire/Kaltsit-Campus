package com.unionpay.p1578b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.unionpay.UPPayAssistEx;
import com.unionpay.UPQuerySEPayInfoCallback;
import com.unionpay.UPSEInfoResp;
import com.unionpay.tsmservice.p1579mi.mini.UPTsmAddonMini;
import com.unionpay.tsmservice.p1579mi.mini.request.QueryVendorPayStatusRequestParams;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23900j;
import com.unionpay.utils.UPUtils;

/* JADX INFO: renamed from: com.unionpay.b.g */
/* JADX INFO: loaded from: classes8.dex */
public final class C23852g {

    /* JADX INFO: renamed from: a */
    private Context f75393a;

    /* JADX INFO: renamed from: b */
    private UPQuerySEPayInfoCallback f75394b;

    /* JADX INFO: renamed from: c */
    private UPTsmAddonMini f75395c;

    /* JADX INFO: renamed from: d */
    private String f75396d = "";

    /* JADX INFO: renamed from: e */
    private String f75397e = "";

    /* JADX INFO: renamed from: f */
    private boolean f75398f;

    /* JADX INFO: renamed from: g */
    private QueryVendorPayStatusRequestParams f75399g;

    /* JADX INFO: renamed from: h */
    private final Handler.Callback f75400h;

    /* JADX INFO: renamed from: i */
    private final Handler f75401i;

    /* JADX INFO: renamed from: j */
    private final UPTsmAddonMini.UPTsmConnectionListener f75402j;

    public C23852g(Context context, UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback) {
        this.f75398f = false;
        C23853h c23853h = new C23853h(this);
        this.f75400h = c23853h;
        this.f75401i = new Handler(c23853h);
        this.f75402j = new C23854i(this);
        this.f75393a = context;
        this.f75394b = uPQuerySEPayInfoCallback;
        this.f75398f = true;
        try {
            System.loadLibrary("entryexpro");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String strM83253a = UPUtils.m83253a(this.f75393a, Constants.KEY_MODE);
        String str = strM83253a != null ? strM83253a : "";
        try {
            Integer.decode(C23892b.m83283d(str) ? str : UPPayAssistEx.SDK_TYPE).intValue();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83209a(C23852g c23852g, int i, String str) {
        if (i != 4000) {
            return;
        }
        c23852g.m83212a(c23852g.f75396d, c23852g.f75397e, UPSEInfoResp.ERROR_NOT_SUPPORT, str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83210a(C23852g c23852g, Bundle bundle) {
        Context context;
        c23852g.f75396d = bundle.getString("vendorPayName");
        c23852g.f75397e = bundle.getString("vendorPayAliasType");
        int i = bundle.getInt("vendorPayStatus");
        String string = bundle.getString("errorDesc");
        int i2 = bundle.getInt("cardNumber", 0);
        if (!TextUtils.isEmpty(c23852g.f75397e) && (context = c23852g.f75393a) != null) {
            UPUtils.m83257a(context, c23852g.f75397e, "se_type");
        }
        if (i != 0) {
            if (i == 1) {
                c23852g.m83212a(c23852g.f75396d, c23852g.f75397e, UPSEInfoResp.ERROR_NOT_READY, "not ready");
                return;
            } else if (i == 2 || i == 3 || i == 4) {
                c23852g.m83212a(c23852g.f75396d, c23852g.f75397e, UPSEInfoResp.ERROR_NOT_SUPPORT, string);
                return;
            } else {
                c23852g.m83212a(c23852g.f75396d, c23852g.f75397e, UPSEInfoResp.ERROR_NOT_SUPPORT, string);
                return;
            }
        }
        if (i2 <= 0) {
            c23852g.m83212a(c23852g.f75396d, c23852g.f75397e, UPSEInfoResp.ERROR_NOT_READY, "card number 0");
            return;
        }
        String str = c23852g.f75396d;
        String str2 = c23852g.f75397e;
        c23852g.m83216c();
        UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback = c23852g.f75394b;
        if (uPQuerySEPayInfoCallback != null) {
            uPQuerySEPayInfoCallback.onResult(str, str2, i2, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m83212a(String str, String str2, String str3, String str4) {
        m83216c();
        UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback = this.f75394b;
        if (uPQuerySEPayInfoCallback != null) {
            uPQuerySEPayInfoCallback.onError(str, str2, str3, str4);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m83213a(String str) {
        PackageInfo packageInfo = null;
        try {
            packageInfo = this.f75393a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        if (packageInfo == null) {
            return false;
        }
        C23900j.m83304a("tsm-client", "tsm version code=" + packageInfo.versionCode);
        return packageInfo.versionCode >= 35;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ UPQuerySEPayInfoCallback m83214b(C23852g c23852g) {
        c23852g.f75394b = null;
        return null;
    }

    /* JADX INFO: renamed from: c */
    private void m83216c() {
        UPTsmAddonMini uPTsmAddonMini = this.f75395c;
        if (uPTsmAddonMini != null) {
            uPTsmAddonMini.removeConnectionListener(this.f75402j);
            this.f75395c.unbind();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m83218a() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.f75393a == null || this.f75394b == null) {
            return UPSEInfoResp.PARAM_ERROR;
        }
        if (m83213a("com.unionpay.tsmservice.mi")) {
            UPTsmAddonMini uPTsmAddonMini = UPTsmAddonMini.getInstance(this.f75393a);
            this.f75395c = uPTsmAddonMini;
            uPTsmAddonMini.addConnectionListener(this.f75402j);
            C23900j.m83306c("uppay-spay", "type se  bind service");
            UPTsmAddonMini uPTsmAddonMini2 = this.f75395c;
            if (uPTsmAddonMini2 == null || uPTsmAddonMini2.isConnected()) {
                UPTsmAddonMini uPTsmAddonMini3 = this.f75395c;
                if (uPTsmAddonMini3 != null && uPTsmAddonMini3.isConnected()) {
                    C23900j.m83306c("uppay", "tsm service already connected");
                    m83219b();
                }
            } else {
                C23900j.m83306c("uppay", "bind service");
                if (!this.f75395c.bind()) {
                    str = this.f75396d;
                    str2 = this.f75397e;
                    str3 = UPSEInfoResp.ERROR_NONE;
                    str4 = "Tsm service bind fail";
                }
            }
            return UPSEInfoResp.SUCCESS;
        }
        if (C23892b.m83285e(this.f75393a, "com.unionpay.tsmservice.mi")) {
            str = this.f75396d;
            str2 = this.f75397e;
            str3 = UPSEInfoResp.ERROR_NOT_SUPPORT;
            str4 = "Mi Tsm service apk version is low";
        } else {
            str = this.f75396d;
            str2 = this.f75397e;
            str3 = UPSEInfoResp.ERROR_TSM_UNINSTALLED;
            str4 = "Mi Tsm service apk is not installed";
        }
        m83212a(str, str2, str3, str4);
        return UPSEInfoResp.SUCCESS;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83219b() {
        try {
            C23900j.m83306c("uppay", "getVendorPayStatus()");
            if (this.f75399g == null) {
                this.f75399g = new QueryVendorPayStatusRequestParams();
            }
            if (this.f75395c.queryVendorPayStatus(this.f75399g, new BinderC23855j(this.f75401i)) != 0) {
                C23900j.m83306c("uppay", "ret != 0");
                m83212a(this.f75396d, this.f75397e, UPSEInfoResp.ERROR_NOT_SUPPORT, "Mi Tsm service apk version is low");
                return false;
            }
            Handler handler = this.f75401i;
            handler.sendMessageDelayed(Message.obtain(handler, 4, 4000, 0, ""), 5000L);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
