package com.byazt.p353ep;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hel.C8116dt;
import com.byazt.p336dv.C7566a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pgv.C9471vf;
import com.byazt.wdj.C10418vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.ep.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 80})
public class C7674w implements C8116dt.vf {

    /* JADX INFO: renamed from: a */
    public static WeakReference<Context> f32717a;

    /* JADX INFO: renamed from: t */
    public static List<C8116dt.vf> f32718t;

    /* JADX INFO: renamed from: vf */
    public static volatile C7674w f32719vf;

    /* JADX INFO: renamed from: a */
    private boolean m33302a(Uri uri) {
        return true;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    static {
        List<C8116dt.vf> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        f32718t = listSynchronizedList;
        listSynchronizedList.add(new C7672t());
        f32718t.add(new C7566a());
        f32718t.add(new C10418vf());
        f32718t.add(new C7673vf(new C9471vf(Common.csjStr)));
        Iterator<C8116dt.vf> it = f32718t.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7674w m33303vf(Context context) {
        if (context != null) {
            f32717a = new WeakReference<>(context.getApplicationContext());
        }
        if (f32719vf == null) {
            synchronized (C7674w.class) {
                try {
                    if (f32719vf == null) {
                        f32719vf = new C7674w();
                    }
                } finally {
                }
            }
        }
        return f32719vf;
    }

    private C7674w() {
    }

    /* JADX INFO: renamed from: vf */
    private C8116dt.vf m33304vf(Uri uri) {
        if (uri == null || !m33302a(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C8116dt.vf vfVar : f32718t) {
            if (str.equals(vfVar.getTableName())) {
                return vfVar;
            }
        }
        return null;
    }

    private Context getContext() {
        WeakReference<Context> weakReference = f32717a;
        return (weakReference == null || weakReference.get() == null) ? C9390c.getContext() : f32717a.get();
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
        Iterator<C8116dt.vf> it = f32718t.iterator();
        while (it.hasNext()) {
            it.next().injectContext(context);
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            C8116dt.vf vfVarM33304vf = m33304vf(uri);
            if (vfVarM33304vf != null) {
                return vfVarM33304vf.query(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        try {
            C8116dt.vf vfVarM33304vf = m33304vf(uri);
            if (vfVarM33304vf != null) {
                return vfVarM33304vf.getType(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        try {
            C8116dt.vf vfVarM33304vf = m33304vf(uri);
            if (vfVarM33304vf != null) {
                return vfVarM33304vf.insert(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            C8116dt.vf vfVarM33304vf = m33304vf(uri);
            if (vfVarM33304vf != null) {
                return vfVarM33304vf.delete(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            C8116dt.vf vfVarM33304vf = m33304vf(uri);
            if (vfVarM33304vf != null) {
                return vfVarM33304vf.update(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
