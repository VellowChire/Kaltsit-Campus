package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p439il.AdBaseConstants;
import java.net.HttpURLConnection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _cu {

    /* JADX INFO: renamed from: _a */
    public final Pattern f648_a = Pattern.compile(".*\\.apk(\\?.*)?$", 2);

    /* JADX INFO: renamed from: cj.mobile._cu$_a */
    public interface InterfaceC1484_a {
    }

    public _cu(String str, _d2 _d2Var) {
        Logger.m1202d("PTG_QM_TAG cut-0");
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Handler handler = new Handler(Looper.getMainLooper());
        _cs _csVar = new _cs(this, atomicBoolean, _d2Var);
        handler.postDelayed(_csVar, C3774b.f5560a);
        C1976_d.m1230_b(new _ct(this, str, atomicBoolean, handler, _csVar, _d2Var));
    }

    /* JADX INFO: renamed from: _a */
    public static long m536_a(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getContentLengthLong();
        } catch (Exception unused) {
            return httpURLConnection.getContentLength();
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m537_a(_cu _cuVar, InterfaceC1484_a interfaceC1484_a, int i, int i2, String str) {
        _cuVar.getClass();
        _cr _crVar = new _cr(interfaceC1484_a, i, i2, str);
        _fv _fvVar = _fv.f1043_a;
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            _crVar.run();
        } else {
            _fv.f1043_a.post(_crVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m538_a(String str, String str2) {
        if (str != null) {
            String lowerCase = str.toLowerCase();
            if (!lowerCase.contains("text/html") && !lowerCase.contains("application/xhtml+xml") && !lowerCase.contains("text/xml")) {
                if (str2 == null || str2.toLowerCase().contains("attachment")) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m539_a(String str, String str2, long j) {
        boolean z = AdBaseConstants.MIME_APK.equals(str) || "application/octet-stream".equals(str);
        boolean z2 = str2 != null && str2.toLowerCase().contains("attachment");
        boolean z3 = j > 1048576;
        if (z) {
            return true;
        }
        return z2 && z3;
    }
}
