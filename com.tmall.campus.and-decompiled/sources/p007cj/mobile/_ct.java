package p007cj.mobile;

import android.os.Handler;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._cu;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ct implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f642_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ AtomicBoolean f643_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ Handler f644_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ Runnable f645_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ _cu.InterfaceC1484_a f646_e;

    /* JADX INFO: renamed from: _f */
    public final /* synthetic */ _cu f647_f;

    public _ct(_cu _cuVar, String str, AtomicBoolean atomicBoolean, Handler handler, _cs _csVar, _d2 _d2Var) {
        this.f647_f = _cuVar;
        this.f642_a = str;
        this.f643_b = atomicBoolean;
        this.f644_c = handler;
        this.f645_d = _csVar;
        this.f646_e = _d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        _cu.InterfaceC1484_a interfaceC1484_a;
        int i;
        _cu _cuVar;
        if (this.f647_f.f648_a.matcher(this.f642_a).matches()) {
            Logger.m1202d("PTG_QM_TAG cut-1");
            if (this.f643_b.getAndSet(true)) {
                return;
            }
            this.f644_c.removeCallbacks(this.f645_d);
            _cu.m537_a(this.f647_f, this.f646_e, 2, -1, "");
            return;
        }
        Logger.m1202d("PTG_QM_TAG cut-2");
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(this.f642_a).openConnection();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.setConnectTimeout(2500);
            httpURLConnection.setReadTimeout(2500);
            httpURLConnection.connect();
            String contentType = httpURLConnection.getContentType();
            String headerField = httpURLConnection.getHeaderField("Content-Disposition");
            long jM536_a = _cu.m536_a(httpURLConnection);
            if (!this.f643_b.get()) {
                if (_cu.m538_a(contentType, headerField)) {
                    Logger.m1202d("PTG_QM_TAG cut-3");
                    this.f644_c.removeCallbacks(this.f645_d);
                    this.f643_b.set(true);
                    _cuVar = this.f647_f;
                    interfaceC1484_a = this.f646_e;
                    i = 1;
                } else if (_cu.m539_a(contentType, headerField, jM536_a)) {
                    Logger.m1202d("PTG_QM_TAG cut-4");
                    this.f644_c.removeCallbacks(this.f645_d);
                    this.f643_b.set(true);
                    _cu _cuVar2 = this.f647_f;
                    interfaceC1484_a = this.f646_e;
                    i = 2;
                    _cuVar = _cuVar2;
                }
                _cu.m537_a(_cuVar, interfaceC1484_a, i, -1, "");
            }
            Logger.m1202d("PTG_QM_TAG cut-5");
            if (!this.f643_b.getAndSet(true)) {
                this.f644_c.removeCallbacks(this.f645_d);
                _cu.m537_a(this.f647_f, this.f646_e, 0, PtgErrorCode.SDK_RESOURCE_ERROR, PtgErrorCode.SDK_RESOURCE_ERR_MSG2);
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            Logger.m1202d("PTG_QM_TAG cut-6");
            if (!this.f643_b.getAndSet(true)) {
                this.f644_c.removeCallbacks(this.f645_d);
                _cu.m537_a(this.f647_f, this.f646_e, 0, PtgErrorCode.SDK_RESOURCE_ERROR, e.getMessage());
            }
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }
}
