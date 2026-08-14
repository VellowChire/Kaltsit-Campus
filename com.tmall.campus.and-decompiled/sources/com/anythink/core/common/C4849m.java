package com.anythink.core.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.bytedance.pangle.LocalBroadcastManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.anythink.core.common.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4849m {

    /* JADX INFO: renamed from: a */
    static final int f14840a = 1;

    /* JADX INFO: renamed from: b */
    private static final String f14841b = "InnerBroadcastManager";

    /* JADX INFO: renamed from: c */
    private static final boolean f14842c = false;

    /* JADX INFO: renamed from: i */
    private static final Object f14843i = new Object();

    /* JADX INFO: renamed from: j */
    private static C4849m f14844j;

    /* JADX INFO: renamed from: d */
    private final Context f14845d;

    /* JADX INFO: renamed from: e */
    private final HashMap<BroadcastReceiver, ArrayList<b>> f14846e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    private final HashMap<String, ArrayList<b>> f14847f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    private final ArrayList<a> f14848g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private final Handler f14849h;

    /* JADX INFO: renamed from: a */
    private static C4849m m11541a(Context context) {
        C4849m c4849m;
        synchronized (f14843i) {
            try {
                if (f14844j == null) {
                    f14844j = new C4849m(context.getApplicationContext());
                }
                c4849m = f14844j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4849m;
    }

    private C4849m(Context context) {
        this.f14845d = context;
        this.f14849h = new Handler(context.getMainLooper()) { // from class: com.anythink.core.common.m.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    C4849m.this.m11546a();
                } else {
                    super.handleMessage(message);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private void m11543a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f14846e) {
            try {
                b bVar = new b(intentFilter, broadcastReceiver);
                ArrayList<b> arrayList = this.f14846e.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f14846e.put(broadcastReceiver, arrayList);
                }
                arrayList.add(bVar);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<b> arrayList2 = this.f14847f.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f14847f.put(action, arrayList2);
                    }
                    arrayList2.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11542a(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f14846e) {
            try {
                ArrayList<b> arrayListRemove = this.f14846e.remove(broadcastReceiver);
                if (arrayListRemove != null) {
                    for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                        b bVar = arrayListRemove.get(size);
                        bVar.f14856d = true;
                        for (int i = 0; i < bVar.f14853a.countActions(); i++) {
                            String action = bVar.f14853a.getAction(i);
                            ArrayList<b> arrayList = this.f14847f.get(action);
                            if (arrayList != null) {
                                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                    b bVar2 = arrayList.get(size2);
                                    if (bVar2.f14854b == broadcastReceiver) {
                                        bVar2.f14856d = true;
                                        arrayList.remove(size2);
                                    }
                                }
                                if (arrayList.size() <= 0) {
                                    this.f14847f.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m11544a(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<b> arrayList2;
        String str2;
        String str3;
        synchronized (this.f14846e) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f14845d.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    Log.v(LocalBroadcastManager.TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<b> arrayList3 = this.f14847f.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z) {
                        Log.v(LocalBroadcastManager.TAG, "Action list: ".concat(String.valueOf(arrayList3)));
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        b bVar = arrayList3.get(i2);
                        if (z) {
                            Log.v(LocalBroadcastManager.TAG, "Matching against filter " + bVar.f14853a);
                        }
                        if (bVar.f14855c) {
                            if (z) {
                                Log.v(LocalBroadcastManager.TAG, "  Filter's target already added");
                            }
                            i = i2;
                            arrayList2 = arrayList3;
                            str = action;
                            str2 = strResolveTypeIfNeeded;
                            arrayList = arrayList4;
                        } else {
                            i = i2;
                            str = action;
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            str2 = strResolveTypeIfNeeded;
                            int iMatch = bVar.f14853a.match(action, strResolveTypeIfNeeded, scheme, data, categories, LocalBroadcastManager.TAG);
                            if (iMatch >= 0) {
                                if (z) {
                                    Log.v(LocalBroadcastManager.TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(bVar);
                                bVar.f14855c = true;
                                i2 = i + 1;
                                action = str;
                                arrayList3 = arrayList2;
                                strResolveTypeIfNeeded = str2;
                            } else if (z) {
                                if (iMatch == -4) {
                                    str3 = "category";
                                } else if (iMatch == -3) {
                                    str3 = "action";
                                } else if (iMatch == -2) {
                                    str3 = "data";
                                } else if (iMatch == -1) {
                                    str3 = "type";
                                } else {
                                    str3 = "unknown reason";
                                }
                                Log.v(LocalBroadcastManager.TAG, "  Filter did not match: ".concat(str3));
                            }
                        }
                        arrayList4 = arrayList;
                        i2 = i + 1;
                        action = str;
                        arrayList3 = arrayList2;
                        strResolveTypeIfNeeded = str2;
                    }
                    ArrayList arrayList5 = arrayList4;
                    if (arrayList5 != null) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            ((b) arrayList5.get(i3)).f14855c = false;
                        }
                        this.f14848g.add(new a(intent, arrayList5));
                        if (!this.f14849h.hasMessages(1)) {
                            this.f14849h.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11545b(Intent intent) {
        if (m11544a(intent)) {
            m11546a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11546a() {
        int size;
        a[] aVarArr;
        while (true) {
            synchronized (this.f14846e) {
                try {
                    size = this.f14848g.size();
                    if (size <= 0) {
                        return;
                    }
                    aVarArr = new a[size];
                    this.f14848g.toArray(aVarArr);
                    this.f14848g.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                a aVar = aVarArr[i];
                int size2 = aVar.f14852b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    b bVar = aVar.f14852b.get(i2);
                    if (!bVar.f14856d) {
                        bVar.f14854b.onReceive(this.f14845d, aVar.f14851a);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final Intent f14851a;

        /* JADX INFO: renamed from: b */
        final ArrayList<b> f14852b;

        public a(Intent intent, ArrayList<b> arrayList) {
            this.f14851a = intent;
            this.f14852b = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final IntentFilter f14853a;

        /* JADX INFO: renamed from: b */
        final BroadcastReceiver f14854b;

        /* JADX INFO: renamed from: c */
        boolean f14855c;

        /* JADX INFO: renamed from: d */
        boolean f14856d;

        public b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f14853a = intentFilter;
            this.f14854b = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f14854b);
            sb.append(" filter=");
            sb.append(this.f14853a);
            if (this.f14856d) {
                sb.append(" DEAD");
            }
            sb.append(C3781i.f5608d);
            return sb.toString();
        }
    }
}
