package com.byazt.p659sp;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemProperties;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.embed_dr.OaidVivoImpl;

/* JADX INFO: renamed from: com.byazt.sp.ot */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 5})
public final class C9974ot implements InterfaceC9962cz {

    /* JADX INFO: renamed from: vf */
    public static final AbstractC9959a<Boolean> f44863vf = new AbstractC9959a<Boolean>() { // from class: com.byazt.sp.ot.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean mo48095vf(Object... objArr) {
            return Boolean.valueOf("1".equals(C9974ot.m48132a(C3756c.f5447c, "0")));
        }
    };

    public C9974ot(Context context) {
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48134vf() {
        return f44863vf.m48094a(new Object[0]).booleanValue();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        return m48134vf();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
        vfVar.f44846a = query(context, 0, null);
        return vfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m48132a(String str, String str2) {
        try {
            return SystemProperties.get(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Nullable
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String query(@NonNull Context context, @OaidVivoImpl.Type int i, String str) throws Throwable {
        Uri uri;
        Uri uri2;
        String string = null;
        string = null;
        string = null;
        string = null;
        ?? r0 = 0;
        try {
            if (i == 0) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
            } else if (i == 1) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_".concat(String.valueOf(str)));
            } else {
                if (i != 2) {
                    uri2 = null;
                    if (uri2 != null) {
                        try {
                            context = context.getContentResolver().query(uri2, null, null, null, null);
                        } catch (Exception e) {
                            e = e;
                            context = 0;
                        } catch (Throwable th) {
                            th = th;
                            C9552ju.m45811vf((Cursor) r0);
                            throw th;
                        }
                        if (context != 0) {
                            try {
                                boolean zMoveToNext = context.moveToNext();
                                context = context;
                                if (zMoveToNext) {
                                    string = context.getString(context.getColumnIndex("value"));
                                    context = context;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                C9549fo.m45788vf(e);
                                context = context;
                            }
                        }
                        C9552ju.m45811vf((Cursor) context);
                    }
                    return string;
                }
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_".concat(String.valueOf(str)));
            }
            if (uri2 != null) {
            }
            return string;
        } catch (Throwable th2) {
            th = th2;
            r0 = context;
        }
        uri2 = uri;
    }
}
