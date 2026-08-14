package com.taobao.pexode.decoder;

import com.taobao.pexode.mimetype.MimeType;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AvifMimeType {
    public static final byte[] AVIF_HEADER = MimeTypeCheckUtil.asciiBytes("avif");
    public static final MimeType AVIF = new MimeType("AVIF", "AVIF", new String[]{"avif"}, new MimeType.MimeTypeChecker() { // from class: com.taobao.pexode.decoder.AvifMimeType.1
        @Override // com.taobao.pexode.mimetype.MimeType.MimeTypeChecker
        public boolean isMyHeader(byte[] bArr) {
            return bArr != null && bArr.length >= 4 && MimeTypeCheckUtil.matchBytePattern(bArr, 8, AvifMimeType.AVIF_HEADER);
        }
    });
}
