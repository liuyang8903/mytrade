package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ct3 extends Exception {
    public final ConnectionResult m;

    public ct3(ConnectionResult connectionResult) {
        x42.b(connectionResult.p0(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.m = connectionResult;
    }
}
