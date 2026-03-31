package defpackage;

import defpackage.nv2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class mn2 {
    public static final gn2 b(String str, pn2 pn2Var, gn2[] gn2VarArr, nv0 nv0Var) {
        k61.e(str, "serialName");
        k61.e(pn2Var, "kind");
        k61.e(gn2VarArr, "typeParameters");
        k61.e(nv0Var, "builder");
        if (vu2.W(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (k61.a(pn2Var, nv2.a.a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a10 a10Var = new a10(str);
        nv0Var.invoke(a10Var);
        return new jn2(str, pn2Var, a10Var.f().size(), f8.i0(gn2VarArr), a10Var);
    }

    public static /* synthetic */ gn2 c(String str, pn2 pn2Var, gn2[] gn2VarArr, nv0 nv0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            nv0Var = new nv0() { // from class: ln2
                @Override // defpackage.nv0
                public final Object invoke(Object obj2) {
                    b83 d;
                    d = mn2.d((a10) obj2);
                    return d;
                }
            };
        }
        return b(str, pn2Var, gn2VarArr, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 d(a10 a10Var) {
        k61.e(a10Var, "<this>");
        return b83.a;
    }
}
