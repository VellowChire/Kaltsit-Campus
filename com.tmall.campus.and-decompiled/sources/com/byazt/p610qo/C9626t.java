package com.byazt.p610qo;

import android.content.Context;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p257ag.C6971a;
import com.byazt.p257ag.C6972dt;
import com.byazt.p257ag.C6973i;
import com.byazt.p441in.C8379dt;
import com.byazt.p441in.C8381g;
import com.byazt.p441in.C8383mj;
import com.byazt.p441in.C8386w;
import com.byazt.p441in.InterfaceC8387y;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p634rp.C9815mj;
import com.byazt.p634rp.C9828w;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11141t;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qo.t */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 15})
public class C9626t implements InterfaceC9809i, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case -1:
                pglArmorCallApiCancelListener();
                return null;
            case 0:
            case 14:
            case 19:
            case 26:
            default:
                return null;
            case 1:
                return encrypt((byte[]) sparseArray.get(1));
            case 2:
                return Boolean.valueOf(getArmorLoadStatus());
            case 3:
                return decryptWithCBC((String) sparseArray.get(1));
            case 4:
                return decrypt((byte[]) sparseArray.get(1));
            case 5:
                return Boolean.valueOf(signVerifyMD5withRSA((String) sparseArray.get(1), (String) sparseArray.get(2)));
            case 6:
                return Boolean.valueOf(detectHostLocalIp((String) sparseArray.get(1)));
            case 7:
                return getSoftChara();
            case 8:
                pglArmorCallApi2c((MotionEvent) sparseArray.get(1));
                return null;
            case 9:
                return pglArmorCallApi2ccc((String) sparseArray.get(1), ((Long) sparseArray.get(2)).longValue(), ((Integer) sparseArray.get(3)).intValue(), ((Boolean) sparseArray.get(4)).booleanValue());
            case 10:
                pglArmorCallApi2src(((Long) sparseArray.get(1)).longValue(), ((Integer) sparseArray.get(2)).intValue());
                return null;
            case 11:
                return pglArmorCallApi2getProperty((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 12:
                return getArmorContext();
            case 13:
                return getArchEnv();
            case 15:
                softDecTool2ua(((Double) sparseArray.get(1)).doubleValue(), ((Long) sparseArray.get(2)).longValue());
                return null;
            case 16:
                Object c9828w = sparseArray.get(1);
                if (c9828w != null) {
                    c9828w = new C9828w((Function) c9828w);
                }
                setHARSensorCallBack((InterfaceC9809i.vf) c9828w);
                return null;
            case 17:
                return Boolean.valueOf(registerHarSensors());
            case 18:
                Object c9815mj = sparseArray.get(1);
                if (c9815mj != null) {
                    c9815mj = new C9815mj((Function) c9815mj);
                }
                initPglArmorCallApi((InterfaceC9809i.a) c9815mj);
                return null;
            case 20:
                updateScreenStatus((String) sparseArray.get(1));
                return null;
            case 21:
                updateNetworkStatus(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 22:
                return Integer.valueOf(getSpecificArmorLoadStatus());
            case 23:
                updateHARSettings((JSONObject) sparseArray.get(1));
                return null;
            case 24:
                initPglCryptUtils();
                return null;
            case 25:
                return Boolean.valueOf(enableSetHARSensorCallBack(((Integer) sparseArray.get(1)).intValue()));
            case 27:
                return encryptBody((JSONObject) sparseArray.get(1));
            case 28:
                return decryptAESWithCBC((String) sparseArray.get(1));
            case 29:
                return encryptAESWithCBC((String) sparseArray.get(1));
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public byte[] encrypt(byte[] bArr) {
        return C8381g.m38358vf().m38362vf(bArr);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean getArmorLoadStatus() {
        return C8381g.m38356a();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String decryptWithCBC(String str) {
        return C8381g.m38358vf().m38360vf(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public byte[] decrypt(byte[] bArr) {
        return C8381g.m38358vf().m38359a(bArr);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean signVerifyMD5withRSA(String str, String str2) throws Exception {
        return C8379dt.m38352vf(str, str2);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean detectHostLocalIp(String str) {
        return C8379dt.m38351vf(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String getSoftChara() {
        return C8386w.m38400vf(C11141t.f51090vf);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void pglArmorCallApi2c(MotionEvent motionEvent) {
        C8386w.m38408vf(motionEvent);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String pglArmorCallApi2ccc(String str, long j, int i, boolean z) {
        return C8386w.m38402vf(str, j, i, z);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void pglArmorCallApi2src(long j, int i) {
        C8386w.m38406vf(j, i);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String pglArmorCallApi2getProperty(String str, String str2) {
        return C8386w.m38403vf(str, str2);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public Context getArmorContext() {
        return C8386w.m38397t();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String getArchEnv() {
        return C8386w.m38387a();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void softDecTool2ua(double d, long j) {
        SoftDecTool.m26474ua(d, j);
        boolean z = SoftDecTool.f28108f;
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void setHARSensorCallBack(final InterfaceC9809i.vf vfVar) {
        C6972dt.m26666vf().m26677vf(new C6972dt.vf() { // from class: com.byazt.qo.t.1
            @Override // com.byazt.p257ag.C6972dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26678vf(JSONObject jSONObject) {
                vfVar.reportSensorData(jSONObject);
            }
        });
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean registerHarSensors() {
        return C6972dt.m26666vf().m26674a();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void initPglArmorCallApi(final InterfaceC9809i.a aVar) {
        C8383mj.vf vfVarM38377vf = new C8383mj.vf(C9390c.getContext(), C9414td.m44757mj(), "7611").m38377vf(true);
        vfVarM38377vf.m38379vf(new InterfaceC8387y() { // from class: com.byazt.qo.t.2
            @Override // com.byazt.p441in.InterfaceC8387y
            /* JADX INFO: renamed from: vf */
            public void mo38414vf(long j, boolean z) {
                aVar.setCryptInitStatus(j, z);
            }

            @Override // com.byazt.p441in.InterfaceC8387y
            /* JADX INFO: renamed from: vf */
            public void mo38415vf(String str, JSONObject jSONObject) {
                aVar.reportSoftDecData(str, jSONObject);
            }

            @Override // com.byazt.p441in.InterfaceC8387y
            /* JADX INFO: renamed from: vf */
            public long mo38413vf() {
                return aVar.getArmorFlags();
            }
        });
        C8386w.m38409vf(vfVarM38377vf.m38378vf());
    }

    public void pglArmorCallApiCancelListener() {
        C8386w.m38405vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateScreenStatus(String str) {
        C6971a.m26652vf().m26653a(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateNetworkStatus(int i) {
        C6971a.m26652vf().m26656vf(i);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public int getSpecificArmorLoadStatus() {
        return C8381g.m38357t();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void updateHARSettings(JSONObject jSONObject) {
        C6973i.m26679vf().m26685vf(jSONObject);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String encryptBody(JSONObject jSONObject) {
        JSONObject jSONObjectM38361vf = C8381g.m38358vf().m38361vf(jSONObject);
        return jSONObjectM38361vf != null ? jSONObjectM38361vf.toString() : "";
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String decryptAESWithCBC(String str) {
        return C8831vf.m41161t(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public String encryptAESWithCBC(String str) {
        return C8831vf.m41160a(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public void initPglCryptUtils() {
        C8381g.m38358vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i
    public boolean enableSetHARSensorCallBack(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM26680a = C6973i.m26679vf().m26680a();
        boolean z = ((long) (i - 1)) % C6973i.m26679vf().m26682i() == 0;
        boolean z2 = jCurrentTimeMillis - C6972dt.m26666vf().m26675dt() > C6973i.m26679vf().m26681dt();
        boolean zM26676t = C6972dt.m26666vf().m26676t();
        C6973i.m26679vf();
        C6973i.m26679vf();
        C6973i.m26679vf();
        C6973i.m26679vf();
        boolean z3 = SoftDecTool.f28108f;
        return z && z2 && zM26680a && !zM26676t;
    }
}
