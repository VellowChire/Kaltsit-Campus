package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.AbstractC23650m;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: RequestAdProcessor.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0o000 extends AbstractC23650m {
    private final o000O0 OooO0OO;
    private final o0O0o0 OooO0Oo;
    private boolean OooO0o0;

    public o0O0o000(o000O0 o000o0, o0O0o0 o0o0o0) {
        this.OooO0OO = o000o0;
        this.OooO0o0 = !o000o0.OooOOO0;
        this.OooO0Oo = o0o0o0;
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23651n OooO00o() {
        return new o0O0o00O(this.OooO0OO);
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23650m.OooO0O0 OooO0OO() {
        return AbstractC23650m.OooO0O0.REQUESTAD;
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(C23655p c23655p) throws Exception {
        oO00o00O.OooO0O0("----RequestAdProcessor ", "更新线上策略完毕");
        byte[] bArrOooO00o = o0OO000o.OooO00o(c23655p.OooO0Oo());
        o0OO o0ooOooO00o = o0OO.OooO00o(o0OO000o.OooO0o0(bArrOooO00o));
        try {
            if (o0ooOooO00o.OooO0OO != 0) {
                oO00OOOo.OooO00o(o0OO000.o000000O.OooOooO + this.OooO0OO.OooO0Oo.OooO00o.slotId, "");
                oO00OOOo.OooO00o(o0OO000.o000000O.OooOoo + this.OooO0OO.OooO0Oo.OooO00o.slotId, "");
                o0oOo0O0.OooO0O0(this.OooO0OO, new ErrorInfo(o0O0o.Oooo0O0, "请求响应解析异常或无配置项", o0ooOooO00o.OooO0OO + "", ""), this.OooO0o0, this.OooO0Oo);
                return;
            }
            o000O0o.OooO00o(o0ooOooO00o.OooO0oo);
            if (o0ooOooO00o.OooO0o) {
                String strOooO0O0 = oO00O0oO.OooO0O0().OooO0O0(o0OO000o.OooO0o0(bArrOooO00o));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO("----RequestAdProcessor ", strOooO0O0);
                }
                oO00OOOo.OooO00o(o0OO000.o000000O.OooOooO + this.OooO0OO.OooO0Oo.OooO00o.slotId, strOooO0O0);
                oO00OOOo.OooO00o(o0OO000.o000000O.OooOoo + this.OooO0OO.OooO0Oo.OooO00o.slotId, o0ooOooO00o.OooO0oO + "");
                oO00OOOo.OooO00o(o0OO000.o000000O.OooOooo + this.OooO0OO.OooO0Oo.OooO00o.slotId, "1");
            } else {
                String strOooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooO + this.OooO0OO.OooO0Oo.OooO00o.slotId);
                if (!TextUtils.isEmpty(strOooO0o0)) {
                    o0ooOooO00o = o0OO.OooO00o(oO00O0oO.OooO00o().OooO00o(strOooO0o0));
                }
            }
            oO00OOOo.OooO00o(o0OO000.o000000O.Oooo000 + this.OooO0OO.OooO0Oo.OooO00o.slotId, System.currentTimeMillis());
            if (this.OooO0o0) {
                o000O0 o000o0 = this.OooO0OO;
                o000o0.OooOOOo = o0ooOooO00o;
                ErrorInfo errorInfoOooO00o = oo0OOoo.OooO00o(o000o0);
                if (errorInfoOooO00o != null) {
                    oO00o00O.OooO0O0("-----Request error:", errorInfoOooO00o.toString());
                    o0oOo0O0.OooO00o(this.OooO0OO, errorInfoOooO00o, this.OooO0o0, this.OooO0Oo);
                    return;
                }
                boolean z = this.OooO0o0;
                if (z) {
                    o0oOo0O0.OooO00o(this.OooO0OO, z);
                    this.OooO0Oo.OooO00o(this.OooO0OO);
                }
            }
        } catch (Exception e) {
            o0oOo0O0.OooO0O0(this.OooO0OO, new ErrorInfo(o0O0o.Oooo0OO, oO00o00.ubix_pbparse_error_msg + e.getMessage(), o0ooOooO00o.OooO0OO + "", ""), this.OooO0o0, this.OooO0Oo);
        }
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(oO0OOO00 oo0ooo00) {
        if (!TextUtils.isEmpty(oo0ooo00.msg) && !oo0ooo00.msg.contains("没有网络连接")) {
            oo0ooo00.msg = oO00o00.networkErrorMsg;
        }
        o0oOo0O0.OooO0O0(this.OooO0OO, new ErrorInfo(o0O0o.Oooo0o0, oo0ooo00.msg, oo0ooo00.code + "", ""), this.OooO0o0, this.OooO0Oo);
    }
}
