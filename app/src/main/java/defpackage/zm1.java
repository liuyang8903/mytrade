package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zm1 {
    public static final zm1 a = new zm1();

    private zm1() {
    }

    public static final NetworkRequest a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        v11.e(iArr, "capabilities");
        v11.e(iArr2, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i : iArr) {
            try {
                builder.addCapability(i);
            } catch (IllegalArgumentException e) {
                e91.e().l(dn1.b.a(), "Ignoring adding capability '" + i + '\'', e);
            }
        }
        iArr3 = en1.a;
        for (int i2 : iArr3) {
            if (!i8.z(iArr, i2)) {
                try {
                    builder.removeCapability(i2);
                } catch (IllegalArgumentException e2) {
                    e91.e().l(dn1.b.a(), "Ignoring removing default capability '" + i2 + '\'', e2);
                }
            }
        }
        for (int i3 : iArr2) {
            builder.addTransportType(i3);
        }
        NetworkRequest build = builder.build();
        v11.d(build, "networkRequest.build()");
        return build;
    }

    public final dn1 b(int[] iArr, int[] iArr2) {
        v11.e(iArr, "capabilities");
        v11.e(iArr2, "transports");
        return new dn1(a(iArr, iArr2));
    }

    public final boolean c(NetworkRequest networkRequest, int i) {
        boolean hasCapability;
        v11.e(networkRequest, "request");
        hasCapability = networkRequest.hasCapability(i);
        return hasCapability;
    }

    public final boolean d(NetworkRequest networkRequest, int i) {
        boolean hasTransport;
        v11.e(networkRequest, "request");
        hasTransport = networkRequest.hasTransport(i);
        return hasTransport;
    }
}
