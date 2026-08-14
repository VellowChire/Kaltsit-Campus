package com.tmall.campus.doorlock.bluetooth;

import android.util.Log;
import com.amap.api.services.core.AMapException;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.AESUtils;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.UPPayAssistEx;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.CharsKt__CharKt;
import kotlin.text.StringsKt__StringsJVMKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BluetoothHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\bJC\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010\u0005J#\u0010!\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R0\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020%j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/doorlock/bluetooth/BluetoothHelper;", "", "", "content", "fetchRandomNumber", "(Ljava/lang/String;)Ljava/lang/String;", "hexString", "xor", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/regex/Pattern;", "pattern", "", "regexMatch", "(Ljava/lang/String;Ljava/util/regex/Pattern;)Z", "computeValidateCode", "", "bytes", "byteArrayToHex", "([B)Ljava/lang/String;", "sign", "randomNumberProtocol", "aesKey", "build", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "hexStringToByteArray", "(Ljava/lang/String;)[B", "assembleDistributeContent", "contentProtocol", "Lkotlin/Pair;", AtomString.ATOM_EXT_parse, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/regex/Pattern;)Lkotlin/Pair;", "macStr", "formatMacAddress", "extractMessage", "(Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/lang/String;", "RANDOM_NUMBER_SEGMENT_PATTERN", "Ljava/util/regex/Pattern;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "CODE_MAP", "Ljava/util/HashMap;", "<init>", "()V", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBluetoothHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothHelper.kt\ncom/tmall/campus/doorlock/bluetooth/BluetoothHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,354:1\n1#2:355\n*E\n"})
public final class BluetoothHelper {

    @NotNull
    public static final HashMap<String, String> CODE_MAP;

    @NotNull
    public static final BluetoothHelper INSTANCE = new BluetoothHelper();

    @NotNull
    public static final Pattern RANDOM_NUMBER_SEGMENT_PATTERN;

    static {
        Pattern patternCompile = Pattern.compile("^55AA[a-fA-F0-9]{2}0D0011[a-fA-F0-9]{2}[a-fA-F0-9]{32}[a-fA-F0-9]{2}$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        RANDOM_NUMBER_SEGMENT_PATTERN = patternCompile;
        HashMap<String, String> map = new HashMap<>();
        CODE_MAP = map;
        map.put(HiAnalyticsConstant.KeyAndValue.NUMBER_01, "格式错误");
        map.put(UPPayAssistEx.SDK_TYPE, "超时");
        map.put(o0OO000.OooO0OO.OooO0oo, "ID已存在");
        map.put(o0OO000.OooO0OO.OooO, "添加失败");
        map.put("05", "删除失败");
        map.put("06", "修改失败");
        map.put("07", "ID已满");
        map.put("08", "手动取消");
        map.put("09", "等待");
        map.put("0a", AMapException.AMAP_ID_NOT_EXIST);
        map.put("0b", "门锁未进入待激活状态");
        map.put("0c", "系统锁定中");
        map.put("0d", "请先关闭安全模式");
        map.put("0e", "请先开启所有开门方式");
        map.put("0f", "超出规定绑定时间");
        map.put("10", "超出规定时间内的绑定次数");
        map.put(AgooConstants.ACK_BODY_NULL, "密码过于简单");
        map.put(AgooConstants.ACK_PACK_NULL, "锁体信息查询失败");
        map.put(AgooConstants.ACK_FLAG_NULL, "锁体配置失败");
        map.put(AgooConstants.ACK_PACK_NOBIND, "锁体不适配");
    }

    @NotNull
    public final String fetchRandomNumber(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = content.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!regexMatch(upperCase, RANDOM_NUMBER_SEGMENT_PATTERN)) {
            throw new IllegalArgumentException("随机数不匹配");
        }
        String strSubstring = upperCase.substring(14, 46);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final String xor(@NotNull String content, @NotNull String hexString) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(hexString, "hexString");
        String strSubstring = hexString.substring(hexString.length() - 32);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        StringBuilder sb = new StringBuilder();
        int length = content.length() / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring2 = content.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i3 = (i % 16) * 2;
            String strSubstring3 = strSubstring.substring(i3, i3 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            int i4 = Integer.parseInt(strSubstring2, CharsKt__CharJVMKt.checkRadix(16)) ^ Integer.parseInt(strSubstring3, CharsKt__CharJVMKt.checkRadix(16));
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean regexMatch(@NotNull String content, @NotNull Pattern pattern) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (StringsKt__StringsJVMKt.isBlank(content)) {
            return false;
        }
        return pattern.matcher(content).matches();
    }

    @NotNull
    public final String computeValidateCode(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        int length = content.length() / 2;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            String strSubstring = content.substring(i3, i3 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            i += Integer.parseInt(strSubstring, CharsKt__CharJVMKt.checkRadix(16));
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(i % 256)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final String byteArrayToHex(@Nullable byte[] bytes) {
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

    @Nullable
    public final String build(@Nullable String sign, @NotNull String content, @Nullable String randomNumberProtocol, @NotNull String aesKey) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(aesKey, "aesKey");
        if (randomNumberProtocol != null && !StringsKt__StringsJVMKt.isBlank(randomNumberProtocol)) {
            try {
                String strXor = xor(fetchRandomNumber(randomNumberProtocol), aesKey);
                Log.d("VocUnlockBridge", "build: " + strXor);
                StringBuilder sb = new StringBuilder();
                sb.append("55AA");
                String strEncryptHexString = AESUtils.INSTANCE.encryptHexString(assembleDistributeContent(sign, content), strXor);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf((strEncryptHexString != null ? strEncryptHexString.length() : 0) / 2);
                String str = String.format("%04x", Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append(strEncryptHexString);
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(computeValidateCode(string));
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = string2.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Nullable
    public final byte[] hexStringToByteArray(@Nullable String hexString) {
        if (hexString != null) {
            try {
                if (hexString.length() != 0) {
                    if (hexString.length() % 2 != 0) {
                        throw new IllegalArgumentException("Hex string must have an even number of characters.".toString());
                    }
                    Locale US = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(US, "US");
                    String upperCase = hexString.toUpperCase(US);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    int length = upperCase.length();
                    byte[] bArr = new byte[length / 2];
                    for (int i = 0; i < length; i += 2) {
                        Integer numDigitToIntOrNull = CharsKt__CharKt.digitToIntOrNull(upperCase.charAt(i), 16);
                        int iIntValue = numDigitToIntOrNull != null ? numDigitToIntOrNull.intValue() : -1;
                        Integer numDigitToIntOrNull2 = CharsKt__CharKt.digitToIntOrNull(upperCase.charAt(i + 1), 16);
                        int iIntValue2 = numDigitToIntOrNull2 != null ? numDigitToIntOrNull2.intValue() : -1;
                        if (iIntValue == -1 || iIntValue2 == -1) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Invalid hex character found in string: ");
                            String strSubstring = upperCase.substring(i, i + 2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            throw new IllegalArgumentException(sb.toString().toString());
                        }
                        bArr[i / 2] = (byte) ((iIntValue << 4) + iIntValue2);
                    }
                    return bArr;
                }
            } catch (Exception e) {
                Log.d("BluetoothHelper", "hexStringToByteArray: " + e.getMessage());
                return null;
            }
        }
        return new byte[0];
    }

    @NotNull
    public final String assembleDistributeContent(@Nullable String sign, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = new StringBuilder();
        sb.append("FF");
        sb.append(sign);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%04x", Arrays.copyOf(new Object[]{Integer.valueOf(content.length() / 2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(content);
        sb.append(computeValidateCode("55AA" + ((Object) sb)));
        int length = sb.length() % 32;
        if (length != 0) {
            int i = 32 - length;
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("0");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ Pair parse$default(BluetoothHelper bluetoothHelper, String str, String str2, String str3, Pattern pattern, int i, Object obj) {
        if ((i & 8) != 0) {
            pattern = null;
        }
        return bluetoothHelper.parse(str, str2, str3, pattern);
    }

    @NotNull
    public final Pair<Boolean, String> parse(@NotNull String contentProtocol, @Nullable String randomNumberProtocol, @Nullable String aesKey, @Nullable Pattern pattern) {
        Intrinsics.checkNotNullParameter(contentProtocol, "contentProtocol");
        if (randomNumberProtocol == null || StringsKt__StringsJVMKt.isBlank(randomNumberProtocol) || aesKey == null || StringsKt__StringsJVMKt.isBlank(aesKey)) {
            return new Pair<>(Boolean.FALSE, null);
        }
        try {
            String strXor = xor(fetchRandomNumber(randomNumberProtocol), aesKey);
            Log.d("BluetoothHelper", "parse: actualAesKey: " + strXor);
            String strDecryptHexString = AESUtils.INSTANCE.decryptHexString(extractMessage(contentProtocol, pattern), strXor);
            if (strDecryptHexString == null) {
                return new Pair<>(Boolean.FALSE, null);
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(strDecryptHexString, "ff", false, 2, null)) {
                return new Pair<>(Boolean.FALSE, "密钥丢失,请联系厂家或经销商");
            }
            String strSubstring = strDecryptHexString.substring(8, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!Intrinsics.areEqual(strSubstring, "00")) {
                Log.d("parse: originalMessage->{}", strDecryptHexString);
                String str = CODE_MAP.get(strSubstring);
                Log.d("BluetoothHelper", "parse: " + str);
                return new Pair<>(Boolean.FALSE, str);
            }
            return new Pair<>(Boolean.TRUE, strDecryptHexString);
        } catch (Exception e) {
            return new Pair<>(Boolean.FALSE, e.getMessage());
        }
    }

    public final String extractMessage(String content, Pattern pattern) {
        try {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = content.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (pattern != null && !regexMatch(upperCase, pattern)) {
                Log.d("BluetoothHelper", "extractMessage: 内容不匹配");
            }
            String strSubstring = upperCase.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = upperCase.substring(8, (Integer.parseInt(strSubstring, CharsKt__CharJVMKt.checkRadix(16)) * 2) + 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring2;
        } catch (Exception unused) {
            return "";
        }
    }

    @Nullable
    public final String formatMacAddress(@Nullable String macStr) {
        if (macStr == null || macStr.length() != 12) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int length = macStr.length() - 2; length >= 0; length -= 2) {
            if (sb.length() > 0) {
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
            String strSubstring = macStr.substring(length, length + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
        }
        return sb.toString();
    }
}
