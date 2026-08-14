package com.tmall.campus.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MD5Utils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/utils/MD5Utils;", "", "", "data", "", "encodeHex", "([B)[C", "", AtomString.ATOM_EXT_toLowerCase, "([BZ)[C", "", "content", "md5", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/File;", FileSchemeHandler.SCHEME, "getFileMd5", "(Ljava/io/File;)Ljava/lang/String;", "getPrintCacheDir", "()Ljava/io/File;", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "getFileMd5AndSaveToCache", "(Landroid/net/Uri;)Ljava/lang/String;", "toDigits", "([B[C)[C", "DIGITS_LOWER", "[C", "DIGITS_UPPER", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMD5Utils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MD5Utils.kt\ncom/tmall/campus/utils/MD5Utils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class MD5Utils {

    @NotNull
    public static final MD5Utils INSTANCE = new MD5Utils();

    @NotNull
    public static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NotNull
    public static final char[] DIGITS_UPPER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @Nullable
    public final char[] encodeHex(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return encodeHex(data, true);
    }

    @Nullable
    public final char[] encodeHex(@NotNull byte[] data, boolean toLowerCase) {
        Intrinsics.checkNotNullParameter(data, "data");
        return encodeHex(data, toLowerCase ? DIGITS_LOWER : DIGITS_UPPER);
    }

    public final char[] encodeHex(byte[] data, char[] toDigits) {
        char[] cArr = new char[data.length << 1];
        int i = 0;
        for (byte b : data) {
            int i2 = i + 1;
            cArr[i] = toDigits[(b & 240) >>> 4];
            i += 2;
            cArr[i2] = toDigits[b & 15];
        }
        return cArr;
    }

    @NotNull
    public final String md5(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (TextUtils.isEmpty(content)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charsetForName = Charset.forName(SymbolExpUtil.CHARSET_UTF8);
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = content.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            char[] cArrEncodeHex = encodeHex(bArrDigest);
            Intrinsics.checkNotNull(cArrEncodeHex);
            return new String(cArrEncodeHex);
        } catch (Throwable th) {
            Log.e("MD5Util", "md5:" + th.getMessage());
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getFileMd5(@NotNull File file) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr;
        Ref.IntRef intRef;
        Intrinsics.checkNotNullParameter(file, "file");
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    messageDigest = MessageDigest.getInstance("MD5");
                    bArr = new byte[8192];
                    intRef = new Ref.IntRef();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            intRef.element = i;
            if (i == -1) {
                break;
            }
            messageDigest.update(bArr, 0, i);
            th = th;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        char[] cArrEncodeHex = encodeHex(bArrDigest, true);
        if (cArrEncodeHex != null) {
            String str = new String(cArrEncodeHex);
            fileInputStream.close();
            return str;
        }
        fileInputStream.close();
        return null;
        th = th;
        fileInputStream2 = fileInputStream;
        if (fileInputStream2 != null) {
        }
        throw th;
    }

    @Nullable
    public final File getPrintCacheDir() {
        try {
            File file = new File(AppInfo.getAppContext().getCacheDir() + "/print_cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception unused) {
            return AppInfo.getAppContext().getCacheDir();
        }
    }

    @Nullable
    public final String getFileMd5AndSaveToCache(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            File printCacheDir = getPrintCacheDir();
            File file = new File(printCacheDir, "temp_" + System.currentTimeMillis() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                InputStream uriInputStream = UriUtils.getUriInputStream(uri);
                try {
                    if (uriInputStream != null) {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        byte[] bArr = new byte[8192];
                        Ref.IntRef intRef = new Ref.IntRef();
                        while (true) {
                            int i = uriInputStream.read(bArr);
                            intRef.element = i;
                            if (i == -1) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                            fileOutputStream.write(bArr, 0, intRef.element);
                        }
                        MD5Utils mD5Utils = INSTANCE;
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                        char[] cArrEncodeHex = mD5Utils.encodeHex(bArrDigest, false);
                        if (cArrEncodeHex == null) {
                            CloseableKt.closeFinally(uriInputStream, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            return null;
                        }
                        String str = new String(cArrEncodeHex);
                        File file2 = new File(printCacheDir, str + ".tmp");
                        try {
                            if (file2.exists()) {
                                file2.delete();
                            }
                        } catch (Exception unused) {
                        }
                        file.renameTo(file2);
                        CloseableKt.closeFinally(uriInputStream, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return str;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(uriInputStream, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
