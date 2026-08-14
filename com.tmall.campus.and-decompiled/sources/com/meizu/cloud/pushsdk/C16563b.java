package com.meizu.cloud.pushsdk;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.InterfaceC16690c;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.p1204a.C16659b;
import com.meizu.cloud.pushsdk.handler.p1204a.C16662c;
import com.meizu.cloud.pushsdk.handler.p1204a.C16671d;
import com.meizu.cloud.pushsdk.handler.p1204a.C16678e;
import com.meizu.cloud.pushsdk.handler.p1204a.C16685f;
import com.meizu.cloud.pushsdk.handler.p1204a.p1205a.C16658a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1206b.C16660a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16672a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16673b;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16674c;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16675d;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16676e;
import com.meizu.cloud.pushsdk.handler.p1204a.p1208d.C16677f;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16679a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16680b;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16681c;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16682d;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16683e;
import com.meizu.cloud.pushsdk.handler.p1204a.p1209e.C16684f;
import com.meizu.cloud.pushsdk.handler.p1204a.p1210f.C16686a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1210f.C16687b;
import com.meizu.cloud.pushsdk.handler.p1204a.p1210f.C16688c;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16563b {

    /* JADX INFO: renamed from: c */
    public static volatile C16563b f61522c;

    /* JADX INFO: renamed from: a */
    public Context f61523a;

    /* JADX INFO: renamed from: b */
    public final SparseArray<InterfaceC16690c> f61524b;

    /* JADX INFO: renamed from: d */
    public Map<String, AbstractC16656a> f61525d;

    /* JADX INFO: renamed from: e */
    public C16686a f61526e;

    /* JADX INFO: renamed from: f */
    public C16658a f61527f;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b$a */
    public class a extends AbstractC16656a {
        public a() {
        }

        @Override // com.meizu.cloud.pushsdk.handler.AbstractC16656a
        /* JADX INFO: renamed from: a */
        public void mo72309a(Context context, Intent intent) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72309a(context, intent);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72310a(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72310a(context, mzPushMessage);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72311a(Context context, PushSwitchStatus pushSwitchStatus) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72311a(context, pushSwitchStatus);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72312a(Context context, RegisterStatus registerStatus) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72312a(context, registerStatus);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72313a(Context context, SubAliasStatus subAliasStatus) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72313a(context, subAliasStatus);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72314a(Context context, SubTagsStatus subTagsStatus) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72314a(context, subTagsStatus);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72315a(Context context, UnRegisterStatus unRegisterStatus) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72315a(context, unRegisterStatus);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72316a(Context context, String str) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72316a(context, str);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72317a(Context context, String str, String str2) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72317a(context, str, str2);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72318a(Context context, boolean z) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72318a(context, z);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: a */
        public void mo72319a(PushNotificationBuilder pushNotificationBuilder) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72319a(pushNotificationBuilder);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: b */
        public void mo72320b(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72320b(context, mzPushMessage);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: b */
        public void mo72321b(Context context, String str) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72321b(context, str);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: c */
        public void mo72322c(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72322c(context, mzPushMessage);
                }
            }
        }

        @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
        /* JADX INFO: renamed from: c */
        public void mo72323c(Context context, String str) {
            Iterator it = C16563b.this.f61525d.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC16656a abstractC16656a = (AbstractC16656a) ((Map.Entry) it.next()).getValue();
                if (abstractC16656a != null) {
                    abstractC16656a.mo72323c(context, str);
                }
            }
        }
    }

    public C16563b(Context context) {
        this(context, null);
    }

    public C16563b(Context context, List<InterfaceC16690c> list) {
        this(context, list, null);
    }

    public C16563b(Context context, List<InterfaceC16690c> list, AbstractC16656a abstractC16656a) {
        this.f61524b = new SparseArray<>();
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        this.f61523a = context.getApplicationContext();
        this.f61525d = new HashMap();
        a aVar = new a();
        if (PushConstants.PUSH_PACKAGE_NAME.equalsIgnoreCase(context.getPackageName())) {
            this.f61526e = new C16686a(context);
            if (MinSdkChecker.isSupportNotificationSort()) {
                this.f61527f = new C16658a(context);
            }
        }
        if (list != null) {
            m72377a(list);
            return;
        }
        m72375a(new C16662c(context, aVar));
        m72375a(new C16659b(context, aVar));
        m72375a(new C16678e(context, aVar));
        m72375a(new C16673b(context, aVar));
        m72375a(new C16671d(context, aVar));
        m72375a(new C16685f(context, aVar));
        m72375a(new C16675d(context, aVar));
        m72375a(new C16679a(context, aVar));
        m72375a(new C16681c(context, aVar));
        m72375a(new C16684f(context, aVar));
        m72375a(new C16682d(context, aVar));
        m72375a(new C16683e(context, aVar));
        m72375a(new C16688c(context, aVar));
        m72375a(new C16680b(context, aVar));
        m72375a(new C16676e(context, aVar));
        m72375a(new C16660a(context, aVar));
        m72375a(new C16672a(context, aVar));
        m72375a(new C16677f(context, aVar));
        m72375a(new C16687b(context, aVar));
        m72375a(new C16674c(context, aVar));
    }

    /* JADX INFO: renamed from: a */
    public static C16563b m72373a(Context context) {
        if (f61522c == null) {
            synchronized (C16563b.class) {
                try {
                    if (f61522c == null) {
                        DebugLogger.m72307i("PushMessageProxy", "PushMessageProxy init");
                        f61522c = new C16563b(context);
                    }
                } finally {
                }
            }
        }
        return f61522c;
    }

    /* JADX INFO: renamed from: a */
    public C16563b m72375a(InterfaceC16690c interfaceC16690c) {
        this.f61524b.put(interfaceC16690c.mo72983a(), interfaceC16690c);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C16563b m72376a(String str, AbstractC16656a abstractC16656a) {
        this.f61525d.put(str, abstractC16656a);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C16563b m72377a(List<InterfaceC16690c> list) {
        if (list == null) {
            throw new IllegalArgumentException("messageManagerList must not be null.");
        }
        Iterator<InterfaceC16690c> it = list.iterator();
        while (it.hasNext()) {
            m72375a(it.next());
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m72378a(Intent intent) {
        DebugLogger.m72305e("PushMessageProxy", "is onMainThread " + m72379a());
        try {
            DebugLogger.m72307i("PushMessageProxy", "receive action " + intent.getAction() + " method " + intent.getStringExtra("method"));
            for (int i = 0; i < this.f61524b.size() && !this.f61524b.valueAt(i).mo72956b(intent); i++) {
            }
        } catch (Exception e) {
            DebugLogger.m72305e("PushMessageProxy", "processMessage error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m72379a() {
        return Thread.currentThread() == this.f61523a.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: b */
    public C16686a m72380b() {
        return this.f61526e;
    }

    /* JADX INFO: renamed from: c */
    public C16658a m72381c() {
        return this.f61527f;
    }
}
