package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.smartdigimkt.p1331g3.C17994r;

/* JADX INFO: renamed from: com.smartdigimkt.b3.z */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17559z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65161b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f65162c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f65163d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f65164e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C17534a0 f65165f;

    public RunnableC17559z(C17534a0 c17534a0, String str, String str2, long j, long j2, int i) {
        this.f65165f = c17534a0;
        this.f65160a = str;
        this.f65161b = str2;
        this.f65162c = j;
        this.f65163d = j2;
        this.f65164e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17994r c17994r = this.f65165f.f65099b;
        String str = this.f65160a;
        String str2 = this.f65161b;
        long j = this.f65162c;
        long j2 = this.f65163d;
        int i = this.f65164e;
        synchronized (c17994r) {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(C4594s.a.f12185b, str);
                        contentValues.put("file_path", str2);
                        contentValues.put(C4594s.a.f12187d, Integer.valueOf(i));
                        contentValues.put(C4594s.a.f12188e, Long.valueOf(j2));
                        contentValues.put(C4594s.a.f12189f, Long.valueOf(j));
                        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                        if (c17994r.m76999b(str)) {
                            c17994r.m76954b().update(C4594s.a.f12184a, contentValues, "video_url = ? ", new String[]{str});
                        } else {
                            c17994r.m76954b().insert(C4594s.a.f12184a, null, contentValues);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
