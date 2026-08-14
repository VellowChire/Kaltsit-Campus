package com.anythink.core.common.p202v;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.AnyThinkBaseAdapter;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p144k.InterfaceC4817d;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.t */
/* JADX INFO: loaded from: classes2.dex */
public class C5206t {

    /* JADX INFO: renamed from: a */
    protected static C5206t f17820a = new C5206t();

    /* JADX INFO: renamed from: b */
    protected static final String f17821b = C5196j.m14472b(C4559i.f11257C);

    /* JADX INFO: renamed from: c */
    protected static final String f17822c = C5175af.m14327b(C4559i.f11258D);

    /* JADX INFO: renamed from: d */
    private static volatile JSONObject f17823d = null;

    /* JADX INFO: renamed from: a */
    private static boolean m14720a(int i) {
        return 6 == i;
    }

    /* JADX INFO: renamed from: a */
    public static ATBaseAdAdapter m14714a(String str) throws NoSuchMethodException {
        if (str == null) {
            return null;
        }
        Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(ATBaseAdAdapter.class);
        if (clsAsSubclass == 0) {
            Log.w("anythink", "can not find adapter");
        }
        Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return (ATBaseAdAdapter) declaredConstructor.newInstance(new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    private static ATBaseAdAdapter m14713a(Class<? extends AnyThinkBaseAdapter> cls) throws NoSuchMethodException {
        if (cls == null) {
            Log.w("anythink", "can not find adapter");
        }
        Constructor<? extends AnyThinkBaseAdapter> declaredConstructor = cls.getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return (ATBaseAdAdapter) declaredConstructor.newInstance(new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static C4674p m14715a(C4652bx c4652bx) {
        C4674p c4674pM14724c;
        C4568r c4568rM8298c;
        if (ATSDK.isCnSDK()) {
            int iM9795n = c4652bx.m9795n();
            if (iM9795n == 46) {
                return m14725d(c4652bx);
            }
            if (iM9795n > 100000) {
                String strM9817t = c4652bx.m9817t();
                if (!TextUtils.isEmpty(strM9817t) && (c4568rM8298c = C4569s.m8182b().m8298c()) != null && c4568rM8298c.isContainsPlStr(strM9817t)) {
                    return m14725d(c4652bx);
                }
                c4674pM14724c = null;
            } else {
                c4674pM14724c = m14724c(c4652bx);
            }
        } else {
            c4674pM14724c = m14724c(c4652bx);
        }
        return c4674pM14724c == null ? m14724c(c4652bx) : c4674pM14724c;
    }

    /* JADX INFO: renamed from: a */
    public static void m14718a() {
        if (f17823d == null) {
            synchronized (C5206t.class) {
                try {
                    if (f17823d == null) {
                        try {
                            Context contextM8317g = C4569s.m8182b().m8317g();
                            int iM14641a = C5202p.m14641a(contextM8317g, "common_custom_data", "string");
                            if (iM14641a > 0) {
                                String string = contextM8317g.getResources().getString(iM14641a);
                                if (!TextUtils.isEmpty(string)) {
                                    f17823d = new JSONObject(string);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (f17823d == null) {
                        f17823d = new JSONObject();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m14717a(C4652bx c4652bx, String str) {
        if (c4652bx.m9795n() >= 100000) {
            return str;
        }
        m14718a();
        if (f17823d != null && f17823d.length() > 0) {
            Iterator<String> itKeys = f17823d.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll(next, f17823d.optString(next));
            }
        }
        c4652bx.m9749d(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static C4674p m14724c(C4652bx c4652bx) {
        String strM14723b;
        ATBaseAdAdapter aTBaseAdAdapterM14714a;
        int iInternalBaseOnAdapterBridgeVersion;
        int requireAdapterBridgeVersion;
        String strM9817t = c4652bx.m9817t();
        try {
            if (6 != c4652bx.m9795n()) {
                strM14723b = "";
            } else {
                strM14723b = m14723b(strM9817t);
            }
            if (TextUtils.isEmpty(strM14723b)) {
                aTBaseAdAdapterM14714a = null;
            } else {
                try {
                    aTBaseAdAdapterM14714a = m14714a(m14717a(c4652bx, strM14723b));
                } catch (Throwable unused) {
                    aTBaseAdAdapterM14714a = null;
                }
            }
            if (aTBaseAdAdapterM14714a == null) {
                aTBaseAdAdapterM14714a = m14714a(m14717a(c4652bx, c4652bx.m9817t()));
            }
            if (aTBaseAdAdapterM14714a != null && c4652bx.m9795n() < 100000 && (iInternalBaseOnAdapterBridgeVersion = aTBaseAdAdapterM14714a.internalBaseOnAdapterBridgeVersion()) != (requireAdapterBridgeVersion = ATSDK.getRequireAdapterBridgeVersion())) {
                C4674p c4674p = new C4674p(new Exception(String.format("Adapter Bridge version (%s) does not match SDK required version (%s).", Integer.valueOf(iInternalBaseOnAdapterBridgeVersion), Integer.valueOf(requireAdapterBridgeVersion))));
                c4674p.m10362a(ErrorCode.adapterBridgeVersionError);
                return c4674p;
            }
            try {
                C5198l.m14516a(c4652bx.m9795n(), aTBaseAdAdapterM14714a.getInternalNetworkSDKVersion());
            } catch (Throwable unused2) {
            }
            return new C4674p(aTBaseAdAdapterM14714a);
        } catch (Throwable th) {
            return new C4674p(th);
        }
    }

    /* JADX INFO: renamed from: d */
    private static C4674p m14725d(final C4652bx c4652bx) {
        final C4674p[] c4674pArr = new C4674p[1];
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
            if (c4568rM8298c != null) {
                c4568rM8298c.addPlLoadStateListener(new InterfaceC4817d() { // from class: com.anythink.core.common.v.t.1
                    @Override // com.anythink.core.common.p144k.InterfaceC4817d
                    /* JADX INFO: renamed from: a */
                    public final void mo11420a() {
                        c4674pArr[0] = C5206t.m14724c(c4652bx);
                        countDownLatch.countDown();
                    }
                });
            }
            try {
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                e.printStackTrace();
            }
            th = null;
        } catch (Throwable th) {
            th = th;
            th.printStackTrace();
        }
        C4674p c4674p = c4674pArr[0];
        return c4674p == null ? new C4674p(th) : c4674p;
    }

    /* JADX INFO: renamed from: a */
    private static void m14719a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        try {
            C5198l.m14516a(c4652bx.m9795n(), aTBaseAdAdapter.getInternalNetworkSDKVersion());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m14716a(int i, String str) {
        if (6 != i) {
            return "";
        }
        return m14723b(str);
    }

    /* JADX INFO: renamed from: b */
    private static String m14723b(String str) {
        try {
            String strM14722b = m14722b();
            String[] strArrSplit = str.replace(strM14722b + ".", "").split("\\.");
            if (strArrSplit != null && strArrSplit.length > 1) {
                String str2 = strArrSplit[strArrSplit.length - 1];
                String str3 = f17822c;
                String str4 = f17821b;
                Locale locale = Locale.ENGLISH;
                return strM14722b + "." + strArrSplit[0] + "." + str4.toLowerCase(locale) + "." + str2.replace(str3, str4.toUpperCase(locale));
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m14722b() {
        String[] strArrSplit = C5206t.class.getPackage().getName().split("\\.");
        if (strArrSplit != null) {
            try {
                if (strArrSplit.length <= 1) {
                    return "";
                }
                return strArrSplit[0] + "." + strArrSplit[1];
            } catch (Throwable unused) {
                return "";
            }
        }
        return "";
    }
}
