package defpackage;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ym2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements um2 {
        final /* synthetic */ bw0 a;

        public a(bw0 bw0Var) {
            this.a = bw0Var;
        }

        @Override // defpackage.um2
        public Iterator iterator() {
            return ym2.a(this.a);
        }
    }

    public static final Iterator a(bw0 bw0Var) {
        k61.e(bw0Var, "block");
        vm2 vm2Var = new vm2();
        vm2Var.h(l61.a(bw0Var, vm2Var, vm2Var));
        return vm2Var;
    }

    public static um2 b(bw0 bw0Var) {
        k61.e(bw0Var, "block");
        return new a(bw0Var);
    }
}
