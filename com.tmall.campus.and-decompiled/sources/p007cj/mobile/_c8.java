package p007cj.mobile;

import android.content.pm.Signature;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.security.MessageDigest;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _c8 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _c7 f475_a;

    public _c8(_c7 _c7Var) {
        this.f475_a = _c7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strEncode = "";
        try {
            Signature signature = PtgAdSdk.getContext().getPackageManager().getPackageInfo(PtgAdSdk.getContext().getPackageName(), 64).signatures[0];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(signature.toByteArray());
            String strM492_a = _c9.m492_a(messageDigest.digest());
            try {
                if (!TextUtils.isEmpty(strM492_a)) {
                    strEncode = URLEncoder.encode(strM492_a, "UTF-8");
                }
            } catch (Exception unused) {
                strEncode = strM492_a;
            }
        } catch (Exception unused2) {
        }
        _c7 _c7Var = this.f475_a;
        if (_c7Var != null) {
            _c7Var.f446_A = strEncode;
        }
    }
}
