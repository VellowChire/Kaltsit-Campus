package com.byazt.p314cw;

import android.text.TextUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.byazt.p295cb.C7316fo;
import com.byazt.p295cb.C7321l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8271fo;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.InterfaceC10584dt;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 16})
public class C7443vf implements InterfaceC7438g {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt f31333vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt m31371vf() {
        return f31333vf;
    }

    @Override // com.byazt.p314cw.InterfaceC7438g
    /* JADX INFO: renamed from: vf */
    public boolean mo31361vf(final C8782a c8782a, int i, final InterfaceC7445y interfaceC7445y) {
        DownloadInfo downloadInfoM37739a;
        if (c8782a == null || c8782a.m40852tc() || !m31373vf(c8782a)) {
            return false;
        }
        if (!TextUtils.isEmpty(c8782a.m40866x())) {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37746vf(c8782a.m40866x(), null, true);
        } else {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37739a(c8782a.mo40694vf());
        }
        if (downloadInfoM37739a == null) {
            return false;
        }
        long jM30702vf = C7316fo.m30702vf(downloadInfoM37739a.getId(), downloadInfoM37739a.getCurBytes(), downloadInfoM37739a.getTotalBytes());
        long totalBytes = downloadInfoM37739a.getTotalBytes();
        if (jM30702vf <= 0 || totalBytes <= 0 || totalBytes > m31370vf(c8782a.mo40693tn())) {
            return false;
        }
        f31333vf = new InterfaceC10584dt() { // from class: com.byazt.cw.vf.1
            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: vf */
            public void mo30844vf() {
                InterfaceC10584dt unused = C7443vf.f31333vf = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782a);
            }

            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: a */
            public void mo30843a() {
                InterfaceC10584dt unused = C7443vf.f31333vf = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", EventBusEnum.ResultType.RESULT_CANCEL);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782a);
                interfaceC7445y.mo30781vf(c8782a);
            }
        };
        TTDelegateActivity.m78435vf(c8782a, String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", C9031ju.m42412vf(totalBytes - jM30702vf)), "继续", "暂停");
        c8782a.m40812h(true);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private int m31370vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("pause_optimise_apk_size", 100) * 1048576;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31373vf(InterfaceC8783vf interfaceC8783vf) {
        return C9030i.m42383vf(interfaceC8783vf).m37116vf("pause_optimise_apk_size_switch", 0) == 1 && interfaceC8783vf.mo40676cz();
    }
}
