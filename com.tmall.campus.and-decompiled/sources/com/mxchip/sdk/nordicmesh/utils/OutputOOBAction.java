package com.mxchip.sdk.nordicmesh.utils;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public enum OutputOOBAction {
    NO_OUTPUT(0),
    BLINK(1),
    BEEP(2),
    VIBRATE(4),
    OUTPUT_NUMERIC(8),
    OUTPUT_ALPHA_NUMERIC(16);

    private static final String TAG = "OutputOOBAction";
    private short outputOOBAction;

    OutputOOBAction(short s) {
        this.outputOOBAction = s;
    }

    public short getOutputOOBAction() {
        return this.outputOOBAction;
    }

    public static OutputOOBAction fromValue(short s) {
        if (s == 1) {
            return BLINK;
        }
        if (s == 2) {
            return VIBRATE;
        }
        if (s == 4) {
            return VIBRATE;
        }
        if (s == 8) {
            return OUTPUT_NUMERIC;
        }
        if (s != 16) {
            return NO_OUTPUT;
        }
        return OUTPUT_ALPHA_NUMERIC;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.OutputOOBAction$1 */
    public static /* synthetic */ class C170191 {
        public static final /* synthetic */ int[] $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction;

        static {
            int[] iArr = new int[OutputOOBAction.values().length];
            $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction = iArr;
            try {
                iArr[OutputOOBAction.NO_OUTPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[OutputOOBAction.BLINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[OutputOOBAction.BEEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[OutputOOBAction.VIBRATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[OutputOOBAction.OUTPUT_NUMERIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[OutputOOBAction.OUTPUT_ALPHA_NUMERIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static String getOutputOOBActionDescription(OutputOOBAction outputOOBAction) {
        switch (C170191.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[outputOOBAction.ordinal()]) {
            case 1:
                return "Not Supported";
            case 2:
                return "Blink";
            case 3:
                return "Beep";
            case 4:
                return "Vibrate";
            case 5:
                return "Output Numeric";
            case 6:
                return "Output Alpha Numeric";
            default:
                return "Unknown";
        }
    }

    public static ArrayList<OutputOOBAction> parseOutputActionsFromBitMask(int i) {
        OutputOOBAction[] outputOOBActionArr = {BLINK, BEEP, VIBRATE, OUTPUT_NUMERIC, OUTPUT_ALPHA_NUMERIC};
        ArrayList<OutputOOBAction> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < 5; i2++) {
            OutputOOBAction outputOOBAction = outputOOBActionArr[i2];
            short s = outputOOBAction.outputOOBAction;
            if ((i & s) == s) {
                arrayList.add(outputOOBAction);
                MeshLogger.debug(TAG, "Supported output oob action type: " + getOutputOOBActionDescription(outputOOBAction));
            }
        }
        return arrayList;
    }

    public static int getOutputOOBActionValue(OutputOOBAction outputOOBAction) {
        int i = C170191.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[outputOOBAction.ordinal()];
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i != 5) {
            return i != 6 ? 0 : 4;
        }
        return 3;
    }

    public static int getOutputOOBActionValue(short s) {
        int i = C170191.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[fromValue(s).ordinal()];
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i != 5) {
            return i != 6 ? 0 : 4;
        }
        return 3;
    }

    public static byte[] generateOutputOOBAuthenticationValue(@NonNull OutputOOBAction outputOOBAction, @NonNull String str) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(16).order(ByteOrder.BIG_ENDIAN);
        int i = C170191.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$OutputOOBAction[outputOOBAction.ordinal()];
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            byteBufferOrder.position(8);
            byteBufferOrder.putLong(Long.valueOf(str).longValue());
            return byteBufferOrder.array();
        }
        if (i != 6) {
            return null;
        }
        byteBufferOrder.put(str.toUpperCase(Locale.US).getBytes());
        return byteBufferOrder.array();
    }
}
