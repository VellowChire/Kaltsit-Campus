package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.models.SigModelParser;
import com.mxchip.sdk.nordicmesh.models.VendorModel;
import com.mxchip.sdk.nordicmesh.utils.DeviceFeatureUtils;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigCompositionDataStatus extends ConfigStatusMessage implements Parcelable {
    private static final Parcelable.Creator<ConfigCompositionDataStatus> CREATOR = new Parcelable.Creator<ConfigCompositionDataStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigCompositionDataStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigCompositionDataStatus createFromParcel(Parcel parcel) {
            return new ConfigCompositionDataStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigCompositionDataStatus[] newArray(int i) {
            return new ConfigCompositionDataStatus[i];
        }
    };
    private static final int ELEMENTS_OFFSET = 12;
    private static final int OP_CODE = 2;
    private static final String TAG = "ConfigCompositionDataStatus";
    private int companyIdentifier;
    private int crpl;
    private int features;
    private boolean friendFeatureSupported;
    private boolean lowPowerFeatureSupported;
    private final Map<Integer, Element> mElements;
    private int productIdentifier;
    private boolean proxyFeatureSupported;
    private boolean relayFeatureSupported;
    private int versionIdentifier;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 2;
    }

    public ConfigCompositionDataStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mElements = new LinkedHashMap();
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        parseCompositionDataPages();
    }

    private void parseCompositionDataPages() {
        AccessMessage accessMessage = (AccessMessage) this.mMessage;
        byte[] accessPdu = accessMessage.getAccessPdu();
        this.companyIdentifier = MeshParserUtils.unsignedBytesToInt(accessPdu[2], accessPdu[3]);
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("Company identifier: ");
        Locale locale = Locale.US;
        sb.append(String.format(locale, "%04X", Integer.valueOf(this.companyIdentifier)));
        MeshLogger.debug(str, sb.toString());
        this.productIdentifier = MeshParserUtils.unsignedBytesToInt(accessPdu[4], accessPdu[5]);
        MeshLogger.debug(str, "Product identifier: " + String.format(locale, "%04X", Integer.valueOf(this.productIdentifier)));
        this.versionIdentifier = MeshParserUtils.unsignedBytesToInt(accessPdu[6], accessPdu[7]);
        MeshLogger.debug(str, "Version identifier: " + String.format(locale, "%04X", Integer.valueOf(this.versionIdentifier)));
        this.crpl = MeshParserUtils.unsignedBytesToInt(accessPdu[8], accessPdu[9]);
        MeshLogger.debug(str, "crpl: " + String.format(locale, "%04X", Integer.valueOf(this.crpl)));
        this.features = MeshParserUtils.unsignedBytesToInt(accessPdu[10], accessPdu[11]);
        MeshLogger.debug(str, "Features: " + String.format(locale, "%04X", Integer.valueOf(this.features)));
        this.relayFeatureSupported = DeviceFeatureUtils.supportsRelayFeature(this.features);
        MeshLogger.debug(str, "Relay feature: " + this.relayFeatureSupported);
        this.proxyFeatureSupported = DeviceFeatureUtils.supportsProxyFeature(this.features);
        MeshLogger.debug(str, "Proxy feature: " + this.proxyFeatureSupported);
        this.friendFeatureSupported = DeviceFeatureUtils.supportsFriendFeature(this.features);
        MeshLogger.debug(str, "Friend feature: " + this.friendFeatureSupported);
        this.lowPowerFeatureSupported = DeviceFeatureUtils.supportsLowPowerFeature(this.features);
        MeshLogger.debug(str, "Low power feature: " + this.lowPowerFeatureSupported);
        parseElements(accessPdu, accessMessage.getSrc());
        MeshLogger.debug(str, "Number of elements: " + this.mElements.size());
    }

    private void parseElements(byte[] bArr, int i) {
        this.mElements.clear();
        int i2 = 12;
        int i3 = 0;
        int i4 = 0;
        while (i2 < bArr.length) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr[i2], bArr[i2 + 1]);
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("Location identifier: ");
            Locale locale = Locale.US;
            sb.append(String.format(locale, "%04X", Integer.valueOf(iUnsignedBytesToInt)));
            MeshLogger.debug(str, sb.toString());
            byte b = bArr[i2 + 2];
            MeshLogger.debug(str, "Number of sig models: " + String.format(locale, "%04X", Integer.valueOf(b)));
            byte b2 = bArr[i2 + 3];
            MeshLogger.debug(str, "Number of vendor models: " + String.format(locale, "%04X", Integer.valueOf(b2)));
            i2 += 4;
            if (b > 0) {
                for (int i5 = 0; i5 < b; i5++) {
                    int iUnsignedBytesToInt2 = MeshParserUtils.unsignedBytesToInt(bArr[i2], bArr[i2 + 1]);
                    linkedHashMap.put(Integer.valueOf(iUnsignedBytesToInt2), SigModelParser.getSigModel(iUnsignedBytesToInt2));
                    MeshLogger.debug(TAG, "Sig model ID " + i5 + " : " + String.format(Locale.US, "%04X", Integer.valueOf(iUnsignedBytesToInt2)));
                    i2 += 2;
                }
            }
            if (b2 > 0) {
                for (int i6 = 0; i6 < b2; i6++) {
                    int iUnsignedBytesToInt3 = (MeshParserUtils.unsignedBytesToInt(bArr[i2], bArr[i2 + 1]) << 16) | MeshParserUtils.unsignedBytesToInt(bArr[i2 + 2], bArr[i2 + 3]);
                    linkedHashMap.put(Integer.valueOf(iUnsignedBytesToInt3), new VendorModel(iUnsignedBytesToInt3));
                    MeshLogger.debug(TAG, "Vendor - model ID " + i6 + " : " + String.format(Locale.US, "%08X", Integer.valueOf(iUnsignedBytesToInt3)));
                    i2 += 4;
                }
            }
            i4 = i3 == 0 ? i : i4 + 1;
            i3++;
            this.mElements.put(Integer.valueOf(i4), new Element(i4, iUnsignedBytesToInt, linkedHashMap));
        }
    }

    public int getCompanyIdentifier() {
        return this.companyIdentifier;
    }

    public int getProductIdentifier() {
        return this.productIdentifier;
    }

    public int getVersionIdentifier() {
        return this.versionIdentifier;
    }

    public int getCrpl() {
        return this.crpl;
    }

    public int getFeatures() {
        return this.features;
    }

    public boolean isRelayFeatureSupported() {
        return this.relayFeatureSupported;
    }

    public boolean isProxyFeatureSupported() {
        return this.proxyFeatureSupported;
    }

    public boolean isFriendFeatureSupported() {
        return this.friendFeatureSupported;
    }

    public boolean isLowPowerFeatureSupported() {
        return this.lowPowerFeatureSupported;
    }

    public Map<Integer, Element> getElements() {
        return this.mElements;
    }

    private int parseCompanyIdentifier(short s) {
        return ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort(s).getShort(0);
    }

    private int parseProductIdentifier(short s) {
        return ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort(s).getShort(0);
    }

    private int parseVersionIdentifier(short s) {
        return ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort(s).getShort(0);
    }

    private int parseCrpl(short s) {
        return ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort(s).getShort(0);
    }

    private int parseFeatures(short s) {
        return ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN).putShort(s).getShort(0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
