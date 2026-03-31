package defpackage;

import defpackage.cx0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d51 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements cx0 {
        final /* synthetic */ j91 a;

        a(j91 j91Var) {
            this.a = j91Var;
        }

        @Override // defpackage.j91, defpackage.tn2
        public gn2 a() {
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.cx0
        public j91[] b() {
            return cx0.a.a(this);
        }

        @Override // defpackage.tn2
        public void c(rk0 rk0Var, Object obj) {
            k61.e(rk0Var, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.cx0
        public j91[] d() {
            return new j91[]{this.a};
        }
    }

    public static final gn2 a(String str, j91 j91Var) {
        k61.e(str, "name");
        k61.e(j91Var, "primitiveSerializer");
        return new c51(str, new a(j91Var));
    }
}
