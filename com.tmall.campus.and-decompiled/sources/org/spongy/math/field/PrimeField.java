package org.spongy.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public class PrimeField implements FiniteField {
    public final BigInteger characteristic;

    @Override // org.spongy.math.field.FiniteField
    public int getDimension() {
        return 1;
    }

    public PrimeField(BigInteger bigInteger) {
        this.characteristic = bigInteger;
    }

    @Override // org.spongy.math.field.FiniteField
    public BigInteger getCharacteristic() {
        return this.characteristic;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrimeField) {
            return this.characteristic.equals(((PrimeField) obj).characteristic);
        }
        return false;
    }

    public int hashCode() {
        return this.characteristic.hashCode();
    }
}
