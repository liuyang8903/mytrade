package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class aj0 extends l implements yi0, Serializable {
    private final Enum[] n;

    public aj0(Enum[] enumArr) {
        v11.e(enumArr, "entries");
        this.n = enumArr;
    }

    @Override // defpackage.e, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return k((Enum) obj);
        }
        return false;
    }

    @Override // defpackage.e
    public int h() {
        return this.n.length;
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m((Enum) obj);
        }
        return -1;
    }

    public boolean k(Enum r3) {
        v11.e(r3, "element");
        return ((Enum) i8.G(this.n, r3.ordinal())) == r3;
    }

    @Override // defpackage.l, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Enum get(int i) {
        l.m.a(i, this.n.length);
        return this.n[i];
    }

    @Override // defpackage.l, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return o((Enum) obj);
        }
        return -1;
    }

    public int m(Enum r3) {
        v11.e(r3, "element");
        int ordinal = r3.ordinal();
        if (((Enum) i8.G(this.n, ordinal)) == r3) {
            return ordinal;
        }
        return -1;
    }

    public int o(Enum r2) {
        v11.e(r2, "element");
        return m(r2);
    }
}
