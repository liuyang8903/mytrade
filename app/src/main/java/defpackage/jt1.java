package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jt1 {
    public static final jt1 a = new jt1();

    private jt1() {
    }

    public static final NetworkRequest a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        k61.e(iArr, "capabilities");
        k61.e(iArr2, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i : iArr) {
            try {
                builder.addCapability(i);
            } catch (IllegalArgumentException e) {
                ge1.e().l(nt1.b.a(), "Ignoring adding capability '" + i + '\'', e);
            }
        }
        iArr3 = ot1.a;
        for (int i2 : iArr3) {
            if (!f8.J(iArr, i2)) {
                try {
                    builder.removeCapability(i2);
                } catch (IllegalArgumentException e2) {
                    ge1.e().l(nt1.b.a(), "Ignoring removing default capability '" + i2 + '\'', e2);
                }
            }
        }
        for (int i3 : iArr2) {
            builder.addTransportType(i3);
        }
        NetworkRequest build = builder.build();
        k61.d(build, "build(...)");
        return build;
    }

    public final nt1 b(int[] iArr, int[] iArr2) {
        k61.e(iArr, "capabilities");
        k61.e(iArr2, "transports");
        return new nt1(a(iArr, iArr2));
    }

    public final boolean c(NetworkRequest networkRequest, int i) {
        boolean hasCapability;
        k61.e(networkRequest, "request");
        hasCapability = networkRequest.hasCapability(i);
        return hasCapability;
    }

    public final boolean d(NetworkRequest networkRequest, int i) {
        boolean hasTransport;
        k61.e(networkRequest, "request");
        hasTransport = networkRequest.hasTransport(i);
        return hasTransport;
    }
}
