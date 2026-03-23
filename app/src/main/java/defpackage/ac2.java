package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class ac2 extends yb2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vb2 {
        final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.vb2
        public Iterator iterator() {
            return this.a;
        }
    }

    public static vb2 b(Iterator it) {
        v11.e(it, "<this>");
        return c(new a(it));
    }

    public static vb2 c(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        return vb2Var instanceof g50 ? vb2Var : new g50(vb2Var);
    }

    public static vb2 d(final Object obj, lr0 lr0Var) {
        v11.e(lr0Var, "nextFunction");
        return obj == null ? ai0.a : new at0(new jr0() { // from class: zb2
            @Override // defpackage.jr0
            public final Object b() {
                Object e;
                e = ac2.e(obj);
                return e;
            }
        }, lr0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Object obj) {
        return obj;
    }
}
