package com.taobao.android.tlog.uploader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes6.dex */
public class TLogFileUtils {
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File copyFile(File file, File file2) throws Exception {
        FileChannel fileChannel;
        int i = 0;
        while (true) {
            FileChannel channel = null;
            if (i >= 3) {
                return null;
            }
            try {
                if (!file2.exists()) {
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    file2.createNewFile();
                }
                FileChannel channel2 = new FileInputStream(file).getChannel();
                try {
                    channel = new FileOutputStream(file2).getChannel();
                    channel2.transferTo(0L, channel2.size(), channel);
                    channel2.close();
                    if (channel != null) {
                        channel.close();
                    }
                    return file2;
                } catch (Exception e) {
                    FileChannel fileChannel2 = channel;
                    channel = channel2;
                    e = e;
                    fileChannel = fileChannel2;
                    try {
                        file2.delete();
                        if (i == 2) {
                            throw e;
                        }
                        if (channel != null) {
                            channel.close();
                        }
                        if (fileChannel != null) {
                            fileChannel.close();
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        if (channel != null) {
                            channel.close();
                        }
                        if (fileChannel != null) {
                            fileChannel.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel = channel;
                    channel = channel2;
                    if (channel != null) {
                    }
                    if (fileChannel != null) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileChannel = null;
            } catch (Throwable th3) {
                th = th3;
                fileChannel = null;
            }
            i++;
        }
    }
}
