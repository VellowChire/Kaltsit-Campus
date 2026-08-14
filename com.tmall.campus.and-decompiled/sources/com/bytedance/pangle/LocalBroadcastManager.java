package com.bytedance.pangle;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.receiver.PluginBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class LocalBroadcastManager {
    public static final boolean DEBUG = false;
    public static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    public static final String TAG = "LocalBroadcastManager";
    public static LocalBroadcastManager mInstance;
    public static final Object mLock = new Object();
    public final Context mAppContext;
    public final Handler mHandler;
    public final HashMap<PluginBroadcastReceiver, ArrayList<C11402a>> mReceivers = new HashMap<>();
    public final HashMap<String, ArrayList<C11402a>> mActions = new HashMap<>();
    public final ArrayList<C11403vf> mPendingBroadcasts = new ArrayList<>();

    /* JADX INFO: renamed from: com.bytedance.pangle.LocalBroadcastManager$a */
    @InterfaceC10114vf(m49241vf = {0, 94, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, 1538})
    public static final class C11402a {

        /* JADX INFO: renamed from: a */
        public final PluginBroadcastReceiver f51901a;

        /* JADX INFO: renamed from: dt */
        public boolean f51902dt;

        /* JADX INFO: renamed from: t */
        public boolean f51903t;

        /* JADX INFO: renamed from: vf */
        public final IntentFilter f51904vf;

        public C11402a(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
            this.f51904vf = intentFilter;
            this.f51901a = pluginBroadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f51901a);
            sb.append(" filter=");
            sb.append(this.f51904vf);
            if (this.f51902dt) {
                sb.append(" DEAD");
            }
            sb.append(C3781i.f5608d);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.pangle.LocalBroadcastManager$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, 721})
    public static final class C11403vf {

        /* JADX INFO: renamed from: a */
        public final ArrayList<C11402a> f51905a;

        /* JADX INFO: renamed from: vf */
        public final Intent f51906vf;

        public C11403vf(Intent intent, ArrayList<C11402a> arrayList) {
            this.f51906vf = intent;
            this.f51905a = arrayList;
        }
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (mLock) {
            try {
                if (mInstance == null) {
                    mInstance = new LocalBroadcastManager(context.getApplicationContext());
                }
                localBroadcastManager = mInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return localBroadcastManager;
    }

    private LocalBroadcastManager(Context context) {
        this.mAppContext = context;
        this.mHandler = new Handler(context.getMainLooper()) { // from class: com.bytedance.pangle.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    LocalBroadcastManager.this.executePendingBroadcasts();
                } else {
                    super.handleMessage(message);
                }
            }
        };
    }

    public void registerReceiver(PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.mReceivers) {
            try {
                C11402a c11402a = new C11402a(intentFilter, pluginBroadcastReceiver);
                ArrayList<C11402a> arrayList = this.mReceivers.get(pluginBroadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.mReceivers.put(pluginBroadcastReceiver, arrayList);
                }
                arrayList.add(c11402a);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<C11402a> arrayList2 = this.mActions.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.mActions.put(action, arrayList2);
                    }
                    arrayList2.add(c11402a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
        synchronized (this.mReceivers) {
            try {
                ArrayList<C11402a> arrayListRemove = this.mReceivers.remove(pluginBroadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    C11402a c11402a = arrayListRemove.get(size);
                    c11402a.f51902dt = true;
                    for (int i = 0; i < c11402a.f51904vf.countActions(); i++) {
                        String action = c11402a.f51904vf.getAction(i);
                        ArrayList<C11402a> arrayList = this.mActions.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                C11402a c11402a2 = arrayList.get(size2);
                                if (c11402a2.f51901a == pluginBroadcastReceiver) {
                                    c11402a2.f51902dt = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.mActions.remove(action);
                            }
                        }
                    }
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
        ArrayList<C11402a> arrayList2;
        String str2;
        String str3;
        synchronized (this.mReceivers) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    C7565w.m32363vf(TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<C11402a> arrayList3 = this.mActions.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z) {
                        C7565w.m32363vf(TAG, "Action list: ".concat(String.valueOf(arrayList3)));
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        C11402a c11402a = arrayList3.get(i2);
                        if (z) {
                            C7565w.m32363vf(TAG, "Matching against filter " + c11402a.f51904vf);
                        }
                        if (c11402a.f51903t) {
                            if (z) {
                                C7565w.m32363vf(TAG, "  Filter's target already added");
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
                            int iMatch = c11402a.f51904vf.match(action, strResolveTypeIfNeeded, scheme, data, categories, TAG);
                            if (iMatch >= 0) {
                                if (z) {
                                    C7565w.m32363vf(TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(c11402a);
                                c11402a.f51903t = true;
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
                                C7565w.m32363vf(TAG, "  Filter did not match: ".concat(str3));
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
                            ((C11402a) arrayList5.get(i3)).f51903t = false;
                        }
                        this.mPendingBroadcasts.add(new C11403vf(intent, arrayList5));
                        if (!this.mHandler.hasMessages(1)) {
                            this.mHandler.sendEmptyMessage(1);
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
            executePendingBroadcasts();
        }
    }

    public void executePendingBroadcasts() {
        int size;
        C11403vf[] c11403vfArr;
        while (true) {
            synchronized (this.mReceivers) {
                try {
                    size = this.mPendingBroadcasts.size();
                    if (size <= 0) {
                        return;
                    }
                    c11403vfArr = new C11403vf[size];
                    this.mPendingBroadcasts.toArray(c11403vfArr);
                    this.mPendingBroadcasts.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                C11403vf c11403vf = c11403vfArr[i];
                int size2 = c11403vf.f51905a.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C11402a c11402a = c11403vf.f51905a.get(i2);
                    if (!c11402a.f51902dt) {
                        c11402a.f51901a.onReceive(this.mAppContext, c11403vf.f51906vf);
                    }
                }
            }
        }
    }
}
