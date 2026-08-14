package com.smartdigimkt.p1297b3;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.smartdigimkt.p1331g3.C17994r;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.b3.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17558y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17556w f65158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17534a0 f65159b;

    public RunnableC17558y(C17534a0 c17534a0, C17556w c17556w) {
        this.f65159b = c17534a0;
        this.f65158a = c17556w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseM76958b;
        try {
            File file = new File(this.f65158a.f65153b);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
        C17994r c17994r = this.f65159b.f65099b;
        String str = this.f65158a.f65152a;
        c17994r.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            synchronized (c17994r) {
                sQLiteDatabaseM76958b = c17994r.f66530a.m76958b();
            }
            sQLiteDatabaseM76958b.delete(C4594s.a.f12184a, "video_url=?", new String[]{str});
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
