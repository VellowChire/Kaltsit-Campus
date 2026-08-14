package org.spongy.util.test;

import org.spongy.util.encoders.Hex;
import org.spongy.util.test.FixedSecureRandom;

/* JADX INFO: loaded from: classes9.dex */
public class TestRandomData extends FixedSecureRandom {
    public TestRandomData(String str) {
        super(new FixedSecureRandom.Source[]{new FixedSecureRandom.Data(Hex.decode(str))});
    }

    public TestRandomData(byte[] bArr) {
        super(new FixedSecureRandom.Source[]{new FixedSecureRandom.Data(bArr)});
    }
}
