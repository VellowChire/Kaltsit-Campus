package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.res.AssetManager;
import com.byazt.p505ln.C8826qa;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.v0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25438v0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        String str2 = str;
        AssetManager assets = pblw.m86553vf().m86554a().getAssets();
        int i = 0;
        if (!str2.startsWith((String) pgla.m83695a(16777217, 0, 0L, "6ee59e", new byte[]{105}))) {
            str2 = ((String) pgla.m83695a(16777217, 0, 0L, "bb1e5e", new byte[]{Base64.padSymbol})) + str2;
        }
        String str3 = str2;
        String[] list = assets.list("");
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < list.length) {
            if (list[i2].endsWith(str3)) {
                String str4 = list[i2];
                String absolutePath = File.createTempFile((String) pgla.m83695a(16777217, 0, 0L, "78068f", new byte[]{43, 41, 70, 90, 19}), "").getAbsolutePath();
                FileOutputStream fileOutputStream2 = null;
                try {
                    inputStreamOpen = assets.open(str4);
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(absolutePath);
                        } catch (IOException e) {
                            e = e;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = null;
                        pblo.m86545vf(inputStreamOpen);
                        pblo.m86545vf(fileOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[256];
                        long j2 = 0;
                        while (true) {
                            int i3 = inputStreamOpen.read(bArr);
                            if (i3 <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, i, i3);
                            j2 += (long) i3;
                            i = 0;
                        }
                        fileOutputStream.flush();
                        if (j2 > 0) {
                            arrayList.add(absolutePath);
                        }
                        pblo.m86545vf(inputStreamOpen);
                        pblo.m86545vf(fileOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream2 = fileOutputStream;
                        C8826qa.m41139vf(e);
                        pblo.m86545vf(inputStreamOpen);
                        pblo.m86545vf(fileOutputStream2);
                    } catch (Throwable th2) {
                        th = th2;
                        pblo.m86545vf(inputStreamOpen);
                        pblo.m86545vf(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStreamOpen = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamOpen = null;
                }
            }
            i2++;
            i = 0;
        }
        return arrayList.toArray(new String[i]);
    }
}
