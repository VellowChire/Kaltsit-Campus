package org.spongy.crypto.prng;

import org.spongy.crypto.prng.drbg.SP80090DRBG;

/* JADX INFO: loaded from: classes8.dex */
public interface DRBGProvider {
    SP80090DRBG get(EntropySource entropySource);
}
