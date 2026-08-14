package com.byazt.p437ij;

import android.content.Context;
import android.util.SparseArray;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.lra.InterfaceC8855i;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8574w;
import com.byazt.p537nb.C9093h;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11147xj;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1141, 1856})
public class PageWebView extends FrameLayout implements InterfaceC8855i {

    /* JADX INFO: renamed from: vf */
    public static final SparseArray<WeakReference<DownloadListener>> f36820vf = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public SSWebView f36821a;

    /* JADX INFO: renamed from: dt */
    public C7088k f36822dt;

    /* JADX INFO: renamed from: i */
    public C9397gn f36823i;

    /* JADX INFO: renamed from: t */
    public Context f36824t;

    /* JADX INFO: renamed from: w */
    public C9093h f36825w;

    @Override // com.byazt.lra.InterfaceC8855i
    /* JADX INFO: renamed from: vf */
    public void mo38321vf(boolean z, JSONArray jSONArray) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m38317vf(JSONObject jSONObject, DownloadListener downloadListener) {
        if (downloadListener == null || jSONObject == null) {
            return;
        }
        f36820vf.put(jSONObject.hashCode(), new WeakReference<>(downloadListener));
    }

    /* JADX INFO: renamed from: vf */
    public static void m38316vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            f36820vf.remove(jSONObject.hashCode());
        }
    }

    public PageWebView(@NonNull Context context) {
        super(context);
        this.f36824t = context;
        SSWebView sSWebView = new SSWebView(context);
        this.f36821a = sSWebView;
        sSWebView.setMaterialMeta(C11147xj.m54690vf(this.f36822dt));
        addView(this.f36821a);
    }

    public void setUGenContext(C9093h c9093h) {
        this.f36825w = c9093h;
    }

    public void setMeta(C7088k c7088k) {
        this.f36822dt = c7088k;
        SSWebView sSWebView = this.f36821a;
        if (sSWebView != null) {
            sSWebView.setMaterialMeta(C11147xj.m54690vf(c7088k));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38319vf() {
        Map<String, Object> mapM42642a;
        if (this.f36821a == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f36822dt);
        this.f36823i = new C9397gn(this.f36824t);
        C9093h c9093h = this.f36825w;
        if (c9093h != null && (mapM42642a = c9093h.m42642a()) != null && mapM42642a.containsKey("key_reward_page")) {
            Object obj = mapM42642a.get("key_reward_page");
            if (obj instanceof Map) {
                this.f36823i.m44596vf((Map<String, Object>) obj);
            }
        }
        this.f36823i.m44518a(this.f36821a).m44580vf(this.f36822dt).m44572t(arrayList).m44519a(this.f36822dt.mo28171dt()).m44528dt(this.f36822dt.mo28488w_()).m44570t(7).m44595vf(C11136po.m54473a(this.f36822dt)).m44545i(C11136po.m54545tn(this.f36822dt)).m44592vf(this.f36821a).m44598vf(true).m44517a(C10635y.m51845vf(this.f36822dt)).m44591vf((InterfaceC8855i) this);
        this.f36821a.setWebViewClient(new C10864dt(this.f36824t, this.f36823i, this.f36822dt.mo28171dt(), new C8574w(this.f36822dt, this.f36821a), null));
        this.f36821a.setWebChromeClient(new C10865t(this.f36823i));
    }

    /* JADX INFO: renamed from: a */
    public void m38318a(final JSONObject jSONObject) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.ij.PageWebView.1
            @Override // java.lang.Runnable
            public void run() {
                PageWebView.this.m38314t(jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m38314t(JSONObject jSONObject) {
        WeakReference<DownloadListener> weakReference;
        C10863a.m53018vf(this.f36824t).m53022vf(false).m53021a(false).m53024vf(this.f36821a);
        SSWebView sSWebView = this.f36821a;
        if (sSWebView != null) {
            C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f36822dt));
        }
        this.f36821a.setMixedContentMode(0);
        if (jSONObject == null || (weakReference = f36820vf.get(jSONObject.hashCode())) == null || weakReference.get() == null) {
            return;
        }
        this.f36821a.setDownloadListener(weakReference.get());
    }

    /* JADX INFO: renamed from: vf */
    public void m38320vf(String str) {
        SSWebView sSWebView = this.f36821a;
        if (sSWebView != null) {
            sSWebView.loadUrl(str);
        }
    }
}
