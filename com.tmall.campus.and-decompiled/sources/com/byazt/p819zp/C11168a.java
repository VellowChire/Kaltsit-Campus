package com.byazt.p819zp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zp.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2348, 63})
public class C11168a {

    /* JADX INFO: renamed from: vf */
    public static final Object f51230vf = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f51231a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC8302dt f51232dt;

    /* JADX INFO: renamed from: i */
    public final Map<String, C8304g> f51233i;

    /* JADX INFO: renamed from: t */
    public final String f51234t;

    public C11168a(Drawable.Callback callback, String str, InterfaceC8302dt interfaceC8302dt, Map<String, C8304g> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f51234t = str + DXTemplateNamePathUtil.DIR;
        } else {
            this.f51234t = str;
        }
        this.f51233i = map;
        m54823vf(interfaceC8302dt);
        if (!(callback instanceof View)) {
            this.f51231a = null;
        } else {
            this.f51231a = ((View) callback).getContext().getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54823vf(InterfaceC8302dt interfaceC8302dt) {
        this.f51232dt = interfaceC8302dt;
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m54822vf(String str, Bitmap bitmap) {
        if (bitmap == null) {
            C8304g c8304g = this.f51233i.get(str);
            Bitmap bitmapM37958lg = c8304g.m37958lg();
            c8304g.m37963vf(null);
            return bitmapM37958lg;
        }
        return this.f51233i.get(str).m37958lg();
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m54821vf(String str) {
        C8304g c8304g = this.f51233i.get(str);
        if (c8304g == null) {
            return null;
        }
        Bitmap bitmapM37958lg = c8304g.m37958lg();
        if (bitmapM37958lg != null) {
            return bitmapM37958lg;
        }
        InterfaceC8302dt interfaceC8302dt = this.f51232dt;
        if (interfaceC8302dt != null) {
            return interfaceC8302dt.mo30619vf(c8304g);
        }
        Context context = this.f51231a;
        if (context == null) {
            return null;
        }
        String strM37956ju = c8304g.m37956ju();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM37956ju.startsWith("data:") && strM37956ju.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM37956ju.substring(strM37956ju.indexOf(44) + 1), 0);
                return m54820a(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                C8090w.m36333vf("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f51234t)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f51234t + strM37956ju), null, options);
                if (bitmapDecodeStream == null) {
                    C8090w.m36330a("Decoded image `" + str + "` is null.");
                    return null;
                }
                return m54820a(str, C8084fo.m36270vf(bitmapDecodeStream, c8304g.m37962vf(), c8304g.m37950a()));
            } catch (IllegalArgumentException e2) {
                C8090w.m36333vf("Unable to decode image `" + str + "`.", e2);
                return null;
            }
        } catch (IOException e3) {
            C8090w.m36333vf("Unable to open asset.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54824vf(Context context) {
        return (context == null && this.f51231a == null) || this.f51231a.equals(context);
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m54820a(String str, Bitmap bitmap) {
        synchronized (f51230vf) {
        }
        return bitmap;
    }
}
