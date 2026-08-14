package com.p1574uc.webview.internal;

import android.view.MotionEvent;
import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.internal.interfaces.ICore2Sdk;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.stats.C23829i;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.uc.webview.internal.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23744a implements ICore2Sdk {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f74267a = true;

    /* JADX INFO: renamed from: b */
    private static String f74268b = "a";

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f74269c = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.uc.webview.internal.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final C23744a f74270a = new C23744a();
    }

    /* JADX INFO: renamed from: a */
    public static C23744a m81774a() {
        return a.f74270a;
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICore2Sdk
    public void postTask(String str, Runnable runnable) {
        if (str == null) {
            str = runnable.toString();
        }
        C23709d.m81680a(str, runnable);
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICore2Sdk
    public void onActivityStatus(int i) {
        Log.m81519i(f74268b, "onActivityStatus: ".concat(String.valueOf(i)));
        int andSet = this.f74269c.getAndSet(i);
        boolean z = (andSet == i || andSet == 0) ? false : true;
        if (i == 1) {
            if (z) {
                C23829i.m82347a().m82364a(false);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                if (z) {
                    C23829i.m82347a().m82364a(true);
                }
            } else if (i != 4) {
                if (i != 5) {
                    Log.m81521w(f74268b, "onActivityStatus invliad: ".concat(String.valueOf(i)));
                } else if (z) {
                    C23829i.m82347a().m82364a(false);
                }
            }
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICore2Sdk
    public void onPageView(int i, String str) {
        C23829i.m82347a().m82362a(i, str, false);
    }

    @Override // com.p1574uc.webview.internal.interfaces.ICore2Sdk
    public void onInitStatus(int i, boolean z) {
        C23811o.m82213b().m82220a(i, z);
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        try {
            if (i == 1) {
                C23811o.m82215d().m81845a((String) objArr[0]);
                return null;
            }
            int i2 = 3;
            if (i == 2) {
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                if (!zBooleanValue) {
                    i2 = 2;
                }
                if (C23766e.m81795a() != i2) {
                    C23766e.m81797a(i2, zBooleanValue ? 7 : 8);
                }
                return null;
            }
            if (i == 3) {
                String string = (String) objArr[0];
                Runnable runnable = (Runnable) objArr[1];
                long jLongValue = ((Long) objArr[2]).longValue();
                if (string == null) {
                    string = runnable.toString();
                }
                C23709d.m81681a(string, runnable, jLongValue);
                return null;
            }
            if (i == 4) {
                return C23695h.m81581c((String) objArr[0]);
            }
            if (i == 5) {
                String[] strArr = (String[]) objArr[0];
                Object[] objArr2 = (Object[]) objArr[1];
                if (!f74267a && (strArr == null || objArr2 == null || strArr.length != objArr2.length)) {
                    throw new AssertionError();
                }
                C23695h.a aVarM81572a = C23695h.m81572a();
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    String str = strArr[i3];
                    Object obj = objArr2[i3];
                    if (obj instanceof Boolean) {
                        aVarM81572a.mo81590a(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Long) {
                        aVarM81572a.mo81588a(str, ((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        aVarM81572a.mo81589a(str, (String) obj);
                    } else {
                        aVarM81572a.mo81589a(str, obj.toString());
                    }
                }
                aVarM81572a.mo81591a();
                return null;
            }
            switch (i) {
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_INTERCEPT_TOUCH_EVENT /* -206059113 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnInterceptTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
                case ICore2Sdk.ExtenderID.GET_UUID /* 6051140 */:
                    return EnvInfo.m81493m();
                case ICore2Sdk.ExtenderID.GET_UTDID /* 51208322 */:
                    return EnvInfo.m81494n();
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_OVER_SCROLLED /* 645920145 */:
                    if (objArr != null && objArr.length >= 5) {
                        ((WebView) objArr[0]).coreOnOverScrolled(((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Boolean) objArr[3]).booleanValue(), ((Boolean) objArr[4]).booleanValue());
                        return Boolean.TRUE;
                    }
                    break;
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_TOUCH_EVENT /* 1066264116 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
            }
            Log.m81515d(f74268b, "unsupport id: " + i + ", params: " + Arrays.toString(objArr));
            return null;
        } catch (Throwable th) {
            Log.m81518e(f74268b, "invoke failed", th);
            return null;
        }
    }
}
