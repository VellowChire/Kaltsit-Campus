package com.byazt.orr;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11137pw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.orr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1096, 73})
public class C9361i {

    /* JADX INFO: renamed from: i */
    public static volatile C9361i f41514i = null;

    /* JADX INFO: renamed from: vf */
    public static final String f41515vf = "i";

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArraySet<String> f41516a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: t */
    public final List<WeakReference<AbstractC9364w>> f41518t = new ArrayList(1);

    /* JADX INFO: renamed from: dt */
    public final List<AbstractC9364w> f41517dt = new ArrayList(1);

    /* JADX INFO: renamed from: vf */
    public static C9361i m44241vf() {
        if (f41514i == null) {
            synchronized (C9361i.class) {
                try {
                    if (f41514i == null) {
                        f41514i = new C9361i();
                    }
                } finally {
                }
            }
        }
        return f41514i;
    }

    private C9361i() {
        m44237a();
    }

    /* JADX INFO: renamed from: a */
    private void m44237a() {
        m44240t();
    }

    /* JADX INFO: renamed from: t */
    private void m44240t() {
        PackageInfo packageInfo;
        String[] strArr;
        Context context = C9390c.getContext();
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.f41516a.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m44243vf(String[] strArr, AbstractC9364w abstractC9364w) {
        if (abstractC9364w == null) {
            return;
        }
        abstractC9364w.m44257vf(strArr);
        this.f41517dt.add(abstractC9364w);
        this.f41518t.add(new WeakReference<>(abstractC9364w));
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m44242vf(AbstractC9364w abstractC9364w) {
        try {
            Iterator<WeakReference<AbstractC9364w>> it = this.f41518t.iterator();
            while (it.hasNext()) {
                WeakReference<AbstractC9364w> next = it.next();
                if (next.get() == abstractC9364w || next.get() == null) {
                    it.remove();
                }
            }
            Iterator<AbstractC9364w> it2 = this.f41517dt.iterator();
            while (it2.hasNext()) {
                if (it2.next() == abstractC9364w) {
                    it2.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44248vf(Context context, String str) {
        if (context == null) {
            return false;
        }
        return C11137pw.m54590c() ? C9362t.m44250vf(context, str) && C9359a.m44236vf(context, str) == 0 : C9359a.m44236vf(context, str) == 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44245a(Context context, String str) {
        if (context == null) {
            return false;
        }
        return C11137pw.m54590c() ? C9362t.m44250vf(context, str) && C9359a.m44236vf(context, str) == 0 : C9359a.m44236vf(context, str) == 0;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m44246vf(Activity activity, String[] strArr, AbstractC9364w abstractC9364w) {
        if (activity == null) {
            return;
        }
        try {
            m44243vf(strArr, abstractC9364w);
            List<String> listM44239t = m44239t(activity, strArr, abstractC9364w);
            if (listM44239t.isEmpty()) {
                m44242vf(abstractC9364w);
            } else {
                C9359a.requestPermissions(activity, (String[]) listM44239t.toArray(new String[listM44239t.size()]), 1);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44238a(Activity activity, String[] strArr, AbstractC9364w abstractC9364w) {
        boolean zM44259vf;
        for (String str : strArr) {
            if (abstractC9364w != null) {
                try {
                    if (!this.f41516a.contains(str)) {
                        zM44259vf = abstractC9364w.m44259vf(str, EnumC9360dt.NOT_FOUND);
                    } else if (C9359a.m44236vf(activity, str) != 0) {
                        zM44259vf = abstractC9364w.m44259vf(str, EnumC9360dt.DENIED);
                    } else {
                        zM44259vf = abstractC9364w.m44259vf(str, EnumC9360dt.GRANTED);
                    }
                    if (zM44259vf) {
                        break;
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        m44242vf(abstractC9364w);
    }

    /* JADX INFO: renamed from: t */
    private List<String> m44239t(Activity activity, String[] strArr, AbstractC9364w abstractC9364w) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.f41516a.contains(str)) {
                if (!m44248vf(activity, str)) {
                    arrayList.add(str);
                } else if (abstractC9364w != null) {
                    abstractC9364w.m44259vf(str, EnumC9360dt.GRANTED);
                }
            } else if (abstractC9364w != null) {
                abstractC9364w.m44259vf(str, EnumC9360dt.NOT_FOUND);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m44247vf(Activity activity, String[] strArr, int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (iArr[i] == -1 || (C11137pw.m54590c() && !C9362t.m44250vf(activity, str))) {
                    if (iArr[i] != -1) {
                        iArr[i] = -1;
                    }
                }
            }
            m44244vf(strArr, iArr, (String[]) null);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44244vf(String[] strArr, int[] iArr, String[] strArr2) {
        int i;
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<AbstractC9364w>> it = this.f41518t.iterator();
            while (it.hasNext()) {
                AbstractC9364w abstractC9364w = it.next().get();
                while (i < length) {
                    i = (abstractC9364w == null || abstractC9364w.m44258vf(strArr[i], iArr[i])) ? 0 : i + 1;
                    it.remove();
                    break;
                }
            }
            Iterator<AbstractC9364w> it2 = this.f41517dt.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
