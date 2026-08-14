package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p350em.C7649a;
import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.yz */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 434})
public class C9832yz implements InterfaceC9825td, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9825td f44106a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44107vf;

    public C9832yz(InterfaceC9825td interfaceC9825td) {
        this.f44106a = interfaceC9825td;
    }

    public C9832yz(Function function) {
        this.f44107vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44106a != null ? this.f44106a : this.f44107vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44106a = null;
            this.f44107vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getAndroidId() {
        if (this.f44106a != null) {
            return this.f44106a.getAndroidId();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getAppLogDid() {
        if (this.f44106a != null) {
            return this.f44106a.getAppLogDid();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getBoot() {
        if (this.f44106a != null) {
            return this.f44106a.getBoot();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getBuildSerial() {
        if (this.f44106a != null) {
            return this.f44106a.getBuildSerial();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getCarrierName() {
        if (this.f44106a != null) {
            return this.f44106a.getCarrierName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getCompilingTime() {
        if (this.f44106a != null) {
            return this.f44106a.getCompilingTime();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getConnType() {
        if (this.f44106a != null) {
            return this.f44106a.getConnType();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getDeviceModel() {
        if (this.f44106a != null) {
            return this.f44106a.getDeviceModel();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getDeviceName() {
        if (this.f44106a != null) {
            return this.f44106a.getDeviceName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getDeviceType(boolean z) {
        if (this.f44106a != null) {
            return this.f44106a.getDeviceType(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        sparseArray.put(1, Boolean.valueOf(z));
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getDisplayDensity() {
        if (this.f44106a != null) {
            return this.f44106a.getDisplayDensity();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getDisplayDpi() {
        if (this.f44106a != null) {
            return this.f44106a.getDisplayDpi();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 46);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getImei(Boolean bool) {
        if (this.f44106a != null) {
            return this.f44106a.getImei(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, bool);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getImsi(Boolean bool) {
        if (this.f44106a != null) {
            return this.f44106a.getImsi(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        sparseArray.put(1, bool);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getIpv4() {
        if (this.f44106a != null) {
            return this.f44106a.getIpv4();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getIpv6() {
        if (this.f44106a != null) {
            return this.f44106a.getIpv6();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getLanguage() {
        if (this.f44106a != null) {
            return this.f44106a.getLanguage();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getLocalLanguage() {
        if (this.f44106a != null) {
            return this.f44106a.getLocalLanguage();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (String) this.f44107vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.byazt.p634rp.InterfaceC9825td
    public InterfaceC7653vf getLocation() {
        if (this.f44106a != null) {
            return this.f44106a.getLocation();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        ?? Apply = this.f44107vf.apply(sparseArray);
        ?? c7649a = Apply;
        if (Apply != 0) {
            c7649a = new C7649a((Function) Apply);
        }
        return (InterfaceC7653vf) c7649a;
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getMacAddress(Boolean bool) {
        if (this.f44106a != null) {
            return this.f44106a.getMacAddress(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        sparseArray.put(1, bool);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getMcc() {
        if (this.f44106a != null) {
            return this.f44106a.getMcc();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getMcc2() {
        if (this.f44106a != null) {
            return this.f44106a.getMcc2();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 49);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getMnc() {
        if (this.f44106a != null) {
            return this.f44106a.getMnc();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getMnc2() {
        if (this.f44106a != null) {
            return this.f44106a.getMnc2();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 50);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String[] getNewIpAddrs(boolean z) {
        if (this.f44106a != null) {
            return this.f44106a.getNewIpAddrs(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String[]) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getOAID(boolean z) {
        if (this.f44106a != null) {
            return this.f44106a.getOAID(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getOs() {
        if (this.f44106a != null) {
            return this.f44106a.getOs();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getOsVersion() {
        if (this.f44106a != null) {
            return this.f44106a.getOsVersion();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getRom() {
        if (this.f44106a != null) {
            return this.f44106a.getRom();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getRomInfo() {
        if (this.f44106a != null) {
            return this.f44106a.getRomInfo();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 45);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getSSID(Boolean bool) {
        if (this.f44106a != null) {
            return this.f44106a.getSSID(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, bool);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getScreenHeight() {
        if (this.f44106a != null) {
            return this.f44106a.getScreenHeight();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 47);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getScreenWidth() {
        if (this.f44106a != null) {
            return this.f44106a.getScreenWidth();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 48);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getTimeZone() {
        if (this.f44106a != null) {
            return this.f44106a.getTimeZone();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public int getTimeZoneInt() {
        if (this.f44106a != null) {
            return this.f44106a.getTimeZoneInt();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        return ((Integer) this.f44107vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getTotalMem() {
        if (this.f44106a != null) {
            return this.f44106a.getTotalMem();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getTotalSpace() {
        if (this.f44106a != null) {
            return this.f44106a.getTotalSpace();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getUUId() {
        if (this.f44106a != null) {
            return this.f44106a.getUUId();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getUserAgent() {
        if (this.f44106a != null) {
            return this.f44106a.getUserAgent();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getVendor() {
        if (this.f44106a != null) {
            return this.f44106a.getVendor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getWebViewUA() {
        if (this.f44106a != null) {
            return this.f44106a.getWebViewUA();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return (String) this.f44107vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9825td
    public String getWifiMac(Boolean bool) {
        if (this.f44106a != null) {
            return this.f44106a.getWifiMac(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        sparseArray.put(1, bool);
        return (String) this.f44107vf.apply(sparseArray);
    }
}
