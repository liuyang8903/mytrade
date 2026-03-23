package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class cn1 {
    public static final cn1 a = new cn1();

    private cn1() {
    }

    public final int[] a(NetworkRequest networkRequest) {
        int[] capabilities;
        v11.e(networkRequest, "request");
        capabilities = networkRequest.getCapabilities();
        v11.d(capabilities, "request.capabilities");
        return capabilities;
    }

    public final int[] b(NetworkRequest networkRequest) {
        int[] transportTypes;
        v11.e(networkRequest, "request");
        transportTypes = networkRequest.getTransportTypes();
        v11.d(transportTypes, "request.transportTypes");
        return transportTypes;
    }
}
