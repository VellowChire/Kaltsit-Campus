package com.kwad.sdk.core.report;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15106d implements InterfaceC15114l<AbstractC15107e> {
    private static final String[] aVg = {"count(*)"};
    private static boolean aVh = false;
    protected C15105c aVi;

    /* JADX INFO: renamed from: MW */
    public abstract String mo68707MW();

    /* JADX INFO: renamed from: MX */
    public abstract String[] mo68708MX();

    /* JADX INFO: renamed from: f */
    public abstract AbstractC15107e mo68712f(@NonNull Cursor cursor);

    public abstract String getTag();

    public AbstractC15106d(C15105c c15105c) {
        m68704a(c15105c);
    }

    /* JADX INFO: renamed from: a */
    private void m68704a(C15105c c15105c) {
        this.aVi = c15105c;
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized void mo68713o(AbstractC15107e abstractC15107e) {
        ContentValues contentValues;
        if (aVh) {
            Log.d(getTag(), "write = " + abstractC15107e);
        }
        try {
            contentValues = new ContentValues();
            contentValues.put("actionId", abstractC15107e.actionId);
            contentValues.put("aLog", abstractC15107e.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        try {
            this.aVi.getReadableDatabase().insert(mo68707MW(), null, contentValues);
        } catch (Exception e2) {
            C14994c.printStackTrace(e2);
        }
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    public final synchronized long size() {
        long j;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.aVi.getReadableDatabase().query(mo68707MW(), aVg, null, null, null, null, null);
                cursorQuery.moveToFirst();
                j = cursorQuery.getLong(0);
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
                j = 0;
            }
        } finally {
            C15320b.closeQuietly(cursorQuery);
        }
        return j;
    }

    /* JADX INFO: renamed from: MY */
    public final synchronized List<AbstractC15107e> m68709MY() {
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArrMo68708MX = mo68708MX();
                cursorQuery = this.aVi.getReadableDatabase().query(mo68707MW(), strArrMo68708MX.length == 0 ? null : strArrMo68708MX, null, null, null, null, null);
                if (cursorQuery != null) {
                    ArrayList<AbstractC15107e> arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        try {
                            arrayList.add(mo68712f(cursorQuery));
                        } catch (Exception e) {
                            C14994c.printStackTrace(e);
                        }
                    }
                    if (aVh) {
                        Log.d(getTag(), "read size= " + arrayList.size());
                        for (AbstractC15107e abstractC15107e : arrayList) {
                            Log.d(getTag(), "read action=" + abstractC15107e);
                        }
                    }
                    return arrayList;
                }
            } catch (Exception e2) {
                C14994c.printStackTrace(e2);
            }
            return new ArrayList();
        } finally {
            C15320b.closeQuietly(cursorQuery);
        }
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: eE */
    public final synchronized List<AbstractC15107e> mo68711eE(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.aVi.getReadableDatabase().query(mo68707MW(), mo68708MX(), null, null, null, null, null, "0,200");
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(mo68712f(cursorQuery));
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
            } catch (Exception e2) {
                C14994c.printStackTrace(e2);
            }
        } finally {
            C15320b.closeQuietly(cursorQuery);
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.core.report.InterfaceC15114l
    /* JADX INFO: renamed from: H */
    public final synchronized void mo68706H(List<AbstractC15107e> list) {
        if (aVh) {
            Log.d(getTag(), "delete size= " + list.size());
        }
        SQLiteDatabase readableDatabase = null;
        try {
            try {
                readableDatabase = this.aVi.getReadableDatabase();
                readableDatabase.beginTransaction();
                Iterator<AbstractC15107e> it = list.iterator();
                while (it.hasNext()) {
                    m68705c(it.next());
                }
                readableDatabase.setTransactionSuccessful();
                try {
                    readableDatabase.endTransaction();
                } catch (Exception e) {
                    C14994c.printStackTrace(e);
                }
            } catch (Exception e2) {
                C14994c.printStackTrace(e2);
                if (readableDatabase != null) {
                    try {
                        readableDatabase.endTransaction();
                    } catch (Exception e3) {
                        C14994c.printStackTrace(e3);
                    }
                }
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m68705c(AbstractC15107e abstractC15107e) {
        if (aVh) {
            Log.d(getTag(), "deleteAction action = " + abstractC15107e);
        }
        try {
            this.aVi.getReadableDatabase().delete(mo68707MW(), "actionId=?", new String[]{abstractC15107e.actionId});
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
