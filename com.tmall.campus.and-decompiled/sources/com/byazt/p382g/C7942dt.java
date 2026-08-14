package com.byazt.p382g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p356et.C7703w;
import com.byazt.p356et.C7704y;
import com.byazt.p390gk.C7985t;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.RunnableC9034t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.g.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 71})
public class C7942dt extends C7704y<Long, Bitmap> {

    /* JADX INFO: renamed from: vf */
    public final Map<Long, SoftReference<vf>> f34036vf;

    /* JADX INFO: renamed from: com.byazt.g.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35221vf(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.byazt.g.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 494})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static C7942dt f34043vf = new C7942dt();
    }

    /* JADX INFO: renamed from: vf */
    public static C7942dt m35216vf() {
        return a.f34043vf;
    }

    private C7942dt() {
        super(8, 8);
        this.f34036vf = new HashMap();
    }

    /* JADX INFO: renamed from: vf */
    public void m35219vf(long j, @NonNull vf vfVar) {
        if (get(Long.valueOf(j)) != null) {
            vfVar.mo35221vf(get(Long.valueOf(j)));
        } else {
            this.f34036vf.put(Long.valueOf(j), new SoftReference<>(vfVar));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35218vf(final long j, final long j2, final String str) {
        if (get(Long.valueOf(j)) != null) {
            SoftReference<vf> softReferenceRemove = this.f34036vf.remove(Long.valueOf(j));
            if (softReferenceRemove == null || softReferenceRemove.get() == null) {
                return;
            }
            softReferenceRemove.get().mo35221vf(get(Long.valueOf(j)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C7944mj.m35279vf(12, j2);
        } else {
            RunnableC9034t.m42435vf((RunnableC9034t.vf<Object, R>) new RunnableC9034t.vf<Object, Object>() { // from class: com.byazt.g.dt.2
                @Override // com.byazt.p533my.RunnableC9034t.vf
                /* JADX INFO: renamed from: vf */
                public Object mo35210vf(Object obj) throws Throwable {
                    BufferedInputStream bufferedInputStream;
                    Throwable th;
                    InterfaceC8201g interfaceC8201gM42266vf;
                    try {
                        interfaceC8201gM42266vf = C9018t.m42266vf(true, 0, str, null);
                    } catch (Exception e) {
                        e = e;
                        bufferedInputStream = null;
                    } catch (Throwable th2) {
                        bufferedInputStream = null;
                        th = th2;
                        C7703w.m33547vf(bufferedInputStream);
                        throw th;
                    }
                    if (interfaceC8201gM42266vf != null) {
                        bufferedInputStream = new BufferedInputStream(interfaceC8201gM42266vf.mo32906vf());
                        try {
                            try {
                                bufferedInputStream.mark(bufferedInputStream.available());
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeStream(bufferedInputStream, null, options);
                                int i = options.outWidth;
                                int i2 = options.outHeight;
                                int iM42403vf = C9031ju.m42403vf(C7321l.getContext(), 60.0f);
                                options.inSampleSize = C7942dt.m35214a(iM42403vf, iM42403vf, options);
                                options.inJustDecodeBounds = false;
                                bufferedInputStream.reset();
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.putOpt("ttdownloader_type", "load_bitmap");
                                    jSONObject.putOpt("bm_original_w", Integer.valueOf(i));
                                    jSONObject.putOpt("bm_original_h", Integer.valueOf(i2));
                                    jSONObject.putOpt("bm_bytes", Integer.valueOf(bitmapDecodeStream == null ? -1 : bitmapDecodeStream.getByteCount()));
                                } catch (Exception e2) {
                                    C8826qa.m41139vf(e2);
                                }
                                C8962vf.m41961vf().m41982vf("ttd_pref_monitor", jSONObject, j2);
                                C7942dt.this.put(Long.valueOf(j), bitmapDecodeStream);
                                C7703w.m33547vf(bufferedInputStream);
                            } catch (Exception e3) {
                                e = e3;
                                C7985t.m35686vf().mo30835vf(e, "BitmapCache loadBitmap");
                                C7703w.m33547vf(bufferedInputStream);
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            C7703w.m33547vf(bufferedInputStream);
                            throw th;
                        }
                    }
                    C7703w.m33547vf(null);
                    return null;
                    C7985t.m35686vf().mo30835vf(e, "BitmapCache loadBitmap");
                    C7703w.m33547vf(bufferedInputStream);
                    return null;
                }
            }, (Object) null).m42437vf(new RunnableC9034t.vf<Object, Object>() { // from class: com.byazt.g.dt.1
                @Override // com.byazt.p533my.RunnableC9034t.vf
                /* JADX INFO: renamed from: vf */
                public Object mo35210vf(Object obj) {
                    SoftReference softReference = (SoftReference) C7942dt.this.f34036vf.remove(Long.valueOf(j));
                    if (softReference == null || softReference.get() == null) {
                        return null;
                    }
                    ((vf) softReference.get()).mo35221vf(C7942dt.this.get(Long.valueOf(j)));
                    return null;
                }
            }).m42438vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m35214a(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }
}
