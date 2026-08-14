package ms.p1592bz.p1593bd.p1594c.Pgl;

/* JADX INFO: loaded from: classes8.dex */
public final class pblr {
    /* JADX INFO: renamed from: vf */
    public static byte[] m86547vf(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }
}
