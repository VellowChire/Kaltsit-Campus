package com.smartdigimkt.p1443z;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1435x3.C19202e;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.z.b0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19266b0 {
    /* JADX INFO: renamed from: a */
    public static C19264a0 m78371a(String str) {
        C19264a0 c19264a0 = null;
        try {
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return null;
            }
            C19264a0 c19264a02 = new C19264a0();
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                mediaMetadataRetriever.release();
                c19264a02.f71044a = Integer.parseInt(strExtractMetadata);
                c19264a02.f71045b = Integer.parseInt(strExtractMetadata2);
                return c19264a02;
            } catch (Exception e) {
                e = e;
                c19264a0 = c19264a02;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        return c19264a0;
    }

    /* JADX INFO: renamed from: a */
    public static void m78372a(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d) {
        if (abstractC18074c == null) {
            return;
        }
        synchronized (abstractC18074c) {
            try {
                if (!abstractC18074c.f66745G && !TextUtils.isEmpty(abstractC18074c.f66777i)) {
                    abstractC18074c.f66745G = true;
                    if (abstractC18074c.f66749K <= 0 && abstractC18074c.f66750L <= 0) {
                        if (abstractC18075d != null && abstractC18075d.f66871a == 3 && abstractC18074c.f66782n == 1 && TextUtils.equals(abstractC18075d.f66937w, "2")) {
                            C19202e.m78157a().m78165c(new RunnableC19290z(abstractC18074c));
                        }
                    }
                }
            } finally {
            }
        }
    }
}
