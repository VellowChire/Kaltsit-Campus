package com.mxchip.sdk.nordicmesh.utils;

import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public enum InputOOBAction {
    NO_INPUT(0),
    PUSH(1),
    TWIST(2),
    INPUT_NUMERIC(4),
    INPUT_ALPHA_NUMERIC(8);

    private static final String TAG = "InputOOBAction";
    private final short inputOOBAction;

    InputOOBAction(short s) {
        this.inputOOBAction = s;
    }

    public short getInputOOBAction() {
        return this.inputOOBAction;
    }

    public static InputOOBAction fromValue(short s) {
        if (s == 1) {
            return PUSH;
        }
        if (s == 2) {
            return TWIST;
        }
        if (s == 4) {
            return INPUT_NUMERIC;
        }
        if (s != 8) {
            return NO_INPUT;
        }
        return INPUT_ALPHA_NUMERIC;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.InputOOBAction$1 */
    public static /* synthetic */ class C170171 {
        public static final /* synthetic */ int[] $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction;

        static {
            int[] iArr = new int[InputOOBAction.values().length];
            $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction = iArr;
            try {
                iArr[InputOOBAction.NO_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[InputOOBAction.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[InputOOBAction.TWIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[InputOOBAction.INPUT_NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[InputOOBAction.INPUT_ALPHA_NUMERIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String getInputOOBActionDescription(InputOOBAction inputOOBAction) {
        int i = C170171.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[inputOOBAction.ordinal()];
        if (i == 1) {
            return "Not supported";
        }
        if (i == 2) {
            return "Push";
        }
        if (i == 3) {
            return "Twist";
        }
        if (i == 4) {
            return "Input Number";
        }
        if (i == 5) {
            return "Input Alpha Numeric";
        }
        return "Unknown";
    }

    public static ArrayList<InputOOBAction> parseInputActionsFromBitMask(int i) {
        InputOOBAction[] inputOOBActionArr = {PUSH, TWIST, INPUT_NUMERIC, INPUT_ALPHA_NUMERIC};
        ArrayList<InputOOBAction> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < 4; i2++) {
            InputOOBAction inputOOBAction = inputOOBActionArr[i2];
            short s = inputOOBAction.inputOOBAction;
            if ((i & s) == s) {
                arrayList.add(inputOOBAction);
                MeshLogger.info(TAG, "Input oob action type value: " + getInputOOBActionDescription(inputOOBAction));
            }
        }
        return arrayList;
    }

    public static int getInputOOBActionValue(InputOOBAction inputOOBAction) {
        int i = C170171.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[inputOOBAction.ordinal()];
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 1;
        }
        if (i != 4) {
            return i != 5 ? -1 : 3;
        }
        return 2;
    }

    public static int getInputOOBActionValue(short s) {
        int i = C170171.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[fromValue(s).ordinal()];
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 1;
        }
        if (i != 4) {
            return i != 5 ? -1 : 3;
        }
        return 2;
    }

    public static byte[] generateInputOOBAuthenticationValue(InputOOBAction inputOOBAction, byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(16).order(ByteOrder.BIG_ENDIAN);
        int i = C170171.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[inputOOBAction.ordinal()];
        if (i == 2 || i == 3 || i == 4) {
            byteBufferOrder.position(8);
            byteBufferOrder.putLong(Long.valueOf(MeshParserUtils.bytesToHex(bArr, false), 16).longValue());
            return byteBufferOrder.array();
        }
        if (i != 5) {
            return null;
        }
        byteBufferOrder.put(bArr);
        return byteBufferOrder.array();
    }

    public static byte[] getInputOOOBAuthenticationValue(short s, byte b) {
        int i = C170171.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$InputOOBAction[fromValue(s).ordinal()];
        if (i == 2 || i == 3) {
            return MeshParserUtils.generateOOBCount(1);
        }
        if (i == 4) {
            return MeshParserUtils.generateOOBNumeric(b);
        }
        if (i != 5) {
            return null;
        }
        return MeshParserUtils.generateOOBAlphaNumeric(b);
    }
}
