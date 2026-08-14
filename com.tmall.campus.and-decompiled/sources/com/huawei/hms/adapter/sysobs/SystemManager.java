package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SystemManager {

    /* JADX INFO: renamed from: a */
    public static SystemManager f52926a = new SystemManager();

    /* JADX INFO: renamed from: b */
    public static final Object f52927b = new Object();

    /* JADX INFO: renamed from: c */
    public static SystemNotifier f52928c = new C12482a();

    public static SystemManager getInstance() {
        return f52926a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f52928c;
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f52928c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i) {
        f52928c.notifyObservers(i);
    }

    /* JADX INFO: renamed from: com.huawei.hms.adapter.sysobs.SystemManager$a */
    public static class C12482a implements SystemNotifier {

        /* JADX INFO: renamed from: a */
        public final List<SystemObserver> f52929a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f52927b) {
                try {
                    Iterator<SystemObserver> it = this.f52929a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onSolutionResult(intent, str)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f52929a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f52927b) {
                this.f52929a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f52927b) {
                this.f52929a.remove(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i) {
            synchronized (SystemManager.f52927b) {
                try {
                    Iterator<SystemObserver> it = this.f52929a.iterator();
                    while (it.hasNext()) {
                        if (it.next().onUpdateResult(i)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
