package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lb0 extends kt2 {
    private final Object b;
    private final int c;

    public lb0(Object obj, int i, int i2) {
        super(i2, null);
        this.b = obj;
        this.c = i;
    }

    public final void b() {
        Object obj = this.b;
        if ((obj != null ? obj.hashCode() : 0) != this.c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.b;
    }
}
