package com.beizi.fusion;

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

/* JADX INFO: renamed from: com.beizi.fusion.ih */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6284ih {

    /* JADX INFO: renamed from: f */
    private static final Object f24583f = new Object();

    /* JADX INFO: renamed from: g */
    private static C6284ih f24584g;

    /* JADX INFO: renamed from: a */
    private final Context f24585a;

    /* JADX INFO: renamed from: b */
    private final HashMap f24586b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f24587c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final ArrayList f24588d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Handler f24589e;

    /* JADX INFO: renamed from: com.beizi.fusion.ih$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C6284ih.this.m22102a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ih$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final Intent f24591a;

        /* JADX INFO: renamed from: b */
        final ArrayList f24592b;

        public b(Intent intent, ArrayList arrayList) {
            this.f24591a = intent;
            this.f24592b = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ih$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        final IntentFilter f24593a;

        /* JADX INFO: renamed from: b */
        final BroadcastReceiver f24594b;

        /* JADX INFO: renamed from: c */
        boolean f24595c;

        /* JADX INFO: renamed from: d */
        boolean f24596d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f24593a = intentFilter;
            this.f24594b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f24594b);
            sb.append(" filter=");
            sb.append(this.f24593a);
            if (this.f24596d) {
                sb.append(" DEAD");
            }
            sb.append(C3781i.f5608d);
            return sb.toString();
        }
    }

    private C6284ih(Context context) {
        this.f24585a = context;
        this.f24589e = new a(context.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public static C6284ih m22101a(Context context) {
        C6284ih c6284ih;
        synchronized (f24583f) {
            try {
                if (f24584g == null) {
                    f24584g = new C6284ih(context.getApplicationContext());
                }
                c6284ih = f24584g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6284ih;
    }

    /* JADX INFO: renamed from: a */
    public void m22105a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f24586b) {
            try {
                try {
                    c cVar = new c(intentFilter, broadcastReceiver);
                    ArrayList arrayList = (ArrayList) this.f24586b.get(broadcastReceiver);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        this.f24586b.put(broadcastReceiver, arrayList);
                    }
                    arrayList.add(cVar);
                    for (int i = 0; i < intentFilter.countActions(); i++) {
                        String action = intentFilter.getAction(i);
                        ArrayList arrayList2 = (ArrayList) this.f24587c.get(action);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(1);
                            this.f24587c.put(action, arrayList2);
                        }
                        arrayList2.add(cVar);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22104a(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f24586b) {
            try {
                ArrayList arrayList = (ArrayList) this.f24586b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f24596d = true;
                    for (int i = 0; i < cVar.f24593a.countActions(); i++) {
                        String action = cVar.f24593a.getAction(i);
                        ArrayList arrayList2 = (ArrayList) this.f24587c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f24594b == broadcastReceiver) {
                                    cVar2.f24596d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f24587c.remove(action);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22106a(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        String str3;
        synchronized (this.f24586b) {
            try {
                try {
                    String action = intent.getAction();
                    String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f24585a.getContentResolver());
                    Uri data = intent.getData();
                    String scheme = intent.getScheme();
                    Set<String> categories = intent.getCategories();
                    boolean z = (intent.getFlags() & 8) != 0;
                    if (z) {
                        Log.v(LocalBroadcastManager.TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                    }
                    ArrayList arrayList3 = (ArrayList) this.f24587c.get(intent.getAction());
                    if (arrayList3 != null) {
                        if (z) {
                            Log.v(LocalBroadcastManager.TAG, "Action list: " + arrayList3);
                        }
                        ArrayList arrayList4 = null;
                        int i2 = 0;
                        while (i2 < arrayList3.size()) {
                            c cVar = (c) arrayList3.get(i2);
                            if (z) {
                                Log.v(LocalBroadcastManager.TAG, "Matching against filter " + cVar.f24593a);
                            }
                            if (cVar.f24595c) {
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
                                int iMatch = cVar.f24593a.match(action, strResolveTypeIfNeeded, scheme, data, categories, LocalBroadcastManager.TAG);
                                if (iMatch >= 0) {
                                    if (z) {
                                        Log.v(LocalBroadcastManager.TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                    }
                                    arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                    arrayList4.add(cVar);
                                    cVar.f24595c = true;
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
                                    } else if (iMatch != -1) {
                                        str3 = "unknown reason";
                                    } else {
                                        str3 = "type";
                                    }
                                    Log.v(LocalBroadcastManager.TAG, "  Filter did not match: " + str3);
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
                                ((c) arrayList5.get(i3)).f24595c = false;
                            }
                            this.f24588d.add(new b(intent, arrayList5));
                            if (!this.f24589e.hasMessages(1)) {
                                this.f24589e.sendEmptyMessage(1);
                            }
                            return true;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22102a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f24586b) {
                try {
                    size = this.f24588d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f24588d.toArray(bVarArr);
                    this.f24588d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                b bVar = bVarArr[i];
                int size2 = bVar.f24592b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c cVar = (c) bVar.f24592b.get(i2);
                    if (!cVar.f24596d) {
                        cVar.f24594b.onReceive(this.f24585a, bVar.f24591a);
                    }
                }
            }
        }
    }
}
