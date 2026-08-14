package com.tmall.campus.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IOUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/utils/IOUtils;", "", "Ljava/io/Closeable;", "closeable", "", "closeQuiet", "(Ljava/io/Closeable;)V", "Ljava/io/InputStream;", "inputStream", "", "destPath", "", "unZip", "(Ljava/io/InputStream;Ljava/lang/String;)Z", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIOUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IOUtils.kt\ncom/tmall/campus/utils/IOUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,404:1\n1#2:405\n*E\n"})
public final class IOUtils {

    @NotNull
    public static final IOUtils INSTANCE = new IOUtils();

    public final void closeQuiet(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public final boolean unZip(@NotNull InputStream inputStream, @NotNull String destPath) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        Closeable closeable = null;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStream);
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            byte[] bArr = new byte[1024];
            Closeable closeable2 = null;
            while (nextEntry != null) {
                try {
                    String name = nextEntry.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        File file = new File(destPath, nextEntry.getName());
                        if (nextEntry.isDirectory()) {
                            file.mkdirs();
                        } else {
                            if (!file.getParentFile().exists()) {
                                file.getParentFile().mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            while (true) {
                                try {
                                    int i = zipInputStream.read(bArr, 0, 1024);
                                    if (i <= 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i);
                                } catch (Throwable th) {
                                    closeable = fileOutputStream;
                                    th = th;
                                    closeQuiet(closeable);
                                    throw th;
                                }
                            }
                            fileOutputStream.close();
                            closeable2 = fileOutputStream;
                        }
                        nextEntry = zipInputStream.getNextEntry();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable = closeable2;
                }
            }
            closeQuiet(closeable2);
            return true;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
