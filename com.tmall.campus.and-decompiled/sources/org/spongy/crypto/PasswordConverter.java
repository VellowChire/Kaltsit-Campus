package org.spongy.crypto;

/* JADX INFO: loaded from: classes.dex */
public enum PasswordConverter implements CharToByteConverter {
    ASCII { // from class: org.spongy.crypto.PasswordConverter.1
        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public String getType() {
            return "ASCII";
        }

        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS5PasswordToBytes(cArr);
        }
    },
    UTF8 { // from class: org.spongy.crypto.PasswordConverter.2
        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public String getType() {
            return "UTF8";
        }

        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS5PasswordToUTF8Bytes(cArr);
        }
    },
    PKCS12 { // from class: org.spongy.crypto.PasswordConverter.3
        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public String getType() {
            return "PKCS12";
        }

        @Override // org.spongy.crypto.PasswordConverter, org.spongy.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS12PasswordToBytes(cArr);
        }
    };

    @Override // org.spongy.crypto.CharToByteConverter
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.spongy.crypto.CharToByteConverter
    public abstract /* synthetic */ String getType();
}
