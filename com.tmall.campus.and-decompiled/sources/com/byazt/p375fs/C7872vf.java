package com.byazt.p375fs;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.byazt.p271az.C7088k;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.ski.C9944a;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1283, 16})
public class C7872vf {

    /* JADX INFO: renamed from: vf */
    public JSONObject f33730vf;

    public String toString() {
        JSONObject jSONObject = this.f33730vf;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34738vf() {
        JSONObject jSONObject = this.f33730vf;
        if (jSONObject != null && jSONObject.optInt("type") > 0) {
            return C9944a.m48004vf((float) this.f33730vf.optDouble("rate"), false);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static C7872vf m34733vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m34734vf(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7872vf m34734vf(JSONObject jSONObject) {
        C7872vf c7872vf = new C7872vf();
        c7872vf.f33730vf = jSONObject;
        return c7872vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m34737vf(WebView webView, final C7088k c7088k) {
        View view;
        if (m34738vf() && webView != null) {
            try {
                System.currentTimeMillis();
                if (Build.VERSION.SDK_INT >= 28 && webView.getLayerType() == 2 && (view = (View) webView.getParent()) != null) {
                    int measuredWidth = (int) (((double) view.getMeasuredWidth()) * 0.6d);
                    int measuredHeight = (int) (((double) view.getMeasuredHeight()) * 0.6d);
                    if (m34739vf(C9390c.getContext(), measuredWidth, measuredHeight)) {
                        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.RGB_565);
                        view.draw(new Canvas(bitmapCreateBitmap));
                        System.currentTimeMillis();
                        C10182i.m49719a(new AbstractRunnableC10183mj("") { // from class: com.byazt.fs.vf.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    System.currentTimeMillis();
                                    C7872vf.this.m34735vf(bitmapCreateBitmap, c7088k);
                                    System.currentTimeMillis();
                                } catch (Throwable th) {
                                    try {
                                        th.getMessage();
                                        try {
                                            if (bitmapCreateBitmap.isRecycled()) {
                                                return;
                                            }
                                            bitmapCreateBitmap.recycle();
                                        } catch (Throwable unused) {
                                        }
                                    } finally {
                                        try {
                                            if (!bitmapCreateBitmap.isRecycled()) {
                                                bitmapCreateBitmap.recycle();
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34735vf(Bitmap bitmap, C7088k c7088k) throws JSONException {
        Matrix matrix = new Matrix();
        matrix.setScale(0.4f, 0.4f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        try {
            bitmap.recycle();
        } catch (Throwable th) {
            th.getMessage();
        }
        float width = bitmapCreateBitmap.getWidth() * bitmapCreateBitmap.getHeight();
        float f = 0.0f;
        for (int i = 0; i < bitmapCreateBitmap.getWidth(); i++) {
            for (int i2 = 0; i2 < bitmapCreateBitmap.getHeight(); i2++) {
                if (bitmapCreateBitmap.getPixel(i, i2) == -1) {
                    f += 1.0f;
                }
            }
        }
        try {
            bitmapCreateBitmap.recycle();
        } catch (Throwable th2) {
            th2.getMessage();
        }
        if ((f / width) * 100.0f > 95.0d) {
            JSONObject jSONObject = new JSONObject();
            if (c7088k != null) {
                jSONObject.put("url", c7088k.mo28513y());
                jSONObject.put(MediationConstant.EXTRA_ADID, c7088k.mo28335p());
                jSONObject.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
            }
            C10944h.m53426vf().m53450g(jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34739vf(Context context, int i, int i2) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            if (memoryInfo.lowMemory) {
                return false;
            }
            if (memoryInfo.availMem > Math.max((long) Math.max(memoryInfo.totalMem * 0.02d, 5.24288E7d), (long) (i * i2 * 2 * 2.0f))) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
