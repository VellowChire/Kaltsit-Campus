package p007cj.mobile;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: cj.mobile._5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1444_5 {

    /* JADX INFO: renamed from: cj.mobile._5$_a */
    public static final class _a {

        /* JADX INFO: renamed from: _a */
        public String f208_a;

        /* JADX INFO: renamed from: _b */
        public boolean f209_b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:5|6|(5:48|7|8|(3:10|57|11)|16)|(1:18)(8:19|(3:22|(1:60)(1:25)|20)|59|26|(5:52|28|54|32|33)(3:34|35|36)|50|41|42)|24|26|(0)(0)|50|41|42) */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static _a m370_a(Context context) {
        String string;
        String str;
        try {
            _e5 _e5Var = new _e5();
            _e5Var.f800_a = context;
            if (!_e5.m594_a(context)) {
                return null;
            }
            _a _aVar = _e5Var.f801_b;
            try {
                try {
                    string = Settings.Global.getString(context.getContentResolver(), "oaid");
                    str = "";
                    if (TextUtils.isEmpty(string)) {
                        _a3.m378_a().getClass();
                        try {
                            string = _kj.m849_d(context, "ptg_ids_sp_honor_oaid");
                        } catch (Throwable th) {
                            th.printStackTrace();
                            string = "";
                        }
                    }
                } catch (Exception unused) {
                    Intent intent = new Intent("com.hihonor.id.HnOaIdService");
                    intent.setPackage("com.hihonor.id");
                    context.bindService(intent, _e5Var, 1);
                    _e5Var.f804_e.await(2000L, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e) {
                Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo error=" + e.getMessage());
            }
            if (!TextUtils.isEmpty(string)) {
                String strReplace = string.replace("-", "");
                for (int i = 0; i < strReplace.length(); i++) {
                    if (strReplace.charAt(i) == '0') {
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    _aVar.f209_b = false;
                    _aVar.f208_a = str;
                    return _aVar;
                }
                try {
                    Intent intent2 = new Intent("com.hihonor.id.HnOaIdService");
                    intent2.setPackage("com.hihonor.id");
                    context.bindService(intent2, _e5Var, 1);
                    _e5Var.f804_e.await(2000L, TimeUnit.MILLISECONDS);
                } catch (Exception e2) {
                    Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo error=" + e2.getMessage());
                }
                try {
                    _e5Var.f800_a.unbindService(_e5Var);
                } catch (Exception unused2) {
                }
                return _aVar;
                _e5Var.f800_a.unbindService(_e5Var);
                return _aVar;
            }
            str = string;
            if (TextUtils.isEmpty(str)) {
            }
            _e5Var.f800_a.unbindService(_e5Var);
            return _aVar;
        } catch (Exception unused3) {
            return null;
        }
    }
}
