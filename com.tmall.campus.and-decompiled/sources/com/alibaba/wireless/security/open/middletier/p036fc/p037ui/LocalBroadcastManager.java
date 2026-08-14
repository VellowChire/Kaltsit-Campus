package com.alibaba.wireless.security.open.middletier.p036fc.p037ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalBroadcastManager {

    /* JADX INFO: renamed from: f */
    private static final Object f4671f = new Object();

    /* JADX INFO: renamed from: g */
    private static LocalBroadcastManager f4672g;

    /* JADX INFO: renamed from: a */
    private final Context f4673a;

    /* JADX INFO: renamed from: b */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f4674b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final HashMap<String, ArrayList<ReceiverRecord>> f4675c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final ArrayList<BroadcastRecord> f4676d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private final Handler f4677e;

    public static class BroadcastRecord {

        /* JADX INFO: renamed from: a */
        final Intent f4679a;

        /* JADX INFO: renamed from: b */
        final ArrayList<ReceiverRecord> f4680b;

        public BroadcastRecord(Intent intent, ArrayList<ReceiverRecord> arrayList) {
            this.f4679a = intent;
            this.f4680b = arrayList;
        }
    }

    public static class ReceiverRecord {

        /* JADX INFO: renamed from: a */
        final IntentFilter f4681a;

        /* JADX INFO: renamed from: b */
        final BroadcastReceiver f4682b;

        /* JADX INFO: renamed from: c */
        boolean f4683c;

        public ReceiverRecord(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f4681a = intentFilter;
            this.f4682b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f4682b);
            sb.append(" filter=");
            sb.append(this.f4681a);
            sb.append(C3781i.f5608d);
            return sb.toString();
        }
    }

    private LocalBroadcastManager(Context context) {
        this.f4673a = context;
        this.f4677e = new Handler(context.getMainLooper()) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    LocalBroadcastManager.this.m2138a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2138a() {
        int size;
        BroadcastRecord[] broadcastRecordArr;
        while (true) {
            synchronized (this.f4674b) {
                try {
                    size = this.f4676d.size();
                    if (size <= 0) {
                        return;
                    }
                    broadcastRecordArr = new BroadcastRecord[size];
                    this.f4676d.toArray(broadcastRecordArr);
                    this.f4676d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                BroadcastRecord broadcastRecord = broadcastRecordArr[i];
                for (int i2 = 0; i2 < broadcastRecord.f4680b.size(); i2++) {
                    broadcastRecord.f4680b.get(i2).f4682b.onReceive(this.f4673a, broadcastRecord.f4679a);
                }
            }
        }
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (f4671f) {
            try {
                if (f4672g == null) {
                    f4672g = new LocalBroadcastManager(context.getApplicationContext());
                }
                localBroadcastManager = f4672g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return localBroadcastManager;
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f4674b) {
            try {
                ReceiverRecord receiverRecord = new ReceiverRecord(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.f4674b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f4674b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<ReceiverRecord> arrayList2 = this.f4675c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f4675c.put(action, arrayList2);
                    }
                    arrayList2.add(receiverRecord);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<ReceiverRecord> arrayList2;
        String str2;
        synchronized (this.f4674b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f4673a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<ReceiverRecord> arrayList3 = this.f4675c.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z) {
                        Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "Action list: " + arrayList3);
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        ReceiverRecord receiverRecord = arrayList3.get(i2);
                        if (z) {
                            Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "Matching against filter " + receiverRecord.f4681a);
                        }
                        if (receiverRecord.f4683c) {
                            if (z) {
                                Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "  Filter's target already added");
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
                            int iMatch = receiverRecord.f4681a.match(action, strResolveTypeIfNeeded, scheme, data, categories, com.bytedance.pangle.LocalBroadcastManager.TAG);
                            if (iMatch >= 0) {
                                if (z) {
                                    Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(receiverRecord);
                                receiverRecord.f4683c = true;
                                i2 = i + 1;
                                action = str;
                                arrayList3 = arrayList2;
                                strResolveTypeIfNeeded = str2;
                            } else if (z) {
                                Log.v(com.bytedance.pangle.LocalBroadcastManager.TAG, "  Filter did not match: " + (iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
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
                            ((ReceiverRecord) arrayList5.get(i3)).f4683c = false;
                        }
                        this.f4676d.add(new BroadcastRecord(intent, arrayList5));
                        if (!this.f4677e.hasMessages(1)) {
                            this.f4677e.sendEmptyMessage(1);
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

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            m2138a();
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f4674b) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f4674b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int i = 0; i < arrayListRemove.size(); i++) {
                    IntentFilter intentFilter = arrayListRemove.get(i);
                    for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                        String action = intentFilter.getAction(i2);
                        ArrayList<ReceiverRecord> arrayList = this.f4675c.get(action);
                        if (arrayList != null) {
                            int i3 = 0;
                            while (i3 < arrayList.size()) {
                                if (arrayList.get(i3).f4682b == broadcastReceiver) {
                                    arrayList.remove(i3);
                                    i3--;
                                }
                                i3++;
                            }
                            if (arrayList.size() <= 0) {
                                this.f4675c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
