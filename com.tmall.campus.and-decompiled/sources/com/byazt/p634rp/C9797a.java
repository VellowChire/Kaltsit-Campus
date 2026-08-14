package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.C10695a;
import com.byazt.p765xf.C10698g;
import com.byazt.p765xf.InterfaceC10702vf;
import com.byazt.p765xf.InterfaceC10703w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.a */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 63})
public class C9797a implements InterfaceC9827vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9827vf f44068a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44069vf;

    public C9797a(InterfaceC9827vf interfaceC9827vf) {
        this.f44068a = interfaceC9827vf;
    }

    public C9797a(Function function) {
        this.f44069vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44068a != null ? this.f44068a : this.f44069vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44068a = null;
            this.f44069vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getAgeGroup() {
        if (this.f44068a != null) {
            return this.f44068a.getAgeGroup();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return ((Integer) this.f44069vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppChannel() {
        if (this.f44068a != null) {
            return this.f44068a.getAppChannel();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppId() {
        if (this.f44068a != null) {
            return this.f44068a.getAppId();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppName() {
        if (this.f44068a != null) {
            return this.f44068a.getAppName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppVersion() {
        if (this.f44068a != null) {
            return this.f44068a.getAppVersion();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        return (String) this.f44069vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.byazt.p634rp.InterfaceC9827vf
    public InterfaceC10702vf getCustomController() {
        if (this.f44068a != null) {
            return this.f44068a.getCustomController();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        ?? Apply = this.f44069vf.apply(sparseArray);
        ?? c10695a = Apply;
        if (Apply != 0) {
            c10695a = new C10695a((Function) Apply);
        }
        return (InterfaceC10702vf) c10695a;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getData() {
        if (this.f44068a != null) {
            return this.f44068a.getData();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int[] getDirectDownloadNetworkType() {
        if (this.f44068a != null) {
            return this.f44068a.getDirectDownloadNetworkType();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (int[]) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public Object getExtra(String str) {
        if (this.f44068a != null) {
            return this.f44068a.getExtra(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        return this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public Map getInitExtra() {
        if (this.f44068a != null) {
            return this.f44068a.getInitExtra();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        return (Map) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getKeywords() {
        if (this.f44068a != null) {
            return this.f44068a.getKeywords();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f44069vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.byazt.p634rp.InterfaceC9827vf
    public InterfaceC10703w getMediationConfig() {
        if (this.f44068a != null) {
            return this.f44068a.getMediationConfig();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        ?? Apply = this.f44069vf.apply(sparseArray);
        ?? c10698g = Apply;
        if (Apply != 0) {
            c10698g = new C10698g((Function) Apply);
        }
        return (InterfaceC10703w) c10698g;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getPackageName() {
        if (this.f44068a != null) {
            return this.f44068a.getPackageName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getPluginUpdateConfig() {
        if (this.f44068a != null) {
            return this.f44068a.getPluginUpdateConfig();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return ((Integer) this.f44069vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getSdkApiVersion() {
        if (this.f44068a != null) {
            return this.f44068a.getSdkApiVersion();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return (String) this.f44069vf.apply(sparseArray);
    }

    public Object getService(String str) {
        return C9619dt.getService(str, this);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getThemeStatus() {
        if (this.f44068a != null) {
            return this.f44068a.getThemeStatus();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return ((Integer) this.f44069vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getTitleBarTheme() {
        if (this.f44068a != null) {
            return this.f44068a.getTitleBarTheme();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Integer) this.f44069vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getVersionCode() {
        if (this.f44068a != null) {
            return this.f44068a.getVersionCode();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        return (String) this.f44069vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isAllowShowNotify() {
        if (this.f44068a != null) {
            return this.f44068a.isAllowShowNotify();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isDebug() {
        if (this.f44068a != null) {
            return this.f44068a.isDebug();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isPaid() {
        if (this.f44068a != null) {
            return this.f44068a.isPaid();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isPlugin() {
        if (this.f44068a != null) {
            return this.f44068a.isPlugin();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isSupportMultiProcess() {
        if (this.f44068a != null) {
            return this.f44068a.isSupportMultiProcess();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isUseMediation() {
        if (this.f44068a != null) {
            return this.f44068a.isUseMediation();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return ((Boolean) this.f44069vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public void updateInitParams(SparseArray sparseArray) {
        if (this.f44068a != null) {
            this.f44068a.updateInitParams(sparseArray);
            return;
        }
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(0, 20);
        sparseArray2.put(1, sparseArray);
        this.f44069vf.apply(sparseArray2);
    }
}
