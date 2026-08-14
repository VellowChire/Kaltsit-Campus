package com.tmall.campus.utils;

import android.annotation.SuppressLint;
import android.util.Base64;
import android.util.Log;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AESUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u001b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b \u0010\u0014R\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/utils/AESUtils;", "", "", "buildSecretKey", "()Ljava/lang/String;", "data", "encrypt", "(Ljava/lang/String;)Ljava/lang/String;", "key", "encryptHexString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "hexData", "decryptHexString", "base64Data", "decrypt", "Ljavax/crypto/spec/SecretKeySpec;", "getSecretKey", "()Ljavax/crypto/spec/SecretKeySpec;", "", "base64Decode", "(Ljava/lang/String;)[B", "base64Encode", "([B)Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", C4541e.f11120a, "", "handleException", "(Ljava/lang/Exception;)V", "bytes", "byteArrayToHex", "hexString", "hexStringToByteArray", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "CHARSET_UTF8", "Ljava/nio/charset/Charset;", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AESUtils {

    @NotNull
    public static final AESUtils INSTANCE = new AESUtils();
    public static final Charset CHARSET_UTF8 = StandardCharsets.UTF_8;

    @Nullable
    public final String buildSecretKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return byteArrayToHex(keyGenerator.generateKey().getEncoded());
    }

    @SuppressLint({"GetInstance"})
    @Nullable
    public final String encrypt(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, getSecretKey());
            Charset CHARSET_UTF82 = CHARSET_UTF8;
            Intrinsics.checkNotNullExpressionValue(CHARSET_UTF82, "CHARSET_UTF8");
            byte[] bytes = data.getBytes(CHARSET_UTF82);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return base64Encode(cipher.doFinal(bytes));
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    @SuppressLint({"GetInstance"})
    @Nullable
    public final String encryptHexString(@NotNull String data, @NotNull String key) {
        byte[] bArrHexStringToByteArray;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            byte[] bArrHexStringToByteArray2 = hexStringToByteArray(key);
            if (bArrHexStringToByteArray2 == null || (bArrHexStringToByteArray = hexStringToByteArray(data)) == null) {
                return null;
            }
            byte[] bArr = new byte[16];
            System.arraycopy(bArrHexStringToByteArray2, 0, bArr, 0, Math.min(bArrHexStringToByteArray2.length, 16));
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            return byteArrayToHex(cipher.doFinal(bArrHexStringToByteArray));
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    @SuppressLint({"GetInstance"})
    @Nullable
    public final String decryptHexString(@NotNull String hexData, @NotNull String key) {
        Intrinsics.checkNotNullParameter(hexData, "hexData");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            byte[] bArrHexStringToByteArray = hexStringToByteArray(key);
            if (bArrHexStringToByteArray == null) {
                return null;
            }
            byte[] bArr = new byte[16];
            System.arraycopy(bArrHexStringToByteArray, 0, bArr, 0, Math.min(bArrHexStringToByteArray.length, 16));
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, secretKeySpec);
            byte[] bArrHexStringToByteArray2 = hexStringToByteArray(hexData);
            if (bArrHexStringToByteArray2 == null) {
                return null;
            }
            return byteArrayToHex(cipher.doFinal(bArrHexStringToByteArray2));
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    @SuppressLint({"GetInstance"})
    @Nullable
    public final String decrypt(@Nullable String base64Data) {
        try {
            byte[] bArrBase64Decode = base64Decode(base64Data);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, getSecretKey());
            byte[] bArrDoFinal = cipher.doFinal(bArrBase64Decode);
            Intrinsics.checkNotNull(bArrDoFinal);
            Charset CHARSET_UTF82 = CHARSET_UTF8;
            Intrinsics.checkNotNullExpressionValue(CHARSET_UTF82, "CHARSET_UTF8");
            return new String(bArrDoFinal, CHARSET_UTF82);
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    public final SecretKeySpec getSecretKey() {
        String extraData = AppInfo.INSTANCE.getExtraData("biz_public_key");
        if (extraData == null) {
            extraData = "";
        }
        Charset CHARSET_UTF82 = CHARSET_UTF8;
        Intrinsics.checkNotNullExpressionValue(CHARSET_UTF82, "CHARSET_UTF8");
        byte[] bytes = extraData.getBytes(CHARSET_UTF82);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new SecretKeySpec(bytes, "AES");
    }

    public final byte[] base64Decode(String data) {
        if (data != null && StringsKt__StringsKt.contains$default((CharSequence) data, (CharSequence) TextNode.PADDING_TEXT, false, 2, (Object) null)) {
            byte[] bArrDecode = Base64.decode(StringsKt__StringsJVMKt.replace$default(data, TextNode.PADDING_TEXT, "+", false, 4, (Object) null), 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return bArrDecode;
        }
        byte[] bArrDecode2 = Base64.decode(data, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
        return bArrDecode2;
    }

    public final String base64Encode(byte[] data) {
        String strEncodeToString = Base64.encodeToString(data, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final void handleException(Exception e) {
        e.printStackTrace();
        Log.e("AESUtils", "AESUtils" + e);
    }

    public final String byteArrayToHex(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        return sb.toString();
    }

    public final byte[] hexStringToByteArray(String hexString) {
        if (hexString != null) {
            try {
                if (hexString.length() != 0) {
                    if (hexString.length() % 2 != 0) {
                        hexString = '0' + hexString;
                    }
                    byte[] bArr = new byte[hexString.length() / 2];
                    for (int i = 0; i < hexString.length(); i += 2) {
                        int iDigit = Character.digit(hexString.charAt(i), 16);
                        int iDigit2 = Character.digit(hexString.charAt(i + 1), 16);
                        if (iDigit != -1 && iDigit2 != -1) {
                            bArr[i / 2] = (byte) ((iDigit << 4) + iDigit2);
                        }
                        return null;
                    }
                    return bArr;
                }
            } catch (Exception e) {
                Log.e("AESUtils", "hexStringToByteArray: " + e.getMessage());
                return null;
            }
        }
        return new byte[0];
    }
}
