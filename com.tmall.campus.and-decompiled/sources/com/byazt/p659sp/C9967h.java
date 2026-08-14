package com.byazt.p659sp;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 417})
public final class C9967h implements InterfaceC9962cz {

    /* JADX INFO: renamed from: vf */
    public AbstractC9959a<Boolean> f44855vf = new AbstractC9959a<Boolean>() { // from class: com.byazt.sp.h.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean mo48095vf(Object... objArr) {
            try {
                PackageManager packageManager = ((Context) objArr[0]).getPackageManager();
                if (packageManager != null) {
                    return Boolean.valueOf(packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null);
                }
            } catch (Exception unused) {
            }
            return Boolean.FALSE;
        }
    };

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        if (context == null) {
            return false;
        }
        return this.f44855vf.m48094a(context).booleanValue();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        Cursor cursorQuery;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
                vfVar.f44846a = m48119vf(cursorQuery);
                return vfVar;
            } catch (Throwable th) {
                th = th;
                try {
                    C9549fo.m45788vf(th);
                    return null;
                } finally {
                    C9552ju.m45811vf(cursorQuery);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m48119vf(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            return cursor.getString(columnIndex);
        }
        return null;
    }
}
