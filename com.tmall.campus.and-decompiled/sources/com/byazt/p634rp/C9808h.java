package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p350em.C7649a;
import com.byazt.p350em.C7650dt;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.h */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 417})
public class C9808h implements InterfaceC9811ju, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9811ju f44084a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44085vf;

    public C9808h(InterfaceC9811ju interfaceC9811ju) {
        this.f44084a = interfaceC9811ju;
    }

    public C9808h(Function function) {
        this.f44085vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44084a != null ? this.f44084a : this.f44085vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44084a = null;
            this.f44085vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getActiveSimOperatorStr() {
        if (this.f44084a != null) {
            return this.f44084a.getActiveSimOperatorStr();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getAndroidId() {
        if (this.f44084a != null) {
            return this.f44084a.getAndroidId();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getAsyncWifiMac() {
        if (this.f44084a != null) {
            return this.f44084a.getAsyncWifiMac();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getBoot() {
        if (this.f44084a != null) {
            return this.f44084a.getBoot();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getBuildSerial() {
        if (this.f44084a != null) {
            return this.f44084a.getBuildSerial();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getCarrierName() {
        if (this.f44084a != null) {
            return this.f44084a.getCarrierName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getCompilingTime() {
        if (this.f44084a != null) {
            return this.f44084a.getCompilingTime();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getDeviceModel() {
        if (this.f44084a != null) {
            return this.f44084a.getDeviceModel();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getDeviceName() {
        if (this.f44084a != null) {
            return this.f44084a.getDeviceName();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getDeviceType(boolean z) {
        if (this.f44084a != null) {
            return this.f44084a.getDeviceType(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, Boolean.valueOf(z));
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getDisplayDpi() {
        if (this.f44084a != null) {
            return this.f44084a.getDisplayDpi();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getEmuiInfo() {
        if (this.f44084a != null) {
            return this.f44084a.getEmuiInfo();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getImei(Boolean bool) {
        if (this.f44084a != null) {
            return this.f44084a.getImei(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        sparseArray.put(1, bool);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getImsi(Boolean bool) {
        if (this.f44084a != null) {
            return this.f44084a.getImsi(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, bool);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public Map getIpInfoMap(boolean z) {
        if (this.f44084a != null) {
            return this.f44084a.getIpInfoMap(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        sparseArray.put(1, Boolean.valueOf(z));
        return (Map) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getLanguage() {
        if (this.f44084a != null) {
            return this.f44084a.getLanguage();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getLocalLanguage() {
        if (this.f44084a != null) {
            return this.f44084a.getLocalLanguage();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f44085vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.byazt.p634rp.InterfaceC9811ju
    public InterfaceC7653vf getLocation(boolean z) {
        if (this.f44084a != null) {
            return this.f44084a.getLocation(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, Boolean.valueOf(z));
        ?? Apply = this.f44085vf.apply(sparseArray);
        ?? c7649a = Apply;
        if (Apply != 0) {
            c7649a = new C7649a((Function) Apply);
        }
        return (InterfaceC7653vf) c7649a;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMacAddress(Boolean bool) {
        if (this.f44084a != null) {
            return this.f44084a.getMacAddress(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, bool);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMcc() {
        if (this.f44084a != null) {
            return this.f44084a.getMcc();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMcc2() {
        if (this.f44084a != null) {
            return this.f44084a.getMcc2();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMnc() {
        if (this.f44084a != null) {
            return this.f44084a.getMnc();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMnc2() {
        if (this.f44084a != null) {
            return this.f44084a.getMnc2();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getNetworkSignalType(int i) {
        if (this.f44084a != null) {
            return this.f44084a.getNetworkSignalType(i);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        sparseArray.put(1, Integer.valueOf(i));
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String[] getNewIpAddrs(boolean z) {
        if (this.f44084a != null) {
            return this.f44084a.getNewIpAddrs(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String[]) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getOs() {
        if (this.f44084a != null) {
            return this.f44084a.getOs();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getOsVersion() {
        if (this.f44084a != null) {
            return this.f44084a.getOsVersion();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getRealNetworkType(long j) {
        if (this.f44084a != null) {
            return this.f44084a.getRealNetworkType(j);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        sparseArray.put(1, Long.valueOf(j));
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getRom() {
        if (this.f44084a != null) {
            return this.f44084a.getRom();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getRomInfo() {
        if (this.f44084a != null) {
            return this.f44084a.getRomInfo();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSSID(Boolean bool) {
        if (this.f44084a != null) {
            return this.f44084a.getSSID(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        sparseArray.put(1, bool);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public float getScreenBright() {
        if (this.f44084a != null) {
            return this.f44084a.getScreenBright();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        return ((Float) this.f44085vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getScreenHeight() {
        if (this.f44084a != null) {
            return this.f44084a.getScreenHeight();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getScreenWidth() {
        if (this.f44084a != null) {
            return this.f44084a.getScreenWidth();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSimOperator() {
        if (this.f44084a != null) {
            return this.f44084a.getSimOperator();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSimOperatorCode() {
        if (this.f44084a != null) {
            return this.f44084a.getSimOperatorCode();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 45);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getTimeZone() {
        if (this.f44084a != null) {
            return this.f44084a.getTimeZone();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getTimeZoneInt() {
        if (this.f44084a != null) {
            return this.f44084a.getTimeZoneInt();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return ((Integer) this.f44085vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public long getUnlockTime() {
        if (this.f44084a != null) {
            return this.f44084a.getUnlockTime();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 46);
        return ((Long) this.f44085vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getUserAgent() {
        if (this.f44084a != null) {
            return this.f44084a.getUserAgent();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getVendor() {
        if (this.f44084a != null) {
            return this.f44084a.getVendor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getWebViewUA(boolean z) {
        if (this.f44084a != null) {
            return this.f44084a.getWebViewUA(z);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getWifiMac(Boolean bool) {
        if (this.f44084a != null) {
            return this.f44084a.getWifiMac(bool);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        sparseArray.put(1, bool);
        return (String) this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public boolean isScreenOn() {
        if (this.f44084a != null) {
            return this.f44084a.isScreenOn();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        return ((Boolean) this.f44085vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public void registerNetworkMonitor(InterfaceC7652t interfaceC7652t) {
        if (this.f44084a != null) {
            this.f44084a.registerNetworkMonitor(interfaceC7652t);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        if (interfaceC7652t != null) {
            interfaceC7652t = new C7650dt(interfaceC7652t);
        }
        sparseArray.put(1, interfaceC7652t);
        this.f44085vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public void removeNetworkMonitor(InterfaceC7652t interfaceC7652t) {
        if (this.f44084a != null) {
            this.f44084a.removeNetworkMonitor(interfaceC7652t);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        if (interfaceC7652t != null) {
            interfaceC7652t = new C7650dt(interfaceC7652t);
        }
        sparseArray.put(1, interfaceC7652t);
        this.f44085vf.apply(sparseArray);
    }
}
