package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class mt1 {
    public static final mt1 a = new mt1();

    private mt1() {
    }

    public final int[] a(NetworkRequest networkRequest) {
        int[] capabilities;
        k61.e(networkRequest, "request");
        capabilities = networkRequest.getCapabilities();
        k61.d(capabilities, "getCapabilities(...)");
        return capabilities;
    }

    public final int[] b(NetworkRequest networkRequest) {
        int[] transportTypes;
        k61.e(networkRequest, "request");
        transportTypes = networkRequest.getTransportTypes();
        k61.d(transportTypes, "getTransportTypes(...)");
        return transportTypes;
    }
}
