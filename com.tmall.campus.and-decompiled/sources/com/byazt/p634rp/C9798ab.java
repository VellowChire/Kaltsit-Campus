package com.byazt.p634rp;

import android.os.Handler;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.ab */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 1722})
public class C9798ab implements InterfaceC9804fj, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9804fj f44070a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44071vf;

    public C9798ab(InterfaceC9804fj interfaceC9804fj) {
        this.f44070a = interfaceC9804fj;
    }

    public C9798ab(Function function) {
        this.f44071vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44070a != null ? this.f44070a : this.f44071vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44070a = null;
            this.f44071vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeFastTask(Runnable runnable) {
        if (this.f44070a != null) {
            this.f44070a.executeFastTask(runnable);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, runnable);
        this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeFastTask(Runnable runnable, int i) {
        if (this.f44070a != null) {
            this.f44070a.executeFastTask(runnable, i);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, runnable);
        sparseArray.put(2, Integer.valueOf(i));
        this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeNormalTask(Runnable runnable) {
        if (this.f44070a != null) {
            this.f44070a.executeNormalTask(runnable);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, runnable);
        this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getAIDLExecutor() {
        if (this.f44070a != null) {
            return this.f44070a.getAIDLExecutor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (ExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getCsjMainHandler() {
        if (this.f44070a != null) {
            return this.f44070a.getCsjMainHandler();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (Handler) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getFastExecutor() {
        if (this.f44070a != null) {
            return this.f44070a.getFastExecutor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (ExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getIOHandler() {
        if (this.f44070a != null) {
            return this.f44070a.getIOHandler();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (Handler) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getIoExecutor() {
        if (this.f44070a != null) {
            return this.f44070a.getIoExecutor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (ExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getMainHandler() {
        if (this.f44070a != null) {
            return this.f44070a.getMainHandler();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (Handler) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getNormalExecutor() {
        if (this.f44070a != null) {
            return this.f44070a.getNormalExecutor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (ExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ScheduledExecutorService getScheduledThreadPool() {
        if (this.f44070a != null) {
            return this.f44070a.getScheduledThreadPool();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (ScheduledExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService newCachedThreadPool(int i, int i2) {
        if (this.f44070a != null) {
            return this.f44070a.newCachedThreadPool(i, i2);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        return (ExecutorService) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler obtainHandler(InterfaceC9804fj.vf vfVar, String str) {
        if (this.f44070a != null) {
            return this.f44070a.obtainHandler(vfVar, str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        if (vfVar != null) {
            vfVar = new C9819po(vfVar);
        }
        sparseArray.put(1, vfVar);
        sparseArray.put(2, str);
        return (Handler) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler obtainHandler(String str) {
        if (this.f44070a != null) {
            return this.f44070a.obtainHandler(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, str);
        return (Handler) this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void postIOTask(Runnable runnable) {
        if (this.f44070a != null) {
            this.f44070a.postIOTask(runnable);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        sparseArray.put(1, runnable);
        this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void recycleHandler(Handler handler) {
        if (this.f44070a != null) {
            this.f44070a.recycleHandler(handler);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, handler);
        this.f44071vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void updateSettings(JSONObject jSONObject) {
        if (this.f44070a != null) {
            this.f44070a.updateSettings(jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, jSONObject);
        this.f44071vf.apply(sparseArray);
    }
}
