package defpackage;

import defpackage.oj2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class lc2 {
    public static final fc2 b(String str, oc2 oc2Var, fc2[] fc2VarArr, lr0 lr0Var) {
        v11.e(str, "serialName");
        v11.e(oc2Var, "kind");
        v11.e(fc2VarArr, "typeParameters");
        v11.e(lr0Var, "builder");
        if (yi2.O(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (v11.a(oc2Var, oj2.a.a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        h00 h00Var = new h00(str);
        lr0Var.g(h00Var);
        return new ic2(str, oc2Var, h00Var.f().size(), i8.Y(fc2VarArr), h00Var);
    }

    public static /* synthetic */ fc2 c(String str, oc2 oc2Var, fc2[] fc2VarArr, lr0 lr0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            lr0Var = new lr0() { // from class: kc2
                @Override // defpackage.lr0
                public final Object g(Object obj2) {
                    qu2 d;
                    d = lc2.d((h00) obj2);
                    return d;
                }
            };
        }
        return b(str, oc2Var, fc2VarArr, lr0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 d(h00 h00Var) {
        v11.e(h00Var, "<this>");
        return qu2.a;
    }
}
