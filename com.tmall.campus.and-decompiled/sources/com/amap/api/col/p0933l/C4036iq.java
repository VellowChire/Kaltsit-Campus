package com.amap.api.col.p0933l;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: renamed from: com.amap.api.col.3l.iq */
/* JADX INFO: compiled from: StatisticsPubDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4036iq extends AbstractC4037ir {
    public C4036iq(AbstractC4037ir abstractC4037ir) {
        super(abstractC4037ir);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4037ir
    /* JADX INFO: renamed from: a */
    public final byte[] mo5106a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(TextNode.PADDING_TEXT);
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(TextNode.PADDING_TEXT);
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] bArrM4537a = C3957fs.m4537a(stringBuffer.toString());
        byte[] bArr2 = new byte[bArrM4537a.length + bArr.length];
        System.arraycopy(bArrM4537a, 0, bArr2, 0, bArrM4537a.length);
        System.arraycopy(bArr, 0, bArr2, bArrM4537a.length, bArr.length);
        return bArr2;
    }
}
