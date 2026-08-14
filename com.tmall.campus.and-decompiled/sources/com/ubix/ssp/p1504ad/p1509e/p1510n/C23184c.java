package com.ubix.ssp.p1504ad.p1509e.p1510n;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23188a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23184c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static C23184c f72223a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<Integer, InterfaceC23186e> f72224b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<Integer, ArrayList<Integer>> f72225c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private a f72226d = new a(this);

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.c$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        ConcurrentHashMap<Integer, ArrayList<Integer>> f72227a;

        /* JADX INFO: renamed from: b */
        ConcurrentHashMap<Integer, InterfaceC23186e> f72228b;

        public a(C23184c c23184c) {
            super(Looper.getMainLooper());
            this.f72228b = c23184c.f72224b;
            this.f72227a = c23184c.f72225c;
        }

        /* JADX INFO: renamed from: a */
        private void m79278a(Context context, C23188a c23188a) {
            if (c23188a == null || c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                return;
            }
            C23187f.m79297b(context, c23188a);
        }

        /* JADX INFO: renamed from: a */
        private void m79279a(C23188a c23188a) {
            try {
                if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                    return;
                }
                C23187f.m79291a(c23188a.m79302c().f72256b, c23188a.m79303d());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m79280a(C23188a c23188a, String str) {
            try {
                if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                    return;
                }
                C23187f.m79293a(c23188a.m79302c().f72256b, str, c23188a.m79303d());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m79281a(String str, int i, int i2) {
            m79284a(str, i, i2, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m79282a(String str, int i, int i2, int i3, AdError adError, String str2) {
            InterfaceC23186e interfaceC23186e = this.f72228b.get(Integer.valueOf(i));
            C23329t.m80222e("action=" + str + ";" + i + ";" + i2 + ";" + interfaceC23186e);
            if (str.equals("ACTION_LOADING")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78781c(i, i3);
                }
            } else if (str.equals("ACTION_COMPLETE")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78779a(i, str2);
                }
            } else if (str.equals("ACTION_PREPARE")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78776a(i);
                }
            } else if (str.equals("ACTION_FAIL")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78778a(i, adError, str2);
                }
            } else if (str.equals("ACTION_PAUSE")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78777a(i, i3);
                }
            } else if (str.equals("ACTION_RESUME")) {
                if (interfaceC23186e != null) {
                    interfaceC23186e.mo78780b(i, i3);
                }
            } else if (str.equals("ACTION_DUPLICATE") && interfaceC23186e != null) {
            }
            if (this.f72227a.get(Integer.valueOf(i2)) != null) {
                for (Integer num : this.f72227a.get(Integer.valueOf(i2))) {
                    if (num != null) {
                        m79282a(str, num.intValue(), 0, i3, adError, str2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m79283a(String str, int i, int i2, int i3, String str2) {
            m79282a(str, i, i2, i3, null, str2);
        }

        /* JADX INFO: renamed from: a */
        private void m79284a(String str, int i, int i2, AdError adError) {
            m79282a(str, i, i2, 0, adError, null);
        }

        /* JADX INFO: renamed from: b */
        private int m79285b(C23188a c23188a) {
            C23189b c23189bM79301b;
            if (c23188a == null || (c23189bM79301b = c23188a.m79301b()) == null || c23189bM79301b.m79320g() == 0) {
                return 0;
            }
            return (int) ((c23189bM79301b.m79307a() * 100) / c23189bM79301b.m79320g());
        }

        /* JADX INFO: renamed from: c */
        private void m79286c(C23188a c23188a) {
            try {
                c23188a.m79301b().m79311b(45);
                if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                    return;
                }
                C23187f.m79296b(c23188a.m79302c().f72256b, c23188a.m79303d());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: d */
        private void m79287d(C23188a c23188a) {
            if (c23188a != null) {
                try {
                    if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                        return;
                    }
                    C23187f.m79294a(c23188a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m79288e(C23188a c23188a) {
            if (c23188a != null) {
                try {
                    if (c23188a.m79302c() == null || c23188a.m79302c().f72256b == null) {
                        return;
                    }
                    C23187f.m79292a(c23188a.m79302c().f72256b, c23188a.m79303d(), m79285b(c23188a));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int iM79285b;
            String action;
            super.handleMessage(message);
            Context context = (Context) message.obj;
            Intent intent = (Intent) message.getData().getParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (intent == null) {
                return;
            }
            int intExtra = intent.getIntExtra("service_intent_notify_id", -1);
            int intExtra2 = intent.getIntExtra("service_intent_unique_id", -1);
            C23329t.m80216b("intent=" + intent.getAction() + ";" + intExtra);
            C23188a c23188aMo79270c = C23183b.m79260b().mo79270c(intExtra);
            if (!intent.getAction().equals("ACTION_PREPARE")) {
                if (intent.getAction().equals("ACTION_LOADING")) {
                    m79288e(c23188aMo79270c);
                } else if (intent.getAction().equals("ACTION_PAUSE")) {
                    m79286c(c23188aMo79270c);
                } else {
                    if (intent.getAction().equals("ACTION_WAIT")) {
                        return;
                    }
                    if (intent.getAction().equals("ACTION_COMPLETE")) {
                        if (c23188aMo79270c != null) {
                            m79283a("ACTION_LOADING", intExtra, intExtra2, 100, null);
                            m79283a(intent.getAction(), intExtra, intExtra2, m79285b(c23188aMo79270c), c23188aMo79270c.m79298a().getPath());
                            m79288e(c23188aMo79270c);
                            m79278a(context, c23188aMo79270c);
                            C23183b.m79260b().mo79265a(context, c23188aMo79270c.m79301b(), c23188aMo79270c.m79303d());
                            return;
                        }
                        return;
                    }
                    if (intent.getAction().equals("ACTION_FAIL")) {
                        if (c23188aMo79270c != null) {
                            m79282a(intent.getAction(), intExtra, intExtra2, 0, (AdError) intent.getSerializableExtra("error"), c23188aMo79270c.m79301b().m79318e());
                        }
                        m79279a(c23188aMo79270c);
                        m79287d(c23188aMo79270c);
                        return;
                    }
                    if (intent.getAction().equals("ACTION_USER_OPERATION")) {
                        if (c23188aMo79270c != null) {
                            if (c23188aMo79270c.m79301b().m79310b() == 46) {
                                C23183b.m79260b().mo79265a(context, c23188aMo79270c.m79301b(), c23188aMo79270c.m79303d());
                                C23187f.m79290a(c23188aMo79270c.m79303d());
                                return;
                            } else if (c23188aMo79270c.m79301b().m79310b() != 45) {
                                C23183b.m79260b().mo79264a(context, intExtra);
                                return;
                            } else {
                                C23183b.m79260b().mo79269b(context, intExtra);
                                return;
                            }
                        }
                        return;
                    }
                    if (intent.getAction().equals("ACTION_RESUME")) {
                        iM79285b = m79285b(c23188aMo79270c);
                        action = "ACTION_RESUME";
                        m79283a(action, intExtra, intExtra2, iM79285b, null);
                        return;
                    }
                    if (intent.getAction().equals("ACTION_BIND")) {
                        int intExtra3 = intent.getIntExtra("service_intent_fellow_notify_ids", -1);
                        if (intExtra3 != -1 && intExtra3 != intExtra) {
                            InterfaceC23186e interfaceC23186e = this.f72228b.get(Integer.valueOf(intExtra));
                            if (interfaceC23186e != null) {
                                interfaceC23186e.mo78776a(intExtra);
                            }
                            if (this.f72227a.get(Integer.valueOf(intExtra3)) == null) {
                                ArrayList<Integer> arrayList = new ArrayList<>();
                                arrayList.add(Integer.valueOf(intExtra));
                                this.f72227a.put(Integer.valueOf(intExtra2), arrayList);
                            } else {
                                this.f72227a.get(Integer.valueOf(intExtra3)).add(Integer.valueOf(intExtra));
                            }
                        }
                        C23187f.m79290a(intExtra);
                        return;
                    }
                    if (!intent.getAction().equals("ACTION_DUPLICATE")) {
                        if (intent.getAction().equals("ACTION_NEW_NAME")) {
                            m79280a(c23188aMo79270c, intent.getStringExtra("filename"));
                            return;
                        }
                        return;
                    }
                }
                action = intent.getAction();
                iM79285b = m79285b(c23188aMo79270c);
                m79283a(action, intExtra, intExtra2, iM79285b, null);
                return;
            }
            m79281a(intent.getAction(), intExtra, intExtra2);
        }
    }

    private C23184c() {
    }

    /* JADX INFO: renamed from: a */
    public static C23184c m79271a() {
        if (f72223a == null) {
            f72223a = new C23184c();
        }
        return f72223a;
    }

    /* JADX INFO: renamed from: a */
    public void m79274a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ACTION_FAIL");
        intentFilter.addAction("ACTION_LOADING");
        intentFilter.addAction("ACTION_PAUSE");
        intentFilter.addAction("ACTION_RESUME");
        intentFilter.addAction("ACTION_WAIT");
        intentFilter.addAction("ACTION_PREPARE");
        intentFilter.addAction("ACTION_COMPLETE");
        intentFilter.addAction("ACTION_USER_OPERATION");
        intentFilter.addAction("ACTION_BIND");
        intentFilter.addAction("ACTION_DUPLICATE");
        intentFilter.addAction("ACTION_NEW_NAME");
        C23321l.m80121a(context.getApplicationContext()).m80124a(this, intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public void m79275a(InterfaceC23186e interfaceC23186e) {
        if (interfaceC23186e == null || this.f72224b.get(Integer.valueOf(interfaceC23186e.mo78788a())) != null) {
            return;
        }
        this.f72224b.put(Integer.valueOf(interfaceC23186e.mo78788a()), interfaceC23186e);
    }

    /* JADX INFO: renamed from: a */
    public void m79276a(InterfaceC23186e interfaceC23186e, String str) {
        try {
            if (this.f72225c.size() > 0 && this.f72225c.get(Integer.valueOf(interfaceC23186e.mo78788a())) != null) {
                for (Integer num : this.f72225c.get(Integer.valueOf(interfaceC23186e.mo78788a()))) {
                    int iIntValue = num.intValue();
                    if (this.f72224b.get(num) != null) {
                        this.f72224b.get(num).mo78779a(iIntValue, str);
                    }
                }
                this.f72225c.remove(Integer.valueOf(interfaceC23186e.mo78788a()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (interfaceC23186e != null) {
            this.f72224b.remove(Integer.valueOf(interfaceC23186e.mo78788a()));
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m79277b(InterfaceC23186e interfaceC23186e) {
        if (interfaceC23186e != null) {
            return this.f72224b.containsValue(interfaceC23186e);
        }
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Message message = new Message();
        message.obj = context;
        Bundle bundle = new Bundle();
        bundle.putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
        message.setData(bundle);
        this.f72226d.sendMessage(message);
    }
}
