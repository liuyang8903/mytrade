package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yc3 extends Exception {
    public final ConnectionResult m;

    public yc3(ConnectionResult connectionResult) {
        kw1.b(connectionResult.h0(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.m = connectionResult;
    }
}
