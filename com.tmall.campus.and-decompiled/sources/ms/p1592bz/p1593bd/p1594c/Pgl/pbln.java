package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p545nl.C9151a;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes8.dex */
public final class pbln {

    /* JADX INFO: renamed from: vf */
    private static final String f78371vf;

    static {
        pgla.m83695a(16777217, 0, 0L, "8f00b5", new byte[]{18, 56, 2, 26, 96});
        f78371vf = (String) pgla.m83695a(16777217, 0, 0L, "fb6ca6", new byte[]{99, 116, 122, 25, 90});
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized String m86542vf(Context context) {
        String str;
        String string;
        String strM86544vf;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(C9151a.m42946vf(context).getAbsolutePath());
                sb.append((String) pgla.m83695a(16777217, 0, 0L, "938338", new byte[]{103}));
                str = f78371vf;
                sb.append(str);
                string = sb.toString();
            } finally {
            }
            if (new File(string).exists() && (strM86544vf = m86544vf(string)) != null && strM86544vf.length() > 0) {
                return strM86544vf;
            }
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpen.read(bArr, 0, 4096);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
            m86544vf(((String) pgla.m83695a(16777217, 0, 0L, "c2aadf", new byte[]{113, 56, 31, 26, 95, DXNanoExpressionOPCode.OP_LOAD, 55, 68, 103, 113})) + string);
            String strM86544vf2 = m86544vf(string);
            if (strM86544vf2 == null || strM86544vf2.length() == 0) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(string, (String) pgla.m83695a(16777217, 0, 0L, "4679e4", new byte[]{55, 35}));
                randomAccessFile.seek(16L);
                randomAccessFile.write(new byte[]{2});
                randomAccessFile.close();
                strM86544vf2 = m86544vf(string);
            }
            if (strM86544vf2 == null || strM86544vf2.length() == 0) {
                strM86544vf2 = (String) pgla.m83695a(16777217, 0, 0L, "169af5", new byte[]{112, 15, 22, 84, 7, 31, 23, 37, 90, 30, 18, 15, 22, 84, 7, 31});
            }
            return strM86544vf2;
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m86543vf(BufferedInputStream bufferedInputStream) {
        int i;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception unused) {
                pgla.m83695a(16777217, 0, 0L, "af79b2", new byte[]{117, 109, 71});
            }
        } while (i >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m86544vf(String str) throws Throwable {
        Process processExec;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        strM86543vf = null;
        String strM86543vf = null;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream2 = null;
        try {
            processExec = Runtime.getRuntime().exec((String) pgla.m83695a(16777217, 0, 0L, "c5ccef", new byte[]{97, InterfaceC5106c.f17082c}));
        } catch (Exception unused) {
            processExec = null;
        } catch (Throwable th) {
            th = th;
            processExec = null;
            bufferedInputStream = null;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
            try {
                bufferedInputStream = new BufferedInputStream(processExec.getInputStream());
                try {
                    bufferedOutputStream.write(str.getBytes());
                    bufferedOutputStream.write(10);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    processExec.waitFor();
                    strM86543vf = m86543vf(bufferedInputStream);
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused2) {
                        pgla.m83695a(16777217, 0, 0L, "24e528", new byte[]{38, InterfaceC5106c.f17082c, 21, 126, 8});
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused3) {
                        pgla.m83695a(16777217, 0, 0L, "ed2807", new byte[]{113, 111, 66, 115, 10});
                    }
                } catch (Exception unused4) {
                    try {
                        pgla.m83695a(16777217, 0, 0L, "e7ba05", new byte[]{113, 60, 18, 42, 10});
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused5) {
                                pgla.m83695a(16777217, 0, 0L, "4f7c49", new byte[]{32, 109, 71, 40, 14});
                            }
                        }
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused6) {
                                pgla.m83695a(16777217, 0, 0L, "38f4b6", new byte[]{39, DXNanoExpressionOPCode.MAX_COUNT, 22, ByteCompanionObject.MAX_VALUE, 88});
                            }
                        }
                        if (processExec != null) {
                        }
                        return strM86543vf;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        bufferedOutputStream = bufferedOutputStream2;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused7) {
                                pgla.m83695a(16777217, 0, 0L, "09fe31", new byte[]{36, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 22, 46, 9});
                            }
                        }
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException unused8) {
                                pgla.m83695a(16777217, 0, 0L, "0a56c3", new byte[]{36, 106, 69, 125, 89});
                            }
                        }
                        if (processExec != null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream2 != null) {
                    }
                    if (processExec != null) {
                    }
                }
            } catch (Exception unused9) {
                bufferedInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                if (bufferedOutputStream != null) {
                }
                if (bufferedInputStream2 != null) {
                }
                if (processExec != null) {
                }
            }
        } catch (Exception unused10) {
            bufferedOutputStream = null;
            bufferedInputStream = null;
            pgla.m83695a(16777217, 0, 0L, "e7ba05", new byte[]{113, 60, 18, 42, 10});
            if (bufferedOutputStream != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (processExec != null) {
                processExec.destroy();
            }
            return strM86543vf;
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            bufferedOutputStream = bufferedOutputStream2;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedOutputStream != null) {
            }
            if (bufferedInputStream2 != null) {
            }
            if (processExec != null) {
            }
        }
        processExec.destroy();
        return strM86543vf;
    }
}
