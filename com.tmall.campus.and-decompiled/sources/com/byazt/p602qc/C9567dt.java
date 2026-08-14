package com.byazt.p602qc;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.orr.C9362t;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9241pw;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.qc.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1769, 71})
public class C9567dt {

    /* JADX INFO: renamed from: dt */
    public static C9567dt f42925dt;

    /* JADX INFO: renamed from: vf */
    public final Set<String> f42928vf = new HashSet(1);

    /* JADX INFO: renamed from: a */
    public final List<AbstractC9568i> f42926a = new ArrayList(1);

    /* JADX INFO: renamed from: t */
    public final List<WeakReference<AbstractC9568i>> f42927t = new ArrayList(1);

    /* JADX INFO: renamed from: vf */
    public static C9567dt m45878vf() {
        if (f42925dt == null) {
            f42925dt = new C9567dt();
        }
        return f42925dt;
    }

    private C9567dt() {
        m45875a();
    }

    /* JADX INFO: renamed from: a */
    private void m45875a() {
        PackageInfo packageInfo;
        String[] strArr;
        Context context = C8155a.getContext();
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(packageName, 4096)) != null && (strArr = packageInfo.requestedPermissions) != null && strArr.length != 0) {
                for (int i = 0; i < strArr.length; i++) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        this.f42928vf.add(strArr[i]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m45880vf(@NonNull String[] strArr, @Nullable AbstractC9568i abstractC9568i) {
        if (abstractC9568i != null) {
            abstractC9568i.m45888vf(strArr);
            this.f42926a.add(abstractC9568i);
            this.f42927t.add(new WeakReference<>(abstractC9568i));
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m45879vf(@Nullable AbstractC9568i abstractC9568i) {
        try {
            Iterator<WeakReference<AbstractC9568i>> it = this.f42927t.iterator();
            while (it.hasNext()) {
                WeakReference<AbstractC9568i> next = it.next();
                if (next.get() == abstractC9568i || next.get() == null) {
                    it.remove();
                }
            }
            Iterator<AbstractC9568i> it2 = this.f42926a.iterator();
            while (it2.hasNext()) {
                if (it2.next() == abstractC9568i) {
                    it2.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized boolean m45884vf(@Nullable Context context, @NonNull String str) {
        if (context != null) {
            return C9241pw.m43579i() ? C9362t.m44250vf(context, str) && (C9566a.m45874vf(context, str) == 0 || !this.f42928vf.contains(str)) : C9566a.m45874vf(context, str) == 0 || !this.f42928vf.contains(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m45882vf(@Nullable Activity activity, @NonNull String[] strArr, @Nullable AbstractC9568i abstractC9568i) {
        if (activity != null) {
            try {
                m45880vf(strArr, abstractC9568i);
                List<String> listM45877t = m45877t(activity, strArr, abstractC9568i);
                if (listM45877t.isEmpty()) {
                    m45879vf(abstractC9568i);
                } else {
                    C9566a.requestPermissions(activity, (String[]) listM45877t.toArray(new String[listM45877t.size()]), 1);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45876a(@NonNull Activity activity, @NonNull String[] strArr, @Nullable AbstractC9568i abstractC9568i) {
        boolean zM45890vf;
        for (String str : strArr) {
            if (abstractC9568i != null) {
                try {
                    if (!this.f42928vf.contains(str)) {
                        zM45890vf = abstractC9568i.m45890vf(str, EnumC9569t.NOT_FOUND);
                    } else if (C9566a.m45874vf(activity, str) != 0) {
                        zM45890vf = abstractC9568i.m45890vf(str, EnumC9569t.DENIED);
                    } else {
                        zM45890vf = abstractC9568i.m45890vf(str, EnumC9569t.GRANTED);
                    }
                    if (zM45890vf) {
                        break;
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
        m45879vf(abstractC9568i);
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    private List<String> m45877t(@NonNull Activity activity, @NonNull String[] strArr, @Nullable AbstractC9568i abstractC9568i) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (this.f42928vf.contains(str)) {
                if (!m45884vf(activity, str)) {
                    arrayList.add(str);
                } else if (abstractC9568i != null) {
                    abstractC9568i.m45890vf(str, EnumC9569t.GRANTED);
                }
            } else if (abstractC9568i != null) {
                abstractC9568i.m45890vf(str, EnumC9569t.NOT_FOUND);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m45883vf(@NonNull Activity activity, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (iArr[i] == -1 || (C9241pw.m43579i() && !C9362t.m44250vf(activity, str))) {
                    if (iArr[i] != -1) {
                        iArr[i] = -1;
                    }
                }
            }
            m45881vf(strArr, iArr);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45881vf(@NonNull String[] strArr, @NonNull int[] iArr) {
        int i;
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<AbstractC9568i>> it = this.f42927t.iterator();
            while (it.hasNext()) {
                AbstractC9568i abstractC9568i = it.next().get();
                while (i < length) {
                    i = (abstractC9568i == null || abstractC9568i.m45889vf(strArr[i], iArr[i])) ? 0 : i + 1;
                    it.remove();
                    break;
                }
            }
            Iterator<AbstractC9568i> it2 = this.f42926a.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
