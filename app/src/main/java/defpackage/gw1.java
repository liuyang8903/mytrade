package defpackage;

import defpackage.nv2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gw1 implements gn2 {
    public static final gw1 a = new gw1();
    private static final pn2 b = nv2.c.a;
    private static final String c = "kotlin.Nothing";

    private gw1() {
    }

    private final Void b() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.gn2
    public String a() {
        return c;
    }

    @Override // defpackage.gn2
    public pn2 c() {
        return b;
    }

    @Override // defpackage.gn2
    public int d() {
        return 0;
    }

    @Override // defpackage.gn2
    public String e(int i) {
        b();
        throw new r91();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        b();
        throw new r91();
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        b();
        throw new r91();
    }

    public int hashCode() {
        return a().hashCode() + (c().hashCode() * 31);
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
