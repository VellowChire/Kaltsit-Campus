package com.ubixnow.ooooo;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: InterstitalLoadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class Oooo000 extends o000O0Oo {
    private OooOOOO OooO0oO;
    private UMNCustomInterstitalAdapter OooO0oo;

    public Oooo000(Context context, BaseDevConfig baseDevConfig) {
        super(context, baseDevConfig);
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public oo0o0O0 OooO00o(Context context) {
        if (this.OooO0oO == null) {
            this.OooO0oO = new OooOOOO(context);
        }
        return this.OooO0oO;
    }

    public void OooO0o() {
        this.OooO0O0 = null;
        UMNCustomInterstitalAdapter uMNCustomInterstitalAdapter = this.OooO0oo;
        if (uMNCustomInterstitalAdapter != null) {
            uMNCustomInterstitalAdapter.destory();
        }
    }

    public boolean OooO0oO() {
        o000O00O o000o00o;
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 == null || (o000o00o = o000o0.OooOO0O) == null) {
            return false;
        }
        return ((UMNCustomInterstitalAdapter) o000o00o.getAbsBaseAdapter()).isValid();
    }

    public o000O0 OooO00o(UMNEcpmInfo uMNEcpmInfo) {
        o000O0 o000o0OooO00o = OooO00o("5");
        o000o0OooO00o.OooOOoo = uMNEcpmInfo;
        OooO0O0("5");
        return o000o0OooO00o;
    }

    public void OooO00o(o000O00 o000o00) {
        o000O0 o000o0 = this.OooO0Oo;
        o000o0.OooO0Oo.OooO0OO = 2;
        o000o0.OooOOo0 = o000o00;
        int iOooO00o = oO00OOOo.OooO00o(this.OooO0Oo.OooO0Oo.OooO00o.slotId + o0OO000.o000000O.OooOO0o, 0);
        BaseDevConfig baseDevConfig = this.OooO0Oo.OooO0Oo.OooO00o;
        o000o00.startCountDown(iOooO00o, baseDevConfig != null ? baseDevConfig.timeout : 0);
        super.OooO0O0();
    }

    public void OooO00o(Activity activity, OooOo00 oooOo00) {
        oO00o00O.OooO0O0("插屏展示广告");
        o000O00O o000o00o = this.OooO0Oo.OooOO0O;
        if (o000o00o != null) {
            UMNCustomInterstitalAdapter uMNCustomInterstitalAdapter = (UMNCustomInterstitalAdapter) o000o00o.getAbsBaseAdapter();
            this.OooO0oo = uMNCustomInterstitalAdapter;
            uMNCustomInterstitalAdapter.setEventListener(oooOo00);
            this.OooO0oo.show(activity);
            return;
        }
        if (oooOo00 != null) {
            oooOo00.onShowError(new ErrorInfo(oO00o00.ubix_cantShowIntertital, oO00o00.ubix_cantShowIntertital_msg).setInfo((Object) this.OooO0Oo.OooOO0O));
        }
        oO00o00O.OooO0O0("插屏广告未找到可以展示的广告");
    }

    public o000O00O OooO00o(ErrorInfo errorInfo) {
        OooOOOO oooOOOO = this.OooO0oO;
        if (oooOOOO != null) {
            return oooOOOO.OooO00o(this.OooO0Oo, errorInfo, true);
        }
        return null;
    }
}
