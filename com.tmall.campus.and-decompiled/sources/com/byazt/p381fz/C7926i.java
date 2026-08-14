package com.byazt.p381fz;

import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;

/* JADX INFO: renamed from: com.byazt.fz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 73})
public class C7926i {
    /* JADX INFO: renamed from: vf */
    public static boolean m35133vf(String str, String str2, StringBuilder sb) throws Throwable {
        C7930lg c7930lgM35172vf;
        if (TextUtils.isEmpty(str)) {
            sb.append("apkPath null");
            return false;
        }
        try {
            if (C10890g.m53136vf()) {
                c7930lgM35172vf = C7922dt.m35129vf(str, 1);
            } else {
                c7930lgM35172vf = C7935vf.m35172vf(str, true);
            }
            Signature[] signatureArr = c7930lgM35172vf != null ? c7930lgM35172vf.f34000a : null;
            String str3 = Zeus.getPlugin(str2).mSignature;
            byte[] bArrDecode = Base64.decode(str3, 0);
            if (bArrDecode == null || bArrDecode.length == 0) {
                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify get hostSignature error : ".concat(String.valueOf(str)));
                sb.append("hostSignature null ");
                if (TextUtils.isEmpty(str3)) {
                    sb.append("origin sign is null");
                }
                return false;
            }
            int length = 0;
            for (Signature signature : signatureArr) {
                length += signature.toByteArray().length;
            }
            byte[] bArr = new byte[length];
            int length2 = 0;
            for (Signature signature2 : signatureArr) {
                System.arraycopy(signature2.toByteArray(), 0, bArr, length2, signature2.toByteArray().length);
                length2 += signature2.toByteArray().length;
            }
            boolean zM35137vf = C7930lg.m35137vf(bArr, bArrDecode);
            if (!zM35137vf) {
                sb.append("signature error");
                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)));
            }
            return zM35137vf;
        } catch (C7921cz e) {
            sb.append("verify e");
            ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)), e);
            return false;
        }
    }
}
