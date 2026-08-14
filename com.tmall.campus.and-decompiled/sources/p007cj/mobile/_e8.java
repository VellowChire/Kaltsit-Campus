package p007cj.mobile;

import android.text.TextUtils;
import java.nio.charset.Charset;
import mtopsdk.network.util.Constants;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.C1936_a;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _e8 implements _e7 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _hw f809_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f810_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _e9 f811_c;

    public _e8(_e9 _e9Var, _hw _hwVar, String str) {
        this.f811_c = _e9Var;
        this.f809_a = _hwVar;
        this.f810_b = str;
    }

    @Override // p007cj.mobile._e7
    /* JADX INFO: renamed from: _a */
    public final void mo597_a(C1936_a c1936_a) {
        if (!TextUtils.isEmpty(c1936_a.f2489_e)) {
            c1936_a.f2485_a.put(Constants.Protocol.CONTENT_LENGTH, String.valueOf(c1936_a.f2489_e.getBytes(Charset.forName("UTF-8")).length));
        }
        c1936_a.f2485_a.put("Content-Type", "application/json");
    }

    @Override // p007cj.mobile._e7
    /* JADX INFO: renamed from: _a */
    public final void mo598_a(C1936_a c1936_a, int i, String str) {
        String strM1214_a;
        this.f811_c.f814_c.set(false);
        Logger.m1202d("HttpConfigPolicyLoader:" + String.format("Load with code:%d, result:%s", Integer.valueOf(i), ""));
        if (i != 1) {
            this.f809_a.mo506_c(String.format("HttpConfigPolicyLoader Load failed on url:%s", this.f810_b));
            return;
        }
        try {
            strM1214_a = C1973_a.m1214_a(PtgAdSdk.getConfig().getMediaSecret(), c1936_a.f2490_f);
        } catch (Exception unused) {
            strM1214_a = null;
        }
        if (TextUtils.isEmpty(strM1214_a)) {
            Error error = this.f811_c.f812_a;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, "Policy 文件解析失败", (Object) null));
            }
            this.f809_a.mo506_c(String.format("HttpConfigPolicyLoader parsing failed on url:%s", this.f810_b));
            return;
        }
        _cg _cgVar = new _cg();
        _ck _ckVar = new _ck();
        if (!_ckVar.m525_c(strM1214_a)) {
            Error error2 = this.f811_c.f812_a;
            if (error2 != null) {
                error2.onError(new AdErrorImpl(10019, "Policy 数据解析失败", (Object) null));
            }
            this.f809_a.mo506_c(String.format("HttpConfigPolicyLoader DispatchSdkConfig Unmarshal Json failed on url:%s, body:%s", this.f810_b, strM1214_a));
            return;
        }
        if (!_cgVar.m508_a(strM1214_a, _ckVar)) {
            Error error3 = this.f811_c.f812_a;
            if (error3 != null) {
                error3.onError(new AdErrorImpl(10019, "Policy 数据解析失败", (Object) null));
            }
            this.f809_a.mo506_c(String.format("HttpConfigPolicyLoader DispatchPolicy Unmarshal Json failed on url:%s, body:%s", this.f810_b, strM1214_a));
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("HttpConfigPolicyLoader policy fetched version: ");
        sbM779_a.append(_ckVar.f603_g);
        Logger.m1209i(sbM779_a.toString());
        this.f809_a.mo503_a(_cgVar, _ckVar);
        this.f809_a.mo505_b(strM1214_a);
        this.f809_a.mo504_a(strM1214_a);
    }
}
