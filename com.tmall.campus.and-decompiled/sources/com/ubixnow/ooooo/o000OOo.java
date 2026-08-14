package com.ubixnow.ooooo;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: RewardLoadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o000OOo extends o000O0Oo {
    private o0OO00O OooO0oO;
    private UMNCustomRewardAdapter OooO0oo;

    public o000OOo(Context context, BaseDevConfig baseDevConfig) {
        super(context, baseDevConfig);
    }

    @Override // com.ubixnow.ooooo.o000O0Oo
    public oo0o0O0 OooO00o(Context context) {
        if (this.OooO0oO == null) {
            this.OooO0oO = new o0OO00O(context);
        }
        return this.OooO0oO;
    }

    public void OooO0o() {
        this.OooO0O0 = null;
        UMNCustomRewardAdapter uMNCustomRewardAdapter = this.OooO0oo;
        if (uMNCustomRewardAdapter != null) {
            uMNCustomRewardAdapter.destory();
        }
    }

    public boolean OooO0oO() {
        o000O00O o000o00o;
        o000O0 o000o0 = this.OooO0Oo;
        if (o000o0 == null || (o000o00o = o000o0.OooOO0O) == null) {
            return false;
        }
        return ((UMNCustomRewardAdapter) o000o00o.getAbsBaseAdapter()).isValid();
    }

    public o000O0 OooO00o(UMNEcpmInfo uMNEcpmInfo) {
        o000O0 o000o0OooO00o = OooO00o(o0OO000.OooO0OO.OooO0oo);
        o000o0OooO00o.OooOOoo = uMNEcpmInfo;
        OooO0O0("3");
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

    public void OooO00o(Activity activity, oo0o0Oo oo0o0oo) {
        oO00o00O.OooO0O0("showAd 激励视频");
        o000O00O o000o00o = this.OooO0Oo.OooOO0O;
        if (o000o00o != null) {
            UMNCustomRewardAdapter uMNCustomRewardAdapter = (UMNCustomRewardAdapter) o000o00o.getAbsBaseAdapter();
            this.OooO0oo = uMNCustomRewardAdapter;
            uMNCustomRewardAdapter.setEventListener(oo0o0oo);
            this.OooO0oo.show(activity);
            return;
        }
        if (oo0o0oo != null) {
            oo0o0oo.onShowError(new ErrorInfo(oO00o00.ubix_cantShowSplash, oO00o00.ubix_cantShowSplash_msg));
        }
        oO00o00O.OooO0O0("激励视频广告未找到可以展示的广告");
    }

    public o000O00O OooO00o(ErrorInfo errorInfo) {
        o0OO00O o0oo00o = this.OooO0oO;
        if (o0oo00o != null) {
            return o0oo00o.OooO00o(this.OooO0Oo, errorInfo, true);
        }
        return null;
    }
}
