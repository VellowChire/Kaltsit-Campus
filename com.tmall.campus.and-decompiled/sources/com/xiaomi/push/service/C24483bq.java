package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24167ad;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24201bk;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24345h;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24418p;
import com.xiaomi.push.C24532z;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.xiaomi.push.service.bq */
/* JADX INFO: loaded from: classes8.dex */
public class C24483bq {

    /* JADX INFO: renamed from: a */
    public static final Object f78060a = new Object();

    /* JADX INFO: renamed from: a */
    public static void m86209a(Context context, C24355hj c24355hj) {
        if (C24482bp.m86208a(c24355hj.m85175e())) {
            C24173aj.m84029a(context).m84034a(new RunnableC24484br(context, c24355hj));
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86210a(Context context) {
        String strM85869a = C24418p.m85867a(context).m85869a("mipush", "td_key", "");
        if (TextUtils.isEmpty(strM85869a)) {
            strM85869a = C24204bn.m84193a(20);
            C24418p.m85867a(context).m85870a("mipush", "td_key", strM85869a);
        }
        return m86211a(strM85869a);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86211a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(C24201bk.m84183a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: c */
    public static void m86213c(Context context, C24355hj c24355hj) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        String str;
        String str2;
        ?? M86210a = m86210a(context);
        try {
            try {
                byte[] bArrM85113b = C24345h.m85113b(M86210a, C24388ip.m85766a(c24355hj));
                if (bArrM85113b == null || bArrM85113b.length < 1) {
                    str2 = "TinyData write to cache file failed case encryption fail item:" + c24355hj.m85172d() + "  ts:" + System.currentTimeMillis();
                } else {
                    if (bArrM85113b.length <= 10240) {
                        BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                        try {
                            bufferedOutputStream3.write(C24167ad.m84020a(bArrM85113b.length));
                            bufferedOutputStream3.write(bArrM85113b);
                            bufferedOutputStream3.flush();
                            C24532z.m86369a((Closeable) null);
                            C24532z.m86369a(bufferedOutputStream3);
                            return;
                        } catch (IOException e) {
                            bufferedOutputStream2 = bufferedOutputStream3;
                            e = e;
                            str = "TinyData write to cache file failed cause io exception item:" + c24355hj.m85172d();
                            M86210a = bufferedOutputStream2;
                            AbstractC24090b.m83712a(str, e);
                            C24532z.m86369a((Closeable) null);
                            C24532z.m86369a((Closeable) M86210a);
                            return;
                        } catch (Exception e2) {
                            bufferedOutputStream = bufferedOutputStream3;
                            e = e2;
                            str = "TinyData write to cache file  failed item:" + c24355hj.m85172d();
                            M86210a = bufferedOutputStream;
                            AbstractC24090b.m83712a(str, e);
                            C24532z.m86369a((Closeable) null);
                            C24532z.m86369a((Closeable) M86210a);
                            return;
                        } catch (Throwable th) {
                            M86210a = bufferedOutputStream3;
                            th = th;
                            C24532z.m86369a((Closeable) null);
                            C24532z.m86369a((Closeable) M86210a);
                            throw th;
                        }
                    }
                    str2 = "TinyData write to cache file failed case too much data content item:" + c24355hj.m85172d() + "  ts:" + System.currentTimeMillis();
                }
                AbstractC24090b.m83710a(str2);
                C24532z.m86369a((Closeable) null);
                C24532z.m86369a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream2 = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            M86210a = 0;
        }
    }
}
