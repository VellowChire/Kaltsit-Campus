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
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.InterfaceC10584dt;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cw.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 80})
public class C7444w implements InterfaceC7438g {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt f31337vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt m31375vf() {
        return f31337vf;
    }

    @Override // com.byazt.p314cw.InterfaceC7438g
    /* JADX INFO: renamed from: vf */
    public boolean mo31361vf(final C8782a c8782a, int i, final InterfaceC7445y interfaceC7445y) {
        DownloadInfo downloadInfoM37739a;
        int iM30701vf;
        if (c8782a == null || c8782a.m40792dg() || !m31377vf(c8782a)) {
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
        long curBytes = downloadInfoM37739a.getCurBytes();
        long totalBytes = downloadInfoM37739a.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0 || (iM30701vf = C7316fo.m30701vf(downloadInfoM37739a.getId(), (int) ((curBytes * 100) / totalBytes))) <= m31374vf(c8782a.mo40693tn())) {
            return false;
        }
        f31337vf = new InterfaceC10584dt() { // from class: com.byazt.cw.w.1
            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: vf */
            public void mo30844vf() {
                InterfaceC10584dt unused = C7444w.f31337vf = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782a);
            }

            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: a */
            public void mo30843a() {
                InterfaceC10584dt unused = C7444w.f31337vf = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", EventBusEnum.ResultType.RESULT_CANCEL);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782a);
                interfaceC7445y.mo30781vf(c8782a);
            }
        };
        TTDelegateActivity.m78420a(c8782a, String.format("已下载%s%%，即将下载完成，是否继续下载？", Integer.valueOf(iM30701vf)), "继续", "暂停");
        c8782a.m40828lg(true);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private int m31374vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("pause_optimise_download_percent", 50);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31377vf(InterfaceC8783vf interfaceC8783vf) {
        return C9030i.m42383vf(interfaceC8783vf).m37116vf("pause_optimise_download_percent_switch", 0) == 1 && interfaceC8783vf.mo40676cz();
    }
}
