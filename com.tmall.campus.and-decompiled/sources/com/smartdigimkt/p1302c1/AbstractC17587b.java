package com.smartdigimkt.p1302c1;

import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.baidu.mobads.sdk.internal.C5688a;

/* JADX INFO: renamed from: com.smartdigimkt.c1.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC17587b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m76564a(int i) {
        switch (i) {
            case 1:
                return "application/x-javascript";
            case 2:
                return "text/css";
            case 3:
            case 4:
                return "image/jpeg";
            case 5:
                return "image/png";
            case 6:
                return AIMFileMimeType.MT_IMAGE_WEBP;
            case 7:
                return AIMFileMimeType.MT_IMAGE_GIF;
            case 8:
            case 9:
                return "text/html";
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m76565b(int i) {
        switch (i) {
            case 1:
                return "js";
            case 2:
                return "css";
            case 3:
                return "jpg";
            case 4:
                return "jpep";
            case 5:
                return "png";
            case 6:
                return "webp";
            case 7:
                return "gif";
            case 8:
                return "htm";
            case 9:
                return C5688a.f20924f;
            default:
                throw null;
        }
    }
}
