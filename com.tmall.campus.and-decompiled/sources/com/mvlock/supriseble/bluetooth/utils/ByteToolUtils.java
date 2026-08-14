package com.mvlock.supriseble.bluetooth.utils;

import com.clj.fastble.utils.HexUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ByteToolUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/utils/ByteToolUtils;", "", "", "hexString", "", "hexStringToBytes", "(Ljava/lang/String;)[B", "<init>", "()V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class ByteToolUtils {

    @NotNull
    public static final ByteToolUtils INSTANCE = new ByteToolUtils();

    @Nullable
    public final byte[] hexStringToBytes(@Nullable String hexString) {
        if (hexString == null || Intrinsics.areEqual(hexString, "")) {
            return null;
        }
        String upperCase = hexString.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase()");
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (HexUtil.charToByte(charArray[i2 + 1]) | (HexUtil.charToByte(charArray[i2]) << 4));
        }
        return bArr;
    }
}
