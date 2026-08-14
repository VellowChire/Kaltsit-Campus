package com.byazt.p692u;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ali.user.mobile.rpc.ApiConstants;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9003c;
import com.byazt.p532mx.InterfaceC9023z;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.InterfaceC10193t;
import com.byazt.p734w.C10386g;
import com.byazt.p803z.InterfaceC11044t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.extension.UCExtension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.u.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 73})
public class BinderC10191i extends InterfaceC10193t.vf implements InterfaceC9003c {

    /* JADX INFO: renamed from: a */
    public static volatile SQLiteDatabase f46055a;

    /* JADX INFO: renamed from: dt */
    public C10192mj f46056dt;

    /* JADX INFO: renamed from: i */
    public C10192mj f46057i;

    /* JADX INFO: renamed from: t */
    public C10192mj f46058t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10189a f46059vf;

    /* JADX INFO: renamed from: w */
    public volatile boolean f46060w;

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32685a() {
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32686a(String str) {
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32688a(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32691dt(String str) {
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32698i() {
        return false;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: mj */
    public DownloadInfo mo32702mj(int i) {
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32706t(String str) {
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32716vf(int i, List<C9876a> list) {
    }

    public BinderC10191i() {
        this(false);
    }

    public BinderC10191i(boolean z) {
        this.f46059vf = null;
        if (z) {
            this.f46060w = false;
            mo49785vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m49782y() {
        if (f46055a == null) {
            synchronized (BinderC10191i.class) {
                try {
                    if (f46055a == null) {
                        try {
                            f46055a = C10194vf.m49796vf().getWritableDatabase();
                            this.f46058t = new C10192mj(f46055a, "downloader", InterfaceC11044t.f50608vf, InterfaceC11044t.f50604a);
                            this.f46056dt = new C10192mj(f46055a, "downloadChunk", InterfaceC11044t.f50607t, InterfaceC11044t.f50605dt);
                            this.f46057i = new C10192mj(f46055a, "segments", InterfaceC11044t.f50606i, InterfaceC11044t.f50609w);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t
    /* JADX INFO: renamed from: vf */
    public void mo49785vf() {
        mo42120vf(new SparseArray<>(), new SparseArray<>(), (InterfaceC10190dt) null);
    }

    @Override // com.byazt.p532mx.InterfaceC9003c
    /* JADX INFO: renamed from: vf */
    public void mo42120vf(final SparseArray<DownloadInfo> sparseArray, final SparseArray<List<C9876a>> sparseArray2, final InterfaceC10190dt interfaceC10190dt) {
        try {
            Runnable runnable = new Runnable() { // from class: com.byazt.u.i.1
                /* JADX WARN: Removed duplicated region for block: B:170:0x0344 A[PHI: r0
  0x0344: PHI (r0v15 com.byazt.u.dt) = (r0v13 com.byazt.u.dt), (r0v18 com.byazt.u.dt) binds: [B:174:0x035b, B:169:0x0342] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:203:0x00cd A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:204:0x00ce A[SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    InterfaceC10190dt interfaceC10190dt2;
                    InterfaceC10190dt interfaceC10190dt3;
                    boolean z;
                    int iMo32727vf;
                    int i = 0;
                    BinderC10191i.this.m49782y();
                    if (BinderC10191i.f46055a == null) {
                        return;
                    }
                    InterfaceC9023z interfaceC9023zM42242mg = C9018t.m42242mg();
                    SparseArray sparseArray3 = new SparseArray();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Cursor cursorRawQuery = null;
                    try {
                        cursorRawQuery = BinderC10191i.f46055a.rawQuery("SELECT * FROM downloader", null);
                        while (cursorRawQuery.moveToNext()) {
                            DownloadInfo downloadInfo = new DownloadInfo(cursorRawQuery);
                            downloadInfo.setStatusAtDbInit(downloadInfo.getRealStatus());
                            if (downloadInfo.isCanResumeFromBreakPointStatus()) {
                                downloadInfo.setStatus(-5);
                                if (C8187vf.m37100t().m37111a("status_not_update_to_db", true)) {
                                    sparseArray3.put(downloadInfo.getId(), downloadInfo);
                                }
                            }
                            if (TextUtils.isEmpty(downloadInfo.getSavePath()) || TextUtils.isEmpty(downloadInfo.getName())) {
                                arrayList.add(Integer.valueOf(downloadInfo.getId()));
                                arrayList2.add(downloadInfo);
                            } else {
                                if (downloadInfo.getStatus() != 1 || downloadInfo.getCurBytes() > 0) {
                                    if (downloadInfo.getStatus() != -3 && downloadInfo.getStatus() != 11 && !downloadInfo.isFileDataValid()) {
                                        downloadInfo.reset();
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (downloadInfo.getStatus() == 11) {
                                    downloadInfo.setStatus(-5);
                                }
                                if (C7703w.m33551vf(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                                    if (C7702vf.m33461vf(UCExtension.EXTEND_INPUT_TYPE_IDCARD)) {
                                        arrayList.add(Integer.valueOf(downloadInfo.getId()));
                                        arrayList2.add(downloadInfo);
                                    } else {
                                        downloadInfo.erase();
                                        if (z) {
                                        }
                                    }
                                } else if (z) {
                                    int id = downloadInfo.getId();
                                    if (interfaceC9023zM42242mg != null) {
                                        String taskKey = downloadInfo.getTaskKey();
                                        if (TextUtils.isEmpty(taskKey)) {
                                            taskKey = downloadInfo.getUrl();
                                        }
                                        iMo32727vf = interfaceC9023zM42242mg.mo32727vf(taskKey, downloadInfo.getSavePath());
                                    } else {
                                        iMo32727vf = 0;
                                    }
                                    if (iMo32727vf != id) {
                                        downloadInfo.setId(iMo32727vf);
                                        sparseArray3.put(id, downloadInfo);
                                    }
                                    sparseArray.put(downloadInfo.getId(), downloadInfo);
                                } else {
                                    arrayList.add(Integer.valueOf(downloadInfo.getId()));
                                    arrayList2.add(downloadInfo);
                                }
                            }
                        }
                        C7703w.m33546vf(cursorRawQuery);
                        BinderC10191i.this.m49779vf(arrayList2);
                        BinderC10191i.this.m49780vf(arrayList2, arrayList, (SparseArray<DownloadInfo>) sparseArray3, (SparseArray<DownloadInfo>) sparseArray, (SparseArray<List<C9876a>>) sparseArray2);
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            if (sparseArray != null) {
                                while (i < sparseArray.size()) {
                                    int iKeyAt = sparseArray.keyAt(i);
                                    if (iKeyAt != 0) {
                                        DownloadInfo downloadInfo2 = (DownloadInfo) sparseArray.get(iKeyAt);
                                        if (C7702vf.m33461vf(8192)) {
                                            if (downloadInfo2 != null && !downloadInfo2.isChunkBreakpointAvailable() && downloadInfo2.getStatus() != -3) {
                                                arrayList3.add(Integer.valueOf(downloadInfo2.getId()));
                                                sparseArray2.remove(downloadInfo2.getId());
                                            }
                                        } else if (downloadInfo2 != null && !downloadInfo2.isChunkBreakpointAvailable()) {
                                            arrayList3.add(Integer.valueOf(downloadInfo2.getId()));
                                            sparseArray2.remove(downloadInfo2.getId());
                                        }
                                    }
                                    Iterator it = arrayList3.iterator();
                                    while (it.hasNext()) {
                                        sparseArray.remove(((Integer) it.next()).intValue());
                                    }
                                    i++;
                                }
                            }
                            interfaceC10190dt3 = interfaceC10190dt;
                        } catch (Throwable th) {
                            try {
                                C8826qa.m41139vf(th);
                                interfaceC10190dt3 = interfaceC10190dt;
                                if (interfaceC10190dt3 != null) {
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            C8826qa.m41139vf(th2);
                            C7703w.m33546vf(cursorRawQuery);
                            BinderC10191i.this.m49779vf(arrayList2);
                            BinderC10191i.this.m49780vf(arrayList2, arrayList, (SparseArray<DownloadInfo>) sparseArray3, (SparseArray<DownloadInfo>) sparseArray, (SparseArray<List<C9876a>>) sparseArray2);
                            try {
                                ArrayList arrayList4 = new ArrayList();
                                if (sparseArray != null) {
                                    while (i < sparseArray.size()) {
                                        int iKeyAt2 = sparseArray.keyAt(i);
                                        if (iKeyAt2 != 0) {
                                            DownloadInfo downloadInfo3 = (DownloadInfo) sparseArray.get(iKeyAt2);
                                            if (C7702vf.m33461vf(8192)) {
                                                if (downloadInfo3 != null && !downloadInfo3.isChunkBreakpointAvailable() && downloadInfo3.getStatus() != -3) {
                                                    arrayList4.add(Integer.valueOf(downloadInfo3.getId()));
                                                    sparseArray2.remove(downloadInfo3.getId());
                                                }
                                            } else if (downloadInfo3 != null && !downloadInfo3.isChunkBreakpointAvailable()) {
                                                arrayList4.add(Integer.valueOf(downloadInfo3.getId()));
                                                sparseArray2.remove(downloadInfo3.getId());
                                            }
                                        }
                                        Iterator it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            sparseArray.remove(((Integer) it2.next()).intValue());
                                        }
                                        i++;
                                    }
                                }
                                interfaceC10190dt3 = interfaceC10190dt;
                                if (interfaceC10190dt3 != null) {
                                }
                            } catch (Throwable th3) {
                                try {
                                    C8826qa.m41139vf(th3);
                                    interfaceC10190dt3 = interfaceC10190dt;
                                    if (interfaceC10190dt3 != null) {
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            C7703w.m33546vf(cursorRawQuery);
                            BinderC10191i.this.m49779vf(arrayList2);
                            BinderC10191i.this.m49780vf(arrayList2, arrayList, (SparseArray<DownloadInfo>) sparseArray3, (SparseArray<DownloadInfo>) sparseArray, (SparseArray<List<C9876a>>) sparseArray2);
                            try {
                                ArrayList arrayList5 = new ArrayList();
                                if (sparseArray != null) {
                                    while (i < sparseArray.size()) {
                                        int iKeyAt3 = sparseArray.keyAt(i);
                                        if (iKeyAt3 != 0) {
                                            DownloadInfo downloadInfo4 = (DownloadInfo) sparseArray.get(iKeyAt3);
                                            if (C7702vf.m33461vf(8192)) {
                                                if (downloadInfo4 != null && !downloadInfo4.isChunkBreakpointAvailable() && downloadInfo4.getStatus() != -3) {
                                                    arrayList5.add(Integer.valueOf(downloadInfo4.getId()));
                                                    sparseArray2.remove(downloadInfo4.getId());
                                                }
                                            } else if (downloadInfo4 != null && !downloadInfo4.isChunkBreakpointAvailable()) {
                                                arrayList5.add(Integer.valueOf(downloadInfo4.getId()));
                                                sparseArray2.remove(downloadInfo4.getId());
                                            }
                                        }
                                        Iterator it3 = arrayList5.iterator();
                                        while (it3.hasNext()) {
                                            sparseArray.remove(((Integer) it3.next()).intValue());
                                        }
                                        i++;
                                    }
                                }
                                interfaceC10190dt2 = interfaceC10190dt;
                            } catch (Throwable th5) {
                                try {
                                    C8826qa.m41139vf(th5);
                                    interfaceC10190dt2 = interfaceC10190dt;
                                    if (interfaceC10190dt2 != null) {
                                    }
                                } finally {
                                    if (interfaceC10190dt != null) {
                                        interfaceC10190dt.mo32726vf();
                                        BinderC10191i.this.f46060w = true;
                                    }
                                    BinderC10191i.this.m49786vf(sparseArray, sparseArray2);
                                }
                            }
                            if (interfaceC10190dt2 != null) {
                                interfaceC10190dt2.mo32726vf();
                                BinderC10191i.this.f46060w = true;
                            }
                            BinderC10191i.this.m49786vf(sparseArray, sparseArray2);
                            throw th4;
                        }
                    }
                    if (interfaceC10190dt3 != null) {
                        interfaceC10190dt3.mo32726vf();
                        BinderC10191i.this.f46060w = true;
                    }
                    BinderC10191i.this.m49786vf(sparseArray, sparseArray2);
                }
            };
            ExecutorService executorServiceM42235jq = C9018t.m42235jq();
            if (executorServiceM42235jq != null) {
                executorServiceM42235jq.execute(runnable);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49779vf(List<DownloadInfo> list) {
        if (list == null) {
            return;
        }
        try {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null && downloadInfo.isSavePathRedirected()) {
                    C7703w.m33470a(downloadInfo);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private void m49757g() {
        f46055a.beginTransaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49780vf(List<DownloadInfo> list, List<Integer> list2, SparseArray<DownloadInfo> sparseArray, SparseArray<DownloadInfo> sparseArray2, SparseArray<List<C9876a>> sparseArray3) {
        int size = sparseArray.size();
        if (size < 0 || f46055a == null) {
            return;
        }
        synchronized (f46055a) {
            try {
                m49757g();
                if (!list.isEmpty()) {
                    if (C8187vf.m37100t().m37119vf("clear_invalid_task_error")) {
                        String[] strArr = new String[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            strArr[i] = String.valueOf(list.get(i));
                        }
                        String str = "CAST(_id AS TEXT) IN (" + new String(new char[list.size() - 1]).replace("\u0000", "?,") + "?)";
                        f46055a.delete("downloader", str, strArr);
                        f46055a.delete("downloadChunk", str, strArr);
                    } else {
                        String strJoin = TextUtils.join(", ", list2);
                        f46055a.delete("downloader", "_id IN (?)", new String[]{strJoin});
                        f46055a.delete("downloadChunk", "_id IN (?)", new String[]{strJoin});
                    }
                }
                for (int i2 = 0; i2 < size; i2++) {
                    int iKeyAt = sparseArray.keyAt(i2);
                    DownloadInfo downloadInfo = sparseArray.get(iKeyAt);
                    f46055a.delete("downloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                    f46055a.insert("downloader", null, downloadInfo.toContentValues());
                    if (downloadInfo.getChunkCount() > 1) {
                        List<C9876a> listMo32705t = mo32705t(iKeyAt);
                        if (listMo32705t.size() > 0) {
                            f46055a.delete("downloadChunk", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                            for (C9876a c9876a : listMo32705t) {
                                c9876a.m47569a(downloadInfo.getId());
                                f46055a.insert("downloadChunk", null, c9876a.m47588vf());
                            }
                        }
                    }
                }
                if (sparseArray2 != null && sparseArray3 != null) {
                    int size2 = sparseArray2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        int id = sparseArray2.valueAt(i3).getId();
                        List<C9876a> listM33534vf = C7703w.m33534vf(mo32705t(id));
                        if (listM33534vf != null && listM33534vf.size() > 0) {
                            sparseArray3.put(id, listM33534vf);
                        }
                    }
                }
                f46055a.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t
    /* JADX INFO: renamed from: vf */
    public boolean mo49788vf(int i) {
        try {
            return mo32683a(i) != null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32683a(int i) {
        Cursor cursorRawQuery;
        m49782y();
        if (f46055a != null) {
            try {
                cursorRawQuery = f46055a.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "_id"), new String[]{Integer.toString(i)});
            } catch (Throwable th) {
                th = th;
                cursorRawQuery = null;
            }
            try {
                if (cursorRawQuery.moveToNext()) {
                    DownloadInfo downloadInfo = new DownloadInfo(cursorRawQuery);
                    C7703w.m33546vf(cursorRawQuery);
                    return downloadInfo;
                }
                C7703w.m33546vf(cursorRawQuery);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C8826qa.m41139vf(th);
                    C7703w.m33546vf(cursorRawQuery);
                } catch (Throwable th3) {
                    C7703w.m33546vf(cursorRawQuery);
                    throw th3;
                }
            }
        }
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32712vf(String str) {
        m49782y();
        ArrayList arrayList = new ArrayList();
        if (f46055a != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = f46055a.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "url"), new String[]{str});
                if (cursorRawQuery.moveToNext()) {
                    arrayList.add(new DownloadInfo(cursorRawQuery));
                }
                C7703w.m33546vf(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    C8826qa.m41139vf(th);
                    C7703w.m33546vf(cursorRawQuery);
                } catch (Throwable th2) {
                    C7703w.m33546vf(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<C9876a> mo32705t(int i) {
        ArrayList arrayList = new ArrayList();
        m49782y();
        if (f46055a != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = f46055a.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloadChunk", "_id"), new String[]{Integer.toString(i)});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(new C9876a(cursorRawQuery));
                }
                C7703w.m33546vf(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    C8826qa.m41139vf(th);
                    C7703w.m33546vf(cursorRawQuery);
                } catch (Throwable th2) {
                    C7703w.m33546vf(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public void mo32692dt(final int i) {
        m49782y();
        if (f46055a == null || this.f46056dt == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i.this.m49765vf(i, BinderC10191i.this.f46056dt.m49790a());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49765vf(int i, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                sQLiteStatement.bindLong(1, i);
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32717vf(final C9876a c9876a) {
        m49782y();
        if (f46055a == null || this.f46056dt == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i.this.m49767vf(c9876a, BinderC10191i.this.f46056dt.m49793vf());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32689a(C9876a c9876a) {
        mo32717vf(c9876a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49766vf(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                downloadInfo.bindValue(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49767vf(C9876a c9876a, SQLiteStatement sQLiteStatement) {
        if (c9876a == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                c9876a.m47592vf(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32715vf(final int i, final int i2, final long j) {
        m49782y();
        if (i == 0 || i2 < 0 || j < 0 || f46055a == null || this.f46056dt == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i.this.m49763vf(i, i2, j, BinderC10191i.this.f46056dt.m49792t());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32714vf(final int i, final int i2, final int i3, final long j) {
        m49782y();
        if (i == 0 || i2 < 0 || i3 < 0 || j < 0 || f46055a == null || this.f46056dt == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i.this.m49762vf(i, i2, i3, j, BinderC10191i.this.f46056dt.m49792t());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32713vf(final int i, final int i2, final int i3, final int i4) {
        m49782y();
        if (i == 0 || i3 < 0 || i4 == i2 || i4 < 0 || f46055a == null || this.f46056dt == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i.this.m49761vf(i, i2, i3, i4, BinderC10191i.this.f46056dt.m49792t());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49761vf(int i, int i2, int i3, int i4, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chunkIndex", Integer.valueOf(i4));
                f46055a.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49763vf(int i, int i2, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                f46055a.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49762vf(int i, int i2, int i3, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                f46055a.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49753a(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                downloadInfo.bindValue(sQLiteStatement);
                sQLiteStatement.bindLong(downloadInfo.getBindValueCount() + 1, downloadInfo.getId());
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32709vf(int i, int i2) {
        m49782y();
        if (f46055a == null) {
            return null;
        }
        int i3 = 10;
        while (f46055a.isDbLockedByCurrentThread() && i3 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            } catch (Throwable th2) {
                C8826qa.m41139vf(th2);
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("chunkCount", Integer.valueOf(i2));
        f46055a.update("downloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        return null;
    }

    /* JADX INFO: renamed from: t */
    private void m49760t(final DownloadInfo downloadInfo) {
        m49782y();
        if (f46055a == null || this.f46058t == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10191i binderC10191i = BinderC10191i.this;
                    binderC10191i.m49766vf(downloadInfo, binderC10191i.f46058t.m49793vf());
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32719vf(final DownloadInfo downloadInfo) {
        m49782y();
        if (downloadInfo == null || f46055a == null) {
            return false;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.10
            @Override // java.lang.Runnable
            public void run() {
                BinderC10191i.this.m49754dt(downloadInfo);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public synchronized void m49754dt(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        try {
            if (!mo49788vf(downloadInfo.getId())) {
                m49760t(downloadInfo);
                return;
            }
            C10192mj c10192mj = this.f46058t;
            if (c10192mj == null) {
                return;
            }
            try {
                m49753a(downloadInfo, c10192mj.m49792t());
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m49756fo() {
        try {
            if (f46055a == null || !f46055a.inTransaction()) {
                return;
            }
            f46055a.endTransaction();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32699i(int i) {
        C10192mj c10192mj;
        m49782y();
        if (f46055a != null && (c10192mj = this.f46058t) != null) {
            try {
                m49765vf(i, c10192mj.m49790a());
                return true;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return false;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: w */
    public boolean mo32721w(final int i) {
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.11
            @Override // java.lang.Runnable
            public void run() {
                BinderC10191i.this.mo32699i(i);
                BinderC10191i.this.mo32692dt(i);
                BinderC10191i.this.mo32700ju(i);
            }
        });
        return true;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public void mo32707t() {
        m49782y();
        if (f46055a == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.2
            @Override // java.lang.Runnable
            public void run() {
                BinderC10191i.this.m49783z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public synchronized void m49783z() {
        try {
            m49757g();
            f46055a.delete("downloader", null, null);
            f46055a.delete("downloadChunk", null, null);
            f46055a.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                C8826qa.m41139vf(th);
            } finally {
                m49756fo();
            }
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32711vf(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32710vf(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32684a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j));
        if (j > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32722y(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public DownloadInfo mo32704t(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public DownloadInfo mo32690dt(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t
    /* JADX INFO: renamed from: i */
    public DownloadInfo mo49784i(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-4));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: g */
    public DownloadInfo mo32695g(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: fo */
    public DownloadInfo mo32694fo(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        update(i, contentValues);
        return null;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public boolean mo32693dt() {
        return this.f46060w;
    }

    @Override // com.byazt.p692u.InterfaceC10193t, com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32687a(int i, List<C9876a> list) {
        try {
            mo32692dt(i);
            if (list != null) {
                for (C9876a c9876a : list) {
                    if (c9876a != null) {
                        mo32717vf(c9876a);
                        if (c9876a.m47597w()) {
                            Iterator<C9876a> it = c9876a.m47582mj().iterator();
                            while (it.hasNext()) {
                                mo32717vf(it.next());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ArrayList<C10386g> mo32697h(int i) {
        Map<Long, C10386g> mapMo32701l = mo32701l(i);
        if (mapMo32701l == null || mapMo32701l.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mapMo32701l.values());
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: l */
    public Map<Long, C10386g> mo32701l(int i) {
        Cursor cursorRawQuery;
        m49782y();
        if (f46055a != null) {
            try {
                cursorRawQuery = f46055a.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "segments", "_id"), new String[]{Integer.toString(i)});
            } catch (Throwable th) {
                th = th;
                cursorRawQuery = null;
            }
            try {
                if (cursorRawQuery.moveToNext()) {
                    int columnIndex = cursorRawQuery.getColumnIndex(ApiConstants.ApiField.INFO);
                    String string = columnIndex >= 0 ? cursorRawQuery.getString(columnIndex) : null;
                    HashMap map = new HashMap();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        C10386g c10386g = new C10386g(jSONArray.getJSONObject(i2));
                        map.put(Long.valueOf(c10386g.m50658t()), c10386g);
                    }
                    C7703w.m33546vf(cursorRawQuery);
                    return map;
                }
                C7703w.m33546vf(cursorRawQuery);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C8826qa.m41139vf(th);
                    C7703w.m33546vf(cursorRawQuery);
                } catch (Throwable th3) {
                    C7703w.m33546vf(cursorRawQuery);
                    throw th3;
                }
            }
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32718vf(int i, Map<Long, C10386g> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m49782y();
        if (f46055a == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Long l : map.keySet()) {
                l.longValue();
                jSONArray.put(map.get(l).m50665z());
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        SQLiteStatement sQLiteStatementM49791dt = this.f46057i.m49791dt();
        synchronized (sQLiteStatementM49791dt) {
            sQLiteStatementM49791dt.clearBindings();
            sQLiteStatementM49791dt.bindLong(1, i);
            sQLiteStatementM49791dt.bindString(2, jSONArray.toString());
            sQLiteStatementM49791dt.execute();
        }
        C8763vf.m40734a("SqlDownloadCache", "updateSegments cost=" + C7703w.m33504t(jCurrentTimeMillis));
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: ju */
    public void mo32700ju(int i) {
        m49782y();
        if (f46055a == null) {
            return;
        }
        try {
            m49765vf(i, this.f46057i.m49790a());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    private void update(final int i, final ContentValues contentValues) {
        m49782y();
        if (f46055a == null) {
            return;
        }
        C9018t.m42257t(new Runnable() { // from class: com.byazt.u.i.3
            @Override // java.lang.Runnable
            public void run() {
                BinderC10191i.this.m49764vf(i, contentValues);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49764vf(int i, ContentValues contentValues) {
        int i2 = 10;
        while (f46055a.isDbLockedByCurrentThread() && i2 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            } catch (Throwable th2) {
                C8826qa.m41139vf(th2);
                return;
            }
        }
        try {
            f46055a.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
        } catch (Throwable th3) {
            C8826qa.m41139vf(th3);
        }
    }

    @Override // com.byazt.p692u.InterfaceC10193t
    /* JADX INFO: renamed from: vf */
    public void mo49787vf(InterfaceC10189a interfaceC10189a) {
        this.f46059vf = interfaceC10189a;
    }

    /* JADX INFO: renamed from: vf */
    public void m49786vf(SparseArray<DownloadInfo> sparseArray, SparseArray<List<C9876a>> sparseArray2) {
        try {
            HashMap mapM33533vf = C7703w.m33533vf(sparseArray);
            HashMap mapM33533vf2 = C7703w.m33533vf(sparseArray2);
            InterfaceC10189a interfaceC10189a = this.f46059vf;
            if (interfaceC10189a != null) {
                interfaceC10189a.mo49749vf(mapM33533vf, mapM33533vf2);
            }
        } catch (Throwable unused) {
        }
    }
}
