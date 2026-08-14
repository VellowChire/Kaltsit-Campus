package com.anythink.core.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5060o {

    /* JADX INFO: renamed from: b */
    public static final String f16665b = "Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9PUEVORUQ=";

    /* JADX INFO: renamed from: c */
    public static final String f16666c = "Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9DTE9TRUQ=";

    /* JADX INFO: renamed from: d */
    public static final String f16667d = "Y29tLnhpYW9taS5tYXJrZXQuRElSRUNUX01BSUxfU1RBVFVT";

    /* JADX INFO: renamed from: e */
    public static final String f16668e = "Y29udGVudDovL2NvbS54aWFvbWkubWFya2V0LnByb3ZpZGVyLkRpcmVjdE1haWxQcm92aWRlcg==";

    /* JADX INFO: renamed from: f */
    private static final String f16669f = "code";

    /* JADX INFO: renamed from: g */
    private static final String f16670g = "packageName";

    /* JADX INFO: renamed from: j */
    private static volatile String f16671j;

    /* JADX INFO: renamed from: n */
    private static volatile C5060o f16672n;

    /* JADX INFO: renamed from: a */
    BroadcastReceiver f16673a;

    /* JADX INFO: renamed from: h */
    private CopyOnWriteArrayList<AbstractC4681w> f16674h = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f16675i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    private volatile Boolean f16676k;

    /* JADX INFO: renamed from: l */
    private AbstractC4681w f16677l;

    /* JADX INFO: renamed from: m */
    private Context f16678m;

    private C5060o() {
    }

    /* JADX INFO: renamed from: a */
    public static C5060o m13270a() {
        if (f16672n == null) {
            synchronized (C5060o.class) {
                try {
                    if (f16672n == null) {
                        f16672n = new C5060o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16672n;
    }

    /* JADX INFO: renamed from: b */
    private void m13274b(AbstractC4681w abstractC4681w) {
        if (this.f16676k == null || abstractC4681w == null || !this.f16676k.booleanValue()) {
            return;
        }
        this.f16677l = abstractC4681w;
        this.f16674h.add(abstractC4681w);
    }

    /* JADX INFO: renamed from: a */
    public final void m13279a(AbstractC4681w abstractC4681w) {
        if (this.f16676k == null || abstractC4681w == null || !this.f16676k.booleanValue()) {
            return;
        }
        this.f16677l = null;
        try {
            this.f16674h.remove(abstractC4681w);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private AbstractC4681w m13275d() {
        return this.f16677l;
    }

    /* JADX INFO: renamed from: a */
    public final void m13278a(Context context) {
        this.f16678m = context;
        if (this.f16675i.compareAndSet(false, true)) {
            try {
                this.f16676k = m13277f();
                if (this.f16676k == null || !this.f16676k.booleanValue() || this.f16678m == null) {
                    return;
                }
                this.f16673a = new AnonymousClass1();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(C5196j.m14472b(f16665b));
                intentFilter.addAction(C5196j.m14472b(f16666c));
                intentFilter.addAction(C5196j.m14472b(f16667d));
                this.f16678m.registerReceiver(this.f16673a, intentFilter);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m13276e() {
        if (this.f16676k == null || !this.f16676k.booleanValue() || this.f16678m == null) {
            return;
        }
        try {
            this.f16673a = new AnonymousClass1();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C5196j.m14472b(f16665b));
            intentFilter.addAction(C5196j.m14472b(f16666c));
            intentFilter.addAction(C5196j.m14472b(f16667d));
            this.f16678m.registerReceiver(this.f16673a, intentFilter);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.o$1, reason: invalid class name */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Bundle extras;
            AbstractC4681w abstractC4681w;
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || action.equals(C5196j.m14472b(C5060o.f16665b)) || action.equals(C5196j.m14472b(C5060o.f16666c)) || !action.equals(C5196j.m14472b(C5060o.f16667d)) || (extras = intent.getExtras()) == null) {
                return;
            }
            int i = extras.getInt("code", -1);
            String string = extras.getString("packageName", "");
            if (i == -1 || TextUtils.isEmpty(string)) {
                return;
            }
            if (C5060o.this.f16677l == null || !TextUtils.equals(C5060o.this.f16677l.m10525t(), string)) {
                if (C5060o.this.f16674h == null || C5060o.this.f16674h.size() <= 0) {
                    abstractC4681w = null;
                } else {
                    for (AbstractC4681w abstractC4681w2 : C5060o.this.f16674h) {
                        if (abstractC4681w2 != null && TextUtils.equals(abstractC4681w2.m10525t(), string)) {
                            abstractC4681w = abstractC4681w2;
                            break;
                        }
                    }
                    abstractC4681w = null;
                }
            } else {
                abstractC4681w = C5060o.this.f16677l;
            }
            if (abstractC4681w == null) {
                return;
            }
            if (i == 4) {
                C5060o.this.m13279a(abstractC4681w);
            }
            C5160f.m14155a(abstractC4681w.m10487f(), abstractC4681w.m10495i(), "", i, "", abstractC4681w.m10466M(), abstractC4681w.m10468N());
        }

        /* JADX INFO: renamed from: a */
        private AbstractC4681w m13281a(String str) {
            if (C5060o.this.f16677l == null || !TextUtils.equals(C5060o.this.f16677l.m10525t(), str)) {
                if (C5060o.this.f16674h == null || C5060o.this.f16674h.size() <= 0) {
                    return null;
                }
                for (AbstractC4681w abstractC4681w : C5060o.this.f16674h) {
                    if (abstractC4681w != null && TextUtils.equals(abstractC4681w.m10525t(), str)) {
                        return abstractC4681w;
                    }
                }
                return null;
            }
            return C5060o.this.f16677l;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13273b(Context context) {
        BroadcastReceiver broadcastReceiver = this.f16673a;
        if (broadcastReceiver == null || context == null) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (Throwable unused) {
        }
        this.f16677l = null;
        this.f16674h.clear();
        this.f16674h = null;
        this.f16673a = null;
        this.f16678m = null;
    }

    /* JADX INFO: renamed from: f */
    private static Boolean m13277f() {
        Cursor cursorQuery;
        Context contextM8317g = C4569s.m8182b().m8317g();
        Boolean boolValueOf = null;
        if (contextM8317g != null && contextM8317g.getContentResolver() != null) {
            try {
                cursorQuery = contextM8317g.getContentResolver().query(Uri.parse(C5196j.m14472b(f16668e)), null, null, null, null);
            } catch (Throwable unused) {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("support"));
                        if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null") && (string.equalsIgnoreCase("false") || string.equalsIgnoreCase("true"))) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        f16671j = cursorQuery.getString(cursorQuery.getColumnIndex("detailStyle"));
                    } catch (Exception unused3) {
                    }
                }
                try {
                    cursorQuery.close();
                } catch (Throwable unused4) {
                }
            }
        }
        return boolValueOf;
    }

    /* JADX INFO: renamed from: b */
    public static String m13271b() {
        try {
            return f16671j == null ? "" : String.format("[%s]", f16671j);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m13280c() {
        if (this.f16676k != null) {
            return this.f16676k.booleanValue() ? 1 : 0;
        }
        return -1;
    }
}
