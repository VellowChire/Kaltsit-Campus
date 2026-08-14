package com.p1574uc.webview.base.timing;

import android.text.TextUtils;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public final class TraceEvent implements AutoCloseable {
    private static final boolean STAT = C23712a.f74156a;
    private static final boolean TRACE = C23712a.f74157b;
    private final int mKey;
    private final String mName;

    public static TraceEvent scoped(int i) {
        if (STAT) {
            return new TraceEvent(i, StartupTimingKeys.Helper.desc(i));
        }
        return null;
    }

    public static TraceEvent scoped(int i, boolean z) {
        if (STAT && z) {
            return scoped(i);
        }
        return null;
    }

    public static TraceEvent scoped(String str) {
        if (TRACE) {
            return new TraceEvent(-1, str);
        }
        return null;
    }

    public TraceEvent(int i, String str) {
        this.mKey = i;
        this.mName = str;
        if (TRACE) {
            doTrace(true);
        }
        if (STAT) {
            doStat(true);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (TRACE) {
            doTrace(false);
        }
        if (STAT) {
            doStat(false);
        }
    }

    private void doStat(boolean z) {
        if (STAT && -1 != this.mKey) {
            if (z) {
                C23712a.m81695b().markBegin(this.mKey);
            } else {
                C23712a.m81695b().markEnd(this.mKey);
            }
        }
    }

    private void doTrace(boolean z) {
        if (TRACE && !TextUtils.isEmpty(this.mName)) {
            if (z) {
                C23712a.m81694a(this.mName);
            } else {
                C23712a.m81690a();
            }
        }
    }
}
