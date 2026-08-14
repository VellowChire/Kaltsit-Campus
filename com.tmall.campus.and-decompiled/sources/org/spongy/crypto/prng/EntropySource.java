package org.spongy.crypto.prng;

/* JADX INFO: loaded from: classes8.dex */
public interface EntropySource {
    int entropySize();

    byte[] getEntropy();
}
