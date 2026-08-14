package com.byazt.p271az;

import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ali.user.mobile.rpc.ApiConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7077g {

    /* JADX INFO: renamed from: a */
    public final int[] f29011a;

    /* JADX INFO: renamed from: c */
    public final String f29012c;

    /* JADX INFO: renamed from: cp */
    public SparseArray<AbstractViewOnClickListenerC10009dt.vf> f29013cp;

    /* JADX INFO: renamed from: cz */
    public final int f29014cz;

    /* JADX INFO: renamed from: dt */
    public final int[] f29015dt;

    /* JADX INFO: renamed from: e */
    public int f29016e;

    /* JADX INFO: renamed from: fo */
    public final long f29017fo;

    /* JADX INFO: renamed from: g */
    public final long f29018g;

    /* JADX INFO: renamed from: gn */
    public final boolean f29019gn;

    /* JADX INFO: renamed from: h */
    public final float f29020h;

    /* JADX INFO: renamed from: i */
    public final float f29021i;

    /* JADX INFO: renamed from: jq */
    public final String f29022jq;

    /* JADX INFO: renamed from: ju */
    public final int f29023ju;

    /* JADX INFO: renamed from: l */
    public final int f29024l;

    /* JADX INFO: renamed from: lg */
    public final int f29025lg;

    /* JADX INFO: renamed from: mg */
    public int f29026mg;

    /* JADX INFO: renamed from: mj */
    public final float f29027mj;

    /* JADX INFO: renamed from: ot */
    public final String f29028ot;

    /* JADX INFO: renamed from: p */
    public int f29029p;

    /* JADX INFO: renamed from: pw */
    public String f29030pw;

    /* JADX INFO: renamed from: qa */
    public final float f29031qa;

    /* JADX INFO: renamed from: t */
    public final int[] f29032t;

    /* JADX INFO: renamed from: td */
    public byte f29033td;

    /* JADX INFO: renamed from: tn */
    public final String f29034tn;

    /* JADX INFO: renamed from: vf */
    public final int[] f29035vf;

    /* JADX INFO: renamed from: w */
    public final float f29036w;

    /* JADX INFO: renamed from: ww */
    public int f29037ww;

    /* JADX INFO: renamed from: y */
    public final float f29038y;

    /* JADX INFO: renamed from: yz */
    public byte f29039yz;

    /* JADX INFO: renamed from: z */
    public final int f29040z;

    private C7077g(vf vfVar) {
        this.f29016e = -1;
        this.f29037ww = -1;
        this.f29039yz = (byte) -1;
        this.f29026mg = Integer.MIN_VALUE;
        this.f29035vf = vfVar.f29070z;
        this.f29011a = vfVar.f29054l;
        this.f29015dt = vfVar.f29053ju;
        this.f29032t = vfVar.f29047fo;
        this.f29021i = vfVar.f29048g;
        this.f29036w = vfVar.f29068y;
        this.f29027mj = vfVar.f29057mj;
        this.f29038y = vfVar.f29066w;
        this.f29018g = vfVar.f29051i;
        this.f29017fo = vfVar.f29045dt;
        this.f29040z = vfVar.f29050h;
        this.f29024l = vfVar.f29055lg;
        this.f29023ju = vfVar.f29061qa;
        this.f29020h = vfVar.f29065vf;
        this.f29022jq = vfVar.f29064tn;
        this.f29034tn = vfVar.f29042c;
        this.f29028ot = vfVar.f29043cp;
        this.f29012c = vfVar.f29058ot;
        this.f29025lg = vfVar.f29041a;
        this.f29031qa = vfVar.f29062t;
        this.f29014cz = vfVar.f29052jq;
        this.f29013cp = vfVar.f29044cz;
        this.f29029p = vfVar.f29059p;
        this.f29016e = vfVar.f29046e;
        this.f29030pw = vfVar.f29060pw;
        this.f29037ww = vfVar.f29067ww;
        this.f29019gn = vfVar.f29063td;
        this.f29033td = vfVar.f29069yz;
        this.f29039yz = vfVar.f29056mg;
        this.f29026mg = vfVar.f29049gn;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m27901vf(C7088k c7088k) {
        JSONObject jSONObject = new JSONObject();
        try {
            int[] iArr = this.f29035vf;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.f29035vf[1]));
            }
            int[] iArr2 = this.f29011a;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.f29011a[1]));
            }
            int[] iArr3 = this.f29032t;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.f29032t[1]));
            }
            int[] iArr4 = this.f29015dt;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.f29015dt[1]));
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (this.f29013cp != null) {
                for (int i = 0; i < this.f29013cp.size(); i++) {
                    AbstractViewOnClickListenerC10009dt.vf vfVarValueAt = this.f29013cp.valueAt(i);
                    if (vfVarValueAt != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("force", Double.valueOf(vfVarValueAt.f45093t)).putOpt("mr", Double.valueOf(vfVarValueAt.f45091a)).putOpt(TypedValues.CycleType.S_WAVE_PHASE, Integer.valueOf(vfVarValueAt.f45094vf)).putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(vfVarValueAt.f45092dt));
                        jSONArray.put(jSONObject3);
                    }
                }
            }
            jSONObject2.putOpt("ftc", Integer.valueOf(this.f29014cz)).putOpt(ApiConstants.ApiField.INFO, jSONArray);
            jSONObject.putOpt("down_x", Float.toString(this.f29021i)).putOpt("down_y", Float.toString(this.f29036w)).putOpt("up_x", Float.toString(this.f29027mj)).putOpt("up_y", Float.toString(this.f29038y)).putOpt("down_time", Long.valueOf(this.f29018g)).putOpt("up_time", Long.valueOf(this.f29017fo)).putOpt("toolType", Integer.valueOf(this.f29040z)).putOpt("deviceId", Integer.valueOf(this.f29024l)).putOpt("source", Integer.valueOf(this.f29023ju)).putOpt("density", Float.valueOf(this.f29020h)).putOpt("densityDpi", Integer.valueOf(this.f29025lg)).putOpt("scaleDensity", Float.valueOf(this.f29031qa)).putOpt("ft", jSONObject2).putOpt("click_area_type", this.f29022jq).putOpt("areaType", this.f29034tn).putOpt("rectInfo", this.f29028ot).putOpt("click_area_id", this.f29012c);
            int i2 = this.f29029p;
            if (i2 != -1) {
                jSONObject.putOpt("if_shake", Integer.valueOf(i2));
            }
            int i3 = this.f29016e;
            if (i3 != -1) {
                jSONObject.putOpt("if_twist", Integer.valueOf(i3));
            }
            int i4 = this.f29037ww;
            if (i4 != -1) {
                jSONObject.putOpt("dpa_position", Integer.valueOf(i4)).putOpt("dpa_pid", this.f29030pw);
            }
            if (this.f29019gn) {
                jSONObject.put("referer", "directDownload");
            }
            jSONObject.putOpt("convert_type", Byte.valueOf(this.f29033td));
            byte b = this.f29039yz;
            if (b != -1) {
                jSONObject.putOpt(DXFileDataBaseEntry.Columns.BIZ_TYPE, Byte.valueOf(b));
            }
            int i5 = this.f29026mg;
            if (i5 != Integer.MIN_VALUE) {
                jSONObject.putOpt("fail_status", Integer.valueOf(i5));
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.byazt.az.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 147})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f29041a;

        /* JADX INFO: renamed from: c */
        public String f29042c;

        /* JADX INFO: renamed from: cp */
        public String f29043cp;

        /* JADX INFO: renamed from: cz */
        public SparseArray<AbstractViewOnClickListenerC10009dt.vf> f29044cz;

        /* JADX INFO: renamed from: fo */
        public int[] f29047fo;

        /* JADX INFO: renamed from: jq */
        public int f29052jq;

        /* JADX INFO: renamed from: ju */
        public int[] f29053ju;

        /* JADX INFO: renamed from: l */
        public int[] f29054l;

        /* JADX INFO: renamed from: ot */
        public String f29058ot;

        /* JADX INFO: renamed from: pw */
        public String f29060pw;

        /* JADX INFO: renamed from: t */
        public float f29062t;

        /* JADX INFO: renamed from: tn */
        public String f29064tn;

        /* JADX INFO: renamed from: vf */
        public float f29065vf;

        /* JADX INFO: renamed from: z */
        public int[] f29070z;

        /* JADX INFO: renamed from: dt */
        public long f29045dt = -1;

        /* JADX INFO: renamed from: i */
        public long f29051i = -1;

        /* JADX INFO: renamed from: w */
        public float f29066w = -1.0f;

        /* JADX INFO: renamed from: mj */
        public float f29057mj = -1.0f;

        /* JADX INFO: renamed from: y */
        public float f29068y = -1.0f;

        /* JADX INFO: renamed from: g */
        public float f29048g = -1.0f;

        /* JADX INFO: renamed from: h */
        public int f29050h = -1;

        /* JADX INFO: renamed from: lg */
        public int f29055lg = -1;

        /* JADX INFO: renamed from: qa */
        public int f29061qa = -1024;

        /* JADX INFO: renamed from: p */
        public int f29059p = -1;

        /* JADX INFO: renamed from: e */
        public int f29046e = -1;

        /* JADX INFO: renamed from: ww */
        public int f29067ww = -1;

        /* JADX INFO: renamed from: td */
        public boolean f29063td = false;

        /* JADX INFO: renamed from: yz */
        public byte f29069yz = 0;

        /* JADX INFO: renamed from: mg */
        public byte f29056mg = -1;

        /* JADX INFO: renamed from: gn */
        public int f29049gn = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: vf */
        public vf m27950vf(int i) {
            this.f29049gn = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27948vf(byte b) {
            this.f29056mg = b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27929a(byte b) {
            this.f29069yz = b;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27949vf(float f) {
            this.f29065vf = f;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27931a(int i) {
            this.f29041a = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27930a(float f) {
            this.f29062t = f;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27945t(int i) {
            this.f29052jq = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27952vf(SparseArray<AbstractViewOnClickListenerC10009dt.vf> sparseArray) {
            this.f29044cz = sparseArray;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27951vf(long j) {
            this.f29045dt = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27932a(long j) {
            this.f29051i = j;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27944t(float f) {
            this.f29066w = f;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27935dt(float f) {
            this.f29057mj = f;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m27940i(float f) {
            this.f29068y = f;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m27957w(float f) {
            this.f29048g = f;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27955vf(int[] iArr) {
            this.f29047fo = iArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27934a(int[] iArr) {
            this.f29070z = iArr;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27947t(int[] iArr) {
            this.f29054l = iArr;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27938dt(int[] iArr) {
            this.f29053ju = iArr;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27936dt(int i) {
            this.f29050h = i;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m27941i(int i) {
            this.f29055lg = i;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m27958w(int i) {
            this.f29061qa = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27953vf(String str) {
            this.f29064tn = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27933a(String str) {
            this.f29042c = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27946t(String str) {
            this.f29058ot = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27937dt(String str) {
            this.f29043cp = str;
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m27943mj(int i) {
            this.f29059p = i;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public vf m27959y(int i) {
            this.f29046e = i;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m27942i(String str) {
            this.f29060pw = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public vf m27939g(int i) {
            this.f29067ww = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27954vf(boolean z) {
            this.f29063td = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7077g m27956vf() {
            return new C7077g(this);
        }
    }
}
