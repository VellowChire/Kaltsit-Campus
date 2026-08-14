package com.byazt.ryk;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.p503lk.C8800i;
import com.byazt.p503lk.C8801t;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.whp.C10446a;
import com.byazt.whp.C10447vf;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.ryk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2103, 63})
public class C9853a {

    /* JADX INFO: renamed from: vf */
    public static C9853a f44236vf;

    /* JADX INFO: renamed from: a */
    public List<C8801t> f44237a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    public Handler f44238t;

    private C9853a() {
        if (C10446a.m50992vf() != null) {
            this.f44238t = new Handler(C10446a.m50992vf().getLooper()) { // from class: com.byazt.ryk.a.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 1) {
                        Object obj = message.obj;
                        if (obj instanceof String) {
                            String str = (String) obj;
                            C9854vf.m47342vf().m47351vf(str);
                            C8801t c8801tM47338vf = C9853a.this.m47338vf(str);
                            if (c8801tM47338vf != null) {
                                C9853a.this.m47334vf(c8801tM47338vf);
                            }
                        }
                    }
                }
            };
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9853a m47333vf() {
        if (f44236vf == null) {
            synchronized (C9853a.class) {
                try {
                    if (f44236vf == null) {
                        f44236vf = new C9853a();
                    }
                } finally {
                }
            }
        }
        return f44236vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m47336vf(List<C8801t> list) {
        m47332t();
        this.f44237a.clear();
        if (list != null) {
            this.f44237a.addAll(list);
            Iterator<C8801t> it = list.iterator();
            while (it.hasNext()) {
                m47334vf(it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m47334vf(C8801t c8801t) {
        C8800i c8800iM40948dt;
        if (c8801t == null || this.f44238t == null || C9420y.m44864qa().m44899gn() || (c8800iM40948dt = c8801t.m40948dt()) == null || !c8800iM40948dt.m40941t() || c8800iM40948dt.m40939a() <= 0) {
            return;
        }
        String strM40953vf = c8801t.m40953vf();
        this.f44238t.removeMessages(1, strM40953vf);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = strM40953vf;
        this.f44238t.sendMessageDelayed(messageObtain, c8800iM40948dt.m40939a() * 1000);
    }

    /* JADX INFO: renamed from: t */
    private void m47332t() {
        this.f44238t.removeMessages(1);
    }

    /* JADX INFO: renamed from: vf */
    public void m47339vf(JSONArray jSONArray) {
        m47336vf(C10447vf.m51002vf(jSONArray));
    }

    /* JADX INFO: renamed from: a */
    public List<C8801t> m47337a() {
        return this.f44237a;
    }

    /* JADX INFO: renamed from: vf */
    public C8801t m47338vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C8801t c8801t : this.f44237a) {
            if (str.equals(c8801t.m40953vf())) {
                return c8801t;
            }
        }
        return null;
    }
}
