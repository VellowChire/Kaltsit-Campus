package com.meishu.sdk.core.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.honor.C15998a;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.l */
/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16096l implements InterfaceC15995a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f60219a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.l$a */
    /* JADX INFO: compiled from: DeviceUtil.java */
    public class a implements C15998a.c {
        public a(C16096l c16096l) {
        }

        /* JADX INFO: renamed from: a */
        public void m71927a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (TextUtils.isEmpty(C16090j.f60210a)) {
                C16090j.f60210a = str;
            }
            AdSdk.getSharedPreferences().edit().putString("honor_oaid", str).apply();
            C16114r.m71956a().m71964b("honor_oaid", str);
        }
    }

    public C16096l(Context context) {
        this.f60219a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m71926a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C16090j.f60210a = str;
        try {
            String strM71892c = C16083g1.m71892c(str);
            AdSdk.getSharedPreferences().edit().putString("oaid_e", strM71892c).apply();
            C16114r.m71956a().m71964b("oaid_e", strM71892c);
        } catch (Exception e) {
            e.printStackTrace();
            AdSdk.getSharedPreferences().edit().putString("oaid", str).apply();
            C16114r.m71956a().m71964b("oaid", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71925a(Exception exc) {
        try {
            LogUtil.m71801d("DeviceUtil", exc.getMessage());
            if (Build.MANUFACTURER.equalsIgnoreCase("honor")) {
                C15998a c15998a = new C15998a();
                c15998a.f59980a = new a(this);
                c15998a.m71762a(this.f60219a);
            } else {
                Context context = this.f60219a;
                if (Build.VERSION.SDK_INT >= 28) {
                    try {
                        Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
                        new MiitHelper().prepare(context, new C16093k());
                    } catch (ClassNotFoundException unused) {
                    } catch (Throwable th) {
                        AdSdk.setOaid_errno(ErrorCodeUtil.OAID_INIT_ERROR);
                        LogUtil.m71802e("DeviceUtil", "oaid sdk init error");
                        th.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
