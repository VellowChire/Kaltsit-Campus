package com.taobao.android.megautils;

import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/taobao/android/megautils/NfcUtils;", "", "()V", "HEX_ARRAY", "", "bigBytesToHex", "", "bytes", "", "getNfcTechnology", "technologyName", "isSupportNfc", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "littleBytesToHex", "nfcIsOpen", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class NfcUtils {
    private static final char[] HEX_ARRAY;

    @NotNull
    public static final NfcUtils INSTANCE = new NfcUtils();

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        HEX_ARRAY = charArray;
    }

    private NfcUtils() {
    }

    @NotNull
    public final String bigBytesToHex(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] cArr = new char[(bytes.length * 3) - 1];
        int length = bytes.length;
        while (true) {
            length--;
            if (length >= 0) {
                byte b = bytes[length];
                char[] cArr2 = HEX_ARRAY;
                cArr[((bytes.length - 1) - length) * 3] = cArr2[(b & 255) >>> 4];
                cArr[(((bytes.length - 1) - length) * 3) + 1] = cArr2[b & 15];
                if (length > 0) {
                    cArr[(((bytes.length - 1) - length) * 3) + 2] = ':';
                }
            } else {
                return new String(cArr);
            }
        }
    }

    @NotNull
    public final String littleBytesToHex(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] cArr = new char[(bytes.length * 3) - 1];
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            byte b = bytes[i];
            int i2 = i * 3;
            char[] cArr2 = HEX_ARRAY;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
            if (i < bytes.length - 1) {
                cArr[i2 + 2] = ':';
            }
        }
        return new String(cArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final String getNfcTechnology(@Nullable String technologyName) {
        if (technologyName != null) {
            switch (technologyName.hashCode()) {
                case -1288598210:
                    if (technologyName.equals("android.nfc.tech.NdefFormatable")) {
                        return "NdefFormatable";
                    }
                    break;
                case -1244773491:
                    if (technologyName.equals("android.nfc.tech.Ndef")) {
                        return "NDEF";
                    }
                    break;
                case -1244771668:
                    if (technologyName.equals("android.nfc.tech.NfcA")) {
                        return "ISO 14443-3A";
                    }
                    break;
                case -1244771667:
                    if (technologyName.equals("android.nfc.tech.NfcB")) {
                        return "ISO 14443-3B";
                    }
                    break;
                case -1244771663:
                    if (technologyName.equals("android.nfc.tech.NfcF")) {
                        return "JIS 6319-4";
                    }
                    break;
                case -1244771647:
                    if (technologyName.equals("android.nfc.tech.NfcV")) {
                        return "ISO 15693";
                    }
                    break;
                case 1401013770:
                    if (technologyName.equals("android.nfc.tech.MifareUltralight")) {
                        return "MifareUltralight";
                    }
                    break;
                case 1456803698:
                    if (technologyName.equals("android.nfc.tech.MifareClassic")) {
                        return "MifareClassic";
                    }
                    break;
                case 1939526272:
                    if (technologyName.equals("android.nfc.tech.IsoDep")) {
                        return "ISO 14443-4";
                    }
                    break;
            }
        }
        return "unKnown";
    }

    public final boolean nfcIsOpen(@NotNull Context context) {
        NfcAdapter defaultAdapter;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("nfc");
        if (!(systemService instanceof NfcManager)) {
            systemService = null;
        }
        NfcManager nfcManager = (NfcManager) systemService;
        return (nfcManager == null || (defaultAdapter = nfcManager.getDefaultAdapter()) == null || !defaultAdapter.isEnabled()) ? false : true;
    }

    public final boolean isSupportNfc(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.nfc");
    }
}
