package com.byazt.p634rp;

import android.content.Context;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.y */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9831y implements InterfaceC9809i, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9809i f44104a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44105vf;

    public C9831y(InterfaceC9809i interfaceC9809i) {
        this.f44104a = interfaceC9809i;
    }

    public C9831y(Function function) {
        this.f44105vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44104a != null ? this.f44104a : this.f44105vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44104a = null;
            this.f44105vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public byte[] decrypt(byte[] bArr) {
        if (this.f44104a != null) {
            return this.f44104a.decrypt(bArr);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, bArr);
        return (byte[]) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String decryptAESWithCBC(String str) {
        if (this.f44104a != null) {
            return this.f44104a.decryptAESWithCBC(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        sparseArray.put(1, str);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String decryptWithCBC(String str) {
        if (this.f44104a != null) {
            return this.f44104a.decryptWithCBC(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean detectHostLocalIp(String str) {
        if (this.f44104a != null) {
            return this.f44104a.detectHostLocalIp(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        return ((Boolean) this.f44105vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean enableSetHARSensorCallBack(int i) {
        if (this.f44104a != null) {
            return this.f44104a.enableSetHARSensorCallBack(i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, Integer.valueOf(i));
        return ((Boolean) this.f44105vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public byte[] encrypt(byte[] bArr) {
        if (this.f44104a != null) {
            return this.f44104a.encrypt(bArr);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bArr);
        return (byte[]) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String encryptAESWithCBC(String str) {
        if (this.f44104a != null) {
            return this.f44104a.encryptAESWithCBC(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        sparseArray.put(1, str);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String encryptBody(JSONObject jSONObject) {
        if (this.f44104a != null) {
            return this.f44104a.encryptBody(jSONObject);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, jSONObject);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String getArchEnv() {
        if (this.f44104a != null) {
            return this.f44104a.getArchEnv();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public Context getArmorContext() {
        if (this.f44104a != null) {
            return this.f44104a.getArmorContext();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (Context) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean getArmorLoadStatus() {
        if (this.f44104a != null) {
            return this.f44104a.getArmorLoadStatus();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.f44105vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String getSoftChara() {
        if (this.f44104a != null) {
            return this.f44104a.getSoftChara();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public int getSpecificArmorLoadStatus() {
        if (this.f44104a != null) {
            return this.f44104a.getSpecificArmorLoadStatus();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Integer) this.f44105vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void initPglArmorCallApi(InterfaceC9809i.a aVar) {
        if (this.f44104a != null) {
            this.f44104a.initPglArmorCallApi(aVar);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        if (aVar != null) {
            aVar = new C9815mj(aVar);
        }
        sparseArray.put(1, aVar);
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void initPglCryptUtils() {
        if (this.f44104a != null) {
            this.f44104a.initPglCryptUtils();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void pglArmorCallApi2c(MotionEvent motionEvent) {
        if (this.f44104a != null) {
            this.f44104a.pglArmorCallApi2c(motionEvent);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, motionEvent);
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String pglArmorCallApi2ccc(String str, long j, int i, boolean z) {
        if (this.f44104a != null) {
            return this.f44104a.pglArmorCallApi2ccc(str, j, i, z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        sparseArray.put(1, str);
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(3, Integer.valueOf(i));
        sparseArray.put(4, Boolean.valueOf(z));
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String pglArmorCallApi2getProperty(String str, String str2) {
        if (this.f44104a != null) {
            return this.f44104a.pglArmorCallApi2getProperty(str, str2);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (String) this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void pglArmorCallApi2src(long j, int i) {
        if (this.f44104a != null) {
            this.f44104a.pglArmorCallApi2src(j, i);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Long.valueOf(j));
        sparseArray.put(2, Integer.valueOf(i));
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean registerHarSensors() {
        if (this.f44104a != null) {
            return this.f44104a.registerHarSensors();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return ((Boolean) this.f44105vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void setHARSensorCallBack(InterfaceC9809i.vf vfVar) {
        if (this.f44104a != null) {
            this.f44104a.setHARSensorCallBack(vfVar);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        if (vfVar != null) {
            vfVar = new C9828w(vfVar);
        }
        sparseArray.put(1, vfVar);
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean signVerifyMD5withRSA(String str, String str2) {
        if (this.f44104a != null) {
            return this.f44104a.signVerifyMD5withRSA(str, str2);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return ((Boolean) this.f44105vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void softDecTool2ua(double d, long j) {
        if (this.f44104a != null) {
            this.f44104a.softDecTool2ua(d, j);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Double.valueOf(d));
        sparseArray.put(2, Long.valueOf(j));
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateHARSettings(JSONObject jSONObject) {
        if (this.f44104a != null) {
            this.f44104a.updateHARSettings(jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, jSONObject);
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateNetworkStatus(int i) {
        if (this.f44104a != null) {
            this.f44104a.updateNetworkStatus(i);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, Integer.valueOf(i));
        this.f44105vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateScreenStatus(String str) {
        if (this.f44104a != null) {
            this.f44104a.updateScreenStatus(str);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, str);
        this.f44105vf.apply(sparseArray);
    }
}
