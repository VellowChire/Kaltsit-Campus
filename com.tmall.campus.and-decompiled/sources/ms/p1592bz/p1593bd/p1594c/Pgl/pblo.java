package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.byazt.p505ln.C8826qa;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class pblo {
    /* JADX INFO: renamed from: vf */
    public static void m86545vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
