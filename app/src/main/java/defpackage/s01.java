package defpackage;

import defpackage.ys0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s01 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements ys0 {
        final /* synthetic */ m41 a;

        a(m41 m41Var) {
            this.a = m41Var;
        }

        @Override // defpackage.m41, defpackage.sc2
        public fc2 a() {
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.ys0
        public m41[] b() {
            return ys0.a.a(this);
        }

        @Override // defpackage.sc2
        public void c(ei0 ei0Var, Object obj) {
            v11.e(ei0Var, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // defpackage.ys0
        public m41[] d() {
            return new m41[]{this.a};
        }
    }

    public static final fc2 a(String str, m41 m41Var) {
        v11.e(str, "name");
        v11.e(m41Var, "primitiveSerializer");
        return new r01(str, new a(m41Var));
    }
}
