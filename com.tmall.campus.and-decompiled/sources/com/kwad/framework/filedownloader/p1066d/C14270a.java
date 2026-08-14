package com.kwad.framework.filedownloader.p1066d;

import android.content.ContentValues;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14270a {
    private long aAW;
    private long aAX;
    private long aAY;

    /* JADX INFO: renamed from: id */
    private int f59546id;
    private int index;

    public final int getId() {
        return this.f59546id;
    }

    public final void setId(int i) {
        this.f59546id = i;
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final long getStartOffset() {
        return this.aAW;
    }

    public final void setStartOffset(long j) {
        this.aAW = j;
    }

    /* JADX INFO: renamed from: CT */
    public final long m65705CT() {
        return this.aAX;
    }

    /* JADX INFO: renamed from: ad */
    public final void m65708ad(long j) {
        this.aAX = j;
    }

    /* JADX INFO: renamed from: CU */
    public final long m65706CU() {
        return this.aAY;
    }

    /* JADX INFO: renamed from: ae */
    public final void m65709ae(long j) {
        this.aAY = j;
    }

    /* JADX INFO: renamed from: CV */
    public final ContentValues m65707CV() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(this.f59546id));
        contentValues.put("connectionIndex", Integer.valueOf(this.index));
        contentValues.put("startOffset", Long.valueOf(this.aAW));
        contentValues.put("currentOffset", Long.valueOf(this.aAX));
        contentValues.put("endOffset", Long.valueOf(this.aAY));
        return contentValues;
    }

    /* JADX INFO: renamed from: y */
    public static long m65704y(List<C14270a> list) {
        long jM65705CT = 0;
        for (C14270a c14270a : list) {
            jM65705CT += c14270a.m65705CT() - c14270a.getStartOffset();
        }
        return jM65705CT;
    }

    public final String toString() {
        return C14294f.m65906c("id[%d] index[%d] range[%d, %d) current offset(%d)", Integer.valueOf(this.f59546id), Integer.valueOf(this.index), Long.valueOf(this.aAW), Long.valueOf(this.aAY), Long.valueOf(this.aAX));
    }
}
