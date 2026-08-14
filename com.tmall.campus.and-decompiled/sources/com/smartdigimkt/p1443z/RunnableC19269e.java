package com.smartdigimkt.p1443z;

import android.media.MediaMetadataRetriever;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1417u3.C19023b;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.smartdigimkt.z.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19269e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExecutorService f71052a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC19270f f71053b;

    public RunnableC19269e(RunnableC19270f runnableC19270f, ExecutorService executorService) {
        this.f71053b = runnableC19270f;
        this.f71052a = executorService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String strM77471b = C18479n.m77464a().m77471b(4, AbstractC19245i.m78314b(this.f71053b.f71054a.f71079f.f66777i));
            if (new File(strM77471b).exists()) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(strM77471b);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                mediaMetadataRetriever.release();
                this.f71053b.f71054a.f71079f.f66749K = Integer.parseInt(strExtractMetadata);
                this.f71053b.f71054a.f71079f.f66750L = Integer.parseInt(strExtractMetadata2);
                this.f71053b.f71054a.f71079f.f66751M = Long.parseLong(strExtractMetadata3);
                C19023b c19023bM77905a = C19023b.m77905a();
                C18016a c18016a = this.f71053b.f71054a.f71081h;
                c19023bM77905a.getClass();
                String str = c18016a.f66593f + "_ " + c18016a.f66592e;
                C19023b.m77905a().m77906a(str).f66999g = System.currentTimeMillis();
                C19023b.m77905a().m77906a(str);
            }
            synchronized (this.f71052a) {
                this.f71052a.notifyAll();
            }
        } catch (Throwable unused) {
            this.f71053b.f71054a.m78377a(4);
        }
    }
}
