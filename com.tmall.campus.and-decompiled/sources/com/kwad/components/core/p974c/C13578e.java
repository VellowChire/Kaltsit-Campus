package com.kwad.components.core.p974c;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C13578e implements InterfaceC13583j {

    /* JADX INFO: renamed from: Pr */
    private static volatile C13578e f58555Pr;

    /* JADX INFO: renamed from: Ps */
    @Nullable
    private String f58556Ps;

    /* JADX INFO: renamed from: Pt */
    private int f58557Pt = 0;
    private int cacheSize = 1;

    /* JADX INFO: renamed from: Pu */
    private long f58558Pu = 1800;
    private boolean enable = false;

    /* JADX INFO: renamed from: aB */
    public static C13578e m63015aB(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return null;
        }
        long j = adTemplate.posId;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C13578e c13578e = new C13578e(j);
        AdInfo.AdBaseInfo adBaseInfo = adInfoM69168eO.adBaseInfo;
        c13578e.f58557Pt = adBaseInfo.adCacheStrategy;
        c13578e.f58558Pu = adBaseInfo.adCacheSecond;
        c13578e.cacheSize = adBaseInfo.adCacheSize;
        c13578e.enable = adBaseInfo.adCacheSwitch == 1;
        return c13578e;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized List<C13578e> m63014a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                arrayList.add(m63016b(cursor));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static synchronized C13578e m63016b(Cursor cursor) {
        C13578e c13578e;
        String string = cursor.getString(cursor.getColumnIndex("posId"));
        int i = cursor.getInt(cursor.getColumnIndex("strategyCode"));
        int i2 = cursor.getInt(cursor.getColumnIndex("cacheSize"));
        long j = cursor.getLong(cursor.getColumnIndex("cacheSecond"));
        boolean z = true;
        if (cursor.getInt(cursor.getColumnIndex("enable")) != 1) {
            z = false;
        }
        c13578e = new C13578e();
        c13578e.f58556Ps = string;
        c13578e.f58557Pt = i;
        c13578e.cacheSize = i2;
        c13578e.f58558Pu = j;
        c13578e.enable = z;
        return c13578e;
    }

    @NonNull
    /* JADX INFO: renamed from: oO */
    private static C13578e m63017oO() {
        if (f58555Pr == null) {
            synchronized (C13578e.class) {
                try {
                    if (f58555Pr == null) {
                        f58555Pr = new C13578e();
                    }
                } finally {
                }
            }
        }
        return f58555Pr;
    }

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: A */
    public static C13578e m63013A(long j) {
        C13578e c13578eM62997ah;
        return (C13574a.m62994oI() == null || (c13578eM62997ah = C13574a.m62994oI().m62997ah(String.valueOf(j))) == null) ? m63017oO() : c13578eM62997ah;
    }

    private C13578e() {
    }

    private C13578e(long j) {
        this.f58556Ps = String.valueOf(j);
    }

    /* JADX INFO: renamed from: oP */
    public final String m63018oP() {
        return this.f58556Ps;
    }

    /* JADX INFO: renamed from: oQ */
    public final int m63019oQ() {
        return this.f58557Pt;
    }

    /* JADX INFO: renamed from: oR */
    public final int m63020oR() {
        return this.cacheSize;
    }

    /* JADX INFO: renamed from: oS */
    public final long m63021oS() {
        return this.f58558Pu;
    }

    public final boolean isEnable() {
        return this.enable;
    }

    public final boolean isDefault() {
        return equals(m63017oO());
    }

    @Override // com.kwad.components.core.p974c.InterfaceC13583j
    /* JADX INFO: renamed from: oT */
    public final ContentValues mo63022oT() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("posId", this.f58556Ps);
        contentValues.put("strategyCode", Integer.valueOf(this.f58557Pt));
        contentValues.put("cacheSize", Integer.valueOf(this.cacheSize));
        contentValues.put("cacheSecond", Long.valueOf(this.f58558Pu));
        contentValues.put("enable", Integer.valueOf(this.enable ? 1 : 0));
        return contentValues;
    }
}
