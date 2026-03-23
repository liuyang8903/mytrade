package defpackage;

import defpackage.oj2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class io1 implements fc2 {
    public static final io1 a = new io1();
    private static final oc2 b = oj2.c.a;
    private static final String c = "kotlin.Nothing";

    private io1() {
    }

    private final Void b() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // defpackage.fc2
    public String a() {
        return c;
    }

    @Override // defpackage.fc2
    public oc2 c() {
        return b;
    }

    @Override // defpackage.fc2
    public int d() {
        return 0;
    }

    @Override // defpackage.fc2
    public String e(int i) {
        b();
        throw new u41();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        b();
        throw new u41();
    }

    @Override // defpackage.fc2
    public boolean g(int i) {
        b();
        throw new u41();
    }

    public int hashCode() {
        return a().hashCode() + (c().hashCode() * 31);
    }

    public String toString() {
        return "NothingSerialDescriptor";
    }
}
