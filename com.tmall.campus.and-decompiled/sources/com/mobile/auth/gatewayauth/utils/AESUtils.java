package com.mobile.auth.gatewayauth.utils;

import android.util.Base64;
import com.mobile.auth.O0000o;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
@SafeProtector
public class AESUtils {
    private static final String ALGORITHM = "AES";
    private static final String CipherMode = "AES/CBC/PKCS7Padding";
    private static final String TRANSFORMATION = "AES/CTR/NoPadding";

    private static IvParameterSpec createIV(String str) {
        byte[] bytes;
        if (str == null) {
            str = "";
        }
        try {
            StringBuffer stringBuffer = new StringBuffer(16);
            while (true) {
                stringBuffer.append(str);
                if (stringBuffer.length() >= 16) {
                    break;
                }
                str = TextNode.PADDING_TEXT;
            }
            try {
                bytes = stringBuffer.substring(0, 16).getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                bytes = null;
            }
            return new IvParameterSpec(bytes);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static SecretKeySpec createKey(String str) {
        byte[] bytes;
        if (str == null) {
            str = "";
        }
        try {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                bytes = null;
            }
            return new SecretKeySpec(bytes, "AES");
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String decrypt(String str, String str2) {
        try {
            try {
                return decryptBase642String(str, str2, "0000000000000000");
            } catch (Exception e) {
                O0000Oo.O000000o(e);
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static byte[] decryptBase642Byte(String str, String str2, String str3) {
        byte[] bArrDecode;
        try {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Exception e) {
                e.printStackTrace();
                bArrDecode = null;
            }
            return decryptByte2Byte(bArrDecode, str2, str3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String decryptBase642String(String str, String str2, String str3) {
        try {
            return decryptByte2String(Base64.decode(str, 0), str2, str3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String decryptByOpeator(String str, String str2) throws Exception {
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
            if (strArrSplit.length != 2) {
                throw new IllegalArgumentException("Invalid encrypted content format.");
            }
            byte[] bArrO000000o = O0000o.O000000o(strArrSplit[0]);
            byte[] bArrO000000o2 = O0000o.O000000o(strArrSplit[1]);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bArrO000000o2));
            return new String(cipher.doFinal(bArrO000000o), "UTF-8");
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static byte[] decryptByte2Byte(byte[] bArr, String str, String str2) {
        try {
            try {
                SecretKeySpec secretKeySpecCreateKey = createKey(str);
                Cipher cipher = Cipher.getInstance(CipherMode);
                cipher.init(2, secretKeySpecCreateKey, createIV(str2));
                return cipher.doFinal(bArr);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String decryptByte2String(byte[] bArr, String str, String str2) {
        try {
            return new String(decryptByte2Byte(bArr, str, str2));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static byte[] decryptString2Byte(String str, String str2, String str3) {
        byte[] bytes;
        try {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
                bytes = null;
            }
            return decryptByte2Byte(bytes, str2, str3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String encrypt(String str, String str2) {
        try {
            try {
                return encryptString2Base64(str, str2, "0000000000000000");
            } catch (Exception e) {
                O0000Oo.O000000o(e);
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String encryptByte2Base64(byte[] bArr, String str, String str2) {
        try {
            return new String(Base64.encode(encryptByte2Byte(bArr, str, str2), 0));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static byte[] encryptByte2Byte(byte[] bArr, String str, String str2) {
        try {
            try {
                SecretKeySpec secretKeySpecCreateKey = createKey(str);
                Cipher cipher = Cipher.getInstance(CipherMode);
                cipher.init(1, secretKeySpecCreateKey, createIV(str2));
                return cipher.doFinal(bArr);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String encryptByte2String(byte[] bArr, String str, String str2) {
        try {
            return new String(encryptByte2Byte(bArr, str, str2));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String encryptString2Base64(String str, String str2, String str3) {
        byte[] bytes;
        try {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
                bytes = null;
            }
            return new String(Base64.encode(encryptByte2Byte(bytes, str2, str3), 0));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static byte[] encryptString2Byte(String str, String str2, String str3) {
        byte[] bytes;
        try {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
                bytes = null;
            }
            return encryptByte2Byte(bytes, str2, str3);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String encryptString2String(String str, String str2, String str3) {
        byte[] bytes;
        try {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
                bytes = null;
            }
            return new String(encryptByte2Byte(bytes, str2, str3));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
