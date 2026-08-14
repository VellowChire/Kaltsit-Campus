package com.meishu.sdk.meishu_ad.view.player;

import android.media.MediaDataSource;
import androidx.annotation.RequiresApi;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.C16292b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.d */
/* JADX INFO: compiled from: MSLocalFileMediaDataSource.java */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(api = 23)
public class C16289d extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public final C16292b f61040a;

    public C16289d(String str) {
        this.f61040a = new C16292b(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C16292b c16292b = this.f61040a;
        c16292b.getClass();
        try {
            LogUtil.m71801d("b", "close");
            RandomAccessFile randomAccessFile = c16292b.f61056a;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            RandomAccessFile randomAccessFile2 = c16292b.f61057b;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[PHI: r0
  0x0057: PHI (r0v2 com.meishu.sdk.meishu_ad.view.player.media.datasouce.b) = 
  (r0v13 com.meishu.sdk.meishu_ad.view.player.media.datasouce.b)
  (r0v14 com.meishu.sdk.meishu_ad.view.player.media.datasouce.b)
  (r0v15 com.meishu.sdk.meishu_ad.view.player.media.datasouce.b)
  (r0v16 com.meishu.sdk.meishu_ad.view.player.media.datasouce.b)
 binds: [B:25:0x0054, B:18:0x003b, B:20:0x0041, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.meishu.sdk.meishu_ad.view.player.media.datasouce.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5, types: [long] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0060 -> B:31:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0063 -> B:31:0x0065). Please report as a decompilation issue!!! */
    @Override // android.media.MediaDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getSize() throws IOException {
        C16292b c16292b;
        File file;
        long length = this.f61040a;
        length.getClass();
        try {
            file = length.f61058c;
        } catch (Exception e) {
            e.printStackTrace();
            c16292b = length;
        }
        if (file == null || !file.exists()) {
            File file2 = length.f61060e;
            if (file2 == null || !file2.exists() || length.f61060e.length() <= 0) {
                File file3 = length.f61059d;
                c16292b = length;
                if (file3 != null) {
                    c16292b = length;
                    if (file3.exists()) {
                        long length2 = length.f61059d.length();
                        c16292b = length;
                        length = length2 > 0 ? length.f61059d.length() : c16292b.f61061f == -2147483648L ? -1 : c16292b.f61061f;
                    }
                }
            } else {
                length = length.f61060e.length();
            }
        } else {
            length.f61061f = length.f61058c.length();
            length = length.f61061f;
        }
        return length;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        int i3;
        C16292b c16292b = this.f61040a;
        c16292b.getClass();
        try {
            if (j != c16292b.f61061f) {
                if (j < c16292b.f61056a.length()) {
                    LogUtil.m71801d("b", "readAt from randomAccessFile");
                    c16292b.f61056a.seek(j);
                    i3 = c16292b.f61056a.read(bArr, i, i2);
                } else if (j < c16292b.f61057b.length()) {
                    LogUtil.m71801d("b", "readAt from randomAccessLastMetaFile");
                    c16292b.f61057b.seek(j);
                    i3 = c16292b.f61057b.read(bArr, i, i2);
                } else {
                    i3 = 0;
                }
                if (i3 > 0) {
                    return i3;
                }
            }
        } catch (Throwable unused) {
        }
        return -1;
    }
}
