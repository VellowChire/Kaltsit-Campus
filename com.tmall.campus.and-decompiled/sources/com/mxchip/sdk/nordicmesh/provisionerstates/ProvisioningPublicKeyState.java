package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import javax.crypto.KeyAgreement;
import org.spongy.jce.ECNamedCurveTable;
import org.spongy.jce.interfaces.ECPublicKey;
import org.spongy.jce.provider.BouncyCastleProvider;
import org.spongy.jce.spec.ECNamedCurveParameterSpec;
import org.spongy.jce.spec.ECPublicKeySpec;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.util.BigIntegers;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningPublicKeyState extends ProvisioningState {
    public final String TAG = ProvisioningPublicKeyState.class.getSimpleName();
    public final InternalTransportCallbacks internalTransportCallbacks;
    public PrivateKey mProvisionerPrivateKey;
    public final UnprovisionedMeshNode node;
    public final MeshProvisioningStatusCallbacks provisioningStatusCallbacks;

    public ProvisioningPublicKeyState(UnprovisionedMeshNode unprovisionedMeshNode, InternalTransportCallbacks internalTransportCallbacks, MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.node = unprovisionedMeshNode;
        this.provisioningStatusCallbacks = meshProvisioningStatusCallbacks;
        this.internalTransportCallbacks = internalTransportCallbacks;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_PUBLIC_KEY;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        generateKeyPairs();
        byte[] bArrGeneratePublicKeyXYPDU = generatePublicKeyXYPDU();
        this.provisioningStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_PUBLIC_KEY_SENT, bArrGeneratePublicKeyXYPDU);
        this.internalTransportCallbacks.sendProvisioningPdu(this.node, bArrGeneratePublicKeyXYPDU);
    }

    public boolean parseData(@NonNull byte[] bArr) {
        if (this.node.getProvisioneePublicKeyXY() == null) {
            this.provisioningStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_PUBLIC_KEY_RECEIVED, bArr);
        }
        generateSharedECDHSecret(bArr);
        return true;
    }

    public final void generateKeyPairs() {
        try {
            ECNamedCurveParameterSpec parameterSpec = ECNamedCurveTable.getParameterSpec("secp256r1");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("ECDH", BouncyCastleProvider.PROVIDER_NAME);
            keyPairGenerator.initialize(parameterSpec);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
            this.mProvisionerPrivateKey = keyPairGenerateKeyPair.getPrivate();
            ECPoint q = eCPublicKey.getQ();
            BigInteger bigInteger = q.getXCoord().toBigInteger();
            BigInteger bigInteger2 = q.getYCoord().toBigInteger();
            byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(32, bigInteger);
            byte[] bArrAsUnsignedByteArray2 = BigIntegers.asUnsignedByteArray(32, bigInteger2);
            MeshLogger.debug(this.TAG, "X: length: " + bArrAsUnsignedByteArray.length + TextNode.PADDING_TEXT + MeshParserUtils.bytesToHex(bArrAsUnsignedByteArray, false));
            MeshLogger.debug(this.TAG, "Y: length: " + bArrAsUnsignedByteArray2.length + TextNode.PADDING_TEXT + MeshParserUtils.bytesToHex(bArrAsUnsignedByteArray2, false));
            byte[] bArr = new byte[64];
            System.arraycopy(bArrAsUnsignedByteArray, 0, bArr, 0, bArrAsUnsignedByteArray.length);
            System.arraycopy(bArrAsUnsignedByteArray2, 0, bArr, bArrAsUnsignedByteArray2.length, bArrAsUnsignedByteArray2.length);
            this.node.setProvisionerPublicKeyXY(bArr);
            MeshLogger.debug(this.TAG, "XY: " + MeshParserUtils.bytesToHex(bArr, true));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final byte[] generatePublicKeyXYPDU() {
        byte[] provisionerPublicKeyXY = this.node.getProvisionerPublicKeyXY();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(provisionerPublicKeyXY.length + 2);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put(provisionerPublicKeyXY);
        return byteBufferAllocate.array();
    }

    public final void generateSharedECDHSecret(byte[] bArr) {
        if (this.node.getProvisioneePublicKeyXY() == null) {
            this.node.setProvisioneePublicKeyXY(bArr);
        } else {
            this.node.markAsSecure();
        }
        byte[] bArr2 = new byte[32];
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        byte[] bArr3 = new byte[32];
        System.arraycopy(bArr, 32, bArr3, 0, 32);
        MeshLogger.debug(this.TAG, "Provisionee X: " + MeshParserUtils.bytesToHex(bArr3, false));
        MeshLogger.debug(this.TAG, "Provisionee Y: " + MeshParserUtils.bytesToHex(bArr2, false));
        BigInteger bigIntegerFromUnsignedByteArray = BigIntegers.fromUnsignedByteArray(bArr, 0, 32);
        BigInteger bigIntegerFromUnsignedByteArray2 = BigIntegers.fromUnsignedByteArray(bArr, 32, 32);
        ECNamedCurveParameterSpec parameterSpec = ECNamedCurveTable.getParameterSpec("secp256r1");
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) KeyFactory.getInstance("ECDH", BouncyCastleProvider.PROVIDER_NAME).generatePublic(new ECPublicKeySpec(parameterSpec.getCurve().validatePoint(bigIntegerFromUnsignedByteArray, bigIntegerFromUnsignedByteArray2), parameterSpec));
            KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH", BouncyCastleProvider.PROVIDER_NAME);
            keyAgreement.init(this.mProvisionerPrivateKey);
            keyAgreement.doPhase(eCPublicKey, true);
            byte[] bArrGenerateSecret = keyAgreement.generateSecret();
            this.node.setSharedECDHSecret(bArrGenerateSecret);
            MeshLogger.debug(this.TAG, "ECDH Secret: " + MeshParserUtils.bytesToHex(bArrGenerateSecret, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
