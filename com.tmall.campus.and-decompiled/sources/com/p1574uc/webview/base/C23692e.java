package com.p1574uc.webview.base;

import android.os.StrictMode;
import android.text.TextUtils;
import com.p1574uc.webview.base.SdkGlobalSettings;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.uc.webview.base.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23692e implements SdkGlobalSettings.Interface {

    /* JADX INFO: renamed from: a */
    private final ReentrantReadWriteLock f74079a = new ReentrantReadWriteLock(false);

    /* JADX INFO: renamed from: b */
    private final BitSet f74080b = new BitSet(C23702k.f74109a.length);

    public C23692e() {
        if (EnvInfo.m81495o()) {
            m81555a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m81555a() {
        int[] iArr = KeyIdMap.f74048d;
        if (iArr.length <= 0) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            for (int i : iArr) {
                String strM81573a = C23695h.m81573a("gs-" + KeyIdMap.f74045a[i], (String) null);
                if (strM81573a != null) {
                    set(i, strM81573a);
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        } catch (Throwable unused) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final String get(int i) {
        try {
            this.f74079a.readLock().lock();
            return C23702k.f74109a[i];
        } finally {
            this.f74079a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean set(int i, String str) {
        try {
            this.f74079a.writeLock().lock();
            this.f74080b.set(i);
            String[] strArr = C23702k.f74109a;
            if (TextUtils.equals(str, strArr[i])) {
                this.f74079a.writeLock().unlock();
                return false;
            }
            strArr[i] = str;
            this.f74079a.writeLock().unlock();
            return true;
        } catch (Throwable th) {
            this.f74079a.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final boolean isAccessible(int i, String str) {
        try {
            this.f74079a.readLock().lock();
            return SdkGlobalSettings.isAccessible(str, C23702k.f74109a[i]);
        } finally {
            this.f74079a.readLock().unlock();
        }
    }

    @Override // com.uc.webview.base.SdkGlobalSettings.Interface
    public final Map<Integer, String> getModified() {
        try {
            this.f74079a.readLock().lock();
            if (!this.f74080b.isEmpty()) {
                HashMap map = new HashMap();
                for (int i = 0; i < this.f74080b.size(); i++) {
                    if (this.f74080b.get(i)) {
                        map.put(Integer.valueOf(i), C23702k.f74109a[i]);
                    }
                }
                return map;
            }
            this.f74079a.readLock().unlock();
            return null;
        } finally {
            this.f74079a.readLock().unlock();
        }
    }
}
