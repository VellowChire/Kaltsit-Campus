package com.mobile.auth.gatewayauth.manager;

import com.mobile.auth.O0o0;
import com.mobile.auth.O0o00;
import com.mobile.auth.O0o000;
import com.mobile.auth.OoO0o;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.model.VendorConfig;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class O0000O0o {
    private SystemManager O000000o;
    private O000000o O00000Oo;
    private O000000o O00000o;
    private O000000o O00000o0;
    private O000000o O00000oO;
    private O00000o O00000oo;
    private boolean O0000O0o = false;

    public O0000O0o(SystemManager systemManager, O00000o o00000o) {
        this.O000000o = systemManager;
        this.O00000oo = o00000o;
        this.O00000Oo = new OoO0o(systemManager.O00000oO(), this.O00000oo);
        this.O00000o0 = new O0o00(this.O000000o.O00000oO(), this.O00000oo);
        this.O00000o = new O0o000(this.O000000o.O00000oO(), this.O00000oo);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public O000000o O000000o(String str) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -1350608857:
                    b = !str.equals(Constant.VENDOR_CTCC) ? (byte) -1 : (byte) 2;
                    break;
                case 95009260:
                    if (str.equals(Constant.VENDOR_CUCC)) {
                        b = 1;
                        break;
                    }
                    break;
                case 880255494:
                    if (str.equals(Constant.VENDOR_NTCM)) {
                        b = 3;
                        break;
                    }
                    break;
                case 880617272:
                    if (str.equals(Constant.VENDOR_CMCC)) {
                        b = 0;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (b == 0) {
                return this.O00000Oo;
            }
            if (b == 1) {
                return this.O00000o0;
            }
            if (b == 2) {
                return this.O00000o;
            }
            if (b != 3) {
                return null;
            }
            return this.O00000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public boolean O000000o() {
        try {
            return this.O0000O0o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public boolean O000000o(VendorSdkInfoManager vendorSdkInfoManager, boolean z, boolean z2) {
        int i;
        O0o000 o0o000;
        O0o000 o0o0002;
        String channelCode;
        O0o00 o0o00;
        O0o00 o0o002;
        String channelCode2;
        try {
            VendorConfig vendorConfigO000000o = vendorSdkInfoManager.O000000o(1);
            VendorConfig vendorConfigO000000o2 = vendorSdkInfoManager.O000000o(2);
            VendorConfig vendorConfigO000000o3 = vendorSdkInfoManager.O000000o(3);
            if (vendorConfigO000000o != null) {
                if (vendorSdkInfoManager.O00000o() != null) {
                    this.O00000Oo.O00000o0();
                    if (Constant.VENDOR_CMCC_TYPE1.equals(vendorSdkInfoManager.O00000o().getSupplierSdkType())) {
                        this.O0000O0o = false;
                        ((OoO0o) this.O00000Oo).O000000o(vendorSdkInfoManager.O00000o().getChannelCode());
                        ((OoO0o) this.O00000Oo).O00000Oo(false);
                        if (vendorSdkInfoManager.O00000o().getAppId().equals(((OoO0o) this.O00000Oo).O00000o())) {
                            vendorSdkInfoManager.O000000o((DispatchInfoItem) null);
                        } else {
                            this.O00000Oo.O000000o(vendorSdkInfoManager.O00000o().getAppId(), vendorSdkInfoManager.O00000o().getAppSecret());
                        }
                        com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000oO(false);
                    } else if (Constant.VENDOR_CMCC_BJYD.equals(vendorSdkInfoManager.O00000o().getSupplierSdkType())) {
                        this.O00000Oo.O00000o0();
                        OoO0o ooO0o = new OoO0o(this.O000000o.O00000oO(), this.O00000oo);
                        this.O00000Oo = ooO0o;
                        ooO0o.O000000o(vendorSdkInfoManager.O00000o().getAppId(), vendorSdkInfoManager.O00000o().getAppSecret());
                        ((OoO0o) this.O00000Oo).O000000o(vendorSdkInfoManager.O00000o().getChannelCode());
                        ((OoO0o) this.O00000Oo).O00000Oo(true);
                    } else if (Constant.VENDOR_CMCC_NTYD.equals(vendorSdkInfoManager.O00000o().getSupplierSdkType())) {
                        if (this.O00000oO == null) {
                            this.O00000oO = new O0o0(this.O000000o.O00000oO(), this.O00000oo);
                        }
                        this.O00000oO.O000000o(vendorSdkInfoManager.O00000o().getAppId(), vendorSdkInfoManager.O00000o().getAppSecret());
                        ((O0o0) this.O00000oO).O000000o(vendorSdkInfoManager.O00000o().getChannelCode());
                        this.O0000O0o = true;
                        com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000oO(true);
                    }
                } else {
                    this.O00000Oo.O000000o(vendorConfigO000000o.getVendorAccessId(), vendorConfigO000000o.getVendorAccessSecret());
                    ((OoO0o) this.O00000Oo).O00000Oo(false);
                    ((OoO0o) this.O00000Oo).O000000o("");
                    this.O0000O0o = false;
                }
                i = 1;
            } else {
                i = 0;
            }
            if (vendorConfigO000000o2 != null) {
                if (vendorSdkInfoManager.O00000oO() != null) {
                    if (Constant.VENDOR_CUCC_TYPE1.equals(vendorSdkInfoManager.O00000oO().getSupplierSdkType())) {
                        ((O0o00) this.O00000o0).O000000o(vendorSdkInfoManager.O00000oO().getChannelCode());
                        if (vendorSdkInfoManager.O00000oO().getAppId().equals(vendorConfigO000000o2.getVendorAccessId())) {
                            vendorSdkInfoManager.O00000Oo((DispatchInfoItem) null);
                            i++;
                        } else {
                            this.O00000o0.O000000o(vendorSdkInfoManager.O00000oO().getAppId(), vendorSdkInfoManager.O00000oO().getAppSecret());
                            o0o002 = (O0o00) this.O00000o0;
                            channelCode2 = vendorSdkInfoManager.O00000oO().getChannelCode();
                        }
                    } else if (Constant.VENDOR_CUCC_TYPE2.equals(vendorSdkInfoManager.O00000oO().getSupplierSdkType())) {
                        this.O00000o0.O000000o(vendorSdkInfoManager.O00000oO().getAppId(), vendorSdkInfoManager.O00000oO().getAppSecret());
                        o0o002 = (O0o00) this.O00000o0;
                        channelCode2 = vendorSdkInfoManager.O00000oO().getChannelCode();
                    } else {
                        this.O00000o0.O000000o(vendorConfigO000000o2.getVendorAccessId(), vendorConfigO000000o2.getVendorAccessSecret());
                        o0o00 = (O0o00) this.O00000o0;
                    }
                    o0o002.O000000o(channelCode2);
                    i++;
                } else {
                    this.O00000o0.O000000o(vendorConfigO000000o2.getVendorAccessId(), vendorConfigO000000o2.getVendorAccessSecret());
                    o0o00 = (O0o00) this.O00000o0;
                }
                o0o00.O000000o("");
                i++;
            }
            if (vendorConfigO000000o3 != null) {
                if (vendorSdkInfoManager.O00000oo() != null) {
                    if (Constant.VENDOR_CTCC_TYPE1.equals(vendorSdkInfoManager.O00000oo().getSupplierSdkType())) {
                        ((O0o000) this.O00000o).O000000o(vendorSdkInfoManager.O00000oo().getChannelCode());
                        if (vendorSdkInfoManager.O00000oo().getAppId().equals(vendorConfigO000000o3.getVendorAccessId())) {
                            vendorSdkInfoManager.O00000o0(null);
                            i++;
                        } else {
                            this.O00000o.O000000o(vendorSdkInfoManager.O00000oo().getAppId(), vendorSdkInfoManager.O00000oo().getAppSecret());
                            o0o0002 = (O0o000) this.O00000o;
                            channelCode = vendorSdkInfoManager.O00000oo().getChannelCode();
                        }
                    } else if (Constant.VENDOR_CTCC_TYPE2.equals(vendorSdkInfoManager.O00000oo().getSupplierSdkType())) {
                        this.O00000o.O000000o(vendorSdkInfoManager.O00000oo().getAppId(), vendorSdkInfoManager.O00000oo().getAppSecret());
                        o0o0002 = (O0o000) this.O00000o;
                        channelCode = vendorSdkInfoManager.O00000oo().getChannelCode();
                    } else {
                        this.O00000o.O000000o(vendorConfigO000000o3.getVendorAccessId(), vendorConfigO000000o3.getVendorAccessSecret());
                        o0o000 = (O0o000) this.O00000o;
                    }
                    o0o0002.O000000o(channelCode);
                    i++;
                } else {
                    this.O00000o.O000000o(vendorConfigO000000o3.getVendorAccessId(), vendorConfigO000000o3.getVendorAccessSecret());
                    o0o000 = (O0o000) this.O00000o;
                }
                o0o000.O000000o("");
                i++;
            }
            if (z) {
                if (z2) {
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O000000o(true);
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000Oo(false);
                } else {
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o(true);
                    com.mobile.auth.gatewayauth.utils.O00000o0.O000000o().O00000o0(false);
                }
            }
            return i >= 3;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public List<O000000o> O00000Oo() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.O00000Oo);
            arrayList.add(this.O00000o0);
            arrayList.add(this.O00000o);
            arrayList.add(this.O00000oO);
            return arrayList;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
