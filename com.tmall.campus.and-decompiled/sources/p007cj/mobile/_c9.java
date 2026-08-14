package p007cj.mobile;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _c9 {
    /* JADX INFO: renamed from: _a */
    public static String m491_a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: _a */
    public static String m492_a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            stringBuffer.append(cArr[(b & 240) >> 4]);
            stringBuffer.append(cArr[b & 15]);
            if (i < length - 1) {
                stringBuffer.append(SymbolExpUtil.SYMBOL_COLON);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m493_a(Context context, String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        if (z) {
            return z;
        }
        try {
            return new File("storage/emulated/0/Android/data/" + str).exists();
        } catch (Exception unused2) {
            return false;
        }
    }
}
