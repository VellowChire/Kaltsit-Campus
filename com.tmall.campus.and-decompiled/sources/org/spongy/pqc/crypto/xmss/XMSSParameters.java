package org.spongy.pqc.crypto.xmss;

import org.spongy.crypto.Digest;

/* JADX INFO: loaded from: classes9.dex */
public final class XMSSParameters {
    public final int height;

    /* JADX INFO: renamed from: k */
    public final int f78969k;
    public final XMSSOid oid;
    public final WOTSPlus wotsPlus;

    public XMSSParameters(int i, Digest digest) {
        if (i < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (digest == null) {
            throw new NullPointerException("digest == null");
        }
        WOTSPlus wOTSPlus = new WOTSPlus(new WOTSPlusParameters(digest));
        this.wotsPlus = wOTSPlus;
        this.height = i;
        this.f78969k = determineMinK();
        this.oid = DefaultXMSSOid.lookup(getDigest().getAlgorithmName(), getDigestSize(), getWinternitzParameter(), wOTSPlus.getParams().getLen(), i);
    }

    public final int determineMinK() {
        int i = 2;
        while (true) {
            int i2 = this.height;
            if (i <= i2) {
                if ((i2 - i) % 2 == 0) {
                    return i;
                }
                i++;
            } else {
                throw new IllegalStateException("should never happen...");
            }
        }
    }

    public Digest getDigest() {
        return this.wotsPlus.getParams().getDigest();
    }

    public int getDigestSize() {
        return this.wotsPlus.getParams().getDigestSize();
    }

    public int getWinternitzParameter() {
        return this.wotsPlus.getParams().getWinternitzParameter();
    }

    public int getHeight() {
        return this.height;
    }

    public WOTSPlus getWOTSPlus() {
        return this.wotsPlus;
    }

    public int getK() {
        return this.f78969k;
    }
}
