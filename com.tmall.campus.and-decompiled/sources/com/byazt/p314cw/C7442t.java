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
import com.byazt.p757wx.InterfaceC10586t;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cw.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 15})
public class C7442t implements InterfaceC7441mj {

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t f31319a;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt f31320vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt m31364vf() {
        return f31320vf;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t m31362a() {
        return f31319a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m31368vf(InterfaceC10586t interfaceC10586t) {
        f31319a = interfaceC10586t;
    }

    @Override // com.byazt.p314cw.InterfaceC7441mj
    /* JADX INFO: renamed from: vf */
    public boolean mo31356vf(final C8782a c8782a, int i, final InterfaceC7445y interfaceC7445y, final InterfaceC10586t interfaceC10586t) {
        DownloadInfo downloadInfoM37739a;
        String str;
        if (c8782a == null || !m31369vf(c8782a)) {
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
        if (curBytes < 0 || totalBytes <= 0) {
            return false;
        }
        final int iM30701vf = C7316fo.m30701vf(downloadInfoM37739a.getId(), (int) ((100 * curBytes) / totalBytes));
        final int i2 = (int) (curBytes / 1048576);
        boolean z = iM30701vf > m31363vf(c8782a.mo40693tn());
        f31320vf = new InterfaceC10584dt() { // from class: com.byazt.cw.t.1
            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: vf */
            public void mo30844vf() {
                InterfaceC10584dt unused = C7442t.f31320vf = null;
                C7442t.this.m31366vf(iM30701vf, i2, i2, c8782a, "download_percent_cancel", "confirm");
            }

            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: a */
            public void mo30843a() {
                InterfaceC10584dt unused = C7442t.f31320vf = null;
                C7442t.this.m31366vf(iM30701vf, i2, i2, c8782a, "download_percent_cancel", EventBusEnum.ResultType.RESULT_CANCEL);
                interfaceC7445y.mo30781vf(c8782a);
            }
        };
        String strM42412vf = C9031ju.m42412vf(C7316fo.m30702vf(c8782a.mo40693tn(), curBytes, totalBytes));
        if (z) {
            str = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", strM42412vf, C9031ju.m42412vf(totalBytes - curBytes));
        } else {
            str = String.format("该任务已下载%s，即将下载完成，是否继续下载？", strM42412vf);
        }
        String str2 = str;
        if (interfaceC10586t != null) {
            m31368vf(new InterfaceC10586t() { // from class: com.byazt.cw.t.2
                @Override // com.byazt.p757wx.InterfaceC10586t
                public void delete() {
                    InterfaceC10584dt unused = C7442t.f31320vf = null;
                    C7442t.this.m31366vf(iM30701vf, i2, i2, c8782a, "download_percent_cancel", AtomString.ATOM_delete);
                    interfaceC10586t.delete();
                }
            });
        }
        TTDelegateActivity.m78421a(c8782a, str2, "继续", "暂停", "删除");
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private int m31363vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("cancel_pause_optimise_download_percent_value", 50);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31369vf(InterfaceC8783vf interfaceC8783vf) {
        return C9030i.m42383vf(interfaceC8783vf).m37116vf("cancel_pause_optimise_download_percent_retain_switch", 0) == 1 && interfaceC8783vf.mo40676cz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31366vf(int i, int i2, int i3, C8782a c8782a, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("pause_cancel_optimise", jSONObject, c8782a);
    }
}
