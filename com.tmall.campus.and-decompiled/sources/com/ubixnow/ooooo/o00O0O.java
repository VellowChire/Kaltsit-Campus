package com.ubixnow.ooooo;

import android.content.Context;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAdapter;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: NativeAdLoadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00O0O extends o000O0Oo {
    private o00Ooo OooO0oO;

    public o00O0O(Context context, BaseDevConfig baseDevConfig) {
        super(context, baseDevConfig);
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public oo0o0O0 OooO00o(Context context) {
        if (this.OooO0oO == null) {
            this.OooO0oO = new o00Ooo(context);
        }
        return this.OooO0oO;
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public void OooO0OO() {
        super.OooO0OO();
    }

    public void OooO0o() {
    }

    public boolean OooO0oO() {
        o000O00O o000o00o;
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 == null || (o000o00o = o000o0.OooOO0O) == null) {
            return false;
        }
        return ((UMNCustomNativeAdapter) o000o00o.getAbsBaseAdapter()).isValid();
    }

    public o000O0 OooO00o(UMNEcpmInfo uMNEcpmInfo) {
        o000O0 o000o0OooO00o = OooO00o("3");
        o000o0OooO00o.OooOOoo = uMNEcpmInfo;
        OooO0O0("2");
        BaseDevConfig baseDevConfig = this.OooO00o;
        if (baseDevConfig instanceof UMNNativeParams) {
            this.OooO0Oo.OooO0Oo.OooO0OO = ((UMNNativeParams) baseDevConfig).adStyle;
        }
        return o000o0OooO00o;
    }

    public o000O00O OooO00o(ErrorInfo errorInfo) {
        o00Ooo o00ooo = this.OooO0oO;
        if (o00ooo != null) {
            return o00ooo.OooO00o(this.OooO0Oo, errorInfo, true);
        }
        return null;
    }

    public void OooO00o(o000O00 o000o00, UMNNativeParams uMNNativeParams) {
        o000O0 o000o0 = this.OooO0Oo;
        o000o0.OooO0Oo.OooO0OO = uMNNativeParams.adStyle;
        o000o0.OooOOo0 = o000o00;
        int iOooO00o = oO00OOOo.OooO00o(this.OooO0Oo.OooO0Oo.OooO00o.slotId + o0OO000.o000000O.OooOO0o, 0);
        BaseDevConfig baseDevConfig = this.OooO0Oo.OooO0Oo.OooO00o;
        o000o00.startCountDown(iOooO00o, baseDevConfig != null ? baseDevConfig.timeout : 0);
        OooO0o();
        super.OooO0O0();
    }
}
