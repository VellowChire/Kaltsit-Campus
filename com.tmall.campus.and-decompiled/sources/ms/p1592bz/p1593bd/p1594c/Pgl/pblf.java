package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p545nl.C9151a;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes8.dex */
public final class pblf {

    /* JADX INFO: renamed from: vf */
    private static final String f78355vf = (String) pgla.m83695a(16777217, 0, 0, "b3b209", new byte[]{125, 48, 95, 69, 21, 34});

    /* JADX INFO: renamed from: vf */
    public static int m86521vf(Context context) {
        InputStream inputStreamOpen;
        int i = 0;
        int i2 = 255;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(C9151a.m42946vf(context).getAbsolutePath());
            sb.append((String) pgla.m83695a(16777217, 0, 0L, "a04928", new byte[]{InterfaceC5106c.f17082c}));
            String str = f78355vf;
            sb.append(str);
            String string = sb.toString();
            File file = new File(string);
            if (file.exists()) {
                i2 = 2;
                file.delete();
            }
            inputStreamOpen = context.getResources().getAssets().open(str);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i3 = inputStreamOpen.read(bArr, 0, 4096);
                        if (i3 == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, i3);
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(string);
                    fileOutputStream.write(byteArrayOutputStream2.toByteArray());
                    fileOutputStream.close();
                    if (byteArrayOutputStream2.size() <= 0) {
                        i = 3;
                    } else if (!new File(string).exists()) {
                        i = i2;
                    }
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable unused) {
                    }
                    try {
                        byteArrayOutputStream2.close();
                        return i;
                    } catch (Throwable unused2) {
                        return i;
                    }
                } catch (Throwable unused3) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        pgla.m83695a(16777217, 0, 0L, "7f3c49", new byte[]{39, 103, ByteCompanionObject.MAX_VALUE, 16});
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        return i2;
                    } finally {
                    }
                }
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
            inputStreamOpen = null;
        }
    }
}
