package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.bytedance.pangle.LocalBroadcastManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.l */
/* JADX INFO: loaded from: classes7.dex */
public class C23321l {

    /* JADX INFO: renamed from: a */
    private static final Object f72880a = new Object();

    /* JADX INFO: renamed from: b */
    private static C23321l f72881b;

    /* JADX INFO: renamed from: c */
    private final Context f72882c;

    /* JADX INFO: renamed from: g */
    private final Handler f72886g;

    /* JADX INFO: renamed from: d */
    private final HashMap<BroadcastReceiver, ArrayList<c>> f72883d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    private final HashMap<String, ArrayList<c>> f72884e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    private final ArrayList<b> f72885f = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private boolean f72887h = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.l$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C23321l.this.m80122a();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final Intent f72889a;

        /* JADX INFO: renamed from: b */
        final ArrayList<c> f72890b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f72889a = intent;
            this.f72890b = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.l$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        final IntentFilter f72891a;

        /* JADX INFO: renamed from: b */
        final BroadcastReceiver f72892b;

        /* JADX INFO: renamed from: c */
        boolean f72893c;

        /* JADX INFO: renamed from: d */
        boolean f72894d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f72891a = intentFilter;
            this.f72892b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f72892b);
            sb.append(" filter=");
            sb.append(this.f72891a);
            if (this.f72894d) {
                sb.append(" DEAD");
            }
            sb.append(C3781i.f5608d);
            return sb.toString();
        }
    }

    private C23321l(Context context) {
        this.f72882c = context;
        this.f72886g = new a(context.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public static C23321l m80121a(Context context) {
        C23321l c23321l;
        synchronized (f72880a) {
            try {
                if (f72881b == null) {
                    f72881b = new C23321l(context.getApplicationContext());
                }
                c23321l = f72881b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23321l;
    }

    /* JADX INFO: renamed from: a */
    public void m80122a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f72883d) {
                try {
                    size = this.f72885f.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f72885f.toArray(bVarArr);
                    this.f72885f.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                b bVar = bVarArr[i];
                int size2 = bVar.f72890b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c cVar = bVar.f72890b.get(i2);
                    if (!cVar.f72894d) {
                        cVar.f72892b.onReceive(this.f72882c, bVar.f72889a);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80123a(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f72883d) {
            try {
                this.f72887h = false;
                ArrayList<c> arrayListRemove = this.f72883d.remove(broadcastReceiver);
                if (arrayListRemove != null) {
                    for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                        c cVar = arrayListRemove.get(size);
                        cVar.f72894d = true;
                        for (int i = 0; i < cVar.f72891a.countActions(); i++) {
                            String action = cVar.f72891a.getAction(i);
                            ArrayList<c> arrayList = this.f72884e.get(action);
                            if (arrayList != null) {
                                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                    c cVar2 = arrayList.get(size2);
                                    if (cVar2.f72892b == broadcastReceiver) {
                                        cVar2.f72894d = true;
                                        arrayList.remove(size2);
                                    }
                                }
                                if (arrayList.size() <= 0) {
                                    this.f72884e.remove(action);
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
    public void m80124a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f72883d) {
            try {
                this.f72887h = true;
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f72883d.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f72883d.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<c> arrayList2 = this.f72884e.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f72884e.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m80125a(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<c> arrayList2;
        String str2;
        synchronized (this.f72883d) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f72882c.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    Log.v(LocalBroadcastManager.TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c> arrayList3 = this.f72884e.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z) {
                        Log.v(LocalBroadcastManager.TAG, "Action list: " + arrayList3);
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        c cVar = arrayList3.get(i2);
                        if (z) {
                            Log.v(LocalBroadcastManager.TAG, "Matching against filter " + cVar.f72891a);
                        }
                        if (cVar.f72893c) {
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
                            int iMatch = cVar.f72891a.match(action, strResolveTypeIfNeeded, scheme, data, categories, LocalBroadcastManager.TAG);
                            if (iMatch >= 0) {
                                if (z) {
                                    Log.v(LocalBroadcastManager.TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(cVar);
                                cVar.f72893c = true;
                                i2 = i + 1;
                                action = str;
                                arrayList3 = arrayList2;
                                strResolveTypeIfNeeded = str2;
                            } else if (z) {
                                Log.v(LocalBroadcastManager.TAG, "  Filter did not match: " + (iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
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
                            ((c) arrayList5.get(i3)).f72893c = false;
                        }
                        this.f72885f.add(new b(intent, arrayList5));
                        if (!this.f72886g.hasMessages(1)) {
                            this.f72886g.sendEmptyMessage(1);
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
    public void m80126b(Intent intent) {
        if (m80125a(intent)) {
            m80122a();
        }
    }
}
