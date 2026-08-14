package com.meishu.sdk.meishu_ad.view.player;

import android.media.MediaDataSource;
import androidx.annotation.RequiresApi;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.C16291a;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.InterfaceC16293c;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16295b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.e */
/* JADX INFO: compiled from: MSMediaDataSource.java */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(api = 23)
public class C16290e extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public final C16291a f61041a;

    public C16290e(String str, InterfaceC16293c interfaceC16293c) {
        this.f61041a = new C16291a(str, interfaceC16293c);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C16291a c16291a = this.f61041a;
        c16291a.getClass();
        try {
            LogUtil.m71801d("a", "close");
            c16291a.f61050i = true;
            RandomAccessFile randomAccessFile = c16291a.f61044c;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            RandomAccessFile randomAccessFile2 = c16291a.f61045d;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            try {
                InterfaceC16295b interfaceC16295b = c16291a.f61051j;
                if (interfaceC16295b != null) {
                    interfaceC16295b.mo72203a(c16291a.f61053l);
                    c16291a.f61051j.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        C16291a c16291a = this.f61041a;
        c16291a.getClass();
        try {
            File file = c16291a.f61046e;
            if (file != null && file.exists()) {
                c16291a.f61049h = c16291a.f61046e.length();
                return c16291a.f61049h;
            }
            synchronized (c16291a.f61043b) {
                int i = 0;
                do {
                    if (c16291a.f61049h == -2147483648L) {
                        i += 15;
                        try {
                            c16291a.f61043b.wait(5L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                } while (i <= 20000);
                return -1L;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (c16291a.f61049h == -2147483648L) {
            return -1L;
        }
        return c16291a.f61049h;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        C16291a c16291a = this.f61041a;
        c16291a.getClass();
        try {
            if (j != c16291a.f61049h) {
                InterfaceC16295b interfaceC16295b = c16291a.f61051j;
                if (interfaceC16295b != null) {
                    interfaceC16295b.mo72201a(c16291a.f61052k, j, i2, null);
                }
                int i3 = 0;
                int i4 = 0;
                while (!c16291a.f61050i) {
                    synchronized (c16291a.f61043b) {
                        try {
                            if (j < c16291a.f61044c.length()) {
                                c16291a.f61044c.seek(j);
                                i3 = c16291a.f61044c.read(bArr, i, i2);
                            } else {
                                InterfaceC16295b interfaceC16295b2 = c16291a.f61051j;
                                if (interfaceC16295b2 == null || !interfaceC16295b2.mo72202a(c16291a.f61045d, j)) {
                                    i4 += 33;
                                    c16291a.f61043b.wait(33L);
                                } else {
                                    c16291a.f61045d.seek(j);
                                    i3 = c16291a.f61045d.read(bArr, i, i2);
                                }
                            }
                        } finally {
                        }
                    }
                    if (i3 > 0) {
                        return i3;
                    }
                    if (i4 >= 20000) {
                        LogUtil.m71802e("a", "readAt timeout");
                        throw new SocketTimeoutException();
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return -1;
    }
}
