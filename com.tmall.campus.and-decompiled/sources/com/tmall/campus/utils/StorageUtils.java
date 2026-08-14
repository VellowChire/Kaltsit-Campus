package com.tmall.campus.utils;

import android.os.Environment;
import android.os.StatFs;
import com.luck.picture.lib.config.FileSizeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StorageUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/utils/StorageUtils;", "", "", "getAvailableSpaceInBytes", "()J", "sizeInBytes", "", "isAvailableSpaceGreaterThan", "(J)Z", "canSave", "byteSize", "", "formatByteSize", "(J)Ljava/lang/String;", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class StorageUtils {

    @NotNull
    public static final StorageUtils INSTANCE = new StorageUtils();

    public final long getAvailableSpaceInBytes() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public final boolean isAvailableSpaceGreaterThan(long sizeInBytes) {
        return getAvailableSpaceInBytes() > sizeInBytes;
    }

    public final boolean canSave(long sizeInBytes) {
        return isAvailableSpaceGreaterThan(sizeInBytes + ((long) 1048576));
    }

    @NotNull
    public final String formatByteSize(long byteSize) {
        if (byteSize >= FileSizeUnit.f59738GB) {
            return (byteSize / ((long) 1073741824)) + "GB";
        }
        if (byteSize >= 1048576) {
            return (byteSize / ((long) 1048576)) + "MB";
        }
        if (byteSize >= 1024) {
            return (byteSize / ((long) 1024)) + "KB";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(byteSize);
        sb.append('B');
        return sb.toString();
    }
}
