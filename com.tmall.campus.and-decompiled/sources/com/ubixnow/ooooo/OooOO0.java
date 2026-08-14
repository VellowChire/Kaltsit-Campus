package com.ubixnow.ooooo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: BannerLoadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class OooOO0 extends o000O0Oo {
    private UMNCustomBannerAdapter OooO0oO;
    private OooO0OO OooO0oo;

    public OooOO0(Context context, BaseDevConfig baseDevConfig) {
        super(context, baseDevConfig);
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public oo0o0O0 OooO00o(Context context) {
        if (this.OooO0oo == null) {
            this.OooO0oo = new OooO0OO(context);
        }
        return this.OooO0oo;
    }

    public void OooO0o() {
        this.OooO0O0 = null;
        UMNCustomBannerAdapter uMNCustomBannerAdapter = this.OooO0oO;
        if (uMNCustomBannerAdapter != null) {
            uMNCustomBannerAdapter.destory();
        }
        super.OooO0OO();
    }

    public View OooO0oO() {
        try {
            if (this.OooO0oO == null) {
                this.OooO0oO = (UMNCustomBannerAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("manger: ");
            sb.append(this.OooO0oO != null);
            oO00o00O.OooO0O0("-----getBannerView", sb.toString());
            return this.OooO0oO.getView();
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean OooO0oo() {
        o000O00O o000o00o;
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 == null || (o000o00o = o000o0.OooOO0O) == null) {
            return false;
        }
        return ((UMNCustomBannerAdapter) o000o00o.getAbsBaseAdapter()).isValid();
    }

    public o000O0 OooO00o(UMNEcpmInfo uMNEcpmInfo) {
        o000O0 o000o0OooO00o = OooO00o(o0OO000.OooO0OO.OooO);
        o000o0OooO00o.OooOOoo = uMNEcpmInfo;
        OooO0O0("4");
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

    public void OooO00o(ViewGroup viewGroup, OooO0o oooO0o) {
        oO00o00O.OooO0O0("Banner横幅展示广告");
        o000O00O o000o00o = this.OooO0Oo.OooOO0O;
        if (o000o00o != null) {
            this.OooO0oO = (UMNCustomBannerAdapter) o000o00o.getAbsBaseAdapter();
            ((UMNCustomBannerAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter()).setEventListener(oooO0o);
            ((UMNCustomBannerAdapter) this.OooO0Oo.OooOO0O.getAbsBaseAdapter()).show(viewGroup);
        } else {
            if (oooO0o != null) {
                oooO0o.onShowError(new ErrorInfo(oO00o00.ubix_cantShowSplash, oO00o00.ubix_cantShowSplash_msg));
            }
            oO00o00O.OooO0O0("Banner横幅未找到可以展示的广告");
        }
    }

    public o000O00O OooO00o(ErrorInfo errorInfo) {
        OooO0OO oooO0OO = this.OooO0oo;
        if (oooO0OO != null) {
            return oooO0OO.OooO00o(this.OooO0Oo, errorInfo, true);
        }
        return null;
    }
}
