package com.byazt.ukq;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ukq.a */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 2312, 63})
public class C10228a implements InterfaceC10229vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10229vf f46224a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f46225vf;

    public C10228a(InterfaceC10229vf interfaceC10229vf) {
        this.f46224a = interfaceC10229vf;
    }

    public C10228a(Function function) {
        this.f46225vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f46224a != null ? this.f46224a : this.f46225vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f46224a = null;
            this.f46225vf = function;
        }
        return null;
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void changeLogLevel(int i) {
        if (this.f46224a != null) {
            this.f46224a.changeLogLevel(i);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: d */
    public void mo49925d(String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.mo49925d(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void destroy() {
        if (this.f46224a != null) {
            this.f46224a.destroy();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: e */
    public void mo49926e(String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.mo49926e(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: e */
    public void mo49927e(String str, String str2, Throwable th) {
        if (this.f46224a != null) {
            this.f46224a.mo49927e(str, str2, th);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, th);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: e */
    public void mo49928e(String str, Throwable th) {
        if (this.f46224a != null) {
            this.f46224a.mo49928e(str, th);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, str);
        sparseArray.put(2, th);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void execCloudManagerSafely() {
        if (this.f46224a != null) {
            this.f46224a.execCloudManagerSafely();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void fetchCommand() {
        if (this.f46224a != null) {
            this.f46224a.fetchCommand();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: i */
    public void mo49929i(String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.mo49929i(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void initCLog(Context context, JSONObject jSONObject) {
        if (this.f46224a != null) {
            this.f46224a.initCLog(context, jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, jSONObject);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void initCloudMessageManager(Context context, String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.initCloudMessageManager(context, str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, context);
        sparseArray.put(2, str);
        sparseArray.put(3, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void setOuterExecutorService(ScheduledExecutorService scheduledExecutorService) {
        if (this.f46224a != null) {
            this.f46224a.setOuterExecutorService(scheduledExecutorService);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, scheduledExecutorService);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    public void setUploadHost(String str) {
        if (this.f46224a != null) {
            this.f46224a.setUploadHost(str);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: v */
    public void mo49930v(String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.mo49930v(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: w */
    public void mo49931w(String str, String str2) {
        if (this.f46224a != null) {
            this.f46224a.mo49931w(str, str2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: w */
    public void mo49932w(String str, String str2, Throwable th) {
        if (this.f46224a != null) {
            this.f46224a.mo49932w(str, str2, th);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, th);
        this.f46225vf.apply(sparseArray);
    }

    @Override // com.byazt.ukq.InterfaceC10229vf
    /* JADX INFO: renamed from: w */
    public void mo49933w(String str, Throwable th) {
        if (this.f46224a != null) {
            this.f46224a.mo49933w(str, th);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, str);
        sparseArray.put(2, th);
        this.f46225vf.apply(sparseArray);
    }
}
