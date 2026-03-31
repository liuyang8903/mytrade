package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class nl0 extends l implements ll0, Serializable {
    private final Enum[] m;

    public nl0(Enum[] enumArr) {
        k61.e(enumArr, "entries");
        this.m = enumArr;
    }

    @Override // defpackage.e, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return h((Enum) obj);
        }
        return false;
    }

    @Override // defpackage.e
    public int getSize() {
        return this.m.length;
    }

    public boolean h(Enum r3) {
        k61.e(r3, "element");
        return ((Enum) f8.Q(this.m, r3.ordinal())) == r3;
    }

    @Override // defpackage.l, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Enum get(int i) {
        l.Companion.b(i, this.m.length);
        return this.m[i];
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return k((Enum) obj);
        }
        return -1;
    }

    public int k(Enum r3) {
        k61.e(r3, "element");
        int ordinal = r3.ordinal();
        if (((Enum) f8.Q(this.m, ordinal)) == r3) {
            return ordinal;
        }
        return -1;
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m((Enum) obj);
        }
        return -1;
    }

    public int m(Enum r2) {
        k61.e(r2, "element");
        return k(r2);
    }
}
