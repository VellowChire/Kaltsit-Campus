package com.mxchip.sdk.nordicmesh.utils;

/* JADX INFO: loaded from: classes6.dex */
public enum AddressType {
    UNASSIGNED_ADDRESS(0),
    UNICAST_ADDRESS(1),
    GROUP_ADDRESS(2),
    ALL_PROXIES(3),
    ALL_FRIENDS(4),
    ALL_RELAYS(5),
    ALL_NODES(6),
    VIRTUAL_ADDRESS(7);

    private final int type;

    AddressType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }

    public static AddressType fromValue(int i) {
        switch (i) {
            case 1:
                return UNICAST_ADDRESS;
            case 2:
                return GROUP_ADDRESS;
            case 3:
                return ALL_PROXIES;
            case 4:
                return ALL_FRIENDS;
            case 5:
                return ALL_RELAYS;
            case 6:
                return ALL_NODES;
            case 7:
                return VIRTUAL_ADDRESS;
            default:
                return UNASSIGNED_ADDRESS;
        }
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.utils.AddressType$1 */
    public static /* synthetic */ class C170131 {
        public static final /* synthetic */ int[] $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType;

        static {
            int[] iArr = new int[AddressType.values().length];
            $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType = iArr;
            try {
                iArr[AddressType.UNASSIGNED_ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.UNICAST_ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.GROUP_ADDRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.ALL_PROXIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.ALL_FRIENDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.ALL_RELAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.ALL_NODES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[AddressType.VIRTUAL_ADDRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static String getTypeName(AddressType addressType) {
        switch (C170131.$SwitchMap$com$mxchip$sdk$nordicmesh$utils$AddressType[addressType.ordinal()]) {
            case 2:
                return "Unicast Address";
            case 3:
                return "Group Address";
            case 4:
                return "All Proxies";
            case 5:
                return "All Friends";
            case 6:
                return "All Relays";
            case 7:
                return "All Nodes";
            case 8:
                return "Virtual Address";
            default:
                return "Unassigned Address";
        }
    }
}
