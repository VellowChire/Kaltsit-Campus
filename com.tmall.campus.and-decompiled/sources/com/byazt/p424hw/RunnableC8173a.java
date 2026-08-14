package com.byazt.p424hw;

import com.byazt.p295cb.C7321l;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hw.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 709, 63})
public class RunnableC8173a implements Runnable {

    /* JADX INFO: renamed from: vf */
    public DownloadInfo f35633vf;

    public RunnableC8173a(DownloadInfo downloadInfo) {
        this.f35633vf = downloadInfo;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        final C8782a c8782aM40720vf;
        if (this.f35633vf == null || (c8782aM40720vf = C8759w.m40707vf().m40720vf(this.f35633vf)) == null) {
            return;
        }
        C8962vf.m41961vf().m41979vf("cleanspace_task", c8782aM40720vf);
        long jLongValue = Double.valueOf((C9030i.m42380vf(this.f35633vf.getId()) + 1.0d) * this.f35633vf.getTotalBytes()).longValue() - this.f35633vf.getCurBytes();
        long jM42389a = C9031ju.m42389a(0L);
        if (C7321l.m30805ju() != null) {
            C7321l.m30805ju();
        }
        C8176t.m37037vf();
        C8176t.m37036a();
        if (C9030i.m42374mj(c8782aM40720vf.mo40693tn())) {
            C8176t.m37038vf(C7321l.getContext());
        }
        long jM42389a2 = C9031ju.m42389a(0L);
        if (jM42389a2 >= jLongValue) {
            c8782aM40720vf.m40826l("1");
            C8754g.m40667vf().m40669vf(c8782aM40720vf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("quite_clean_size", Long.valueOf(jM42389a2 - jM42389a));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            C8962vf.m41961vf().m41983vf("cleanspace_download_after_quite_clean", jSONObject, c8782aM40720vf);
            Downloader.getInstance(C7321l.getContext()).restart(this.f35633vf.getId());
            return;
        }
        if (C7321l.m30805ju() != null) {
            c8782aM40720vf.m40797dt(false);
            C8174dt.m37028vf().m37035vf(c8782aM40720vf.mo40694vf(), new InterfaceC8175i() { // from class: com.byazt.hw.a.1
            });
            if (C7321l.m30805ju().m51624vf(this.f35633vf.getId(), this.f35633vf.getUrl(), true, jLongValue)) {
                c8782aM40720vf.m40816i(true);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("show_dialog_result", 3);
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        C8962vf.m41961vf().m41983vf("cleanspace_window_show", jSONObject2, c8782aM40720vf);
    }
}
