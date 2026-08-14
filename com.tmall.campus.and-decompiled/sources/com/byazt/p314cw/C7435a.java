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

/* JADX INFO: renamed from: com.byazt.cw.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 63})
public class C7435a implements InterfaceC7441mj {

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t f31305a;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt f31306vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt m31350vf() {
        return f31306vf;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t m31348a() {
        return f31305a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m31354vf(InterfaceC10586t interfaceC10586t) {
        f31305a = interfaceC10586t;
    }

    @Override // com.byazt.p314cw.InterfaceC7441mj
    /* JADX INFO: renamed from: vf */
    public boolean mo31356vf(final C8782a c8782a, int i, final InterfaceC7445y interfaceC7445y, final InterfaceC10586t interfaceC10586t) {
        DownloadInfo downloadInfoM37739a;
        if (c8782a == null || !m31355vf(c8782a)) {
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
        if (jM30702vf >= 0 && totalBytes > 0) {
            if (totalBytes <= m31349vf(c8782a.mo40693tn())) {
                final int i2 = (int) (jM30702vf / 1048576);
                f31306vf = new InterfaceC10584dt() { // from class: com.byazt.cw.a.1
                    @Override // com.byazt.p757wx.InterfaceC10584dt
                    /* JADX INFO: renamed from: vf */
                    public void mo30844vf() {
                        InterfaceC10584dt unused = C7435a.f31306vf = null;
                        C7435a.this.m31352vf(i2, i2, c8782a, "apk_size_cancel", "confirm");
                    }

                    @Override // com.byazt.p757wx.InterfaceC10584dt
                    /* JADX INFO: renamed from: a */
                    public void mo30843a() {
                        InterfaceC10584dt unused = C7435a.f31306vf = null;
                        C7435a.this.m31352vf(i2, i2, c8782a, "apk_size_cancel", EventBusEnum.ResultType.RESULT_CANCEL);
                        interfaceC7445y.mo30781vf(c8782a);
                    }
                };
                String str = String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", C9031ju.m42412vf(totalBytes - jM30702vf));
                if (interfaceC10586t != null) {
                    m31354vf(new InterfaceC10586t() { // from class: com.byazt.cw.a.2
                        @Override // com.byazt.p757wx.InterfaceC10586t
                        public void delete() {
                            InterfaceC10584dt unused = C7435a.f31306vf = null;
                            C7435a.this.m31352vf(i2, i2, c8782a, "apk_size_cancel", AtomString.ATOM_delete);
                            interfaceC10586t.delete();
                        }
                    });
                }
                TTDelegateActivity.m78436vf(c8782a, str, "继续", "暂停", "删除");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private int m31349vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("cancel_pause_optimise_apk_size", 100) * 1048576;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31355vf(InterfaceC8783vf interfaceC8783vf) {
        return C9030i.m42383vf(interfaceC8783vf).m37116vf("cancel_pause_optimise_apk_retain_switch", 0) == 1 && interfaceC8783vf.mo40676cz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31352vf(int i, int i2, C8782a c8782a, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i2));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("pause_cancel_optimise", jSONObject, c8782a);
    }
}
