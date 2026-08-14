package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.taobao.login4android.qrcode.result.Result;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ConfigStatusMessage extends MeshMessage {
    protected int mStatusCode;
    protected String mStatusCodeName;

    public abstract void parseStatusParameters();

    public ConfigStatusMessage(@NonNull AccessMessage accessMessage) {
        this.mMessage = accessMessage;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAkf() {
        return this.mMessage.getAkf();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getAid() {
        return this.mMessage.getAid();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final byte[] getParameters() {
        return this.mParameters;
    }

    public ArrayList<Integer> decode(int i, int i2) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i3 = i - i2;
        if (i3 == 0) {
            return arrayList;
        }
        if (i3 == 2) {
            byte[] bArr = this.mParameters;
            arrayList.add(Integer.valueOf(encode(new byte[]{(byte) (bArr[i2 + 1] & 15), bArr[i2]})));
        } else {
            byte[] bArr2 = this.mParameters;
            int i4 = i2 + 1;
            int iEncode = encode(new byte[]{(byte) (bArr2[i4] & 15), bArr2[i2]});
            byte[] bArr3 = this.mParameters;
            byte b = bArr3[i2 + 2];
            int iEncode2 = encode(new byte[]{(byte) ((b & 240) >> 4), (byte) (((bArr3[i4] & 240) >> 4) | (b << 4))});
            arrayList.add(Integer.valueOf(iEncode));
            arrayList.add(Integer.valueOf(iEncode2));
            arrayList.addAll(decode(i, i2 + 3));
        }
        return arrayList;
    }

    private static int encode(@NonNull byte[] bArr) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).getShort();
    }

    public final int getStatusCode() {
        return this.mStatusCode;
    }

    public final String getStatusCodeName() {
        return this.mStatusCodeName;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage$1 */
    public static /* synthetic */ class C170031 {

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$transport$ConfigStatusMessage$StatusCodeNames */
        public static final /* synthetic */ int[] f62203x2e8d9c47;

        static {
            int[] iArr = new int[StatusCodeNames.values().length];
            f62203x2e8d9c47 = iArr;
            try {
                iArr[StatusCodeNames.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_MODEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_APPKEY_INDEX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_NETKEY_INDEX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INSUFFICIENT_RESOURCES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.KEY_INDEX_ALREADY_STORED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_PUBLISH_PARAMETERS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.NOT_A_SUBSCRIBE_MODEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.STORAGE_FAILURE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.FEATURE_NOT_SUPPORTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.CANNOT_UPDATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.CANNOT_REMOVE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.CANNOT_BIND.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.TEMPORARILY_UNABLE_TO_CHANGE_STATE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.CANNOT_SET.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.UNSPECIFIED_ERROR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.INVALID_BINDING.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f62203x2e8d9c47[StatusCodeNames.RFU.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    public final String getStatusCodeName(int i) {
        switch (C170031.f62203x2e8d9c47[StatusCodeNames.fromStatusCode(i).ordinal()]) {
            case 1:
                return Result.MSG_SUCCESS;
            case 2:
                return "Invalid Address";
            case 3:
                return "Invalid Model";
            case 4:
                return "Invalid ApplicationKey Index";
            case 5:
                return "Invalid NetKey Index";
            case 6:
                return "Insufficient Resources";
            case 7:
                return "Key Index Already Stored";
            case 8:
                return "Invalid Publish Parameters";
            case 9:
                return "Not a Subscribe Model";
            case 10:
                return "Storage Failure";
            case 11:
                return "Feature Not Supported";
            case 12:
                return "Cannot Update";
            case 13:
                return "Cannot Remove";
            case 14:
                return "Cannot Bind";
            case 15:
                return "Temporarily Unable to Change State";
            case 16:
                return "Cannot Set";
            case 17:
                return "Unspecified Error";
            case 18:
                return "Invalid Binding";
            default:
                return "RFU";
        }
    }

    public enum StatusCodeNames {
        SUCCESS(0),
        INVALID_ADDRESS(1),
        INVALID_MODEL(2),
        INVALID_APPKEY_INDEX(3),
        INVALID_NETKEY_INDEX(4),
        INSUFFICIENT_RESOURCES(5),
        KEY_INDEX_ALREADY_STORED(6),
        INVALID_PUBLISH_PARAMETERS(7),
        NOT_A_SUBSCRIBE_MODEL(8),
        STORAGE_FAILURE(9),
        FEATURE_NOT_SUPPORTED(10),
        CANNOT_UPDATE(11),
        CANNOT_REMOVE(12),
        CANNOT_BIND(13),
        TEMPORARILY_UNABLE_TO_CHANGE_STATE(14),
        CANNOT_SET(15),
        UNSPECIFIED_ERROR(16),
        INVALID_BINDING(17),
        RFU(18);

        private final int statusCode;

        StatusCodeNames(int i) {
            this.statusCode = i;
        }

        public static StatusCodeNames fromStatusCode(int i) {
            for (StatusCodeNames statusCodeNames : values()) {
                if (statusCodeNames.getStatusCode() == i) {
                    return statusCodeNames;
                }
            }
            throw new IllegalArgumentException("Enum not found in StatusCodeNames");
        }

        public final int getStatusCode() {
            return this.statusCode;
        }
    }
}
