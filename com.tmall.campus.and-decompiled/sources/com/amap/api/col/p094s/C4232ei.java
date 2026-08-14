package com.amap.api.col.p094s;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: renamed from: com.amap.api.col.s.ei */
/* JADX INFO: compiled from: StatisticsPubDataStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4232ei extends AbstractC4233ej {
    public C4232ei(AbstractC4233ej abstractC4233ej) {
        super(abstractC4233ej);
    }

    @Override // com.amap.api.col.p094s.AbstractC4233ej
    /* JADX INFO: renamed from: a */
    public final byte[] mo6547a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(TextNode.PADDING_TEXT);
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(TextNode.PADDING_TEXT);
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] bArrM6162a = C4174cd.m6162a(stringBuffer.toString());
        byte[] bArr2 = new byte[bArrM6162a.length + bArr.length];
        System.arraycopy(bArrM6162a, 0, bArr2, 0, bArrM6162a.length);
        System.arraycopy(bArr, 0, bArr2, bArrM6162a.length, bArr.length);
        return bArr2;
    }
}
