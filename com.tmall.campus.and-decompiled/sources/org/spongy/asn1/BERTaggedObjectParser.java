package org.spongy.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class BERTaggedObjectParser implements ASN1Encodable, InMemoryRepresentable {
    public boolean _constructed;
    public ASN1StreamParser _parser;
    public int _tagNumber;

    public BERTaggedObjectParser(boolean z, int i, ASN1StreamParser aSN1StreamParser) {
        this._constructed = z;
        this._tagNumber = i;
        this._parser = aSN1StreamParser;
    }

    @Override // org.spongy.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
        return this._parser.readTaggedObject(this._constructed, this._tagNumber);
    }

    @Override // org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage());
        }
    }
}
